package com.nanda.tradingsimulator.core.network

import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.ResponseResult
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class NetworkExtTest {

    @Test
    fun `callApi - success - returns the data`() = runTest {
        assertEquals(ResponseResult.Success("ok"), callApi { "ok" })
    }

    @Test
    fun `callApi - failure - returns the matching status`() = runTest {
        assertEquals(ApiError.Offline, errorOf(IOException()))
        assertEquals(ApiError.Unauthorized, errorOf(httpError(401)))
        assertEquals(500, (errorOf(httpError(500)) as ApiError.Server).code)
        assertEquals(ApiError.Unknown, errorOf(IllegalStateException()))
    }

    @Test
    fun `callApi - cancelled - is not turned into an error`() {
        assertThrows(CancellationException::class.java) {
            runTest { callApi { throw CancellationException("stop") } }
        }
    }

    private suspend fun errorOf(error: Exception) =
        (callApi<Unit> { throw error } as ResponseResult.Error).error

    private fun httpError(code: Int) = HttpException(Response.error<Unit>(code, "".toResponseBody()))
}

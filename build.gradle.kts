// Shared settings live in build-logic/. Each module applies one of its convention plugins.
plugins {
    alias(libs.plugins.tradingsim.application.convention) apply false
}

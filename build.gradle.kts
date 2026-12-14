// 顶层构建文件：集中声明所有插件版本，子模块通过 alias(libs.plugins.*) 引用
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.jetbrains.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

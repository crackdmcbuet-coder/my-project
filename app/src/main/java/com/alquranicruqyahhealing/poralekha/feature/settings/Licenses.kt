package com.alquranicruqyahhealing.poralekha.feature.settings

/** An open-source library shipped inside the app. */
data class OssLibrary(val name: String, val owner: String, val license: OssLicense)

enum class OssLicense(val title: String, val url: String, val notice: String) {
    APACHE_2(
        title = "Apache License 2.0",
        url = "https://www.apache.org/licenses/LICENSE-2.0",
        notice = """
            Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at

            https://www.apache.org/licenses/LICENSE-2.0

            Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License.
        """.trimIndent(),
    ),
    MIT(
        title = "MIT License",
        url = "https://jsoup.org/license",
        notice = """
            The MIT License

            Copyright (c) 2009-2025 Jonathan Hedley <https://jsoup.org/>

            Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:

            The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

            THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
        """.trimIndent(),
    ),
}

/** The libraries bundled in the release build (the `implementation` dependencies and what they bring). */
val OSS_LIBRARIES: List<OssLibrary> = listOf(
    OssLibrary("Kotlin Standard Library", "JetBrains", OssLicense.APACHE_2),
    OssLibrary("kotlinx.coroutines", "JetBrains", OssLicense.APACHE_2),
    OssLibrary("kotlinx.serialization", "JetBrains", OssLicense.APACHE_2),
    OssLibrary("Jetpack Compose (UI, Foundation, Animation, Runtime)", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("Compose Material 3", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("Material Icons Extended", "Google / The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX Core, Activity, Lifecycle", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX Navigation Compose", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX Room", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX DataStore", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX WorkManager", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("AndroidX WebKit", "The Android Open Source Project", OssLicense.APACHE_2),
    OssLibrary("OkHttp", "Square, Inc.", OssLicense.APACHE_2),
    OssLibrary("Okio", "Square, Inc.", OssLicense.APACHE_2),
    OssLibrary("jsoup", "Jonathan Hedley", OssLicense.MIT),
)

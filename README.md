# r-compose-demo (Android)

Android client for the Remote Compose / Server-Driven UI demo project. It fetches server-generated UI payloads and renders them natively on Android.

## Demo
https://github.com/user-attachments/assets/6ebacc9e-1f21-44c1-bae7-e7df2508750c

## Features
* **Server driven composables**: Fetches and renders UI dynamically from the backend without requiring an app update.
* **Interactive Actions**: Handles button clicks. Currently only handles Youtube redirection but can be 
extended further
* **State Holding**: Some components manage their internal States like adding Items or Timer

## Tech Stack

- **Server-Driven UI:** [AndroidX Remote Compose](https://developer.android.com/jetpack/androidx/releases/compose-remote) (`androidx.compose.remote`)
- **Networking:** [Ktor Client](https://ktor.io/)

## 🚀 Getting Started
* Run [Server](https://github.com/sDevPrem/r-compose-demo-server)
* Update the url in [local.properties](local.properties) to point localhost
  * ```text
    REMOTE_COMPOSE_SERVER="http://10.0.2.2:8080"
    ```
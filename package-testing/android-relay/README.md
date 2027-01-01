# Eppo SDK Relay App

This app connects to an Eppo Packing Test Runner Server and relays assignment requests to the SDK.

## Requirements

- JDK 17 or later
- Android SDK Platform 34 and Build Tools 36.0.0
- `local.properties` with a `cloud.eppo.apiKey` value

## Running

Build and run the app

```shell
# Uses default version of the SDK (4.4.0)
./gradlew installDebug && \
  adb shell am start -n cloud.eppo.android.sdkrelay/.TestClientActivity 
```

## Build and run the app with a specific version of the SDK (4.4.0 or later)
SDK_VERSION=4.12.2 ./build-and-run.sh

## Build and run the app with the SDK at a specific Github REF 
SDK_REF=my/branch/name ./build-and-run.sh

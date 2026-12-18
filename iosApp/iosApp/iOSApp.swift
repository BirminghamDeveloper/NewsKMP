import SwiftUI

@main
struct iOSApp: App {

/ Initialise Koin when the iOS application starts
    init() {
        KoinInitKt.initKoin()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

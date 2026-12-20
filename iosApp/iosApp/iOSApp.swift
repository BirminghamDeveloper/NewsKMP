import FirebaseCore
import Shared
import SwiftUI

@main
struct iOSApp: App {
    init() {
        // Configure Firebase before Koin creates any Firebase-dependent services.
        FirebaseApp.configure()
        KoinInitKt.initKoin()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

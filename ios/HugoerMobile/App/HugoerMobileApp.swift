import SwiftUI
import UIKit

enum HugoerColor {
    static let forest = Color(red: 0.09, green: 0.24, blue: 0.21)
    static let parchment = Color(red: 0.95, green: 0.80, blue: 0.58)
    static let accent = Color(uiColor: UIColor { traits in
        traits.userInterfaceStyle == .dark
            ? UIColor(red: 0.66, green: 0.82, blue: 0.72, alpha: 1)
            : UIColor(red: 0.14, green: 0.36, blue: 0.29, alpha: 1)
    })
    static let background = Color(uiColor: UIColor { traits in
        traits.userInterfaceStyle == .dark
            ? UIColor(red: 0.06, green: 0.11, blue: 0.09, alpha: 1)
            : UIColor(red: 0.96, green: 0.95, blue: 0.92, alpha: 1)
    })
    static let paper = Color(uiColor: UIColor { traits in
        traits.userInterfaceStyle == .dark
            ? UIColor(red: 0.10, green: 0.15, blue: 0.12, alpha: 1)
            : UIColor(red: 1, green: 0.99, blue: 0.96, alpha: 1)
    })
}

@main
struct HugoerMobileApp: App {
    @StateObject private var appState = AppState()

    var body: some Scene {
        WindowGroup {
            RootTabView()
                .environmentObject(appState)
                .tint(HugoerColor.accent)
        }
    }
}

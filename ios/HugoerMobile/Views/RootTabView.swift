import SwiftUI

private enum WorkspaceTab: Hashable { case sites, config, themes, content, github }

struct RootTabView: View {
    @State private var tab: WorkspaceTab = .sites

    var body: some View {
        TabView(selection: $tab) {
            SitesView { tab = .content }
                .tabItem { Label("站台", systemImage: "cloud.fill") }
                .tag(WorkspaceTab.sites)

            ConfigView()
                .tabItem { Label("設定檔", systemImage: "slider.horizontal.3") }
                .tag(WorkspaceTab.config)

            ThemesView()
                .tabItem { Label("主題", systemImage: "paintpalette.fill") }
                .tag(WorkspaceTab.themes)

            ContentBrowserView()
                .tabItem { Label("內容", systemImage: "doc.text.fill") }
                .tag(WorkspaceTab.content)

            GitHubView()
                .tabItem { Label("GitHub", systemImage: "chevron.left.forwardslash.chevron.right") }
                .tag(WorkspaceTab.github)
        }
    }
}

#Preview {
    RootTabView().environmentObject(AppState())
}

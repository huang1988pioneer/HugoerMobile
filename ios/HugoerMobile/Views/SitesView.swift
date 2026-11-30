import SwiftUI

struct SitesView: View {
    @EnvironmentObject private var appState: AppState
    @State private var showConnectSheet = false
    @State private var showSettings = false
    @State private var siteToRemove: SiteProfile?

    let openContent: () -> Void

    var body: some View {
        NavigationStack {
            List {
                Section {
                    SiteCover(site: appState.activeSite) {
                        if appState.activeSite == nil { showConnectSheet = true }
                        else { openContent() }
                    }
                    .listRowInsets(EdgeInsets())
                    .listRowBackground(Color.clear)
                }

                if appState.sites.isEmpty {
                    Section {
                        SetupRow(icon: "folder", title: "GitHub 儲存庫", detail: "準備網站的 owner/repo 或 GitHub 網址。")
                        SetupRow(icon: "key", title: "個人存取權杖", detail: "授權此網站的內容、Actions 與 Pages。")
                    } header: {
                        Text("連結前準備").font(.headline).foregroundStyle(.primary)
                    }
                    .listRowBackground(HugoerColor.paper)
                } else {
                    Section {
                        ForEach(appState.sites) { site in
                            Button { appState.setActive(site) } label: {
                                SiteRow(site: site, isActive: site.id == appState.activeSiteId)
                            }
                            .buttonStyle(.plain)
                            .swipeActions {
                                Button("移除", role: .destructive) { siteToRemove = site }
                            }
                        }
                    } header: {
                        HStack {
                            Text("已連結網站 · \(appState.sites.count)").font(.headline)
                            Spacer()
                            Button { showConnectSheet = true } label: {
                                Label("新增網站", systemImage: "plus").frame(minHeight: 44)
                            }
                        }
                    }
                    .listRowBackground(HugoerColor.paper)
                }
            }
            .scrollContentBackground(.hidden)
            .background(HugoerColor.background)
            .navigationTitle("站台")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .topBarLeading) {
                    Text("Hugoer").font(.system(.title2, design: .serif, weight: .semibold))
                }
                ToolbarItem(placement: .topBarTrailing) {
                    Button {
                        showSettings = true
                    } label: {
                        Image(systemName: "gearshape").accessibilityLabel("設定")
                    }
                }
            }
            .sheet(isPresented: $showConnectSheet) {
                NavigationStack {
                    ConnectSiteView(isPresented: $showConnectSheet)
                }
            }
            .sheet(isPresented: $showSettings) {
                NavigationStack {
                    SettingsView()
                }
            }
            .alert("移除網站", isPresented: Binding(
                get: { siteToRemove != nil },
                set: { if !$0 { siteToRemove = nil } }
            )) {
                Button("取消", role: .cancel) { siteToRemove = nil }
                Button("移除", role: .destructive) {
                    if let site = siteToRemove { appState.removeSite(site) }
                    siteToRemove = nil
                }
            } message: {
                Text("只會移除此裝置上的連結與權杖，不會刪除 GitHub 上的內容。")
            }
        }
    }
}

private struct SiteCover: View {
    let site: SiteProfile?
    let action: () -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: 0) {
            Color.clear.aspectRatio(3.15, contentMode: .fit)
                .overlay { Image("Atlas").resizable().scaledToFill() }
                .clipped()
                .accessibilityHidden(true)
            VStack(alignment: .leading, spacing: 8) {
                Text(site.map { "使用中 · \($0.defaultBranch)" } ?? "站台工作區")
                    .font(.subheadline.weight(.semibold))
                    .foregroundStyle(HugoerColor.parchment)
                Text(site?.repository ?? "連結第一個站台")
                    .font(.title.bold())
                Text(site?.fullName ?? "連結 GitHub 上的 Hugo 網站，開始編輯文章與管理部署。")
                    .font(.subheadline)
                Button(action: action) {
                    HStack {
                        Text(site == nil ? "連結網站" : "開啟網站內容")
                        Image(systemName: "arrow.right")
                    }
                    .font(.subheadline.bold())
                    .padding(.horizontal, 18)
                    .frame(minHeight: 44)
                    .background(HugoerColor.parchment, in: Capsule())
                    .foregroundStyle(HugoerColor.forest)
                }
                .buttonStyle(.plain)
                .padding(.top, 6)
            }
            .foregroundStyle(.white)
            .padding(20)
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .background(HugoerColor.forest)
        .clipShape(RoundedRectangle(cornerRadius: 20))
    }
}

private struct SetupRow: View {
    let icon: String
    let title: String
    let detail: String

    var body: some View {
        HStack(spacing: 14) {
            Image(systemName: icon).foregroundStyle(HugoerColor.accent).frame(width: 24)
            VStack(alignment: .leading, spacing: 3) {
                Text(title).font(.subheadline.bold())
                Text(detail).font(.footnote).foregroundStyle(.secondary)
            }
        }
        .padding(.vertical, 6)
    }
}

private struct SiteRow: View {
    let site: SiteProfile
    let isActive: Bool

    var body: some View {
        HStack {
            VStack(alignment: .leading, spacing: 4) {
                Text(site.repository)
                    .font(.headline)
                Text("\(site.owner) · \(site.defaultBranch)")
                    .font(.caption)
                    .foregroundStyle(.secondary)
                if !site.pagesUrl.isEmpty {
                    Text(site.pagesUrl)
                        .font(.caption)
                        .foregroundStyle(.secondary)
                        .lineLimit(1)
                }
            }
            Spacer()
            if isActive {
                Text("使用中")
                    .font(.caption.weight(.semibold))
                    .padding(.horizontal, 8)
                    .padding(.vertical, 4)
                    .background(HugoerColor.accent.opacity(0.16), in: Capsule())
                    .foregroundStyle(HugoerColor.accent)
            }
        }
        .padding(.vertical, 6)
    }
}

#Preview {
    SitesView(openContent: {}).environmentObject(AppState())
}

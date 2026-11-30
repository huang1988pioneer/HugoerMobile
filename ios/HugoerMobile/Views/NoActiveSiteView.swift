import SwiftUI

struct NoActiveSiteView: View {
    let icon: String
    let detail: String
    @State private var connect = false

    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 12) {
                Image(systemName: icon)
                    .font(.title2).foregroundStyle(HugoerColor.accent)
                    .frame(width: 48, height: 48)
                    .background(HugoerColor.accent.opacity(0.12), in: RoundedRectangle(cornerRadius: 14))
                Text("請先連結網站").font(.title2.bold())
                Text(detail).font(.body).foregroundStyle(.secondary)
                Button("連結網站") { connect = true }
                    .buttonStyle(.borderedProminent)
                    .controlSize(.large)
                    .padding(.top, 4)
            }
            .frame(maxWidth: .infinity, alignment: .leading)
            .padding(20)
            .background(HugoerColor.paper, in: RoundedRectangle(cornerRadius: 20))
            .padding()
        }
        .background(HugoerColor.background)
        .sheet(isPresented: $connect) {
            NavigationStack { ConnectSiteView(isPresented: $connect) }
        }
    }
}

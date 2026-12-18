import SwiftUI

struct MoreView: View {
    @ObservedObject var vm: RailFanViewModel
    @AppStorage("tracksideBetaCardHidden") private var tracksideBetaHidden = false

    var body: some View {
        NavigationView {
            ZStack {
                Color.bgPrimary.ignoresSafeArea()
                ScrollView {
                    VStack(spacing: 10) {
                        if !tracksideBetaHidden {
                            TracksideBetaCard { tracksideBetaHidden = true }
                        }
                        MoreRow(icon: "antenna.radiowaves.left.and.right", color: .green,
                                title: "Scanner",
                                subtitle: "Live railroad radio feeds") {
                            AnyView(ScannerView(vm: vm))
                        }
                        MoreRow(icon: "cpu", color: .railBlue,
                                title: "Decoder",
                                subtitle: "AI train symbol decoder") {
                            AnyView(DecoderView(vm: vm))
                        }
                        MoreRow(icon: "camera.fill", color: .purple,
                                title: "Photo Tools",
                                subtitle: "Loco ID, consist analysis, sun tracker") {
                            AnyView(PhotoView(vm: vm))
                        }
                        MoreRow(icon: "book.fill", color: .orange,
                                title: "Roster",
                                subtitle: "Locomotive encyclopedia") {
                            AnyView(EncyclopediaView())
                        }
                        MoreRow(icon: "bookmark.fill", color: .yellow,
                                title: "Watchlist",
                                subtitle: "Follow symbols and road numbers") {
                            AnyView(WatchlistView(vm: vm))
                        }
                        MoreRow(icon: "mappin.circle.fill", color: .teal,
                                title: "Saved Locations",
                                subtitle: "Your private saved spots") {
                            AnyView(SavedLocationsView(vm: vm))
                        }
                        MoreRow(icon: "video.fill", color: .red,
                                title: "Railroad Webcams",
                                subtitle: "Live cams at famous rail locations") {
                            AnyView(WebcamsView())
                        }
                        MoreRow(icon: "gear", color: .gray,
                                title: "Settings",
                                subtitle: "Display, notifications, about") {
                            AnyView(SettingsView(vm: vm))
                        }
                        MoreRow(icon: "train.side.front.car", color: .green,
                                title: "Trip Log",
                                subtitle: "Log your train rides — miles & duration") {
                            AnyView(TripsView(vm: vm))
                        }
                        Spacer(minLength: 40)
                    }
                    .padding(.top)
                }
            }
            .navigationTitle("More")
            .navigationBarTitleDisplayMode(.inline)
            .toolbarBackground(Color.bgPrimary, for: .navigationBar)
            .toolbarColorScheme(.dark, for: .navigationBar)
        }
    }
}

// ── Trackside Bids beta card ──────────────────────────────────────────────────
// Trackside Bids (same company) is recruiting beta sellers. The card stays until the
// user taps Hide. The link's ?src=app shows on the Trackside admin page as the source.
struct TracksideBetaCard: View {
    let onHide: () -> Void
    @Environment(\.openURL) private var openURL
    private let url = URL(string: "https://tracksidebids.com/beta?src=app")!

    var body: some View {
        VStack(alignment: .leading, spacing: 8) {
            HStack(spacing: 8) {
                Text("FREE BETA")
                    .font(.system(size: 10, weight: .bold))
                    .foregroundColor(.bgPrimary)
                    .padding(.horizontal, 8)
                    .padding(.vertical, 2)
                    .background(Capsule().fill(Color.orange))
                Text("From the makers of Railfan Copilot")
                    .font(.system(size: 11))
                    .foregroundColor(.textMuted)
            }
            Text("Sell your railroad slides on Trackside Bids")
                .font(.system(size: 15, weight: .semibold))
                .foregroundColor(.textPrimary)
            Text("An auction site just for railroad slides, negatives and prints. No fees during the beta, and testers get a free year of the Collector plan.")
                .font(.system(size: 12))
                .foregroundColor(.textSecondary)
                .fixedSize(horizontal: false, vertical: true)
            HStack {
                Button { openURL(url) } label: {
                    Text("Join the beta")
                        .font(.system(size: 13, weight: .semibold))
                        .foregroundColor(.bgPrimary)
                        .padding(.horizontal, 16)
                        .padding(.vertical, 8)
                        .background(Capsule().fill(Color.orange))
                }
                Spacer()
                Button("Hide", action: onHide)
                    .font(.system(size: 13))
                    .foregroundColor(.textMuted)
            }
        }
        .padding(14)
        .frame(maxWidth: .infinity, alignment: .leading)
        .background(RoundedRectangle(cornerRadius: 12).fill(Color.bgCard))
        .overlay(RoundedRectangle(cornerRadius: 12).stroke(Color.orange.opacity(0.6), lineWidth: 1))
        .padding(.horizontal)
    }
}

// ── More Row ──────────────────────────────────────────────────────────────────
struct MoreRow<Destination: View>: View {
    let icon: String
    let color: Color
    let title: String
    let subtitle: String
    let destination: () -> Destination

    init(icon: String, color: Color, title: String, subtitle: String,
         @ViewBuilder destination: @escaping () -> Destination) {
        self.icon = icon
        self.color = color
        self.title = title
        self.subtitle = subtitle
        self.destination = destination
    }

    // Convenience initialiser for AnyView wrapping
    init(icon: String, color: Color, title: String, subtitle: String,
         destination: @escaping () -> AnyView) where Destination == AnyView {
        self.icon = icon
        self.color = color
        self.title = title
        self.subtitle = subtitle
        self.destination = destination
    }

    var body: some View {
        NavigationLink(destination: destination()) {
            HStack(spacing: 14) {
                Image(systemName: icon)
                    .font(.system(size: 18))
                    .foregroundColor(.white)
                    .frame(width: 38, height: 38)
                    .background(color)
                    .cornerRadius(10)

                VStack(alignment: .leading, spacing: 2) {
                    Text(title)
                        .font(.system(size: 15, weight: .semibold))
                        .foregroundColor(.textPrimary)
                    Text(subtitle)
                        .font(.system(size: 13))
                        .foregroundColor(.textMuted)
                }

                Spacer()

                Image(systemName: "chevron.right")
                    .font(.system(size: 13, weight: .semibold))
                    .foregroundColor(.textMuted)
            }
            .padding(14)
            .background(Color.bgCard)
            .cornerRadius(14)
            .overlay(RoundedRectangle(cornerRadius: 14).stroke(Color.border, lineWidth: 0.5))
        }
        .padding(.horizontal)
        .buttonStyle(.plain)
    }
}

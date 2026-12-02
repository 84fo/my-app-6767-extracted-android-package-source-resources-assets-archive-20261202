package cl;

import com.roblox.platform.http.interfaces.AccountInformationInterface;
import com.roblox.platform.http.interfaces.AccountSettingsInterface;
import com.roblox.platform.http.interfaces.AuthInterface;
import com.roblox.platform.http.interfaces.ChatInterface;
import com.roblox.platform.http.interfaces.ClientSettingsInterface;
import com.roblox.platform.http.interfaces.FriendsInterface;
import com.roblox.platform.http.interfaces.LocaleInterface;
import com.roblox.platform.http.interfaces.MetricsInterface;
import com.roblox.platform.http.interfaces.NotificationAckInterface;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.http.interfaces.PlatformChatInterface;
import com.roblox.platform.http.interfaces.ThumbnailsInterface;
import com.roblox.platform.http.interfaces.TranslationsInterface;
import gl.C5941a;
import mv.C8393d0;
import p445sw.InterfaceC11138e;

/* JADX INFO: renamed from: cl.h */
/* JADX INFO: loaded from: classes2.dex */
public class C1673h implements InterfaceC1669d {

    /* JADX INFO: renamed from: a */
    public PlatformChatInterface f7220a;

    /* JADX INFO: renamed from: b */
    public ChatInterface f7221b;

    /* JADX INFO: renamed from: c */
    public ClientSettingsInterface f7222c;

    /* JADX INFO: renamed from: d */
    public MetricsInterface f7223d;

    /* JADX INFO: renamed from: e */
    public NotificationsInterface f7224e;

    /* JADX INFO: renamed from: f */
    public NotificationAckInterface f7225f;

    /* JADX INFO: renamed from: g */
    public LocaleInterface f7226g;

    /* JADX INFO: renamed from: h */
    public FriendsInterface f7227h;

    /* JADX INFO: renamed from: i */
    public TranslationsInterface f7228i;

    /* JADX INFO: renamed from: j */
    public AccountSettingsInterface f7229j;

    /* JADX INFO: renamed from: k */
    public AuthInterface f7230k;

    /* JADX INFO: renamed from: l */
    public AccountInformationInterface f7231l;

    /* JADX INFO: renamed from: m */
    public ThumbnailsInterface f7232m;

    /* JADX INFO: renamed from: n */
    public C8393d0 f7233n;

    /* JADX INFO: renamed from: o */
    public InterfaceC11138e.a f7234o;

    public C1673h(C8393d0 c8393d0, InterfaceC11138e.a aVar) {
        this.f7233n = c8393d0;
        this.f7234o = aVar;
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: a */
    public MetricsInterface mo9074a() {
        MetricsInterface metricsInterface = this.f7223d;
        if (metricsInterface != null) {
            return metricsInterface;
        }
        throw new RuntimeException("Metrics interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: b */
    public FriendsInterface mo9075b() {
        FriendsInterface friendsInterface = this.f7227h;
        if (friendsInterface != null) {
            return friendsInterface;
        }
        throw new RuntimeException("Friends interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: c */
    public PlatformChatInterface mo9076c() {
        PlatformChatInterface platformChatInterface = this.f7220a;
        if (platformChatInterface != null) {
            return platformChatInterface;
        }
        throw new RuntimeException("PlatformChat interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: d */
    public LocaleInterface mo9077d(C8393d0 c8393d0) {
        LocaleInterface localeInterface = (LocaleInterface) new C5941a("locale", C1672g.m9084c().f7208a).m26204e(c8393d0).m26203d(this.f7234o).build(LocaleInterface.class);
        if (localeInterface != null) {
            return localeInterface;
        }
        throw new RuntimeException("Locale interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: e */
    public NotificationAckInterface mo9078e(C1667b c1667b) {
        if (this.f7225f == null) {
            this.f7225f = (NotificationAckInterface) new C5941a("apis", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(NotificationAckInterface.class);
        }
        return this.f7225f;
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: f */
    public ThumbnailsInterface mo9079f() {
        ThumbnailsInterface thumbnailsInterface = this.f7232m;
        if (thumbnailsInterface != null) {
            return thumbnailsInterface;
        }
        throw new RuntimeException("Thumbnails interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: g */
    public NotificationsInterface mo9080g() {
        NotificationsInterface notificationsInterface = this.f7224e;
        if (notificationsInterface != null) {
            return notificationsInterface;
        }
        throw new RuntimeException("Notifications interface not initialized");
    }

    @Override // cl.InterfaceC1669d
    /* JADX INFO: renamed from: h */
    public AccountSettingsInterface mo9081h() {
        AccountSettingsInterface accountSettingsInterface = this.f7229j;
        if (accountSettingsInterface != null) {
            return accountSettingsInterface;
        }
        throw new RuntimeException("AccountSettings interface not initialized");
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC1669d m9092i(C1667b c1667b) {
        if (this.f7220a == null) {
            this.f7220a = (PlatformChatInterface) new C5941a("apis", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(PlatformChatInterface.class);
        }
        if (this.f7221b == null) {
            this.f7221b = (ChatInterface) new C5941a("chat", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(ChatInterface.class);
        }
        if (this.f7222c == null) {
            this.f7222c = (ClientSettingsInterface) new C5941a("clientsettings.api", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(ClientSettingsInterface.class);
        }
        if (this.f7223d == null) {
            this.f7223d = (MetricsInterface) new C5941a("metrics", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(MetricsInterface.class);
        }
        if (this.f7224e == null) {
            this.f7224e = (NotificationsInterface) new C5941a("notifications", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(NotificationsInterface.class);
        }
        if (this.f7226g == null) {
            this.f7226g = (LocaleInterface) new C5941a("locale", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(LocaleInterface.class);
        }
        if (this.f7227h == null) {
            this.f7227h = (FriendsInterface) new C5941a("friends", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(FriendsInterface.class);
        }
        if (this.f7228i == null) {
            this.f7228i = (TranslationsInterface) new C5941a("translations", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(TranslationsInterface.class);
        }
        if (this.f7229j == null) {
            this.f7229j = (AccountSettingsInterface) new C5941a("accountsettings", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(AccountSettingsInterface.class);
        }
        if (this.f7230k == null) {
            this.f7230k = (AuthInterface) new C5941a("auth", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(AuthInterface.class);
        }
        if (this.f7231l == null) {
            this.f7231l = (AccountInformationInterface) new C5941a("accountinformation", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(AccountInformationInterface.class);
        }
        if (this.f7232m == null) {
            this.f7232m = (ThumbnailsInterface) new C5941a("thumbnails", c1667b.f7208a).m26204e(this.f7233n).m26203d(this.f7234o).build(ThumbnailsInterface.class);
        }
        return this;
    }
}

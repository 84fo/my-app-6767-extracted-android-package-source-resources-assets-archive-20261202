package cl;

import com.roblox.platform.http.interfaces.AccountSettingsInterface;
import com.roblox.platform.http.interfaces.FriendsInterface;
import com.roblox.platform.http.interfaces.LocaleInterface;
import com.roblox.platform.http.interfaces.MetricsInterface;
import com.roblox.platform.http.interfaces.NotificationAckInterface;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.http.interfaces.PlatformChatInterface;
import com.roblox.platform.http.interfaces.ThumbnailsInterface;
import mv.C8393d0;

/* JADX INFO: renamed from: cl.d */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1669d {
    /* JADX INFO: renamed from: a */
    MetricsInterface mo9074a();

    /* JADX INFO: renamed from: b */
    FriendsInterface mo9075b();

    /* JADX INFO: renamed from: c */
    PlatformChatInterface mo9076c();

    /* JADX INFO: renamed from: d */
    LocaleInterface mo9077d(C8393d0 c8393d0);

    /* JADX INFO: renamed from: e */
    NotificationAckInterface mo9078e(C1667b c1667b);

    /* JADX INFO: renamed from: f */
    ThumbnailsInterface mo9079f();

    /* JADX INFO: renamed from: g */
    NotificationsInterface mo9080g();

    /* JADX INFO: renamed from: h */
    AccountSettingsInterface mo9081h();
}

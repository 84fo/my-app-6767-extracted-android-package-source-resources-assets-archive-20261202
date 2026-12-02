package com.roblox.client.pushnotification.ossettingsreporting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import dj.C3862h;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p104eh.C4247i0;
import p340ok.C9721q;
import p422rj.C10758r;
import p564xj.EnumC12869a;
import p564xj.EnumC12870b;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R(\u0010\u001a\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationOSSettingsBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Landroid/content/Intent;)Ljava/util/List;", BuildConfig.FLAVOR, "Ljava/util/Set;", "expectedActions", "Lcom/roblox/client/pushnotification/ossettingsreporting/b;", "b", "Lcom/roblox/client/pushnotification/ossettingsreporting/b;", "getNotificationWorkerScheduler$NativeShell_googleProdRelease", "()Lcom/roblox/client/pushnotification/ossettingsreporting/b;", "setNotificationWorkerScheduler$NativeShell_googleProdRelease", "(Lcom/roblox/client/pushnotification/ossettingsreporting/b;)V", "getNotificationWorkerScheduler$NativeShell_googleProdRelease$annotations", "notificationWorkerScheduler", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NotificationOSSettingsBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<String> expectedActions = C7223q0.m30234g("android.app.action.APP_BLOCK_STATE_CHANGED", "android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED", "android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3018b notificationWorkerScheduler = new C3019c();

    /* JADX INFO: renamed from: a */
    public final List<String> m15806a(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 452039370) {
                if (iHashCode == 806551504) {
                    if (action.equals("android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED") && (stringExtra = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_GROUP_ID")) != null) {
                        return C4247i0.f17455a.m20888b(context, stringExtra);
                    }
                    return null;
                }
                if (iHashCode == 1171977904 && action.equals("android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED") && (stringExtra2 = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_ID")) != null) {
                    return C7218o.m30201d(stringExtra2);
                }
                return null;
            }
            if (action.equals("android.app.action.APP_BLOCK_STATE_CHANGED")) {
                return C7218o.m30201d("notifications_enabled");
            }
        }
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (CollectionsKt.m30026W(this.expectedActions, intent.getAction())) {
            C1250b1.m6789g0(context);
            List<String> listM15806a = m15806a(context, intent);
            if (listM15806a == null) {
                return;
            }
            List<NameValuePair> listM42312l = C10758r.m42312l();
            Intrinsics.checkNotNullExpressionValue(listM42312l, "getNotificationSettings(...)");
            List<NameValuePair> list = listM42312l;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(list, 10)), 16));
            for (NameValuePair nameValuePair : list) {
                Pair pairM52708a = C13951s.m52708a(nameValuePair.getName(), nameValuePair.getValue());
                linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
            }
            long jM19735g = C3862h.m19727e().m19735g();
            if (jM19735g == -1) {
                C9721q.m38942b("NotificationOSSettingsBroadcastReceiver", "No valid user ID found.");
                return;
            }
            Set setM30226b = C7221p0.m30226b();
            Iterator<EnumC12869a> it = EnumC12869a.m49271b().iterator();
            while (it.hasNext()) {
                setM30226b.add(it.next().getId());
            }
            Iterator<EnumC12870b> it2 = EnumC12870b.m49275c().iterator();
            while (it2.hasNext()) {
                setM30226b.add(it2.next().getId());
            }
            setM30226b.add("notifications_enabled");
            setM30226b.add("post_notifications_permission_granted");
            Set setM30225a = C7221p0.m30225a(setM30226b);
            List<String> list2 = listM15806a;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (setM30225a.contains((String) it3.next())) {
                        InterfaceC3018b interfaceC3018b = this.notificationWorkerScheduler;
                        String mDeviceId = C1250b1.f5125t;
                        Intrinsics.checkNotNullExpressionValue(mDeviceId, "mDeviceId");
                        interfaceC3018b.mo15813a(context, linkedHashMap, listM15806a, mDeviceId, jM19735g);
                        return;
                    }
                }
            }
            C9721q.m38942b("NotificationOSSettingsBroadcastReceiver", "No relevant channel changes detected.");
        }
    }
}

package p104eh;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p235k2.C6959n;
import p261l2.C7418b;
import p340ok.C9718n;
import p564xj.EnumC12869a;
import p564xj.EnumC12870b;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: eh.i0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Leh/i0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)Ljava/util/Map;", "d", "(Landroid/content/Context;)Ljava/lang/String;", "channelId", "c", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "groupId", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4247i0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4247i0 f17455a = new C4247i0();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Map<String, String> m20885a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapM30110d = C7209j0.m30110d();
        mapM30110d.put("notifications_enabled", String.valueOf(C6959n.m29302g(context).m29305a()));
        if (Build.VERSION.SDK_INT >= 33) {
            mapM30110d.put("post_notifications_permission_granted", String.valueOf(C7418b.m30981a(context, "android.permission.POST_NOTIFICATIONS") == 0));
        }
        return C7209j0.m30109c(mapM30110d);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m20886c(@NotNull Context context, @NotNull String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Map mapM30110d = C7209j0.m30110d();
        Object systemService = context.getSystemService("notification");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = ((NotificationManager) systemService).getNotificationChannel(channelId);
        if (notificationChannel != null) {
            mapM30110d.put("enabled", Boolean.valueOf(notificationChannel.getImportance() > 0));
            mapM30110d.put("popup", Boolean.valueOf(notificationChannel.getImportance() >= 4));
            mapM30110d.put("lock_screen", Boolean.valueOf(notificationChannel.getLockscreenVisibility() != -1));
            mapM30110d.put("badge", Boolean.valueOf(notificationChannel.canShowBadge()));
            mapM30110d.put("sound", Boolean.valueOf(notificationChannel.getSound() != null));
            mapM30110d.put("vibration", Boolean.valueOf(notificationChannel.shouldVibrate()));
        }
        return C9718n.m38938c(C7209j0.m30109c(mapM30110d));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m20887d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Set setM30226b = C7221p0.m30226b();
        Iterator<EnumC12869a> it = EnumC12869a.m49271b().iterator();
        while (it.hasNext()) {
            setM30226b.add(it.next().getId());
        }
        Iterator<EnumC12870b> it2 = EnumC12870b.m49275c().iterator();
        while (it2.hasNext()) {
            setM30226b.add(it2.next().getId());
        }
        Set setM30225a = C7221p0.m30225a(setM30226b);
        List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
        Intrinsics.checkNotNullExpressionValue(notificationChannels, "getNotificationChannels(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : notificationChannels) {
            if (setM30225a.contains(((NotificationChannel) obj).getId())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(arrayList, 10)), 16));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            NotificationChannel notificationChannel = (NotificationChannel) obj2;
            String id2 = notificationChannel.getId();
            String id3 = notificationChannel.getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            Pair pairM52708a = C13951s.m52708a(id2, m20886c(context, id3));
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        return C9718n.m38938c(linkedHashMap);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> m20888b(@NotNull Context context, @NotNull String groupId) {
        ArrayList arrayList;
        List<NotificationChannel> channels;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (Build.VERSION.SDK_INT < 28) {
            return C7220p.m30215k();
        }
        Object systemService = context.getSystemService("notification");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannelGroup notificationChannelGroup = ((NotificationManager) systemService).getNotificationChannelGroup(groupId);
        if (notificationChannelGroup == null || (channels = notificationChannelGroup.getChannels()) == null) {
            arrayList = null;
        } else {
            List<NotificationChannel> list = channels;
            arrayList = new ArrayList(C7222q.m30228u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((NotificationChannel) it.next()).getId());
            }
        }
        return arrayList == null ? C7220p.m30215k() : arrayList;
    }
}

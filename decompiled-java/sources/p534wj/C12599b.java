package p534wj;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p235k2.C6959n;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wj.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u0010J\u001f\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lwj/b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Landroid/app/NotificationChannel;", "channels", BuildConfig.FLAVOR, "logicalId", "g", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/roblox/client/pushnotification/v2/model/PayloadNotificationChannel;", "descriptor", "d", "(Landroid/content/Context;Lcom/roblox/client/pushnotification/v2/model/PayloadNotificationChannel;)Ljava/lang/String;", "Lk2/n;", "notificationManager", "e", "(Lk2/n;Ljava/lang/String;)Ljava/util/List;", "installed", "f", "(Ljava/lang/String;Ljava/util/List;)Landroid/app/NotificationChannel;", BuildConfig.FLAVOR, "keepVersion", BuildConfig.FLAVOR, "c", "(Lk2/n;Ljava/lang/String;Ljava/util/List;I)V", "registeredChannelId", "importance", "b", "(Landroid/content/Context;Lcom/roblox/client/pushnotification/v2/model/PayloadNotificationChannel;Ljava/lang/String;I)V", "h", "channel", "a", "(Landroid/app/NotificationChannel;Lcom/roblox/client/pushnotification/v2/model/PayloadNotificationChannel;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12599b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12599b f46054a = new C12599b();

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m48218d(@NotNull Context context, @NotNull PayloadNotificationChannel descriptor) {
        Integer numM15829c;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String id2 = descriptor.getId();
        Integer version = descriptor.getVersion();
        if (id2 == null || id2.length() == 0 || version == null) {
            return id2 == null ? BuildConfig.FLAVOR : id2;
        }
        C6959n c6959nM29302g = C6959n.m29302g(context);
        Intrinsics.checkNotNullExpressionValue(c6959nM29302g, "from(...)");
        C12599b c12599b = f46054a;
        List<NotificationChannel> listM48223e = c12599b.m48223e(c6959nM29302g, id2);
        NotificationChannel notificationChannelM48224f = c12599b.m48224f(id2, listM48223e);
        if (notificationChannelM48224f != null) {
            PayloadNotificationChannel.Companion companion = PayloadNotificationChannel.INSTANCE;
            String id3 = notificationChannelM48224f.getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            numM15829c = companion.m15829c(id2, id3);
        } else {
            numM15829c = null;
        }
        if (notificationChannelM48224f != null && numM15829c != null && numM15829c.intValue() >= version.intValue()) {
            c12599b.m48222c(c6959nM29302g, id2, listM48223e, numM15829c.intValue());
            String id4 = notificationChannelM48224f.getId();
            Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
            return id4;
        }
        if (notificationChannelM48224f == null || notificationChannelM48224f.getImportance() != 0) {
            Integer androidImportance = descriptor.getAndroidImportance();
            iIntValue = androidImportance != null ? androidImportance.intValue() : 3;
        } else {
            iIntValue = 0;
        }
        String strM15827a = PayloadNotificationChannel.INSTANCE.m15827a(id2, version.intValue());
        c12599b.m48221b(context, descriptor, strM15827a, iIntValue);
        c12599b.m48222c(c6959nM29302g, id2, listM48223e, version.intValue());
        return strM15827a;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final String m48219g(@NotNull List<NotificationChannel> channels, @Nullable String logicalId) {
        Object next;
        Intrinsics.checkNotNullParameter(channels, "channels");
        if (logicalId != null && logicalId.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (NotificationChannel notificationChannel : channels) {
                PayloadNotificationChannel.Companion companion = PayloadNotificationChannel.INSTANCE;
                String id2 = notificationChannel.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                Integer numM15829c = companion.m15829c(logicalId, id2);
                Pair pairM52708a = (numM15829c == null || numM15829c.intValue() < 1) ? null : C13951s.m52708a(numM15829c, notificationChannel.getId());
                if (pairM52708a != null) {
                    arrayList.add(pairM52708a);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).m30000c()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).m30000c()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair = (Pair) next;
            if (pair != null) {
                return (String) pair.m30001d();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m48220a(NotificationChannel channel, PayloadNotificationChannel descriptor) {
        String lowerCase;
        String sound = descriptor.getSound();
        if (sound != null) {
            lowerCase = sound.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.m30301c(lowerCase, PayloadNotificationChannel.SOUND_NONE) || Intrinsics.m30301c(lowerCase, BuildConfig.FLAVOR)) {
            channel.setSound(null, null);
        }
        Boolean vibration = descriptor.getVibration();
        if (vibration != null) {
            boolean zBooleanValue = vibration.booleanValue();
            channel.enableVibration(zBooleanValue);
            if (!zBooleanValue) {
                channel.setVibrationPattern(null);
            }
        }
        Boolean badge = descriptor.getBadge();
        if (badge != null) {
            channel.setShowBadge(badge.booleanValue());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m48221b(Context context, PayloadNotificationChannel descriptor, String registeredChannelId, int importance) {
        NotificationChannel notificationChannel = new NotificationChannel(registeredChannelId, descriptor.getName(), importance);
        String description = descriptor.getDescription();
        if (description != null && description.length() != 0) {
            notificationChannel.setDescription(descriptor.getDescription());
        }
        String strM48225h = m48225h(context, descriptor);
        if (strM48225h != null) {
            notificationChannel.setGroup(strM48225h);
        }
        m48220a(notificationChannel, descriptor);
        C6959n.m29302g(context).m29308d(notificationChannel);
    }

    /* JADX INFO: renamed from: c */
    public final void m48222c(C6959n notificationManager, String logicalId, List<NotificationChannel> installed, int keepVersion) {
        for (NotificationChannel notificationChannel : installed) {
            PayloadNotificationChannel.Companion companion = PayloadNotificationChannel.INSTANCE;
            String id2 = notificationChannel.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            Integer numM15829c = companion.m15829c(logicalId, id2);
            if (numM15829c != null && numM15829c.intValue() < keepVersion) {
                notificationManager.m29310f(notificationChannel.getId());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX INFO: renamed from: e */
    public final List<NotificationChannel> m48223e(C6959n notificationManager, String logicalId) {
        List<NotificationChannel> listM29314l = notificationManager.m29314l();
        Intrinsics.checkNotNullExpressionValue(listM29314l, "getNotificationChannels(...)");
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : listM29314l) {
            if (notificationChannel != null) {
                PayloadNotificationChannel.Companion companion = PayloadNotificationChannel.INSTANCE;
                String id2 = notificationChannel.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                if (companion.m15829c(logicalId, id2) == null) {
                    notificationChannel = null;
                }
            } else {
                notificationChannel = null;
            }
            if (notificationChannel != null) {
                arrayList.add(notificationChannel);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final NotificationChannel m48224f(String logicalId, List<NotificationChannel> installed) {
        Object obj;
        Iterator<T> it = installed.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                PayloadNotificationChannel.Companion companion = PayloadNotificationChannel.INSTANCE;
                String id2 = ((NotificationChannel) next).getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                Integer numM15829c = companion.m15829c(logicalId, id2);
                int iIntValue = numM15829c != null ? numM15829c.intValue() : 0;
                do {
                    Object next2 = it.next();
                    PayloadNotificationChannel.Companion companion2 = PayloadNotificationChannel.INSTANCE;
                    String id3 = ((NotificationChannel) next2).getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    Integer numM15829c2 = companion2.m15829c(logicalId, id3);
                    int iIntValue2 = numM15829c2 != null ? numM15829c2.intValue() : 0;
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (NotificationChannel) obj;
    }

    /* JADX INFO: renamed from: h */
    public final String m48225h(Context context, PayloadNotificationChannel descriptor) {
        String groupId = descriptor.getGroupId();
        if (groupId != null && groupId.length() != 0) {
            C6959n c6959nM29302g = C6959n.m29302g(context);
            Intrinsics.checkNotNullExpressionValue(c6959nM29302g, "from(...)");
            if (c6959nM29302g.m29312j(groupId) != null) {
                return groupId;
            }
            String groupName = descriptor.getGroupName();
            if (groupName != null && groupName.length() != 0) {
                c6959nM29302g.m29309e(new NotificationChannelGroup(groupId, groupName));
                return groupId;
            }
        }
        return null;
    }
}

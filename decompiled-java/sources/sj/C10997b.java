package sj;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p235k2.C6956k;
import p235k2.C6959n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sj.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lsj/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "groupId", "dismissedTag", BuildConfig.FLAVOR, "dismissedId", "Lk2/n;", "notificationManager", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILk2/n;)V", "Landroid/service/notification/StatusBarNotification;", "sbn", BuildConfig.FLAVOR, "a", "(Landroid/service/notification/StatusBarNotification;Ljava/lang/String;Ljava/lang/String;I)Z", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10997b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10997b f40661a = new C10997b();

    /* JADX INFO: renamed from: b */
    public static final void m43313b(@NotNull Context context, @NotNull String groupId, @NotNull String dismissedTag, int dismissedId, @NotNull C6959n notificationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(dismissedTag, "dismissedTag");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        if (groupId.length() == 0) {
            return;
        }
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager2 = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager2 == null) {
            return;
        }
        StatusBarNotification[] activeNotifications = notificationManager2.getActiveNotifications();
        if (activeNotifications != null) {
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                C10997b c10997b = f40661a;
                Intrinsics.checkNotNull(statusBarNotification);
                if (c10997b.m43314a(statusBarNotification, groupId, dismissedTag, dismissedId)) {
                    return;
                }
            }
        }
        notificationManager.m29307c("summary_" + groupId, 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m43314a(StatusBarNotification sbn, String groupId, String dismissedTag, int dismissedId) {
        Notification notification = sbn.getNotification();
        if (notification == null) {
            return false;
        }
        return ((Intrinsics.m30301c(sbn.getTag(), dismissedTag) && sbn.getId() == dismissedId) || !Intrinsics.m30301c(C6956k.m29155b(notification), groupId) || C6956k.m29156c(notification)) ? false : true;
    }
}

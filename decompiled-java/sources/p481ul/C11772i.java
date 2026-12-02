package p481ul;

import android.R;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import androidx.core.graphics.drawable.IconCompat;
import bh.C1303r0;
import bh.C1326z;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p235k2.C6956k;
import p235k2.C6959n;
import p235k2.C6963r;
import p261l2.C7418b;
import p340ok.C9721q;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ul.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u001c\u0010,\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00061"}, m29992d2 = {"Lul/i;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;)V", "Lul/a;", "call", "j", "(Landroid/content/Context;Lul/a;)V", "i", "Landroid/content/Intent;", "b", "(Landroid/content/Context;)Landroid/content/Intent;", "Landroid/app/Notification;", "e", "(Landroid/content/Context;Lul/a;)Landroid/app/Notification;", "g", "Lk2/r;", "c", "(Landroid/content/Context;Lul/a;)Lk2/r;", "intent", "Landroid/app/PendingIntent;", "a", "(Landroid/content/Context;Lul/a;Landroid/content/Intent;)Landroid/app/PendingIntent;", "Landroid/content/ComponentName;", "activity", BuildConfig.FLAVOR, "f", "(Landroid/content/Context;Landroid/content/ComponentName;)Z", BuildConfig.FLAVOR, "notificationId", "notification", "h", "(Landroid/content/Context;ILandroid/app/Notification;)V", BuildConfig.FLAVOR, "[J", "VIBRATION_PATTERN", "Landroid/media/AudioAttributes;", "kotlin.jvm.PlatformType", "Landroid/media/AudioAttributes;", "RINGTONE_ATTRIBUTES", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Ljava/util/Set;", "postedRings", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11772i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11772i f43130a = new C11772i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final long[] VIBRATION_PATTERN = {0, 1000, 1000};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final AudioAttributes RINGTONE_ATTRIBUTES = new AudioAttributes.Builder().setUsage(6).setContentType(4).build();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> postedRings = new LinkedHashSet();

    /* JADX INFO: renamed from: ul.i$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f43134a;

        static {
            int[] iArr = new int[EnumC11774j.values().length];
            try {
                iArr[EnumC11774j.RINGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11774j.ONGOING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11774j.ENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11774j.MISSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f43134a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final PendingIntent m45598a(Context context, ActiveCall call, Intent intent) {
        PendingIntent activity = PendingIntent.getActivity(context, call.getNotificationId(), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Intent m45599b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentM6953i = C1326z.m6945h().m6953i(context);
        ComponentName component = intentM6953i.getComponent();
        if (component != null && f43130a.m45603f(context, component)) {
            Intent intentAddFlags = intentM6953i.addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            return intentAddFlags;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            launchIntentForPackage = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(context.getPackageName());
        }
        Intent intentAddFlags2 = launchIntentForPackage.addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
        return intentAddFlags2;
    }

    /* JADX INFO: renamed from: c */
    public final C6963r m45600c(Context context, ActiveCall call) {
        C6963r.c cVarM29357d = new C6963r.c().m29359f(C11758b.m45574a(context, call.getCallerName())).m29357d(true);
        Bitmap callerAvatar = call.getCallerAvatar();
        C6963r c6963rM29354a = cVarM29357d.m29356c(callerAvatar != null ? IconCompat.m1931c(callerAvatar) : null).m29354a();
        Intrinsics.checkNotNullExpressionValue(c6963rM29354a, "build(...)");
        return c6963rM29354a;
    }

    /* JADX INFO: renamed from: d */
    public final void m45601d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("roblox_calls_ringing", context.getString(C1303r0.f5472l1), 4);
        notificationChannel.setSound(Settings.System.DEFAULT_RINGTONE_URI, RINGTONE_ATTRIBUTES);
        notificationChannel.enableVibration(true);
        notificationChannel.setVibrationPattern(VIBRATION_PATTERN);
        notificationChannel.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(notificationChannel);
        notificationManager.createNotificationChannel(new NotificationChannel("roblox_calls_missed", context.getString(C1303r0.f5490r1), 3));
    }

    /* JADX INFO: renamed from: e */
    public final Notification m45602e(Context context, ActiveCall call) {
        C6963r c6963rM45600c = m45600c(context, call);
        C11776k.Companion bVar = C11776k.INSTANCE;
        C6956k.g gVarM29226h = C6956k.g.m29226h(c6963rM45600c, bVar.m45612a(context, C11776k.a.DECLINE, call), bVar.m45612a(context, C11776k.a.ANSWER, call));
        Intrinsics.checkNotNullExpressionValue(gVarM29226h, "forIncomingCall(...)");
        PendingIntent pendingIntentM45598a = m45598a(context, call, ActivityC11781m0.INSTANCE.m45623a(context, call.getCallId()));
        C6956k.f fVarM29213r = new C6956k.f(context, "roblox_calls_ringing").m29189C(R.drawable.sym_action_call).m29191E(gVarM29226h).m29203h("call").m29187A(1).m29195I(1).m29220y(true).m29221z(true).m29207l(pendingIntentM45598a).m29213r(pendingIntentM45598a, true);
        Bundle bundle = new Bundle();
        bundle.putString("com.roblox.protocols.calling.CALL_ID", call.getCallId());
        Notification notificationM29200d = fVarM29213r.m29199c(bundle).m29200d();
        Intrinsics.checkNotNullExpressionValue(notificationM29200d, "build(...)");
        notificationM29200d.flags |= 4;
        return notificationM29200d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m45603f(Context context, ComponentName activity) {
        ActivityManager activityManager;
        Object objM52691b;
        if (Build.VERSION.SDK_INT < 29 || (activityManager = (ActivityManager) context.getSystemService(ActivityManager.class)) == null) {
            return false;
        }
        List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
        Intrinsics.checkNotNullExpressionValue(appTasks, "getAppTasks(...)");
        List<ActivityManager.AppTask> list = appTasks;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (ActivityManager.AppTask appTask : list) {
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(appTask.getTaskInfo());
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            if (C13946n.m52696g(objM52691b)) {
                objM52691b = null;
            }
            ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) objM52691b;
            if (recentTaskInfo != null && recentTaskInfo.isRunning && (Intrinsics.m30301c(recentTaskInfo.baseActivity, activity) || Intrinsics.m30301c(recentTaskInfo.topActivity, activity))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final Notification m45604g(Context context, ActiveCall call) {
        Notification notificationM29200d = new C6956k.f(context, "roblox_calls_missed").m29189C(R.drawable.sym_call_missed).m29203h("missed_call").m29209n(context.getString(C1303r0.f5433Y)).m29208m(context.getString(C1303r0.f5438a0, C11758b.m45574a(context, call.getCallerName()))).m29216u(call.getCallerAvatar()).m29207l(m45598a(context, call, m45599b(context))).m29202g(true).m29200d();
        Intrinsics.checkNotNullExpressionValue(notificationM29200d, "build(...)");
        return notificationM29200d;
    }

    /* JADX INFO: renamed from: h */
    public final void m45605h(Context context, int notificationId, Notification notification) {
        if (Build.VERSION.SDK_INT < 33 || C7418b.m30981a(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            C6959n.m29302g(context).m29315m(notificationId, notification);
        } else {
            C9721q.m38951k("CallNotifications", "POST_NOTIFICATIONS not granted; call notification not shown");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m45606i() {
        postedRings.clear();
    }

    /* JADX INFO: renamed from: j */
    public final void m45607j(@NotNull Context context, @NotNull ActiveCall call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(call, "call");
        if (call.getPhase() != EnumC11774j.RINGING) {
            postedRings.remove(call.getCallId());
        }
        int i10 = a.f43134a[call.getPhase().ordinal()];
        if (i10 == 1) {
            if (call.m45571l() && postedRings.add(call.getCallId())) {
                m45605h(context, call.getNotificationId(), m45602e(context, call));
                return;
            }
            return;
        }
        if (i10 == 2 || i10 == 3) {
            C6959n.m29302g(context).m29306b(call.getNotificationId());
        } else {
            if (i10 != 4) {
                throw new C13944l();
            }
            m45605h(context, call.getNotificationId(), m45604g(context, call));
        }
    }
}

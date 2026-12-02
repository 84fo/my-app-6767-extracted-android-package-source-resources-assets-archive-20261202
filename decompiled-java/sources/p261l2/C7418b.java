package p261l2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.concurrent.Executor;
import p235k2.C6959n;
import p299n2.C8591h;
import p467u2.C11585h;
import p549x2.C12773b;

/* JADX INFO: renamed from: l2.b */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C7418b {

    /* JADX INFO: renamed from: a */
    public static final Object f28530a = new Object();

    /* JADX INFO: renamed from: l2.b$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Drawable m30998a(Context context, int i10) {
            return context.getDrawable(i10);
        }

        /* JADX INFO: renamed from: b */
        public static File m30999b(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* JADX INFO: renamed from: l2.b$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m31000a(Context context, int i10) {
            return context.getColor(i10);
        }

        /* JADX INFO: renamed from: b */
        public static <T> T m31001b(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }
    }

    /* JADX INFO: renamed from: l2.b$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static Context m31002a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }

        /* JADX INFO: renamed from: b */
        public static File m31003b(Context context) {
            return context.getDataDir();
        }
    }

    /* JADX INFO: renamed from: l2.b$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Intent m31004a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return ((i10 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, C7418b.m30992l(context), handler);
        }

        /* JADX INFO: renamed from: b */
        public static ComponentName m31005b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* JADX INFO: renamed from: l2.b$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static Executor m31006a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* JADX INFO: renamed from: l2.b$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static Intent m31007a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m30981a(Context context, String str) {
        C12773b.m48575d(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return C6959n.m29302g(context).m29305a() ? 0 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static Context m30982b(Context context) {
        return c.m31002a(context);
    }

    /* JADX INFO: renamed from: c */
    public static int m30983c(Context context, int i10) {
        return b.m31000a(context, i10);
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m30984d(Context context, int i10) {
        return C8591h.m35375d(context.getResources(), i10, context.getTheme());
    }

    /* JADX INFO: renamed from: e */
    public static File m30985e(Context context) {
        return c.m31003b(context);
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m30986f(Context context, int i10) {
        return a.m30998a(context, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static File[] m30987g(Context context) {
        return context.getExternalCacheDirs();
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public static File[] m30988h(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    /* JADX INFO: renamed from: i */
    public static Executor m30989i(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? e.m31006a(context) : C11585h.m44984a(new Handler(context.getMainLooper()));
    }

    /* JADX INFO: renamed from: j */
    public static File m30990j(Context context) {
        return a.m30999b(context);
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m30991k(Context context, Class<T> cls) {
        return (T) b.m31001b(context, cls);
    }

    /* JADX INFO: renamed from: l */
    public static String m30992l(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (C7423g.m31017b(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (C7423g.m31017b(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    /* JADX INFO: renamed from: m */
    public static Intent m30993m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        return m30994n(context, broadcastReceiver, intentFilter, null, null, i10);
    }

    /* JADX INFO: renamed from: n */
    public static Intent m30994n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
        int i11 = i10 & 1;
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i11 != 0) {
            i10 |= 2;
        }
        int i12 = i10;
        int i13 = i12 & 2;
        if (i13 == 0 && (i12 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i13 == 0 || (i12 & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? f.m31007a(context, broadcastReceiver, intentFilter, str, handler, i12) : d.m31004a(context, broadcastReceiver, intentFilter, str, handler, i12);
        }
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m30995o(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public static void m30996p(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    /* JADX INFO: renamed from: q */
    public static void m30997q(Context context, Intent intent) {
        d.m31005b(context, intent);
    }
}

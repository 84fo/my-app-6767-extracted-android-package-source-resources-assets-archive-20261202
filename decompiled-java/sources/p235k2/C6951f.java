package p235k2;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: renamed from: k2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6951f {

    /* JADX INFO: renamed from: k2.f$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static <T> T m29138a(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        /* JADX INFO: renamed from: b */
        public static int m29139b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        /* JADX INFO: renamed from: c */
        public static String m29140c(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* JADX INFO: renamed from: k2.f$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m29141a(AppOpsManager appOpsManager, String str, int i10, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i10, str2);
        }

        /* JADX INFO: renamed from: b */
        public static String m29142b(Context context) {
            return context.getOpPackageName();
        }

        /* JADX INFO: renamed from: c */
        public static AppOpsManager m29143c(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m29135a(Context context, int i10, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m29136b(context, str, str2);
        }
        AppOpsManager appOpsManagerM29143c = b.m29143c(context);
        int iM29141a = b.m29141a(appOpsManagerM29143c, str, Binder.getCallingUid(), str2);
        return iM29141a != 0 ? iM29141a : b.m29141a(appOpsManagerM29143c, str, i10, b.m29142b(context));
    }

    /* JADX INFO: renamed from: b */
    public static int m29136b(Context context, String str, String str2) {
        return a.m29139b((AppOpsManager) a.m29138a(context, AppOpsManager.class), str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m29137c(String str) {
        return a.m29140c(str);
    }
}

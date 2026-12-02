package p501v9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;
import p261l2.C7418b;
import p555x9.C12811c;

/* JADX INFO: renamed from: v9.q */
/* JADX INFO: loaded from: classes.dex */
public class C12011q {

    /* JADX INFO: renamed from: a */
    public static final int f44021a;

    /* JADX INFO: renamed from: b */
    public static final Method f44022b;

    /* JADX INFO: renamed from: c */
    public static final Method f44023c;

    /* JADX INFO: renamed from: d */
    public static final Method f44024d;

    /* JADX INFO: renamed from: e */
    public static final Method f44025e;

    /* JADX INFO: renamed from: f */
    public static final Method f44026f;

    /* JADX INFO: renamed from: g */
    public static final Method f44027g;

    /* JADX INFO: renamed from: h */
    public static final Method f44028h;

    /* JADX INFO: renamed from: i */
    public static final Method f44029i;

    /* JADX INFO: renamed from: j */
    public static Boolean f44030j;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class cls = Integer.TYPE;
        f44021a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f44022b = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f44023c = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f44024d = method3;
        try {
            method4 = WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        f44025e = method4;
        try {
            method5 = WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
            method5 = null;
        }
        f44026f = method5;
        if (C12007m.m46561h()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception e10) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e10);
                method6 = null;
            }
        } else {
            method6 = null;
        }
        f44027g = method6;
        if (C12007m.m46561h()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e11) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e11);
                method7 = null;
            }
        } else {
            method7 = null;
        }
        f44028h = method7;
        if (C12007m.m46561h()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", null);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
                method8 = null;
            }
        } else {
            method8 = null;
        }
        f44029i = method8;
        f44030j = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m46570a(@NonNull WorkSource workSource, int i10, @NonNull String str) {
        Method method = f44023c;
        if (method != null) {
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            try {
                method.invoke(workSource, Integer.valueOf(i10), str);
                return;
            } catch (Exception e10) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                return;
            }
        }
        Method method2 = f44022b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i10));
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static WorkSource m46571b(@NonNull Context context, @NonNull String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoM49086c = C12811c.m49091a(context).m49086c(str, 0);
                if (applicationInfoM49086c == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i10 = applicationInfoM49086c.uid;
                WorkSource workSource = new WorkSource();
                m46570a(workSource, i10, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized boolean m46572c(@NonNull Context context) {
        Boolean bool = f44030j;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z10 = C7418b.m30981a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        f44030j = Boolean.valueOf(z10);
        return z10;
    }
}

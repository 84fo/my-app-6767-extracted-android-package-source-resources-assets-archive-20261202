package p501v9;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.SideEffectFree;
import p242k9.C7054j;

/* JADX INFO: renamed from: v9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C12003i {

    /* JADX INFO: renamed from: a */
    public static Boolean f44011a;

    /* JADX INFO: renamed from: b */
    public static Boolean f44012b;

    /* JADX INFO: renamed from: c */
    public static Boolean f44013c;

    /* JADX INFO: renamed from: d */
    public static Boolean f44014d;

    @SideEffectFree
    /* JADX INFO: renamed from: a */
    public static boolean m46541a(@NonNull Context context) {
        return m46548h(context.getPackageManager());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46542b() {
        int i10 = C7054j.f27750a;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    /* JADX INFO: renamed from: c */
    public static boolean m46543c(@NonNull Context context) {
        return m46545e(context.getPackageManager());
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: d */
    public static boolean m46544d(@NonNull Context context) {
        if (m46543c(context) && !C12007m.m46559f()) {
            return true;
        }
        if (m46546f(context)) {
            return !C12007m.m46560g() || C12007m.m46563j();
        }
        return false;
    }

    @SideEffectFree
    /* JADX INFO: renamed from: e */
    public static boolean m46545e(@NonNull PackageManager packageManager) {
        if (f44011a == null) {
            f44011a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f44011a.booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m46546f(@NonNull Context context) {
        if (f44012b == null) {
            f44012b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f44012b.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m46547g(@NonNull Context context) {
        if (f44013c == null) {
            f44013c = Boolean.valueOf(C12007m.m46560g() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f44013c.booleanValue();
    }

    @SideEffectFree
    /* JADX INFO: renamed from: h */
    public static boolean m46548h(@NonNull PackageManager packageManager) {
        if (f44014d == null) {
            boolean z10 = false;
            if (C12007m.m46560g() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f44014d = Boolean.valueOf(z10);
        }
        return f44014d.booleanValue();
    }
}

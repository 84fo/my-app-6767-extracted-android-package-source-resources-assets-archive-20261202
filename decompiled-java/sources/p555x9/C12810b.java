package p555x9;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import p501v9.C12007m;

/* JADX INFO: renamed from: x9.b */
/* JADX INFO: loaded from: classes.dex */
public class C12810b {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Context f47043a;

    public C12810b(@NonNull Context context) {
        this.f47043a = context;
    }

    /* JADX INFO: renamed from: a */
    public int m49084a(@NonNull String str) {
        return this.f47043a.checkCallingOrSelfPermission(str);
    }

    /* JADX INFO: renamed from: b */
    public int m49085b(@NonNull String str, @NonNull String str2) {
        return this.f47043a.getPackageManager().checkPermission(str, str2);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public ApplicationInfo m49086c(@NonNull String str, int i10) {
        return this.f47043a.getPackageManager().getApplicationInfo(str, i10);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public CharSequence m49087d(@NonNull String str) {
        Context context = this.f47043a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public PackageInfo m49088e(@NonNull String str, int i10) {
        return this.f47043a.getPackageManager().getPackageInfo(str, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m49089f() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return C12809a.m49083a(this.f47043a);
        }
        if (!C12007m.m46560g()) {
            return false;
        }
        Context context = this.f47043a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m49090g(int i10, @NonNull String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f47043a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i10, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}

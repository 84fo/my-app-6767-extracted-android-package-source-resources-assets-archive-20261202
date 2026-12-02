package p242k9;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p329o9.C9125a1;
import p329o9.C9177s;
import p501v9.C12003i;
import p501v9.C12010p;
import p501v9.C12012r;
import p555x9.C12811c;

/* JADX INFO: renamed from: k9.j */
/* JADX INFO: loaded from: classes.dex */
public class C7054j {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public static final int f27750a = 12451000;

    /* JADX INFO: renamed from: c */
    public static boolean f27752c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f27753d = false;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final AtomicBoolean f27751b = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    public static final AtomicBoolean f27754e = new AtomicBoolean();

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m29568a(@NonNull Context context, int i10) throws C7048g, C7050h {
        int iMo29541h = C7046f.m29562f().mo29541h(context, i10);
        if (iMo29541h != 0) {
            Intent intentMo29537b = C7046f.m29562f().mo29537b(context, iMo29541h, "e");
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo29541h).length() + 46);
            sb2.append("GooglePlayServices not available due to error ");
            sb2.append(iMo29541h);
            Log.e("GooglePlayServicesUtil", sb2.toString());
            if (intentMo29537b != null) {
                throw new C7050h(iMo29541h, "Google Play Services not available", intentMo29537b);
            }
            throw new C7048g(iMo29541h);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static int m29569b(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: c */
    public static String m29570c(int i10) {
        return C7038b.m29524G3(i10);
    }

    /* JADX INFO: renamed from: d */
    public static Resources m29571d(@NonNull Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m29572e(@NonNull Context context) {
        try {
            if (!f27753d) {
                PackageInfo packageInfoM49088e = C12811c.m49091a(context).m49088e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                C7056k.m29579a(context);
                if (packageInfoM49088e == null || C7056k.m29580d(packageInfoM49088e, false) || !C7056k.m29580d(packageInfoM49088e, true)) {
                    f27752c = false;
                } else {
                    f27752c = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e10);
        } finally {
            f27753d = true;
        }
        return f27752c || !C12003i.m46542b();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Deprecated
    /* JADX INFO: renamed from: f */
    public static int m29573f(@NonNull Context context, int i10) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        try {
            context.getResources().getString(C7058l.f27762a);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f27754e.get()) {
            int iM37396a = C9125a1.m37396a(context);
            if (iM37396a == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (iM37396a != f27750a) {
                throw new GooglePlayServicesIncorrectManifestValueException(iM37396a);
            }
        }
        boolean z10 = (C12003i.m46544d(context) || C12003i.m46547g(context)) ? false : true;
        C9177s.m37496a(i10 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z10) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
            C7056k.m29579a(context);
            if (!C7056k.m29580d(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            } else {
                if (!z10) {
                    if (z10) {
                    }
                    if (C12012r.m46573a(packageInfo2.versionCode) < C12012r.m46573a(i10)) {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (applicationInfo.enabled) {
                            return 0;
                        }
                        return 3;
                    }
                    int i11 = packageInfo2.versionCode;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i10).length() + 11 + String.valueOf(i11).length());
                    sb2.append("Google Play services out of date for ");
                    sb2.append(packageName);
                    sb2.append(".  Requires ");
                    sb2.append(i10);
                    sb2.append(" but found ");
                    sb2.append(i11);
                    Log.w("GooglePlayServicesUtil", sb2.toString());
                    return 2;
                }
                C9177s.m37507l(packageInfo);
                if (!C7056k.m29580d(packageInfo, true)) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                } else {
                    if (z10 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        if (C12012r.m46573a(packageInfo2.versionCode) < C12012r.m46573a(i10)) {
                            applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e10) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e10);
                                    return 1;
                                }
                            }
                            if (applicationInfo.enabled) {
                                return 3;
                            }
                            return 0;
                        }
                        int i12 = packageInfo2.versionCode;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i10).length() + 11 + String.valueOf(i12).length());
                        sb3.append("Google Play services out of date for ");
                        sb3.append(packageName);
                        sb3.append(".  Requires ");
                        sb3.append(i10);
                        sb3.append(" but found ");
                        sb3.append(i12);
                        Log.w("GooglePlayServicesUtil", sb3.toString());
                        return 2;
                    }
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                }
            }
            return 9;
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
            return 1;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static boolean m29574g(@NonNull Context context, int i10) {
        if (i10 == 18) {
            return true;
        }
        if (i10 == 1) {
            return m29578k(context, "com.google.android.gms");
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m29575h(@NonNull Context context) {
        Object systemService = context.getSystemService("user");
        C9177s.m37507l(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static boolean m29576i(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 9;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static boolean m29577j(@NonNull Context context, int i10, @NonNull String str) {
        return C12010p.m46569b(context, i10, str);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m29578k(Context context, String str) throws PackageManager.NameNotFoundException {
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
            if (zEquals) {
                return applicationInfo.enabled;
            }
            return applicationInfo.enabled && !m29575h(context);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
    }
}

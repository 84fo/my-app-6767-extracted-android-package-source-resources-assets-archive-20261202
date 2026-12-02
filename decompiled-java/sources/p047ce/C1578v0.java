package p047ce;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import de.C3758q1;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ce.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1578v0 {

    /* JADX INFO: renamed from: c */
    public static final C3758q1 f6499c = new C3758q1("SplitInstallInfoProvider");

    /* JADX INFO: renamed from: a */
    public final Context f6500a;

    /* JADX INFO: renamed from: b */
    public final String f6501b;

    public C1578v0(Context context, String str) {
        this.f6500a = context;
        this.f6501b = str;
    }

    /* JADX INFO: renamed from: b */
    public static String m8325b(String str) {
        return str.startsWith("config.") ? BuildConfig.FLAVOR : str.split("\\.config\\.", 2)[0];
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8326e(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    /* JADX INFO: renamed from: f */
    public static final Set m8327f(PackageInfo packageInfo) {
        HashSet hashSet = new HashSet();
        for (String str : m8328h(packageInfo)) {
            if (!m8326e(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: h */
    public static final Set m8328h(PackageInfo packageInfo) {
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet = new HashSet();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                f6499c.m19366a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove(BuildConfig.FLAVOR);
                hashSet.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            f6499c.m19366a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet, strArr);
        } else {
            f6499c.m19366a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        InterfaceC1574t0 interfaceC1574t0M8322a = C1576u0.m8322a();
        if (interfaceC1574t0M8322a != null) {
            hashSet.addAll(interfaceC1574t0M8322a.zza());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final C1562n0 m8329a(Bundle bundle) {
        if (bundle == null) {
            f6499c.m19370e("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i10 = bundle.getInt("com.android.vending.splits");
        if (i10 == 0) {
            f6499c.m19370e("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            C1562n0 c1562n0M8303a = C1544e0.m8303a(this.f6500a.getResources().getXml(i10), new C1558l0());
            if (c1562n0M8303a == null) {
                f6499c.m19370e("Can't parse languages metadata.", new Object[0]);
            }
            return c1562n0M8303a;
        } catch (Resources.NotFoundException unused) {
            f6499c.m19370e("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Set m8330c() {
        PackageInfo packageInfoM8332g = m8332g();
        return (packageInfoM8332g == null || packageInfoM8332g.applicationInfo == null) ? new HashSet() : m8327f(packageInfoM8332g);
    }

    /* JADX INFO: renamed from: d */
    public final Set m8331d() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoM8332g = m8332g();
        HashSet hashSet = null;
        if (packageInfoM8332g != null && (applicationInfo = packageInfoM8332g.applicationInfo) != null) {
            C1562n0 c1562n0M8329a = m8329a(applicationInfo.metaData);
            if (c1562n0M8329a == null) {
                return null;
            }
            hashSet = new HashSet();
            Set setM8328h = m8328h(packageInfoM8332g);
            setM8328h.add(BuildConfig.FLAVOR);
            Set setM8327f = m8327f(packageInfoM8332g);
            setM8327f.add(BuildConfig.FLAVOR);
            for (Map.Entry entry : c1562n0M8329a.m8318a(setM8327f).entrySet()) {
                if (setM8328h.containsAll((Collection) entry.getValue())) {
                    hashSet.add((String) entry.getKey());
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public final PackageInfo m8332g() {
        try {
            return this.f6500a.getPackageManager().getPackageInfo(this.f6501b, Barcode.FORMAT_ITF);
        } catch (PackageManager.NameNotFoundException unused) {
            f6499c.m19367b("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }

    public C1578v0(Context context) {
        this.f6500a = context;
        this.f6501b = context.getPackageName();
    }
}

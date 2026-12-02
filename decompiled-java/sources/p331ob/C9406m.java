package p331ob;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p329o9.C9177s;
import p501v9.C12008n;
import p555x9.C12811c;

/* JADX INFO: renamed from: ob.m */
/* JADX INFO: loaded from: classes.dex */
public final class C9406m extends C9449o8 {

    /* JADX INFO: renamed from: b */
    public Boolean f35657b;

    /* JADX INFO: renamed from: c */
    public String f35658c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9389l f35659d;

    /* JADX INFO: renamed from: e */
    public Boolean f35660e;

    public C9406m(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35659d = new InterfaceC9389l() { // from class: ob.k
            @Override // p331ob.InterfaceC9389l
            /* JADX INFO: renamed from: f */
            public final /* synthetic */ String mo37666f(String str, String str2) {
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: n */
    public static final long m38024n() {
        return ((Long) C9277e5.f35229e.m37699b(null)).longValue();
    }

    /* JADX INFO: renamed from: o */
    public static final int m38025o() {
        return Math.max(0, ((Integer) C9277e5.f35244j.m37699b(null)).intValue());
    }

    /* JADX INFO: renamed from: p */
    public static final long m38026p() {
        return ((Integer) C9277e5.f35250l.m37699b(null)).intValue();
    }

    /* JADX INFO: renamed from: q */
    public static final long m38027q() {
        return ((Long) C9277e5.f35201S.m37699b(null)).longValue();
    }

    /* JADX INFO: renamed from: r */
    public static final long m38028r() {
        return ((Long) C9277e5.f35191N.m37699b(null)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final long m38029A() {
        this.f35744a.mo38003c();
        return 133005L;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m38030B() {
        if (this.f35660e == null) {
            synchronized (this) {
                try {
                    if (this.f35660e == null) {
                        C9397l7 c9397l7 = this.f35744a;
                        ApplicationInfo applicationInfo = c9397l7.mo38004d().getApplicationInfo();
                        String strM46565a = C12008n.m46565a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z10 = false;
                            if (str != null && str.equals(strM46565a)) {
                                z10 = true;
                            }
                            this.f35660e = Boolean.valueOf(z10);
                        }
                        if (this.f35660e == null) {
                            this.f35660e = Boolean.TRUE;
                            c9397l7.mo38001a().m37621o().m38561a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f35660e.booleanValue();
    }

    /* JADX INFO: renamed from: C */
    public final String m38031C(String str, C9260d5 c9260d5) {
        return TextUtils.isEmpty(str) ? (String) c9260d5.m37699b(null) : (String) c9260d5.m37699b(this.f35659d.mo37666f(str, c9260d5.m37698a()));
    }

    /* JADX INFO: renamed from: D */
    public final long m38032D(String str, C9260d5 c9260d5) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c9260d5.m37699b(null)).longValue();
        }
        String strMo37666f = this.f35659d.mo37666f(str, c9260d5.m37698a());
        if (TextUtils.isEmpty(strMo37666f)) {
            return ((Long) c9260d5.m37699b(null)).longValue();
        }
        try {
            return ((Long) c9260d5.m37699b(Long.valueOf(Long.parseLong(strMo37666f)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c9260d5.m37699b(null)).longValue();
        }
    }

    /* JADX INFO: renamed from: E */
    public final int m38033E(String str, C9260d5 c9260d5) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c9260d5.m37699b(null)).intValue();
        }
        String strMo37666f = this.f35659d.mo37666f(str, c9260d5.m37698a());
        if (TextUtils.isEmpty(strMo37666f)) {
            return ((Integer) c9260d5.m37699b(null)).intValue();
        }
        try {
            return ((Integer) c9260d5.m37699b(Integer.valueOf(Integer.parseInt(strMo37666f)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c9260d5.m37699b(null)).intValue();
        }
    }

    /* JADX INFO: renamed from: F */
    public final int m38034F(String str, C9260d5 c9260d5, int i10, int i11) {
        return Math.max(Math.min(m38033E(str, c9260d5), i11), i10);
    }

    /* JADX INFO: renamed from: G */
    public final double m38035G(String str, C9260d5 c9260d5) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c9260d5.m37699b(null)).doubleValue();
        }
        String strMo37666f = this.f35659d.mo37666f(str, c9260d5.m37698a());
        if (TextUtils.isEmpty(strMo37666f)) {
            return ((Double) c9260d5.m37699b(null)).doubleValue();
        }
        try {
            return ((Double) c9260d5.m37699b(Double.valueOf(Double.parseDouble(strMo37666f)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c9260d5.m37699b(null)).doubleValue();
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m38036H(String str, C9260d5 c9260d5) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c9260d5.m37699b(null)).booleanValue();
        }
        String strMo37666f = this.f35659d.mo37666f(str, c9260d5.m37698a());
        return TextUtils.isEmpty(strMo37666f) ? ((Boolean) c9260d5.m37699b(null)).booleanValue() : ((Boolean) c9260d5.m37699b(Boolean.valueOf("1".equals(strMo37666f)))).booleanValue();
    }

    /* JADX INFO: renamed from: I */
    public final Bundle m38037I() {
        try {
            C9397l7 c9397l7 = this.f35744a;
            if (c9397l7.mo38004d().getPackageManager() == null) {
                c9397l7.mo38001a().m37621o().m38561a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM49086c = C12811c.m49091a(c9397l7.mo38004d()).m49086c(c9397l7.mo38004d().getPackageName(), Barcode.FORMAT_ITF);
            if (applicationInfoM49086c != null) {
                return applicationInfoM49086c.metaData;
            }
            c9397l7.mo38001a().m37621o().m38561a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to load metadata: Package name not found", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: J */
    public final Boolean m38038J(String str) {
        C9177s.m37501f(str);
        Bundle bundleM38037I = m38037I();
        if (bundleM38037I == null) {
            this.f35744a.mo38001a().m37621o().m38561a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleM38037I.containsKey(str)) {
            return Boolean.valueOf(bundleM38037I.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: K */
    public final List m38039K(String str) {
        Integer numValueOf;
        String[] stringArray;
        C9177s.m37501f("analytics.safelisted_events");
        Bundle bundleM38037I = m38037I();
        if (bundleM38037I != null) {
            if (bundleM38037I.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleM38037I.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.f35744a.mo38004d().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e10) {
                    this.f35744a.mo38001a().m37621o().m38562b("Failed to load string array from metadata: resource not found", e10);
                }
            }
            return null;
        }
        this.f35744a.mo38001a().m37621o().m38561a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.f35744a.mo38004d().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m38040L() {
        this.f35744a.mo38003c();
        Boolean boolM38038J = m38038J("firebase_analytics_collection_deactivated");
        return boolM38038J != null && boolM38038J.booleanValue();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m38041M() {
        Boolean boolM38038J = m38038J("google_analytics_adid_collection_enabled");
        return boolM38038J == null || boolM38038J.booleanValue();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m38042N() {
        Boolean boolM38038J = m38038J("google_analytics_automatic_screen_reporting_enabled");
        return boolM38038J == null || boolM38038J.booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public final EnumC9516s8 m38043O(String str, boolean z10) {
        Object obj;
        C9177s.m37501f(str);
        C9397l7 c9397l7 = this.f35744a;
        Bundle bundleM38037I = m38037I();
        if (bundleM38037I == null) {
            c9397l7.mo38001a().m37621o().m38561a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM38037I.get(str);
        }
        if (obj == null) {
            return EnumC9516s8.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return EnumC9516s8.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return EnumC9516s8.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return EnumC9516s8.POLICY;
        }
        c9397l7.mo38001a().m37624r().m38562b("Invalid manifest metadata for", str);
        return EnumC9516s8.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m38044P() {
        Boolean boolM38038J = m38038J("google_analytics_sgtm_upload_enabled");
        if (boolM38038J == null) {
            return false;
        }
        return boolM38038J.booleanValue();
    }

    /* JADX INFO: renamed from: Q */
    public final void m38045Q(String str) {
        this.f35658c = str;
    }

    /* JADX INFO: renamed from: R */
    public final String m38046R() {
        return this.f35658c;
    }

    /* JADX INFO: renamed from: i */
    public final String m38047i() {
        return m38052s("debug.firebase.analytics.app", BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: j */
    public final String m38048j() {
        return m38052s("debug.deferred.deeplink", BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m38049k(String str) {
        return "1".equals(this.f35659d.mo37666f(str, "gaia_collection_enabled"));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m38050l(String str) {
        return "1".equals(this.f35659d.mo37666f(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m38051m() {
        if (this.f35657b == null) {
            Boolean boolM38038J = m38038J("app_measurement_lite");
            this.f35657b = boolM38038J;
            if (boolM38038J == null) {
                this.f35657b = Boolean.FALSE;
            }
        }
        return this.f35657b.booleanValue() || !this.f35744a.m37992G();
    }

    /* JADX INFO: renamed from: s */
    public final String m38052s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, BuildConfig.FLAVOR);
            C9177s.m37507l(str3);
            return str3;
        } catch (ClassNotFoundException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Could not find SystemProperties class", e10);
            return BuildConfig.FLAVOR;
        } catch (IllegalAccessException e11) {
            this.f35744a.mo38001a().m37621o().m38562b("Could not access SystemProperties.get()", e11);
            return BuildConfig.FLAVOR;
        } catch (NoSuchMethodException e12) {
            this.f35744a.mo38001a().m37621o().m38562b("Could not find SystemProperties.get() method", e12);
            return BuildConfig.FLAVOR;
        } catch (InvocationTargetException e13) {
            this.f35744a.mo38001a().m37621o().m38562b("SystemProperties.get() threw an exception", e13);
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m38053t(InterfaceC9389l interfaceC9389l) {
        this.f35659d = interfaceC9389l;
    }

    /* JADX INFO: renamed from: u */
    public final String m38054u() {
        this.f35744a.mo38003c();
        return "FA";
    }

    /* JADX INFO: renamed from: v */
    public final int m38055v() {
        return this.f35744a.m37988C().m37774V(201500000, true) ? 100 : 25;
    }

    /* JADX INFO: renamed from: w */
    public final int m38056w(String str) {
        return m38034F(str, C9277e5.f35213Y, 25, 100);
    }

    /* JADX INFO: renamed from: x */
    public final int m38057x(String str, boolean z10) {
        if (z10) {
            return m38034F(str, C9277e5.f35242i0, 100, 500);
        }
        return 500;
    }

    /* JADX INFO: renamed from: y */
    public final int m38058y(String str, boolean z10) {
        return Math.max(m38057x(str, z10), Barcode.FORMAT_QR_CODE);
    }

    /* JADX INFO: renamed from: z */
    public final int m38059z(String str) {
        return m38034F(str, C9277e5.f35211X, 500, 2000);
    }
}

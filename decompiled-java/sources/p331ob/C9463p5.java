package p331ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C2284yg;
import com.google.android.gms.internal.measurement.C2301zf;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p329o9.C9177s;
import p555x9.C12809a;
import p555x9.C12810b;
import p555x9.C12811c;

/* JADX INFO: renamed from: ob.p5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9463p5 extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public String f35774c;

    /* JADX INFO: renamed from: d */
    public String f35775d;

    /* JADX INFO: renamed from: e */
    public int f35776e;

    /* JADX INFO: renamed from: f */
    public String f35777f;

    /* JADX INFO: renamed from: g */
    public String f35778g;

    /* JADX INFO: renamed from: h */
    public long f35779h;

    /* JADX INFO: renamed from: i */
    public final long f35780i;

    /* JADX INFO: renamed from: j */
    public final long f35781j;

    /* JADX INFO: renamed from: k */
    public List f35782k;

    /* JADX INFO: renamed from: l */
    public String f35783l;

    /* JADX INFO: renamed from: m */
    public int f35784m;

    /* JADX INFO: renamed from: n */
    public String f35785n;

    /* JADX INFO: renamed from: o */
    public String f35786o;

    /* JADX INFO: renamed from: p */
    public long f35787p;

    /* JADX INFO: renamed from: q */
    public String f35788q;

    public C9463p5(C9397l7 c9397l7, long j10, long j11) {
        super(c9397l7);
        this.f35787p = 0L;
        this.f35788q = null;
        this.f35780i = j10;
        this.f35781j = j11;
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x0147  */
    /* JADX WARN: Code duplicated, block: B:47:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x0181  */
    /* JADX WARN: Code duplicated, block: B:52:0x0182  */
    /* JADX WARN: Code duplicated, block: B:55:0x0187 A[Catch: IllegalStateException -> 0x0199, TRY_LEAVE, TryCatch #2 {IllegalStateException -> 0x0199, blocks: (B:49:0x016d, B:53:0x0183, B:55:0x0187), top: B:81:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f3 A[EDGE_INSN: B:71:0x01f3->B:72:0x01f5 BREAK  A[LOOP:0: B:66:0x01da->B:87:?]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0202  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3 A[SYNTHETIC] */
    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: n */
    public final void mo37680n() {
        String str;
        String string;
        int iM38008h;
        C9397l7 c9397l7;
        C9397l7 c9397l8;
        List listM38039K;
        Iterator it;
        String strM37742a;
        C9397l7 c9397l9 = this.f35744a;
        c9397l9.mo38001a().m37629w().m38563c("sdkVersion bundled with app, dynamiteVersion", Long.valueOf(this.f35781j), Long.valueOf(this.f35780i));
        String packageName = c9397l9.mo38004d().getPackageName();
        PackageManager packageManager = c9397l9.mo38004d().getPackageManager();
        String str2 = BuildConfig.FLAVOR;
        int i10 = Integer.MIN_VALUE;
        String str3 = "Unknown";
        String installerPackageName = "unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    this.f35744a.mo38001a().m37621o().m38562b("Error retrieving app installer package name. appId", C9227b6.m37616x(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = BuildConfig.FLAVOR;
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.f35744a.mo38004d().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str3 = packageInfo.versionName;
                            i10 = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str3;
                            str3 = string;
                            this.f35744a.mo38001a().m37621o().m38563c("Error retrieving package info. appId, appName", C9227b6.m37616x(packageName), str3);
                            string = str3;
                            str3 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.f35774c = packageName;
                this.f35777f = installerPackageName;
                this.f35775d = str3;
                this.f35776e = i10;
                this.f35778g = string;
                this.f35779h = 0L;
                C9397l7 c9397l10 = this.f35744a;
                iM38008h = c9397l10.m38008h();
                if (iM38008h != 0) {
                    this.f35744a.mo38001a().m37629w().m38561a("App measurement collection enabled");
                } else if (iM38008h != 1) {
                    this.f35744a.mo38001a().m37627u().m38561a("App measurement deactivated via the manifest");
                } else if (iM38008h != 3) {
                    this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iM38008h != 4) {
                    this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled via the manifest");
                } else if (iM38008h != 6) {
                    this.f35744a.mo38001a().m37626t().m38561a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iM38008h != 7) {
                    this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled via the global data collection setting");
                } else if (iM38008h != 8) {
                    C9397l7 c9397l11 = this.f35744a;
                    c9397l11.mo38001a().m37627u().m38561a("App measurement disabled");
                    c9397l11.mo38001a().m37622p().m38561a("Invalid scion state in identity");
                } else {
                    this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled due to denied storage consent");
                }
                this.f35785n = BuildConfig.FLAVOR;
                c9397l7 = this.f35744a;
                c9397l7.mo38003c();
                strM37742a = C9300fb.m37742a(c9397l7.mo38004d(), "google_app_id", c9397l10.m37993H());
                if (TextUtils.isEmpty(strM37742a)) {
                    str2 = strM37742a;
                }
                this.f35785n = str2;
                if (iM38008h == 0) {
                    c9397l7.mo38001a().m37629w().m38563c("App measurement enabled for app package, google app id", this.f35774c, this.f35785n);
                }
                this.f35782k = null;
                c9397l8 = this.f35744a;
                c9397l8.mo38003c();
                listM38039K = c9397l8.m38018w().m38039K("analytics.safelisted_events");
                if (listM38039K != null) {
                    this.f35782k = listM38039K;
                    break;
                } else if (listM38039K.isEmpty()) {
                    it = listM38039K.iterator();
                    do {
                        if (it.hasNext()) {
                            this.f35782k = listM38039K;
                            break;
                        }
                    } while (c9397l8.m37988C().m37802u0("safelisted event", (String) it.next()));
                } else {
                    c9397l8.mo38001a().m37626t().m38561a("Safelisted event list is empty. Ignoring");
                }
                if (packageManager != null) {
                    this.f35784m = C12809a.m49083a(c9397l8.mo38004d()) ? 1 : 0;
                } else {
                    this.f35784m = 0;
                }
            }
            c9397l9.mo38001a().m37621o().m38562b("PackageManager is null, app identity information might be inaccurate. appId", C9227b6.m37616x(packageName));
            strM37742a = C9300fb.m37742a(c9397l7.mo38004d(), "google_app_id", c9397l10.m37993H());
            if (TextUtils.isEmpty(strM37742a)) {
                str2 = strM37742a;
            }
            this.f35785n = str2;
            if (iM38008h == 0) {
                c9397l7.mo38001a().m37629w().m38563c("App measurement enabled for app package, google app id", this.f35774c, this.f35785n);
            }
        } catch (IllegalStateException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Fetching Google App Id failed with exception. appId", C9227b6.m37616x(packageName), e10);
        }
        string = "Unknown";
        this.f35774c = packageName;
        this.f35777f = installerPackageName;
        this.f35775d = str3;
        this.f35776e = i10;
        this.f35778g = string;
        this.f35779h = 0L;
        C9397l7 c9397l12 = this.f35744a;
        iM38008h = c9397l12.m38008h();
        if (iM38008h != 0) {
            this.f35744a.mo38001a().m37629w().m38561a("App measurement collection enabled");
        } else if (iM38008h != 1) {
            this.f35744a.mo38001a().m37627u().m38561a("App measurement deactivated via the manifest");
        } else if (iM38008h != 3) {
            this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
        } else if (iM38008h != 4) {
            this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled via the manifest");
        } else if (iM38008h != 6) {
            this.f35744a.mo38001a().m37626t().m38561a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
        } else if (iM38008h != 7) {
            this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled via the global data collection setting");
        } else if (iM38008h != 8) {
            C9397l7 c9397l13 = this.f35744a;
            c9397l13.mo38001a().m37627u().m38561a("App measurement disabled");
            c9397l13.mo38001a().m37622p().m38561a("Invalid scion state in identity");
        } else {
            this.f35744a.mo38001a().m37627u().m38561a("App measurement disabled due to denied storage consent");
        }
        this.f35785n = BuildConfig.FLAVOR;
        c9397l7 = this.f35744a;
        c9397l7.mo38003c();
        this.f35782k = null;
        c9397l8 = this.f35744a;
        c9397l8.mo38003c();
        listM38039K = c9397l8.m38018w().m38039K("analytics.safelisted_events");
        if (listM38039K != null) {
            this.f35782k = listM38039K;
            break;
        } else if (listM38039K.isEmpty()) {
            it = listM38039K.iterator();
            do {
                if (it.hasNext()) {
                    this.f35782k = listM38039K;
                    break;
                }
            } while (c9397l8.m37988C().m37802u0("safelisted event", (String) it.next()));
        } else {
            c9397l8.mo38001a().m37626t().m38561a("Safelisted event list is empty. Ignoring");
        }
        if (packageManager != null) {
            this.f35784m = C12809a.m49083a(c9397l8.mo38004d()) ? 1 : 0;
        } else {
            this.f35784m = 0;
        }
    }

    /* JADX INFO: renamed from: o */
    public final C9338hf m38119o(String str) {
        long jM37765J;
        String str2;
        String str3;
        boolean z10;
        int i10;
        int i11;
        long j10;
        mo37719h();
        String strM38121q = m38121q();
        String strM38122r = m38122r();
        m37820j();
        String str4 = this.f35775d;
        m37820j();
        long j11 = this.f35776e;
        m37820j();
        C9177s.m37507l(this.f35777f);
        String str5 = this.f35777f;
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.m38018w().m38029A();
        m37820j();
        mo37719h();
        long j12 = this.f35779h;
        if (j12 == 0) {
            C9304ff c9304ffM37988C = this.f35744a.m37988C();
            Context contextMo38004d = c9397l7.mo38004d();
            String packageName = c9397l7.mo38004d().getPackageName();
            c9304ffM37988C.mo37719h();
            C9177s.m37507l(contextMo38004d);
            C9177s.m37501f(packageName);
            PackageManager packageManager = contextMo38004d.getPackageManager();
            MessageDigest messageDigestM37744C = C9304ff.m37744C();
            long jM37745D = -1;
            if (messageDigestM37744C == null) {
                c9304ffM37988C.f35744a.mo38001a().m37621o().m38561a("Could not get MD5 instance");
                jM37765J = 0;
            } else {
                if (packageManager != null) {
                    try {
                        if (c9304ffM37988C.m37772S(contextMo38004d, packageName)) {
                            jM37765J = 0;
                            jM37745D = 0;
                        } else {
                            C12810b c12810bM49091a = C12811c.m49091a(contextMo38004d);
                            C9397l7 c9397l8 = c9304ffM37988C.f35744a;
                            jM37765J = 0;
                            try {
                                Signature[] signatureArr = c12810bM49091a.m49088e(c9397l8.mo38004d().getPackageName(), 64).signatures;
                                if (signatureArr == null || signatureArr.length <= 0) {
                                    c9397l8.mo38001a().m37624r().m38561a("Could not get signatures");
                                } else {
                                    jM37745D = C9304ff.m37745D(messageDigestM37744C.digest(signatureArr[0].toByteArray()));
                                }
                            } catch (PackageManager.NameNotFoundException e10) {
                                e = e10;
                                c9304ffM37988C.f35744a.mo38001a().m37621o().m38562b("Package name not found", e);
                                j12 = jM37765J;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e11) {
                        e = e11;
                        jM37765J = 0;
                    }
                } else {
                    jM37765J = 0;
                }
                j12 = jM37765J;
                this.f35779h = j12;
            }
            j12 = jM37745D;
            this.f35779h = j12;
        } else {
            jM37765J = 0;
        }
        long j13 = j12;
        C9397l7 c9397l9 = this.f35744a;
        boolean zM38007g = c9397l9.m38007g();
        boolean z11 = !c9397l9.m38019x().f35806s;
        mo37719h();
        if (c9397l9.m38007g()) {
            C2284yg.m11452a();
            if (c9397l9.m38018w().m38036H(null, C9277e5.f35182I0)) {
                this.f35744a.mo38001a().m37629w().m38561a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = c9397l9.mo38004d().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.f35744a.mo38004d());
                            if (objInvoke != null) {
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                } catch (Exception unused) {
                                    this.f35744a.mo38001a().m37626t().m38561a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            this.f35744a.mo38001a().m37625s().m38561a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        C9397l7 c9397l10 = this.f35744a;
        long jM38061a = c9397l10.m38019x().f35793f.m38061a();
        long jMin = jM38061a == jM37765J ? c9397l10.f35611D : Math.min(c9397l10.f35611D, jM38061a);
        m37820j();
        int i12 = this.f35784m;
        C9397l7 c9397l11 = this.f35744a;
        boolean zM38041M = c9397l11.m38018w().m38041M();
        C9464p6 c9464p6M38019x = c9397l11.m38019x();
        c9464p6M38019x.mo37719h();
        String str6 = str2;
        boolean z12 = c9464p6M38019x.m38131p().getBoolean("deferred_analytics_collection", false);
        boolean z13 = c9397l11.m38018w().m38043O("google_analytics_default_allow_ad_personalization_signals", true) != EnumC9516s8.GRANTED;
        long j14 = this.f35780i;
        Boolean boolValueOf = Boolean.valueOf(z13);
        List list = this.f35782k;
        String strM38230l = c9397l11.m38019x().m38138w().m38230l();
        if (this.f35783l == null) {
            this.f35783l = c9397l11.m37988C().m37788l0();
        }
        String str7 = this.f35783l;
        if (c9397l11.m38019x().m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
            mo37719h();
            if (this.f35787p != jM37765J) {
                long jMo46534a = c9397l11.mo38005e().mo46534a() - this.f35787p;
                if (this.f35786o != null && jMo46534a > 86400000 && this.f35788q == null) {
                    m38120p();
                }
            }
            if (this.f35786o == null) {
                m38120p();
            }
            str3 = this.f35786o;
        } else {
            str3 = null;
        }
        boolean zM38044P = c9397l11.m38018w().m38044P();
        C9304ff c9304ffM37988C2 = c9397l11.m37988C();
        String strM38121q2 = m38121q();
        String str8 = str3;
        C9397l7 c9397l12 = c9304ffM37988C2.f35744a;
        if (c9397l12.mo38004d().getPackageManager() == null) {
            z10 = zM38044P;
            j10 = jM37765J;
        } else {
            try {
                z10 = zM38044P;
                i10 = 0;
                try {
                    ApplicationInfo applicationInfoM49086c = C12811c.m49091a(c9397l12.mo38004d()).m49086c(strM38121q2, 0);
                    i11 = applicationInfoM49086c != null ? applicationInfoM49086c.targetSdkVersion : i10;
                } catch (PackageManager.NameNotFoundException unused4) {
                    C9397l7 c9397l13 = c9304ffM37988C2.f35744a;
                    c9397l13.mo38003c();
                    c9397l13.mo38001a().m37627u().m38562b("PackageManager failed to find running app: app_id", strM38121q2);
                }
            } catch (PackageManager.NameNotFoundException unused5) {
                z10 = zM38044P;
                i10 = 0;
            }
            j10 = i11;
        }
        C9397l7 c9397l14 = this.f35744a;
        int iM38227b = c9397l14.m38019x().m38138w().m38227b();
        String strM37557e = c9397l14.m38019x().m38136u().m37557e();
        C2301zf.m11531a();
        C9406m c9406mM38018w = c9397l14.m38018w();
        C9260d5 c9260d5 = C9277e5.f35200R0;
        long j15 = j10;
        int iM37764I = c9406mM38018w.m38036H(null, c9260d5) ? c9397l14.m37988C().m37764I() : 0;
        C2301zf.m11531a();
        if (c9397l14.m38018w().m38036H(null, c9260d5)) {
            jM37765J = c9397l14.m37988C().m37765J();
        }
        String strM38046R = c9397l14.m38018w().m38046R();
        String strM37712b = new C9275e3(c9397l14.m38018w().m38043O("google_analytics_default_allow_ad_personalization_signals", true)).m37712b();
        C9397l7 c9397l15 = this.f35744a;
        return new C9338hf(strM38121q, strM38122r, str4, j11, str5, 133005L, j13, str, zM38007g, z11, str6, jMin, i12, zM38041M, z12, boolValueOf, j14, list, strM38230l, str7, str8, z10, j15, iM38227b, strM37557e, iM37764I, jM37765J, strM38046R, strM37712b, c9397l15.f35611D, c9397l15.m37999N().m37683q().zza());
    }

    /* JADX INFO: renamed from: p */
    public final void m38120p() {
        String str;
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m38019x().m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            c9397l7.m37988C().m37795q0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            c9397l7.mo38001a().m37628v().m38561a("Analytics Storage consent is not granted");
            str = null;
        }
        c9397l7.mo38001a().m37628v().m38561a(String.format("Resetting session stitching token to %s", str == null ? "null" : "not null"));
        this.f35786o = str;
        this.f35787p = c9397l7.mo38005e().mo46534a();
    }

    /* JADX INFO: renamed from: q */
    public final String m38121q() {
        m37820j();
        C9177s.m37507l(this.f35774c);
        return this.f35774c;
    }

    /* JADX INFO: renamed from: r */
    public final String m38122r() {
        mo37719h();
        m37820j();
        C9177s.m37507l(this.f35785n);
        return this.f35785n;
    }

    /* JADX INFO: renamed from: s */
    public final String m38123s() {
        m37820j();
        C9177s.m37507l(this.f35778g);
        return this.f35778g;
    }

    /* JADX INFO: renamed from: t */
    public final int m38124t() {
        m37820j();
        return this.f35776e;
    }

    /* JADX INFO: renamed from: u */
    public final long m38125u() {
        return this.f35781j;
    }

    /* JADX INFO: renamed from: v */
    public final int m38126v() {
        m37820j();
        return this.f35784m;
    }

    /* JADX INFO: renamed from: w */
    public final List m38127w() {
        return this.f35782k;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m38128x(String str) {
        String str2 = this.f35788q;
        boolean z10 = false;
        if (str2 != null && !str2.equals(str)) {
            z10 = true;
        }
        this.f35788q = str;
        return z10;
    }
}

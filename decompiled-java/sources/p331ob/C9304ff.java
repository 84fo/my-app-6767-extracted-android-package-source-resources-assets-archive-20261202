package p331ob;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import p242k9.C7046f;
import p329o9.C9177s;
import p437s4.AbstractC10879a;
import p501v9.C12000f;
import p555x9.C12811c;

/* JADX INFO: renamed from: ob.ff */
/* JADX INFO: loaded from: classes.dex */
public final class C9304ff extends AbstractC9466p8 {

    /* JADX INFO: renamed from: i */
    public static final String[] f35341i = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: j */
    public static final String[] f35342j = {"_err"};

    /* JADX INFO: renamed from: c */
    public SecureRandom f35343c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f35344d;

    /* JADX INFO: renamed from: e */
    public int f35345e;

    /* JADX INFO: renamed from: f */
    public AbstractC10879a f35346f;

    /* JADX INFO: renamed from: g */
    public Boolean f35347g;

    /* JADX INFO: renamed from: h */
    public Integer f35348h;

    public C9304ff(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35348h = null;
        this.f35344d = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: C */
    public static MessageDigest m37744C() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static long m37745D(byte[] bArr) {
        C9177s.m37507l(bArr);
        int length = bArr.length;
        int i10 = 0;
        C9177s.m37511p(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (((long) bArr[i11]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m37746E(Context context, boolean z10) {
        C9177s.m37507l(context);
        return m37747F(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    /* JADX INFO: renamed from: F */
    public static boolean m37747F(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m37748N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: renamed from: O */
    public static boolean m37749O(String str, String[] strArr) {
        C9177s.m37507l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m37750U(String str) {
        return !f35342j[0].equals(str);
    }

    /* JADX INFO: renamed from: h0 */
    public static ArrayList m37751h0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9339i c9339i = (C9339i) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c9339i.f35496f);
            bundle.putString("origin", c9339i.f35497g);
            bundle.putLong("creation_timestamp", c9339i.f35499i);
            bundle.putString("name", c9339i.f35498h.f35052g);
            C9500r8.m38161a(bundle, C9177s.m37507l(c9339i.f35498h.zza()));
            bundle.putBoolean("active", c9339i.f35500j);
            String str = c9339i.f35501k;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C9340i0 c9340i0 = c9339i.f35502l;
            if (c9340i0 != null) {
                bundle.putString("timed_out_event_name", c9340i0.f35507f);
                C9306g0 c9306g0 = c9340i0.f35508g;
                if (c9306g0 != null) {
                    bundle.putBundle("timed_out_event_params", c9306g0.m37816D3());
                }
            }
            bundle.putLong("trigger_timeout", c9339i.f35503m);
            C9340i0 c9340i1 = c9339i.f35504n;
            if (c9340i1 != null) {
                bundle.putString("triggered_event_name", c9340i1.f35507f);
                C9306g0 c9306g1 = c9340i1.f35508g;
                if (c9306g1 != null) {
                    bundle.putBundle("triggered_event_params", c9306g1.m37816D3());
                }
            }
            bundle.putLong("triggered_timestamp", c9339i.f35498h.f35053h);
            bundle.putLong("time_to_live", c9339i.f35505o);
            C9340i0 c9340i2 = c9339i.f35506p;
            if (c9340i2 != null) {
                bundle.putString("expired_event_name", c9340i2.f35507f);
                C9306g0 c9306g2 = c9340i2.f35508g;
                if (c9306g2 != null) {
                    bundle.putBundle("expired_event_params", c9306g2.m37816D3());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m37752j0(Context context) {
        ActivityInfo receiverInfo;
        C9177s.m37507l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static void m37753k0(C9317gb c9317gb, Bundle bundle, boolean z10) {
        if (bundle != null && c9317gb != null) {
            if (!bundle.containsKey("_sc") || z10) {
                String str = c9317gb.f35366a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c9317gb.f35367b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c9317gb.f35368c);
                return;
            }
            z10 = false;
        }
        if (bundle != null && c9317gb == null && z10) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static final boolean m37754m0(Bundle bundle, int i10) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m37755r0(String str) {
        C9177s.m37501f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: renamed from: A */
    public final void m37756A(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37626t().m38563c("Not putting event parameter. Invalid value type. name, type", c9397l7.m37989D().m38207b(str), simpleName);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final int m37757A0(String str) {
        if (!m37802u0("event param", str)) {
            return 3;
        }
        if (!m37804v0("event param", null, null, str)) {
            return 14;
        }
        this.f35744a.m38018w();
        return !m37806w0("event param", 40, str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: B */
    public final void m37758B(InterfaceC9287ef interfaceC9287ef, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        m37754m0(bundle, i10);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        interfaceC9287ef.mo37716a(str, "_err", bundle);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m37759B0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m37760C0(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i10) {
                this.f35744a.mo38001a().m37626t().m38564d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m37761D0(String str, String str2, String str3, Bundle bundle, List list, boolean z10) {
        int iM37812z0;
        String str4;
        int iM37796r;
        list = list;
        if (bundle == null) {
            return;
        }
        C9397l7 c9397l7 = this.f35744a;
        int i10 = true != c9397l7.m38018w().f35744a.m37988C().m37774V(231100000, true) ? 0 : 35;
        int i11 = 0;
        boolean z11 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                iM37812z0 = !z10 ? m37812z0(str5) : 0;
                if (iM37812z0 == 0) {
                    iM37812z0 = m37757A0(str5);
                }
            } else {
                iM37812z0 = 0;
            }
            if (iM37812z0 != 0) {
                m37807x(bundle, iM37812z0, str5, iM37812z0 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (m37759B0(bundle.get(str5))) {
                    c9397l7.mo38001a().m37626t().m38564d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    iM37796r = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    iM37796r = m37796r(str, str2, str5, bundle.get(str5), bundle, list, z10, false);
                }
                if (iM37796r != 0 && !"_ev".equals(str5)) {
                    m37807x(bundle, iM37796r, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (m37755r0(str5) && !m37749O(str5, C9596x8.f36145d)) {
                    i11++;
                    if (!m37774V(231100000, true)) {
                        c9397l7.mo38001a().m37623q().m38563c("Item array not supported on client's version of Google Play Services (Android Only)", c9397l7.m37989D().m38206a(str2), c9397l7.m37989D().m38210e(bundle));
                        m37754m0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i11 > i10) {
                        if (!c9397l7.m38018w().m38036H(str4, C9277e5.f35234f1) || !z11) {
                            C9625z5 c9625z5M37623q = c9397l7.mo38001a().m37623q();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 55);
                            sb2.append("Item can't contain more than ");
                            sb2.append(i10);
                            sb2.append(" item-scoped custom params");
                            c9625z5M37623q.m38563c(sb2.toString(), c9397l7.m37989D().m38206a(str2), c9397l7.m37989D().m38210e(bundle));
                        }
                        m37754m0(bundle, 28);
                        bundle.remove(str5);
                        z11 = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m37762G() {
        mo37719h();
        return m37765J() == 1;
    }

    /* JADX INFO: renamed from: H */
    public final AbstractC10879a m37763H() {
        if (this.f35346f == null) {
            this.f35346f = AbstractC10879a.m42990a(this.f35744a.mo38004d());
        }
        return this.f35346f;
    }

    /* JADX INFO: renamed from: I */
    public final int m37764I() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    /* JADX INFO: renamed from: J */
    public final long m37765J() {
        long j10;
        mo37719h();
        if (!m37767L(this.f35744a.m37997L().m38121q())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j10 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j10 = 8;
        } else {
            C9397l7 c9397l7 = this.f35744a;
            int iM37764I = m37764I();
            c9397l7.m38018w();
            j10 = iM37764I < ((Integer) C9277e5.f35254m0.m37699b(null)).intValue() ? 16L : 0L;
        }
        if (!m37768M("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j10 |= 2;
        }
        if (j10 == 0 && !m37766K()) {
            j10 = 64;
        }
        if (j10 == 0) {
            return 1L;
        }
        return j10;
    }

    @TargetApi(BacktraceMetrics.defaultTimeIntervalInMin)
    /* JADX INFO: renamed from: K */
    public final boolean m37766K() {
        Object e10;
        Integer num;
        if (this.f35347g == null) {
            AbstractC10879a abstractC10879aM37763H = m37763H();
            boolean z10 = false;
            if (abstractC10879aM37763H == null) {
                return false;
            }
            try {
                num = abstractC10879aM37763H.mo42991b().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z10 = true;
                        }
                    } catch (InterruptedException e11) {
                        e10 = e11;
                        this.f35744a.mo38001a().m37624r().m38562b("Measurement manager api exception", e10);
                        this.f35347g = Boolean.FALSE;
                    } catch (CancellationException e12) {
                        e10 = e12;
                        this.f35744a.mo38001a().m37624r().m38562b("Measurement manager api exception", e10);
                        this.f35347g = Boolean.FALSE;
                    } catch (ExecutionException e13) {
                        e10 = e13;
                        this.f35744a.mo38001a().m37624r().m38562b("Measurement manager api exception", e10);
                        this.f35347g = Boolean.FALSE;
                    } catch (TimeoutException e14) {
                        e10 = e14;
                        this.f35744a.mo38001a().m37624r().m38562b("Measurement manager api exception", e10);
                        this.f35347g = Boolean.FALSE;
                    }
                }
                this.f35347g = Boolean.valueOf(z10);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e15) {
                e10 = e15;
                num = null;
            }
            this.f35744a.mo38001a().m37629w().m38562b("Measurement manager api status result", num);
        }
        return this.f35347g.booleanValue();
    }

    /* JADX INFO: renamed from: L */
    public final boolean m37767L(String str) {
        String str2 = (String) C9277e5.f35266s0.m37699b(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m37768M(String str) {
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        if (C12811c.m49091a(c9397l7.mo38004d()).m49084a(str) == 0) {
            return true;
        }
        c9397l7.mo38001a().m37628v().m38562b("Permission not granted", str);
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m37769P(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C9397l7 c9397l7 = this.f35744a;
        String strM38047i = c9397l7.m38018w().m38047i();
        c9397l7.mo38003c();
        return strM38047i.equals(str);
    }

    /* JADX INFO: renamed from: Q */
    public final Bundle m37770Q(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objM37797s = m37797s(str2, bundle.get(str2));
                if (objM37797s == null) {
                    C9397l7 c9397l7 = this.f35744a;
                    c9397l7.mo38001a().m37626t().m38562b("Param value can't be null", c9397l7.m37989D().m38207b(str2));
                } else {
                    m37756A(bundle2, str2, objM37797s);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: R */
    public final C9340i0 m37771R(String str, String str2, Bundle bundle, String str3, long j10, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m37808x0(str2) != 0) {
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37621o().m38562b("Invalid conditional property event name", c9397l7.m37989D().m38208c(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleM37799t = m37799t(str, str2, bundle2, C12000f.m46537a("_o"), true);
        if (z10) {
            bundleM37799t = m37770Q(bundleM37799t, str);
        }
        C9177s.m37507l(bundleM37799t);
        return new C9340i0(str2, new C9306g0(bundleM37799t), str3, j10);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m37772S(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM49088e = C12811c.m49091a(context).m49088e(str, 64);
            if (packageInfoM49088e == null || (signatureArr = packageInfoM49088e.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Package name not found", e10);
            return true;
        } catch (CertificateException e11) {
            this.f35744a.mo38001a().m37621o().m38562b("Error obtaining certificate", e11);
            return true;
        }
    }

    /* JADX INFO: renamed from: T */
    public final byte[] m37773T(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: V */
    public final boolean m37774V(int i10, boolean z10) {
        Boolean boolM38538x = this.f35744a.m37995J().m38538x();
        if (m37775W() < i10 / 1000) {
            return (boolM38538x == null || boolM38538x.booleanValue()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    public final int m37775W() {
        if (this.f35348h == null) {
            this.f35348h = Integer.valueOf(C7046f.m29562f().m29563a(this.f35744a.mo38004d()) / 1000);
        }
        return this.f35348h.intValue();
    }

    /* JADX INFO: renamed from: X */
    public final int m37776X(int i10) {
        return C7046f.m29562f().mo29541h(this.f35744a.mo38004d(), 12451000);
    }

    /* JADX INFO: renamed from: Y */
    public final long m37777Y(long j10, long j11) {
        return (j10 + (j11 * 60000)) / 86400000;
    }

    /* JADX INFO: renamed from: Z */
    public final void m37778Z(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            this.f35744a.mo38001a().m37624r().m38562b("Params already contained engagement", Long.valueOf(j11));
        } else {
            j11 = 0;
        }
        bundle.putLong("_et", j10 + j11);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m37779a0(InterfaceC2251x1 interfaceC2251x1, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning string value to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m37780b0(InterfaceC2251x1 interfaceC2251x1, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning long value to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m37781c0(InterfaceC2251x1 interfaceC2251x1, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning int value to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m37782d0(InterfaceC2251x1 interfaceC2251x1, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning byte array to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m37783e0(InterfaceC2251x1 interfaceC2251x1, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning boolean value to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m37784f0(InterfaceC2251x1 interfaceC2251x1, Bundle bundle) {
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning bundle value to wrapper", e10);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m37785g0(InterfaceC2251x1 interfaceC2251x1, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error returning bundle list to wrapper", e10);
        }
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: i */
    public final boolean mo37564i() {
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public final URL m37786i0(long j10, String str, String str2, long j11, String str3) {
        try {
            C9177s.m37501f(str2);
            C9177s.m37501f(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 133005L, Integer.valueOf(m37775W())), str2, str, Long.valueOf(j11));
            if (str.equals(this.f35744a.m38018w().m38048j())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e10) {
            e = e10;
            this.f35744a.mo38001a().m37621o().m38562b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e11) {
            e = e11;
            this.f35744a.mo38001a().m37621o().m38562b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: j */
    public final void mo37787j() {
        mo37719h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f35744a.mo38001a().m37624r().m38561a("Utils falling back to Random for random id");
            }
        }
        this.f35344d.set(jNextLong);
    }

    /* JADX INFO: renamed from: l0 */
    public final String m37788l0() {
        byte[] bArr = new byte[16];
        m37795q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: renamed from: n0 */
    public final Object m37789n0(int i10, Object obj, boolean z10, boolean z11, String str) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m37794q(obj.toString(), i10, z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleM37770Q = m37770Q((Bundle) parcelable, null);
                if (!bundleM37770Q.isEmpty()) {
                    arrayList.add(bundleM37770Q);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m37790o(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f35744a.mo38001a().m37623q().m38561a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        C9177s.m37507l(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        this.f35744a.mo38001a().m37623q().m38562b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C9227b6.m37616x(str));
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    public final int m37791o0(String str) {
        if ("_ldl".equals(str)) {
            this.f35744a.m38018w();
            return Barcode.FORMAT_PDF417;
        }
        if ("_id".equals(str)) {
            this.f35744a.m38018w();
            return Barcode.FORMAT_QR_CODE;
        }
        if ("_lgclid".equals(str)) {
            this.f35744a.m38018w();
            return 100;
        }
        this.f35744a.m38018w();
        return 36;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m37792p(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            C9177s.m37507l(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public final long m37793p0() {
        long andIncrement;
        long j10;
        AtomicLong atomicLong = this.f35344d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f35344d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ this.f35744a.mo38005e().mo46534a()).nextLong();
            int i10 = this.f35345e + 1;
            this.f35345e = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    /* JADX INFO: renamed from: q */
    public final String m37794q(String str, int i10, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public final SecureRandom m37795q0() {
        mo37719h();
        if (this.f35343c == null) {
            this.f35343c = new SecureRandom();
        }
        return this.f35343c;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX INFO: renamed from: r */
    public final int m37796r(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int size;
        mo37719h();
        if (!m37759B0(obj)) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!m37749O(str3, C9596x8.f36144c)) {
                return 20;
            }
            C9616yc c9616ycM37995J = this.f35744a.m37995J();
            c9616ycM37995J.mo37719h();
            c9616ycM37995J.m37820j();
            if (c9616ycM37995J.m38539y() && c9616ycM37995J.f35744a.m37988C().m37775W() < 200900) {
                return 25;
            }
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.m38018w();
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                c9397l7.mo38001a().m37626t().m38564d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                c9397l7.m38018w();
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, MlKitException.CODE_SCANNER_UNAVAILABLE));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, MlKitException.CODE_SCANNER_UNAVAILABLE)));
                    }
                }
                i10 = 17;
            } else {
                i10 = 0;
            }
        }
        if (!m37760C0("param", str3, (m37748N(str2) || m37748N(str3)) ? this.f35744a.m38018w().m38058y(null, false) : this.f35744a.m38018w().m38057x(null, false), obj)) {
            if (!z11) {
                return 4;
            }
            if (obj instanceof Bundle) {
                m37761D0(str, str2, str3, (Bundle) obj, list, z10);
                return i10;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        this.f35744a.mo38001a().m37626t().m38563c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                        return 4;
                    }
                    m37761D0(str, str2, str3, (Bundle) parcelable, list, z10);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Object obj2 = arrayList2.get(i11);
                    if (!(obj2 instanceof Bundle)) {
                        this.f35744a.mo38001a().m37626t().m38563c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                        return 4;
                    }
                    m37761D0(str, str2, str3, (Bundle) obj2, list, z10);
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: s */
    public final Object m37797s(String str, Object obj) {
        if ("_ev".equals(str)) {
            return m37789n0(this.f35744a.m38018w().m38058y(null, false), obj, true, true, null);
        }
        return m37789n0(m37748N(str) ? this.f35744a.m38018w().m38058y(null, false) : this.f35744a.m38018w().m38057x(null, false), obj, false, true, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final Bundle m37798s0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString(Payload.SOURCE, queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString(Payload.CAMPAIGN_ID, queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            for (String str : uri.getQueryParameterNames()) {
                if (str.startsWith("gad_")) {
                    String queryParameter19 = uri.getQueryParameter(str);
                    if (!TextUtils.isEmpty(queryParameter19)) {
                        bundle.putString(str, queryParameter19);
                    }
                }
            }
            return bundle;
        } catch (UnsupportedOperationException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Install referrer url isn't a hierarchical URI", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final Bundle m37799t(String str, String str2, Bundle bundle, List list, boolean z10) {
        int iM37812z0;
        boolean zM37749O = m37749O(str2, C9580w8.f36120d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C9397l7 c9397l7 = this.f35744a;
        int iM38055v = c9397l7.m38018w().m38055v();
        int i10 = 0;
        boolean z11 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                iM37812z0 = !z10 ? m37812z0(str3) : 0;
                if (iM37812z0 == 0) {
                    iM37812z0 = m37757A0(str3);
                }
            } else {
                iM37812z0 = 0;
            }
            if (iM37812z0 != 0) {
                m37807x(bundle2, iM37812z0, str3, iM37812z0 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iM37796r = m37796r(str, str2, str3, bundle.get(str3), bundle2, list, z10, zM37749O);
                if (iM37796r == 17) {
                    m37807x(bundle2, 17, str3, Boolean.FALSE);
                } else if (iM37796r != 0 && !"_ev".equals(str3)) {
                    m37807x(bundle2, iM37796r, iM37796r == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (m37755r0(str3) && (i10 = i10 + 1) > iM38055v) {
                    if (!c9397l7.m38018w().m38036H(null, C9277e5.f35234f1) || !z11) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM38055v).length() + 37);
                        sb2.append("Event can't contain more than ");
                        sb2.append(iM38055v);
                        sb2.append(" params");
                        c9397l7.mo38001a().m37623q().m38563c(sb2.toString(), c9397l7.m37989D().m38206a(str2), c9397l7.m37989D().m38210e(bundle));
                    }
                    m37754m0(bundle2, 5);
                    bundle2.remove(str3);
                    z11 = true;
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m37800t0(String str, String str2) {
        if (str2 == null) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f35744a.mo38001a().m37623q().m38563c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f35744a.mo38001a().m37623q().m38563c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final void m37801u(C9244c6 c9244c6, int i10) {
        Bundle bundle = c9244c6.f35075d;
        int i11 = 0;
        boolean z10 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (m37755r0(str) && (i11 = i11 + 1) > i10) {
                C9397l7 c9397l7 = this.f35744a;
                if (!c9397l7.m38018w().m38036H(null, C9277e5.f35234f1) || !z10) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 37);
                    sb2.append("Event can't contain more than ");
                    sb2.append(i10);
                    sb2.append(" params");
                    c9397l7.mo38001a().m37623q().m38563c(sb2.toString(), c9397l7.m37989D().m38206a(c9244c6.f35072a), c9397l7.m37989D().m38210e(bundle));
                    m37754m0(bundle, 5);
                }
                bundle.remove(str);
                z10 = true;
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m37802u0(String str, String str2) {
        if (str2 == null) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f35744a.mo38001a().m37623q().m38563c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f35744a.mo38001a().m37623q().m38563c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m37803v(Parcelable[] parcelableArr, int i10) {
        C9177s.m37507l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            boolean z10 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m37755r0(str) && !m37749O(str, C9596x8.f36145d) && (i11 = i11 + 1) > i10) {
                    C9397l7 c9397l7 = this.f35744a;
                    if (!c9397l7.m38018w().m38036H(null, C9277e5.f35234f1) || !z10) {
                        C9625z5 c9625z5M37623q = c9397l7.mo38001a().m37623q();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 60);
                        sb2.append("Param can't contain more than ");
                        sb2.append(i10);
                        sb2.append(" item-scoped custom parameters");
                        c9625z5M37623q.m38563c(sb2.toString(), c9397l7.m37989D().m38207b(str), c9397l7.m37989D().m38210e(bundle));
                    }
                    m37754m0(bundle, 28);
                    bundle.remove(str);
                    z10 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m37804v0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be null. Type", str);
            return false;
        }
        C9177s.m37507l(str2);
        String[] strArr3 = f35341i;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                this.f35744a.mo38001a().m37623q().m38563c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m37749O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m37749O(str2, strArr2)) {
            return true;
        }
        this.f35744a.mo38001a().m37623q().m38563c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m37805w(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f35744a.m37988C().m37756A(bundle, str, bundle2.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m37806w0(String str, int i10, String str2) {
        if (str2 == null) {
            this.f35744a.mo38001a().m37623q().m38562b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        this.f35744a.mo38001a().m37623q().m38564d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final void m37807x(Bundle bundle, int i10, String str, Object obj) {
        if (m37754m0(bundle, i10)) {
            this.f35744a.m38018w();
            bundle.putString("_ev", m37794q(str, 40, true));
            if (obj != null) {
                C9177s.m37507l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final int m37808x0(String str) {
        if (!m37802u0("event", str)) {
            return 2;
        }
        if (!m37804v0("event", C9580w8.f36117a, C9580w8.f36118b, str)) {
            return 13;
        }
        this.f35744a.m38018w();
        return !m37806w0("event", 40, str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: y */
    public final int m37809y(String str, Object obj) {
        return "_ldl".equals(str) ? m37760C0("user property referrer", str, m37791o0(str), obj) : m37760C0("user property", str, m37791o0(str), obj) ? 0 : 7;
    }

    /* JADX INFO: renamed from: y0 */
    public final int m37810y0(String str) {
        if (!m37802u0("user property", str)) {
            return 6;
        }
        if (!m37804v0("user property", C9612y8.f36177a, null, str)) {
            return 15;
        }
        this.f35744a.m38018w();
        return !m37806w0("user property", 24, str) ? 6 : 0;
    }

    /* JADX INFO: renamed from: z */
    public final Object m37811z(String str, Object obj) {
        return "_ldl".equals(str) ? m37789n0(m37791o0(str), obj, true, false, null) : m37789n0(m37791o0(str), obj, false, false, null);
    }

    /* JADX INFO: renamed from: z0 */
    public final int m37812z0(String str) {
        if (!m37800t0("event param", str)) {
            return 3;
        }
        if (!m37804v0("event param", null, null, str)) {
            return 14;
        }
        this.f35744a.m38018w();
        return !m37806w0("event param", 40, str) ? 3 : 0;
    }
}

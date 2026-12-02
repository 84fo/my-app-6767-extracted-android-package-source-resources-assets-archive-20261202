package p331ob;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.github.luben.zstd.BuildConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p412r8.C10634a;

/* JADX INFO: renamed from: ob.ad */
/* JADX INFO: loaded from: classes.dex */
public final class C9217ad extends AbstractC9320ge {

    /* JADX INFO: renamed from: d */
    public final Map f35001d;

    /* JADX INFO: renamed from: e */
    public final C9413m6 f35002e;

    /* JADX INFO: renamed from: f */
    public final C9413m6 f35003f;

    /* JADX INFO: renamed from: g */
    public final C9413m6 f35004g;

    /* JADX INFO: renamed from: h */
    public final C9413m6 f35005h;

    /* JADX INFO: renamed from: i */
    public final C9413m6 f35006i;

    /* JADX INFO: renamed from: j */
    public final C9413m6 f35007j;

    public C9217ad(C9570ve c9570ve) {
        super(c9570ve);
        this.f35001d = new HashMap();
        C9464p6 c9464p6M38019x = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x);
        this.f35002e = new C9413m6(c9464p6M38019x, "last_delete_stale", 0L);
        C9464p6 c9464p6M38019x2 = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x2);
        this.f35003f = new C9413m6(c9464p6M38019x2, "last_delete_stale_batch", 0L);
        C9464p6 c9464p6M38019x3 = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x3);
        this.f35004g = new C9413m6(c9464p6M38019x3, "backoff", 0L);
        C9464p6 c9464p6M38019x4 = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x4);
        this.f35005h = new C9413m6(c9464p6M38019x4, "last_upload", 0L);
        C9464p6 c9464p6M38019x5 = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x5);
        this.f35006i = new C9413m6(c9464p6M38019x5, "last_upload_attempt", 0L);
        C9464p6 c9464p6M38019x6 = this.f35744a.m38019x();
        Objects.requireNonNull(c9464p6M38019x6);
        this.f35007j = new C9413m6(c9464p6M38019x6, "midnight_offset", 0L);
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final Pair m37566m(String str, C9564v8 c9564v8) {
        return c9564v8.m38232o(EnumC9548u8.AD_STORAGE) ? m37567n(str) : new Pair(BuildConfig.FLAVOR, Boolean.FALSE);
    }

    @Deprecated
    /* JADX INFO: renamed from: n */
    public final Pair m37567n(String str) {
        C9632zc c9632zc;
        C10634a.a aVarM42008a;
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        long jMo46535b = c9397l7.mo38005e().mo46535b();
        C9632zc c9632zc2 = (C9632zc) this.f35001d.get(str);
        if (c9632zc2 != null && jMo46535b < c9632zc2.f36235c) {
            return new Pair(c9632zc2.f36233a, Boolean.valueOf(c9632zc2.f36234b));
        }
        C10634a.m42009b(true);
        long jM38032D = c9397l7.m38018w().m38032D(str, C9277e5.f35220b) + jMo46535b;
        try {
            try {
                aVarM42008a = C10634a.m42008a(c9397l7.mo38004d());
            } catch (PackageManager.NameNotFoundException unused) {
                aVarM42008a = null;
                if (c9632zc2 != null && jMo46535b < c9632zc2.f36235c + this.f35744a.m38018w().m38032D(str, C9277e5.f35223c)) {
                    return new Pair(c9632zc2.f36233a, Boolean.valueOf(c9632zc2.f36234b));
                }
            }
            if (aVarM42008a == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String strM42015a = aVarM42008a.m42015a();
            c9632zc = strM42015a != null ? new C9632zc(strM42015a, aVarM42008a.m42016b(), jM38032D) : new C9632zc(BuildConfig.FLAVOR, aVarM42008a.m42016b(), jM38032D);
            this.f35001d.put(str, c9632zc);
            C10634a.m42009b(false);
            return new Pair(c9632zc.f36233a, Boolean.valueOf(c9632zc.f36234b));
        } catch (Exception e10) {
            this.f35744a.mo38001a().m37628v().m38562b("Unable to get advertising id", e10);
            c9632zc = new C9632zc(BuildConfig.FLAVOR, false, jM38032D);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public final String m37568o(String str, boolean z10) {
        mo37719h();
        String str2 = z10 ? (String) m37567n(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestM37744C = C9304ff.m37744C();
        if (messageDigestM37744C == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestM37744C.digest(str2.getBytes())));
    }
}

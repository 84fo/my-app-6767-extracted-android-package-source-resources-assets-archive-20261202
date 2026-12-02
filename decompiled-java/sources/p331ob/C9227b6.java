package p331ob;

import android.text.TextUtils;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.b6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9227b6 extends AbstractC9466p8 {

    /* JADX INFO: renamed from: c */
    public char f35025c;

    /* JADX INFO: renamed from: d */
    public long f35026d;

    /* JADX INFO: renamed from: e */
    public String f35027e;

    /* JADX INFO: renamed from: f */
    public final C9625z5 f35028f;

    /* JADX INFO: renamed from: g */
    public final C9625z5 f35029g;

    /* JADX INFO: renamed from: h */
    public final C9625z5 f35030h;

    /* JADX INFO: renamed from: i */
    public final C9625z5 f35031i;

    /* JADX INFO: renamed from: j */
    public final C9625z5 f35032j;

    /* JADX INFO: renamed from: k */
    public final C9625z5 f35033k;

    /* JADX INFO: renamed from: l */
    public final C9625z5 f35034l;

    /* JADX INFO: renamed from: m */
    public final C9625z5 f35035m;

    /* JADX INFO: renamed from: n */
    public final C9625z5 f35036n;

    public C9227b6(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35025c = (char) 0;
        this.f35026d = -1L;
        this.f35028f = new C9625z5(this, 6, false, false);
        this.f35029g = new C9625z5(this, 6, true, false);
        this.f35030h = new C9625z5(this, 6, false, true);
        this.f35031i = new C9625z5(this, 5, false, false);
        this.f35032j = new C9625z5(this, 5, true, false);
        this.f35033k = new C9625z5(this, 5, false, true);
        this.f35034l = new C9625z5(this, 4, false, false);
        this.f35035m = new C9625z5(this, 3, false, false);
        this.f35036n = new C9625z5(this, 2, false, false);
    }

    /* JADX INFO: renamed from: A */
    public static String m37613A(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String strM37614B = m37614B(z10, obj);
        String strM37614B2 = m37614B(z10, obj2);
        String strM37614B3 = m37614B(z10, obj3);
        StringBuilder sb2 = new StringBuilder();
        String str2 = BuildConfig.FLAVOR;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strM37614B)) {
            sb2.append(str2);
            sb2.append(strM37614B);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strM37614B2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strM37614B2);
        }
        if (!TextUtils.isEmpty(strM37614B3)) {
            sb2.append(str3);
            sb2.append(strM37614B3);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public static String m37614B(boolean z10, Object obj) {
        String className;
        String str = BuildConfig.FLAVOR;
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return obj.toString();
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l10.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            if (cCharAt == '-') {
                str = "-";
            }
            StringBuilder sb2 = new StringBuilder(str.length() + length + 3 + str.length() + String.valueOf(jRound2).length());
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof C9210a6) {
                return ((C9210a6) obj).m37562a();
            }
            return z10 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z10 ? th2.getClass().getName() : th2.toString());
        String strM37615C = m37615C(C9397l7.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m37615C(className).equals(strM37615C)) {
                sb3.append(": ");
                sb3.append(stackTraceElement);
                break;
            }
        }
        return sb3.toString();
    }

    /* JADX INFO: renamed from: C */
    public static String m37615C(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? BuildConfig.FLAVOR : str.substring(0, iLastIndexOf);
    }

    /* JADX INFO: renamed from: x */
    public static Object m37616x(String str) {
        if (str == null) {
            return null;
        }
        return new C9210a6(str);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ char m37617D() {
        return this.f35025c;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m37618E(char c10) {
        this.f35025c = c10;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ long m37619F() {
        return this.f35026d;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m37620G(long j10) {
        this.f35026d = 133005L;
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: i */
    public final boolean mo37564i() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final C9625z5 m37621o() {
        return this.f35028f;
    }

    /* JADX INFO: renamed from: p */
    public final C9625z5 m37622p() {
        return this.f35029g;
    }

    /* JADX INFO: renamed from: q */
    public final C9625z5 m37623q() {
        return this.f35030h;
    }

    /* JADX INFO: renamed from: r */
    public final C9625z5 m37624r() {
        return this.f35031i;
    }

    /* JADX INFO: renamed from: s */
    public final C9625z5 m37625s() {
        return this.f35032j;
    }

    /* JADX INFO: renamed from: t */
    public final C9625z5 m37626t() {
        return this.f35033k;
    }

    /* JADX INFO: renamed from: u */
    public final C9625z5 m37627u() {
        return this.f35034l;
    }

    /* JADX INFO: renamed from: v */
    public final C9625z5 m37628v() {
        return this.f35035m;
    }

    /* JADX INFO: renamed from: w */
    public final C9625z5 m37629w() {
        return this.f35036n;
    }

    /* JADX INFO: renamed from: y */
    public final void m37630y(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && Log.isLoggable(m37631z(), i10)) {
            Log.println(i10, m37631z(), m37613A(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        C9177s.m37507l(str);
        C9330h7 c9330h7M37986A = this.f35744a.m37986A();
        if (c9330h7M37986A == null) {
            Log.println(6, m37631z(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!c9330h7M37986A.m38142k()) {
                Log.println(6, m37631z(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i10 >= 9) {
                i10 = 8;
            }
            c9330h7M37986A.m37951t(new RunnableC9609y5(this, i10, str, obj, obj2, obj3));
        }
    }

    /* JADX INFO: renamed from: z */
    public final String m37631z() {
        String str;
        synchronized (this) {
            try {
                if (this.f35027e == null) {
                    this.f35027e = this.f35744a.m38018w().m38054u();
                }
                C9177s.m37507l(this.f35027e);
                str = this.f35027e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}

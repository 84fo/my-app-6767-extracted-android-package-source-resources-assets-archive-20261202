package p331ob;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C1870c7;
import com.google.android.gms.internal.measurement.C1889d7;
import com.google.android.gms.internal.measurement.C1908e7;
import com.google.android.gms.internal.measurement.C1927f7;
import com.google.android.gms.internal.measurement.C1965h7;
import com.google.android.gms.internal.measurement.C2068mg;
import com.google.android.gms.internal.measurement.C2148r6;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2184t6;
import com.google.android.gms.internal.measurement.C2202u6;
import com.google.android.gms.internal.measurement.C2203u7;
import com.google.android.gms.internal.measurement.C2220v6;
import com.google.android.gms.internal.measurement.C2221v7;
import com.google.android.gms.internal.measurement.C2238w6;
import com.google.android.gms.internal.measurement.C2292z6;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.c8 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9246c8 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9340i0 f35087a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35088b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f35089c;

    public CallableC9246c8(BinderC9432n8 binderC9432n8, C9340i0 c9340i0, String str) {
        this.f35087a = c9340i0;
        this.f35088b = str;
        Objects.requireNonNull(binderC9432n8);
        this.f35089c = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Throwable {
        C9232bb c9232bb;
        byte[] bArr;
        C9570ve c9570ve;
        C9270df c9270df;
        C9570ve c9570ve2;
        Bundle bundle;
        String str;
        boolean z10;
        Object obj;
        C2292z6 c2292z6;
        C9272e0 c9272e0M37707a;
        long j10;
        byte[] bArr2;
        BinderC9432n8 binderC9432n8 = this.f35089c;
        binderC9432n8.m38082z2().m38317E();
        C9232bb c9232bbM38325J0 = binderC9432n8.m38082z2().m38325J0();
        c9232bbM38325J0.mo37719h();
        C9397l7 c9397l7 = c9232bbM38325J0.f35744a;
        C9397l7.m37981q();
        C9340i0 c9340i0 = this.f35087a;
        C9177s.m37507l(c9340i0);
        String str2 = this.f35088b;
        C9177s.m37501f(str2);
        String str3 = c9340i0.f35507f;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            c9232bbM38325J0.f35744a.mo38001a().m37628v().m38563c("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        C9570ve c9570ve3 = c9232bbM38325J0.f36236b;
        C2292z6 c2292z6M10099M = C1870c7.m10099M();
        c9570ve3.m38319F0().m38457r0();
        try {
            C9329h6 c9329h6M38424J0 = c9570ve3.m38319F0().m38424J0(str2);
            if (c9329h6M38424J0 != null) {
                if (c9329h6M38424J0.m37893d()) {
                    C1889d7 c1889d7M10348m0 = C1908e7.m10348m0();
                    c1889d7M10348m0.m10267i0(1);
                    c1889d7M10348m0.m10211C("android");
                    if (!TextUtils.isEmpty(c9329h6M38424J0.m37916o0())) {
                        c1889d7M10348m0.m10235R(c9329h6M38424J0.m37916o0());
                    }
                    if (!TextUtils.isEmpty(c9329h6M38424J0.m37864H0())) {
                        c1889d7M10348m0.m10230O((String) C9177s.m37507l(c9329h6M38424J0.m37864H0()));
                    }
                    if (!TextUtils.isEmpty(c9329h6M38424J0.m37856D0())) {
                        c1889d7M10348m0.m10237S((String) C9177s.m37507l(c9329h6M38424J0.m37856D0()));
                    }
                    if (c9329h6M38424J0.m37860F0() != -2147483648L) {
                        c1889d7M10348m0.m10224J0((int) c9329h6M38424J0.m37860F0());
                    }
                    c1889d7M10348m0.m10240U(c9329h6M38424J0.m37868J0());
                    c1889d7M10348m0.m10236R0(c9329h6M38424J0.m37889b());
                    String strM37922r0 = c9329h6M38424J0.m37922r0();
                    if (!TextUtils.isEmpty(strM37922r0)) {
                        c1889d7M10348m0.m10214D0(strM37922r0);
                    }
                    c1889d7M10348m0.m10249Y0(c9329h6M38424J0.m37884X());
                    C9564v8 c9564v8M38354g = c9232bbM38325J0.f36236b.m38354g(str2);
                    c1889d7M10348m0.m10263g0(c9329h6M38424J0.m37872L0());
                    if (c9397l7.m38007g() && c9232bbM38325J0.f35744a.m38018w().m38049k(c1889d7M10348m0.m10232P()) && c9564v8M38354g.m38232o(EnumC9548u8.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        c1889d7M10348m0.m10228M0(null);
                    }
                    c1889d7M10348m0.m10239T0(c9564v8M38354g.m38229k());
                    if (c9564v8M38354g.m38232o(EnumC9548u8.AD_STORAGE) && c9329h6M38424J0.m37876P()) {
                        Pair pairM37566m = c9570ve3.m38329L0().m37566m(c9329h6M38424J0.m37916o0(), c9564v8M38354g);
                        if (c9329h6M38424J0.m37876P() && !TextUtils.isEmpty((CharSequence) pairM37566m.first)) {
                            try {
                                c1889d7M10348m0.m10246X(C9232bb.m37632m((String) pairM37566m.first, Long.toString(c9340i0.f35510i)));
                                Object obj2 = pairM37566m.second;
                                if (obj2 != null) {
                                    c1889d7M10348m0.m10252a0(((Boolean) obj2).booleanValue());
                                }
                            } catch (SecurityException e10) {
                                c9232bbM38325J0.f35744a.mo38001a().m37628v().m38562b("Resettable device id encryption failed", e10.getMessage());
                                bArr = new byte[0];
                                c9570ve = c9232bbM38325J0.f36236b;
                                c9570ve.m38319F0().m38461t0();
                                return bArr;
                            }
                        }
                    }
                    C9397l7 c9397l8 = c9232bbM38325J0.f35744a;
                    c9397l8.m37996K().m38143l();
                    c1889d7M10348m0.m10218G(Build.MODEL);
                    c9397l8.m37996K().m38143l();
                    c1889d7M10348m0.m10216F(Build.VERSION.RELEASE);
                    c1889d7M10348m0.m10227M((int) c9397l8.m37996K().m37640o());
                    c1889d7M10348m0.m10223J(c9397l8.m37996K().m37641p());
                    try {
                        if (c9564v8M38354g.m38232o(EnumC9548u8.ANALYTICS_STORAGE) && c9329h6M38424J0.m37918p0() != null) {
                            c1889d7M10348m0.m10259e0(C9232bb.m37632m((String) C9177s.m37507l(c9329h6M38424J0.m37918p0()), Long.toString(c9340i0.f35510i)));
                        }
                        if (!TextUtils.isEmpty(c9329h6M38424J0.m37934x0())) {
                            c1889d7M10348m0.m10221H0((String) C9177s.m37507l(c9329h6M38424J0.m37934x0()));
                        }
                        String strM37916o0 = c9329h6M38424J0.m37916o0();
                        C9570ve c9570ve4 = c9232bbM38325J0.f36236b;
                        List listM38410C0 = c9570ve4.m38319F0().m38410C0(strM37916o0);
                        Iterator it = listM38410C0.iterator();
                        do {
                            if (!it.hasNext()) {
                                c9270df = null;
                                break;
                            }
                            c9270df = (C9270df) it.next();
                        } while (!"_lte".equals(c9270df.f35142c));
                        if (c9270df == null || c9270df.f35144e == null) {
                            C9270df c9270df2 = new C9270df(strM37916o0, "auto", "_lte", c9232bbM38325J0.f35744a.mo38005e().mo46534a(), 0L);
                            listM38410C0.add(c9270df2);
                            c9570ve4.m38319F0().m38406A0(c9270df2);
                        }
                        C2221v7[] c2221v7Arr = new C2221v7[listM38410C0.size()];
                        for (int i10 = 0; i10 < listM38410C0.size(); i10++) {
                            C2203u7 c2203u7M11272R = C2221v7.m11272R();
                            c2203u7M11272R.m11241B(((C9270df) listM38410C0.get(i10)).f35142c);
                            c2203u7M11272R.m11248z(((C9270df) listM38410C0.get(i10)).f35143d);
                            c9570ve4.m38327K0().m37591G(c2203u7M11272R, ((C9270df) listM38410C0.get(i10)).f35144e);
                            c2221v7Arr[i10] = (C2221v7) c2203u7M11272R.m10620v();
                        }
                        c1889d7M10348m0.m10282p1(Arrays.asList(c2221v7Arr));
                        C9570ve c9570ve5 = c9232bbM38325J0.f36236b;
                        c9570ve5.m38368n(c9329h6M38424J0, c1889d7M10348m0);
                        c9570ve5.m38370o(c9329h6M38424J0, c1889d7M10348m0);
                        C9244c6 c9244c6M37642a = C9244c6.m37642a(c9340i0);
                        C9397l7 c9397l9 = c9232bbM38325J0.f35744a;
                        C9304ff c9304ffM37988C = c9397l9.m37988C();
                        Bundle bundle2 = c9244c6M37642a.f35075d;
                        c9304ffM37988C.m37805w(bundle2, c9570ve4.m38319F0().m38417G(str2));
                        c9397l9.m37988C().m37801u(c9244c6M37642a, c9397l9.m38018w().m38056w(str2));
                        bundle2.putLong("_c", 1L);
                        c9397l9.mo38001a().m37628v().m38561a("Marking in-app purchase as real-time");
                        bundle2.putLong("_r", 1L);
                        String str4 = c9340i0.f35509h;
                        bundle2.putString("_o", str4);
                        if (c9397l9.m37988C().m37769P(c1889d7M10348m0.m10232P(), c9329h6M38424J0.m37910l0())) {
                            c9397l9.m37988C().m37756A(bundle2, "_dbg", 1L);
                            c9397l9.m37988C().m37756A(bundle2, "_r", 1L);
                        }
                        C9571w c9571wM38319F0 = c9570ve4.m38319F0();
                        String str5 = c9340i0.f35507f;
                        C9272e0 c9272e0M38465v0 = c9571wM38319F0.m38465v0(str2, str5);
                        if (c9272e0M38465v0 == null) {
                            c9570ve2 = c9570ve5;
                            obj = null;
                            bundle = bundle2;
                            str = str4;
                            c9272e0M37707a = new C9272e0(str2, str5, 0L, 0L, 0L, c9340i0.f35510i, 0L, null, null, null, null);
                            z10 = true;
                            j10 = 0;
                            c2292z6 = c2292z6M10099M;
                        } else {
                            c9570ve2 = c9570ve5;
                            bundle = bundle2;
                            str = str4;
                            z10 = true;
                            obj = null;
                            c2292z6 = c2292z6M10099M;
                            long j11 = c9272e0M38465v0.f35155f;
                            c9272e0M37707a = c9272e0M38465v0.m37707a(c9340i0.f35510i);
                            j10 = j11;
                        }
                        C9272e0 c9272e0 = c9272e0M37707a;
                        c9570ve4.m38319F0().m38467w0(c9272e0);
                        C9397l7 c9397l10 = c9232bbM38325J0.f35744a;
                        boolean z11 = z10;
                        C9570ve c9570ve6 = c9570ve2;
                        try {
                            C9255d0 c9255d0 = new C9255d0(c9397l10, str, str2, str5, c9340i0.f35510i, j10, bundle);
                            C2148r6 c2148r6M11165P = C2166s6.m11165P();
                            c2148r6M11165P.m11146V(c9255d0.f35107d);
                            c2148r6M11165P.m11143R(c9255d0.f35105b);
                            c2148r6M11165P.m11148X(c9255d0.f35108e);
                            C9306g0 c9306g0 = c9255d0.f35109f;
                            C9289f0 c9289f0 = new C9289f0(c9306g0);
                            while (c9289f0.hasNext()) {
                                String next = c9289f0.next();
                                C2220v6 c2220v6M11355S = C2238w6.m11355S();
                                c2220v6M11355S.m11259B(next);
                                Object objM37818a = c9306g0.m37818a(next);
                                if (objM37818a != null) {
                                    c9570ve4.m38327K0().m37592H(c2220v6M11355S, objM37818a);
                                    c2148r6M11165P.m11138H(c2220v6M11355S);
                                }
                            }
                            c1889d7M10348m0.m10262f1(c2148r6M11165P);
                            C1927f7 c1927f7M10648F = C1965h7.m10648F();
                            C2184t6 c2184t6M11237F = C2202u6.m11237F();
                            c2184t6M11237F.m11198B(c9272e0.f35152c);
                            c2184t6M11237F.m11199z(str5);
                            c1927f7M10648F.m10539z(c2184t6M11237F);
                            c1889d7M10348m0.m10233P0(c1927f7M10648F);
                            c1889d7M10348m0.m10217F0(c9570ve4.m38323I0().m37704m(c9329h6M38424J0.m37916o0(), Collections.EMPTY_LIST, c1889d7M10348m0.m10270j1(), Long.valueOf(c2148r6M11165P.m11145U()), Long.valueOf(c2148r6M11165P.m11145U()), false));
                            if (c2148r6M11165P.m11144S()) {
                                c1889d7M10348m0.m10292u1(c2148r6M11165P.m11145U());
                                c1889d7M10348m0.m10296w1(c2148r6M11165P.m11145U());
                            }
                            long jM37852B0 = c9329h6M38424J0.m37852B0();
                            if (jM37852B0 != 0) {
                                c1889d7M10348m0.m10301z(jM37852B0);
                            }
                            long jM37938z0 = c9329h6M38424J0.m37938z0();
                            if (jM37938z0 != 0) {
                                c1889d7M10348m0.m10298x1(jM37938z0);
                            } else if (jM37852B0 != 0) {
                                c1889d7M10348m0.m10298x1(jM37852B0);
                            }
                            String strM37926t0 = c9329h6M38424J0.m37926t0();
                            C2068mg.m11004a();
                            if (c9397l9.m38018w().m38036H(str2, C9277e5.f35192N0) && strM37926t0 != null) {
                                c1889d7M10348m0.m10241U0(strM37926t0);
                            }
                            c9329h6M38424J0.m37909l();
                            c1889d7M10348m0.m10265h0((int) c9329h6M38424J0.m37899g());
                            c9397l9.m38018w().m38029A();
                            c1889d7M10348m0.m10242V(133005L);
                            c1889d7M10348m0.m10286r1(c9397l9.mo38005e().mo46534a());
                            c1889d7M10348m0.m10215E0(z11);
                            c9570ve6.m38387x(c1889d7M10348m0.m10232P(), c1889d7M10348m0);
                            c2292z6.m11512F(c1889d7M10348m0);
                            c9329h6M38424J0.m37850A0(c1889d7M10348m0.m10290t1());
                            c9329h6M38424J0.m37854C0(c1889d7M10348m0.m10294v1());
                            c9570ve4.m38319F0().m38426K0(c9329h6M38424J0, false, false);
                            c9570ve4.m38319F0().m38459s0();
                            c9570ve4.m38319F0().m38461t0();
                            try {
                                return c9570ve4.m38327K0().m37603V(((C1870c7) c2292z6.m10620v()).m11295d());
                            } catch (IOException e11) {
                                c9232bbM38325J0.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to bundle and serialize. appId", C9227b6.m37616x(str2), e11);
                                return obj;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c9232bb = c9232bbM38325J0;
                        }
                    } catch (SecurityException e12) {
                        c9232bb = c9232bbM38325J0;
                        try {
                            c9232bb.f35744a.mo38001a().m37628v().m38562b("app instance id encryption failed", e12.getMessage());
                            bArr = new byte[0];
                            c9570ve = c9232bb.f36236b;
                            c9570ve.m38319F0().m38461t0();
                            return bArr;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } else {
                    c9232bbM38325J0.f35744a.mo38001a().m37628v().m38562b("Log and bundle disabled. package_name", str2);
                    bArr2 = new byte[0];
                }
                c9232bb.f36236b.m38319F0().m38461t0();
                throw th;
            }
            c9232bbM38325J0.f35744a.mo38001a().m37628v().m38562b("Log and bundle not available. package_name", str2);
            bArr2 = new byte[0];
            c9570ve3.m38319F0().m38461t0();
            return bArr2;
        } catch (Throwable th4) {
            th = th4;
            c9232bb = c9232bbM38325J0;
        }
    }
}

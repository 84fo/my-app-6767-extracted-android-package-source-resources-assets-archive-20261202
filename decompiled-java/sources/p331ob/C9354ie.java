package p331ob;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2019k5;
import com.google.android.gms.internal.measurement.C2059m7;
import com.google.android.gms.internal.measurement.C2185t7;
import com.google.android.gms.internal.measurement.EnumC2095o7;
import java.util.Collections;
import java.util.HashMap;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ie */
/* JADX INFO: loaded from: classes.dex */
public final class C9354ie extends C9633zd {
    public C9354ie(C9570ve c9570ve) {
        super(c9570ve);
    }

    /* JADX INFO: renamed from: k */
    private final String m37966k(String str) {
        String strM37676x = this.f36236b.m38316D0().m37676x(str);
        if (TextUtils.isEmpty(strM37676x)) {
            return (String) C9277e5.f35263r.m37699b(null);
        }
        Uri uri = Uri.parse((String) C9277e5.f35263r.m37699b(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM37676x).length() + 1 + String.valueOf(authority).length());
        sb2.append(strM37676x);
        sb2.append(".");
        sb2.append(authority);
        builderBuildUpon.authority(sb2.toString());
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m37967l(String str) {
        String str2 = (String) C9277e5.f35267t.m37699b(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final C9337he m37968i(String str) {
        C9329h6 c9329h6M38424J0;
        C9570ve c9570ve = this.f36236b;
        C9329h6 c9329h6M38424J1 = c9570ve.m38319F0().m38424J0(str);
        C9337he c9337he = null;
        if (c9329h6M38424J1 == null || !c9329h6M38424J1.m37882V()) {
            return new C9337he(m37966k(str), Collections.EMPTY_MAP, EnumC9283eb.GOOGLE_ANALYTICS, null);
        }
        C2059m7 c2059m7M11200G = C2185t7.m11200G();
        c2059m7M11200G.m10993B(2);
        c2059m7M11200G.m10995z((EnumC2095o7) C9177s.m37507l(EnumC2095o7.m11031a(c9329h6M38424J1.m37873M())));
        String strM37918p0 = c9329h6M38424J1.m37918p0();
        C2019k5 c2019k5M37675w = c9570ve.m38316D0().m37675w(str);
        if (c2019k5M37675w == null || (c9329h6M38424J0 = c9570ve.m38319F0().m38424J0(str)) == null || ((!c2019k5M37675w.m10749V() || c2019k5M37675w.m10750W().m11235H() != 100) && !this.f35744a.m37988C().m37769P(str, c9329h6M38424J0.m37910l0()) && (TextUtils.isEmpty(strM37918p0) || Math.abs(strM37918p0.hashCode() % 100) >= c2019k5M37675w.m10750W().m11235H()))) {
            c2059m7M11200G.m10994C(3);
            return new C9337he(m37966k(str), Collections.EMPTY_MAP, EnumC9283eb.GOOGLE_ANALYTICS, (C2185t7) c2059m7M11200G.m10620v());
        }
        String strM37916o0 = c9329h6M38424J1.m37916o0();
        c2059m7M11200G.m10993B(2);
        C2019k5 c2019k5M37675w2 = c9570ve.m38316D0().m37675w(c9329h6M38424J1.m37916o0());
        if (c2019k5M37675w2 == null || !c2019k5M37675w2.m10749V()) {
            this.f35744a.mo38001a().m37629w().m38562b("[sgtm] Missing sgtm_setting in remote config. appId", strM37916o0);
            c2059m7M11200G.m10994C(4);
        } else {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(c9329h6M38424J1.m37910l0())) {
                map.put("x-gtm-server-preview", c9329h6M38424J1.m37910l0());
            }
            String strM11236I = c2019k5M37675w2.m10750W().m11236I();
            EnumC2095o7 enumC2095o7M11031a = EnumC2095o7.m11031a(c9329h6M38424J1.m37873M());
            if (enumC2095o7M11031a != null && enumC2095o7M11031a != EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE) {
                c2059m7M11200G.m10995z(enumC2095o7M11031a);
            } else if (m37967l(c9329h6M38424J1.m37916o0())) {
                c2059m7M11200G.m10995z(EnumC2095o7.PINNED_TO_SERVICE_UPLOAD);
            } else if (TextUtils.isEmpty(strM11236I)) {
                c2059m7M11200G.m10995z(EnumC2095o7.MISSING_SGTM_SERVER_URL);
            } else {
                this.f35744a.mo38001a().m37629w().m38562b("[sgtm] Eligible for client side upload. appId", strM37916o0);
                c2059m7M11200G.m10993B(3);
                c2059m7M11200G.m10995z(EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE);
                c9337he = new C9337he(strM11236I, map, EnumC9283eb.SGTM_CLIENT, (C2185t7) c2059m7M11200G.m10620v());
            }
            c2019k5M37675w2.m10750W().m11233F();
            c2019k5M37675w2.m10750W().m11234G();
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38003c();
            if (TextUtils.isEmpty(strM11236I)) {
                c2059m7M11200G.m10994C(6);
                c9397l7.mo38001a().m37629w().m38562b("[sgtm] Local service, missing sgtm_server_url", c9329h6M38424J1.m37916o0());
            } else {
                c9397l7.mo38001a().m37629w().m38562b("[sgtm] Eligible for local service direct upload. appId", strM37916o0);
                c2059m7M11200G.m10993B(5);
                c2059m7M11200G.m10994C(2);
                c9337he = new C9337he(strM11236I, map, EnumC9283eb.SGTM, (C2185t7) c2059m7M11200G.m10620v());
            }
        }
        return c9337he != null ? c9337he : new C9337he(m37966k(str), Collections.EMPTY_MAP, EnumC9283eb.GOOGLE_ANALYTICS, (C2185t7) c2059m7M11200G.m10620v());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m37969j(String str, EnumC2095o7 enumC2095o7) {
        C2019k5 c2019k5M37675w;
        mo37719h();
        return (enumC2095o7 != EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE || m37967l(str) || (c2019k5M37675w = this.f36236b.m38316D0().m37675w(str)) == null || !c2019k5M37675w.m10749V() || c2019k5M37675w.m10750W().m11236I().isEmpty()) ? false : true;
    }
}

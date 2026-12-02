package p331ob;

import android.annotation.TargetApi;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C1831a6;
import com.google.android.gms.internal.measurement.C1843b;
import com.google.android.gms.internal.measurement.C1870c7;
import com.google.android.gms.internal.measurement.C1886d4;
import com.google.android.gms.internal.measurement.C1889d7;
import com.google.android.gms.internal.measurement.C1907e6;
import com.google.android.gms.internal.measurement.C1908e7;
import com.google.android.gms.internal.measurement.C1924f4;
import com.google.android.gms.internal.measurement.C1945g6;
import com.google.android.gms.internal.measurement.C1999j4;
import com.google.android.gms.internal.measurement.C2002j7;
import com.google.android.gms.internal.measurement.C2037l4;
import com.google.android.gms.internal.measurement.C2039l6;
import com.google.android.gms.internal.measurement.C2040l7;
import com.google.android.gms.internal.measurement.C2068mg;
import com.google.android.gms.internal.measurement.C2094o6;
import com.google.android.gms.internal.measurement.C2110p4;
import com.google.android.gms.internal.measurement.C2130q6;
import com.google.android.gms.internal.measurement.C2148r6;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2185t7;
import com.google.android.gms.internal.measurement.C2203u7;
import com.google.android.gms.internal.measurement.C2220v6;
import com.google.android.gms.internal.measurement.C2221v7;
import com.google.android.gms.internal.measurement.C2224va;
import com.google.android.gms.internal.measurement.C2238w6;
import com.google.android.gms.internal.measurement.C2301zf;
import com.google.android.gms.internal.measurement.InterfaceC2154rc;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import p329o9.C9177s;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.af */
/* JADX INFO: loaded from: classes.dex */
public final class C9219af extends AbstractC9320ge {
    public C9219af(C9570ve c9570ve) {
        super(c9570ve);
    }

    /* JADX INFO: renamed from: A */
    public static final String m37569A(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public static final Object m37570B(C2238w6 c2238w6) {
        if (c2238w6.m11359H()) {
            return c2238w6.m11360I();
        }
        if (c2238w6.m11361J()) {
            return Long.valueOf(c2238w6.m11362K());
        }
        if (c2238w6.m11365N()) {
            return Double.valueOf(c2238w6.m11366O());
        }
        if (c2238w6.m11368R() > 0) {
            return m37580Y(c2238w6.m11367P());
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final void m37571C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m37590z(builder, str3, string, set);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static final void m37572D(StringBuilder sb2, int i10, String str, C2002j7 c2002j7) {
        if (c2002j7 == null) {
            return;
        }
        m37589y(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (c2002j7.m10709I() != 0) {
            m37589y(sb2, 4);
            sb2.append("results: ");
            int i11 = 0;
            for (Long l10 : c2002j7.m10708H()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i11 = i12;
            }
            sb2.append('\n');
        }
        if (c2002j7.m10707G() != 0) {
            m37589y(sb2, 4);
            sb2.append("status: ");
            int i13 = 0;
            for (Long l11 : c2002j7.m10706F()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i13 = i14;
            }
            sb2.append('\n');
        }
        if (c2002j7.m10711K() != 0) {
            m37589y(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i15 = 0;
            for (C2130q6 c2130q6 : c2002j7.m10710J()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb2.append(", ");
                }
                sb2.append(c2130q6.m11091F() ? Integer.valueOf(c2130q6.m11092G()) : null);
                sb2.append(":");
                sb2.append(c2130q6.m11093H() ? Long.valueOf(c2130q6.m11094I()) : null);
                i15 = i16;
            }
            sb2.append("}\n");
        }
        if (c2002j7.m10713M() != 0) {
            m37589y(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i17 = 0;
            for (C2040l7 c2040l7 : c2002j7.m10712L()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb2.append(", ");
                }
                sb2.append(c2040l7.m10889F() ? Integer.valueOf(c2040l7.m10890G()) : null);
                sb2.append(": [");
                Iterator it = c2040l7.m10891H().iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i20 = i19 + 1;
                    if (i19 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i19 = i20;
                }
                sb2.append("]");
                i17 = i18;
            }
            sb2.append("}\n");
        }
        m37589y(sb2, 3);
        sb2.append("}\n");
    }

    /* JADX INFO: renamed from: E */
    public static final void m37573E(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        m37589y(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    /* JADX INFO: renamed from: F */
    public static final void m37574F(StringBuilder sb2, int i10, String str, C1999j4 c1999j4) {
        String str2;
        if (c1999j4 == null) {
            return;
        }
        m37589y(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (c1999j4.m10684F()) {
            int iM10693R = c1999j4.m10693R();
            if (iM10693R == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iM10693R == 2) {
                str2 = "LESS_THAN";
            } else if (iM10693R != 3) {
                str2 = iM10693R != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            m37573E(sb2, i10, "comparison_type", str2);
        }
        if (c1999j4.m10685G()) {
            m37573E(sb2, i10, "match_as_float", Boolean.valueOf(c1999j4.m10686H()));
        }
        if (c1999j4.m10687I()) {
            m37573E(sb2, i10, "comparison_value", c1999j4.m10688J());
        }
        if (c1999j4.m10689K()) {
            m37573E(sb2, i10, "min_comparison_value", c1999j4.m10690L());
        }
        if (c1999j4.m10691M()) {
            m37573E(sb2, i10, "max_comparison_value", c1999j4.m10692N());
        }
        m37589y(sb2, i10);
        sb2.append("}\n");
    }

    /* JADX INFO: renamed from: O */
    public static boolean m37575O(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m37576P(List list, int i10) {
        if (i10 < list.size() * 64) {
            return ((1 << (i10 % 64)) & ((Long) list.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public static List m37577Q(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 * 64) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: W */
    public static InterfaceC2154rc m37578W(InterfaceC2154rc interfaceC2154rc, byte[] bArr) {
        C2224va c2224vaM11296a = C2224va.m11296a();
        return c2224vaM11296a != null ? interfaceC2154rc.mo11156Q(bArr, c2224vaM11296a) : interfaceC2154rc.mo11155A(bArr);
    }

    /* JADX INFO: renamed from: X */
    public static int m37579X(C1889d7 c1889d7, String str) {
        for (int i10 = 0; i10 < c1889d7.m10272k1(); i10++) {
            if (str.equals(c1889d7.m10274l1(i10).m11276H())) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Y */
    public static Bundle[] m37580Y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2238w6 c2238w6 = (C2238w6) it.next();
            if (c2238w6 != null) {
                Bundle bundle = new Bundle();
                for (C2238w6 c2238w7 : c2238w6.m11367P()) {
                    if (c2238w7.m11359H()) {
                        bundle.putString(c2238w7.m11358G(), c2238w7.m11360I());
                    } else if (c2238w7.m11361J()) {
                        bundle.putLong(c2238w7.m11358G(), c2238w7.m11362K());
                    } else if (c2238w7.m11365N()) {
                        bundle.putDouble(c2238w7.m11358G(), c2238w7.m11366O());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: o */
    public static final void m37581o(C2148r6 c2148r6, String str, Object obj) {
        List listM11150z = c2148r6.m11150z();
        int i10 = 0;
        while (true) {
            if (i10 >= listM11150z.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((C2238w6) listM11150z.get(i10)).m11358G())) {
                break;
            } else {
                i10++;
            }
        }
        C2220v6 c2220v6M11355S = C2238w6.m11355S();
        c2220v6M11355S.m11259B(str);
        c2220v6M11355S.m11263G(((Long) obj).longValue());
        if (i10 >= 0) {
            c2148r6.m11136F(i10, c2220v6M11355S);
        } else {
            c2148r6.m11138H(c2220v6M11355S);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m37582p(C9340i0 c9340i0, C9338hf c9338hf) {
        C9177s.m37507l(c9340i0);
        C9177s.m37507l(c9338hf);
        return !TextUtils.isEmpty(c9338hf.f35476g);
    }

    /* JADX INFO: renamed from: q */
    public static final Bundle m37583q(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2238w6 c2238w6 = (C2238w6) it.next();
            String strM11358G = c2238w6.m11358G();
            if (c2238w6.m11365N()) {
                bundle.putDouble(strM11358G, c2238w6.m11366O());
            } else if (c2238w6.m11363L()) {
                bundle.putFloat(strM11358G, c2238w6.m11364M());
            } else if (c2238w6.m11359H()) {
                bundle.putString(strM11358G, c2238w6.m11360I());
            } else if (c2238w6.m11361J()) {
                bundle.putLong(strM11358G, c2238w6.m11362K());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: r */
    public static final C2238w6 m37584r(C2166s6 c2166s6, String str) {
        for (C2238w6 c2238w6 : c2166s6.m11168F()) {
            if (c2238w6.m11358G().equals(str)) {
                return c2238w6;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final Map m37585s(C2166s6 c2166s6, String... strArr) {
        Object objM37570B;
        HashMap map = new HashMap();
        for (C2238w6 c2238w6 : c2166s6.m11168F()) {
            if (Arrays.asList(strArr).contains(c2238w6.m11358G()) && (objM37570B = m37570B(c2238w6)) != null) {
                map.put(c2238w6.m11358G(), objM37570B);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    public static final Map m37586t(C2166s6 c2166s6, String str) {
        Object objM37570B;
        HashMap map = new HashMap();
        for (C2238w6 c2238w6 : c2166s6.m11168F()) {
            if (c2238w6.m11358G().startsWith("gad_") && (objM37570B = m37570B(c2238w6)) != null) {
                map.put(c2238w6.m11358G(), objM37570B);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: u */
    public static final Object m37587u(C2166s6 c2166s6, String str) {
        C2238w6 c2238w6M37584r = m37584r(c2166s6, str);
        if (c2238w6M37584r == null) {
            return null;
        }
        return m37570B(c2238w6M37584r);
    }

    /* JADX INFO: renamed from: v */
    public static final Object m37588v(C2166s6 c2166s6, String str, Object obj) {
        Object objM37587u = m37587u(c2166s6, str);
        return objM37587u == null ? obj : objM37587u;
    }

    /* JADX INFO: renamed from: y */
    public static final void m37589y(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m37590z(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: G */
    public final void m37591G(C2203u7 c2203u7, Object obj) {
        C9177s.m37507l(obj);
        c2203u7.m11243D();
        c2203u7.m11245G();
        c2203u7.m11247J();
        if (obj instanceof String) {
            c2203u7.m11242C((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c2203u7.m11244F(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c2203u7.m11246H(((Double) obj).doubleValue());
        } else {
            this.f35744a.mo38001a().m37621o().m38562b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m37592H(C2220v6 c2220v6, Object obj) {
        C9177s.m37507l(obj);
        c2220v6.m11262F();
        c2220v6.m11264H();
        c2220v6.m11266M();
        c2220v6.m11270S();
        if (obj instanceof String) {
            c2220v6.m11261D((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c2220v6.m11263G(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            c2220v6.m11265J(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f35744a.mo38001a().m37621o().m38562b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C2220v6 c2220v6M11355S = C2238w6.m11355S();
                for (String str : bundle.keySet()) {
                    C2220v6 c2220v6M11355S2 = C2238w6.m11355S();
                    c2220v6M11355S2.m11259B(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        c2220v6M11355S2.m11263G(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        c2220v6M11355S2.m11261D((String) obj2);
                    } else if (obj2 instanceof Double) {
                        c2220v6M11355S2.m11265J(((Double) obj2).doubleValue());
                    }
                    c2220v6M11355S.m11268P(c2220v6M11355S2);
                }
                if (c2220v6M11355S.m11267O() > 0) {
                    arrayList.add((C2238w6) c2220v6M11355S.m10620v());
                }
            }
        }
        c2220v6.m11269R(arrayList);
    }

    @TargetApi(BacktraceMetrics.defaultTimeIntervalInMin)
    /* JADX INFO: renamed from: I */
    public final C9569vd m37593I(String str, C1889d7 c1889d7, C2148r6 c2148r6, String str2) {
        int iIndexOf;
        C2301zf.m11531a();
        C9397l7 c9397l7 = this.f35744a;
        if (!c9397l7.m38018w().m38036H(str, C9277e5.f35198Q0)) {
            return null;
        }
        long jMo46534a = c9397l7.mo38005e().mo46534a();
        Set setM38567a = C9634ze.m38567a(c9397l7.m38018w().m38031C(str, C9277e5.f35272v0).split(","));
        C9570ve c9570ve = this.f36236b;
        C9354ie c9354ieM38314C0 = c9570ve.m38314C0();
        String strM37676x = c9354ieM38314C0.f36236b.m38316D0().m37676x(str);
        Uri.Builder builder = new Uri.Builder();
        C9397l7 c9397l8 = c9354ieM38314C0.f35744a;
        builder.scheme(c9397l8.m38018w().m38031C(str, C9277e5.f35258o0));
        if (TextUtils.isEmpty(strM37676x)) {
            builder.authority(c9397l8.m38018w().m38031C(str, C9277e5.f35260p0));
        } else {
            String strM38031C = c9397l8.m38018w().m38031C(str, C9277e5.f35260p0);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM37676x).length() + 1 + String.valueOf(strM38031C).length());
            sb2.append(strM37676x);
            sb2.append(".");
            sb2.append(strM38031C);
            builder.authority(sb2.toString());
        }
        builder.path(c9397l8.m38018w().m38031C(str, C9277e5.f35262q0));
        m37590z(builder, "gmp_app_id", c1889d7.m10212C0(), setM38567a);
        c9397l7.m38018w().m38029A();
        m37590z(builder, "gmp_version", String.valueOf(133005L), setM38567a);
        String strM10257d0 = c1889d7.m10257d0();
        C9406m c9406mM38018w = c9397l7.m38018w();
        C9260d5 c9260d5 = C9277e5.f35204T0;
        if (c9406mM38018w.m38036H(str, c9260d5) && c9570ve.m38316D0().m37659N(str)) {
            strM10257d0 = BuildConfig.FLAVOR;
        }
        m37590z(builder, "app_instance_id", strM10257d0, setM38567a);
        m37590z(builder, "rdid", c1889d7.m10244W(), setM38567a);
        m37590z(builder, "bundle_id", c1889d7.m10232P(), setM38567a);
        String strM11142P = c2148r6.m11142P();
        String strM38474a = C9580w8.m38474a(strM11142P);
        if (true != TextUtils.isEmpty(strM38474a)) {
            strM11142P = strM38474a;
        }
        m37590z(builder, "app_event_name", strM11142P, setM38567a);
        m37590z(builder, "app_version", String.valueOf(c1889d7.m10222I0()), setM38567a);
        String strM10213D = c1889d7.m10213D();
        if (c9397l7.m38018w().m38036H(str, c9260d5) && c9570ve.m38316D0().m37656K(str) && !TextUtils.isEmpty(strM10213D) && (iIndexOf = strM10213D.indexOf(".")) != -1) {
            strM10213D = strM10213D.substring(0, iIndexOf);
        }
        m37590z(builder, "os_version", strM10213D, setM38567a);
        m37590z(builder, "timestamp", String.valueOf(c2148r6.m11145U()), setM38567a);
        if (c1889d7.m10250Z()) {
            m37590z(builder, "lat", "1", setM38567a);
        }
        m37590z(builder, "privacy_sandbox_version", String.valueOf(c1889d7.m10281p0()), setM38567a);
        m37590z(builder, "trigger_uri_source", "1", setM38567a);
        m37590z(builder, "trigger_uri_timestamp", String.valueOf(jMo46534a), setM38567a);
        m37590z(builder, "request_uuid", str2, setM38567a);
        List<C2238w6> listM11150z = c2148r6.m11150z();
        Bundle bundle = new Bundle();
        for (C2238w6 c2238w6 : listM11150z) {
            String strM11358G = c2238w6.m11358G();
            if (c2238w6.m11365N()) {
                bundle.putString(strM11358G, String.valueOf(c2238w6.m11366O()));
            } else if (c2238w6.m11363L()) {
                bundle.putString(strM11358G, String.valueOf(c2238w6.m11364M()));
            } else if (c2238w6.m11359H()) {
                bundle.putString(strM11358G, c2238w6.m11360I());
            } else if (c2238w6.m11361J()) {
                bundle.putString(strM11358G, String.valueOf(c2238w6.m11362K()));
            }
        }
        m37571C(builder, c9397l7.m38018w().m38031C(str, C9277e5.f35270u0).split("\\|"), bundle, setM38567a);
        List<C2221v7> listM10270j1 = c1889d7.m10270j1();
        Bundle bundle2 = new Bundle();
        for (C2221v7 c2221v7 : listM10270j1) {
            String strM11276H = c2221v7.m11276H();
            if (c2221v7.m11283O()) {
                bundle2.putString(strM11276H, String.valueOf(c2221v7.m11284P()));
            } else if (c2221v7.m11281M()) {
                bundle2.putString(strM11276H, String.valueOf(c2221v7.m11282N()));
            } else if (c2221v7.m11277I()) {
                bundle2.putString(strM11276H, c2221v7.m11278J());
            } else if (c2221v7.m11279K()) {
                bundle2.putString(strM11276H, String.valueOf(c2221v7.m11280L()));
            }
        }
        m37571C(builder, c9397l7.m38018w().m38031C(str, C9277e5.f35268t0).split("\\|"), bundle2, setM38567a);
        m37590z(builder, "dma", true != c1889d7.m10273l0() ? "0" : "1", setM38567a);
        if (!c1889d7.m10277n0().isEmpty()) {
            m37590z(builder, "dma_cps", c1889d7.m10277n0(), setM38567a);
        }
        if (c1889d7.m10289t0()) {
            C1831a6 c1831a6M10291u0 = c1889d7.m10291u0();
            if (!c1831a6M10291u0.m9974R().isEmpty()) {
                m37590z(builder, "dl_gclid", c1831a6M10291u0.m9974R(), setM38567a);
            }
            if (!c1831a6M10291u0.m9976U().isEmpty()) {
                m37590z(builder, "dl_gbraid", c1831a6M10291u0.m9976U(), setM38567a);
            }
            if (!c1831a6M10291u0.m9978W().isEmpty()) {
                m37590z(builder, "dl_gs", c1831a6M10291u0.m9978W(), setM38567a);
            }
            if (c1831a6M10291u0.m9980Y() > 0) {
                m37590z(builder, "dl_ss_ts", String.valueOf(c1831a6M10291u0.m9980Y()), setM38567a);
            }
            if (!c1831a6M10291u0.m9982a0().isEmpty()) {
                m37590z(builder, "mr_gclid", c1831a6M10291u0.m9982a0(), setM38567a);
            }
            if (!c1831a6M10291u0.m9984c0().isEmpty()) {
                m37590z(builder, "mr_gbraid", c1831a6M10291u0.m9984c0(), setM38567a);
            }
            if (!c1831a6M10291u0.m9986e0().isEmpty()) {
                m37590z(builder, "mr_gs", c1831a6M10291u0.m9986e0(), setM38567a);
            }
            if (c1831a6M10291u0.m9988g0() > 0) {
                m37590z(builder, "mr_click_ts", String.valueOf(c1831a6M10291u0.m9988g0()), setM38567a);
            }
        }
        return new C9569vd(builder.build().toString(), jMo46534a, 1);
    }

    /* JADX INFO: renamed from: J */
    public final C2166s6 m37594J(C9255d0 c9255d0) {
        C2148r6 c2148r6M11165P = C2166s6.m11165P();
        c2148r6M11165P.m11148X(c9255d0.f35108e);
        C9306g0 c9306g0 = c9255d0.f35109f;
        C9289f0 c9289f0 = new C9289f0(c9306g0);
        while (c9289f0.hasNext()) {
            String next = c9289f0.next();
            C2220v6 c2220v6M11355S = C2238w6.m11355S();
            c2220v6M11355S.m11259B(next);
            Object objM37818a = c9306g0.m37818a(next);
            C9177s.m37507l(objM37818a);
            m37592H(c2220v6M11355S, objM37818a);
            c2148r6M11165P.m11138H(c2220v6M11355S);
        }
        String str = c9255d0.f35106c;
        if (!TextUtils.isEmpty(str) && c9306g0.m37818a("_o") == null) {
            C2220v6 c2220v6M11355S2 = C2238w6.m11355S();
            c2220v6M11355S2.m11259B("_o");
            c2220v6M11355S2.m11261D(str);
            c2148r6M11165P.m11137G((C2238w6) c2220v6M11355S2.m10620v());
        }
        return (C2166s6) c2148r6M11165P.m10620v();
    }

    /* JADX INFO: renamed from: K */
    public final String m37595K(C1870c7 c1870c7) {
        String str;
        String str2;
        String str3;
        C1907e6 c1907e6M10434b1;
        if (c1870c7 == null) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        if (c1870c7.m10107K()) {
            m37573E(sb2, 0, "upload_subdomain", c1870c7.m10108L());
        }
        if (c1870c7.m10105I()) {
            m37573E(sb2, 0, "sgtm_join_id", c1870c7.m10106J());
        }
        for (C1908e7 c1908e7 : c1870c7.m10102F()) {
            if (c1908e7 != null) {
                m37589y(sb2, 1);
                sb2.append("bundle {\n");
                if (c1908e7.m10451h0()) {
                    m37573E(sb2, 1, "protocol_version", Integer.valueOf(c1908e7.m10455i1()));
                }
                C2068mg.m11004a();
                C9397l7 c9397l7 = this.f35744a;
                if (c9397l7.m38018w().m38036H(c1908e7.m10365F(), C9277e5.f35192N0) && c1908e7.m10397O0()) {
                    m37573E(sb2, 1, "session_stitching_token", c1908e7.m10400P0());
                }
                m37573E(sb2, 1, "platform", c1908e7.m10358C2());
                if (c1908e7.m10373H()) {
                    m37573E(sb2, 1, "gmp_version", Long.valueOf(c1908e7.m10377I()));
                }
                if (c1908e7.m10381J()) {
                    m37573E(sb2, 1, "uploading_gmp_version", Long.valueOf(c1908e7.m10384K()));
                }
                if (c1908e7.m10385K0()) {
                    m37573E(sb2, 1, "dynamite_version", Long.valueOf(c1908e7.m10388L0()));
                }
                if (c1908e7.m10439d0()) {
                    m37573E(sb2, 1, "config_version", Long.valueOf(c1908e7.m10442e0()));
                }
                m37573E(sb2, 1, "gmp_app_id", c1908e7.m10418W());
                m37573E(sb2, 1, "app_id", c1908e7.m10365F());
                m37573E(sb2, 1, "app_version", c1908e7.m10369G());
                if (c1908e7.m10433b0()) {
                    m37573E(sb2, 1, "app_version_major", Integer.valueOf(c1908e7.m10436c0()));
                }
                m37573E(sb2, 1, "firebase_instance_id", c1908e7.m10430a0());
                if (c1908e7.m10399P()) {
                    m37573E(sb2, 1, "dev_cert_hash", Long.valueOf(c1908e7.m10404R()));
                }
                m37573E(sb2, 1, "app_store", c1908e7.m10380I2());
                if (c1908e7.m10483s2()) {
                    m37573E(sb2, 1, "upload_timestamp_millis", Long.valueOf(c1908e7.m10486t2()));
                }
                if (c1908e7.m10489u2()) {
                    m37573E(sb2, 1, "start_timestamp_millis", Long.valueOf(c1908e7.m10492v2()));
                }
                if (c1908e7.m10495w2()) {
                    m37573E(sb2, 1, "end_timestamp_millis", Long.valueOf(c1908e7.m10498x2()));
                }
                if (c1908e7.m10501y2()) {
                    m37573E(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(c1908e7.m10504z2()));
                }
                if (c1908e7.m10352A2()) {
                    m37573E(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(c1908e7.m10355B2()));
                }
                m37573E(sb2, 1, "app_instance_id", c1908e7.m10396O());
                m37573E(sb2, 1, "resettable_device_id", c1908e7.m10387L());
                m37573E(sb2, 1, "ds_id", c1908e7.m10448g0());
                if (c1908e7.m10390M()) {
                    m37573E(sb2, 1, "limited_ad_tracking", Boolean.valueOf(c1908e7.m10393N()));
                }
                m37573E(sb2, 1, "os_version", c1908e7.m10361D2());
                m37573E(sb2, 1, Payload.DEVICE_MODEL, c1908e7.m10364E2());
                m37573E(sb2, 1, "user_default_language", c1908e7.m10368F2());
                if (c1908e7.m10372G2()) {
                    m37573E(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(c1908e7.m10376H2()));
                }
                if (c1908e7.m10407S()) {
                    m37573E(sb2, 1, "bundle_sequential_index", Integer.valueOf(c1908e7.m10412U()));
                }
                if (c1908e7.m10437c1()) {
                    m37573E(sb2, 1, "delivery_index", Integer.valueOf(c1908e7.m10440d1()));
                }
                if (c1908e7.m10421X()) {
                    m37573E(sb2, 1, "service_upload", Boolean.valueOf(c1908e7.m10424Y()));
                }
                m37573E(sb2, 1, "health_monitor", c1908e7.m10415V());
                if (c1908e7.m10378I0()) {
                    m37573E(sb2, 1, "retry_counter", Integer.valueOf(c1908e7.m10382J0()));
                }
                if (c1908e7.m10391M0()) {
                    m37573E(sb2, 1, "consent_signals", c1908e7.m10394N0());
                }
                if (c1908e7.m10416V0()) {
                    m37573E(sb2, 1, "is_dma_region", Boolean.valueOf(c1908e7.m10419W0()));
                }
                if (c1908e7.m10422X0()) {
                    m37573E(sb2, 1, "core_platform_services", c1908e7.m10425Y0());
                }
                if (c1908e7.m10410T0()) {
                    m37573E(sb2, 1, "consent_diagnostics", c1908e7.m10413U0());
                }
                if (c1908e7.m10402Q0()) {
                    m37573E(sb2, 1, "target_os_version", Long.valueOf(c1908e7.m10405R0()));
                }
                C2301zf.m11531a();
                if (c9397l7.m38018w().m38036H(c1908e7.m10365F(), C9277e5.f35198Q0)) {
                    m37573E(sb2, 1, "ad_services_version", Integer.valueOf(c1908e7.m10428Z0()));
                    if (c1908e7.m10431a1() && (c1907e6M10434b1 = c1908e7.m10434b1()) != null) {
                        m37589y(sb2, 2);
                        sb2.append("attribution_eligibility_status {\n");
                        m37573E(sb2, 2, "eligible", Boolean.valueOf(c1907e6M10434b1.m10333F()));
                        m37573E(sb2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(c1907e6M10434b1.m10334G()));
                        m37573E(sb2, 2, "pre_r", Boolean.valueOf(c1907e6M10434b1.m10335H()));
                        m37573E(sb2, 2, "r_extensions_too_old", Boolean.valueOf(c1907e6M10434b1.m10336I()));
                        m37573E(sb2, 2, "adservices_extension_too_old", Boolean.valueOf(c1907e6M10434b1.m10337J()));
                        m37573E(sb2, 2, "ad_storage_not_allowed", Boolean.valueOf(c1907e6M10434b1.m10338K()));
                        m37573E(sb2, 2, "measurement_manager_disabled", Boolean.valueOf(c1907e6M10434b1.m10339L()));
                        m37589y(sb2, 2);
                        sb2.append("}\n");
                    }
                }
                if (c1908e7.m10443e1()) {
                    C1831a6 c1831a6M10446f1 = c1908e7.m10446f1();
                    m37589y(sb2, 2);
                    sb2.append("ad_campaign_info {\n");
                    if (c1831a6M10446f1.m9973P()) {
                        m37573E(sb2, 2, "deep_link_gclid", c1831a6M10446f1.m9974R());
                    }
                    if (c1831a6M10446f1.m9975S()) {
                        m37573E(sb2, 2, "deep_link_gbraid", c1831a6M10446f1.m9976U());
                    }
                    if (c1831a6M10446f1.m9977V()) {
                        m37573E(sb2, 2, "deep_link_gad_source", c1831a6M10446f1.m9978W());
                    }
                    if (c1831a6M10446f1.m9979X()) {
                        m37573E(sb2, 2, "deep_link_session_millis", Long.valueOf(c1831a6M10446f1.m9980Y()));
                    }
                    if (c1831a6M10446f1.m9981Z()) {
                        m37573E(sb2, 2, "market_referrer_gclid", c1831a6M10446f1.m9982a0());
                    }
                    if (c1831a6M10446f1.m9983b0()) {
                        m37573E(sb2, 2, "market_referrer_gbraid", c1831a6M10446f1.m9984c0());
                    }
                    if (c1831a6M10446f1.m9985d0()) {
                        m37573E(sb2, 2, "market_referrer_gad_source", c1831a6M10446f1.m9986e0());
                    }
                    if (c1831a6M10446f1.m9987f0()) {
                        m37573E(sb2, 2, "market_referrer_click_millis", Long.valueOf(c1831a6M10446f1.m9988g0()));
                    }
                    m37589y(sb2, 2);
                    sb2.append("}\n");
                }
                if (c1908e7.m10454i0()) {
                    m37573E(sb2, 1, "batching_timestamp_millis", Long.valueOf(c1908e7.m10457j0()));
                }
                if (c1908e7.m10449g1()) {
                    C2185t7 c2185t7M10452h1 = c1908e7.m10452h1();
                    m37589y(sb2, 2);
                    sb2.append("sgtm_diagnostics {\n");
                    int iM11205K = c2185t7M10452h1.m11205K();
                    if (iM11205K == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iM11205K == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iM11205K != 3) {
                        str2 = iM11205K != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    m37573E(sb2, 2, "upload_type", str2);
                    m37573E(sb2, 2, "client_upload_eligibility", c2185t7M10452h1.m11203F().name());
                    int iM11206L = c2185t7M10452h1.m11206L();
                    if (iM11206L == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iM11206L == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iM11206L == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iM11206L != 4) {
                        str3 = iM11206L != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    m37573E(sb2, 2, "service_upload_eligibility", str3);
                    m37589y(sb2, 2);
                    sb2.append("}\n");
                }
                if (c1908e7.m10460k0()) {
                    C2094o6 c2094o6M10462l0 = c1908e7.m10462l0();
                    m37589y(sb2, 2);
                    sb2.append("consent_info_extra {\n");
                    for (C2039l6 c2039l6 : c2094o6M10462l0.m11029F()) {
                        m37589y(sb2, 3);
                        sb2.append("limited_data_modes {\n");
                        int iM10883H = c2039l6.m10883H();
                        if (iM10883H == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iM10883H == 2) {
                            str = "AD_STORAGE";
                        } else if (iM10883H != 3) {
                            str = iM10883H != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        m37573E(sb2, 3, Payload.TYPE, str);
                        int iM10884I = c2039l6.m10884I();
                        m37573E(sb2, 3, "mode", iM10884I != 1 ? iM10884I != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        m37589y(sb2, 3);
                        sb2.append("}\n");
                    }
                    m37589y(sb2, 2);
                    sb2.append("}\n");
                }
                List<C2221v7> listM10474p2 = c1908e7.m10474p2();
                if (listM10474p2 != null) {
                    for (C2221v7 c2221v7 : listM10474p2) {
                        if (c2221v7 != null) {
                            m37589y(sb2, 2);
                            sb2.append("user_property {\n");
                            m37573E(sb2, 2, "set_timestamp_millis", c2221v7.m11274F() ? Long.valueOf(c2221v7.m11275G()) : null);
                            m37573E(sb2, 2, "name", c9397l7.m37989D().m38208c(c2221v7.m11276H()));
                            m37573E(sb2, 2, "string_value", c2221v7.m11278J());
                            m37573E(sb2, 2, "int_value", c2221v7.m11279K() ? Long.valueOf(c2221v7.m11280L()) : null);
                            m37573E(sb2, 2, "double_value", c2221v7.m11283O() ? Double.valueOf(c2221v7.m11284P()) : null);
                            m37589y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C1945g6> listM10427Z = c1908e7.m10427Z();
                if (listM10427Z != null) {
                    for (C1945g6 c1945g6 : listM10427Z) {
                        if (c1945g6 != null) {
                            m37589y(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (c1945g6.m10586F()) {
                                m37573E(sb2, 2, "audience_id", Integer.valueOf(c1945g6.m10587G()));
                            }
                            if (c1945g6.m10591K()) {
                                m37573E(sb2, 2, "new_audience", Boolean.valueOf(c1945g6.m10592L()));
                            }
                            m37572D(sb2, 2, "current_data", c1945g6.m10588H());
                            if (c1945g6.m10589I()) {
                                m37572D(sb2, 2, "previous_data", c1945g6.m10590J());
                            }
                            m37589y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C2166s6> listM10459j2 = c1908e7.m10459j2();
                if (listM10459j2 != null) {
                    for (C2166s6 c2166s6 : listM10459j2) {
                        if (c2166s6 != null) {
                            m37589y(sb2, 2);
                            sb2.append("event {\n");
                            m37573E(sb2, 2, "name", c9397l7.m37989D().m38206a(c2166s6.m11171I()));
                            if (c2166s6.m11172J()) {
                                m37573E(sb2, 2, "timestamp_millis", Long.valueOf(c2166s6.m11173K()));
                            }
                            if (c2166s6.m11174L()) {
                                m37573E(sb2, 2, "previous_timestamp_millis", Long.valueOf(c2166s6.m11175M()));
                            }
                            if (c2166s6.m11176N()) {
                                m37573E(sb2, 2, "count", Integer.valueOf(c2166s6.m11177O()));
                            }
                            if (c2166s6.m11169G() != 0) {
                                m37607w(sb2, 2, c2166s6.m11168F());
                            }
                            m37589y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                m37589y(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("} // End-of-batch\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: L */
    public final String m37596L(C1886d4 c1886d4) {
        if (c1886d4 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (c1886d4.m10186F()) {
            m37573E(sb2, 0, "filter_id", Integer.valueOf(c1886d4.m10187G()));
        }
        m37573E(sb2, 0, "event_name", this.f35744a.m37989D().m38206a(c1886d4.m10188H()));
        String strM37569A = m37569A(c1886d4.m10194N(), c1886d4.m10195O(), c1886d4.m10197R());
        if (!strM37569A.isEmpty()) {
            m37573E(sb2, 0, "filter_type", strM37569A);
        }
        if (c1886d4.m10192L()) {
            m37574F(sb2, 1, "event_count_filter", c1886d4.m10193M());
        }
        if (c1886d4.m10190J() > 0) {
            sb2.append("  filters {\n");
            Iterator it = c1886d4.m10189I().iterator();
            while (it.hasNext()) {
                m37608x(sb2, 2, (C1924f4) it.next());
            }
        }
        m37589y(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: M */
    public final String m37597M(C2037l4 c2037l4) {
        if (c2037l4 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (c2037l4.m10872F()) {
            m37573E(sb2, 0, "filter_id", Integer.valueOf(c2037l4.m10873G()));
        }
        m37573E(sb2, 0, "property_name", this.f35744a.m37989D().m38208c(c2037l4.m10874H()));
        String strM37569A = m37569A(c2037l4.m10876J(), c2037l4.m10877K(), c2037l4.m10879M());
        if (!strM37569A.isEmpty()) {
            m37573E(sb2, 0, "filter_type", strM37569A);
        }
        m37608x(sb2, 1, c2037l4.m10875I());
        sb2.append("}\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: N */
    public final Parcelable m37598N(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (C9976b.a unused) {
            this.f35744a.mo38001a().m37621o().m38561a("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    /* JADX INFO: renamed from: R */
    public final List m37599R(List list, List list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f35744a.mo38001a().m37624r().m38562b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f35744a.mo38001a().m37624r().m38563c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m37600S(long j10, long j11) {
        return j10 == 0 || j11 <= 0 || Math.abs(this.f35744a.mo38005e().mo46534a() - j10) > j11;
    }

    /* JADX INFO: renamed from: T */
    public final long m37601T(byte[] bArr) {
        C9177s.m37507l(bArr);
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.m37988C().mo37719h();
        MessageDigest messageDigestM37744C = C9304ff.m37744C();
        if (messageDigestM37744C != null) {
            return C9304ff.m37745D(messageDigestM37744C.digest(bArr));
        }
        c9397l7.mo38001a().m37621o().m38561a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: renamed from: U */
    public final long m37602U(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m37601T(str.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX INFO: renamed from: V */
    public final byte[] m37603V(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to gzip content", e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final Map m37604Z(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z11 = obj instanceof Parcelable[];
            if (z11 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z11) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m37604Z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            Object obj2 = arrayList2.get(i10);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m37604Z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m37604Z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final C9340i0 m37605m(C1843b c1843b) {
        Object obj;
        Bundle bundleM37606n = m37606n(c1843b.m10046f(), true);
        String string = (!bundleM37606n.containsKey("_o") || (obj = bundleM37606n.get("_o")) == null) ? Payload.TYPE_APP : obj.toString();
        String strM38475b = C9580w8.m38475b(c1843b.m10042b());
        if (strM38475b == null) {
            strM38475b = c1843b.m10042b();
        }
        return new C9340i0(strM38475b, new C9306g0(bundleM37606n), string, c1843b.m10041a());
    }

    /* JADX INFO: renamed from: n */
    public final Bundle m37606n(Map map, boolean z10) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z10) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(m37606n((Map) arrayList.get(i10), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: w */
    public final void m37607w(StringBuilder sb2, int i10, List list) {
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2238w6 c2238w6 = (C2238w6) it.next();
            if (c2238w6 != null) {
                m37589y(sb2, i11);
                sb2.append("param {\n");
                m37573E(sb2, i11, "name", c2238w6.m11357F() ? this.f35744a.m37989D().m38207b(c2238w6.m11358G()) : null);
                m37573E(sb2, i11, "string_value", c2238w6.m11359H() ? c2238w6.m11360I() : null);
                m37573E(sb2, i11, "int_value", c2238w6.m11361J() ? Long.valueOf(c2238w6.m11362K()) : null);
                m37573E(sb2, i11, "double_value", c2238w6.m11365N() ? Double.valueOf(c2238w6.m11366O()) : null);
                if (c2238w6.m11368R() > 0) {
                    m37607w(sb2, i11, c2238w6.m11367P());
                }
                m37589y(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m37608x(StringBuilder sb2, int i10, C1924f4 c1924f4) {
        String str;
        if (c1924f4 == null) {
            return;
        }
        m37589y(sb2, i10);
        sb2.append("filter {\n");
        if (c1924f4.m10530J()) {
            m37573E(sb2, i10, "complement", Boolean.valueOf(c1924f4.m10531K()));
        }
        if (c1924f4.m10532L()) {
            m37573E(sb2, i10, "param_name", this.f35744a.m37989D().m38207b(c1924f4.m10533M()));
        }
        if (c1924f4.m10526F()) {
            int i11 = i10 + 1;
            C2110p4 c2110p4M10527G = c1924f4.m10527G();
            if (c2110p4M10527G != null) {
                m37589y(sb2, i11);
                sb2.append("string_filter {\n");
                if (c2110p4M10527G.m11065F()) {
                    switch (c2110p4M10527G.m11072O()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    m37573E(sb2, i11, "match_type", str);
                }
                if (c2110p4M10527G.m11066G()) {
                    m37573E(sb2, i11, "expression", c2110p4M10527G.m11067H());
                }
                if (c2110p4M10527G.m11068I()) {
                    m37573E(sb2, i11, "case_sensitive", Boolean.valueOf(c2110p4M10527G.m11069J()));
                }
                if (c2110p4M10527G.m11071L() > 0) {
                    m37589y(sb2, i10 + 2);
                    sb2.append("expression_list {\n");
                    for (String str2 : c2110p4M10527G.m11070K()) {
                        m37589y(sb2, i10 + 3);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                m37589y(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (c1924f4.m10528H()) {
            m37574F(sb2, i10 + 1, "number_filter", c1924f4.m10529I());
        }
        m37589y(sb2, i10);
        sb2.append("}\n");
    }
}

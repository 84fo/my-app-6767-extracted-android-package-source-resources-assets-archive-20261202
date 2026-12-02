package p331ob;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.internal.measurement.C1849b5;
import com.google.android.gms.internal.measurement.C1871c8;
import com.google.android.gms.internal.measurement.C1883d1;
import com.google.android.gms.internal.measurement.C1884d2;
import com.google.android.gms.internal.measurement.C1906e5;
import com.google.android.gms.internal.measurement.C1932fc;
import com.google.android.gms.internal.measurement.C1937fh;
import com.google.android.gms.internal.measurement.C1944g5;
import com.google.android.gms.internal.measurement.C1956gh;
import com.google.android.gms.internal.measurement.C1963h5;
import com.google.android.gms.internal.measurement.C2000j5;
import com.google.android.gms.internal.measurement.C2019k5;
import com.google.android.gms.internal.measurement.C2164s4;
import com.google.android.gms.internal.measurement.C2165s5;
import com.google.android.gms.internal.measurement.C2200u4;
import com.google.android.gms.internal.measurement.C2243wb;
import com.google.android.gms.internal.measurement.C2293z7;
import com.google.android.gms.internal.measurement.InterfaceC2030kg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import p329o9.C9177s;
import p519w1.C12396a;
import p519w1.C12404i;

/* JADX INFO: renamed from: ob.c7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9245c7 extends AbstractC9320ge implements InterfaceC9389l {

    /* JADX INFO: renamed from: d */
    public final Map f35076d;

    /* JADX INFO: renamed from: e */
    public final Map f35077e;

    /* JADX INFO: renamed from: f */
    public final Map f35078f;

    /* JADX INFO: renamed from: g */
    public final Map f35079g;

    /* JADX INFO: renamed from: h */
    public final Map f35080h;

    /* JADX INFO: renamed from: i */
    public final Map f35081i;

    /* JADX INFO: renamed from: j */
    public final C12404i f35082j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC2030kg f35083k;

    /* JADX INFO: renamed from: l */
    public final Map f35084l;

    /* JADX INFO: renamed from: m */
    public final Map f35085m;

    /* JADX INFO: renamed from: n */
    public final Map f35086n;

    public C9245c7(C9570ve c9570ve) {
        super(c9570ve);
        this.f35076d = new C12396a();
        this.f35077e = new C12396a();
        this.f35078f = new C12396a();
        this.f35079g = new C12396a();
        this.f35080h = new C12396a();
        this.f35084l = new C12396a();
        this.f35085m = new C12396a();
        this.f35086n = new C12396a();
        this.f35081i = new C12396a();
        this.f35082j = new C9562v6(this, 20);
        this.f35083k = new C9578w6(this);
    }

    /* JADX INFO: renamed from: u */
    public static final Map m37644u(C2019k5 c2019k5) {
        C12396a c12396a = new C12396a();
        if (c2019k5 != null) {
            for (C2165s5 c2165s5 : c2019k5.m10739J()) {
                c12396a.put(c2165s5.m11163F(), c2165s5.m11164G());
            }
        }
        return c12396a;
    }

    /* JADX INFO: renamed from: v */
    public static final EnumC9548u8 m37645v(int i10) {
        int i11 = i10 - 1;
        if (i11 == 1) {
            return EnumC9548u8.AD_STORAGE;
        }
        if (i11 == 2) {
            return EnumC9548u8.ANALYTICS_STORAGE;
        }
        if (i11 == 3) {
            return EnumC9548u8.AD_USER_DATA;
        }
        if (i11 != 4) {
            return null;
        }
        return EnumC9548u8.AD_PERSONALIZATION;
    }

    /* JADX INFO: renamed from: A */
    public final void m37646A(String str) {
        mo37719h();
        this.f35085m.put(str, null);
    }

    /* JADX INFO: renamed from: B */
    public final void m37647B(String str) {
        mo37719h();
        this.f35080h.remove(str);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m37648C(String str, byte[] bArr, String str2, String str3) throws Throwable {
        m37847j();
        mo37719h();
        C9177s.m37501f(str);
        C2000j5 c2000j5 = (C2000j5) m37674t(str, bArr).m10788q();
        m37672r(str, c2000j5);
        m37673s(str, (C2019k5) c2000j5.m10620v());
        this.f35080h.put(str, (C2019k5) c2000j5.m10620v());
        this.f35084l.put(str, c2000j5.m10700J());
        this.f35085m.put(str, str2);
        this.f35086n.put(str, str3);
        this.f35076d.put(str, m37644u((C2019k5) c2000j5.m10620v()));
        this.f36236b.m38319F0().m38443Y(str, new ArrayList(c2000j5.m10696D()));
        try {
            c2000j5.m10697F();
            bArr = ((C2019k5) c2000j5.m10620v()).m11295d();
        } catch (RuntimeException e10) {
            this.f35744a.mo38001a().m37624r().m38563c("Unable to serialize reduced-size config. Storing full config instead. appId", C9227b6.m37616x(str), e10);
        }
        C9571w c9571wM38319F0 = this.f36236b.m38319F0();
        C9177s.m37501f(str);
        c9571wM38319F0.mo37719h();
        c9571wM38319F0.m37847j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (c9571wM38319F0.m38463u0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Failed to update remote config (got 0). appId", C9227b6.m37616x(str));
            }
        } catch (SQLiteException e11) {
            c9571wM38319F0.f35744a.mo38001a().m37621o().m38563c("Error storing remote config. appId", C9227b6.m37616x(str), e11);
        }
        c2000j5.m10698G();
        this.f35080h.put(str, (C2019k5) c2000j5.m10620v());
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m37649D(String str, String str2) throws Throwable {
        Boolean bool;
        mo37719h();
        m37671q(str);
        if (m37653H(str) && C9304ff.m37748N(str2)) {
            return true;
        }
        if (m37654I(str) && C9304ff.m37755r0(str2)) {
            return true;
        }
        Map map = (Map) this.f35078f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m37650E(String str, String str2) throws Throwable {
        Boolean bool;
        mo37719h();
        m37671q(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f35079g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public final Set m37651F(String str) {
        mo37719h();
        m37671q(str);
        return (Set) this.f35077e.get(str);
    }

    /* JADX INFO: renamed from: G */
    public final int m37652G(String str, String str2) throws Throwable {
        Integer num;
        mo37719h();
        m37671q(str);
        Map map = (Map) this.f35081i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m37653H(String str) {
        return "1".equals(mo37666f(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: renamed from: I */
    public final boolean m37654I(String str) {
        return "1".equals(mo37666f(str, "measurement.upload.blacklist_public"));
    }

    /* JADX INFO: renamed from: J */
    public final boolean m37655J(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains(Payload.DEVICE_MODEL) || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m37656K(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m37657L(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    /* JADX INFO: renamed from: M */
    public final boolean m37658M(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    /* JADX INFO: renamed from: N */
    public final boolean m37659N(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    /* JADX INFO: renamed from: O */
    public final boolean m37660O(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = this.f35077e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    /* JADX INFO: renamed from: P */
    public final boolean m37661P(String str, EnumC9548u8 enumC9548u8) throws Throwable {
        mo37719h();
        m37671q(str);
        C1906e5 c1906e5M37663R = m37663R(str);
        if (c1906e5M37663R == null) {
            return false;
        }
        for (C2164s4 c2164s4 : c1906e5M37663R.m10324F()) {
            if (enumC9548u8 == m37645v(c2164s4.m11159G())) {
                if (c2164s4.m11160H() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public final EnumC9548u8 m37662Q(String str, EnumC9548u8 enumC9548u8) {
        mo37719h();
        m37671q(str);
        C1906e5 c1906e5M37663R = m37663R(str);
        if (c1906e5M37663R == null) {
            return null;
        }
        for (C2200u4 c2200u4 : c1906e5M37663R.m10325G()) {
            if (enumC9548u8 == m37645v(c2200u4.m11229G())) {
                return m37645v(c2200u4.m11230H());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final C1906e5 m37663R(String str) {
        mo37719h();
        m37671q(str);
        C2019k5 c2019k5M37675w = m37675w(str);
        if (c2019k5M37675w == null || !c2019k5M37675w.m10747S()) {
            return null;
        }
        return c2019k5M37675w.m10748U();
    }

    /* JADX INFO: renamed from: S */
    public final boolean m37664S(String str) {
        mo37719h();
        m37671q(str);
        C1906e5 c1906e5M37663R = m37663R(str);
        return c1906e5M37663R == null || !c1906e5M37663R.m10327I() || c1906e5M37663R.m10328J();
    }

    /* JADX INFO: renamed from: T */
    public final SortedSet m37665T(String str) {
        mo37719h();
        m37671q(str);
        TreeSet treeSet = new TreeSet();
        C1906e5 c1906e5M37663R = m37663R(str);
        if (c1906e5M37663R != null) {
            Iterator it = c1906e5M37663R.m10326H().iterator();
            while (it.hasNext()) {
                treeSet.add(((C1849b5) it.next()).m10061F());
            }
        }
        return treeSet;
    }

    @Override // p331ob.InterfaceC9389l
    /* JADX INFO: renamed from: f */
    public final String mo37666f(String str, String str2) throws Throwable {
        mo37719h();
        m37671q(str);
        Map map = (Map) this.f35076d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final EnumC9516s8 m37667m(String str, EnumC9548u8 enumC9548u8) {
        mo37719h();
        m37671q(str);
        C1906e5 c1906e5M37663R = m37663R(str);
        if (c1906e5M37663R == null) {
            return EnumC9516s8.UNINITIALIZED;
        }
        for (C2164s4 c2164s4 : c1906e5M37663R.m10329K()) {
            if (m37645v(c2164s4.m11159G()) == enumC9548u8) {
                int iM11160H = c2164s4.m11160H() - 1;
                if (iM11160H != 1) {
                    return iM11160H != 2 ? EnumC9516s8.UNINITIALIZED : EnumC9516s8.DENIED;
                }
                return EnumC9516s8.GRANTED;
            }
        }
        return EnumC9516s8.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m37668n(String str) throws Throwable {
        mo37719h();
        m37671q(str);
        C1906e5 c1906e5M37663R = m37663R(str);
        if (c1906e5M37663R == null) {
            return false;
        }
        for (C2164s4 c2164s4 : c1906e5M37663R.m10324F()) {
            if (c2164s4.m11159G() == 3 && c2164s4.m11161I() == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C1883d1 m37669o(String str) throws Throwable {
        m37847j();
        C9177s.m37501f(str);
        C9491r c9491rM38432N0 = this.f36236b.m38319F0().m38432N0(str);
        if (c9491rM38432N0 == null) {
            return null;
        }
        this.f35744a.mo38001a().m37629w().m38562b("Populate EES config from database on cache miss. appId", str);
        m37673s(str, m37674t(str, c9491rM38432N0.f35870a));
        return (C1883d1) this.f35082j.m47897j().get(str);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Map m37670p() {
        return this.f35076d;
    }

    /* JADX INFO: renamed from: q */
    public final void m37671q(String str) throws Throwable {
        m37847j();
        mo37719h();
        C9177s.m37501f(str);
        Map map = this.f35080h;
        if (map.get(str) == null) {
            C9491r c9491rM38432N0 = this.f36236b.m38319F0().m38432N0(str);
            if (c9491rM38432N0 != null) {
                C2000j5 c2000j5 = (C2000j5) m37674t(str, c9491rM38432N0.f35870a).m10788q();
                m37672r(str, c2000j5);
                this.f35076d.put(str, m37644u((C2019k5) c2000j5.m10620v()));
                map.put(str, (C2019k5) c2000j5.m10620v());
                m37673s(str, (C2019k5) c2000j5.m10620v());
                this.f35084l.put(str, c2000j5.m10700J());
                this.f35085m.put(str, c9491rM38432N0.f35871b);
                this.f35086n.put(str, c9491rM38432N0.f35872c);
                return;
            }
            this.f35076d.put(str, null);
            this.f35078f.put(str, null);
            this.f35077e.put(str, null);
            this.f35079g.put(str, null);
            map.put(str, null);
            this.f35084l.put(str, null);
            this.f35085m.put(str, null);
            this.f35086n.put(str, null);
            this.f35081i.put(str, null);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m37672r(String str, C2000j5 c2000j5) {
        HashSet hashSet = new HashSet();
        C12396a c12396a = new C12396a();
        C12396a c12396a2 = new C12396a();
        C12396a c12396a3 = new C12396a();
        Iterator it = c2000j5.m10699H().iterator();
        while (it.hasNext()) {
            hashSet.add(((C1944g5) it.next()).m10583F());
        }
        for (int i10 = 0; i10 < c2000j5.m10701z(); i10++) {
            C1963h5 c1963h5 = (C1963h5) c2000j5.m10694B(i10).m10788q();
            if (c1963h5.m10646z().isEmpty()) {
                this.f35744a.mo38001a().m37624r().m38561a("EventConfig contained null event name");
            } else {
                String strM10646z = c1963h5.m10646z();
                String strM38475b = C9580w8.m38475b(c1963h5.m10646z());
                if (!TextUtils.isEmpty(strM38475b)) {
                    c1963h5.m10639B(strM38475b);
                    c2000j5.m10695C(i10, c1963h5);
                }
                if (c1963h5.m10640C() && c1963h5.m10641D()) {
                    c12396a.put(strM10646z, Boolean.TRUE);
                }
                if (c1963h5.m10642F() && c1963h5.m10643G()) {
                    c12396a2.put(c1963h5.m10646z(), Boolean.TRUE);
                }
                if (c1963h5.m10644H()) {
                    if (c1963h5.m10645J() < 2 || c1963h5.m10645J() > 65535) {
                        this.f35744a.mo38001a().m37624r().m38563c("Invalid sampling rate. Event name, sample rate", c1963h5.m10646z(), Integer.valueOf(c1963h5.m10645J()));
                    } else {
                        c12396a3.put(c1963h5.m10646z(), Integer.valueOf(c1963h5.m10645J()));
                    }
                }
            }
        }
        this.f35077e.put(str, hashSet);
        this.f35078f.put(str, c12396a);
        this.f35079g.put(str, c12396a2);
        this.f35081i.put(str, c12396a3);
    }

    /* JADX INFO: renamed from: s */
    public final void m37673s(final String str, C2019k5 c2019k5) {
        if (c2019k5.m10744O() == 0) {
            this.f35082j.m47893f(str);
            return;
        }
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37629w().m38562b("EES programs found", Integer.valueOf(c2019k5.m10744O()));
        C1871c8 c1871c8 = (C1871c8) c2019k5.m10743N().get(0);
        try {
            C1883d1 c1883d1 = new C1883d1();
            c1883d1.m10177a("internal.remoteConfig", new Callable() { // from class: ob.b7
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C1932fc("internal.remoteConfig", new C9594x6(this.f35037a, str));
                }
            });
            c1883d1.m10177a("internal.appMetadata", new Callable() { // from class: ob.y6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final C9245c7 c9245c7 = this.f36173a;
                    final String str2 = str;
                    return new C1956gh("internal.appMetadata", new Callable() { // from class: ob.a7
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            C9245c7 c9245c8 = c9245c7;
                            C9571w c9571wM38319F0 = c9245c8.f36236b.m38319F0();
                            String str3 = str2;
                            C9329h6 c9329h6M38424J0 = c9571wM38319F0.m38424J0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            c9245c8.f35744a.m38018w().m38029A();
                            map.put("gmp_version", 133005L);
                            if (c9329h6M38424J0 != null) {
                                String strM37856D0 = c9329h6M38424J0.m37856D0();
                                if (strM37856D0 != null) {
                                    map.put("app_version", strM37856D0);
                                }
                                map.put("app_version_int", Long.valueOf(c9329h6M38424J0.m37860F0()));
                                map.put("dynamite_version", Long.valueOf(c9329h6M38424J0.m37889b()));
                            }
                            return map;
                        }
                    });
                }
            });
            c1883d1.m10177a("internal.logger", new Callable() { // from class: ob.z6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C1937fh(this.f36220a.f35083k);
                }
            });
            c1883d1.m10182f(c1871c8);
            this.f35082j.m47892e(str, c1883d1);
            c9397l7.mo38001a().m37629w().m38563c("EES program loaded for appId, activities", str, Integer.valueOf(c1871c8.m10118G().m11428G()));
            Iterator it = c1871c8.m10118G().m11427F().iterator();
            while (it.hasNext()) {
                c9397l7.mo38001a().m37629w().m38562b("EES program activity", ((C2293z7) it.next()).m11520F());
            }
        } catch (C1884d2 unused) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to load EES program. appId", str);
        }
    }

    /* JADX INFO: renamed from: t */
    public final C2019k5 m37674t(String str, byte[] bArr) {
        if (bArr == null) {
            return C2019k5.m10733Y();
        }
        try {
            C2019k5 c2019k5 = (C2019k5) ((C2000j5) C9219af.m37578W(C2019k5.m10732X(), bArr)).m10620v();
            this.f35744a.mo38001a().m37629w().m38563c("Parsed config. version, gmp_app_id", c2019k5.m10735F() ? Long.valueOf(c2019k5.m10736G()) : null, c2019k5.m10737H() ? c2019k5.m10738I() : null);
            return c2019k5;
        } catch (C2243wb e10) {
            this.f35744a.mo38001a().m37624r().m38563c("Unable to merge remote config. appId", C9227b6.m37616x(str), e10);
            return C2019k5.m10733Y();
        } catch (RuntimeException e11) {
            this.f35744a.mo38001a().m37624r().m38563c("Unable to merge remote config. appId", C9227b6.m37616x(str), e11);
            return C2019k5.m10733Y();
        }
    }

    /* JADX INFO: renamed from: w */
    public final C2019k5 m37675w(String str) {
        m37847j();
        mo37719h();
        C9177s.m37501f(str);
        m37671q(str);
        return (C2019k5) this.f35080h.get(str);
    }

    /* JADX INFO: renamed from: x */
    public final String m37676x(String str) {
        mo37719h();
        m37671q(str);
        return (String) this.f35084l.get(str);
    }

    /* JADX INFO: renamed from: y */
    public final String m37677y(String str) {
        mo37719h();
        return (String) this.f35085m.get(str);
    }

    /* JADX INFO: renamed from: z */
    public final String m37678z(String str) {
        mo37719h();
        return (String) this.f35086n.get(str);
    }
}

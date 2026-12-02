package ao;

import bo.C1367a;
import bo.C1370d;
import bo.C1371e;
import bo.C1372f;
import bo.C1373g;
import bo.C1375i;
import bo.C1376j;
import bo.C1377k;
import bo.C1378l;
import bo.C1379m;
import co.C1680c;
import co.C1682e;
import fo.C5276j;
import fo.InterfaceC5268b;
import fo.InterfaceC5269c;
import io.InterfaceC6623a;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import jo.C6902d;
import p111eo.AbstractC4377s;
import p111eo.C4358b0;
import p111eo.C4367i;
import p111eo.C4382x;
import p111eo.C4384z;
import p156go.C5973h;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5969d;
import p156go.InterfaceC5970e;
import p156go.InterfaceC5971f;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: ao.u */
/* JADX INFO: loaded from: classes3.dex */
public class C0871u implements InterfaceC5268b, InterfaceC5968c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5269c f4000a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC5967b> f4001b;

    /* JADX INFO: renamed from: c */
    public final Map<Character, InterfaceC6623a> f4002c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC5970e> f4003d;

    /* JADX INFO: renamed from: e */
    public final BitSet f4004e;

    /* JADX INFO: renamed from: f */
    public final BitSet f4005f;

    /* JADX INFO: renamed from: g */
    public Map<Character, List<InterfaceC5966a>> f4006g;

    /* JADX INFO: renamed from: h */
    public C5974i f4007h;

    /* JADX INFO: renamed from: i */
    public boolean f4008i;

    /* JADX INFO: renamed from: j */
    public int f4009j;

    /* JADX INFO: renamed from: k */
    public C0857g f4010k;

    /* JADX INFO: renamed from: l */
    public C0855e f4011l;

    /* JADX INFO: renamed from: ao.u$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4012a;

        static {
            int[] iArr = new int[C1377k.a.values().length];
            f4012a = iArr;
            try {
                iArr[C1377k.a.WRAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4012a[C1377k.a.REPLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ao.u$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final List<C4358b0> f4013a;

        /* JADX INFO: renamed from: b */
        public final boolean f4014b;

        /* JADX INFO: renamed from: c */
        public final boolean f4015c;

        public b(List<C4358b0> list, boolean z10, boolean z11) {
            this.f4013a = list;
            this.f4015c = z10;
            this.f4014b = z11;
        }
    }

    /* JADX INFO: renamed from: ao.u$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final String f4016a;

        /* JADX INFO: renamed from: b */
        public final String f4017b;

        public c(String str, String str2) {
            this.f4016a = str;
            this.f4017b = str2;
        }
    }

    /* JADX INFO: renamed from: ao.u$d */
    public static class d implements InterfaceC5969d {

        /* JADX INFO: renamed from: a */
        public final C4358b0 f4018a;

        /* JADX INFO: renamed from: b */
        public final C4358b0 f4019b;

        /* JADX INFO: renamed from: c */
        public final String f4020c;

        /* JADX INFO: renamed from: d */
        public final String f4021d;

        /* JADX INFO: renamed from: e */
        public final String f4022e;

        /* JADX INFO: renamed from: f */
        public final String f4023f;

        /* JADX INFO: renamed from: g */
        public final C5973h f4024g;

        @Override // p156go.InterfaceC5969d
        /* JADX INFO: renamed from: a */
        public C4358b0 mo5286a() {
            return this.f4018a;
        }

        @Override // p156go.InterfaceC5969d
        /* JADX INFO: renamed from: b */
        public String mo5287b() {
            return this.f4023f;
        }

        @Override // p156go.InterfaceC5969d
        /* JADX INFO: renamed from: c */
        public String mo5288c() {
            return this.f4021d;
        }

        @Override // p156go.InterfaceC5969d
        /* JADX INFO: renamed from: d */
        public String mo5289d() {
            return this.f4020c;
        }

        @Override // p156go.InterfaceC5969d
        /* JADX INFO: renamed from: e */
        public String mo5290e() {
            return this.f4022e;
        }

        public d(C4358b0 c4358b0, C4358b0 c4358b1, String str, String str2, String str3, String str4, C5973h c5973h) {
            this.f4018a = c4358b0;
            this.f4019b = c4358b1;
            this.f4020c = str;
            this.f4021d = str2;
            this.f4022e = str3;
            this.f4023f = str4;
            this.f4024g = c5973h;
        }
    }

    public C0871u(InterfaceC5269c interfaceC5269c) {
        this.f4000a = interfaceC5269c;
        List<InterfaceC5967b> listM5272h = m5272h(interfaceC5269c.mo5243e());
        this.f4001b = listM5272h;
        Map<Character, InterfaceC6623a> mapM5250g = m5250g(interfaceC5269c.mo5241c());
        this.f4002c = mapM5250g;
        this.f4003d = m5273j(interfaceC5269c.mo5240b());
        BitSet bitSetM5251i = m5251i(interfaceC5269c.mo5242d());
        this.f4005f = bitSetM5251i;
        this.f4004e = m5252k(bitSetM5251i, mapM5250g.keySet(), listM5272h);
    }

    /* JADX INFO: renamed from: A */
    public static String m5246A(C5974i c5974i) {
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9130e(c5974i)) {
            return null;
        }
        String strM24419c = c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c();
        return C1680c.m9123e(strM24419c.substring(1, strM24419c.length() - 1));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ List m5247c(Character ch2) {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: e */
    public static void m5248e(char c10, InterfaceC6623a interfaceC6623a, Map<Character, InterfaceC6623a> map) {
        if (map.put(Character.valueOf(c10), interfaceC6623a) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c10 + "'");
    }

    /* JADX INFO: renamed from: f */
    public static void m5249f(Iterable<InterfaceC6623a> iterable, Map<Character, InterfaceC6623a> map) {
        C0850a0 c0850a0;
        for (InterfaceC6623a interfaceC6623a : iterable) {
            char cMo5153d = interfaceC6623a.mo5153d();
            char cMo5151b = interfaceC6623a.mo5151b();
            if (cMo5153d == cMo5151b) {
                InterfaceC6623a interfaceC6623a2 = map.get(Character.valueOf(cMo5153d));
                if (interfaceC6623a2 == null || interfaceC6623a2.mo5153d() != interfaceC6623a2.mo5151b()) {
                    m5248e(cMo5153d, interfaceC6623a, map);
                } else {
                    if (interfaceC6623a2 instanceof C0850a0) {
                        c0850a0 = (C0850a0) interfaceC6623a2;
                    } else {
                        C0850a0 c0850a1 = new C0850a0(cMo5153d);
                        c0850a1.m5154e(interfaceC6623a2);
                        c0850a0 = c0850a1;
                    }
                    c0850a0.m5154e(interfaceC6623a);
                    map.put(Character.valueOf(cMo5153d), c0850a0);
                }
            } else {
                m5248e(cMo5153d, interfaceC6623a, map);
                m5248e(cMo5151b, interfaceC6623a, map);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static Map<Character, InterfaceC6623a> m5250g(List<InterfaceC6623a> list) {
        HashMap map = new HashMap();
        m5249f(C0860j.m5191a(new Object[]{new C1367a(), new C1379m()}), map);
        m5249f(list, map);
        return map;
    }

    /* JADX INFO: renamed from: i */
    public static BitSet m5251i(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        bitSet.set(33);
        return bitSet;
    }

    /* JADX INFO: renamed from: k */
    public static BitSet m5252k(BitSet bitSet, Set<Character> set, List<InterfaceC5967b> list) {
        BitSet bitSet2 = (BitSet) bitSet.clone();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet2.set(it.next().charValue());
        }
        Iterator<InterfaceC5967b> it2 = list.iterator();
        while (it2.hasNext()) {
            Iterator<Character> it3 = it2.next().mo7560b().iterator();
            while (it3.hasNext()) {
                bitSet2.set(it3.next().charValue());
            }
        }
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(33);
        bitSet2.set(10);
        return bitSet2;
    }

    /* JADX INFO: renamed from: t */
    public static c m5253t(C5974i c5974i) {
        String strM5246A;
        if (!c5974i.m26264i('(')) {
            return null;
        }
        c5974i.m26272r();
        String strM5254v = m5254v(c5974i);
        if (strM5254v == null) {
            return null;
        }
        if (c5974i.m26272r() >= 1) {
            strM5246A = m5246A(c5974i);
            c5974i.m26272r();
        } else {
            strM5246A = null;
        }
        if (c5974i.m26264i(')')) {
            return new c(strM5254v, strM5246A);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static String m5254v(C5974i c5974i) {
        String strM24419c;
        char cM26266l = c5974i.m26266l();
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9127b(c5974i)) {
            return null;
        }
        if (cM26266l == '<') {
            String strM24419c2 = c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c();
            strM24419c = strM24419c2.substring(1, strM24419c2.length() - 1);
        } else {
            strM24419c = c5974i.m26259d(c5973hM26269o, c5974i.m26269o()).m24419c();
        }
        return C1680c.m9123e(strM24419c);
    }

    /* JADX INFO: renamed from: x */
    public static String m5255x(C5974i c5974i) {
        if (!c5974i.m26264i('[')) {
            return null;
        }
        C5973h c5973hM26269o = c5974i.m26269o();
        if (!C1682e.m9129d(c5974i)) {
            return null;
        }
        C5973h c5973hM26269o2 = c5974i.m26269o();
        if (!c5974i.m26264i(']')) {
            return null;
        }
        String strM24419c = c5974i.m26259d(c5973hM26269o, c5973hM26269o2).m24419c();
        if (strM24419c.length() > 999) {
            return null;
        }
        return strM24419c;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC4377s m5256B() {
        C5973h c5973hM26269o = this.f4007h.m26269o();
        this.f4007h.m26263h();
        C5973h c5973hM26269o2 = this.f4007h.m26269o();
        C4358b0 c4358b0M5267M = m5267M(this.f4007h.m26259d(c5973hM26269o, c5973hM26269o2));
        m5271d(C0855e.m5177a(c4358b0M5267M, c5973hM26269o, c5973hM26269o2, this.f4011l, this.f4010k));
        return c4358b0M5267M;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC4377s m5257C() {
        char cM26266l;
        C5973h c5973hM26269o = this.f4007h.m26269o();
        this.f4007h.m26263h();
        while (true) {
            cM26266l = this.f4007h.m26266l();
            if (cM26266l == 0 || this.f4004e.get(cM26266l)) {
                break;
            }
            this.f4007h.m26263h();
        }
        C5974i c5974i = this.f4007h;
        C5276j c5276jM26259d = c5974i.m26259d(c5973hM26269o, c5974i.m26269o());
        String strM24419c = c5276jM26259d.m24419c();
        if (cM26266l == '\n') {
            int iM29011j = C6902d.m29011j(' ', strM24419c, strM24419c.length() - 1, 0) + 1;
            this.f4009j = strM24419c.length() - iM29011j;
            strM24419c = strM24419c.substring(0, iM29011j);
        } else if (cM26266l == 0) {
            strM24419c = strM24419c.substring(0, C6902d.m29013l(strM24419c, strM24419c.length() - 1, 0) + 1);
        }
        C4358b0 c4358b0 = new C4358b0(strM24419c);
        c4358b0.m21354l(c5276jM26259d.m24421e());
        return c4358b0;
    }

    /* JADX INFO: renamed from: D */
    public final void m5258D(C0857g c0857g) {
        boolean z10;
        HashMap map = new HashMap();
        C0857g c0857g2 = this.f4010k;
        while (c0857g2 != null) {
            C0857g c0857g3 = c0857g2.f3952f;
            if (c0857g3 == c0857g) {
                break;
            } else {
                c0857g2 = c0857g3;
            }
        }
        while (c0857g2 != null) {
            char c10 = c0857g2.f3948b;
            InterfaceC6623a interfaceC6623a = this.f4002c.get(Character.valueOf(c10));
            if (!c0857g2.mo5184c() || interfaceC6623a == null) {
                c0857g2 = c0857g2.f3953g;
            } else {
                char cMo5153d = interfaceC6623a.mo5153d();
                C0857g c0857g4 = c0857g2.f3952f;
                int iMo5150a = 0;
                boolean z11 = false;
                while (true) {
                    if (c0857g4 == null || c0857g4 == c0857g || c0857g4 == map.get(Character.valueOf(c10))) {
                        z10 = false;
                        break;
                    }
                    if (c0857g4.mo5188g() && c0857g4.f3948b == cMo5153d) {
                        iMo5150a = interfaceC6623a.mo5150a(c0857g4, c0857g2);
                        if (iMo5150a > 0) {
                            z10 = true;
                            z11 = true;
                            break;
                        }
                        z11 = true;
                    }
                    c0857g4 = c0857g4.f3952f;
                }
                if (z10) {
                    for (int i10 = 0; i10 < iMo5150a; i10++) {
                        List<C4358b0> list = c0857g4.f3947a;
                        list.remove(list.size() - 1).m21355n();
                    }
                    for (int i11 = 0; i11 < iMo5150a; i11++) {
                        c0857g2.f3947a.remove(0).m21355n();
                    }
                    m5262H(c0857g4, c0857g2);
                    if (c0857g4.length() == 0) {
                        m5260F(c0857g4);
                    }
                    if (c0857g2.length() == 0) {
                        C0857g c0857g5 = c0857g2.f3953g;
                        m5260F(c0857g2);
                        c0857g2 = c0857g5;
                    }
                } else {
                    if (!z11) {
                        map.put(Character.valueOf(c10), c0857g2.f3952f);
                        if (!c0857g2.mo5188g()) {
                            m5261G(c0857g2);
                        }
                    }
                    c0857g2 = c0857g2.f3953g;
                }
            }
        }
        while (true) {
            C0857g c0857g6 = this.f4010k;
            if (c0857g6 == null || c0857g6 == c0857g) {
                return;
            } else {
                m5261G(c0857g6);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m5259E(C0857g c0857g) {
        C0857g c0857g2 = c0857g.f3952f;
        if (c0857g2 != null) {
            c0857g2.f3953g = c0857g.f3953g;
        }
        C0857g c0857g3 = c0857g.f3953g;
        if (c0857g3 == null) {
            this.f4010k = c0857g2;
        } else {
            c0857g3.f3952f = c0857g2;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m5260F(C0857g c0857g) {
        m5259E(c0857g);
    }

    /* JADX INFO: renamed from: G */
    public final void m5261G(C0857g c0857g) {
        m5259E(c0857g);
    }

    /* JADX INFO: renamed from: H */
    public final void m5262H(C0857g c0857g, C0857g c0857g2) {
        C0857g c0857g3 = c0857g2.f3952f;
        while (c0857g3 != null && c0857g3 != c0857g) {
            C0857g c0857g4 = c0857g3.f3952f;
            m5261G(c0857g3);
            c0857g3 = c0857g4;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m5263I() {
        this.f4011l = this.f4011l.f3942f;
    }

    /* JADX INFO: renamed from: J */
    public final AbstractC4377s m5264J(C0855e c0855e, AbstractC4377s abstractC4377s, boolean z10) {
        AbstractC4377s abstractC4377s2;
        C5973h c5973h;
        while (true) {
            C0857g c0857g = this.f4010k;
            if (c0857g == null || c0857g == c0855e.f3943g) {
                break;
            }
            m5261G(c0857g);
        }
        if (this.f4008i) {
            if (!z10 || (c5973h = c0855e.f3938b) == null) {
                c5973h = c0855e.f3940d;
            }
            C5974i c5974i = this.f4007h;
            abstractC4377s.m21354l(c5974i.m26259d(c5973h, c5974i.m26269o()).m24421e());
        }
        m5263I();
        if (!z10 || (abstractC4377s2 = c0855e.f3937a) == null) {
            abstractC4377s2 = c0855e.f3939c;
        }
        while (abstractC4377s2 != null) {
            AbstractC4377s abstractC4377sM21350f = abstractC4377s2.m21350f();
            abstractC4377s2.m21355n();
            abstractC4377s2 = abstractC4377sM21350f;
        }
        if (c0855e.f3937a != null && z10) {
            return abstractC4377s;
        }
        m5275m();
        return abstractC4377s;
    }

    /* JADX INFO: renamed from: K */
    public void m5265K(C5276j c5276j) {
        this.f4007h = C5974i.m26255k(c5276j);
        this.f4008i = !c5276j.m24421e().isEmpty();
        this.f4009j = 0;
        this.f4010k = null;
        this.f4011l = null;
        this.f4006g = m5274l();
    }

    /* JADX INFO: renamed from: L */
    public final b m5266L(InterfaceC6623a interfaceC6623a, char c10) {
        boolean z10;
        int iM26268n = this.f4007h.m26268n();
        C5973h c5973hM26269o = this.f4007h.m26269o();
        if (this.f4007h.m26262g(c10) < interfaceC6623a.mo5152c()) {
            this.f4007h.m26271q(c5973hM26269o);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        this.f4007h.m26271q(c5973hM26269o);
        while (this.f4007h.m26264i(c10)) {
            C5974i c5974i = this.f4007h;
            arrayList.add(m5267M(c5974i.m26259d(c5973hM26269o, c5974i.m26269o())));
            c5973hM26269o = this.f4007h.m26269o();
        }
        int iM26267m = this.f4007h.m26267m();
        boolean z11 = true;
        boolean z12 = iM26268n == 0 || C6902d.m29007f(iM26268n);
        boolean z13 = iM26268n == 0 || C6902d.m29009h(iM26268n);
        boolean z14 = iM26267m == 0 || C6902d.m29007f(iM26267m);
        boolean z15 = iM26267m == 0 || C6902d.m29009h(iM26267m);
        boolean z16 = !z15 && (!z14 || z13 || z12);
        boolean z17 = !z13 && (!z12 || z15 || z14);
        if (c10 == '_') {
            z10 = z16 && (!z17 || z12);
            if (!z17 || (z16 && !z14)) {
                z11 = false;
            }
        } else {
            boolean z18 = z16 && c10 == interfaceC6623a.mo5153d();
            z11 = z17 && c10 == interfaceC6623a.mo5151b();
            z10 = z18;
        }
        return new b(arrayList, z10, z11);
    }

    /* JADX INFO: renamed from: M */
    public final C4358b0 m5267M(C5276j c5276j) {
        C4358b0 c4358b0 = new C4358b0(c5276j.m24419c());
        c4358b0.m21354l(c5276j.m24421e());
        return c4358b0;
    }

    /* JADX INFO: renamed from: N */
    public final AbstractC4377s m5268N(C0855e c0855e, AbstractC4377s abstractC4377s, boolean z10) {
        C4358b0 c4358b0;
        C5973h c5973h;
        AbstractC4377s abstractC4377sM21350f = c0855e.f3939c.m21350f();
        while (abstractC4377sM21350f != null) {
            AbstractC4377s abstractC4377sM21350f2 = abstractC4377sM21350f.m21350f();
            abstractC4377s.mo21344c(abstractC4377sM21350f);
            abstractC4377sM21350f = abstractC4377sM21350f2;
        }
        if (this.f4008i) {
            if (!z10 || (c5973h = c0855e.f3938b) == null) {
                c5973h = c0855e.f3940d;
            }
            C5974i c5974i = this.f4007h;
            abstractC4377s.m21354l(c5974i.m26259d(c5973h, c5974i.m26269o()).m24421e());
        }
        m5258D(c0855e.f3943g);
        m5276n(abstractC4377s);
        if (z10 && (c4358b0 = c0855e.f3937a) != null) {
            c4358b0.m21355n();
        }
        c0855e.f3939c.m21355n();
        m5263I();
        if (c0855e.f3937a == null) {
            m5275m();
        }
        return abstractC4377s;
    }

    @Override // p156go.InterfaceC5968c
    /* JADX INFO: renamed from: a */
    public C5974i mo5269a() {
        return this.f4007h;
    }

    @Override // fo.InterfaceC5268b
    /* JADX INFO: renamed from: b */
    public void mo5270b(C5276j c5276j, AbstractC4377s abstractC4377s) {
        m5265K(c5276j);
        while (true) {
            List<? extends AbstractC4377s> listM5281s = m5281s();
            if (listM5281s == null) {
                m5258D(null);
                m5276n(abstractC4377s);
                return;
            } else {
                Iterator<? extends AbstractC4377s> it = listM5281s.iterator();
                while (it.hasNext()) {
                    abstractC4377s.mo21344c(it.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5271d(C0855e c0855e) {
        C0855e c0855e2 = this.f4011l;
        if (c0855e2 != null) {
            c0855e2.f3945i = true;
        }
        this.f4011l = c0855e;
    }

    /* JADX INFO: renamed from: h */
    public final List<InterfaceC5967b> m5272h(List<InterfaceC5967b> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(new C1371e.a());
        arrayList.add(new C1372f.a());
        arrayList.add(new C1375i.a());
        arrayList.add(new C1370d.a());
        arrayList.add(new C1376j.a());
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC5970e> m5273j(List<InterfaceC5970e> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(new C1373g());
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final Map<Character, List<InterfaceC5966a>> m5274l() {
        HashMap map = new HashMap();
        for (InterfaceC5967b interfaceC5967b : this.f4001b) {
            InterfaceC5966a interfaceC5966aMo7559a = interfaceC5967b.mo7559a();
            Iterator<Character> it = interfaceC5967b.mo7560b().iterator();
            while (it.hasNext()) {
                ((List) map.computeIfAbsent(it.next(), new Function() { // from class: ao.t
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return C0871u.m5247c((Character) obj);
                    }
                })).add(interfaceC5966aMo7559a);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: m */
    public final void m5275m() {
        for (C0855e c0855e = this.f4011l; c0855e != null; c0855e = c0855e.f3942f) {
            if (c0855e.f3937a == null) {
                c0855e.f3944h = false;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5276n(AbstractC4377s abstractC4377s) {
        if (abstractC4377s.m21348d() == null) {
            return;
        }
        m5278p(abstractC4377s.m21348d(), abstractC4377s.m21349e());
    }

    /* JADX INFO: renamed from: o */
    public final void m5277o(C4358b0 c4358b0, C4358b0 c4358b1, int i10) {
        C4384z c4384z;
        if (c4358b0 == null || c4358b1 == null || c4358b0 == c4358b1) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(c4358b0.m21288o());
        if (this.f4008i) {
            c4384z = new C4384z();
            c4384z.m21372a(c4358b0.m21351h());
        } else {
            c4384z = null;
        }
        AbstractC4377s abstractC4377sM21350f = c4358b0.m21350f();
        AbstractC4377s abstractC4377sM21350f2 = c4358b1.m21350f();
        while (abstractC4377sM21350f != abstractC4377sM21350f2) {
            sb2.append(((C4358b0) abstractC4377sM21350f).m21288o());
            if (c4384z != null) {
                c4384z.m21372a(abstractC4377sM21350f.m21351h());
            }
            AbstractC4377s abstractC4377sM21350f3 = abstractC4377sM21350f.m21350f();
            abstractC4377sM21350f.m21355n();
            abstractC4377sM21350f = abstractC4377sM21350f3;
        }
        c4358b0.m21289p(sb2.toString());
        if (c4384z != null) {
            c4358b0.m21354l(c4384z.m21374d());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5278p(AbstractC4377s abstractC4377s, AbstractC4377s abstractC4377s2) {
        C4358b0 c4358b0 = null;
        C4358b0 c4358b1 = null;
        int length = 0;
        while (abstractC4377s != null) {
            if (abstractC4377s instanceof C4358b0) {
                c4358b1 = (C4358b0) abstractC4377s;
                if (c4358b0 == null) {
                    c4358b0 = c4358b1;
                }
                length += c4358b1.m21288o().length();
            } else {
                m5277o(c4358b0, c4358b1, length);
                m5276n(abstractC4377s);
                c4358b0 = null;
                c4358b1 = null;
                length = 0;
            }
            if (abstractC4377s == abstractC4377s2) {
                break;
            } else {
                abstractC4377s = abstractC4377s.m21350f();
            }
        }
        m5277o(c4358b0, c4358b1, length);
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC4377s m5279q() {
        C5973h c5973hM26269o = this.f4007h.m26269o();
        this.f4007h.m26263h();
        C5973h c5973hM26269o2 = this.f4007h.m26269o();
        C0855e c0855e = this.f4011l;
        if (c0855e == null) {
            return m5267M(this.f4007h.m26259d(c5973hM26269o, c5973hM26269o2));
        }
        if (!c0855e.f3944h) {
            m5263I();
            return m5267M(this.f4007h.m26259d(c5973hM26269o, c5973hM26269o2));
        }
        AbstractC4377s abstractC4377sM5285z = m5285z(c0855e, c5973hM26269o);
        if (abstractC4377sM5285z != null) {
            return abstractC4377sM5285z;
        }
        this.f4007h.m26271q(c5973hM26269o2);
        m5263I();
        return m5267M(this.f4007h.m26259d(c5973hM26269o, c5973hM26269o2));
    }

    /* JADX INFO: renamed from: r */
    public final List<? extends AbstractC4377s> m5280r(InterfaceC6623a interfaceC6623a, char c10) {
        b bVarM5266L = m5266L(interfaceC6623a, c10);
        if (bVarM5266L == null) {
            return null;
        }
        List<C4358b0> list = bVarM5266L.f4013a;
        C0857g c0857g = new C0857g(list, c10, bVarM5266L.f4015c, bVarM5266L.f4014b, this.f4010k);
        this.f4010k = c0857g;
        C0857g c0857g2 = c0857g.f3952f;
        if (c0857g2 != null) {
            c0857g2.f3953g = c0857g;
        }
        return list;
    }

    /* JADX INFO: renamed from: s */
    public final List<? extends AbstractC4377s> m5281s() {
        List<? extends AbstractC4377s> listM5280r;
        char cM26266l = this.f4007h.m26266l();
        if (cM26266l == 0) {
            return null;
        }
        if (cM26266l == '\n') {
            return C0860j.m5191a(new Object[]{m5282u()});
        }
        if (cM26266l == '[') {
            return C0860j.m5191a(new Object[]{m5256B()});
        }
        if (cM26266l == ']') {
            return C0860j.m5191a(new Object[]{m5279q()});
        }
        if (this.f4005f.get(cM26266l)) {
            C5973h c5973hM26269o = this.f4007h.m26269o();
            List<? extends AbstractC4377s> listM5284y = m5284y();
            if (listM5284y != null) {
                return listM5284y;
            }
            this.f4007h.m26271q(c5973hM26269o);
        }
        if (!this.f4004e.get(cM26266l)) {
            return C0860j.m5191a(new Object[]{m5257C()});
        }
        List<InterfaceC5966a> list = this.f4006g.get(Character.valueOf(cM26266l));
        if (list != null) {
            C5973h c5973hM26269o2 = this.f4007h.m26269o();
            Iterator<InterfaceC5966a> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC5972g interfaceC5972gMo7558a = it.next().mo7558a(this);
                if (interfaceC5972gMo7558a instanceof C1378l) {
                    C1378l c1378l = (C1378l) interfaceC5972gMo7558a;
                    AbstractC4377s abstractC4377sM7577c = c1378l.m7577c();
                    this.f4007h.m26271q(c1378l.m7578d());
                    if (this.f4008i && abstractC4377sM7577c.m21351h().isEmpty()) {
                        C5974i c5974i = this.f4007h;
                        abstractC4377sM7577c.m21354l(c5974i.m26259d(c5973hM26269o2, c5974i.m26269o()).m24421e());
                    }
                    return C0860j.m5191a(new Object[]{abstractC4377sM7577c});
                }
                this.f4007h.m26271q(c5973hM26269o2);
            }
        }
        InterfaceC6623a interfaceC6623a = this.f4002c.get(Character.valueOf(cM26266l));
        return (interfaceC6623a == null || (listM5280r = m5280r(interfaceC6623a, cM26266l)) == null) ? C0860j.m5191a(new Object[]{m5257C()}) : listM5280r;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC4377s m5282u() {
        this.f4007h.m26263h();
        boolean z10 = this.f4009j >= 2;
        this.f4009j = 0;
        return z10 ? new C4367i() : new C4382x();
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC5969d m5283w(C0855e c0855e, C5973h c5973h) {
        C5973h c5973hM26269o = this.f4007h.m26269o();
        c cVarM5253t = m5253t(this.f4007h);
        if (cVarM5253t != null) {
            return new d(c0855e.f3937a, c0855e.f3939c, this.f4007h.m26259d(c0855e.f3941e, c5973h).m24419c(), null, cVarM5253t.f4016a, cVarM5253t.f4017b, c5973hM26269o);
        }
        this.f4007h.m26271q(c5973hM26269o);
        String strM5255x = m5255x(this.f4007h);
        if (strM5255x == null) {
            this.f4007h.m26271q(c5973hM26269o);
        }
        boolean z10 = strM5255x == null || strM5255x.isEmpty();
        if (c0855e.f3945i && z10 && c0855e.f3937a == null) {
            return null;
        }
        return new d(c0855e.f3937a, c0855e.f3939c, this.f4007h.m26259d(c0855e.f3941e, c5973h).m24419c(), strM5255x, null, null, c5973hM26269o);
    }

    /* JADX INFO: renamed from: y */
    public final List<? extends AbstractC4377s> m5284y() {
        C5973h c5973hM26269o = this.f4007h.m26269o();
        this.f4007h.m26263h();
        C5973h c5973hM26269o2 = this.f4007h.m26269o();
        if (!this.f4007h.m26264i('[')) {
            return null;
        }
        C5973h c5973hM26269o3 = this.f4007h.m26269o();
        C4358b0 c4358b0M5267M = m5267M(this.f4007h.m26259d(c5973hM26269o, c5973hM26269o2));
        C4358b0 c4358b0M5267M2 = m5267M(this.f4007h.m26259d(c5973hM26269o2, c5973hM26269o3));
        m5271d(C0855e.m5178b(c4358b0M5267M, c5973hM26269o, c4358b0M5267M2, c5973hM26269o2, c5973hM26269o3, this.f4011l, this.f4010k));
        return C0860j.m5191a(new Object[]{c4358b0M5267M, c4358b0M5267M2});
    }

    /* JADX INFO: renamed from: z */
    public final AbstractC4377s m5285z(C0855e c0855e, C5973h c5973h) {
        InterfaceC5969d interfaceC5969dM5283w = m5283w(c0855e, c5973h);
        if (interfaceC5969dM5283w == null) {
            return null;
        }
        C5973h c5973hM26269o = this.f4007h.m26269o();
        Iterator<InterfaceC5970e> it = this.f4003d.iterator();
        while (it.hasNext()) {
            InterfaceC5971f interfaceC5971fMo7562a = it.next().mo7562a(interfaceC5969dM5283w, this.f4007h, this.f4000a);
            if (interfaceC5971fMo7562a instanceof C1377k) {
                C1377k c1377k = (C1377k) interfaceC5971fMo7562a;
                AbstractC4377s abstractC4377sM7572d = c1377k.m7572d();
                C5973h c5973hM7573e = c1377k.m7573e();
                boolean zM7575g = c1377k.m7575g();
                int i10 = a.f4012a[c1377k.m7574f().ordinal()];
                if (i10 == 1) {
                    this.f4007h.m26271q(c5973hM7573e);
                    return m5268N(c0855e, abstractC4377sM7572d, zM7575g);
                }
                if (i10 == 2) {
                    this.f4007h.m26271q(c5973hM7573e);
                    return m5264J(c0855e, abstractC4377sM7572d, zM7575g);
                }
            } else {
                this.f4007h.m26271q(c5973hM26269o);
            }
        }
        return null;
    }
}

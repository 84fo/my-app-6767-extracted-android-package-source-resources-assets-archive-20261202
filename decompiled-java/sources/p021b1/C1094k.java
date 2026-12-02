package p021b1;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8549u;
import p297n0.AbstractC8551u1;
import p297n0.C8523o3;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8562w2;
import p353p0.C9819a0;
import p353p0.C9844z;
import p547x0.C12743n0;
import p549x2.C12778g;
import p578y0.AbstractC13001d;
import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: b1.k */
/* JADX INFO: loaded from: classes.dex */
public class C1094k implements AbstractC5576w2.c {

    /* JADX INFO: renamed from: a */
    public final Set<AbstractC5576w2> f4534a;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8498j4 f4538e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8525p0 f4539f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8525p0 f4540g;

    /* JADX INFO: renamed from: i */
    public final Set<InterfaceC8492i4<?>> f4542i;

    /* JADX INFO: renamed from: j */
    public final Map<AbstractC5576w2, InterfaceC8492i4<?>> f4543j;

    /* JADX INFO: renamed from: k */
    public final C1086c f4544k;

    /* JADX INFO: renamed from: l */
    public C1086c f4545l;

    /* JADX INFO: renamed from: b */
    public final Map<AbstractC5576w2, C12743n0> f4535b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<AbstractC5576w2, C1093j> f4536c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map<AbstractC5576w2, Boolean> f4537d = new HashMap();

    /* JADX INFO: renamed from: h */
    public final AbstractC8549u f4541h = m6183v();

    /* JADX INFO: renamed from: b1.k$a */
    public static class a extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C1094k> f4546a;

        public a(C1094k c1094k) {
            this.f4546a = new WeakReference<>(c1094k);
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            C1094k c1094k = this.f4546a.get();
            if (c1094k != null) {
                Iterator<AbstractC5576w2> it = c1094k.f4534a.iterator();
                while (it.hasNext()) {
                    C1094k.m6161S(interfaceC8464e0, it.next().m25448z(), i10);
                }
            }
        }
    }

    public C1094k(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, Set<AbstractC5576w2> set, InterfaceC8498j4 interfaceC8498j4, C1090g.a aVar) {
        this.f4539f = interfaceC8525p0;
        this.f4540g = interfaceC8525p1;
        this.f4538e = interfaceC8498j4;
        this.f4534a = set;
        Map<AbstractC5576w2, InterfaceC8492i4<?>> mapM6162U = m6162U(interfaceC8525p0, set, interfaceC8498j4);
        this.f4543j = mapM6162U;
        HashSet hashSet = new HashSet(mapM6162U.values());
        this.f4542i = hashSet;
        this.f4544k = new C1086c(interfaceC8525p0, hashSet);
        if (interfaceC8525p1 != null) {
            this.f4545l = new C1086c(interfaceC8525p1, hashSet);
        }
        for (AbstractC5576w2 abstractC5576w2 : set) {
            this.f4537d.put(abstractC5576w2, Boolean.FALSE);
            this.f4536c.put(abstractC5576w2, new C1093j(interfaceC8525p0, this, aVar));
        }
    }

    /* JADX INFO: renamed from: A */
    public static AbstractC8548t3 m6156A(AbstractC5576w2 abstractC5576w2, AbstractC8548t3 abstractC8548t3, Map<AbstractC5576w2, Size> map) {
        AbstractC8548t3.a aVarMo35112i = abstractC8548t3.mo35112i();
        Size size = map.get(abstractC5576w2);
        if (size != null) {
            aVarMo35112i.mo35117e(size);
        }
        return aVarMo35112i.mo35113a();
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC8551u1 m6157B(AbstractC5576w2 abstractC5576w2) {
        List<AbstractC8551u1> listM35024p = abstractC5576w2 instanceof C5507f1 ? abstractC5576w2.m25448z().m35024p() : abstractC5576w2.m25448z().m35020l().m34960i();
        C12778g.m48589i(listM35024p.size() <= 1);
        if (listM35024p.size() == 1) {
            return listM35024p.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static int m6158C(AbstractC5576w2 abstractC5576w2) {
        if (abstractC5576w2 instanceof C5488a2) {
            return 1;
        }
        return abstractC5576w2 instanceof C5507f1 ? 4 : 2;
    }

    /* JADX INFO: renamed from: G */
    public static int m6159G(Set<InterfaceC8492i4<?>> set) {
        Iterator<InterfaceC8492i4<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().m34913B(0));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: R */
    public static Range<Integer> m6160R(Set<InterfaceC8492i4<?>> set) {
        Range<Integer> rangeIntersect = AbstractC8548t3.f32666a;
        Iterator<InterfaceC8492i4<?>> it = set.iterator();
        while (it.hasNext()) {
            Range<Integer> rangeM34929z = it.next().m34929z(rangeIntersect);
            Objects.requireNonNull(rangeM34929z);
            if (AbstractC8548t3.f32666a.equals(rangeIntersect)) {
                rangeIntersect = rangeM34929z;
            } else {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeM34929z);
                } catch (IllegalArgumentException unused) {
                    C5555r1.m25289a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeIntersect + " <<>> " + rangeM34929z);
                    return rangeIntersect.extend(rangeM34929z);
                }
            }
        }
        return rangeIntersect;
    }

    /* JADX INFO: renamed from: S */
    public static void m6161S(InterfaceC8464e0 interfaceC8464e0, C8523o3 c8523o3, int i10) {
        Iterator<AbstractC8549u> it = c8523o3.m35019k().iterator();
        while (it.hasNext()) {
            it.next().mo1467b(i10, new C1095l(c8523o3.m35020l().m34961j(), interfaceC8464e0));
        }
    }

    /* JADX INFO: renamed from: U */
    public static Map<AbstractC5576w2, InterfaceC8492i4<?>> m6162U(InterfaceC8525p0 interfaceC8525p0, Set<AbstractC5576w2> set, InterfaceC8498j4 interfaceC8498j4) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : set) {
            map.put(abstractC5576w2, abstractC5576w2.m25410I(interfaceC8525p0.mo6150k(), null, abstractC5576w2.mo6125m(true, interfaceC8498j4)));
        }
        return map;
    }

    /* JADX INFO: renamed from: w */
    public static void m6163w(C12743n0 c12743n0, AbstractC8551u1 abstractC8551u1, C8523o3 c8523o3) {
        c12743n0.m48476v();
        try {
            c12743n0.m48479y(abstractC8551u1);
        } catch (AbstractC8551u1.a unused) {
            if (c8523o3.m35013d() != null) {
                c8523o3.m35013d().mo6096a(c8523o3, C8523o3.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static int m6164x(AbstractC5576w2 abstractC5576w2) {
        if (abstractC5576w2 instanceof C5507f1) {
            return Barcode.FORMAT_QR_CODE;
        }
        return 34;
    }

    /* JADX INFO: renamed from: D */
    public Set<AbstractC5576w2> m6165D() {
        return this.f4534a;
    }

    /* JADX INFO: renamed from: E */
    public Map<AbstractC5576w2, AbstractC13637f> m6166E(C12743n0 c12743n0, int i10, boolean z10, boolean z11) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            C12743n0 c12743n1 = c12743n0;
            AbstractC13637f abstractC13637fM6182u = m6182u(abstractC5576w2, this.f4544k, this.f4539f, c12743n1, i10, z10, z11);
            m6180W(abstractC5576w2);
            map.put(abstractC5576w2, abstractC13637fM6182u);
            c12743n0 = c12743n1;
        }
        return map;
    }

    /* JADX INFO: renamed from: F */
    public Map<AbstractC5576w2, AbstractC13001d> m6167F(C12743n0 c12743n0, C12743n0 c12743n1, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            C12743n0 c12743n2 = c12743n0;
            int i11 = i10;
            boolean z11 = z10;
            AbstractC13637f abstractC13637fM6182u = m6182u(abstractC5576w2, this.f4544k, this.f4539f, c12743n2, i11, z11, false);
            C1086c c1086c = this.f4545l;
            Objects.requireNonNull(c1086c);
            InterfaceC8525p0 interfaceC8525p0 = this.f4540g;
            Objects.requireNonNull(interfaceC8525p0);
            C12743n0 c12743n3 = c12743n1;
            AbstractC13637f abstractC13637fM6182u2 = m6182u(abstractC5576w2, c1086c, interfaceC8525p0, c12743n3, i11, z11, false);
            m6180W(abstractC5576w2);
            map.put(abstractC5576w2, AbstractC13001d.m49627c(abstractC13637fM6182u, abstractC13637fM6182u2));
            c12743n0 = c12743n2;
            c12743n1 = c12743n3;
            i10 = i11;
            z10 = z11;
        }
        return map;
    }

    /* JADX INFO: renamed from: H */
    public AbstractC8549u m6168H() {
        return this.f4541h;
    }

    /* JADX INFO: renamed from: I */
    public final C5488a2 m6169I() {
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            if (abstractC5576w2 instanceof C5488a2) {
                return (C5488a2) abstractC5576w2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public Map<AbstractC5576w2, Size> m6170J(C12743n0 c12743n0, boolean z10) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            C1086c c1086c = this.f4544k;
            InterfaceC8492i4<?> interfaceC8492i4 = this.f4543j.get(abstractC5576w2);
            Objects.requireNonNull(interfaceC8492i4);
            PreferredChildSize preferredChildSizeM6089r = c1086c.m6089r(interfaceC8492i4, c12743n0.m48468n(), C9819a0.m39244g(c12743n0.m48472r()), z10);
            map.put(abstractC5576w2, preferredChildSizeM6089r.getOriginalSelectedChildSize());
            C5555r1.m25289a("VirtualCameraAdapter", "Selected child size: " + preferredChildSizeM6089r.getOriginalSelectedChildSize() + ", useCase: " + abstractC5576w2);
        }
        return map;
    }

    /* JADX INFO: renamed from: K */
    public final C12743n0 m6171K(AbstractC5576w2 abstractC5576w2) {
        C12743n0 c12743n0 = this.f4535b.get(abstractC5576w2);
        Objects.requireNonNull(c12743n0);
        return c12743n0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m6172L(AbstractC5576w2 abstractC5576w2) {
        Boolean bool = this.f4537d.get(abstractC5576w2);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: M */
    public void m6173M(InterfaceC8562w2 interfaceC8562w2) {
        interfaceC8562w2.mo35187G(InterfaceC8490i2.f32453v, this.f4544k.m6087o(interfaceC8562w2));
        interfaceC8562w2.mo35187G(InterfaceC8492i4.f32458A, Integer.valueOf(m6159G(this.f4542i)));
        C5526k0 c5526k0M6049d = C1084a.m6049d(this.f4542i);
        if (c5526k0M6049d == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        interfaceC8562w2.mo35187G(InterfaceC8484h2.f32427l, c5526k0M6049d);
        interfaceC8562w2.mo35187G(InterfaceC8492i4.f32460C, m6160R(this.f4542i));
        Iterator<AbstractC5576w2> it = this.f4534a.iterator();
        while (it.hasNext()) {
            InterfaceC8492i4<?> interfaceC8492i4 = this.f4543j.get(it.next());
            Objects.requireNonNull(interfaceC8492i4);
            InterfaceC8492i4<?> interfaceC8492i5 = interfaceC8492i4;
            if (interfaceC8492i5.m34928x() != 0) {
                interfaceC8562w2.mo35187G(InterfaceC8492i4.f32466I, Integer.valueOf(interfaceC8492i5.m34928x()));
            }
            if (interfaceC8492i5.m34914E() != 0) {
                interfaceC8562w2.mo35187G(InterfaceC8492i4.f32465H, Integer.valueOf(interfaceC8492i5.m34914E()));
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public void m6174N() {
        Iterator<AbstractC5576w2> it = this.f4534a.iterator();
        while (it.hasNext()) {
            it.next().mo6115P();
        }
    }

    /* JADX INFO: renamed from: O */
    public void m6175O() {
        Iterator<AbstractC5576w2> it = this.f4534a.iterator();
        while (it.hasNext()) {
            it.next().mo6117R();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m6176P() {
        Iterator<AbstractC5576w2> it = this.f4534a.iterator();
        while (it.hasNext()) {
            it.next().mo6118S();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m6177Q() {
        C9844z.m39373b();
        Iterator<AbstractC5576w2> it = this.f4534a.iterator();
        while (it.hasNext()) {
            mo6152n(it.next());
        }
    }

    /* JADX INFO: renamed from: T */
    public void m6178T(Map<AbstractC5576w2, C12743n0> map, Map<AbstractC5576w2, Size> map2) {
        this.f4535b.clear();
        this.f4535b.putAll(map);
        for (Map.Entry<AbstractC5576w2, C12743n0> entry : this.f4535b.entrySet()) {
            AbstractC5576w2 key = entry.getKey();
            C12743n0 value = entry.getValue();
            key.mo22795b0(value.m48468n());
            key.mo25319Z(value.m48472r());
            key.m25427e0(m6156A(key, value.m48473s(), map2), null);
            key.m25414M();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m6179V() {
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            C1093j c1093j = this.f4536c.get(abstractC5576w2);
            Objects.requireNonNull(c1093j);
            abstractC5576w2.m25423c0(c1093j);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m6180W(AbstractC5576w2 abstractC5576w2) {
        int iM6185z = m6185z(abstractC5576w2, this.f4539f);
        C1093j c1093j = this.f4536c.get(abstractC5576w2);
        Objects.requireNonNull(c1093j);
        c1093j.m6155t(iM6185z);
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: g */
    public void mo6147g(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        if (m6172L(abstractC5576w2)) {
            C12743n0 c12743n0M6171K = m6171K(abstractC5576w2);
            AbstractC8551u1 abstractC8551u1M6157B = m6157B(abstractC5576w2);
            if (abstractC8551u1M6157B != null) {
                m6163w(c12743n0M6171K, abstractC8551u1M6157B, abstractC5576w2.m25448z());
            } else {
                c12743n0M6171K.m48467m();
            }
        }
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: m */
    public void mo6151m(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        if (m6172L(abstractC5576w2)) {
            this.f4537d.put(abstractC5576w2, Boolean.FALSE);
            m6171K(abstractC5576w2).m48467m();
        }
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: n */
    public void mo6152n(AbstractC5576w2 abstractC5576w2) {
        AbstractC8551u1 abstractC8551u1M6157B;
        C9844z.m39373b();
        C12743n0 c12743n0M6171K = m6171K(abstractC5576w2);
        if (m6172L(abstractC5576w2) && (abstractC8551u1M6157B = m6157B(abstractC5576w2)) != null) {
            m6163w(c12743n0M6171K, abstractC8551u1M6157B, abstractC5576w2.m25448z());
        }
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: s */
    public void mo6154s(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        if (m6172L(abstractC5576w2)) {
            return;
        }
        this.f4537d.put(abstractC5576w2, Boolean.TRUE);
        AbstractC8551u1 abstractC8551u1M6157B = m6157B(abstractC5576w2);
        if (abstractC8551u1M6157B != null) {
            m6163w(m6171K(abstractC5576w2), abstractC8551u1M6157B, abstractC5576w2.m25448z());
        }
    }

    /* JADX INFO: renamed from: t */
    public void m6181t() {
        for (AbstractC5576w2 abstractC5576w2 : this.f4534a) {
            C1093j c1093j = this.f4536c.get(abstractC5576w2);
            Objects.requireNonNull(c1093j);
            abstractC5576w2.m25424d(c1093j, null, null, abstractC5576w2.mo6125m(true, this.f4538e));
        }
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC13637f m6182u(AbstractC5576w2 abstractC5576w2, C1086c c1086c, InterfaceC8525p0 interfaceC8525p0, C12743n0 c12743n0, int i10, boolean z10, boolean z11) {
        int iMo6203w = interfaceC8525p0.mo18611d().mo6203w(i10);
        boolean zM39249l = C9819a0.m39249l(c12743n0.m48472r());
        InterfaceC8492i4<?> interfaceC8492i4 = this.f4543j.get(abstractC5576w2);
        Objects.requireNonNull(interfaceC8492i4);
        PreferredChildSize preferredChildSizeM6089r = c1086c.m6089r(interfaceC8492i4, c12743n0.m48468n(), C9819a0.m39244g(c12743n0.m48472r()), z10);
        Rect cropRectBeforeScaling = preferredChildSizeM6089r.getCropRectBeforeScaling();
        Size childSizeToScale = preferredChildSizeM6089r.getChildSizeToScale();
        int iM39260w = C9819a0.m39260w((c12743n0.m48471q() + m6185z(abstractC5576w2, interfaceC8525p0)) - iMo6203w);
        return AbstractC13637f.m51908h(m6158C(abstractC5576w2), m6164x(abstractC5576w2), cropRectBeforeScaling, C9819a0.m39254q(childSizeToScale, iM39260w), iM39260w, z11 ? false : abstractC5576w2.m25409H(interfaceC8525p0) ^ zM39249l);
    }

    /* JADX INFO: renamed from: v */
    public AbstractC8549u m6183v() {
        return new a(this);
    }

    /* JADX INFO: renamed from: y */
    public AbstractC13001d m6184y(C12743n0 c12743n0, C12743n0 c12743n1, int i10, boolean z10) {
        C5488a2 c5488a2 = (C5488a2) C12778g.m48587g(m6169I());
        return AbstractC13001d.m49627c(m6182u(c5488a2, this.f4544k, this.f4539f, c12743n0, i10, z10, false), m6182u(c5488a2, this.f4544k, this.f4540g, c12743n1, i10, z10, false));
    }

    /* JADX INFO: renamed from: z */
    public final int m6185z(AbstractC5576w2 abstractC5576w2, InterfaceC8525p0 interfaceC8525p0) {
        return interfaceC8525p0.mo18611d().mo6203w(((InterfaceC8490i2) abstractC5576w2.m25435l()).m34899J(0));
    }
}

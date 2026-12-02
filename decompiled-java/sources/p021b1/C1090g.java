package p021b1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p144g0.AbstractC5537n;
import p144g0.AbstractC5576w2;
import p144g0.C5518i0;
import p144g0.C5526k0;
import p144g0.C5542o0;
import p144g0.C5555r1;
import p297n0.AbstractC8548t3;
import p297n0.C8455c3;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.EnumC8553u3;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8562w2;
import p353p0.C9819a0;
import p353p0.C9844z;
import p404r0.C10577n;
import p547x0.C12743n0;
import p547x0.C12754t;
import p547x0.C12759v0;
import p549x2.C12778g;
import p578y0.AbstractC13001d;
import p578y0.C13012o;
import p578y0.C13015r;
import p608z0.AbstractC13637f;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: loaded from: classes.dex */
public class C1090g extends AbstractC5576w2 {

    /* JADX INFO: renamed from: A */
    public C12743n0 f4510A;

    /* JADX INFO: renamed from: B */
    public C12743n0 f4511B;

    /* JADX INFO: renamed from: C */
    public C12743n0 f4512C;

    /* JADX INFO: renamed from: D */
    public C12743n0 f4513D;

    /* JADX INFO: renamed from: E */
    public C12743n0 f4514E;

    /* JADX INFO: renamed from: F */
    public C12743n0 f4515F;

    /* JADX INFO: renamed from: G */
    public C8523o3.b f4516G;

    /* JADX INFO: renamed from: H */
    public C8523o3.b f4517H;

    /* JADX INFO: renamed from: I */
    public C8523o3.c f4518I;

    /* JADX INFO: renamed from: s */
    public final C1092i f4519s;

    /* JADX INFO: renamed from: t */
    public final C1094k f4520t;

    /* JADX INFO: renamed from: u */
    public final C5518i0 f4521u;

    /* JADX INFO: renamed from: v */
    public final C5518i0 f4522v;

    /* JADX INFO: renamed from: w */
    public C12759v0 f4523w;

    /* JADX INFO: renamed from: x */
    public C12759v0 f4524x;

    /* JADX INFO: renamed from: y */
    public C13015r f4525y;

    /* JADX INFO: renamed from: z */
    public C12759v0 f4526z;

    /* JADX INFO: renamed from: b1.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceFutureC10017x<Void> mo6097a(int i10, int i11);
    }

    public C1090g(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, C5518i0 c5518i0, C5518i0 c5518i1, Set<AbstractC5576w2> set, InterfaceC8498j4 interfaceC8498j4) {
        super(m6105v0(set));
        this.f4519s = m6105v0(set);
        this.f4521u = c5518i0;
        this.f4522v = c5518i1;
        this.f4520t = new C1094k(interfaceC8525p0, interfaceC8525p1, set, interfaceC8498j4, new a() { // from class: b1.f
            @Override // p021b1.C1090g.a
            /* JADX INFO: renamed from: a */
            public final InterfaceFutureC10017x mo6097a(int i10, int i11) {
                return C1090g.m6100h0(this.f4509a, i10, i11);
            }
        });
        m6113F0(set);
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m6098A0(AbstractC5576w2 abstractC5576w2) {
        return abstractC5576w2 instanceof C1090g;
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m6099g0(C1090g c1090g, String str, String str2, InterfaceC8492i4 interfaceC8492i4, AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4, C8523o3 c8523o3, C8523o3.g gVar) {
        if (c1090g.m25432i() == null) {
            return;
        }
        c1090g.m6101j0();
        c1090g.m25425d0(c1090g.m6126m0(str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4));
        c1090g.m25413L();
        c1090g.f4520t.m6177Q();
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ InterfaceFutureC10017x m6100h0(C1090g c1090g, int i10, int i11) {
        C12759v0 c12759v0 = c1090g.f4524x;
        return c12759v0 != null ? c12759v0.m48521e().mo48493c(i10, i11) : C10577n.m41843n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    /* JADX INFO: renamed from: j0 */
    private void m6101j0() {
        C8523o3.c cVar = this.f4518I;
        if (cVar != null) {
            cVar.m35055b();
            this.f4518I = null;
        }
        C12743n0 c12743n0 = this.f4510A;
        if (c12743n0 != null) {
            c12743n0.m48463i();
            this.f4510A = null;
        }
        C12743n0 c12743n1 = this.f4511B;
        if (c12743n1 != null) {
            c12743n1.m48463i();
            this.f4511B = null;
        }
        C12743n0 c12743n2 = this.f4512C;
        if (c12743n2 != null) {
            c12743n2.m48463i();
            this.f4512C = null;
        }
        C12743n0 c12743n3 = this.f4513D;
        if (c12743n3 != null) {
            c12743n3.m48463i();
            this.f4513D = null;
        }
        C12743n0 c12743n4 = this.f4514E;
        if (c12743n4 != null) {
            c12743n4.m48463i();
            this.f4514E = null;
        }
        C12743n0 c12743n5 = this.f4515F;
        if (c12743n5 != null) {
            c12743n5.m48463i();
            this.f4515F = null;
        }
        C12759v0 c12759v0 = this.f4524x;
        if (c12759v0 != null) {
            c12759v0.m48522f();
            this.f4524x = null;
        }
        C13015r c13015r = this.f4525y;
        if (c13015r != null) {
            c13015r.m49645d();
            this.f4525y = null;
        }
        C12759v0 c12759v1 = this.f4523w;
        if (c12759v1 != null) {
            c12759v1.m48522f();
            this.f4523w = null;
        }
        C12759v0 c12759v2 = this.f4526z;
        if (c12759v2 != null) {
            c12759v2.m48522f();
            this.f4526z = null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public static List<InterfaceC8498j4.b> m6102q0(AbstractC5576w2 abstractC5576w2) {
        ArrayList arrayList = new ArrayList();
        if (!m6098A0(abstractC5576w2)) {
            arrayList.add(abstractC5576w2.m25435l().mo34921X());
            return arrayList;
        }
        Iterator<AbstractC5576w2> it = ((C1090g) abstractC5576w2).m6130s0().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m25435l().mo34921X());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r0 */
    public static int m6103r0(AbstractC5576w2 abstractC5576w2) {
        return abstractC5576w2.m25435l().m34918S().m35025q();
    }

    /* JADX INFO: renamed from: t0 */
    private Rect m6104t0(Size size) {
        return m25406E() != null ? m25406E() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: v0 */
    public static C1092i m6105v0(Set<AbstractC5576w2> set) {
        InterfaceC8562w2 interfaceC8562w2Mo6136a = new C1091h().mo6136a();
        interfaceC8562w2Mo6136a.mo35187G(InterfaceC8484h2.f32425j, 34);
        ArrayList arrayList = new ArrayList();
        for (AbstractC5576w2 abstractC5576w2 : set) {
            if (abstractC5576w2.m25435l().mo34737a(InterfaceC8492i4.f32464G)) {
                arrayList.add(abstractC5576w2.m25435l().mo34921X());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        interfaceC8562w2Mo6136a.mo35187G(C1092i.f4528Q, arrayList);
        interfaceC8562w2Mo6136a.mo35187G(InterfaceC8490i2.f32447p, 2);
        interfaceC8562w2Mo6136a.mo35187G(InterfaceC8492i4.f32468K, EnumC8553u3.PREVIEW_VIDEO_STILL);
        return new C1092i(C8455c3.m34736j0(interfaceC8562w2Mo6136a));
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: A */
    public Set<C5526k0> mo6106A(InterfaceC8520o0 interfaceC8520o0) {
        Set<AbstractC5576w2> setM6130s0 = m6130s0();
        HashSet hashSet = null;
        if (setM6130s0.isEmpty()) {
            return null;
        }
        Iterator<AbstractC5576w2> it = setM6130s0.iterator();
        while (it.hasNext()) {
            Set<C5526k0> setMo6106A = it.next().mo6106A(interfaceC8520o0);
            if (setMo6106A != null) {
                if (hashSet == null) {
                    hashSet = new HashSet(setMo6106A);
                } else {
                    hashSet.retainAll(setMo6106A);
                }
            }
        }
        return hashSet;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: B */
    public Set<Integer> mo6107B() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m6108B0(Size size, C8523o3.b bVar) {
        Iterator<AbstractC5576w2> it = m6130s0().iterator();
        while (it.hasNext()) {
            C8523o3 c8523o3M35045p = C8523o3.b.m35026r(it.next().m25435l(), size).m35045p();
            bVar.m35032c(c8523o3M35045p.m35019k());
            bVar.m35030a(c8523o3M35045p.m35023o());
            bVar.m35033d(c8523o3M35045p.m35021m());
            bVar.m35031b(c8523o3M35045p.m35012c());
            bVar.m35036g(c8523o3M35045p.m35015g());
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m6109C0(C8523o3.b bVar) {
        Iterator<AbstractC5576w2> it = m6130s0().iterator();
        int iM35011f = -1;
        while (it.hasNext()) {
            iM35011f = C8523o3.m35011f(iM35011f, m6103r0(it.next()));
        }
        if (iM35011f != -1) {
            bVar.m35028B(iM35011f);
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: D */
    public InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1) {
        return new C1091h(C8567x2.m35220l0(interfaceC8516n1));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m6111D0(C12743n0 c12743n0, C12759v0 c12759v0, boolean z10) {
        boolean z11 = m25406E() != null;
        Map<AbstractC5576w2, AbstractC13637f> mapM6166E = this.f4520t.m6166E(c12743n0, m25405C(), z11, z10);
        C12759v0.c cVarM48526j = c12759v0.m48526j(C12759v0.b.m48529c(c12743n0, new ArrayList(mapM6166E.values())));
        HashMap map = new HashMap();
        for (Map.Entry<AbstractC5576w2, AbstractC13637f> entry : mapM6166E.entrySet()) {
            map.put(entry.getKey(), cVarM48526j.get(entry.getValue()));
        }
        this.f4520t.m6178T(map, this.f4520t.m6170J(c12743n0, z11));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m6112E0(C12743n0 c12743n0, C12743n0 c12743n1, C13015r c13015r, AbstractC8548t3 abstractC8548t3) {
        if (m25436n() == null) {
            boolean z10 = m25406E() != null;
            Map<AbstractC5576w2, AbstractC13001d> mapM6167F = this.f4520t.m6167F(c12743n0, c12743n1, m25405C(), z10);
            C13015r.c cVarM49648g = this.f4525y.m49648g(C13015r.b.m49651d(c12743n0, c12743n1, new ArrayList(mapM6167F.values())));
            HashMap map = new HashMap();
            for (Map.Entry<AbstractC5576w2, AbstractC13001d> entry : mapM6167F.entrySet()) {
                map.put(entry.getKey(), cVarM49648g.get(entry.getValue()));
            }
            this.f4520t.m6178T(map, this.f4520t.m6170J(c12743n0, z10));
            return;
        }
        this.f4514E = c13015r.m49648g(C13015r.b.m49651d(c12743n0, c12743n1, Arrays.asList(this.f4520t.m6184y(c12743n0, c12743n1, m25405C(), m25406E() != null)))).values().iterator().next();
        if (m25436n().m25271e() == 1) {
            this.f4515F = this.f4514E;
        } else {
            C12743n0 c12743n2 = this.f4514E;
            Objects.requireNonNull(c12743n2);
            InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
            Objects.requireNonNull(interfaceC8525p0M25432i);
            this.f4515F = m6132w0(c12743n2, interfaceC8525p0M25432i);
        }
        InterfaceC8525p0 interfaceC8525p0M25432i2 = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i2);
        C12759v0 c12759v0M6124l0 = m6124l0(interfaceC8525p0M25432i2, abstractC8548t3);
        this.f4526z = c12759v0M6124l0;
        m6111D0(this.f4515F, c12759v0M6124l0, true);
    }

    /* JADX INFO: renamed from: F0 */
    public void m6113F0(Set<AbstractC5576w2> set) {
        m25418Y(set.iterator().next().m25437o());
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: O */
    public void mo6114O() {
        super.mo6114O();
        this.f4520t.m6181t();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: P */
    public void mo6115P() {
        super.mo6115P();
        this.f4520t.m6174N();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        this.f4520t.m6173M(bVar.mo6136a());
        return bVar.mo6140e();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: R */
    public void mo6117R() {
        super.mo6117R();
        this.f4520t.m6175O();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: S */
    public void mo6118S() {
        super.mo6118S();
        this.f4520t.m6176P();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        this.f4516G.m35036g(interfaceC8516n1);
        m25425d0(C5542o0.m25279a(new Object[]{this.f4516G.m35045p()}));
        return m25430g().mo35112i().mo35116d(interfaceC8516n1).mo35113a();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C5555r1.m25289a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + abstractC8548t3 + ", secondaryStreamSpec " + abstractC8548t4);
        m25425d0(m6126m0(m25434k(), m25445w(), m25435l(), abstractC8548t3, abstractC8548t4));
        m25411J();
        return abstractC8548t3;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: V */
    public void mo6121V() {
        super.mo6121V();
        m6101j0();
        this.f4520t.m6179V();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m6122i0(C8523o3.b bVar, final String str, final String str2, final InterfaceC8492i4<?> interfaceC8492i4, final AbstractC8548t3 abstractC8548t3, final AbstractC8548t3 abstractC8548t4) {
        C8523o3.c cVar = this.f4518I;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: b1.e
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                C1090g.m6099g0(this.f4503a, str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4, c8523o3, gVar);
            }
        });
        this.f4518I = cVar2;
        bVar.m35049u(cVar2);
    }

    /* JADX INFO: renamed from: k0 */
    public final C13015r m6123k0(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, AbstractC8548t3 abstractC8548t3, C5518i0 c5518i0, C5518i0 c5518i1) {
        return new C13015r(interfaceC8525p0, interfaceC8525p1, C13012o.a.m49641a(abstractC8548t3.mo35105b(), c5518i0, c5518i1));
    }

    /* JADX INFO: renamed from: l0 */
    public final C12759v0 m6124l0(InterfaceC8525p0 interfaceC8525p0, AbstractC8548t3 abstractC8548t3) {
        if (m25436n() == null || m25436n().m25271e() != 1) {
            return new C12759v0(interfaceC8525p0, C12754t.a.m48514a(abstractC8548t3.mo35105b()));
        }
        C12759v0 c12759v0 = new C12759v0(interfaceC8525p0, m25436n().m25267a());
        this.f4523w = c12759v0;
        return c12759v0;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: m */
    public InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4) {
        InterfaceC8516n1 interfaceC8516n1Mo34942a = interfaceC8498j4.mo34942a(this.f4519s.mo34921X(), 1);
        if (z10) {
            interfaceC8516n1Mo34942a = InterfaceC8516n1.m35002L(interfaceC8516n1Mo34942a, this.f4519s.mo6143n());
        }
        if (interfaceC8516n1Mo34942a == null) {
            return null;
        }
        return mo6110D(interfaceC8516n1Mo34942a).mo6140e();
    }

    /* JADX INFO: renamed from: m0 */
    public final List<C8523o3> m6126m0(String str, String str2, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C9844z.m39373b();
        if (abstractC8548t4 != null) {
            C12743n0 c12743n0M6127n0 = m6127n0(str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4);
            C12743n0 c12743n0M6128o0 = m6128o0(str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4);
            C13015r c13015rM6123k0 = m6123k0(m25432i(), m25444v(), abstractC8548t3, this.f4521u, this.f4522v);
            this.f4525y = c13015rM6123k0;
            m6112E0(c12743n0M6127n0, c12743n0M6128o0, c13015rM6123k0, abstractC8548t3);
            return C5542o0.m25279a(new Object[]{this.f4516G.m35045p(), this.f4517H.m35045p()});
        }
        C12743n0 c12743n0M6127n1 = m6127n0(str, str2, interfaceC8492i4, abstractC8548t3, null);
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        C12759v0 c12759v0M6124l0 = m6124l0(interfaceC8525p0M25432i, abstractC8548t3);
        this.f4524x = c12759v0M6124l0;
        m6111D0(c12743n0M6127n1, c12759v0M6124l0, false);
        return C5542o0.m25279a(new Object[]{this.f4516G.m35045p()});
    }

    /* JADX INFO: renamed from: n0 */
    public final C12743n0 m6127n0(String str, String str2, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        Matrix matrixM25447y = m25447y();
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        boolean zMo6153q = interfaceC8525p0M25432i.mo6153q();
        Rect rectM6104t0 = m6104t0(abstractC8548t3.mo35109f());
        Objects.requireNonNull(rectM6104t0);
        InterfaceC8525p0 interfaceC8525p0M25432i2 = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i2);
        int iM25442t = m25442t(interfaceC8525p0M25432i2);
        InterfaceC8525p0 interfaceC8525p0M25432i3 = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i3);
        C12743n0 c12743n0 = new C12743n0(3, 34, abstractC8548t3, matrixM25447y, zMo6153q, rectM6104t0, iM25442t, -1, m25409H(interfaceC8525p0M25432i3));
        this.f4510A = c12743n0;
        boolean z10 = str2 != null;
        InterfaceC8525p0 interfaceC8525p0M25432i4 = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i4);
        this.f4512C = m6135z0(c12743n0, interfaceC8525p0M25432i4, z10);
        C8523o3.b bVarM6129p0 = m6129p0(this.f4510A, interfaceC8492i4, abstractC8548t3);
        this.f4516G = bVarM6129p0;
        m6122i0(bVarM6129p0, str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4);
        return this.f4512C;
    }

    /* JADX INFO: renamed from: o0 */
    public final C12743n0 m6128o0(String str, String str2, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        Matrix matrixM25447y = m25447y();
        InterfaceC8525p0 interfaceC8525p0M25444v = m25444v();
        Objects.requireNonNull(interfaceC8525p0M25444v);
        boolean zMo6153q = interfaceC8525p0M25444v.mo6153q();
        Rect rectM6104t0 = m6104t0(abstractC8548t4.mo35109f());
        Objects.requireNonNull(rectM6104t0);
        InterfaceC8525p0 interfaceC8525p0M25444v2 = m25444v();
        Objects.requireNonNull(interfaceC8525p0M25444v2);
        int iM25442t = m25442t(interfaceC8525p0M25444v2);
        InterfaceC8525p0 interfaceC8525p0M25444v3 = m25444v();
        Objects.requireNonNull(interfaceC8525p0M25444v3);
        C12743n0 c12743n0 = new C12743n0(3, 34, abstractC8548t4, matrixM25447y, zMo6153q, rectM6104t0, iM25442t, -1, m25409H(interfaceC8525p0M25444v3));
        this.f4511B = c12743n0;
        InterfaceC8525p0 interfaceC8525p0M25444v4 = m25444v();
        Objects.requireNonNull(interfaceC8525p0M25444v4);
        this.f4513D = m6135z0(c12743n0, interfaceC8525p0M25444v4, true);
        C8523o3.b bVarM6129p0 = m6129p0(this.f4511B, interfaceC8492i4, abstractC8548t4);
        this.f4517H = bVarM6129p0;
        m6122i0(bVarM6129p0, str, str2, interfaceC8492i4, abstractC8548t3, abstractC8548t4);
        return this.f4513D;
    }

    /* JADX INFO: renamed from: p0 */
    public final C8523o3.b m6129p0(C12743n0 c12743n0, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3) {
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(interfaceC8492i4, abstractC8548t3.mo35109f());
        m6109C0(bVarM35026r);
        m6108B0(abstractC8548t3.mo35109f(), bVarM35026r);
        bVarM35026r.m35043n(c12743n0.m48469o(), abstractC8548t3.mo35105b(), null, -1);
        bVarM35026r.m35039j(this.f4520t.m6168H());
        if (abstractC8548t3.mo35107d() != null) {
            bVarM35026r.m35036g(abstractC8548t3.mo35107d());
        }
        bVarM35026r.m35027A(abstractC8548t3.mo35110g());
        m25421b(bVarM35026r, abstractC8548t3);
        return bVarM35026r;
    }

    /* JADX INFO: renamed from: s0 */
    public Set<AbstractC5576w2> m6130s0() {
        return this.f4520t.m6165D();
    }

    /* JADX INFO: renamed from: u0 */
    public final Rect m6131u0(C12743n0 c12743n0) {
        return ((AbstractC5537n) C12778g.m48587g(m25436n())).m25274h() == 1 ? C9819a0.m39255r(c12743n0.m48473s().mo35109f()) : c12743n0.m48468n();
    }

    /* JADX INFO: renamed from: w0 */
    public final C12743n0 m6132w0(C12743n0 c12743n0, InterfaceC8525p0 interfaceC8525p0) {
        this.f4523w = new C12759v0(interfaceC8525p0, m25436n().m25267a());
        int iM6134y0 = m6134y0();
        Rect rectM6131u0 = m6131u0(c12743n0);
        AbstractC13637f abstractC13637fM51909i = AbstractC13637f.m51909i(c12743n0.m48474t(), c12743n0.m48470p(), rectM6131u0, C9819a0.m39243f(rectM6131u0, iM6134y0), iM6134y0, m6133x0(), true);
        C12743n0 c12743n1 = this.f4523w.m48526j(C12759v0.b.m48529c(c12743n0, Collections.singletonList(abstractC13637fM51909i))).get(abstractC13637fM51909i);
        Objects.requireNonNull(c12743n1);
        return c12743n1;
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m6133x0() {
        if (((AbstractC5537n) C12778g.m48587g(m25436n())).m25274h() == 1) {
            InterfaceC8525p0 interfaceC8525p0 = (InterfaceC8525p0) C12778g.m48587g(m25432i());
            if (interfaceC8525p0.mo34798l() && interfaceC8525p0.mo6153q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y0 */
    public final int m6134y0() {
        if (((AbstractC5537n) C12778g.m48587g(m25436n())).m25274h() == 1) {
            return m25442t((InterfaceC8525p0) C12778g.m48587g(m25432i()));
        }
        return 0;
    }

    /* JADX INFO: renamed from: z0 */
    public final C12743n0 m6135z0(C12743n0 c12743n0, InterfaceC8525p0 interfaceC8525p0, boolean z10) {
        return (m25436n() == null || m25436n().m25274h() == 2 || z10 || m25436n().m25271e() == 1) ? c12743n0 : m6132w0(c12743n0, interfaceC8525p0);
    }
}

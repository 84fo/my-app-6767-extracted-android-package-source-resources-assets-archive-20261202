package p144g0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p002a1.C0052a;
import p002a1.C0054c;
import p002a1.C0055d;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8455c3;
import p297n0.C8473f3;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8562w2;
import p353p0.C9844z;
import p372q0.C10212c;
import p433s0.InterfaceC10869q;
import p547x0.C12743n0;
import p547x0.C12759v0;
import p549x2.C12778g;
import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: g0.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5488a2 extends AbstractC5576w2 {

    /* JADX INFO: renamed from: A */
    public static final b f21480A = new b();

    /* JADX INFO: renamed from: B */
    public static final Executor f21481B = C10212c.m40918e();

    /* JADX INFO: renamed from: s */
    public c f21482s;

    /* JADX INFO: renamed from: t */
    public Executor f21483t;

    /* JADX INFO: renamed from: u */
    public C8523o3.b f21484u;

    /* JADX INFO: renamed from: v */
    public AbstractC8551u1 f21485v;

    /* JADX INFO: renamed from: w */
    public C12743n0 f21486w;

    /* JADX INFO: renamed from: x */
    public C5572v2 f21487x;

    /* JADX INFO: renamed from: y */
    public C12759v0 f21488y;

    /* JADX INFO: renamed from: z */
    public C8523o3.c f21489z;

    /* JADX INFO: renamed from: g0.a2$a */
    public static final class a implements InterfaceC8492i4.b<C5488a2, C8473f3, a>, InterfaceC8490i2.a<a> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f21490a;

        public a() {
            this(C8567x2.m35219k0());
        }

        /* JADX INFO: renamed from: g */
        public static a m25023g(InterfaceC8516n1 interfaceC8516n1) {
            return new a(C8567x2.m35220l0(interfaceC8516n1));
        }

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f21490a;
        }

        /* JADX INFO: renamed from: f */
        public C5488a2 m25024f() {
            C8473f3 c8473f3Mo6140e = mo6140e();
            InterfaceC8490i2.m34896Y(c8473f3Mo6140e);
            return new C5488a2(c8473f3Mo6140e);
        }

        @Override // p297n0.InterfaceC8492i4.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C8473f3 mo6140e() {
            return new C8473f3(C8455c3.m34736j0(this.f21490a));
        }

        /* JADX INFO: renamed from: i */
        public a m25026i(InterfaceC8498j4.b bVar) {
            mo6136a().mo35187G(InterfaceC8492i4.f32464G, bVar);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m25027j(C5526k0 c5526k0) {
            mo6136a().mo35187G(InterfaceC8484h2.f32427l, c5526k0);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m25028k(boolean z10) {
            mo6136a().mo35187G(InterfaceC8492i4.f32463F, Boolean.valueOf(z10));
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a mo22810b(C0054c c0054c) {
            mo6136a().mo35187G(InterfaceC8490i2.f32452u, c0054c);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m25030m(int i10) {
            mo6136a().mo35187G(InterfaceC8492i4.f32458A, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: n */
        public a m25031n(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo6136a().mo35187G(InterfaceC8490i2.f32444m, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: o */
        public a m25032o(Class<C5488a2> cls) {
            mo6136a().mo35187G(InterfaceC10869q.f40280N, cls);
            if (mo6136a().mo34744h(InterfaceC10869q.f40279M, null) == null) {
                m25033p(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m25033p(String str) {
            mo6136a().mo35187G(InterfaceC10869q.f40279M, str);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        @Deprecated
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a mo22812d(Size size) {
            mo6136a().mo35187G(InterfaceC8490i2.f32448q, size);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a mo22811c(int i10) {
            mo6136a().mo35187G(InterfaceC8490i2.f32445n, Integer.valueOf(i10));
            mo6136a().mo35187G(InterfaceC8490i2.f32446o, Integer.valueOf(i10));
            return this;
        }

        public a(C8567x2 c8567x2) {
            this.f21490a = c8567x2;
            Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
            if (cls != null && !cls.equals(C5488a2.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            m25026i(InterfaceC8498j4.b.PREVIEW);
            m25032o(C5488a2.class);
            InterfaceC8516n1.a<Integer> aVar = InterfaceC8490i2.f32447p;
            if (((Integer) c8567x2.mo34744h(aVar, -1)).intValue() == -1) {
                c8567x2.mo35187G(aVar, 2);
            }
        }
    }

    /* JADX INFO: renamed from: g0.a2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C0054c f21491a;

        /* JADX INFO: renamed from: b */
        public static final C8473f3 f21492b;

        /* JADX INFO: renamed from: c */
        public static final C5526k0 f21493c;

        static {
            C0054c c0054cM116a = new C0054c.a().m118d(C0052a.f98c).m120f(C0055d.f110c).m116a();
            f21491a = c0054cM116a;
            C5526k0 c5526k0 = C5526k0.f21668c;
            f21493c = c5526k0;
            f21492b = new a().m25030m(2).m25031n(0).mo22810b(c0054cM116a).m25028k(true).m25027j(c5526k0).mo6140e();
        }

        /* JADX INFO: renamed from: a */
        public C8473f3 m25036a() {
            return f21492b;
        }
    }

    /* JADX INFO: renamed from: g0.a2$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo1602a(C5572v2 c5572v2);
    }

    public C5488a2(C8473f3 c8473f3) {
        super(c8473f3);
        this.f21483t = f21481B;
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m25009g0(C5488a2 c5488a2, C8523o3 c8523o3, C8523o3.g gVar) {
        if (c5488a2.m25432i() == null) {
            return;
        }
        c5488a2.m25022t0((C8473f3) c5488a2.m25435l(), c5488a2.m25430g());
        c5488a2.m25413L();
    }

    /* JADX INFO: renamed from: k0 */
    private void m25012k0() {
        C8523o3.c cVar = this.f21489z;
        if (cVar != null) {
            cVar.m35055b();
            this.f21489z = null;
        }
        AbstractC8551u1 abstractC8551u1 = this.f21485v;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
            this.f21485v = null;
        }
        C12759v0 c12759v0 = this.f21488y;
        if (c12759v0 != null) {
            c12759v0.m48522f();
            this.f21488y = null;
        }
        C12743n0 c12743n0 = this.f21486w;
        if (c12743n0 != null) {
            c12743n0.m48463i();
            this.f21486w = null;
        }
        C5572v2 c5572v2 = this.f21487x;
        if (c5572v2 != null) {
            c5572v2.m25378l();
        }
        this.f21487x = null;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: B */
    public Set<Integer> mo6107B() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: D */
    public InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1) {
        return a.m25023g(interfaceC8516n1);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 34);
        return bVar.mo6140e();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        this.f21484u.m35036g(interfaceC8516n1);
        m25425d0(C5542o0.m25279a(new Object[]{this.f21484u.m35045p()}));
        return m25430g().mo35112i().mo35116d(interfaceC8516n1).mo35113a();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C5555r1.m25289a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + abstractC8548t3 + ", secondaryStreamSpec " + abstractC8548t4);
        m25022t0((C8473f3) m25435l(), abstractC8548t3);
        return abstractC8548t3;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: V */
    public void mo6121V() {
        m25012k0();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: b0 */
    public void mo22795b0(Rect rect) {
        super.mo22795b0(rect);
        m25018p0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m25013j0(C8523o3.b bVar, AbstractC8548t3 abstractC8548t3) {
        if (this.f21482s != null) {
            bVar.m35043n(this.f21485v, abstractC8548t3.mo35105b(), m25441s(), m25439q());
        }
        C8523o3.c cVar = this.f21489z;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: g0.z1
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                C5488a2.m25009g0(this.f21884a, c8523o3, gVar);
            }
        });
        this.f21489z = cVar2;
        bVar.m35049u(cVar2);
    }

    /* JADX INFO: renamed from: l0 */
    public final C8523o3.b m25014l0(C8473f3 c8473f3, AbstractC8548t3 abstractC8548t3) {
        C9844z.m39373b();
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        final InterfaceC8525p0 interfaceC8525p0 = interfaceC8525p0M25432i;
        m25012k0();
        C12778g.m48589i(this.f21486w == null);
        Matrix matrixM25447y = m25447y();
        boolean zMo6153q = interfaceC8525p0.mo6153q();
        Rect rectM25015m0 = m25015m0(abstractC8548t3.mo35109f());
        Objects.requireNonNull(rectM25015m0);
        this.f21486w = new C12743n0(1, 34, abstractC8548t3, matrixM25447y, zMo6153q, rectM25015m0, m25443u(interfaceC8525p0, m25409H(interfaceC8525p0)), m25428f(), m25021s0(interfaceC8525p0));
        AbstractC5537n abstractC5537nM25436n = m25436n();
        if (abstractC5537nM25436n != null) {
            this.f21488y = new C12759v0(interfaceC8525p0, abstractC5537nM25436n.m25267a());
            this.f21486w.m48459e(new Runnable() { // from class: g0.w1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21813a.m25413L();
                }
            });
            AbstractC13637f abstractC13637fM51910j = AbstractC13637f.m51910j(this.f21486w);
            C12743n0 c12743n0 = this.f21488y.m48526j(C12759v0.b.m48529c(this.f21486w, Collections.singletonList(abstractC13637fM51910j))).get(abstractC13637fM51910j);
            Objects.requireNonNull(c12743n0);
            c12743n0.m48459e(new Runnable() { // from class: g0.x1
                @Override // java.lang.Runnable
                public final void run() {
                    C5488a2 c5488a2 = this.f21858a;
                    c5488a2.m25016n0(c5488a2.f21486w, interfaceC8525p0);
                }
            });
            this.f21487x = c12743n0.m48465k(interfaceC8525p0);
            this.f21485v = this.f21486w.m48469o();
        } else {
            this.f21486w.m48459e(new Runnable() { // from class: g0.w1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21813a.m25413L();
                }
            });
            C5572v2 c5572v2M48465k = this.f21486w.m48465k(interfaceC8525p0);
            this.f21487x = c5572v2M48465k;
            this.f21485v = c5572v2M48465k.m25380n();
        }
        if (this.f21482s != null) {
            m25017o0();
        }
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(c8473f3, abstractC8548t3.mo35109f());
        bVarM35026r.m35027A(abstractC8548t3.mo35110g());
        m25421b(bVarM35026r, abstractC8548t3);
        bVarM35026r.m35054z(c8473f3.m34914E());
        if (abstractC8548t3.mo35107d() != null) {
            bVarM35026r.m35036g(abstractC8548t3.mo35107d());
        }
        m25013j0(bVarM35026r, abstractC8548t3);
        return bVarM35026r;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: m */
    public InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4) {
        b bVar = f21480A;
        InterfaceC8516n1 interfaceC8516n1Mo34942a = interfaceC8498j4.mo34942a(bVar.m25036a().mo34921X(), 1);
        if (z10) {
            interfaceC8516n1Mo34942a = InterfaceC8516n1.m35002L(interfaceC8516n1Mo34942a, bVar.m25036a());
        }
        if (interfaceC8516n1Mo34942a == null) {
            return null;
        }
        return mo6110D(interfaceC8516n1Mo34942a).mo6140e();
    }

    /* JADX INFO: renamed from: m0 */
    public final Rect m25015m0(Size size) {
        if (m25406E() != null) {
            return m25406E();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m25016n0(C12743n0 c12743n0, InterfaceC8525p0 interfaceC8525p0) {
        C9844z.m39373b();
        if (interfaceC8525p0 == m25432i()) {
            c12743n0.m48476v();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m25017o0() {
        m25018p0();
        final c cVar = (c) C12778g.m48587g(this.f21482s);
        final C5572v2 c5572v2 = (C5572v2) C12778g.m48587g(this.f21487x);
        this.f21483t.execute(new Runnable() { // from class: g0.y1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo1602a(c5572v2);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public final void m25018p0() {
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        C12743n0 c12743n0 = this.f21486w;
        if (interfaceC8525p0M25432i == null || c12743n0 == null) {
            return;
        }
        c12743n0.m48480z(m25443u(interfaceC8525p0M25432i, m25409H(interfaceC8525p0M25432i)), m25428f());
    }

    /* JADX INFO: renamed from: q0 */
    public void m25019q0(c cVar) {
        m25020r0(f21481B, cVar);
    }

    /* JADX INFO: renamed from: r0 */
    public void m25020r0(Executor executor, c cVar) {
        C9844z.m39373b();
        if (cVar == null) {
            this.f21482s = null;
            m25412K();
            return;
        }
        this.f21482s = cVar;
        this.f21483t = executor;
        if (m25431h() != null) {
            m25022t0((C8473f3) m25435l(), m25430g());
            m25413L();
        }
        m25411J();
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m25021s0(InterfaceC8525p0 interfaceC8525p0) {
        return interfaceC8525p0.mo6153q() && m25409H(interfaceC8525p0);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m25022t0(C8473f3 c8473f3, AbstractC8548t3 abstractC8548t3) {
        C8523o3.b bVarM25014l0 = m25014l0(c8473f3, abstractC8548t3);
        this.f21484u = bVarM25014l0;
        m25425d0(C5542o0.m25279a(new Object[]{bVarM25014l0.m35045p()}));
    }

    public String toString() {
        return "Preview:" + m25440r();
    }
}

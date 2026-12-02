package p144g0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.C0297c;
import androidx.camera.core.C0300f;
import androidx.camera.core.InterfaceC0298d;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p002a1.C0052a;
import p002a1.C0054c;
import p002a1.C0055d;
import p002a1.InterfaceC0053b;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8455c3;
import p297n0.C8472f2;
import p297n0.C8502k2;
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
import p433s0.InterfaceC10870r;
import p518w0.C12393d;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5566u0 extends AbstractC5576w2 {

    /* JADX INFO: renamed from: B */
    public static final d f21734B = new d();

    /* JADX INFO: renamed from: C */
    public static final Boolean f21735C = null;

    /* JADX INFO: renamed from: A */
    public C8523o3.c f21736A;

    /* JADX INFO: renamed from: s */
    public final Object f21737s;

    /* JADX INFO: renamed from: t */
    public AbstractC5578x0 f21738t;

    /* JADX INFO: renamed from: u */
    public Executor f21739u;

    /* JADX INFO: renamed from: v */
    public a f21740v;

    /* JADX INFO: renamed from: w */
    public Rect f21741w;

    /* JADX INFO: renamed from: x */
    public Matrix f21742x;

    /* JADX INFO: renamed from: y */
    public C8523o3.b f21743y;

    /* JADX INFO: renamed from: z */
    public AbstractC8551u1 f21744z;

    /* JADX INFO: renamed from: g0.u0$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        default Size mo20261c() {
            return null;
        }

        /* JADX INFO: renamed from: d */
        default int mo20262d() {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        default void mo20263e(Matrix matrix) {
        }

        /* JADX INFO: renamed from: j */
        void mo20266j(InterfaceC0298d interfaceC0298d);
    }

    /* JADX INFO: renamed from: g0.u0$b */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: renamed from: g0.u0$c */
    public static final class c implements InterfaceC8490i2.a<c>, InterfaceC8492i4.b<C5566u0, C8472f2, c> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f21745a;

        public c() {
            this(C8567x2.m35219k0());
        }

        /* JADX INFO: renamed from: g */
        public static c m25332g(InterfaceC8516n1 interfaceC8516n1) {
            return new c(C8567x2.m35220l0(interfaceC8516n1));
        }

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f21745a;
        }

        /* JADX INFO: renamed from: f */
        public C5566u0 m25333f() {
            C8472f2 c8472f2Mo6140e = mo6140e();
            InterfaceC8490i2.m34896Y(c8472f2Mo6140e);
            return new C5566u0(c8472f2Mo6140e);
        }

        @Override // p297n0.InterfaceC8492i4.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C8472f2 mo6140e() {
            return new C8472f2(C8455c3.m34736j0(this.f21745a));
        }

        /* JADX INFO: renamed from: i */
        public c m25335i(Executor executor) {
            mo6136a().mo35187G(InterfaceC10870r.f40281O, executor);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public c m25336j(int i10) {
            mo6136a().mo35187G(C8472f2.f32375Q, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: k */
        public c m25337k(InterfaceC8498j4.b bVar) {
            mo6136a().mo35187G(InterfaceC8492i4.f32464G, bVar);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public c m25338l(Size size) {
            mo6136a().mo35187G(InterfaceC8490i2.f32449r, size);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public c m25339m(C5526k0 c5526k0) {
            if (!Objects.equals(C5526k0.f21669d, c5526k0)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            mo6136a().mo35187G(InterfaceC8484h2.f32427l, c5526k0);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public c m25340n(int i10) {
            mo6136a().mo35187G(C8472f2.f32376R, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: o */
        public c m25341o(int i10) {
            mo6136a().mo35187G(C8472f2.f32378T, Integer.valueOf(i10));
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c mo22810b(C0054c c0054c) {
            mo6136a().mo35187G(InterfaceC8490i2.f32452u, c0054c);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public c m25343q(int i10) {
            mo6136a().mo35187G(InterfaceC8492i4.f32458A, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: r */
        public c m25344r(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo6136a().mo35187G(InterfaceC8490i2.f32444m, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: s */
        public c m25345s(Class<C5566u0> cls) {
            mo6136a().mo35187G(InterfaceC10869q.f40280N, cls);
            if (mo6136a().mo34744h(InterfaceC10869q.f40279M, null) == null) {
                m25346t(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: t */
        public c m25346t(String str) {
            mo6136a().mo35187G(InterfaceC10869q.f40279M, str);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        @Deprecated
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c mo22812d(Size size) {
            mo6136a().mo35187G(InterfaceC8490i2.f32448q, size);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c mo22811c(int i10) {
            mo6136a().mo35187G(InterfaceC8490i2.f32445n, Integer.valueOf(i10));
            return this;
        }

        public c(C8567x2 c8567x2) {
            this.f21745a = c8567x2;
            Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
            if (cls == null || cls.equals(C5566u0.class)) {
                m25337k(InterfaceC8498j4.b.IMAGE_ANALYSIS);
                m25345s(C5566u0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: g0.u0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Size f21746a;

        /* JADX INFO: renamed from: b */
        public static final C5526k0 f21747b;

        /* JADX INFO: renamed from: c */
        public static final C0054c f21748c;

        /* JADX INFO: renamed from: d */
        public static final C8472f2 f21749d;

        static {
            Size size = new Size(640, 480);
            f21746a = size;
            C5526k0 c5526k0 = C5526k0.f21669d;
            f21747b = c5526k0;
            C0054c c0054cM116a = new C0054c.a().m118d(C0052a.f98c).m120f(new C0055d(C12393d.f45578c, 1)).m116a();
            f21748c = c0054cM116a;
            f21749d = new c().m25338l(size).m25343q(1).m25344r(0).mo22810b(c0054cM116a).m25339m(c5526k0).mo6140e();
        }

        /* JADX INFO: renamed from: a */
        public C8472f2 m25349a() {
            return f21749d;
        }
    }

    /* JADX INFO: renamed from: g0.u0$e */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public C5566u0(C8472f2 c8472f2) {
        super(c8472f2);
        this.f21737s = new Object();
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m25315g0(C0300f c0300f, C0300f c0300f2) {
        c0300f.m1471j();
        if (c0300f2 != null) {
            c0300f2.m1471j();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ void m25316h0(C5566u0 c5566u0, AbstractC5578x0 abstractC5578x0, C8523o3 c8523o3, C8523o3.g gVar) {
        if (c5566u0.m25432i() == null) {
            return;
        }
        c5566u0.m25320k0();
        abstractC5578x0.mo1445f();
        C8523o3.b bVarM25321l0 = c5566u0.m25321l0(c5566u0.m25434k(), (C8472f2) c5566u0.m25435l(), (AbstractC8548t3) C12778g.m48587g(c5566u0.m25430g()));
        c5566u0.f21743y = bVarM25321l0;
        c5566u0.m25425d0(C5542o0.m25279a(new Object[]{bVarM25321l0.m35045p()}));
        c5566u0.m25413L();
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ List m25318j0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: D */
    public InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1) {
        return c.m25332g(interfaceC8516n1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        final Size sizeMo20261c;
        synchronized (this.f21737s) {
            try {
                a aVar = this.f21740v;
                sizeMo20261c = aVar != null ? aVar.mo20261c() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sizeMo20261c == null) {
            return bVar.mo6140e();
        }
        if (interfaceC8520o0.mo6203w(((Integer) bVar.mo6136a().mo34744h(InterfaceC8490i2.f32445n, 0)).intValue()) % 180 == 90) {
            sizeMo20261c = new Size(sizeMo20261c.getHeight(), sizeMo20261c.getWidth());
        }
        InterfaceC8492i4 interfaceC8492i4Mo6140e = bVar.mo6140e();
        InterfaceC8516n1.a<Size> aVar2 = InterfaceC8490i2.f32448q;
        if (!interfaceC8492i4Mo6140e.mo34737a(aVar2)) {
            bVar.mo6136a().mo35187G(aVar2, sizeMo20261c);
        }
        InterfaceC8492i4 interfaceC8492i4Mo6140e2 = bVar.mo6140e();
        InterfaceC8516n1.a aVar3 = InterfaceC8490i2.f32452u;
        if (interfaceC8492i4Mo6140e2.mo34737a(aVar3)) {
            C0054c c0054c = (C0054c) m25426e().mo34744h(aVar3, null);
            C0054c.a aVar4 = c0054c == null ? new C0054c.a() : C0054c.a.m115b(c0054c);
            if (c0054c == null || c0054c.m114d() == null) {
                aVar4.m120f(new C0055d(sizeMo20261c, 1));
            }
            if (c0054c == null) {
                aVar4.m119e(new InterfaceC0053b() { // from class: g0.t0
                    @Override // p002a1.InterfaceC0053b
                    /* JADX INFO: renamed from: a */
                    public final List mo110a(List list, int i10) {
                        return C5566u0.m25318j0(sizeMo20261c, list, i10);
                    }
                });
            }
            bVar.mo6136a().mo35187G(aVar3, aVar4.m116a());
        }
        return bVar.mo6140e();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        this.f21743y.m35036g(interfaceC8516n1);
        m25425d0(C5542o0.m25279a(new Object[]{this.f21743y.m35045p()}));
        return m25430g().mo35112i().mo35116d(interfaceC8516n1).mo35113a();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C5555r1.m25289a("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + abstractC8548t3 + ", secondaryStreamSpec " + abstractC8548t4);
        C8523o3.b bVarM25321l0 = m25321l0(m25434k(), (C8472f2) m25435l(), abstractC8548t3);
        this.f21743y = bVarM25321l0;
        m25425d0(C5542o0.m25279a(new Object[]{bVarM25321l0.m35045p()}));
        return abstractC8548t3;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: V */
    public void mo6121V() {
        m25320k0();
        synchronized (this.f21737s) {
            this.f21738t.m25457i();
            this.f21738t = null;
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Z */
    public void mo25319Z(Matrix matrix) {
        super.mo25319Z(matrix);
        synchronized (this.f21737s) {
            try {
                AbstractC5578x0 abstractC5578x0 = this.f21738t;
                if (abstractC5578x0 != null) {
                    abstractC5578x0.m25466u(matrix);
                }
                this.f21742x = matrix;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: b0 */
    public void mo22795b0(Rect rect) {
        super.mo22795b0(rect);
        synchronized (this.f21737s) {
            try {
                AbstractC5578x0 abstractC5578x0 = this.f21738t;
                if (abstractC5578x0 != null) {
                    abstractC5578x0.m25467v(rect);
                }
                this.f21741w = rect;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m25320k0() {
        C9844z.m39373b();
        C8523o3.c cVar = this.f21736A;
        if (cVar != null) {
            cVar.m35055b();
            this.f21736A = null;
        }
        AbstractC8551u1 abstractC8551u1 = this.f21744z;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
            this.f21744z = null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public C8523o3.b m25321l0(String str, C8472f2 c8472f2, AbstractC8548t3 abstractC8548t3) {
        final AbstractC5578x0 abstractC5578x0;
        C9844z.m39373b();
        Size sizeMo35109f = abstractC8548t3.mo35109f();
        Executor executor = (Executor) C12778g.m48587g(c8472f2.m42883e0(C10212c.m40916c()));
        boolean z10 = true;
        int iM25323n0 = m25322m0() == 1 ? m25323n0() : 4;
        final C0300f c0300f = c8472f2.m34804j0() != null ? new C0300f(c8472f2.m34804j0().m25266a(sizeMo35109f.getWidth(), sizeMo35109f.getHeight(), m25438p(), iM25323n0, 0L)) : new C0300f(C5539n1.m25278a(sizeMo35109f.getWidth(), sizeMo35109f.getHeight(), m25438p(), iM25323n0));
        synchronized (this.f21737s) {
            m25328s0();
            abstractC5578x0 = this.f21738t;
        }
        boolean zM25326q0 = m25432i() != null ? m25326q0(m25432i()) : false;
        int height = zM25326q0 ? sizeMo35109f.getHeight() : sizeMo35109f.getWidth();
        int width = zM25326q0 ? sizeMo35109f.getWidth() : sizeMo35109f.getHeight();
        int i10 = m25325p0() == 2 ? 1 : 35;
        boolean z11 = m25438p() == 35 && m25325p0() == 2;
        boolean z12 = m25438p() == 35 && m25325p0() == 3;
        if (m25438p() != 35 || ((m25432i() == null || m25442t(m25432i()) == 0) && !Boolean.TRUE.equals(m25324o0()))) {
            z10 = false;
        }
        final C0300f c0300f2 = (z11 || (z10 && !z12)) ? new C0300f(C5539n1.m25278a(height, width, i10, c0300f.mo1457e())) : null;
        if (c0300f2 != null) {
            abstractC5578x0.m25464s(c0300f2);
        }
        m25331v0();
        c0300f.mo1458f(abstractC5578x0, executor);
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(c8472f2, abstractC8548t3.mo35109f());
        if (abstractC8548t3.mo35107d() != null) {
            bVarM35026r.m35036g(abstractC8548t3.mo35107d());
        }
        AbstractC8551u1 abstractC8551u1 = this.f21744z;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
        }
        C8502k2 c8502k2 = new C8502k2(c0300f.getSurface(), sizeMo35109f, m25438p());
        this.f21744z = c8502k2;
        c8502k2.m35151k().mo39979a(new Runnable() { // from class: g0.q0
            @Override // java.lang.Runnable
            public final void run() {
                C5566u0.m25315g0(c0300f, c0300f2);
            }
        }, C10212c.m40918e());
        bVarM35026r.m35027A(abstractC8548t3.mo35110g());
        m25421b(bVarM35026r, abstractC8548t3);
        bVarM35026r.m35043n(this.f21744z, abstractC8548t3.mo35105b(), null, -1);
        C8523o3.c cVar = this.f21736A;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: g0.r0
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                C5566u0.m25316h0(this.f21717a, abstractC5578x0, c8523o3, gVar);
            }
        });
        this.f21736A = cVar2;
        bVarM35026r.m35049u(cVar2);
        return bVarM35026r;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: m */
    public InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4) {
        d dVar = f21734B;
        InterfaceC8516n1 interfaceC8516n1Mo34942a = interfaceC8498j4.mo34942a(dVar.m25349a().mo34921X(), 1);
        if (z10) {
            interfaceC8516n1Mo34942a = InterfaceC8516n1.m35002L(interfaceC8516n1Mo34942a, dVar.m25349a());
        }
        if (interfaceC8516n1Mo34942a == null) {
            return null;
        }
        return mo6110D(interfaceC8516n1Mo34942a).mo6140e();
    }

    /* JADX INFO: renamed from: m0 */
    public int m25322m0() {
        return ((C8472f2) m25435l()).m34802h0(0);
    }

    /* JADX INFO: renamed from: n0 */
    public int m25323n0() {
        return ((C8472f2) m25435l()).m34803i0(6);
    }

    /* JADX INFO: renamed from: o0 */
    public Boolean m25324o0() {
        return ((C8472f2) m25435l()).m34805k0(f21735C);
    }

    /* JADX INFO: renamed from: p0 */
    public int m25325p0() {
        return ((C8472f2) m25435l()).m34806l0(1);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m25326q0(InterfaceC8525p0 interfaceC8525p0) {
        return m25327r0() && m25442t(interfaceC8525p0) % 180 != 0;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m25327r0() {
        return ((C8472f2) m25435l()).m34807m0(Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m25328s0() {
        a aVar;
        synchronized (this.f21737s) {
            try {
                C8472f2 c8472f2 = (C8472f2) m25435l();
                if (c8472f2.m34802h0(0) == 1) {
                    this.f21738t = new C5582y0();
                } else {
                    this.f21738t = new C0297c(c8472f2.m42883e0(C10212c.m40916c()));
                }
                this.f21738t.m25462q(m25325p0());
                this.f21738t.m25463r(m25327r0());
                InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
                Boolean boolM25324o0 = m25324o0();
                boolean zM34947a = interfaceC8525p0M25432i != null ? interfaceC8525p0M25432i.mo6150k().mo34763l().m34947a(OnePixelShiftQuirk.class) : false;
                AbstractC5578x0 abstractC5578x0 = this.f21738t;
                if (boolM25324o0 != null) {
                    zM34947a = boolM25324o0.booleanValue();
                }
                abstractC5578x0.m25461p(zM34947a);
                if (interfaceC8525p0M25432i != null) {
                    this.f21738t.m25465t(m25442t(interfaceC8525p0M25432i));
                }
                Rect rect = this.f21741w;
                if (rect != null) {
                    this.f21738t.m25467v(rect);
                }
                Matrix matrix = this.f21742x;
                if (matrix != null) {
                    this.f21738t.m25466u(matrix);
                }
                Executor executor = this.f21739u;
                if (executor != null && (aVar = this.f21740v) != null) {
                    this.f21738t.m25460o(executor, aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void m25329t0(Executor executor, final a aVar) {
        synchronized (this.f21737s) {
            try {
                AbstractC5578x0 abstractC5578x0 = this.f21738t;
                if (abstractC5578x0 != null) {
                    abstractC5578x0.m25460o(executor, new a() { // from class: g0.s0
                        @Override // p144g0.C5566u0.a
                        /* JADX INFO: renamed from: j */
                        public final void mo20266j(InterfaceC0298d interfaceC0298d) {
                            aVar.mo20266j(interfaceC0298d);
                        }
                    });
                }
                if (this.f21740v == null) {
                    m25411J();
                }
                this.f21739u = executor;
                this.f21740v = aVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return "ImageAnalysis:" + m25440r();
    }

    /* JADX INFO: renamed from: u0 */
    public void m25330u0(int i10) {
        if (m25420a0(i10)) {
            m25331v0();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m25331v0() {
        synchronized (this.f21737s) {
            try {
                InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
                if (interfaceC8525p0M25432i != null) {
                    this.f21738t.m25465t(m25442t(interfaceC8525p0M25432i));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

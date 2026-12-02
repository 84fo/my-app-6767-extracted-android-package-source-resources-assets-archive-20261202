package p547x0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p144g0.C5572v2;
import p144g0.InterfaceC5524j2;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: x0.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C12743n0 {

    /* JADX INFO: renamed from: a */
    public final int f46325a;

    /* JADX INFO: renamed from: b */
    public final Matrix f46326b;

    /* JADX INFO: renamed from: c */
    public final boolean f46327c;

    /* JADX INFO: renamed from: d */
    public final Rect f46328d;

    /* JADX INFO: renamed from: e */
    public final boolean f46329e;

    /* JADX INFO: renamed from: f */
    public final int f46330f;

    /* JADX INFO: renamed from: g */
    public final AbstractC8548t3 f46331g;

    /* JADX INFO: renamed from: h */
    public int f46332h;

    /* JADX INFO: renamed from: i */
    public int f46333i;

    /* JADX INFO: renamed from: k */
    public C5572v2 f46335k;

    /* JADX INFO: renamed from: l */
    public a f46336l;

    /* JADX INFO: renamed from: j */
    public boolean f46334j = false;

    /* JADX INFO: renamed from: m */
    public final Set<Runnable> f46337m = new HashSet();

    /* JADX INFO: renamed from: n */
    public boolean f46338n = false;

    /* JADX INFO: renamed from: o */
    public final List<InterfaceC12772a<C5572v2.h>> f46339o = new ArrayList();

    /* JADX INFO: renamed from: x0.n0$a */
    public static class a extends AbstractC8551u1 {

        /* JADX INFO: renamed from: o */
        public final InterfaceFutureC10017x<Surface> f46340o;

        /* JADX INFO: renamed from: p */
        public C13018c.a<Surface> f46341p;

        /* JADX INFO: renamed from: q */
        public AbstractC8551u1 f46342q;

        /* JADX INFO: renamed from: r */
        public C12749q0 f46343r;

        public a(Size size, int i10) {
            super(size, i10);
            this.f46340o = C13018c.m49677a(new C13018c.c() { // from class: x0.l0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C12743n0.a.m48482r(this.f46320a, aVar);
                }
            });
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m48481q(a aVar) {
            C12749q0 c12749q0 = aVar.f46343r;
            if (c12749q0 != null) {
                c12749q0.m48491f();
            }
            if (aVar.f46342q == null) {
                aVar.f46341p.m49681d();
            }
            aVar.f46342q = null;
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ Object m48482r(a aVar, C13018c.a aVar2) {
            aVar.f46341p = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // p297n0.AbstractC8551u1
        /* JADX INFO: renamed from: d */
        public void mo35144d() {
            super.mo35144d();
            C9844z.m39376e(new Runnable() { // from class: x0.k0
                @Override // java.lang.Runnable
                public final void run() {
                    C12743n0.a.m48481q(this.f46316a);
                }
            });
        }

        @Override // p297n0.AbstractC8551u1
        /* JADX INFO: renamed from: o */
        public InterfaceFutureC10017x<Surface> mo25394o() {
            return this.f46340o;
        }

        /* JADX INFO: renamed from: s */
        public boolean m48483s() {
            C9844z.m39373b();
            return this.f46342q == null && !m35153m();
        }

        /* JADX INFO: renamed from: t */
        public void m48484t(C12749q0 c12749q0) {
            C12778g.m48590j(this.f46343r == null, "Consumer can only be linked once.");
            this.f46343r = c12749q0;
        }

        /* JADX INFO: renamed from: u */
        public boolean m48485u(final AbstractC8551u1 abstractC8551u1, Runnable runnable) {
            C9844z.m39373b();
            C12778g.m48587g(abstractC8551u1);
            AbstractC8551u1 abstractC8551u2 = this.f46342q;
            if (abstractC8551u2 == abstractC8551u1) {
                return false;
            }
            C12778g.m48590j(abstractC8551u2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            C12778g.m48582b(m35148h().equals(abstractC8551u1.m35148h()), String.format("The provider's size(%s) must match the parent(%s)", m35148h(), abstractC8551u1.m35148h()));
            C12778g.m48582b(m35149i() == abstractC8551u1.m35149i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(m35149i()), Integer.valueOf(abstractC8551u1.m35149i())));
            C12778g.m48590j(!m35153m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f46342q = abstractC8551u1;
            C10577n.m41849t(abstractC8551u1.m35150j(), this.f46341p);
            abstractC8551u1.m35152l();
            m35151k().mo39979a(new Runnable() { // from class: x0.m0
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC8551u1.m35145e();
                }
            }, C10212c.m40915b());
            abstractC8551u1.m35146f().mo39979a(runnable, C10212c.m40918e());
            return true;
        }
    }

    public C12743n0(int i10, int i11, AbstractC8548t3 abstractC8548t3, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f46330f = i10;
        this.f46325a = i11;
        this.f46331g = abstractC8548t3;
        this.f46326b = matrix;
        this.f46327c = z10;
        this.f46328d = rect;
        this.f46333i = i12;
        this.f46332h = i13;
        this.f46329e = z11;
        this.f46336l = new a(abstractC8548t3.mo35109f(), i11);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48455a(final C12743n0 c12743n0) {
        c12743n0.getClass();
        C10212c.m40918e().execute(new Runnable() { // from class: x0.i0
            @Override // java.lang.Runnable
            public final void run() {
                C12743n0.m48456b(this.f46311a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48456b(C12743n0 c12743n0) {
        if (c12743n0.f46338n) {
            return;
        }
        c12743n0.m48476v();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m48457c(C12743n0 c12743n0, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (c12743n0.f46333i != i10) {
            c12743n0.f46333i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (c12743n0.f46332h != i11) {
            c12743n0.f46332h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            c12743n0.m48478x();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceFutureC10017x m48458d(C12743n0 c12743n0, final a aVar, int i10, InterfaceC5524j2.a aVar2, InterfaceC5524j2.a aVar3, Surface surface) {
        c12743n0.getClass();
        C12778g.m48587g(surface);
        try {
            aVar.m35152l();
            C12749q0 c12749q0 = new C12749q0(surface, c12743n0.m48474t(), i10, c12743n0.f46331g.mo35109f(), aVar2, aVar3, c12743n0.f46326b);
            c12749q0.m48490e().mo39979a(new Runnable() { // from class: x0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m35145e();
                }
            }, C10212c.m40915b());
            aVar.m48484t(c12749q0);
            return C10577n.m41845p(c12749q0);
        } catch (AbstractC8551u1.a e10) {
            return C10577n.m41843n(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m48459e(Runnable runnable) {
        C9844z.m39373b();
        m48462h();
        this.f46337m.add(runnable);
    }

    /* JADX INFO: renamed from: f */
    public void m48460f(InterfaceC12772a<C5572v2.h> interfaceC12772a) {
        C12778g.m48587g(interfaceC12772a);
        this.f46339o.add(interfaceC12772a);
    }

    /* JADX INFO: renamed from: g */
    public final void m48461g() {
        C12778g.m48590j(!this.f46334j, "Consumer can only be linked once.");
        this.f46334j = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m48462h() {
        C12778g.m48590j(!this.f46338n, "Edge is already closed.");
    }

    /* JADX INFO: renamed from: i */
    public final void m48463i() {
        C9844z.m39373b();
        this.f46336l.mo35144d();
        this.f46338n = true;
        this.f46339o.clear();
        this.f46337m.clear();
    }

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<InterfaceC5524j2> m48464j(final int i10, final InterfaceC5524j2.a aVar, final InterfaceC5524j2.a aVar2) {
        C9844z.m39373b();
        m48462h();
        m48461g();
        final a aVar3 = this.f46336l;
        return C10577n.m41854y(aVar3.m35150j(), new InterfaceC10564a() { // from class: x0.g0
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return C12743n0.m48458d(this.f46300a, aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, C10212c.m40918e());
    }

    /* JADX INFO: renamed from: k */
    public C5572v2 m48465k(InterfaceC8525p0 interfaceC8525p0) {
        return m48466l(interfaceC8525p0, true);
    }

    /* JADX INFO: renamed from: l */
    public C5572v2 m48466l(InterfaceC8525p0 interfaceC8525p0, boolean z10) {
        C9844z.m39373b();
        m48462h();
        C5572v2 c5572v2 = new C5572v2(this.f46331g.mo35109f(), interfaceC8525p0, z10, this.f46331g.mo35105b(), this.f46331g.mo35110g(), this.f46331g.mo35106c(), new Runnable() { // from class: x0.e0
            @Override // java.lang.Runnable
            public final void run() {
                C12743n0.m48455a(this.f46290a);
            }
        });
        try {
            final AbstractC8551u1 abstractC8551u1M25380n = c5572v2.m25380n();
            a aVar = this.f46336l;
            Objects.requireNonNull(aVar);
            if (aVar.m48485u(abstractC8551u1M25380n, new RunnableC12723d0(aVar))) {
                InterfaceFutureC10017x<Void> interfaceFutureC10017xM35151k = aVar.m35151k();
                Objects.requireNonNull(abstractC8551u1M25380n);
                interfaceFutureC10017xM35151k.mo39979a(new Runnable() { // from class: x0.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC8551u1M25380n.mo35144d();
                    }
                }, C10212c.m40915b());
            }
            this.f46335k = c5572v2;
            m48478x();
            return c5572v2;
        } catch (RuntimeException e10) {
            c5572v2.m25392z();
            throw e10;
        } catch (AbstractC8551u1.a e11) {
            throw new AssertionError("Surface is somehow already closed", e11);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m48467m() {
        C9844z.m39373b();
        m48462h();
        this.f46336l.mo35144d();
    }

    /* JADX INFO: renamed from: n */
    public Rect m48468n() {
        return this.f46328d;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC8551u1 m48469o() {
        C9844z.m39373b();
        m48462h();
        m48461g();
        return this.f46336l;
    }

    /* JADX INFO: renamed from: p */
    public int m48470p() {
        return this.f46325a;
    }

    /* JADX INFO: renamed from: q */
    public int m48471q() {
        return this.f46333i;
    }

    /* JADX INFO: renamed from: r */
    public Matrix m48472r() {
        return this.f46326b;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC8548t3 m48473s() {
        return this.f46331g;
    }

    /* JADX INFO: renamed from: t */
    public int m48474t() {
        return this.f46330f;
    }

    public String toString() {
        return "SurfaceEdge{targets=" + this.f46330f + ", format=" + this.f46325a + ", resolution=" + this.f46331g.mo35109f() + ", cropRect=" + this.f46328d + ", rotationDegrees=" + this.f46333i + ", mirroring=" + this.f46329e + ", sensorToBufferTransform= " + this.f46326b + ", rotationInTransform= " + C9819a0.m39244g(this.f46326b) + ", isMirrorInTransform= " + C9819a0.m39249l(this.f46326b) + ", isClosed=" + this.f46338n + '}';
    }

    /* JADX INFO: renamed from: u */
    public boolean m48475u() {
        return this.f46327c;
    }

    /* JADX INFO: renamed from: v */
    public void m48476v() {
        C9844z.m39373b();
        m48462h();
        if (this.f46336l.m48483s()) {
            return;
        }
        this.f46334j = false;
        this.f46336l.mo35144d();
        this.f46336l = new a(this.f46331g.mo35109f(), this.f46325a);
        Iterator<Runnable> it = this.f46337m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m48477w() {
        return this.f46329e;
    }

    /* JADX INFO: renamed from: x */
    public final void m48478x() {
        C9844z.m39373b();
        C5572v2.h hVarM25399g = C5572v2.h.m25399g(this.f46328d, this.f46333i, this.f46332h, m48475u(), this.f46326b, this.f46329e);
        C5572v2 c5572v2 = this.f46335k;
        if (c5572v2 != null) {
            c5572v2.m25391y(hVarM25399g);
        }
        Iterator<InterfaceC12772a<C5572v2.h>> it = this.f46339o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarM25399g);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m48479y(AbstractC8551u1 abstractC8551u1) {
        C9844z.m39373b();
        m48462h();
        a aVar = this.f46336l;
        Objects.requireNonNull(aVar);
        aVar.m48485u(abstractC8551u1, new RunnableC12723d0(aVar));
    }

    /* JADX INFO: renamed from: z */
    public void m48480z(final int i10, final int i11) {
        C9844z.m39376e(new Runnable() { // from class: x0.h0
            @Override // java.lang.Runnable
            public final void run() {
                C12743n0.m48457c(this.f46305a, i10, i11);
            }
        });
    }
}

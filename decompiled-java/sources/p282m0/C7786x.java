package p282m0;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0296b;
import androidx.camera.core.C0299e;
import androidx.camera.core.C0300f;
import androidx.camera.core.InterfaceC0298d;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import java.util.Objects;
import p144g0.C5515h1;
import p144g0.C5539n1;
import p144g0.C5555r1;
import p144g0.InterfaceC5535m1;
import p297n0.AbstractC8549u;
import p297n0.AbstractC8551u1;
import p297n0.C8502k2;
import p297n0.C8554v;
import p297n0.InterfaceC8496j2;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p547x0.C12756u;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: m0.x */
/* JADX INFO: loaded from: classes.dex */
public class C7786x {

    /* JADX INFO: renamed from: b */
    public C0300f f29513b;

    /* JADX INFO: renamed from: c */
    public C0300f f29514c;

    /* JADX INFO: renamed from: d */
    public C0300f f29515d;

    /* JADX INFO: renamed from: e */
    public C7781u0.a f29516e;

    /* JADX INFO: renamed from: f */
    public c f29517f;

    /* JADX INFO: renamed from: a */
    public C7783v0 f29512a = null;

    /* JADX INFO: renamed from: g */
    public C7756j0 f29518g = null;

    /* JADX INFO: renamed from: m0.x$a */
    public class a extends AbstractC8549u {
        public a() {
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m32079e(a aVar) {
            C7783v0 c7783v0 = C7786x.this.f29512a;
            if (c7783v0 != null) {
                c7783v0.m32054p();
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: d */
        public void mo32080d(int i10) {
            C10212c.m40918e().execute(new Runnable() { // from class: m0.w
                @Override // java.lang.Runnable
                public final void run() {
                    C7786x.a.m32079e(this.f29510a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: m0.x$b */
    public class b implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7783v0 f29520a;

        public b(C7783v0 c7783v0) {
            this.f29520a = c7783v0;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C9844z.m39373b();
            if (this.f29520a == C7786x.this.f29512a) {
                C5555r1.m25300l("CaptureNode", "request aborted, id=" + C7786x.this.f29512a.m32043e());
                if (C7786x.this.f29518g != null) {
                    C7786x.this.f29518g.m31985i();
                }
                C7786x.this.f29512a = null;
            }
        }
    }

    /* JADX INFO: renamed from: m0.x$c */
    public static abstract class c {

        /* JADX INFO: renamed from: b */
        public AbstractC8549u f29523b;

        /* JADX INFO: renamed from: c */
        public AbstractC8551u1 f29524c;

        /* JADX INFO: renamed from: d */
        public AbstractC8551u1 f29525d;

        /* JADX INFO: renamed from: a */
        public AbstractC8549u f29522a = new a();

        /* JADX INFO: renamed from: e */
        public AbstractC8551u1 f29526e = null;

        /* JADX INFO: renamed from: m0.x$c$a */
        public class a extends AbstractC8549u {
            public a() {
            }
        }

        /* JADX INFO: renamed from: n */
        public static c m32082n(Size size, int i10, List<Integer> list, boolean z10, InterfaceC5535m1 interfaceC5535m1, AbstractC7759k0 abstractC7759k0) {
            return new C7731b(size, i10, list, z10, interfaceC5535m1, abstractC7759k0, new C12756u(), new C12756u());
        }

        /* JADX INFO: renamed from: a */
        public AbstractC8549u m32083a() {
            return this.f29522a;
        }

        /* JADX INFO: renamed from: b */
        public abstract C12756u<InterfaceC7733b1.a> mo31907b();

        /* JADX INFO: renamed from: c */
        public abstract InterfaceC5535m1 mo31908c();

        /* JADX INFO: renamed from: d */
        public abstract int mo31909d();

        /* JADX INFO: renamed from: e */
        public abstract List<Integer> mo31910e();

        /* JADX INFO: renamed from: f */
        public abstract AbstractC7759k0 mo31911f();

        /* JADX INFO: renamed from: g */
        public AbstractC8551u1 m32084g() {
            return this.f29526e;
        }

        /* JADX INFO: renamed from: h */
        public abstract C12756u<C7783v0> mo31912h();

        /* JADX INFO: renamed from: i */
        public AbstractC8549u m32085i() {
            return this.f29523b;
        }

        /* JADX INFO: renamed from: j */
        public AbstractC8551u1 m32086j() {
            return this.f29525d;
        }

        /* JADX INFO: renamed from: k */
        public abstract Size mo31913k();

        /* JADX INFO: renamed from: l */
        public AbstractC8551u1 m32087l() {
            AbstractC8551u1 abstractC8551u1 = this.f29524c;
            Objects.requireNonNull(abstractC8551u1);
            return abstractC8551u1;
        }

        /* JADX INFO: renamed from: m */
        public abstract boolean mo31914m();

        /* JADX INFO: renamed from: o */
        public void m32088o(AbstractC8549u abstractC8549u) {
            this.f29522a = abstractC8549u;
        }

        /* JADX INFO: renamed from: p */
        public void m32089p(Surface surface, Size size, int i10) {
            this.f29526e = new C8502k2(surface, size, i10);
        }

        /* JADX INFO: renamed from: q */
        public void m32090q(AbstractC8549u abstractC8549u) {
            this.f29523b = abstractC8549u;
        }

        /* JADX INFO: renamed from: r */
        public void m32091r(Surface surface) {
            C12778g.m48590j(this.f29525d == null, "The secondary surface is already set.");
            this.f29525d = new C8502k2(surface, mo31913k(), mo31909d());
        }

        /* JADX INFO: renamed from: s */
        public void m32092s(Surface surface) {
            C12778g.m48590j(this.f29524c == null, "The surface is already set.");
            this.f29524c = new C8502k2(surface, mo31913k(), mo31909d());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m32060a(C7786x c7786x, InterfaceC8496j2 interfaceC8496j2) {
        c7786x.getClass();
        try {
            InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
            if (interfaceC0298dMo1454b != null) {
                c7786x.m32070k(interfaceC0298dMo1454b);
                return;
            }
            C7783v0 c7783v0 = c7786x.f29512a;
            if (c7783v0 != null) {
                c7786x.m32075p(InterfaceC7733b1.a.m31926c(c7783v0.m32043e(), new C5515h1(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            C7783v0 c7783v1 = c7786x.f29512a;
            if (c7783v1 != null) {
                c7786x.m32075p(InterfaceC7733b1.a.m31926c(c7783v1.m32043e(), new C5515h1(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m32061b(C7786x c7786x, C7783v0 c7783v0) {
        c7786x.m32071l(c7783v0);
        c7786x.f29518g.m31984h(c7783v0);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m32063d(C0300f c0300f) {
        if (c0300f != null) {
            c0300f.m1471j();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m32064e(C7786x c7786x, InterfaceC8496j2 interfaceC8496j2) {
        c7786x.getClass();
        try {
            InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
            if (interfaceC0298dMo1454b != null) {
                c7786x.m32072m(interfaceC0298dMo1454b);
            }
        } catch (IllegalStateException e10) {
            C5555r1.m25292d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m32065f(C0300f c0300f) {
        if (c0300f != null) {
            c0300f.m1471j();
        }
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC8496j2 m32067h(InterfaceC5535m1 interfaceC5535m1, int i10, int i11, int i12) {
        return interfaceC5535m1 != null ? interfaceC5535m1.m25266a(i10, i11, i12, 4, 0L) : C5539n1.m25278a(i10, i11, i12, 4);
    }

    /* JADX INFO: renamed from: i */
    public int m32068i() {
        C9844z.m39373b();
        C12778g.m48590j(this.f29513b != null, "The ImageReader is not initialized.");
        return this.f29513b.m1470i();
    }

    /* JADX INFO: renamed from: j */
    public final void m32069j(InterfaceC0298d interfaceC0298d) {
        C7783v0 c7783v0;
        C7783v0 c7783v1;
        C9844z.m39373b();
        C7781u0.a aVar = this.f29516e;
        Objects.requireNonNull(aVar);
        aVar.mo31963a().accept(C7781u0.b.m32038c(this.f29512a, interfaceC0298d));
        C7783v0 c7783v2 = this.f29512a;
        c cVar = this.f29517f;
        boolean z10 = cVar != null && cVar.mo31910e().size() > 1;
        if (z10 && (c7783v1 = this.f29512a) != null) {
            c7783v1.m32049k().m32010u(interfaceC0298d.getFormat(), true);
        }
        if (!z10 || ((c7783v0 = this.f29512a) != null && c7783v0.m32049k().m32009s())) {
            this.f29512a = null;
        }
        c7783v2.m32057s();
    }

    /* JADX INFO: renamed from: k */
    public void m32070k(InterfaceC0298d interfaceC0298d) {
        C9844z.m39373b();
        if (this.f29512a == null) {
            C5555r1.m25300l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC0298d);
            interfaceC0298d.close();
            return;
        }
        if (((Integer) interfaceC0298d.mo1438L2().mo25169c().m35278d(this.f29512a.m32048j())) != null) {
            m32069j(interfaceC0298d);
        } else {
            C5555r1.m25300l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            interfaceC0298d.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m32071l(C7783v0 c7783v0) {
        C9844z.m39373b();
        C12778g.m48590j(c7783v0.m32047i().size() == 1, "only one capture stage is supported.");
        C12778g.m48590j(m32068i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f29512a = c7783v0;
        C10577n.m41839j(c7783v0.m32039a(), new b(c7783v0), C10212c.m40915b());
    }

    /* JADX INFO: renamed from: m */
    public final void m32072m(InterfaceC0298d interfaceC0298d) {
        if (this.f29512a == null) {
            C5555r1.m25300l("CaptureNode", "Postview image is closed due to request completed or aborted");
            interfaceC0298d.close();
        } else {
            C7781u0.a aVar = this.f29516e;
            Objects.requireNonNull(aVar);
            aVar.mo31966d().accept(C7781u0.b.m32038c(this.f29512a, interfaceC0298d));
        }
    }

    /* JADX INFO: renamed from: n */
    public void m32073n() {
        C9844z.m39373b();
        c cVar = this.f29517f;
        Objects.requireNonNull(cVar);
        C0300f c0300f = this.f29513b;
        Objects.requireNonNull(c0300f);
        m32074o(cVar, c0300f, this.f29514c, this.f29515d);
    }

    /* JADX INFO: renamed from: o */
    public final void m32074o(c cVar, final C0300f c0300f, final C0300f c0300f2, final C0300f c0300f3) {
        cVar.m32087l().mo35144d();
        cVar.m32087l().m35151k().mo39979a(new Runnable() { // from class: m0.s
            @Override // java.lang.Runnable
            public final void run() {
                c0300f.m1471j();
            }
        }, C10212c.m40918e());
        if (cVar.m32084g() != null) {
            cVar.m32084g().mo35144d();
            cVar.m32084g().m35151k().mo39979a(new Runnable() { // from class: m0.t
                @Override // java.lang.Runnable
                public final void run() {
                    C7786x.m32065f(c0300f3);
                }
            }, C10212c.m40918e());
        }
        if (cVar.mo31910e().size() <= 1 || cVar.m32086j() == null) {
            return;
        }
        cVar.m32086j().mo35144d();
        cVar.m32086j().m35151k().mo39979a(new Runnable() { // from class: m0.u
            @Override // java.lang.Runnable
            public final void run() {
                C7786x.m32063d(c0300f2);
            }
        }, C10212c.m40918e());
    }

    /* JADX INFO: renamed from: p */
    public void m32075p(InterfaceC7733b1.a aVar) {
        C9844z.m39373b();
        C7783v0 c7783v0 = this.f29512a;
        if (c7783v0 == null || c7783v0.m32043e() != aVar.mo31928b()) {
            return;
        }
        this.f29512a.m32052n(aVar.mo31927a());
    }

    /* JADX INFO: renamed from: q */
    public final void m32076q(InterfaceC8496j2 interfaceC8496j2) {
        interfaceC8496j2.mo1458f(new InterfaceC8496j2.a() { // from class: m0.v
            @Override // p297n0.InterfaceC8496j2.a
            /* JADX INFO: renamed from: a */
            public final void mo25052a(InterfaceC8496j2 interfaceC8496j3) {
                C7786x.m32060a(this.f29496a, interfaceC8496j3);
            }
        }, C10212c.m40918e());
    }

    /* JADX INFO: renamed from: r */
    public void m32077r(AbstractC0296b.a aVar) {
        C9844z.m39373b();
        C12778g.m48590j(this.f29513b != null, "The ImageReader is not initialized.");
        this.f29513b.m1472k(aVar);
    }

    /* JADX INFO: renamed from: s */
    public C7781u0.a m32078s(c cVar) {
        InterfaceC12772a<C7783v0> interfaceC12772a;
        InterfaceC8496j2 interfaceC8496j2;
        C0299e c0299e;
        InterfaceC8496j2 interfaceC8496j3;
        C12778g.m48590j(this.f29517f == null && this.f29513b == null, "CaptureNode does not support recreation yet.");
        this.f29517f = cVar;
        Size sizeMo31913k = cVar.mo31913k();
        int iMo31909d = cVar.mo31909d();
        boolean zMo31914m = cVar.mo31914m();
        AbstractC8549u aVar = new a();
        boolean z10 = cVar.mo31910e().size() > 1;
        AbstractC8549u abstractC8549uM35174b = null;
        if (zMo31914m || cVar.mo31908c() != null) {
            C7756j0 c7756j0 = new C7756j0(m32067h(cVar.mo31908c(), sizeMo31913k.getWidth(), sizeMo31913k.getHeight(), iMo31909d));
            this.f29518g = c7756j0;
            interfaceC12772a = new InterfaceC12772a() { // from class: m0.p
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    C7786x.m32061b(this.f29464a, (C7783v0) obj);
                }
            };
            interfaceC8496j2 = c7756j0;
            c0299e = null;
        } else {
            if (z10) {
                C0299e c0299e2 = new C0299e(sizeMo31913k.getWidth(), sizeMo31913k.getHeight(), Barcode.FORMAT_QR_CODE, 4);
                AbstractC8549u abstractC8549uM35174b2 = C8554v.m35174b(aVar, c0299e2.m1462m());
                c0299e = new C0299e(sizeMo31913k.getWidth(), sizeMo31913k.getHeight(), 32, 4);
                AbstractC8549u[] abstractC8549uArr = {aVar, c0299e.m1462m()};
                aVar = abstractC8549uM35174b2;
                abstractC8549uM35174b = C8554v.m35174b(abstractC8549uArr);
                interfaceC8496j3 = c0299e2;
            } else {
                C0299e c0299e3 = new C0299e(sizeMo31913k.getWidth(), sizeMo31913k.getHeight(), iMo31909d, 4);
                aVar = C8554v.m35174b(aVar, c0299e3.m1462m());
                interfaceC8496j3 = c0299e3;
                c0299e = null;
            }
            interfaceC12772a = new InterfaceC12772a() { // from class: m0.o
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    this.f29461a.m32071l((C7783v0) obj);
                }
            };
            interfaceC8496j2 = interfaceC8496j3;
        }
        cVar.m32088o(aVar);
        if (z10 && abstractC8549uM35174b != null) {
            cVar.m32090q(abstractC8549uM35174b);
        }
        Surface surface = interfaceC8496j2.getSurface();
        Objects.requireNonNull(surface);
        cVar.m32092s(surface);
        this.f29513b = new C0300f(interfaceC8496j2);
        m32076q(interfaceC8496j2);
        AbstractC7759k0 abstractC7759k0Mo31911f = cVar.mo31911f();
        if (abstractC7759k0Mo31911f != null) {
            InterfaceC8496j2 interfaceC8496j2M32067h = m32067h(cVar.mo31908c(), abstractC7759k0Mo31911f.mo31951c().getWidth(), abstractC7759k0Mo31911f.mo31951c().getHeight(), abstractC7759k0Mo31911f.mo31950b());
            interfaceC8496j2M32067h.mo1458f(new InterfaceC8496j2.a() { // from class: m0.q
                @Override // p297n0.InterfaceC8496j2.a
                /* JADX INFO: renamed from: a */
                public final void mo25052a(InterfaceC8496j2 interfaceC8496j4) {
                    C7786x.m32064e(this.f29467a, interfaceC8496j4);
                }
            }, C10212c.m40918e());
            this.f29515d = new C0300f(interfaceC8496j2M32067h);
            cVar.m32089p(interfaceC8496j2M32067h.getSurface(), abstractC7759k0Mo31911f.mo31951c(), abstractC7759k0Mo31911f.mo31950b());
        }
        if (z10 && c0299e != null) {
            cVar.m32091r(c0299e.getSurface());
            this.f29514c = new C0300f(c0299e);
            m32076q(c0299e);
        }
        cVar.mo31912h().m48516a(interfaceC12772a);
        cVar.mo31907b().m48516a(new InterfaceC12772a() { // from class: m0.r
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                this.f29470a.m32075p((InterfaceC7733b1.a) obj);
            }
        });
        C7781u0.a aVarM32037e = C7781u0.a.m32037e(cVar.mo31909d(), cVar.mo31910e());
        this.f29516e = aVarM32037e;
        return aVarM32037e;
    }
}

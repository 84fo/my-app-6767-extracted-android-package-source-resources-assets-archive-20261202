package p117f0;

import java.util.concurrent.Executor;
import p144g0.InterfaceC5533m;
import p297n0.InterfaceC8516n1;
import p404r0.C10577n;
import p577y.C12985a;
import p579y1.C13018c;
import p607z.C13618y;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: f0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4764g {

    /* JADX INFO: renamed from: c */
    public final C13618y f19104c;

    /* JADX INFO: renamed from: d */
    public final Executor f19105d;

    /* JADX INFO: renamed from: g */
    public C13018c.a<Void> f19108g;

    /* JADX INFO: renamed from: a */
    public boolean f19102a = false;

    /* JADX INFO: renamed from: b */
    public boolean f19103b = false;

    /* JADX INFO: renamed from: e */
    public final Object f19106e = new Object();

    /* JADX INFO: renamed from: f */
    public C12985a.a f19107f = new C12985a.a();

    public C4764g(C13618y c13618y, Executor executor) {
        this.f19104c = c13618y;
        this.f19105d = executor;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m22589a(final C4764g c4764g, final C13018c.a aVar) {
        c4764g.f19105d.execute(new Runnable() { // from class: f0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f19100a.m22605q(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m22590b(final C4764g c4764g, final C13018c.a aVar) {
        c4764g.f19105d.execute(new Runnable() { // from class: f0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f19097a.m22605q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: renamed from: g */
    public InterfaceFutureC10017x<Void> m22595g(C4769l c4769l) {
        m22596h(c4769l);
        return C10577n.m41848s(C13018c.m49677a(new C13018c.c() { // from class: f0.a
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4764g.m22589a(this.f19093a, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    public final void m22596h(C4769l c4769l) {
        synchronized (this.f19106e) {
            this.f19107f.m49585c(c4769l);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m22597i(C12985a.a aVar) {
        synchronized (this.f19106e) {
            aVar.m49586d(this.f19107f.mo6136a(), InterfaceC8516n1.c.ALWAYS_OVERRIDE);
        }
    }

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<Void> m22598j() {
        m22599k();
        return C10577n.m41848s(C13018c.m49677a(new C13018c.c() { // from class: f0.c
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4764g.m22590b(this.f19096a, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: k */
    public final void m22599k() {
        synchronized (this.f19106e) {
            this.f19107f = new C12985a.a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22600l() {
        C13018c.a<Void> aVar = this.f19108g;
        if (aVar != null) {
            aVar.m49680c(null);
            this.f19108g = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m22601m(Exception exc) {
        C13018c.a<Void> aVar = this.f19108g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.m49683f(exc);
            this.f19108g = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public C12985a m22602n() {
        C12985a c12985aM49584b;
        synchronized (this.f19106e) {
            c12985aM49584b = this.f19107f.m49584b();
        }
        return c12985aM49584b;
    }

    /* JADX INFO: renamed from: o */
    public void m22603o(final boolean z10) {
        this.f19105d.execute(new Runnable() { // from class: f0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f19094a.m22604p(z10);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public final void m22604p(boolean z10) {
        if (this.f19102a == z10) {
            return;
        }
        this.f19102a = z10;
        if (!z10) {
            m22601m(new InterfaceC5533m.a("The camera control has became inactive."));
        } else if (this.f19103b) {
            m22606r();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m22605q(C13018c.a<Void> aVar) {
        this.f19103b = true;
        m22601m(new InterfaceC5533m.a("Camera2CameraControl was updated with new options."));
        this.f19108g = aVar;
        if (this.f19102a) {
            m22606r();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m22606r() {
        this.f19104c.m51806r0().mo39979a(new Runnable() { // from class: f0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f19099a.m22600l();
            }
        }, this.f19105d);
        this.f19103b = false;
    }
}

package p282m0;

import android.graphics.Bitmap;
import androidx.camera.core.InterfaceC0298d;
import java.util.Objects;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p353p0.C9844z;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m0.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C7789y0 implements InterfaceC7730a1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC7763l1 f29530a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7763l1.a f29531b;

    /* JADX INFO: renamed from: e */
    public C13018c.a<Void> f29534e;

    /* JADX INFO: renamed from: f */
    public C13018c.a<Void> f29535f;

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC10017x<Void> f29538i;

    /* JADX INFO: renamed from: g */
    public boolean f29536g = false;

    /* JADX INFO: renamed from: h */
    public boolean f29537h = false;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC10017x<Void> f29532c = C13018c.m49677a(new C13018c.c() { // from class: m0.w0
        @Override // p579y1.C13018c.c
        /* JADX INFO: renamed from: a */
        public final Object mo18588a(C13018c.a aVar) {
            return C7789y0.m32097j(this.f29511a, aVar);
        }
    });

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC10017x<Void> f29533d = C13018c.m49677a(new C13018c.c() { // from class: m0.x0
        @Override // p579y1.C13018c.c
        /* JADX INFO: renamed from: a */
        public final Object mo18588a(C13018c.a aVar) {
            return C7789y0.m32098k(this.f29528a, aVar);
        }
    });

    public C7789y0(AbstractC7763l1 abstractC7763l1, AbstractC7763l1.a aVar) {
        this.f29530a = abstractC7763l1;
        this.f29531b = aVar;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m32097j(C7789y0 c7789y0, C13018c.a aVar) {
        c7789y0.f29534e = aVar;
        return "CaptureCompleteFuture";
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m32098k(C7789y0 c7789y0, C13018c.a aVar) {
        c7789y0.f29535f = aVar;
        return "RequestCompleteFuture";
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: a */
    public void mo31898a(int i10) {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        this.f29530a.m32011w(i10);
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: b */
    public void mo31899b(Bitmap bitmap) {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        this.f29530a.m32013y(bitmap);
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: c */
    public void mo31900c() {
        C9844z.m39373b();
        if (this.f29536g || this.f29537h) {
            return;
        }
        this.f29537h = true;
        this.f29530a.mo31974j();
        C5507f1.g gVarMo31976l = this.f29530a.mo31976l();
        if (gVarMo31976l != null) {
            gVarMo31976l.m25156c();
        }
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: d */
    public void mo31901d(C5507f1.i iVar) {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        m32102o();
        m32105r();
        this.f29530a.m32006A(iVar);
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: e */
    public void mo31902e(C5515h1 c5515h1) {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        m32102o();
        m32105r();
        m32106s(c5515h1);
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: f */
    public void mo31903f(C5515h1 c5515h1) {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        boolean zM32007f = this.f29530a.m32007f();
        if (!zM32007f) {
            m32106s(c5515h1);
        }
        m32105r();
        this.f29534e.m49683f(c5515h1);
        if (zM32007f) {
            this.f29531b.mo31957f(this.f29530a);
        }
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: g */
    public void mo31904g(InterfaceC0298d interfaceC0298d) {
        C9844z.m39373b();
        if (this.f29536g) {
            interfaceC0298d.close();
            return;
        }
        m32102o();
        m32105r();
        this.f29530a.m32014z(interfaceC0298d);
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: h */
    public boolean mo31905h() {
        return this.f29536g;
    }

    @Override // p282m0.InterfaceC7730a1
    /* JADX INFO: renamed from: i */
    public void mo31906i() {
        C9844z.m39373b();
        if (this.f29536g) {
            return;
        }
        if (!this.f29537h) {
            mo31900c();
        }
        this.f29534e.m49680c(null);
    }

    /* JADX INFO: renamed from: l */
    public final void m32099l(C5515h1 c5515h1) {
        C9844z.m39373b();
        this.f29536g = true;
        InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.f29538i;
        Objects.requireNonNull(interfaceFutureC10017x);
        interfaceFutureC10017x.cancel(true);
        this.f29534e.m49683f(c5515h1);
        this.f29535f.m49680c(null);
    }

    /* JADX INFO: renamed from: m */
    public void m32100m(C5515h1 c5515h1) {
        C9844z.m39373b();
        if (this.f29533d.isDone()) {
            return;
        }
        m32099l(c5515h1);
        m32106s(c5515h1);
    }

    /* JADX INFO: renamed from: n */
    public void m32101n() {
        C9844z.m39373b();
        if (this.f29533d.isDone()) {
            return;
        }
        m32099l(new C5515h1(3, "The request is aborted silently and retried.", null));
        this.f29531b.mo31957f(this.f29530a);
    }

    /* JADX INFO: renamed from: o */
    public final void m32102o() {
        C12778g.m48590j(this.f29532c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* JADX INFO: renamed from: p */
    public InterfaceFutureC10017x<Void> m32103p() {
        C9844z.m39373b();
        return this.f29532c;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceFutureC10017x<Void> m32104q() {
        C9844z.m39373b();
        return this.f29533d;
    }

    /* JADX INFO: renamed from: r */
    public final void m32105r() {
        if (!this.f29530a.mo31982t() || this.f29530a.m32009s()) {
            if (!this.f29530a.mo31982t()) {
                C12778g.m48590j(!this.f29533d.isDone(), "The callback can only complete once.");
            }
            this.f29535f.m49680c(null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m32106s(C5515h1 c5515h1) {
        C9844z.m39373b();
        this.f29530a.m32012x(c5515h1);
    }

    /* JADX INFO: renamed from: t */
    public void m32107t(InterfaceFutureC10017x<Void> interfaceFutureC10017x) {
        C9844z.m39373b();
        C12778g.m48590j(this.f29538i == null, "CaptureRequestFuture can only be set once.");
        this.f29538i = interfaceFutureC10017x;
    }
}

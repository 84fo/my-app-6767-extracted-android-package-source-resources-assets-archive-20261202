package p144g0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.InterfaceC8525p0;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: g0.v2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5572v2 {

    /* JADX INFO: renamed from: q */
    public static final Range<Integer> f21770q = AbstractC8548t3.f32666a;

    /* JADX INFO: renamed from: a */
    public final Object f21771a = new Object();

    /* JADX INFO: renamed from: b */
    public final Size f21772b;

    /* JADX INFO: renamed from: c */
    public final C5526k0 f21773c;

    /* JADX INFO: renamed from: d */
    public final Range<Integer> f21774d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8525p0 f21775e;

    /* JADX INFO: renamed from: f */
    public final boolean f21776f;

    /* JADX INFO: renamed from: g */
    public final int f21777g;

    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC10017x<Surface> f21778h;

    /* JADX INFO: renamed from: i */
    public final C13018c.a<Surface> f21779i;

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC10017x<Void> f21780j;

    /* JADX INFO: renamed from: k */
    public final C13018c.a<Void> f21781k;

    /* JADX INFO: renamed from: l */
    public final C13018c.a<Void> f21782l;

    /* JADX INFO: renamed from: m */
    public final AbstractC8551u1 f21783m;

    /* JADX INFO: renamed from: n */
    public h f21784n;

    /* JADX INFO: renamed from: o */
    public i f21785o;

    /* JADX INFO: renamed from: p */
    public Executor f21786p;

    /* JADX INFO: renamed from: g0.v2$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f21787a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceFutureC10017x f21788b;

        public a(C13018c.a aVar, InterfaceFutureC10017x interfaceFutureC10017x) {
            this.f21787a = aVar;
            this.f21788b = interfaceFutureC10017x;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C12778g.m48589i(this.f21787a.m49680c(null));
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (th2 instanceof f) {
                C12778g.m48589i(this.f21788b.cancel(false));
            } else {
                C12778g.m48589i(this.f21787a.m49680c(null));
            }
        }
    }

    /* JADX INFO: renamed from: g0.v2$b */
    public class b extends AbstractC8551u1 {
        public b(Size size, int i10) {
            super(size, i10);
        }

        @Override // p297n0.AbstractC8551u1
        /* JADX INFO: renamed from: o */
        public InterfaceFutureC10017x<Surface> mo25394o() {
            return C5572v2.this.f21778h;
        }
    }

    /* JADX INFO: renamed from: g0.v2$c */
    public class c implements InterfaceC10566c<Surface> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC10017x f21791a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13018c.a f21792b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f21793c;

        public c(InterfaceFutureC10017x interfaceFutureC10017x, C13018c.a aVar, String str) {
            this.f21791a = interfaceFutureC10017x;
            this.f21792b = aVar;
            this.f21793c = str;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            C10577n.m41849t(this.f21791a, this.f21792b);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                this.f21792b.m49680c(null);
                return;
            }
            C12778g.m48589i(this.f21792b.m49683f(new f(this.f21793c + " cancelled.", th2)));
        }
    }

    /* JADX INFO: renamed from: g0.v2$d */
    public class d implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12772a f21795a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Surface f21796b;

        public d(InterfaceC12772a interfaceC12772a, Surface surface) {
            this.f21795a = interfaceC12772a;
            this.f21796b = surface;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f21795a.accept(g.m25398c(0, this.f21796b));
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C12778g.m48590j(th2 instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f21795a.accept(g.m25398c(1, this.f21796b));
        }
    }

    /* JADX INFO: renamed from: g0.v2$e */
    public class e implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f21798a;

        public e(Runnable runnable) {
            this.f21798a = runnable;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f21798a.run();
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: g0.v2$f */
    public static final class f extends RuntimeException {
        public f(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* JADX INFO: renamed from: g0.v2$g */
    public static abstract class g {
        /* JADX INFO: renamed from: c */
        public static g m25398c(int i10, Surface surface) {
            return new C5521j(i10, surface);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo25227a();

        /* JADX INFO: renamed from: b */
        public abstract Surface mo25228b();
    }

    /* JADX INFO: renamed from: g0.v2$h */
    public static abstract class h {
        /* JADX INFO: renamed from: g */
        public static h m25399g(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new C5525k(rect, i10, i11, z10, matrix, z11);
        }

        /* JADX INFO: renamed from: a */
        public abstract Rect mo25237a();

        /* JADX INFO: renamed from: b */
        public abstract int mo25238b();

        /* JADX INFO: renamed from: c */
        public abstract Matrix mo25239c();

        /* JADX INFO: renamed from: d */
        public abstract int mo25240d();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo25241e();

        /* JADX INFO: renamed from: f */
        public abstract boolean mo25242f();
    }

    /* JADX INFO: renamed from: g0.v2$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo22742a(h hVar);
    }

    public C5572v2(Size size, InterfaceC8525p0 interfaceC8525p0, boolean z10, C5526k0 c5526k0, int i10, Range<Integer> range, Runnable runnable) {
        this.f21772b = size;
        this.f21775e = interfaceC8525p0;
        this.f21776f = z10;
        C12778g.m48582b(c5526k0.m25247e(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.f21773c = c5526k0;
        this.f21777g = i10;
        this.f21774d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        InterfaceFutureC10017x interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: g0.m2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C5572v2.m25367a(atomicReference, str, aVar);
            }
        });
        C13018c.a<Void> aVar = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
        this.f21782l = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a2 = C13018c.m49677a(new C13018c.c() { // from class: g0.n2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar2) {
                return C5572v2.m25376j(atomicReference2, str, aVar2);
            }
        });
        this.f21780j = interfaceFutureC10017xM49677a2;
        C10577n.m41839j(interfaceFutureC10017xM49677a2, new a(aVar, interfaceFutureC10017xM49677a), C10212c.m40915b());
        C13018c.a aVar2 = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        InterfaceFutureC10017x<Surface> interfaceFutureC10017xM49677a3 = C13018c.m49677a(new C13018c.c() { // from class: g0.o2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar3) {
                return C5572v2.m25369c(atomicReference3, str, aVar3);
            }
        });
        this.f21778h = interfaceFutureC10017xM49677a3;
        this.f21779i = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f21783m = bVar;
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM35151k = bVar.m35151k();
        C10577n.m41839j(interfaceFutureC10017xM49677a3, new c(interfaceFutureC10017xM35151k, aVar2, str), C10212c.m40915b());
        interfaceFutureC10017xM35151k.mo39979a(new Runnable() { // from class: g0.p2
            @Override // java.lang.Runnable
            public final void run() {
                this.f21706a.f21778h.cancel(true);
            }
        }, C10212c.m40915b());
        this.f21781k = m25385s(C10212c.m40915b(), runnable);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m25367a(AtomicReference atomicReference, String str, C13018c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m25369c(AtomicReference atomicReference, String str, C13018c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m25373g(C5572v2 c5572v2, AtomicReference atomicReference, C13018c.a aVar) {
        c5572v2.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + c5572v2.hashCode() + ")";
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m25376j(AtomicReference atomicReference, String str, C13018c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    @SuppressLint({"PairedRegistration"})
    /* JADX INFO: renamed from: k */
    public void m25377k(Executor executor, Runnable runnable) {
        this.f21782l.m49678a(runnable, executor);
    }

    /* JADX INFO: renamed from: l */
    public void m25378l() {
        synchronized (this.f21771a) {
            this.f21785o = null;
            this.f21786p = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC8525p0 m25379m() {
        return this.f21775e;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC8551u1 m25380n() {
        return this.f21783m;
    }

    /* JADX INFO: renamed from: o */
    public C5526k0 m25381o() {
        return this.f21773c;
    }

    /* JADX INFO: renamed from: p */
    public Range<Integer> m25382p() {
        return this.f21774d;
    }

    /* JADX INFO: renamed from: q */
    public Size m25383q() {
        return this.f21772b;
    }

    /* JADX INFO: renamed from: r */
    public int m25384r() {
        return this.f21777g;
    }

    /* JADX INFO: renamed from: s */
    public final C13018c.a<Void> m25385s(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        C10577n.m41839j(C13018c.m49677a(new C13018c.c() { // from class: g0.r2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C5572v2.m25373g(this.f21720a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
    }

    /* JADX INFO: renamed from: t */
    public boolean m25386t() {
        m25392z();
        return this.f21781k.m49680c(null);
    }

    /* JADX INFO: renamed from: u */
    public boolean m25387u() {
        return this.f21776f;
    }

    /* JADX INFO: renamed from: v */
    public boolean m25388v() {
        return this.f21778h.isDone();
    }

    /* JADX INFO: renamed from: w */
    public void m25389w(final Surface surface, Executor executor, final InterfaceC12772a<g> interfaceC12772a) {
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: g0.s2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC12772a.accept(C5572v2.g.m25398c(2, surface));
                }
            });
            return;
        }
        if (this.f21779i.m49680c(surface) || this.f21778h.isCancelled()) {
            C10577n.m41839j(this.f21780j, new d(interfaceC12772a, surface), executor);
            return;
        }
        C12778g.m48589i(this.f21778h.isDone());
        try {
            this.f21778h.get();
            executor.execute(new Runnable() { // from class: g0.t2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC12772a.accept(C5572v2.g.m25398c(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: g0.u2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC12772a.accept(C5572v2.g.m25398c(4, surface));
                }
            });
        }
    }

    /* JADX INFO: renamed from: x */
    public void m25390x(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f21771a) {
            this.f21785o = iVar;
            this.f21786p = executor;
            hVar = this.f21784n;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: g0.q2
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.mo22742a(hVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public void m25391y(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f21771a) {
            this.f21784n = hVar;
            iVar = this.f21785o;
            executor = this.f21786p;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: g0.l2
            @Override // java.lang.Runnable
            public final void run() {
                iVar.mo22742a(hVar);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public boolean m25392z() {
        return this.f21779i.m49683f(new AbstractC8551u1.b("Surface request will not complete."));
    }
}

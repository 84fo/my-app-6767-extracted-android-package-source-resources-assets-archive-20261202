package p118f1;

import android.view.Surface;
import java.util.Objects;
import java.util.concurrent.Executor;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p283m1.AbstractC7839p1;
import p283m1.C7824k1;
import p283m1.InterfaceC7825l;
import p283m1.InterfaceC7834o;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: f1.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4850z1 {

    /* JADX INFO: renamed from: a */
    public final Executor f19481a;

    /* JADX INFO: renamed from: b */
    public final Executor f19482b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7834o f19483c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7825l f19484d = null;

    /* JADX INFO: renamed from: e */
    public Surface f19485e = null;

    /* JADX INFO: renamed from: f */
    public C5572v2 f19486f = null;

    /* JADX INFO: renamed from: g */
    public Executor f19487g = null;

    /* JADX INFO: renamed from: h */
    public InterfaceC7825l.c.a f19488h = null;

    /* JADX INFO: renamed from: i */
    public b f19489i = b.NOT_INITIALIZED;

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<Void> f19490j = C10577n.m41843n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* JADX INFO: renamed from: k */
    public C13018c.a<Void> f19491k = null;

    /* JADX INFO: renamed from: l */
    public InterfaceFutureC10017x<InterfaceC7825l> f19492l = C10577n.m41843n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* JADX INFO: renamed from: m */
    public C13018c.a<InterfaceC7825l> f19493m = null;

    /* JADX INFO: renamed from: f1.z1$a */
    public class a implements InterfaceC10566c<InterfaceC7825l> {
        public a() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC7825l interfaceC7825l) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C5555r1.m25301m("VideoEncoderSession", "VideoEncoder configuration failed.", th2);
            C4850z1.this.m23021r();
        }
    }

    /* JADX INFO: renamed from: f1.z1$b */
    public enum b {
        NOT_INITIALIZED,
        INITIALIZING,
        PENDING_RELEASE,
        READY,
        RELEASED
    }

    public C4850z1(InterfaceC7834o interfaceC7834o, Executor executor, Executor executor2) {
        this.f19481a = executor2;
        this.f19482b = executor;
        this.f19483c = interfaceC7834o;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m23006c(C4850z1 c4850z1, C13018c.a aVar) {
        c4850z1.f19491k = aVar;
        return "ReleasedFuture " + c4850z1;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m23008e(C4850z1 c4850z1, C13018c.a aVar) {
        c4850z1.f19493m = aVar;
        return "ReadyToReleaseFuture " + c4850z1;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m23009f(C4850z1 c4850z1, C5572v2 c5572v2, AbstractC7839p1 abstractC7839p1, C13018c.a aVar) {
        c4850z1.m23013j(c5572v2, abstractC7839p1, aVar);
        return "ConfigureVideoEncoderFuture " + c4850z1;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m23010g(final C4850z1 c4850z1, C13018c.a aVar, C5572v2 c5572v2, final Surface surface) {
        Executor executor;
        int iOrdinal = c4850z1.f19489i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (c5572v2.m25388v()) {
                    C5555r1.m25289a("VideoEncoderSession", "Not provide surface, " + Objects.toString(c5572v2, "EMPTY") + " is already serviced.");
                    aVar.m49680c(null);
                    c4850z1.m23011h();
                    return;
                }
                c4850z1.f19485e = surface;
                C5555r1.m25289a("VideoEncoderSession", "provide surface: " + surface);
                c5572v2.m25389w(surface, c4850z1.f19482b, new InterfaceC12772a() { // from class: f1.s1
                    @Override // p549x2.InterfaceC12772a
                    public final void accept(Object obj) {
                        this.f19436a.m23018o((C5572v2.g) obj);
                    }
                });
                c4850z1.f19489i = b.READY;
                aVar.m49680c(c4850z1.f19484d);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    if (c4850z1.f19488h != null && (executor = c4850z1.f19487g) != null) {
                        executor.execute(new Runnable() { // from class: f1.t1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f19439a.f19488h.mo22719a(surface);
                            }
                        });
                    }
                    C5555r1.m25300l("VideoEncoderSession", "Surface is updated in READY state: " + surface);
                    return;
                }
                if (iOrdinal != 4) {
                    throw new IllegalStateException("State " + c4850z1.f19489i + " is not handled");
                }
            }
        }
        C5555r1.m25289a("VideoEncoderSession", "Not provide surface in " + c4850z1.f19489i);
        aVar.m49680c(null);
    }

    /* JADX INFO: renamed from: h */
    public final void m23011h() {
        int iOrdinal = this.f19489i.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            m23021r();
            return;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            C5555r1.m25289a("VideoEncoderSession", "closeInternal in " + this.f19489i + " state");
            this.f19489i = b.PENDING_RELEASE;
            return;
        }
        if (iOrdinal == 4) {
            C5555r1.m25289a("VideoEncoderSession", "closeInternal in RELEASED state, No-op");
            return;
        }
        throw new IllegalStateException("State " + this.f19489i + " is not handled");
    }

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC10017x<InterfaceC7825l> m23012i(final C5572v2 c5572v2, final AbstractC7839p1 abstractC7839p1) {
        if (this.f19489i.ordinal() != 0) {
            return C10577n.m41843n(new IllegalStateException("configure() shouldn't be called in " + this.f19489i));
        }
        this.f19489i = b.INITIALIZING;
        this.f19486f = c5572v2;
        C5555r1.m25289a("VideoEncoderSession", "Create VideoEncoderSession: " + this);
        this.f19490j = C13018c.m49677a(new C13018c.c() { // from class: f1.v1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4850z1.m23006c(this.f19447a, aVar);
            }
        });
        this.f19492l = C13018c.m49677a(new C13018c.c() { // from class: f1.w1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4850z1.m23008e(this.f19458a, aVar);
            }
        });
        InterfaceFutureC10017x interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: f1.x1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4850z1.m23009f(this.f19469a, c5572v2, abstractC7839p1, aVar);
            }
        });
        C10577n.m41839j(interfaceFutureC10017xM49677a, new a(), this.f19482b);
        return C10577n.m41848s(interfaceFutureC10017xM49677a);
    }

    /* JADX INFO: renamed from: j */
    public final void m23013j(final C5572v2 c5572v2, AbstractC7839p1 abstractC7839p1, final C13018c.a<InterfaceC7825l> aVar) {
        try {
            InterfaceC7825l interfaceC7825lMo22726a = this.f19483c.mo22726a(this.f19481a, abstractC7839p1, c5572v2.m25384r());
            this.f19484d = interfaceC7825lMo22726a;
            InterfaceC7825l.b bVarMo32225b = interfaceC7825lMo22726a.mo32225b();
            if (bVarMo32225b instanceof InterfaceC7825l.c) {
                ((InterfaceC7825l.c) bVarMo32225b).mo32278a(this.f19482b, new InterfaceC7825l.c.a() { // from class: f1.y1
                    @Override // p283m1.InterfaceC7825l.c.a
                    /* JADX INFO: renamed from: a */
                    public final void mo22719a(Surface surface) {
                        C4850z1.m23010g(this.f19475a, aVar, c5572v2, surface);
                    }
                });
            } else {
                aVar.m49683f(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (C7824k1 e10) {
            C5555r1.m25292d("VideoEncoderSession", "Unable to initialize video encoder.", e10);
            aVar.m49683f(e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public Surface m23014k() {
        if (this.f19489i != b.READY) {
            return null;
        }
        return this.f19485e;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceFutureC10017x<InterfaceC7825l> m23015l() {
        return C10577n.m41848s(this.f19492l);
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC7825l m23016m() {
        return this.f19484d;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[RETURN] */
    /* JADX INFO: renamed from: n */
    public boolean m23017n(C5572v2 c5572v2) {
        int iOrdinal = this.f19489i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (this.f19486f == c5572v2) {
                    return true;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new IllegalStateException("State " + this.f19489i + " is not handled");
                    }
                } else if (this.f19486f == c5572v2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m23018o(C5572v2.g gVar) {
        C5555r1.m25289a("VideoEncoderSession", "Surface can be closed: " + gVar.mo25228b().hashCode());
        Surface surfaceMo25228b = gVar.mo25228b();
        if (surfaceMo25228b != this.f19485e) {
            surfaceMo25228b.release();
            return;
        }
        this.f19485e = null;
        this.f19493m.m49680c(this.f19484d);
        m23011h();
    }

    /* JADX INFO: renamed from: p */
    public void m23019p(Executor executor, InterfaceC7825l.c.a aVar) {
        this.f19487g = executor;
        this.f19488h = aVar;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceFutureC10017x<Void> m23020q() {
        m23011h();
        return C10577n.m41848s(this.f19490j);
    }

    /* JADX INFO: renamed from: r */
    public void m23021r() {
        int iOrdinal = this.f19489i.ordinal();
        if (iOrdinal == 0) {
            this.f19489i = b.RELEASED;
            return;
        }
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new IllegalStateException("State " + this.f19489i + " is not handled");
            }
            C5555r1.m25289a("VideoEncoderSession", "terminateNow in " + this.f19489i + ", No-op");
            return;
        }
        this.f19489i = b.RELEASED;
        this.f19493m.m49680c(this.f19484d);
        this.f19486f = null;
        if (this.f19484d == null) {
            C5555r1.m25300l("VideoEncoderSession", "There's no VideoEncoder to release! Finish release completer.");
            this.f19491k.m49680c(null);
            return;
        }
        C5555r1.m25289a("VideoEncoderSession", "VideoEncoder is releasing: " + this.f19484d);
        this.f19484d.mo32223a();
        this.f19484d.mo32233f().mo39979a(new Runnable() { // from class: f1.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f19445a.f19491k.m49680c(null);
            }
        }, this.f19482b);
        this.f19484d = null;
    }

    public String toString() {
        return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString(this.f19486f, "SURFACE_REQUEST_NOT_CONFIGURED");
    }
}

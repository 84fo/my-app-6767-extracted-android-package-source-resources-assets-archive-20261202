package p297n0;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
import p144g0.C5555r1;
import p372q0.C10212c;
import p404r0.C10577n;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.u1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8551u1 {

    /* JADX INFO: renamed from: k */
    public static final Size f32669k = new Size(0, 0);

    /* JADX INFO: renamed from: l */
    public static final boolean f32670l = C5555r1.m25294f("DeferrableSurface");

    /* JADX INFO: renamed from: m */
    public static final AtomicInteger f32671m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n */
    public static final AtomicInteger f32672n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public final Object f32673a;

    /* JADX INFO: renamed from: b */
    public int f32674b;

    /* JADX INFO: renamed from: c */
    public boolean f32675c;

    /* JADX INFO: renamed from: d */
    public C13018c.a<Void> f32676d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC10017x<Void> f32677e;

    /* JADX INFO: renamed from: f */
    public C13018c.a<Void> f32678f;

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC10017x<Void> f32679g;

    /* JADX INFO: renamed from: h */
    public final Size f32680h;

    /* JADX INFO: renamed from: i */
    public final int f32681i;

    /* JADX INFO: renamed from: j */
    public Class<?> f32682j;

    /* JADX INFO: renamed from: n0.u1$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public AbstractC8551u1 f32683a;

        public a(String str, AbstractC8551u1 abstractC8551u1) {
            super(str);
            this.f32683a = abstractC8551u1;
        }

        /* JADX INFO: renamed from: a */
        public AbstractC8551u1 m35156a() {
            return this.f32683a;
        }
    }

    /* JADX INFO: renamed from: n0.u1$b */
    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public AbstractC8551u1() {
        this(f32669k, 0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m35141a(AbstractC8551u1 abstractC8551u1, C13018c.a aVar) {
        synchronized (abstractC8551u1.f32673a) {
            abstractC8551u1.f32676d = aVar;
        }
        return "DeferrableSurface-termination(" + abstractC8551u1 + ")";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m35142b(AbstractC8551u1 abstractC8551u1, C13018c.a aVar) {
        synchronized (abstractC8551u1.f32673a) {
            abstractC8551u1.f32678f = aVar;
        }
        return "DeferrableSurface-close(" + abstractC8551u1 + ")";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m35143c(AbstractC8551u1 abstractC8551u1, String str) {
        abstractC8551u1.getClass();
        try {
            abstractC8551u1.f32677e.get();
            abstractC8551u1.m35154n("Surface terminated", f32672n.decrementAndGet(), f32671m.get());
        } catch (Exception e10) {
            C5555r1.m25291c("DeferrableSurface", "Unexpected surface termination for " + abstractC8551u1 + "\nStack Trace:\n" + str);
            synchronized (abstractC8551u1.f32673a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", abstractC8551u1, Boolean.valueOf(abstractC8551u1.f32675c), Integer.valueOf(abstractC8551u1.f32674b)), e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo35144d() {
        C13018c.a<Void> aVar;
        synchronized (this.f32673a) {
            try {
                if (this.f32675c) {
                    aVar = null;
                } else {
                    this.f32675c = true;
                    this.f32678f.m49680c(null);
                    if (this.f32674b == 0) {
                        aVar = this.f32676d;
                        this.f32676d = null;
                    } else {
                        aVar = null;
                    }
                    if (C5555r1.m25294f("DeferrableSurface")) {
                        C5555r1.m25289a("DeferrableSurface", "surface closed,  useCount=" + this.f32674b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.m49680c(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35145e() {
        C13018c.a<Void> aVar;
        synchronized (this.f32673a) {
            try {
                int i10 = this.f32674b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f32674b = i11;
                if (i11 == 0 && this.f32675c) {
                    aVar = this.f32676d;
                    this.f32676d = null;
                } else {
                    aVar = null;
                }
                if (C5555r1.m25294f("DeferrableSurface")) {
                    C5555r1.m25289a("DeferrableSurface", "use count-1,  useCount=" + this.f32674b + " closed=" + this.f32675c + " " + this);
                    if (this.f32674b == 0) {
                        m35154n("Surface no longer in use", f32672n.get(), f32671m.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.m49680c(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<Void> m35146f() {
        return C10577n.m41848s(this.f32679g);
    }

    /* JADX INFO: renamed from: g */
    public Class<?> m35147g() {
        return this.f32682j;
    }

    /* JADX INFO: renamed from: h */
    public Size m35148h() {
        return this.f32680h;
    }

    /* JADX INFO: renamed from: i */
    public int m35149i() {
        return this.f32681i;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC10017x<Surface> m35150j() {
        synchronized (this.f32673a) {
            try {
                if (this.f32675c) {
                    return C10577n.m41843n(new a("DeferrableSurface already closed.", this));
                }
                return mo25394o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public InterfaceFutureC10017x<Void> m35151k() {
        return C10577n.m41848s(this.f32677e);
    }

    /* JADX INFO: renamed from: l */
    public void m35152l() {
        synchronized (this.f32673a) {
            try {
                int i10 = this.f32674b;
                if (i10 == 0 && this.f32675c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.f32674b = i10 + 1;
                if (C5555r1.m25294f("DeferrableSurface")) {
                    if (this.f32674b == 1) {
                        m35154n("New surface in use", f32672n.get(), f32671m.incrementAndGet());
                    }
                    C5555r1.m25289a("DeferrableSurface", "use count+1, useCount=" + this.f32674b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m35153m() {
        boolean z10;
        synchronized (this.f32673a) {
            z10 = this.f32675c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m35154n(String str, int i10, int i11) {
        if (!f32670l && C5555r1.m25294f("DeferrableSurface")) {
            C5555r1.m25289a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        C5555r1.m25289a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    /* JADX INFO: renamed from: o */
    public abstract InterfaceFutureC10017x<Surface> mo25394o();

    /* JADX INFO: renamed from: p */
    public void m35155p(Class<?> cls) {
        this.f32682j = cls;
    }

    public AbstractC8551u1(Size size, int i10) {
        this.f32673a = new Object();
        this.f32674b = 0;
        this.f32675c = false;
        this.f32680h = size;
        this.f32681i = i10;
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: n0.r1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return AbstractC8551u1.m35141a(this.f32616a, aVar);
            }
        });
        this.f32677e = interfaceFutureC10017xM49677a;
        this.f32679g = C13018c.m49677a(new C13018c.c() { // from class: n0.s1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return AbstractC8551u1.m35142b(this.f32636a, aVar);
            }
        });
        if (C5555r1.m25294f("DeferrableSurface")) {
            m35154n("Surface created", f32672n.incrementAndGet(), f32671m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            interfaceFutureC10017xM49677a.mo39979a(new Runnable() { // from class: n0.t1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC8551u1.m35143c(this.f32663a, stackTraceString);
                }
            }, C10212c.m40915b());
        }
    }
}

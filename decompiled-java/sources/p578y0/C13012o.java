package p578y0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5518i0;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5524j2;
import p369pu.InterfaceC10125n;
import p372q0.C10212c;
import p547x0.InterfaceC12721c0;
import p547x0.InterfaceC12751r0;
import p547x0.RunnableC12742n;
import p547x0.RunnableC12746p;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import p608z0.C13635d;

/* JADX INFO: renamed from: y0.o */
/* JADX INFO: loaded from: classes.dex */
public class C13012o implements InterfaceC12751r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a */
    public final C13000c f47661a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f47662b;

    /* JADX INFO: renamed from: c */
    public final Executor f47663c;

    /* JADX INFO: renamed from: d */
    public final Handler f47664d;

    /* JADX INFO: renamed from: e */
    public int f47665e;

    /* JADX INFO: renamed from: f */
    public boolean f47666f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f47667g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC5524j2, Surface> f47668h;

    /* JADX INFO: renamed from: i */
    public SurfaceTexture f47669i;

    /* JADX INFO: renamed from: j */
    public SurfaceTexture f47670j;

    /* JADX INFO: renamed from: y0.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static InterfaceC10125n<C5526k0, C5518i0, C5518i0, InterfaceC12751r0> f47671a = new InterfaceC10125n() { // from class: y0.n
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new C13012o((C5526k0) obj, (C5518i0) obj2, (C5518i0) obj3);
            }
        };

        /* JADX INFO: renamed from: a */
        public static InterfaceC12751r0 m49641a(C5526k0 c5526k0, C5518i0 c5518i0, C5518i0 c5518i1) {
            return f47671a.invoke(c5526k0, c5518i0, c5518i1);
        }
    }

    public C13012o(C5526k0 c5526k0, C5518i0 c5518i0, C5518i0 c5518i1) {
        this(c5526k0, Collections.EMPTY_MAP, c5518i0, c5518i1);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m49628e(C13012o c13012o, Runnable runnable, Runnable runnable2) {
        if (c13012o.f47666f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m49629f() {
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m49630g(C13012o c13012o, SurfaceTexture surfaceTexture, Surface surface, C5572v2.g gVar) {
        c13012o.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c13012o.f47665e--;
        c13012o.m49637n();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m49631h(C13012o c13012o) {
        c13012o.f47666f = true;
        c13012o.m49637n();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m49632i(C13012o c13012o, InterfaceC5524j2 interfaceC5524j2, InterfaceC5524j2.b bVar) {
        c13012o.getClass();
        interfaceC5524j2.close();
        Surface surfaceRemove = c13012o.f47668h.remove(interfaceC5524j2);
        if (surfaceRemove != null) {
            c13012o.f47661a.m48552r(surfaceRemove);
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m49633j(final C13012o c13012o, final InterfaceC5524j2 interfaceC5524j2) {
        Surface surfaceMo25234t2 = interfaceC5524j2.mo25234t2(c13012o.f47663c, new InterfaceC12772a() { // from class: y0.j
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C13012o.m49632i(this.f47653a, interfaceC5524j2, (InterfaceC5524j2.b) obj);
            }
        });
        c13012o.f47661a.m48544j(surfaceMo25234t2);
        c13012o.f47668h.put(interfaceC5524j2, surfaceMo25234t2);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m49634k(final C13012o c13012o, C5572v2 c5572v2) {
        c13012o.f47665e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c13012o.f47661a.m49624t(c5572v2.m25387u()));
        surfaceTexture.setDefaultBufferSize(c5572v2.m25383q().getWidth(), c5572v2.m25383q().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        c5572v2.m25389w(surface, c13012o.f47663c, new InterfaceC12772a() { // from class: y0.m
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C13012o.m49630g(this.f47658a, surfaceTexture, surface, (C5572v2.g) obj);
            }
        });
        if (c5572v2.m25387u()) {
            c13012o.f47669i = surfaceTexture;
        } else {
            c13012o.f47670j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(c13012o, c13012o.f47664d);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m49635l(C13012o c13012o, C5526k0 c5526k0, Map map, C13018c.a aVar) throws Throwable {
        c13012o.getClass();
        try {
            c13012o.f47661a.mo48542h(c5526k0, map);
            aVar.m49680c(null);
        } catch (RuntimeException e10) {
            aVar.m49683f(e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m49636m(final C13012o c13012o, final C5526k0 c5526k0, final Map map, final C13018c.a aVar) {
        c13012o.getClass();
        c13012o.m49638o(new Runnable() { // from class: y0.i
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C13012o.m49635l(this.f47649a, c5526k0, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: renamed from: n */
    private void m49637n() {
        if (this.f47666f && this.f47665e == 0) {
            Iterator<InterfaceC5524j2> it = this.f47668h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f47668h.clear();
            this.f47661a.mo48545k();
            this.f47662b.quit();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m49638o(Runnable runnable) {
        m49639p(runnable, new Runnable() { // from class: y0.l
            @Override // java.lang.Runnable
            public final void run() {
                C13012o.m49629f();
            }
        });
    }

    /* JADX INFO: renamed from: p */
    private void m49639p(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f47663c.execute(new Runnable() { // from class: y0.k
                @Override // java.lang.Runnable
                public final void run() {
                    C13012o.m49628e(this.f47655a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C5555r1.m25301m("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m49640q(final C5526k0 c5526k0, final Map<C13635d.e, InterfaceC12721c0> map) {
        try {
            C13018c.m49677a(new C13018c.c() { // from class: y0.g
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13012o.m49636m(this.f47644a, c5526k0, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // p547x0.InterfaceC12751r0
    /* JADX INFO: renamed from: a */
    public void mo48492a() {
        if (this.f47667g.getAndSet(true)) {
            return;
        }
        m49638o(new Runnable() { // from class: y0.e
            @Override // java.lang.Runnable
            public final void run() {
                C13012o.m49631h(this.f47641a);
            }
        });
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: b */
    public void mo25248b(final C5572v2 c5572v2) {
        if (this.f47667g.get()) {
            c5572v2.m25392z();
            return;
        }
        Runnable runnable = new Runnable() { // from class: y0.f
            @Override // java.lang.Runnable
            public final void run() {
                C13012o.m49634k(this.f47642a, c5572v2);
            }
        };
        Objects.requireNonNull(c5572v2);
        m49639p(runnable, new RunnableC12746p(c5572v2));
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: d */
    public void mo25249d(final InterfaceC5524j2 interfaceC5524j2) {
        if (this.f47667g.get()) {
            interfaceC5524j2.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: y0.h
            @Override // java.lang.Runnable
            public final void run() {
                C13012o.m49633j(this.f47647a, interfaceC5524j2);
            }
        };
        Objects.requireNonNull(interfaceC5524j2);
        m49639p(runnable, new RunnableC12742n(interfaceC5524j2));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f47667g.get() || (surfaceTexture2 = this.f47669i) == null || this.f47670j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f47670j.updateTexImage();
        for (Map.Entry<InterfaceC5524j2, Surface> entry : this.f47668h.entrySet()) {
            Surface value = entry.getValue();
            InterfaceC5524j2 key = entry.getKey();
            if (key.getFormat() == 34) {
                try {
                    this.f47661a.m49625v(surfaceTexture.getTimestamp(), value, key, this.f47669i, this.f47670j);
                } catch (RuntimeException e10) {
                    C5555r1.m25292d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    public C13012o(C5526k0 c5526k0, Map<C13635d.e, InterfaceC12721c0> map, C5518i0 c5518i0, C5518i0 c5518i1) {
        this.f47665e = 0;
        this.f47666f = false;
        this.f47667g = new AtomicBoolean(false);
        this.f47668h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f47662b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f47664d = handler;
        this.f47663c = C10212c.m40919f(handler);
        this.f47661a = new C13000c(c5518i0, c5518i1);
        try {
            m49640q(c5526k0, map);
        } catch (RuntimeException e10) {
            mo48492a();
            throw e10;
        }
    }
}

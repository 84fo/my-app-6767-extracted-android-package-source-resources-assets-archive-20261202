package p547x0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5524j2;
import p353p0.C9819a0;
import p353p0.C9838t;
import p372q0.C10212c;
import p404r0.C10577n;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import p608z0.C13635d;
import p634zt.C13950r;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: x0.t */
/* JADX INFO: loaded from: classes.dex */
public class C12754t implements InterfaceC12751r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a */
    public final C12766z f46374a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f46375b;

    /* JADX INFO: renamed from: c */
    public final Executor f46376c;

    /* JADX INFO: renamed from: d */
    public final Handler f46377d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f46378e;

    /* JADX INFO: renamed from: f */
    public final float[] f46379f;

    /* JADX INFO: renamed from: g */
    public final float[] f46380g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC5524j2, Surface> f46381h;

    /* JADX INFO: renamed from: i */
    public int f46382i;

    /* JADX INFO: renamed from: j */
    public boolean f46383j;

    /* JADX INFO: renamed from: k */
    public final List<b> f46384k;

    /* JADX INFO: renamed from: x0.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static InterfaceC11160a<C5526k0, InterfaceC12751r0> f46385a = new InterfaceC11160a() { // from class: x0.s
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return new C12754t((C5526k0) obj);
            }
        };

        /* JADX INFO: renamed from: a */
        public static InterfaceC12751r0 m48514a(C5526k0 c5526k0) {
            return f46385a.apply(c5526k0);
        }
    }

    /* JADX INFO: renamed from: x0.t$b */
    public static abstract class b {
        /* JADX INFO: renamed from: d */
        public static C12716a m48515d(int i10, int i11, C13018c.a<Void> aVar) {
            return new C12716a(i10, i11, aVar);
        }

        /* JADX INFO: renamed from: a */
        public abstract C13018c.a<Void> mo48436a();

        /* JADX INFO: renamed from: b */
        public abstract int mo48437b();

        /* JADX INFO: renamed from: c */
        public abstract int mo48438c();
    }

    public C12754t(C5526k0 c5526k0) {
        this(c5526k0, Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m48495f(C12754t c12754t, C5572v2 c5572v2, SurfaceTexture surfaceTexture, Surface surface, C5572v2.g gVar) {
        c12754t.getClass();
        c5572v2.m25378l();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c12754t.f46382i--;
        c12754t.m48507r();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m48496g(C12754t c12754t) {
        c12754t.f46383j = true;
        c12754t.m48507r();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m48497h(C12754t c12754t, C5526k0 c5526k0, Map map, C13018c.a aVar) throws Throwable {
        c12754t.getClass();
        try {
            c12754t.f46374a.mo48542h(c5526k0, map);
            aVar.m49680c(null);
        } catch (RuntimeException e10) {
            aVar.m49683f(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m48498i(final C12754t c12754t, int i10, int i11, final C13018c.a aVar) {
        c12754t.getClass();
        final C12716a c12716aM48515d = b.m48515d(i10, i11, aVar);
        c12754t.m48509t(new Runnable() { // from class: x0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f46312a.f46384k.add(c12716aM48515d);
            }
        }, new Runnable() { // from class: x0.k
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m49683f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m48499j(C12754t c12754t, C5572v2 c5572v2, C5572v2.h hVar) {
        c12754t.getClass();
        C13635d.e eVar = C13635d.e.DEFAULT;
        if (c5572v2.m25381o().m25246d() && hVar.mo25241e()) {
            eVar = C13635d.e.YUV;
        }
        c12754t.f46374a.m48549o(eVar);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m48500k(final C12754t c12754t, final InterfaceC5524j2 interfaceC5524j2) {
        Surface surfaceMo25234t2 = interfaceC5524j2.mo25234t2(c12754t.f46376c, new InterfaceC12772a() { // from class: x0.r
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C12754t.m48501l(this.f46369a, interfaceC5524j2, (InterfaceC5524j2.b) obj);
            }
        });
        c12754t.f46374a.m48544j(surfaceMo25234t2);
        c12754t.f46381h.put(interfaceC5524j2, surfaceMo25234t2);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m48501l(C12754t c12754t, InterfaceC5524j2 interfaceC5524j2, InterfaceC5524j2.b bVar) {
        c12754t.getClass();
        interfaceC5524j2.close();
        Surface surfaceRemove = c12754t.f46381h.remove(interfaceC5524j2);
        if (surfaceRemove != null) {
            c12754t.f46374a.m48552r(surfaceRemove);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m48502m(final C12754t c12754t, final C5526k0 c5526k0, final Map map, final C13018c.a aVar) {
        c12754t.getClass();
        c12754t.m48508s(new Runnable() { // from class: x0.g
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C12754t.m48497h(this.f46296a, c5526k0, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m48503n() {
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m48505p(final C12754t c12754t, final C5572v2 c5572v2) {
        c12754t.f46382i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c12754t.f46374a.m48541g());
        surfaceTexture.setDefaultBufferSize(c5572v2.m25383q().getWidth(), c5572v2.m25383q().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        c5572v2.m25390x(c12754t.f46376c, new C5572v2.i() { // from class: x0.e
            @Override // p144g0.C5572v2.i
            /* JADX INFO: renamed from: a */
            public final void mo22742a(C5572v2.h hVar) {
                C12754t.m48499j(this.f46288a, c5572v2, hVar);
            }
        });
        c5572v2.m25389w(surface, c12754t.f46376c, new InterfaceC12772a() { // from class: x0.f
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C12754t.m48495f(this.f46291a, c5572v2, surfaceTexture, surface, (C5572v2.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(c12754t, c12754t.f46377d);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m48506q(C12754t c12754t, Runnable runnable, Runnable runnable2) {
        if (c12754t.f46383j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    @Override // p547x0.InterfaceC12751r0
    /* JADX INFO: renamed from: a */
    public void mo48492a() {
        if (this.f46378e.getAndSet(true)) {
            return;
        }
        m48508s(new Runnable() { // from class: x0.q
            @Override // java.lang.Runnable
            public final void run() {
                C12754t.m48496g(this.f46350a);
            }
        });
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: b */
    public void mo25248b(final C5572v2 c5572v2) {
        if (this.f46378e.get()) {
            c5572v2.m25392z();
            return;
        }
        Runnable runnable = new Runnable() { // from class: x0.o
            @Override // java.lang.Runnable
            public final void run() {
                C12754t.m48505p(this.f46344a, c5572v2);
            }
        };
        Objects.requireNonNull(c5572v2);
        m48509t(runnable, new RunnableC12746p(c5572v2));
    }

    @Override // p547x0.InterfaceC12751r0
    /* JADX INFO: renamed from: c */
    public InterfaceFutureC10017x<Void> mo48493c(final int i10, final int i11) {
        return C10577n.m41848s(C13018c.m49677a(new C13018c.c() { // from class: x0.d
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C12754t.m48498i(this.f46284a, i10, i11, aVar);
            }
        }));
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: d */
    public void mo25249d(final InterfaceC5524j2 interfaceC5524j2) {
        if (this.f46378e.get()) {
            interfaceC5524j2.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: x0.m
            @Override // java.lang.Runnable
            public final void run() {
                C12754t.m48500k(this.f46321a, interfaceC5524j2);
            }
        };
        Objects.requireNonNull(interfaceC5524j2);
        m48509t(runnable, new RunnableC12742n(interfaceC5524j2));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f46378e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f46379f);
        C13950r<Surface, Size, float[]> c13950r = null;
        for (Map.Entry<InterfaceC5524j2, Surface> entry : this.f46381h.entrySet()) {
            Surface value = entry.getValue();
            InterfaceC5524j2 key = entry.getKey();
            key.mo25231P1(this.f46380g, this.f46379f);
            if (key.getFormat() == 34) {
                try {
                    this.f46374a.m48548n(surfaceTexture.getTimestamp(), this.f46380g, value);
                } catch (RuntimeException e10) {
                    C5555r1.m25292d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                C12778g.m48590j(key.getFormat() == 256, "Unsupported format: " + key.getFormat());
                C12778g.m48590j(c13950r == null, "Only one JPEG output is supported.");
                c13950r = new C13950r<>(value, key.mo25233i(), (float[]) this.f46380g.clone());
            }
        }
        try {
            m48513x(c13950r);
        } catch (RuntimeException e11) {
            m48510u(e11);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m48507r() {
        if (this.f46383j && this.f46382i == 0) {
            Iterator<InterfaceC5524j2> it = this.f46381h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f46384k.iterator();
            while (it2.hasNext()) {
                it2.next().mo48436a().m49683f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f46381h.clear();
            this.f46374a.mo48545k();
            this.f46375b.quit();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m48508s(Runnable runnable) {
        m48509t(runnable, new Runnable() { // from class: x0.h
            @Override // java.lang.Runnable
            public final void run() {
                C12754t.m48503n();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public final void m48509t(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f46376c.execute(new Runnable() { // from class: x0.i
                @Override // java.lang.Runnable
                public final void run() {
                    C12754t.m48506q(this.f46308a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C5555r1.m25301m("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m48510u(Throwable th2) {
        Iterator<b> it = this.f46384k.iterator();
        while (it.hasNext()) {
            it.next().mo48436a().m49683f(th2);
        }
        this.f46384k.clear();
    }

    /* JADX INFO: renamed from: v */
    public final Bitmap m48511v(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        C9838t.m39365c(fArr2, i10, 0.5f, 0.5f);
        C9838t.m39366d(fArr2, 0.5f);
        return this.f46374a.m48550p(C9819a0.m39254q(size, i10), fArr2);
    }

    /* JADX INFO: renamed from: w */
    public final void m48512w(final C5526k0 c5526k0, final Map<C13635d.e, InterfaceC12721c0> map) {
        try {
            C13018c.m49677a(new C13018c.c() { // from class: x0.l
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C12754t.m48502m(this.f46317a, c5526k0, map, aVar);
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

    /* JADX INFO: renamed from: x */
    public final void m48513x(C13950r<Surface, Size, float[]> c13950r) {
        if (this.f46384k.isEmpty()) {
            return;
        }
        if (c13950r == null) {
            m48510u(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f46384k.iterator();
                int iMo48438c = -1;
                int iMo48437b = -1;
                Bitmap bitmapM48511v = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iMo48438c != next.mo48438c() || bitmapM48511v == null) {
                        iMo48438c = next.mo48438c();
                        if (bitmapM48511v != null) {
                            bitmapM48511v.recycle();
                        }
                        bitmapM48511v = m48511v(c13950r.m52706e(), c13950r.m52707f(), iMo48438c);
                        iMo48437b = -1;
                    }
                    if (iMo48437b != next.mo48437b()) {
                        byteArrayOutputStream.reset();
                        iMo48437b = next.mo48437b();
                        bitmapM48511v.compress(Bitmap.CompressFormat.JPEG, iMo48437b, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceM52705d = c13950r.m52705d();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.m1431q(surfaceM52705d, byteArray);
                    next.mo48436a().m49680c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            m48510u(e10);
        }
    }

    public C12754t(C5526k0 c5526k0, Map<C13635d.e, InterfaceC12721c0> map) {
        this.f46378e = new AtomicBoolean(false);
        this.f46379f = new float[16];
        this.f46380g = new float[16];
        this.f46381h = new LinkedHashMap();
        this.f46382i = 0;
        this.f46383j = false;
        this.f46384k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f46375b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f46377d = handler;
        this.f46376c = C10212c.m40919f(handler);
        this.f46374a = new C12766z();
        try {
            m48512w(c5526k0, map);
        } catch (RuntimeException e10) {
            mo48492a();
            throw e10;
        }
    }
}

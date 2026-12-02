package p144g0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.C0300f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0298d;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p297n0.InterfaceC8496j2;
import p353p0.C9819a0;
import p404r0.C10577n;
import p447t0.C11161a;
import p467u2.C11590m;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: g0.x0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5578x0 implements InterfaceC8496j2.a {

    /* JADX INFO: renamed from: a */
    public C5566u0.a f21837a;

    /* JADX INFO: renamed from: b */
    public volatile int f21838b;

    /* JADX INFO: renamed from: c */
    public volatile int f21839c;

    /* JADX INFO: renamed from: e */
    public volatile boolean f21841e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f21842f;

    /* JADX INFO: renamed from: g */
    public Executor f21843g;

    /* JADX INFO: renamed from: h */
    public C0300f f21844h;

    /* JADX INFO: renamed from: i */
    public ImageWriter f21845i;

    /* JADX INFO: renamed from: n */
    public ByteBuffer f21850n;

    /* JADX INFO: renamed from: o */
    public ByteBuffer f21851o;

    /* JADX INFO: renamed from: p */
    public ByteBuffer f21852p;

    /* JADX INFO: renamed from: q */
    public ByteBuffer f21853q;

    /* JADX INFO: renamed from: r */
    public ByteBuffer f21854r;

    /* JADX INFO: renamed from: s */
    public ByteBuffer f21855s;

    /* JADX INFO: renamed from: d */
    public volatile int f21840d = 1;

    /* JADX INFO: renamed from: j */
    public Rect f21846j = new Rect();

    /* JADX INFO: renamed from: k */
    public Rect f21847k = new Rect();

    /* JADX INFO: renamed from: l */
    public Matrix f21848l = new Matrix();

    /* JADX INFO: renamed from: m */
    public Matrix f21849m = new Matrix();

    /* JADX INFO: renamed from: t */
    public final Object f21856t = new Object();

    /* JADX INFO: renamed from: u */
    public boolean f21857u = true;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25450b(AbstractC5578x0 abstractC5578x0, InterfaceC0298d interfaceC0298d, Matrix matrix, InterfaceC0298d interfaceC0298d2, Rect rect, C5566u0.a aVar, C13018c.a aVar2) {
        if (!abstractC5578x0.f21857u) {
            aVar2.m49683f(new C11590m("ImageAnalysis is detached"));
            return;
        }
        C5516h2 c5516h2 = new C5516h2(interfaceC0298d2, AbstractC5543o1.m25280f(interfaceC0298d.mo1438L2().mo25169c(), interfaceC0298d.mo1438L2().getTimestamp(), abstractC5578x0.f21841e ? 0 : abstractC5578x0.f21838b, matrix, interfaceC0298d.mo1438L2().mo25168b()));
        if (!rect.isEmpty()) {
            c5516h2.mo1439N0(rect);
        }
        aVar.mo20266j(c5516h2);
        aVar2.m49680c(null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m25451c(final AbstractC5578x0 abstractC5578x0, Executor executor, final InterfaceC0298d interfaceC0298d, final Matrix matrix, final InterfaceC0298d interfaceC0298d2, final Rect rect, final C5566u0.a aVar, final C13018c.a aVar2) {
        abstractC5578x0.getClass();
        executor.execute(new Runnable() { // from class: g0.w0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5578x0.m25450b(this.f21806a, interfaceC0298d, matrix, interfaceC0298d2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    /* JADX INFO: renamed from: h */
    public static C0300f m25452h(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new C0300f(C5539n1.m25278a(i15, i10, i13, i14));
    }

    /* JADX INFO: renamed from: j */
    public static Matrix m25453j(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), C9819a0.f36968a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(C9819a0.m39240c(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    /* JADX INFO: renamed from: k */
    public static Rect m25454k(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @Override // p297n0.InterfaceC8496j2.a
    /* JADX INFO: renamed from: a */
    public void mo25052a(InterfaceC8496j2 interfaceC8496j2) {
        try {
            InterfaceC0298d interfaceC0298dMo1444d = mo1444d(interfaceC8496j2);
            if (interfaceC0298dMo1444d != null) {
                mo1446l(interfaceC0298dMo1444d);
            }
        } catch (IllegalStateException e10) {
            C5555r1.m25292d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC0298d mo1444d(InterfaceC8496j2 interfaceC8496j2);

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> m25455e(final InterfaceC0298d interfaceC0298d) throws Throwable {
        Object obj;
        final Executor executor;
        final C5566u0.a aVar;
        boolean z10;
        C0300f c0300f;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        InterfaceC0298d interfaceC0298dM1429o;
        InterfaceC0298d interfaceC0298d2;
        int i10 = this.f21841e ? this.f21838b : 0;
        Object obj2 = this.f21856t;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f21843g;
                    aVar = this.f21837a;
                    z10 = this.f21841e && i10 != this.f21839c;
                    if (z10) {
                        m25459n(interfaceC0298d, i10);
                    }
                    if (this.f21841e || this.f21840d == 3) {
                        m25456g(interfaceC0298d);
                    }
                    try {
                        c0300f = this.f21844h;
                        try {
                            imageWriter = this.f21845i;
                            byteBuffer = this.f21850n;
                            byteBuffer2 = this.f21851o;
                            byteBuffer3 = this.f21852p;
                            byteBuffer4 = this.f21853q;
                            byteBuffer5 = this.f21854r;
                            byteBuffer6 = this.f21855s;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
        if (aVar == null || executor == null || !this.f21857u) {
            return C10577n.m41843n(new C11590m("No analyzer or executor currently set."));
        }
        if (c0300f != null) {
            if (this.f21840d == 2) {
                interfaceC0298dM1429o = ImageProcessingUtil.m1421g(interfaceC0298d, c0300f, byteBuffer, i10, this.f21842f);
            } else {
                if (this.f21840d == 1) {
                    if (this.f21842f) {
                        ImageProcessingUtil.m1417c(interfaceC0298d);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        interfaceC0298dM1429o = ImageProcessingUtil.m1428n(interfaceC0298d, c0300f, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                interfaceC0298d2 = null;
            }
            interfaceC0298d2 = interfaceC0298dM1429o;
        } else {
            if (this.f21840d == 3) {
                if (this.f21842f) {
                    ImageProcessingUtil.m1417c(interfaceC0298d);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    interfaceC0298dM1429o = ImageProcessingUtil.m1429o(interfaceC0298d, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i10);
                    interfaceC0298d2 = interfaceC0298dM1429o;
                }
            }
            interfaceC0298d2 = null;
        }
        boolean z11 = interfaceC0298d2 == null;
        final InterfaceC0298d interfaceC0298d3 = z11 ? interfaceC0298d : interfaceC0298d2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f21856t) {
            if (z10 && !z11) {
                try {
                    m25458m(interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), interfaceC0298d3.getWidth(), interfaceC0298d3.getHeight());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.f21839c = i10;
            rect.set(this.f21847k);
            matrix.set(this.f21849m);
        }
        return C13018c.m49677a(new C13018c.c() { // from class: g0.v0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar2) {
                return AbstractC5578x0.m25451c(this.f21762a, executor, interfaceC0298d, matrix, interfaceC0298d3, rect, aVar, aVar2);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo1445f();

    /* JADX INFO: renamed from: g */
    public final void m25456g(InterfaceC0298d interfaceC0298d) {
        if (this.f21840d != 1 && this.f21840d != 3) {
            if (this.f21840d == 2 && this.f21850n == null) {
                this.f21850n = ByteBuffer.allocateDirect(interfaceC0298d.getWidth() * interfaceC0298d.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.f21851o == null) {
            this.f21851o = ByteBuffer.allocateDirect(interfaceC0298d.getWidth() * interfaceC0298d.getHeight());
        }
        this.f21851o.position(0);
        if (this.f21852p == null) {
            this.f21852p = ByteBuffer.allocateDirect((interfaceC0298d.getWidth() * interfaceC0298d.getHeight()) / 4);
        }
        this.f21852p.position(0);
        if (this.f21853q == null) {
            this.f21853q = ByteBuffer.allocateDirect((interfaceC0298d.getWidth() * interfaceC0298d.getHeight()) / 4);
        }
        this.f21853q.position(0);
        if (this.f21840d == 3) {
            if (this.f21854r == null) {
                this.f21854r = ByteBuffer.allocateDirect(interfaceC0298d.getWidth() * interfaceC0298d.getHeight());
            }
            this.f21854r.position(0);
            if (this.f21855s == null) {
                this.f21855s = ByteBuffer.allocateDirect((interfaceC0298d.getWidth() * interfaceC0298d.getHeight()) / 2);
            }
            this.f21855s.position(0);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m25457i() {
        this.f21857u = false;
        mo1445f();
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo1446l(InterfaceC0298d interfaceC0298d);

    /* JADX INFO: renamed from: m */
    public final void m25458m(int i10, int i11, int i12, int i13) {
        Matrix matrixM25453j = m25453j(i10, i11, i12, i13, this.f21838b);
        this.f21847k = m25454k(this.f21846j, matrixM25453j);
        this.f21849m.setConcat(this.f21848l, matrixM25453j);
    }

    /* JADX INFO: renamed from: n */
    public final void m25459n(InterfaceC0298d interfaceC0298d, int i10) {
        C0300f c0300f = this.f21844h;
        if (c0300f == null) {
            return;
        }
        c0300f.m1471j();
        this.f21844h = m25452h(interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), i10, this.f21844h.mo1455c(), this.f21844h.mo1457e());
        if (this.f21840d == 1) {
            ImageWriter imageWriter = this.f21845i;
            if (imageWriter != null) {
                C11161a.m43948a(imageWriter);
            }
            this.f21845i = C11161a.m43950c(this.f21844h.getSurface(), this.f21844h.mo1457e());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m25460o(Executor executor, C5566u0.a aVar) {
        if (aVar == null) {
            mo1445f();
        }
        synchronized (this.f21856t) {
            this.f21837a = aVar;
            this.f21843g = executor;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m25461p(boolean z10) {
        this.f21842f = z10;
    }

    /* JADX INFO: renamed from: q */
    public void m25462q(int i10) {
        this.f21840d = i10;
    }

    /* JADX INFO: renamed from: r */
    public void m25463r(boolean z10) {
        this.f21841e = z10;
    }

    /* JADX INFO: renamed from: s */
    public void m25464s(C0300f c0300f) {
        synchronized (this.f21856t) {
            this.f21844h = c0300f;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m25465t(int i10) {
        this.f21838b = i10;
    }

    /* JADX INFO: renamed from: u */
    public void m25466u(Matrix matrix) {
        synchronized (this.f21856t) {
            this.f21848l = matrix;
            this.f21849m = new Matrix(this.f21848l);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m25467v(Rect rect) {
        synchronized (this.f21856t) {
            this.f21846j = rect;
            this.f21847k = new Rect(this.f21846j);
        }
    }
}

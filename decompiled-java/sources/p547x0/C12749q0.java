package p547x0;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5555r1;
import p144g0.InterfaceC5524j2;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p353p0.C9838t;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: x0.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12749q0 implements InterfaceC5524j2 {

    /* JADX INFO: renamed from: b */
    public final Surface f46352b;

    /* JADX INFO: renamed from: c */
    public final int f46353c;

    /* JADX INFO: renamed from: d */
    public final int f46354d;

    /* JADX INFO: renamed from: e */
    public final Size f46355e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC5524j2.a f46356f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC5524j2.a f46357g;

    /* JADX INFO: renamed from: h */
    public final float[] f46358h;

    /* JADX INFO: renamed from: i */
    public final float[] f46359i;

    /* JADX INFO: renamed from: j */
    public final float[] f46360j;

    /* JADX INFO: renamed from: k */
    public final float[] f46361k;

    /* JADX INFO: renamed from: l */
    public InterfaceC12772a<InterfaceC5524j2.b> f46362l;

    /* JADX INFO: renamed from: m */
    public Executor f46363m;

    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC10017x<Void> f46366p;

    /* JADX INFO: renamed from: q */
    public C13018c.a<Void> f46367q;

    /* JADX INFO: renamed from: r */
    public Matrix f46368r;

    /* JADX INFO: renamed from: a */
    public final Object f46351a = new Object();

    /* JADX INFO: renamed from: n */
    public boolean f46364n = false;

    /* JADX INFO: renamed from: o */
    public boolean f46365o = false;

    public C12749q0(Surface surface, int i10, int i11, Size size, InterfaceC5524j2.a aVar, InterfaceC5524j2.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f46358h = fArr;
        float[] fArr2 = new float[16];
        this.f46359i = fArr2;
        float[] fArr3 = new float[16];
        this.f46360j = fArr3;
        float[] fArr4 = new float[16];
        this.f46361k = fArr4;
        this.f46352b = surface;
        this.f46353c = i10;
        this.f46354d = i11;
        this.f46355e = size;
        this.f46356f = aVar;
        this.f46357g = aVar2;
        this.f46368r = matrix;
        m48488c(fArr, fArr3, aVar);
        m48488c(fArr2, fArr4, aVar2);
        this.f46366p = C13018c.m49677a(new C13018c.c() { // from class: x0.o0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar3) {
                return C12749q0.m48486a(this.f46346a, aVar3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m48486a(C12749q0 c12749q0, C13018c.a aVar) {
        c12749q0.f46367q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48487b(C12749q0 c12749q0, AtomicReference atomicReference) {
        c12749q0.getClass();
        ((InterfaceC12772a) atomicReference.get()).accept(InterfaceC5524j2.b.m25236c(0, c12749q0));
    }

    /* JADX INFO: renamed from: c */
    public static void m48488c(float[] fArr, float[] fArr2, InterfaceC5524j2.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        C9838t.m39366d(fArr, 0.5f);
        C9838t.m39365c(fArr, aVar.mo25213e(), 0.5f, 0.5f);
        if (aVar.mo25212d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeM39254q = C9819a0.m39254q(aVar.mo25211c(), aVar.mo25213e());
        Matrix matrixM39242e = C9819a0.m39242e(C9819a0.m39257t(aVar.mo25211c()), C9819a0.m39257t(sizeM39254q), aVar.mo25213e(), aVar.mo25212d());
        RectF rectF = new RectF(aVar.mo25210b());
        matrixM39242e.mapRect(rectF);
        float width = rectF.left / sizeM39254q.getWidth();
        float height = ((sizeM39254q.getHeight() - rectF.height()) - rectF.top) / sizeM39254q.getHeight();
        float fWidth = rectF.width() / sizeM39254q.getWidth();
        float fHeight = rectF.height() / sizeM39254q.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        m48489d(fArr2, aVar.mo25209a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    /* JADX INFO: renamed from: d */
    public static void m48489d(float[] fArr, InterfaceC8525p0 interfaceC8525p0) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        C9838t.m39366d(fArr, 0.5f);
        if (interfaceC8525p0 != null) {
            C12778g.m48590j(interfaceC8525p0.mo6153q(), "Camera has no transform.");
            C9838t.m39365c(fArr, interfaceC8525p0.mo18611d().mo6201d(), 0.5f, 0.5f);
            if (interfaceC8525p0.mo34798l()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // p144g0.InterfaceC5524j2
    /* JADX INFO: renamed from: P1 */
    public void mo25231P1(float[] fArr, float[] fArr2) {
        mo25232W(fArr, fArr2, true);
    }

    @Override // p144g0.InterfaceC5524j2
    /* JADX INFO: renamed from: W */
    public void mo25232W(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f46358h : this.f46359i, 0);
    }

    @Override // p144g0.InterfaceC5524j2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f46351a) {
            try {
                if (!this.f46365o) {
                    this.f46365o = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f46367q.m49680c(null);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> m48490e() {
        return this.f46366p;
    }

    /* JADX INFO: renamed from: f */
    public void m48491f() {
        Executor executor;
        InterfaceC12772a<InterfaceC5524j2.b> interfaceC12772a;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f46351a) {
            try {
                if (this.f46363m == null || (interfaceC12772a = this.f46362l) == null) {
                    this.f46364n = true;
                } else if (!this.f46365o) {
                    atomicReference.set(interfaceC12772a);
                    executor = this.f46363m;
                    this.f46364n = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: x0.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C12749q0.m48487b(this.f46348a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25290b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // p144g0.InterfaceC5524j2
    public int getFormat() {
        return this.f46354d;
    }

    @Override // p144g0.InterfaceC5524j2
    /* JADX INFO: renamed from: i */
    public Size mo25233i() {
        return this.f46355e;
    }

    @Override // p144g0.InterfaceC5524j2
    /* JADX INFO: renamed from: t2 */
    public Surface mo25234t2(Executor executor, InterfaceC12772a<InterfaceC5524j2.b> interfaceC12772a) {
        boolean z10;
        synchronized (this.f46351a) {
            this.f46363m = executor;
            this.f46362l = interfaceC12772a;
            z10 = this.f46364n;
        }
        if (z10) {
            m48491f();
        }
        return this.f46352b;
    }
}

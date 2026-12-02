package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.C0311d;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p261l2.C7418b;
import p404r0.C10577n;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.camera.view.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0311d extends AbstractC0310c {

    /* JADX INFO: renamed from: e */
    public SurfaceView f1589e;

    /* JADX INFO: renamed from: f */
    public final b f1590f;

    /* JADX INFO: renamed from: androidx.camera.view.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m1654a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.d$b */
    public class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a */
        public Size f1591a;

        /* JADX INFO: renamed from: b */
        public C5572v2 f1592b;

        /* JADX INFO: renamed from: c */
        public C5572v2 f1593c;

        /* JADX INFO: renamed from: d */
        public AbstractC0310c.a f1594d;

        /* JADX INFO: renamed from: e */
        public Size f1595e;

        /* JADX INFO: renamed from: f */
        public boolean f1596f = false;

        /* JADX INFO: renamed from: g */
        public boolean f1597g = false;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m1655a(AbstractC0310c.a aVar, C5572v2.g gVar) {
            C5555r1.m25289a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.mo1649a();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m1656b() {
            return (this.f1596f || this.f1592b == null || !Objects.equals(this.f1591a, this.f1595e)) ? false : true;
        }

        /* JADX INFO: renamed from: c */
        public final void m1657c() {
            AbstractC0310c.a aVar;
            if (this.f1592b != null) {
                C5555r1.m25289a("SurfaceViewImpl", "Request canceled: " + this.f1592b);
                if (!this.f1592b.m25392z() || (aVar = this.f1594d) == null) {
                    return;
                }
                aVar.mo1649a();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m1658d() {
            if (this.f1592b != null) {
                C5555r1.m25289a("SurfaceViewImpl", "Surface closed " + this.f1592b);
                this.f1592b.m25380n().mo35144d();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m1659e(C5572v2 c5572v2, AbstractC0310c.a aVar) {
            m1657c();
            if (this.f1597g) {
                this.f1597g = false;
                c5572v2.m25386t();
                return;
            }
            this.f1592b = c5572v2;
            this.f1594d = aVar;
            Size sizeM25383q = c5572v2.m25383q();
            this.f1591a = sizeM25383q;
            this.f1596f = false;
            if (m1660f()) {
                return;
            }
            C5555r1.m25289a("SurfaceViewImpl", "Wait for new Surface creation.");
            C0311d.this.f1589e.getHolder().setFixedSize(sizeM25383q.getWidth(), sizeM25383q.getHeight());
        }

        /* JADX INFO: renamed from: f */
        public final boolean m1660f() {
            Surface surface = C0311d.this.f1589e.getHolder().getSurface();
            if (!m1656b()) {
                return false;
            }
            C5555r1.m25289a("SurfaceViewImpl", "Surface set on Preview.");
            final AbstractC0310c.a aVar = this.f1594d;
            C5572v2 c5572v2 = this.f1592b;
            Objects.requireNonNull(c5572v2);
            c5572v2.m25389w(surface, C7418b.m30989i(C0311d.this.f1589e.getContext()), new InterfaceC12772a() { // from class: p1.j0
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    C0311d.b.m1655a(aVar, (C5572v2.g) obj);
                }
            });
            this.f1596f = true;
            C0311d.this.m1645f();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C5555r1.m25289a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f1595e = new Size(i11, i12);
            m1660f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C5572v2 c5572v2;
            C5555r1.m25289a("SurfaceViewImpl", "Surface created.");
            if (!this.f1597g || (c5572v2 = this.f1593c) == null) {
                return;
            }
            c5572v2.m25386t();
            this.f1593c = null;
            this.f1597g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C5555r1.m25289a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f1596f) {
                m1658d();
            } else {
                m1657c();
            }
            this.f1597g = true;
            C5572v2 c5572v2 = this.f1592b;
            if (c5572v2 != null) {
                this.f1593c = c5572v2;
            }
            this.f1596f = false;
            this.f1592b = null;
            this.f1594d = null;
            this.f1595e = null;
            this.f1591a = null;
        }
    }

    public C0311d(FrameLayout frameLayout, C0309b c0309b) {
        super(frameLayout, c0309b);
        this.f1590f = new b();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m1651k(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            C5555r1.m25289a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            C5555r1.m25291c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1652m(SurfaceView surfaceView, Size size, C5572v2 c5572v2) {
        return surfaceView != null && Objects.equals(size, c5572v2.m25383q());
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: b */
    public View mo1641b() {
        return this.f1589e;
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: c */
    public Bitmap mo1642c() {
        SurfaceView surfaceView = this.f1589e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f1589e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f1589e.getWidth(), this.f1589e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.m1654a(this.f1589e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: p1.i0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                C0311d.m1651k(semaphore, i10);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                C5555r1.m25291c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e10) {
            C5555r1.m25292d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: d */
    public void mo1643d() {
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: e */
    public void mo1644e() {
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: g */
    public void mo1646g(final C5572v2 c5572v2, final AbstractC0310c.a aVar) {
        if (!m1652m(this.f1589e, this.f1585a, c5572v2)) {
            this.f1585a = c5572v2.m25383q();
            m1653l();
        }
        if (aVar != null) {
            c5572v2.m25377k(C7418b.m30989i(this.f1589e.getContext()), new Runnable() { // from class: p1.g0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo1649a();
                }
            });
        }
        this.f1589e.post(new Runnable() { // from class: p1.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f37074a.f1590f.m1659e(c5572v2, aVar);
            }
        });
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC10017x<Void> mo1648i() {
        return C10577n.m41845p(null);
    }

    /* JADX INFO: renamed from: l */
    public void m1653l() {
        C12778g.m48587g(this.f1586b);
        C12778g.m48587g(this.f1585a);
        SurfaceView surfaceView = new SurfaceView(this.f1586b.getContext());
        this.f1589e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f1585a.getWidth(), this.f1585a.getHeight()));
        this.f1586b.removeAllViews();
        this.f1586b.addView(this.f1589e);
        this.f1589e.getHolder().addCallback(this.f1590f);
    }
}

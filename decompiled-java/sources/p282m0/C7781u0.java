package p282m0;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.camera.core.InterfaceC0298d;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p144g0.C5555r1;
import p297n0.C8503k3;
import p372q0.C10212c;
import p465u0.C11572b;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p547x0.C12756u;
import p547x0.C12764y;
import p547x0.InterfaceC12717a0;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: m0.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C7781u0 {

    /* JADX INFO: renamed from: a */
    public final Executor f29480a;

    /* JADX INFO: renamed from: b */
    public final C12764y f29481b;

    /* JADX INFO: renamed from: c */
    public final CameraCharacteristics f29482c;

    /* JADX INFO: renamed from: d */
    public C7788y f29483d;

    /* JADX INFO: renamed from: e */
    public a f29484e;

    /* JADX INFO: renamed from: f */
    public InterfaceC12717a0<b, AbstractC12719b0<InterfaceC0298d>> f29485f;

    /* JADX INFO: renamed from: g */
    public InterfaceC12717a0<C7732b0.a, AbstractC12719b0<byte[]>> f29486g;

    /* JADX INFO: renamed from: h */
    public InterfaceC12717a0<C7758k.b, AbstractC12719b0<byte[]>> f29487h;

    /* JADX INFO: renamed from: i */
    public InterfaceC12717a0<C7744f0.a, C5507f1.i> f29488i;

    /* JADX INFO: renamed from: j */
    public InterfaceC12717a0<AbstractC12719b0<byte[]>, AbstractC12719b0<Bitmap>> f29489j;

    /* JADX INFO: renamed from: k */
    public InterfaceC12717a0<AbstractC12719b0<InterfaceC0298d>, InterfaceC0298d> f29490k;

    /* JADX INFO: renamed from: l */
    public InterfaceC12717a0<AbstractC12719b0<byte[]>, AbstractC12719b0<InterfaceC0298d>> f29491l;

    /* JADX INFO: renamed from: m */
    public InterfaceC12717a0<AbstractC12719b0<InterfaceC0298d>, Bitmap> f29492m;

    /* JADX INFO: renamed from: n */
    public InterfaceC12717a0<AbstractC12719b0<Bitmap>, AbstractC12719b0<Bitmap>> f29493n;

    /* JADX INFO: renamed from: o */
    public final C8503k3 f29494o;

    /* JADX INFO: renamed from: p */
    public final boolean f29495p;

    /* JADX INFO: renamed from: m0.u0$a */
    public static abstract class a {
        /* JADX INFO: renamed from: e */
        public static a m32037e(int i10, List<Integer> list) {
            return new C7746g(new C12756u(), new C12756u(), i10, list);
        }

        /* JADX INFO: renamed from: a */
        public abstract C12756u<b> mo31963a();

        /* JADX INFO: renamed from: b */
        public abstract int mo31964b();

        /* JADX INFO: renamed from: c */
        public abstract List<Integer> mo31965c();

        /* JADX INFO: renamed from: d */
        public abstract C12756u<b> mo31966d();
    }

    /* JADX INFO: renamed from: m0.u0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m32038c(C7783v0 c7783v0, InterfaceC0298d interfaceC0298d) {
            return new C7749h(c7783v0, interfaceC0298d);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC0298d mo31968a();

        /* JADX INFO: renamed from: b */
        public abstract C7783v0 mo31969b();
    }

    public C7781u0(Executor executor, CameraCharacteristics cameraCharacteristics, C12764y c12764y) {
        this(executor, cameraCharacteristics, c12764y, C11572b.m44968c());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m32020b(final C7781u0 c7781u0, final b bVar) {
        c7781u0.getClass();
        if (bVar.mo31969b().m32050l()) {
            bVar.mo31968a().close();
        } else {
            c7781u0.f29480a.execute(new Runnable() { // from class: m0.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29465a.m32029k(bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m32022d(final C7781u0 c7781u0, final b bVar) {
        c7781u0.getClass();
        if (!bVar.mo31969b().m32050l()) {
            c7781u0.f29480a.execute(new Runnable() { // from class: m0.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29462a.m32031m(bVar);
                }
            });
        } else {
            C5555r1.m25300l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.mo31968a().close();
        }
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC12719b0<byte[]> m32027i(AbstractC12719b0<byte[]> abstractC12719b0, int i10) {
        C12778g.m48589i(C12391b.m47841j(abstractC12719b0.mo48443e()));
        AbstractC12719b0<Bitmap> abstractC12719b0Apply = this.f29489j.apply(abstractC12719b0);
        InterfaceC12717a0<AbstractC12719b0<Bitmap>, AbstractC12719b0<Bitmap>> interfaceC12717a0 = this.f29493n;
        if (interfaceC12717a0 != null) {
            abstractC12719b0Apply = interfaceC12717a0.apply(abstractC12719b0Apply);
        }
        return this.f29487h.apply(C7758k.b.m31990c(abstractC12719b0Apply, i10));
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC0298d m32028j(b bVar) {
        C7783v0 c7783v0Mo31969b = bVar.mo31969b();
        AbstractC12719b0<InterfaceC0298d> abstractC12719b0Apply = this.f29485f.apply(bVar);
        List<Integer> listMo31965c = this.f29484e.mo31965c();
        C12778g.m48581a(!listMo31965c.isEmpty());
        int iIntValue = listMo31965c.get(0).intValue();
        if ((abstractC12719b0Apply.mo48443e() == 35 || this.f29493n != null || this.f29495p) && iIntValue == 256) {
            AbstractC12719b0<byte[]> abstractC12719b0Apply2 = this.f29486g.apply(C7732b0.a.m31919c(abstractC12719b0Apply, c7783v0Mo31969b.m32041c()));
            if (this.f29493n != null) {
                abstractC12719b0Apply2 = m32027i(abstractC12719b0Apply2, c7783v0Mo31969b.m32041c());
            }
            abstractC12719b0Apply = this.f29491l.apply(abstractC12719b0Apply2);
        }
        InterfaceC0298d interfaceC0298dApply = this.f29490k.apply(abstractC12719b0Apply);
        if (listMo31965c.size() > 1) {
            c7783v0Mo31969b.m32049k().m32010u(interfaceC0298dApply.getFormat(), true);
        }
        return interfaceC0298dApply;
    }

    /* JADX INFO: renamed from: k */
    public void m32029k(b bVar) {
        final C7783v0 c7783v0Mo31969b = bVar.mo31969b();
        try {
            boolean z10 = true;
            if (this.f29484e.mo31965c().size() <= 1) {
                z10 = false;
            }
            if (bVar.mo31969b().m32051m()) {
                final InterfaceC0298d interfaceC0298dM32028j = m32028j(bVar);
                C10212c.m40918e().execute(new Runnable() { // from class: m0.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c7783v0Mo31969b.m32055q(interfaceC0298dM32028j);
                    }
                });
                return;
            }
            final C5507f1.i iVarM32030l = m32030l(bVar);
            if (z10 && !c7783v0Mo31969b.m32049k().m32009s()) {
                return;
            }
            C10212c.m40918e().execute(new Runnable() { // from class: m0.r0
                @Override // java.lang.Runnable
                public final void run() {
                    c7783v0Mo31969b.m32056r(iVarM32030l);
                }
            });
        } catch (C5515h1 e10) {
            m32035q(c7783v0Mo31969b, e10);
        } catch (OutOfMemoryError e11) {
            m32035q(c7783v0Mo31969b, new C5515h1(0, "Processing failed due to low memory.", e11));
        } catch (RuntimeException e12) {
            m32035q(c7783v0Mo31969b, new C5515h1(0, "Processing failed.", e12));
        }
    }

    /* JADX INFO: renamed from: l */
    public C5507f1.i m32030l(b bVar) throws C5515h1 {
        List<Integer> listMo31965c = this.f29484e.mo31965c();
        C12778g.m48581a(!listMo31965c.isEmpty());
        boolean z10 = false;
        Integer num = listMo31965c.get(0);
        int iIntValue = num.intValue();
        C12778g.m48582b(C12391b.m47841j(iIntValue) || C12391b.m47842k(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        C7783v0 c7783v0Mo31969b = bVar.mo31969b();
        C12778g.m48582b(c7783v0Mo31969b.m32042d() != null, "OutputFileOptions cannot be empty");
        AbstractC12719b0<InterfaceC0298d> abstractC12719b0Apply = this.f29485f.apply(bVar);
        if (listMo31965c.size() <= 1) {
            if (iIntValue != 32) {
                C5507f1.h hVarM32042d = c7783v0Mo31969b.m32042d();
                Objects.requireNonNull(hVarM32042d);
                return m32033o(abstractC12719b0Apply, hVarM32042d, c7783v0Mo31969b.m32041c());
            }
            C5507f1.h hVarM32042d2 = c7783v0Mo31969b.m32042d();
            Objects.requireNonNull(hVarM32042d2);
            return m32034p(abstractC12719b0Apply, hVarM32042d2);
        }
        if (c7783v0Mo31969b.m32042d() != null && c7783v0Mo31969b.m32045g() != null) {
            z10 = true;
        }
        C12778g.m48582b(z10, "The number of OutputFileOptions for simultaneous capture should be at least two");
        if (abstractC12719b0Apply.mo48443e() != 32) {
            C5507f1.h hVarM32045g = c7783v0Mo31969b.m32045g();
            Objects.requireNonNull(hVarM32045g);
            C5507f1.i iVarM32033o = m32033o(abstractC12719b0Apply, hVarM32045g, c7783v0Mo31969b.m32041c());
            c7783v0Mo31969b.m32049k().m32010u(Barcode.FORMAT_QR_CODE, true);
            return iVarM32033o;
        }
        C5507f1.h hVarM32042d3 = c7783v0Mo31969b.m32042d();
        Objects.requireNonNull(hVarM32042d3);
        C5507f1.i iVarM32034p = m32034p(abstractC12719b0Apply, hVarM32042d3);
        c7783v0Mo31969b.m32049k().m32010u(32, true);
        return iVarM32034p;
    }

    /* JADX INFO: renamed from: m */
    public void m32031m(b bVar) {
        final C7783v0 c7783v0Mo31969b = bVar.mo31969b();
        try {
            AbstractC12719b0<InterfaceC0298d> abstractC12719b0Apply = this.f29485f.apply(bVar);
            int iMo48443e = abstractC12719b0Apply.mo48443e();
            C12778g.m48582b(iMo48443e == 35 || iMo48443e == 256 || iMo48443e == 4101, String.format("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: %s", Integer.valueOf(iMo48443e)));
            final Bitmap bitmapApply = this.f29492m.apply(abstractC12719b0Apply);
            C10212c.m40918e().execute(new Runnable() { // from class: m0.s0
                @Override // java.lang.Runnable
                public final void run() {
                    c7783v0Mo31969b.m32058t(bitmapApply);
                }
            });
        } catch (Exception e10) {
            bVar.mo31968a().close();
            C5555r1.m25292d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m32032n() {
    }

    /* JADX INFO: renamed from: o */
    public final C5507f1.i m32033o(AbstractC12719b0<InterfaceC0298d> abstractC12719b0, C5507f1.h hVar, int i10) {
        AbstractC12719b0<byte[]> abstractC12719b0Apply = this.f29486g.apply(C7732b0.a.m31919c(abstractC12719b0, i10));
        if (abstractC12719b0Apply.m48451i() || this.f29493n != null) {
            abstractC12719b0Apply = m32027i(abstractC12719b0Apply, i10);
        }
        InterfaceC12717a0<C7744f0.a, C5507f1.i> interfaceC12717a0 = this.f29488i;
        Objects.requireNonNull(hVar);
        return interfaceC12717a0.apply(C7744f0.a.m31954c(abstractC12719b0Apply, hVar));
    }

    /* JADX INFO: renamed from: p */
    public final C5507f1.i m32034p(AbstractC12719b0<InterfaceC0298d> abstractC12719b0, C5507f1.h hVar) throws C5515h1 {
        if (this.f29483d == null) {
            if (this.f29482c == null) {
                throw new C5515h1(0, "CameraCharacteristics is null, DngCreator cannot be created", null);
            }
            if (abstractC12719b0.mo48439a().mo34787e() == null) {
                throw new C5515h1(0, "CameraCaptureResult is null, DngCreator cannot be created", null);
            }
            CameraCharacteristics cameraCharacteristics = this.f29482c;
            Objects.requireNonNull(cameraCharacteristics);
            CaptureResult captureResultMo34787e = abstractC12719b0.mo48439a().mo34787e();
            Objects.requireNonNull(captureResultMo34787e);
            this.f29483d = new C7788y(cameraCharacteristics, captureResultMo34787e);
        }
        C7788y c7788y = this.f29483d;
        InterfaceC0298d interfaceC0298dMo48441c = abstractC12719b0.mo48441c();
        int iMo48444f = abstractC12719b0.mo48444f();
        Objects.requireNonNull(hVar);
        return c7788y.apply(C7788y.a.m32096d(interfaceC0298dMo48441c, iMo48444f, hVar));
    }

    /* JADX INFO: renamed from: q */
    public final void m32035q(final C7783v0 c7783v0, final C5515h1 c5515h1) {
        C10212c.m40918e().execute(new Runnable() { // from class: m0.t0
            @Override // java.lang.Runnable
            public final void run() {
                c7783v0.m32059u(c5515h1);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public Void m32036r(a aVar) {
        this.f29484e = aVar;
        aVar.mo31963a().m48516a(new InterfaceC12772a() { // from class: m0.m0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C7781u0.m32020b(this.f29457a, (C7781u0.b) obj);
            }
        });
        aVar.mo31966d().m48516a(new InterfaceC12772a() { // from class: m0.n0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C7781u0.m32022d(this.f29460a, (C7781u0.b) obj);
            }
        });
        this.f29485f = new C7762l0();
        this.f29486g = new C7732b0(this.f29494o);
        this.f29489j = new C7741e0();
        this.f29487h = new C7758k();
        this.f29488i = new C7744f0();
        this.f29490k = new C7750h0();
        this.f29492m = new C7729a0();
        if (aVar.mo31964b() == 35 || this.f29481b != null || this.f29495p) {
            this.f29491l = new C7747g0();
        }
        C12764y c12764y = this.f29481b;
        if (c12764y == null) {
            return null;
        }
        this.f29493n = new C7761l(c12764y);
        return null;
    }

    public C7781u0(Executor executor, CameraCharacteristics cameraCharacteristics, C12764y c12764y, C8503k3 c8503k3) {
        if (C11572b.m44967b(LowMemoryQuirk.class) != null) {
            this.f29480a = C10212c.m40920g(executor);
        } else {
            this.f29480a = executor;
        }
        this.f29481b = c12764y;
        this.f29482c = cameraCharacteristics;
        this.f29494o = c8503k3;
        this.f29495p = c8503k3.m34947a(IncorrectJpegMetadataQuirk.class);
    }
}

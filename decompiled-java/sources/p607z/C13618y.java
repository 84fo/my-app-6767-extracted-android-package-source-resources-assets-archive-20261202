package p607z;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p001a0.C0008c0;
import p062d0.C3489a;
import p117f0.C4764g;
import p117f0.C4769l;
import p144g0.C5507f1;
import p144g0.C5534m0;
import p144g0.C5538n0;
import p144g0.C5555r1;
import p144g0.InterfaceC5533m;
import p282m0.InterfaceC7764m;
import p297n0.AbstractC8549u;
import p297n0.C8503k3;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.C8559w;
import p297n0.C8578z3;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8516n1;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p577y.C12985a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.y */
/* JADX INFO: loaded from: classes.dex */
public class C13618y implements InterfaceC8505l0 {

    /* JADX INFO: renamed from: A */
    public int f49648A;

    /* JADX INFO: renamed from: B */
    public long f49649B;

    /* JADX INFO: renamed from: C */
    public final a f49650C;

    /* JADX INFO: renamed from: b */
    public final b f49651b;

    /* JADX INFO: renamed from: c */
    public final Executor f49652c;

    /* JADX INFO: renamed from: d */
    public final Object f49653d = new Object();

    /* JADX INFO: renamed from: e */
    public final C0008c0 f49654e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8505l0.d f49655f;

    /* JADX INFO: renamed from: g */
    public final C8523o3.b f49656g;

    /* JADX INFO: renamed from: h */
    public final C13496h4 f49657h;

    /* JADX INFO: renamed from: i */
    public final C13490g6 f49658i;

    /* JADX INFO: renamed from: j */
    public final C13617x5 f49659j;

    /* JADX INFO: renamed from: k */
    public final C13567q4 f49660k;

    /* JADX INFO: renamed from: l */
    public final C13580s3 f49661l;

    /* JADX INFO: renamed from: m */
    public InterfaceC13506i6 f49662m;

    /* JADX INFO: renamed from: n */
    public final C4764g f49663n;

    /* JADX INFO: renamed from: o */
    public final C13485g1 f49664o;

    /* JADX INFO: renamed from: p */
    public final C13450b6 f49665p;

    /* JADX INFO: renamed from: q */
    public int f49666q;

    /* JADX INFO: renamed from: r */
    public C5507f1.j f49667r;

    /* JADX INFO: renamed from: s */
    public volatile int f49668s;

    /* JADX INFO: renamed from: t */
    public volatile int f49669t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f49670u;

    /* JADX INFO: renamed from: v */
    public volatile int f49671v;

    /* JADX INFO: renamed from: w */
    public final C3489a f49672w;

    /* JADX INFO: renamed from: x */
    public boolean f49673x;

    /* JADX INFO: renamed from: y */
    public final AtomicLong f49674y;

    /* JADX INFO: renamed from: z */
    public volatile InterfaceFutureC10017x<Void> f49675z;

    /* JADX INFO: renamed from: z.y$a */
    public static final class a extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public Set<AbstractC8549u> f49676a = new HashSet();

        /* JADX INFO: renamed from: b */
        public Map<AbstractC8549u, Executor> f49677b = new ArrayMap();

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: a */
        public void mo35139a(final int i10) {
            for (final AbstractC8549u abstractC8549u : this.f49676a) {
                try {
                    this.f49677b.get(abstractC8549u).execute(new Runnable() { // from class: z.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC8549u.mo35139a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C5555r1.m25292d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(final int i10, final InterfaceC8464e0 interfaceC8464e0) {
            for (final AbstractC8549u abstractC8549u : this.f49676a) {
                try {
                    this.f49677b.get(abstractC8549u).execute(new Runnable() { // from class: z.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC8549u.mo1467b(i10, interfaceC8464e0);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C5555r1.m25292d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: c */
        public void mo35140c(final int i10, final C8559w c8559w) {
            for (final AbstractC8549u abstractC8549u : this.f49676a) {
                try {
                    this.f49677b.get(abstractC8549u).execute(new Runnable() { // from class: z.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC8549u.mo35140c(i10, c8559w);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C5555r1.m25292d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public void m51812h(Executor executor, AbstractC8549u abstractC8549u) {
            this.f49676a.add(abstractC8549u);
            this.f49677b.put(abstractC8549u, executor);
        }

        /* JADX INFO: renamed from: i */
        public void m51813i(AbstractC8549u abstractC8549u) {
            this.f49676a.remove(abstractC8549u);
            this.f49677b.remove(abstractC8549u);
        }
    }

    /* JADX INFO: renamed from: z.y$b */
    public static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a */
        public final Set<c> f49678a = new HashSet();

        /* JADX INFO: renamed from: b */
        public final Executor f49679b;

        public b(Executor executor) {
            this.f49679b = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m51814a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f49678a) {
                if (cVar.mo51271a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f49678a.removeAll(hashSet);
        }

        /* JADX INFO: renamed from: b */
        public void m51815b(c cVar) {
            this.f49678a.add(cVar);
        }

        /* JADX INFO: renamed from: c */
        public void m51816c(c cVar) {
            this.f49678a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f49679b.execute(new Runnable() { // from class: z.z
                @Override // java.lang.Runnable
                public final void run() {
                    C13618y.b.m51814a(this.f49687a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: z.y$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo51271a(TotalCaptureResult totalCaptureResult);
    }

    public C13618y(C0008c0 c0008c0, ScheduledExecutorService scheduledExecutorService, Executor executor, InterfaceC8505l0.d dVar, C8503k3 c8503k3) {
        C8523o3.b bVar = new C8523o3.b();
        this.f49656g = bVar;
        this.f49666q = 0;
        this.f49668s = 0;
        this.f49670u = false;
        this.f49671v = 2;
        this.f49673x = true;
        this.f49674y = new AtomicLong(0L);
        this.f49675z = C10577n.m41845p(null);
        this.f49648A = 1;
        this.f49649B = 0L;
        a aVar = new a();
        this.f49650C = aVar;
        this.f49654e = c0008c0;
        this.f49655f = dVar;
        this.f49652c = executor;
        this.f49665p = new C13450b6(executor);
        b bVar2 = new b(executor);
        this.f49651b = bVar2;
        bVar.m35028B(this.f49648A);
        bVar.m35039j(C13455c3.m51193e(bVar2));
        bVar.m35039j(aVar);
        this.f49661l = new C13580s3(this, c0008c0, executor);
        this.f49657h = new C13496h4(this, scheduledExecutorService, executor, c8503k3);
        this.f49658i = new C13490g6(this, c0008c0, executor);
        this.f49659j = new C13617x5(this, c0008c0, executor);
        this.f49669t = c0008c0.m11c();
        this.f49660k = new C13567q4(this, c0008c0, executor);
        this.f49662m = new C13538m6(c0008c0, executor);
        this.f49672w = new C3489a(c8503k3);
        this.f49663n = new C4764g(this, executor);
        this.f49664o = new C13485g1(this, c0008c0, c8503k3, executor, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ boolean m51752A(long j10, C13018c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!m51755e0(totalCaptureResult, j10)) {
            return false;
        }
        aVar.m49680c(null);
        return true;
    }

    /* JADX INFO: renamed from: R */
    public static int m51753R(C0008c0 c0008c0, int i10) {
        int[] iArr = (int[]) c0008c0.m9a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m51754c0(i10, iArr)) {
            return i10;
        }
        return m51754c0(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m51754c0(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m51755e0(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C8578z3) && (l10 = (Long) ((C8578z3) tag).m35278d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m51756p(final C13618y c13618y, final C13018c.a aVar) {
        c13618y.getClass();
        try {
            c13618y.f49652c.execute(new Runnable() { // from class: z.n
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m49680c(Boolean.valueOf(this.f49363a.f49673x));
                }
            });
            return "isRepeatingRequestAvailable";
        } catch (RejectedExecutionException unused) {
            aVar.m49683f(new RuntimeException("Unable to check if repeating request is available. Camera executor shut down."));
            return "isRepeatingRequestAvailable";
        }
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m51757q() {
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m51758r() {
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Object m51762v(C13618y c13618y, final long j10, final C13018c.a aVar) {
        c13618y.getClass();
        c13618y.m51767B(new c() { // from class: z.p
            @Override // p607z.C13618y.c
            /* JADX INFO: renamed from: a */
            public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                return C13618y.m51752A(j10, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ Object m51764x(final C13618y c13618y, final C13018c.a aVar) {
        c13618y.f49652c.execute(new Runnable() { // from class: z.m
            @Override // java.lang.Runnable
            public final void run() {
                C13618y c13618y2 = this.f49326a;
                C10577n.m41849t(c13618y2.m51808t0(c13618y2.m51807s0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* JADX INFO: renamed from: B */
    public void m51767B(c cVar) {
        this.f49651b.m51815b(cVar);
    }

    /* JADX INFO: renamed from: C */
    public void m51768C(final Executor executor, final AbstractC8549u abstractC8549u) {
        this.f49652c.execute(new Runnable() { // from class: z.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f49485a.f49650C.m51812h(executor, abstractC8549u);
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public void m51769D() {
        synchronized (this.f49653d) {
            try {
                int i10 = this.f49666q;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f49666q = i10 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m51770E(boolean z10) {
        if (this.f49670u == z10) {
            return;
        }
        if (z10 && m51794f0()) {
            m51797i0();
            this.f49668s = 0;
            this.f49659j.m51746f();
        }
        this.f49670u = z10;
        m51807s0();
    }

    /* JADX INFO: renamed from: F */
    public void m51771F(int i10) {
        if (this.f49670u) {
            return;
        }
        this.f49668s = i10;
        if (i10 == 0) {
            m51797i0();
        }
        m51807s0();
    }

    /* JADX INFO: renamed from: G */
    public Rect m51772G() {
        return this.f49658i.m51362g();
    }

    /* JADX INFO: renamed from: H */
    public int m51773H() {
        return this.f49671v;
    }

    /* JADX INFO: renamed from: I */
    public C13496h4 m51774I() {
        return this.f49657h;
    }

    /* JADX INFO: renamed from: J */
    public C13567q4 m51775J() {
        return this.f49660k;
    }

    /* JADX INFO: renamed from: K */
    public int m51776K() {
        Integer num = (Integer) this.f49654e.m9a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: L */
    public int m51777L() {
        Integer num = (Integer) this.f49654e.m9a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: M */
    public int m51778M() {
        Integer num = (Integer) this.f49654e.m9a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: N */
    public C5507f1.j m51779N() {
        return this.f49667r;
    }

    /* JADX INFO: renamed from: O */
    public C8523o3 m51780O() {
        this.f49656g.m35028B(this.f49648A);
        this.f49656g.m35051w(m51781P());
        this.f49656g.m35044o("CameraControlSessionUpdateId", Long.valueOf(this.f49649B));
        return this.f49656g.m35045p();
    }

    /* JADX INFO: renamed from: P */
    public InterfaceC8516n1 m51781P() {
        C12985a.a aVar = new C12985a.a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        InterfaceC8516n1.c cVar = InterfaceC8516n1.c.REQUIRED;
        aVar.m49588g(key, 1, cVar);
        this.f49657h.m51401n(aVar);
        this.f49658i.m51361e(aVar);
        int iM18560a = this.f49657h.m51390G() ? 5 : 1;
        if (this.f49670u) {
            iM18560a = 6;
        } else if (m51794f0()) {
            aVar.m49588g(CaptureRequest.FLASH_MODE, 2, cVar);
            if (Build.VERSION.SDK_INT >= 35) {
                if (this.f49668s == 1) {
                    aVar.m49588g(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.f49669t), cVar);
                } else if (this.f49668s == 2) {
                    aVar.m49588g(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.f49654e.m11c()), cVar);
                }
            }
        } else {
            int i10 = this.f49671v;
            if (i10 == 0) {
                iM18560a = this.f49672w.m18560a(2);
            } else if (i10 == 1) {
                iM18560a = 3;
            } else if (i10 == 2) {
                iM18560a = 1;
            }
        }
        aVar.m49588g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m51782Q(iM18560a)), cVar);
        aVar.m49588g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(m51784T(1)), cVar);
        this.f49661l.m51612c(aVar);
        this.f49663n.m22597i(aVar);
        return aVar.m49584b();
    }

    /* JADX INFO: renamed from: Q */
    public int m51782Q(int i10) {
        return m51753R(this.f49654e, i10);
    }

    /* JADX INFO: renamed from: S */
    public int m51783S(int i10) {
        int[] iArr = (int[]) this.f49654e.m9a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m51754c0(i10, iArr)) {
            return i10;
        }
        if (m51754c0(4, iArr)) {
            return 4;
        }
        return m51754c0(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: T */
    public final int m51784T(int i10) {
        int[] iArr = (int[]) this.f49654e.m9a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m51754c0(i10, iArr)) {
            return i10;
        }
        return m51754c0(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: U */
    public C13617x5 m51785U() {
        return this.f49659j;
    }

    /* JADX INFO: renamed from: V */
    public int m51786V() {
        int i10;
        synchronized (this.f49653d) {
            i10 = this.f49666q;
        }
        return i10;
    }

    /* JADX INFO: renamed from: W */
    public C13490g6 m51787W() {
        return this.f49658i;
    }

    /* JADX INFO: renamed from: X */
    public InterfaceC13506i6 m51788X() {
        return this.f49662m;
    }

    /* JADX INFO: renamed from: Y */
    public void m51789Y() {
        synchronized (this.f49653d) {
            this.f49666q++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m51790Z() {
        return m51786V() > 0;
    }

    @Override // p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo25252a(boolean z10) {
        return !m51790Z() ? C10577n.m41843n(new InterfaceC5533m.a("Camera is not active.")) : C10577n.m41848s(this.f49659j.m51744d(z10));
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m51791a0() {
        int iM51183e = this.f49665p.m51183e();
        C5555r1.m25289a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iM51183e);
        return iM51183e > 0;
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: b */
    public void mo34724b(C8523o3.b bVar) {
        this.f49662m.mo51458b(bVar);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m51792b0() {
        return this.f49670u;
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: c */
    public void mo34725c() {
        this.f49662m.mo51459c();
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: d */
    public void mo34726d() {
        this.f49665p.m51182c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public final boolean m51793d0() {
        try {
            return ((Boolean) C13018c.m49677a(new C13018c.c() { // from class: z.s
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13618y.m51756p(this.f49473a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if repeating request is available.", e10);
        }
    }

    @Override // p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> mo25253e(float f10) {
        return !m51790Z() ? C10577n.m41843n(new InterfaceC5533m.a("Camera is not active.")) : C10577n.m41848s(this.f49658i.m51365m(f10));
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<List<Void>> mo6197f(final List<C8506l1> list, final int i10, final int i11) {
        if (m51790Z()) {
            final int iM51773H = m51773H();
            return C10567d.m41825c(C10577n.m41848s(this.f49675z)).m41829g(new InterfaceC10564a() { // from class: z.q
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return this.f49412a.f49664o.m51248h(list, i10, iM51773H, i11);
                }
            }, this.f49652c);
        }
        C5555r1.m25300l("Camera2CameraControlImp", "Camera is not active.");
        return C10577n.m41843n(new InterfaceC5533m.a("Camera is not active."));
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m51794f0() {
        return this.f49668s != 0;
    }

    @Override // p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: g */
    public InterfaceFutureC10017x<Void> mo25254g(float f10) {
        return !m51790Z() ? C10577n.m41843n(new InterfaceC5533m.a("Camera is not active.")) : C10577n.m41848s(this.f49658i.m51366n(f10));
    }

    /* JADX INFO: renamed from: g0 */
    public void m51795g0(c cVar) {
        this.f49651b.m51816c(cVar);
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: h */
    public void mo34727h(C5507f1.j jVar) {
        this.f49667r = jVar;
    }

    /* JADX INFO: renamed from: h0 */
    public void m51796h0(final AbstractC8549u abstractC8549u) {
        this.f49652c.execute(new Runnable() { // from class: z.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f49264a.f49650C.m51813i(abstractC8549u);
            }
        });
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: i */
    public void mo34728i(int i10) {
        if (!m51790Z()) {
            C5555r1.m25300l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f49671v = i10;
        C5555r1.m25289a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f49671v);
        InterfaceC13506i6 interfaceC13506i6 = this.f49662m;
        boolean z10 = true;
        if (this.f49671v != 1 && this.f49671v != 0) {
            z10 = false;
        }
        interfaceC13506i6.mo51460d(z10);
        this.f49675z = m51806r0();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m51797i0() {
        C8506l1.a aVar = new C8506l1.a();
        aVar.m34987v(this.f49648A);
        aVar.m34988w(true);
        C12985a.a aVar2 = new C12985a.a();
        aVar2.m49587f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m51782Q(1)));
        aVar2.m49587f(CaptureRequest.FLASH_MODE, 0);
        aVar.m34972e(aVar2.m49584b());
        m51805q0(Collections.singletonList(aVar.m34975h()));
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: j */
    public InterfaceC8516n1 mo34729j() {
        return this.f49663n.m22602n();
    }

    /* JADX INFO: renamed from: j0 */
    public void m51798j0() {
        m51803o0(1);
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: k */
    public void mo34730k() {
        this.f49665p.m51184f();
    }

    /* JADX INFO: renamed from: k0 */
    public void m51799k0(boolean z10) {
        C5555r1.m25289a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f49657h.m51391J(z10);
        this.f49658i.m51364l(z10);
        this.f49660k.m51589d(z10);
        this.f49659j.m51749i(z10);
        this.f49661l.m51611b(z10);
        this.f49663n.m22603o(z10);
        if (z10) {
            return;
        }
        this.f49667r = null;
        this.f49665p.m51185h();
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: l */
    public void mo34731l(InterfaceC8516n1 interfaceC8516n1) {
        this.f49663n.m22595g(C4769l.a.m22614d(interfaceC8516n1).m22615c()).mo39979a(new Runnable() { // from class: z.u
            @Override // java.lang.Runnable
            public final void run() {
                C13618y.m51757q();
            }
        }, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: l0 */
    public void m51800l0(boolean z10) {
        this.f49673x = z10;
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: m */
    public InterfaceFutureC10017x<InterfaceC7764m> mo34732m(final int i10, final int i11) {
        if (m51790Z()) {
            final int iM51773H = m51773H();
            return C10567d.m41825c(C10577n.m41848s(this.f49675z)).m41829g(new InterfaceC10564a() { // from class: z.r
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C10577n.m41845p(this.f49449a.f49664o.m51245c(i10, iM51773H, i11));
                }
            }, this.f49652c);
        }
        C5555r1.m25300l("Camera2CameraControlImp", "Camera is not active.");
        return C10577n.m41843n(new InterfaceC5533m.a("Camera is not active."));
    }

    /* JADX INFO: renamed from: m0 */
    public void m51801m0(boolean z10) {
        this.f49660k.m51591f(z10);
    }

    @Override // p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: n */
    public void mo34733n() {
        this.f49663n.m22598j().mo39979a(new Runnable() { // from class: z.l
            @Override // java.lang.Runnable
            public final void run() {
                C13618y.m51758r();
            }
        }, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: n0 */
    public void m51802n0(Rational rational) {
        this.f49657h.m51392K(rational);
    }

    @Override // p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: o */
    public InterfaceFutureC10017x<C5538n0> mo25255o(C5534m0 c5534m0) {
        if (m51790Z()) {
            return !m51793d0() ? C10577n.m41843n(new InterfaceC5533m.a("Repeating request is not available possibly because it's disable for the ImageCapture.")) : C10577n.m41848s(this.f49657h.m51395N(c5534m0));
        }
        return C10577n.m41843n(new InterfaceC5533m.a("Camera is not active."));
    }

    /* JADX INFO: renamed from: o0 */
    public void m51803o0(int i10) {
        this.f49648A = i10;
        this.f49657h.m51393L(i10);
        this.f49664o.m51247g(this.f49648A);
    }

    /* JADX INFO: renamed from: p0 */
    public void m51804p0(boolean z10) {
        this.f49662m.mo51461e(z10);
    }

    /* JADX INFO: renamed from: q0 */
    public void m51805q0(List<C8506l1> list) {
        this.f49655f.mo34951b(list);
    }

    /* JADX INFO: renamed from: r0 */
    public InterfaceFutureC10017x<Void> m51806r0() {
        return C10577n.m41848s(C13018c.m49677a(new C13018c.c() { // from class: z.k
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13618y.m51764x(this.f49276a, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: s0 */
    public long m51807s0() {
        this.f49649B = this.f49674y.getAndIncrement();
        this.f49655f.mo34950a();
        return this.f49649B;
    }

    /* JADX INFO: renamed from: t0 */
    public final InterfaceFutureC10017x<Void> m51808t0(final long j10) {
        return C13018c.m49677a(new C13018c.c() { // from class: z.o
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13618y.m51762v(this.f49388a, j10, aVar);
            }
        });
    }
}

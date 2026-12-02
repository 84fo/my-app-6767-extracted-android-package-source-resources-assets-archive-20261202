package p607z;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p062d0.C3502l;
import p144g0.C5534m0;
import p144g0.C5538n0;
import p144g0.C5555r1;
import p144g0.C5567u1;
import p144g0.InterfaceC5533m;
import p297n0.AbstractC8549u;
import p297n0.C8503k3;
import p297n0.C8506l1;
import p297n0.C8559w;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8516n1;
import p404r0.C10577n;
import p577y.C12985a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.h4 */
/* JADX INFO: loaded from: classes.dex */
public class C13496h4 {

    /* JADX INFO: renamed from: x */
    public static final MeteringRectangle[] f49215x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a */
    public final C13618y f49216a;

    /* JADX INFO: renamed from: b */
    public final Executor f49217b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f49218c;

    /* JADX INFO: renamed from: f */
    public final C3502l f49221f;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture<?> f49224i;

    /* JADX INFO: renamed from: j */
    public ScheduledFuture<?> f49225j;

    /* JADX INFO: renamed from: q */
    public MeteringRectangle[] f49232q;

    /* JADX INFO: renamed from: r */
    public MeteringRectangle[] f49233r;

    /* JADX INFO: renamed from: s */
    public MeteringRectangle[] f49234s;

    /* JADX INFO: renamed from: t */
    public C13018c.a<C5538n0> f49235t;

    /* JADX INFO: renamed from: u */
    public C13018c.a<Void> f49236u;

    /* JADX INFO: renamed from: v */
    public boolean f49237v;

    /* JADX INFO: renamed from: w */
    public C13618y.c f49238w;

    /* JADX INFO: renamed from: d */
    public volatile boolean f49219d = false;

    /* JADX INFO: renamed from: e */
    public volatile Rational f49220e = null;

    /* JADX INFO: renamed from: g */
    public boolean f49222g = false;

    /* JADX INFO: renamed from: h */
    public Integer f49223h = 0;

    /* JADX INFO: renamed from: k */
    public long f49226k = 0;

    /* JADX INFO: renamed from: l */
    public boolean f49227l = false;

    /* JADX INFO: renamed from: m */
    public boolean f49228m = false;

    /* JADX INFO: renamed from: n */
    public int f49229n = 1;

    /* JADX INFO: renamed from: o */
    public C13618y.c f49230o = null;

    /* JADX INFO: renamed from: p */
    public C13618y.c f49231p = null;

    /* JADX INFO: renamed from: z.h4$a */
    public class a extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f49239a;

        public a(C13018c.a aVar) {
            this.f49239a = aVar;
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: a */
        public void mo35139a(int i10) {
            C13018c.a aVar = this.f49239a;
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is closed"));
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            C13018c.a aVar = this.f49239a;
            if (aVar != null) {
                aVar.m49680c(interfaceC8464e0);
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: c */
        public void mo35140c(int i10, C8559w c8559w) {
            C13018c.a aVar = this.f49239a;
            if (aVar != null) {
                aVar.m49683f(new InterfaceC8505l0.c(c8559w));
            }
        }
    }

    /* JADX INFO: renamed from: z.h4$b */
    public class b extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f49241a;

        public b(C13018c.a aVar) {
            this.f49241a = aVar;
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: a */
        public void mo35139a(int i10) {
            C13018c.a aVar = this.f49241a;
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is closed"));
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            if (this.f49241a != null) {
                C5555r1.m25289a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f49241a.m49680c(null);
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: c */
        public void mo35140c(int i10, C8559w c8559w) {
            C13018c.a aVar = this.f49241a;
            if (aVar != null) {
                aVar.m49683f(new InterfaceC8505l0.c(c8559w));
            }
        }
    }

    public C13496h4(C13618y c13618y, ScheduledExecutorService scheduledExecutorService, Executor executor, C8503k3 c8503k3) {
        MeteringRectangle[] meteringRectangleArr = f49215x;
        this.f49232q = meteringRectangleArr;
        this.f49233r = meteringRectangleArr;
        this.f49234s = meteringRectangleArr;
        this.f49235t = null;
        this.f49236u = null;
        this.f49237v = false;
        this.f49238w = null;
        this.f49216a = c13618y;
        this.f49217b = executor;
        this.f49218c = scheduledExecutorService;
        this.f49221f = new C3502l(c8503k3);
    }

    /* JADX INFO: renamed from: C */
    public static PointF m51369C(C5567u1 c5567u1, Rational rational, Rational rational2, int i10, C3502l c3502l) {
        if (c5567u1.m25351b() != null) {
            rational2 = c5567u1.m25351b();
        }
        PointF pointFM18579a = c3502l.m18579a(c5567u1, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFM18579a.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointFM18579a.y) * (1.0f / fDoubleValue);
                return pointFM18579a;
            }
            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
            pointFM18579a.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointFM18579a.x) * (1.0f / fDoubleValue2);
        }
        return pointFM18579a;
    }

    /* JADX INFO: renamed from: D */
    public static MeteringRectangle m51370D(C5567u1 c5567u1, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iM25350a = ((int) (c5567u1.m25350a() * rect.width())) / 2;
        int iM25350a2 = ((int) (c5567u1.m25350a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iM25350a, iHeight - iM25350a2, iWidth + iM25350a, iHeight + iM25350a2);
        rect2.left = m51372I(rect2.left, rect.right, rect.left);
        rect2.right = m51372I(rect2.right, rect.right, rect.left);
        rect2.top = m51372I(rect2.top, rect.bottom, rect.top);
        rect2.bottom = m51372I(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m51371H(C5567u1 c5567u1) {
        return c5567u1.m25352c() >= 0.0f && c5567u1.m25352c() <= 1.0f && c5567u1.m25353d() >= 0.0f && c5567u1.m25353d() <= 1.0f;
    }

    /* JADX INFO: renamed from: I */
    public static int m51372I(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m51373a(C13496h4 c13496h4, int i10, long j10, TotalCaptureResult totalCaptureResult) {
        c13496h4.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !C13618y.m51755e0(totalCaptureResult, j10)) {
            return false;
        }
        c13496h4.m51407t();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m51374b(C13496h4 c13496h4, boolean z10, C13018c.a aVar) {
        c13496h4.f49216a.m51795g0(c13496h4.f49238w);
        c13496h4.f49237v = z10;
        c13496h4.m51410w(aVar);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m51375c(final C13496h4 c13496h4, final C5534m0 c5534m0, final long j10, final C13018c.a aVar) {
        c13496h4.f49217b.execute(new Runnable() { // from class: z.u3
            @Override // java.lang.Runnable
            public final void run() {
                this.f49593a.m51397P(aVar, c5534m0, j10);
            }
        });
        return "startFocusAndMetering";
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m51378f(final C13496h4 c13496h4, final boolean z10, final C13018c.a aVar) {
        c13496h4.f49217b.execute(new Runnable() { // from class: z.g4
            @Override // java.lang.Runnable
            public final void run() {
                C13496h4.m51374b(this.f49163a, z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ boolean m51380h(C13496h4 c13496h4, long j10, C13018c.a aVar, TotalCaptureResult totalCaptureResult) {
        c13496h4.getClass();
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        C5555r1.m25289a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != c13496h4.f49237v || !C13618y.m51755e0(totalCaptureResult, j10)) {
            return false;
        }
        C5555r1.m25289a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.m49680c(null);
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m51381i(final C13496h4 c13496h4, final C13018c.a aVar) {
        c13496h4.f49217b.execute(new Runnable() { // from class: z.v3
            @Override // java.lang.Runnable
            public final void run() {
                this.f49608a.m51399R(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m51382j(C13496h4 c13496h4, long j10) {
        if (j10 == c13496h4.f49226k) {
            c13496h4.f49228m = false;
            c13496h4.m51406s(false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ boolean m51383k(C13496h4 c13496h4, boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        c13496h4.getClass();
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (c13496h4.m51394M()) {
            if (!z10 || num == null) {
                c13496h4.f49228m = true;
                c13496h4.f49227l = true;
            } else if (c13496h4.f49223h.intValue() == 3) {
                if (num.intValue() == 4) {
                    c13496h4.f49228m = true;
                    c13496h4.f49227l = true;
                } else if (num.intValue() == 5) {
                    c13496h4.f49228m = false;
                    c13496h4.f49227l = true;
                }
            }
        }
        if (c13496h4.f49227l && C13618y.m51755e0(totalCaptureResult, j10)) {
            c13496h4.m51406s(c13496h4.f49228m);
            return true;
        }
        if (!c13496h4.f49223h.equals(num) && num != null) {
            c13496h4.f49223h = num;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m51384l(C13496h4 c13496h4, long j10) {
        if (j10 == c13496h4.f49226k) {
            c13496h4.m51404q();
        }
    }

    /* JADX INFO: renamed from: A */
    public int m51386A() {
        return this.f49229n != 3 ? 4 : 3;
    }

    /* JADX INFO: renamed from: B */
    public final Rational m51387B() {
        if (this.f49220e != null) {
            return this.f49220e;
        }
        Rect rectM51772G = this.f49216a.m51772G();
        return new Rational(rectM51772G.width(), rectM51772G.height());
    }

    /* JADX INFO: renamed from: E */
    public final List<MeteringRectangle> m51388E(List<C5567u1> list, int i10, Rational rational, Rect rect, int i11) {
        if (list.isEmpty() || i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        for (C5567u1 c5567u1 : list) {
            if (arrayList.size() == i10) {
                break;
            }
            if (m51371H(c5567u1)) {
                MeteringRectangle meteringRectangleM51370D = m51370D(c5567u1, m51369C(c5567u1, rational2, rational, i11, this.f49221f), rect);
                if (meteringRectangleM51370D.getWidth() != 0 && meteringRectangleM51370D.getHeight() != 0) {
                    arrayList.add(meteringRectangleM51370D);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m51389F() {
        return this.f49216a.m51783S(1) == 1;
    }

    /* JADX INFO: renamed from: G */
    public boolean m51390G() {
        return this.f49237v;
    }

    /* JADX INFO: renamed from: J */
    public void m51391J(boolean z10) {
        if (z10 == this.f49219d) {
            return;
        }
        this.f49219d = z10;
        if (this.f49219d) {
            return;
        }
        m51404q();
    }

    /* JADX INFO: renamed from: K */
    public void m51392K(Rational rational) {
        this.f49220e = rational;
    }

    /* JADX INFO: renamed from: L */
    public void m51393L(int i10) {
        this.f49229n = i10;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m51394M() {
        return this.f49232q.length > 0;
    }

    /* JADX INFO: renamed from: N */
    public InterfaceFutureC10017x<C5538n0> m51395N(C5534m0 c5534m0) {
        return m51396O(c5534m0, 5000L);
    }

    /* JADX INFO: renamed from: O */
    public InterfaceFutureC10017x<C5538n0> m51396O(final C5534m0 c5534m0, final long j10) {
        return C13018c.m49677a(new C13018c.c() { // from class: z.x3
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13496h4.m51375c(this.f49629a, c5534m0, j10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    public void m51397P(C13018c.a<C5538n0> aVar, C5534m0 c5534m0, long j10) {
        if (!this.f49219d) {
            aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            return;
        }
        Rect rectM51772G = this.f49216a.m51772G();
        Rational rationalM51387B = m51387B();
        List<MeteringRectangle> listM51388E = m51388E(c5534m0.m25258c(), this.f49216a.m51777L(), rationalM51387B, rectM51772G, 1);
        List<MeteringRectangle> listM51388E2 = m51388E(c5534m0.m25257b(), this.f49216a.m51776K(), rationalM51387B, rectM51772G, 2);
        List<MeteringRectangle> listM51388E3 = m51388E(c5534m0.m25259d(), this.f49216a.m51778M(), rationalM51387B, rectM51772G, 4);
        if (listM51388E.isEmpty() && listM51388E2.isEmpty() && listM51388E3.isEmpty()) {
            aVar.m49683f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        m51412y("Cancelled by another startFocusAndMetering()");
        m51413z("Cancelled by another startFocusAndMetering()");
        m51408u();
        this.f49235t = aVar;
        MeteringRectangle[] meteringRectangleArr = f49215x;
        m51411x((MeteringRectangle[]) listM51388E.toArray(meteringRectangleArr), (MeteringRectangle[]) listM51388E2.toArray(meteringRectangleArr), (MeteringRectangle[]) listM51388E3.toArray(meteringRectangleArr), c5534m0, j10);
    }

    /* JADX INFO: renamed from: Q */
    public InterfaceFutureC10017x<Void> m51398Q() {
        return C13018c.m49677a(new C13018c.c() { // from class: z.f4
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13496h4.m51381i(this.f49103a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: R */
    public void m51399R(C13018c.a<Void> aVar) {
        C5555r1.m25289a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f49219d) {
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
                return;
            }
            return;
        }
        C8506l1.a aVar2 = new C8506l1.a();
        aVar2.m34987v(this.f49229n);
        aVar2.m34988w(true);
        C12985a.a aVar3 = new C12985a.a();
        aVar3.m49587f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.m34972e(aVar3.m49584b());
        aVar2.m34970c(new b(aVar));
        this.f49216a.m51805q0(Collections.singletonList(aVar2.m34975h()));
    }

    /* JADX INFO: renamed from: S */
    public void m51400S(C13018c.a<InterfaceC8464e0> aVar, boolean z10) {
        if (!this.f49219d) {
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
                return;
            }
            return;
        }
        C8506l1.a aVar2 = new C8506l1.a();
        aVar2.m34987v(this.f49229n);
        aVar2.m34988w(true);
        C12985a.a aVar3 = new C12985a.a();
        aVar3.m49587f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            aVar3.m49588g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f49216a.m51782Q(1)), InterfaceC8516n1.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.m34972e(aVar3.m49584b());
        aVar2.m34970c(new a(aVar));
        this.f49216a.m51805q0(Collections.singletonList(aVar2.m34975h()));
    }

    /* JADX INFO: renamed from: n */
    public void m51401n(C12985a.a aVar) {
        int iM51386A = this.f49222g ? 1 : m51386A();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f49216a.m51783S(iM51386A));
        InterfaceC8516n1.c cVar = InterfaceC8516n1.c.REQUIRED;
        aVar.m49588g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f49232q;
        if (meteringRectangleArr.length != 0) {
            aVar.m49588g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f49233r;
        if (meteringRectangleArr2.length != 0) {
            aVar.m49588g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f49234s;
        if (meteringRectangleArr3.length != 0) {
            aVar.m49588g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m51402o(boolean z10, boolean z11) {
        if (this.f49219d) {
            C8506l1.a aVar = new C8506l1.a();
            aVar.m34988w(true);
            aVar.m34987v(this.f49229n);
            C12985a.a aVar2 = new C12985a.a();
            if (z10) {
                aVar2.m49587f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                aVar2.m49587f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.m34972e(aVar2.m49584b());
            this.f49216a.m51805q0(Collections.singletonList(aVar.m34975h()));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m51403p(C13018c.a<Void> aVar) {
        m51413z("Cancelled by another cancelFocusAndMetering()");
        m51412y("Cancelled by cancelFocusAndMetering()");
        this.f49236u = aVar;
        m51408u();
        m51405r();
        if (m51394M()) {
            m51402o(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f49215x;
        this.f49232q = meteringRectangleArr;
        this.f49233r = meteringRectangleArr;
        this.f49234s = meteringRectangleArr;
        this.f49222g = false;
        final long jM51807s0 = this.f49216a.m51807s0();
        if (this.f49236u != null) {
            final int iM51783S = this.f49216a.m51783S(m51386A());
            C13618y.c cVar = new C13618y.c() { // from class: z.y3
                @Override // p607z.C13618y.c
                /* JADX INFO: renamed from: a */
                public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                    return C13496h4.m51373a(this.f49683a, iM51783S, jM51807s0, totalCaptureResult);
                }
            };
            this.f49231p = cVar;
            this.f49216a.m51767B(cVar);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m51404q() {
        m51403p(null);
    }

    /* JADX INFO: renamed from: r */
    public final void m51405r() {
        ScheduledFuture<?> scheduledFuture = this.f49225j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f49225j = null;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m51406s(boolean z10) {
        m51405r();
        C13018c.a<C5538n0> aVar = this.f49235t;
        if (aVar != null) {
            aVar.m49680c(C5538n0.m25275a(z10));
            this.f49235t = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m51407t() {
        C13018c.a<Void> aVar = this.f49236u;
        if (aVar != null) {
            aVar.m49680c(null);
            this.f49236u = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m51408u() {
        ScheduledFuture<?> scheduledFuture = this.f49224i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f49224i = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public InterfaceFutureC10017x<Void> m51409v(final boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i10);
            return C10577n.m41845p(null);
        }
        if (this.f49216a.m51782Q(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return C10577n.m41845p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return C13018c.m49677a(new C13018c.c() { // from class: z.e4
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13496h4.m51378f(this.f49085a, z10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public final void m51410w(final C13018c.a<Void> aVar) {
        if (!this.f49219d) {
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            }
        } else {
            final long jM51807s0 = this.f49216a.m51807s0();
            C13618y.c cVar = new C13618y.c() { // from class: z.w3
                @Override // p607z.C13618y.c
                /* JADX INFO: renamed from: a */
                public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                    return C13496h4.m51380h(this.f49620a, jM51807s0, aVar, totalCaptureResult);
                }
            };
            this.f49238w = cVar;
            this.f49216a.m51767B(cVar);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m51411x(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, C5534m0 c5534m0, long j10) {
        final long jM51807s0;
        this.f49216a.m51795g0(this.f49230o);
        m51408u();
        m51405r();
        this.f49232q = meteringRectangleArr;
        this.f49233r = meteringRectangleArr2;
        this.f49234s = meteringRectangleArr3;
        if (m51394M()) {
            this.f49222g = true;
            this.f49227l = false;
            this.f49228m = false;
            jM51807s0 = this.f49216a.m51807s0();
            m51400S(null, true);
        } else {
            this.f49222g = false;
            this.f49227l = true;
            this.f49228m = false;
            jM51807s0 = this.f49216a.m51807s0();
        }
        this.f49223h = 0;
        final boolean zM51389F = m51389F();
        C13618y.c cVar = new C13618y.c() { // from class: z.z3
            @Override // p607z.C13618y.c
            /* JADX INFO: renamed from: a */
            public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                return C13496h4.m51383k(this.f49708a, zM51389F, jM51807s0, totalCaptureResult);
            }
        };
        this.f49230o = cVar;
        this.f49216a.m51767B(cVar);
        final long j11 = this.f49226k + 1;
        this.f49226k = j11;
        Runnable runnable = new Runnable() { // from class: z.a4
            @Override // java.lang.Runnable
            public final void run() {
                C13496h4 c13496h4 = this.f49018a;
                c13496h4.f49217b.execute(new Runnable() { // from class: z.d4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13496h4.m51382j(c13496h4, j);
                    }
                });
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f49218c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f49225j = scheduledExecutorService.schedule(runnable, j10, timeUnit);
        if (c5534m0.m25260e()) {
            this.f49224i = this.f49218c.schedule(new Runnable() { // from class: z.b4
                @Override // java.lang.Runnable
                public final void run() {
                    C13496h4 c13496h4 = this.f49028a;
                    c13496h4.f49217b.execute(new Runnable() { // from class: z.c4
                        @Override // java.lang.Runnable
                        public final void run() {
                            C13496h4.m51384l(c13496h4, j);
                        }
                    });
                }
            }, c5534m0.m25256a(), timeUnit);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m51412y(String str) {
        this.f49216a.m51795g0(this.f49230o);
        C13018c.a<C5538n0> aVar = this.f49235t;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a(str));
            this.f49235t = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m51413z(String str) {
        this.f49216a.m51795g0(this.f49231p);
        C13018c.a<Void> aVar = this.f49236u;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a(str));
            this.f49236u = null;
        }
    }
}

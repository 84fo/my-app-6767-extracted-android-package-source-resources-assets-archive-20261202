package p607z;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.concurrent.Executor;
import p001a0.C0008c0;
import p144g0.C5555r1;
import p144g0.InterfaceC5533m;
import p144g0.InterfaceC5588z2;
import p404r0.C10577n;
import p433s0.AbstractC10860h;
import p577y.C12985a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.g6 */
/* JADX INFO: loaded from: classes.dex */
public final class C13490g6 {

    /* JADX INFO: renamed from: a */
    public final C13618y f49200a;

    /* JADX INFO: renamed from: b */
    public final Executor f49201b;

    /* JADX INFO: renamed from: c */
    public final C13498h6 f49202c;

    /* JADX INFO: renamed from: d */
    public final C0685d0<InterfaceC5588z2> f49203d;

    /* JADX INFO: renamed from: e */
    public final b f49204e;

    /* JADX INFO: renamed from: f */
    public boolean f49205f = false;

    /* JADX INFO: renamed from: g */
    public C13618y.c f49206g = new a();

    /* JADX INFO: renamed from: z.g6$a */
    public class a implements C13618y.c {
        public a() {
        }

        @Override // p607z.C13618y.c
        /* JADX INFO: renamed from: a */
        public boolean mo51271a(TotalCaptureResult totalCaptureResult) {
            C13490g6.this.f49204e.mo51186a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: renamed from: z.g6$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo51186a(TotalCaptureResult totalCaptureResult);

        /* JADX INFO: renamed from: b */
        float mo51187b();

        /* JADX INFO: renamed from: c */
        void mo51188c();

        /* JADX INFO: renamed from: d */
        float mo51189d();

        /* JADX INFO: renamed from: e */
        void mo51190e(float f10, C13018c.a<Void> aVar);

        /* JADX INFO: renamed from: f */
        Rect mo51191f();

        /* JADX INFO: renamed from: g */
        void mo51192g(C12985a.a aVar);
    }

    public C13490g6(C13618y c13618y, C0008c0 c0008c0, Executor executor) {
        this.f49200a = c13618y;
        this.f49201b = executor;
        b bVarM51357f = m51357f(c0008c0);
        this.f49204e = bVarM51357f;
        C13498h6 c13498h6 = new C13498h6(bVarM51357f.mo51189d(), bVarM51357f.mo51187b());
        this.f49202c = c13498h6;
        c13498h6.m51439f(1.0f);
        this.f49203d = new C0685d0<>(AbstractC10860h.m42841f(c13498h6));
        c13618y.m51767B(this.f49206g);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m51355c(final C13490g6 c13490g6, final InterfaceC5588z2 interfaceC5588z2, final C13018c.a aVar) {
        c13490g6.f49201b.execute(new Runnable() { // from class: z.d6
            @Override // java.lang.Runnable
            public final void run() {
                this.f49070a.m51367o(aVar, interfaceC5588z2);
            }
        });
        return "setLinearZoom";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m51356d(final C13490g6 c13490g6, final InterfaceC5588z2 interfaceC5588z2, final C13018c.a aVar) {
        c13490g6.f49201b.execute(new Runnable() { // from class: z.c6
            @Override // java.lang.Runnable
            public final void run() {
                this.f49054a.m51367o(aVar, interfaceC5588z2);
            }
        });
        return "setZoomRatio";
    }

    /* JADX INFO: renamed from: f */
    public static b m51357f(C0008c0 c0008c0) {
        return m51360k(c0008c0) ? new C13451c(c0008c0) : new C13559p3(c0008c0);
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC5588z2 m51358h(C0008c0 c0008c0) {
        b bVarM51357f = m51357f(c0008c0);
        C13498h6 c13498h6 = new C13498h6(bVarM51357f.mo51189d(), bVarM51357f.mo51187b());
        c13498h6.m51439f(1.0f);
        return AbstractC10860h.m42841f(c13498h6);
    }

    /* JADX INFO: renamed from: i */
    public static Range<Float> m51359i(C0008c0 c0008c0) {
        try {
            return (Range) c0008c0.m9a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            C5555r1.m25301m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m51360k(C0008c0 c0008c0) {
        return Build.VERSION.SDK_INT >= 30 && m51359i(c0008c0) != null;
    }

    /* JADX INFO: renamed from: e */
    public void m51361e(C12985a.a aVar) {
        this.f49204e.mo51192g(aVar);
    }

    /* JADX INFO: renamed from: g */
    public Rect m51362g() {
        return this.f49204e.mo51191f();
    }

    /* JADX INFO: renamed from: j */
    public AbstractC0676a0<InterfaceC5588z2> m51363j() {
        return this.f49203d;
    }

    /* JADX INFO: renamed from: l */
    public void m51364l(boolean z10) {
        InterfaceC5588z2 interfaceC5588z2M42841f;
        if (this.f49205f == z10) {
            return;
        }
        this.f49205f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f49202c) {
            this.f49202c.m51439f(1.0f);
            interfaceC5588z2M42841f = AbstractC10860h.m42841f(this.f49202c);
        }
        m51368p(interfaceC5588z2M42841f);
        this.f49204e.mo51188c();
        this.f49200a.m51807s0();
    }

    /* JADX INFO: renamed from: m */
    public InterfaceFutureC10017x<Void> m51365m(float f10) {
        final InterfaceC5588z2 interfaceC5588z2M42841f;
        synchronized (this.f49202c) {
            try {
                this.f49202c.m51438e(f10);
                interfaceC5588z2M42841f = AbstractC10860h.m42841f(this.f49202c);
            } catch (IllegalArgumentException e10) {
                return C10577n.m41843n(e10);
            }
        }
        m51368p(interfaceC5588z2M42841f);
        return C13018c.m49677a(new C13018c.c() { // from class: z.f6
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13490g6.m51355c(this.f49110a, interfaceC5588z2M42841f, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public InterfaceFutureC10017x<Void> m51366n(float f10) {
        final InterfaceC5588z2 interfaceC5588z2M42841f;
        synchronized (this.f49202c) {
            try {
                this.f49202c.m51439f(f10);
                interfaceC5588z2M42841f = AbstractC10860h.m42841f(this.f49202c);
            } catch (IllegalArgumentException e10) {
                return C10577n.m41843n(e10);
            }
        }
        m51368p(interfaceC5588z2M42841f);
        return C13018c.m49677a(new C13018c.c() { // from class: z.e6
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13490g6.m51356d(this.f49089a, interfaceC5588z2M42841f, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m51367o(C13018c.a<Void> aVar, InterfaceC5588z2 interfaceC5588z2) {
        InterfaceC5588z2 interfaceC5588z2M42841f;
        if (this.f49205f) {
            this.f49204e.mo51190e(interfaceC5588z2.mo25491d(), aVar);
            this.f49200a.m51807s0();
            return;
        }
        synchronized (this.f49202c) {
            this.f49202c.m51439f(1.0f);
            interfaceC5588z2M42841f = AbstractC10860h.m42841f(this.f49202c);
        }
        m51368p(interfaceC5588z2M42841f);
        aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
    }

    /* JADX INFO: renamed from: p */
    public final void m51368p(InterfaceC5588z2 interfaceC5588z2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f49203d.mo3601o(interfaceC5588z2);
        } else {
            this.f49203d.mo3599m(interfaceC5588z2);
        }
    }
}

package p607z;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.Objects;
import java.util.concurrent.Executor;
import p001a0.C0008c0;
import p062d0.C3497g;
import p144g0.C5555r1;
import p144g0.InterfaceC5533m;
import p353p0.C9844z;
import p404r0.C10577n;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.x5 */
/* JADX INFO: loaded from: classes.dex */
public final class C13617x5 {

    /* JADX INFO: renamed from: a */
    public final C13618y f49636a;

    /* JADX INFO: renamed from: b */
    public final C0685d0<Integer> f49637b;

    /* JADX INFO: renamed from: c */
    public final C0685d0<Integer> f49638c;

    /* JADX INFO: renamed from: d */
    public final boolean f49639d;

    /* JADX INFO: renamed from: e */
    public final Executor f49640e;

    /* JADX INFO: renamed from: f */
    public boolean f49641f;

    /* JADX INFO: renamed from: g */
    public boolean f49642g;

    /* JADX INFO: renamed from: h */
    public int f49643h;

    /* JADX INFO: renamed from: i */
    public int f49644i;

    /* JADX INFO: renamed from: j */
    public C13018c.a<Void> f49645j;

    /* JADX INFO: renamed from: k */
    public C13018c.a<Void> f49646k;

    /* JADX INFO: renamed from: l */
    public boolean f49647l;

    public C13617x5(C13618y c13618y, C0008c0 c0008c0, Executor executor) {
        this.f49636a = c13618y;
        this.f49640e = executor;
        Objects.requireNonNull(c0008c0);
        boolean zM18568a = C3497g.m18568a(new C13461d1(c0008c0));
        this.f49639d = zM18568a;
        boolean zM16h = c0008c0.m16h();
        this.f49642g = zM16h;
        int iM11c = (zM18568a && zM16h) ? c0008c0.m11c() : 0;
        this.f49643h = iM11c;
        this.f49644i = iM11c;
        this.f49637b = new C0685d0<>(0);
        this.f49638c = new C0685d0<>(Integer.valueOf(this.f49643h));
        c13618y.m51767B(new C13618y.c() { // from class: z.w5
            @Override // p607z.C13618y.c
            /* JADX INFO: renamed from: a */
            public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                return C13617x5.m51742b(this.f49624a, totalCaptureResult);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m51742b(C13617x5 c13617x5, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (c13617x5.f49646k != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num2 != null && num2.intValue() == 2) == c13617x5.f49647l) {
                c13617x5.f49646k.m49680c(null);
                c13617x5.f49646k = null;
            }
        }
        if (c13617x5.f49642g && Build.VERSION.SDK_INT >= 35 && c13617x5.f49645j != null && (num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STRENGTH_LEVEL)) != null && num.intValue() == c13617x5.f49644i) {
            c13617x5.f49645j.m49680c(null);
            c13617x5.f49645j = null;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m51743c(final C13617x5 c13617x5, final int i10, boolean z10, final C13018c.a aVar) {
        c13617x5.f49640e.execute(new Runnable() { // from class: z.u5
            @Override // java.lang.Runnable
            public final void run() {
                this.f49599a.m51745e(aVar, i10);
            }
        });
        return "enableTorch: " + z10;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceFutureC10017x<Void> m51744d(final boolean z10) {
        if (!this.f49639d) {
            C5555r1.m25289a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            return C10577n.m41843n(new IllegalStateException("No flash unit"));
        }
        m51751k(z10 ? 1 : 0);
        final int i10 = z10 ? 1 : 0;
        return C13018c.m49677a(new C13018c.c() { // from class: z.v5
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13617x5.m51743c(this.f49611a, i10, z10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m51745e(C13018c.a<Void> aVar, int i10) {
        if (!this.f49639d) {
            if (aVar != null) {
                aVar.m49683f(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.f49641f) {
            m51751k(0);
            if (aVar != null) {
                aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
                return;
            }
            return;
        }
        if (this.f49636a.m51792b0()) {
            if (aVar != null) {
                aVar.m49683f(new IllegalStateException("Torch can not be enabled when low-light boost is on!"));
                return;
            }
            return;
        }
        this.f49647l = i10 != 0;
        this.f49636a.m51771F(i10);
        m51751k(i10);
        C13018c.a<Void> aVar2 = this.f49646k;
        if (aVar2 != null) {
            aVar2.m49683f(new InterfaceC5533m.a("There is a new enableTorch being set"));
        }
        this.f49646k = aVar;
    }

    /* JADX INFO: renamed from: f */
    public void m51746f() {
        if (this.f49647l) {
            this.f49647l = false;
            m51751k(0);
        }
    }

    /* JADX INFO: renamed from: g */
    public AbstractC0676a0<Integer> m51747g() {
        return this.f49637b;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC0676a0<Integer> m51748h() {
        return this.f49638c;
    }

    /* JADX INFO: renamed from: i */
    public void m51749i(boolean z10) {
        if (this.f49641f == z10) {
            return;
        }
        this.f49641f = z10;
        if (z10) {
            return;
        }
        if (this.f49647l) {
            this.f49647l = false;
            this.f49644i = this.f49643h;
            this.f49636a.m51771F(0);
            m51751k(0);
            m51750j(this.f49638c, Integer.valueOf(this.f49643h));
        }
        C13018c.a<Void> aVar = this.f49646k;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            this.f49646k = null;
        }
        C13018c.a<Void> aVar2 = this.f49645j;
        if (aVar2 != null) {
            aVar2.m49683f(new InterfaceC5533m.a("Camera is not active."));
            this.f49645j = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final <T> void m51750j(C0685d0<T> c0685d0, T t8) {
        if (C9844z.m39375d()) {
            c0685d0.mo3601o(t8);
        } else {
            c0685d0.mo3599m(t8);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m51751k(int i10) {
        m51750j(this.f49637b, Integer.valueOf(i10 != 1 ? 0 : 1));
    }
}

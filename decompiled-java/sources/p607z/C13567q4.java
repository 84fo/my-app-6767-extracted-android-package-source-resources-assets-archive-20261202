package p607z;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p001a0.C0008c0;
import p144g0.InterfaceC5533m;
import p353p0.C9844z;
import p579y1.C13018c;

/* JADX INFO: renamed from: z.q4 */
/* JADX INFO: loaded from: classes.dex */
public final class C13567q4 {

    /* JADX INFO: renamed from: a */
    public final C13618y f49434a;

    /* JADX INFO: renamed from: b */
    public final C0685d0<Integer> f49435b;

    /* JADX INFO: renamed from: d */
    public final boolean f49437d;

    /* JADX INFO: renamed from: g */
    public final Executor f49440g;

    /* JADX INFO: renamed from: h */
    public boolean f49441h;

    /* JADX INFO: renamed from: i */
    public C13018c.a<Void> f49442i;

    /* JADX INFO: renamed from: j */
    public boolean f49443j;

    /* JADX INFO: renamed from: k */
    public final C13618y.c f49444k;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f49436c = new AtomicInteger(-1);

    /* JADX INFO: renamed from: e */
    public final Object f49438e = new Object();

    /* JADX INFO: renamed from: f */
    public boolean f49439f = false;

    public C13567q4(C13618y c13618y, C0008c0 c0008c0, Executor executor) {
        this.f49434a = c13618y;
        this.f49440g = executor;
        boolean zM51587b = m51587b(c0008c0);
        this.f49437d = zM51587b;
        this.f49435b = new C0685d0<>(-1);
        C13618y.c cVar = new C13618y.c() { // from class: z.p4
            @Override // p607z.C13618y.c
            /* JADX INFO: renamed from: a */
            public final boolean mo51271a(TotalCaptureResult totalCaptureResult) {
                return C13567q4.m51586a(this.f49410a, totalCaptureResult);
            }
        };
        this.f49444k = cVar;
        if (zM51587b) {
            c13618y.m51767B(cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m51586a(C13567q4 c13567q4, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (c13567q4.f49442i != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_MODE);
            if (num2 != null) {
                if ((num2.intValue() == 6) == c13567q4.f49443j) {
                    c13567q4.f49442i.m49680c(null);
                    c13567q4.f49442i = null;
                    if (Build.VERSION.SDK_INT >= 35) {
                        c13567q4.m51590e(c13567q4.f49435b, num.intValue());
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 35 && c13567q4.f49443j && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE)) != null) {
            c13567q4.m51590e(c13567q4.f49435b, num.intValue());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m51587b(C0008c0 c0008c0) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) c0008c0.m9a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC0676a0<Integer> m51588c() {
        return this.f49435b;
    }

    /* JADX INFO: renamed from: d */
    public void m51589d(boolean z10) {
        if (this.f49441h == z10) {
            return;
        }
        this.f49441h = z10;
        if (z10) {
            return;
        }
        if (this.f49443j) {
            this.f49443j = false;
            this.f49434a.m51770E(false);
            m51590e(this.f49435b, -1);
        }
        C13018c.a<Void> aVar = this.f49442i;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a("Camera is not active."));
            this.f49442i = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m51590e(C0685d0<Integer> c0685d0, int i10) {
        if (this.f49436c.getAndSet(i10) != i10) {
            if (C9844z.m39375d()) {
                c0685d0.mo3601o(Integer.valueOf(i10));
            } else {
                c0685d0.mo3599m(Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m51591f(boolean z10) {
        synchronized (this.f49438e) {
            try {
                this.f49439f = z10;
                if (z10) {
                    if (this.f49443j) {
                        this.f49443j = false;
                        this.f49434a.m51770E(false);
                        m51590e(this.f49435b, -1);
                        C13018c.a<Void> aVar = this.f49442i;
                        if (aVar != null) {
                            aVar.m49683f(new IllegalStateException("Low-light boost is disabled when expected frame rate range exceeds 30 or HDR 10-bit is on."));
                            this.f49442i = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

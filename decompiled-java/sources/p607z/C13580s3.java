package p607z;

import android.hardware.camera2.CaptureRequest;
import java.util.concurrent.Executor;
import p001a0.C0008c0;
import p144g0.InterfaceC5533m;
import p297n0.InterfaceC8516n1;
import p577y.C12985a;
import p579y1.C13018c;

/* JADX INFO: renamed from: z.s3 */
/* JADX INFO: loaded from: classes.dex */
public class C13580s3 {

    /* JADX INFO: renamed from: a */
    public final C13618y f49477a;

    /* JADX INFO: renamed from: b */
    public final C13587t3 f49478b;

    /* JADX INFO: renamed from: c */
    public final Executor f49479c;

    /* JADX INFO: renamed from: d */
    public boolean f49480d = false;

    /* JADX INFO: renamed from: e */
    public C13018c.a<Integer> f49481e;

    /* JADX INFO: renamed from: f */
    public C13618y.c f49482f;

    public C13580s3(C13618y c13618y, C0008c0 c0008c0, Executor executor) {
        this.f49477a = c13618y;
        this.f49478b = new C13587t3(c0008c0, 0);
        this.f49479c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m51610a() {
        C13018c.a<Integer> aVar = this.f49481e;
        if (aVar != null) {
            aVar.m49683f(new InterfaceC5533m.a("Cancelled by another setExposureCompensationIndex()"));
            this.f49481e = null;
        }
        C13618y.c cVar = this.f49482f;
        if (cVar != null) {
            this.f49477a.m51795g0(cVar);
            this.f49482f = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51611b(boolean z10) {
        if (z10 == this.f49480d) {
            return;
        }
        this.f49480d = z10;
        if (z10) {
            return;
        }
        this.f49478b.m51615b(0);
        m51610a();
    }

    /* JADX INFO: renamed from: c */
    public void m51612c(C12985a.a aVar) {
        aVar.m49588g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f49478b.m51614a()), InterfaceC8516n1.c.REQUIRED);
    }
}

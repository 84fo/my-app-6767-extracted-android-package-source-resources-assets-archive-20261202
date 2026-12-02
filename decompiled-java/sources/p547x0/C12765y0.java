package p547x0;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p144g0.AbstractC5537n;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5524j2;
import p144g0.InterfaceC5528k2;
import p404r0.C10577n;
import p549x2.InterfaceC12772a;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: x0.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C12765y0 implements InterfaceC12751r0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5528k2 f46409a;

    /* JADX INFO: renamed from: b */
    public final Executor f46410b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12772a<Throwable> f46411c;

    public C12765y0(AbstractC5537n abstractC5537n) {
        InterfaceC5528k2 interfaceC5528k2M25272f = abstractC5537n.m25272f();
        Objects.requireNonNull(interfaceC5528k2M25272f);
        this.f46409a = interfaceC5528k2M25272f;
        this.f46410b = abstractC5537n.m25269c();
        this.f46411c = abstractC5537n.m25268b();
    }

    @Override // p547x0.InterfaceC12751r0
    /* JADX INFO: renamed from: a */
    public void mo48492a() {
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: b */
    public void mo25248b(final C5572v2 c5572v2) {
        try {
            this.f46410b.execute(new Runnable() { // from class: x0.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f46399a.f46409a.mo25248b(c5572v2);
                }
            });
        } catch (RejectedExecutionException unused) {
            C5555r1.m25291c("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    @Override // p547x0.InterfaceC12751r0
    /* JADX INFO: renamed from: c */
    public InterfaceFutureC10017x<Void> mo48493c(int i10, int i11) {
        return C10577n.m41843n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // p144g0.InterfaceC5528k2
    /* JADX INFO: renamed from: d */
    public void mo25249d(final InterfaceC5524j2 interfaceC5524j2) {
        try {
            this.f46410b.execute(new Runnable() { // from class: x0.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f46404a.f46409a.mo25249d(interfaceC5524j2);
                }
            });
        } catch (RejectedExecutionException unused) {
            C5555r1.m25291c("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    public String toString() {
        return "SurfaceProcessorWithExecutor(" + this.f46409a + ")";
    }
}

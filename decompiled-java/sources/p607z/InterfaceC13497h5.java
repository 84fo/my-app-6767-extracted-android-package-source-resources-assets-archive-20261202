package p607z;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p001a0.C0015g;
import p020b0.C1077i;
import p020b0.C1083o;
import p297n0.AbstractC8551u1;
import p297n0.C8503k3;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.h5 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13497h5 {

    /* JADX INFO: renamed from: z.h5$a */
    public interface a {
        Executor getExecutor();

        /* JADX INFO: renamed from: h */
        InterfaceFutureC10017x<Void> mo51426h(CameraDevice cameraDevice, C1083o c1083o, List<AbstractC8551u1> list);

        /* JADX INFO: renamed from: j */
        InterfaceFutureC10017x<List<Surface>> mo51427j(List<AbstractC8551u1> list, long j10);

        /* JADX INFO: renamed from: k */
        C1083o mo51428k(int i10, List<C1077i> list, c cVar);

        boolean stop();
    }

    /* JADX INFO: renamed from: z.h5$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Executor f49243a;

        /* JADX INFO: renamed from: b */
        public final ScheduledExecutorService f49244b;

        /* JADX INFO: renamed from: c */
        public final Handler f49245c;

        /* JADX INFO: renamed from: d */
        public final C13551o3 f49246d;

        /* JADX INFO: renamed from: e */
        public final C8503k3 f49247e;

        /* JADX INFO: renamed from: f */
        public final C8503k3 f49248f;

        public b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C13551o3 c13551o3, C8503k3 c8503k3, C8503k3 c8503k4) {
            this.f49243a = executor;
            this.f49244b = scheduledExecutorService;
            this.f49245c = handler;
            this.f49246d = c13551o3;
            this.f49247e = c8503k3;
            this.f49248f = c8503k4;
        }

        /* JADX INFO: renamed from: a */
        public a m51429a() {
            return new C13575r5(this.f49247e, this.f49248f, this.f49246d, this.f49243a, this.f49244b, this.f49245c);
        }
    }

    /* JADX INFO: renamed from: z.h5$c */
    public static abstract class c {
        /* JADX INFO: renamed from: p */
        public void mo51430p(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: q */
        public void mo51431q(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: r */
        public void mo51432r(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: s */
        public void mo51433s(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: t */
        public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: u */
        public void mo51435u(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: v */
        public void mo51436v(InterfaceC13497h5 interfaceC13497h5) {
        }

        /* JADX INFO: renamed from: w */
        public void mo51437w(InterfaceC13497h5 interfaceC13497h5, Surface surface) {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo51414a();

    /* JADX INFO: renamed from: b */
    c mo51415b();

    /* JADX INFO: renamed from: c */
    void mo51416c();

    void close();

    /* JADX INFO: renamed from: d */
    void mo51417d(int i10);

    /* JADX INFO: renamed from: e */
    void mo51418e();

    /* JADX INFO: renamed from: f */
    CameraDevice mo51419f();

    /* JADX INFO: renamed from: g */
    int mo51420g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    /* JADX INFO: renamed from: i */
    List<CaptureRequest> mo51421i(CaptureRequest captureRequest);

    /* JADX INFO: renamed from: l */
    int mo51422l(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback);

    /* JADX INFO: renamed from: m */
    int mo51423m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback);

    /* JADX INFO: renamed from: n */
    C0015g mo51424n();

    /* JADX INFO: renamed from: o */
    InterfaceFutureC10017x<Void> mo51425o();
}

package p607z;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p020b0.C1083o;
import p062d0.C3498h;
import p062d0.C3499i;
import p062d0.C3509s;
import p062d0.C3511u;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8503k3;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.r5 */
/* JADX INFO: loaded from: classes.dex */
public class C13575r5 extends C13545n5 {

    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService f49464o;

    /* JADX INFO: renamed from: p */
    public final Object f49465p;

    /* JADX INFO: renamed from: q */
    public List<AbstractC8551u1> f49466q;

    /* JADX INFO: renamed from: r */
    public InterfaceFutureC10017x<List<Void>> f49467r;

    /* JADX INFO: renamed from: s */
    public final C3499i f49468s;

    /* JADX INFO: renamed from: t */
    public final C3498h f49469t;

    /* JADX INFO: renamed from: u */
    public final C3509s f49470u;

    /* JADX INFO: renamed from: v */
    public final C3511u f49471v;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f49472w;

    public C13575r5(C8503k3 c8503k3, C8503k3 c8503k4, C13551o3 c13551o3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c13551o3, executor, scheduledExecutorService, handler);
        this.f49465p = new Object();
        this.f49472w = new AtomicBoolean(false);
        this.f49468s = new C3499i(c8503k3, c8503k4);
        this.f49470u = new C3509s(c8503k3.m34947a(CaptureSessionStuckQuirk.class) || c8503k3.m34947a(IncorrectCaptureStateQuirk.class));
        this.f49469t = new C3498h(c8503k4);
        this.f49471v = new C3511u(c8503k4);
        this.f49464o = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ InterfaceFutureC10017x m51606H(C13575r5 c13575r5, CameraDevice cameraDevice, C1083o c1083o, List list, List list2) {
        if (c13575r5.f49471v.m18599a()) {
            c13575r5.m51608J();
        }
        c13575r5.m51609K("start openCaptureSession");
        return super.mo51426h(cameraDevice, c1083o, list);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m51607I(C13575r5 c13575r5) {
        c13575r5.m51609K("Session call super.close()");
        super.close();
    }

    /* JADX INFO: renamed from: J */
    public final void m51608J() {
        Iterator<InterfaceC13497h5> it = this.f49372b.m51556d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    /* JADX INFO: renamed from: K */
    public void m51609K(String str) {
        C5555r1.m25289a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: c */
    public void mo51416c() {
        super.mo51416c();
        this.f49470u.m18595g();
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5
    public void close() {
        if (!this.f49472w.compareAndSet(false, true)) {
            m51609K("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f49471v.m18599a()) {
            try {
                m51609K("Call abortCaptures() before closing session.");
                mo51418e();
            } catch (Exception e10) {
                m51609K("Exception when calling abortCaptures()" + e10);
            }
        }
        m51609K("Session call close()");
        this.f49470u.m18593e().mo39979a(new Runnable() { // from class: z.p5
            @Override // java.lang.Runnable
            public final void run() {
                C13575r5.m51607I(this.f49411a);
            }
        }, getExecutor());
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: d */
    public void mo51417d(int i10) {
        super.mo51417d(i10);
        if (i10 == 5) {
            synchronized (this.f49465p) {
                try {
                    if (m51549E() && this.f49466q != null) {
                        m51609K("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<AbstractC8551u1> it = this.f49466q.iterator();
                        while (it.hasNext()) {
                            it.next().mo35144d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: g */
    public int mo51420g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.mo51420g(captureRequest, this.f49470u.m18592d(captureCallback));
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5.a
    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<Void> mo51426h(final CameraDevice cameraDevice, final C1083o c1083o, final List<AbstractC8551u1> list) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM41848s;
        synchronized (this.f49465p) {
            try {
                List<InterfaceC13497h5> listM51556d = this.f49372b.m51556d();
                ArrayList arrayList = new ArrayList();
                Iterator<InterfaceC13497h5> it = listM51556d.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mo51425o());
                }
                InterfaceFutureC10017x<List<Void>> interfaceFutureC10017xM41852w = C10577n.m41852w(arrayList);
                this.f49467r = interfaceFutureC10017xM41852w;
                interfaceFutureC10017xM41848s = C10577n.m41848s(C10567d.m41825c(interfaceFutureC10017xM41852w).m41829g(new InterfaceC10564a() { // from class: z.q5
                    @Override // p404r0.InterfaceC10564a
                    public final InterfaceFutureC10017x apply(Object obj) {
                        return C13575r5.m51606H(this.f49445a, cameraDevice, c1083o, list, (List) obj);
                    }
                }, getExecutor()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceFutureC10017xM41848s;
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5.a
    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<List<Surface>> mo51427j(List<AbstractC8551u1> list, long j10) {
        InterfaceFutureC10017x<List<Surface>> interfaceFutureC10017xMo51427j;
        synchronized (this.f49465p) {
            this.f49466q = list;
            interfaceFutureC10017xMo51427j = super.mo51427j(list, j10);
        }
        return interfaceFutureC10017xMo51427j;
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: m */
    public int mo51423m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.mo51423m(list, this.f49470u.m18592d(captureCallback));
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: o */
    public InterfaceFutureC10017x<Void> mo51425o() {
        return C10577n.m41847r(1500L, this.f49464o, this.f49470u.m18593e());
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: r */
    public void mo51432r(InterfaceC13497h5 interfaceC13497h5) {
        synchronized (this.f49465p) {
            this.f49468s.m18575a(this.f49466q);
        }
        m51609K("onClosed()");
        super.mo51432r(interfaceC13497h5);
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f49465p) {
            try {
                if (m51549E()) {
                    this.f49468s.m18575a(this.f49466q);
                } else {
                    InterfaceFutureC10017x<List<Void>> interfaceFutureC10017x = this.f49467r;
                    if (interfaceFutureC10017x != null) {
                        interfaceFutureC10017x.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }

    @Override // p607z.C13545n5, p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: t */
    public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
        m51609K("Session onConfigured()");
        this.f49469t.m18572c(interfaceC13497h5, this.f49372b.m51557e(), this.f49372b.m51556d(), new C3498h.a() { // from class: z.o5
            @Override // p062d0.C3498h.a
            /* JADX INFO: renamed from: a */
            public final void mo18574a(InterfaceC13497h5 interfaceC13497h6) {
                super/*z.n5*/.mo51434t(interfaceC13497h6);
            }
        });
    }
}

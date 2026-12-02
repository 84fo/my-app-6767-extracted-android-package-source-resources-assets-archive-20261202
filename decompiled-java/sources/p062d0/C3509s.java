package p062d0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p372q0.C10212c;
import p404r0.C10577n;
import p446t.InterfaceC11160a;
import p579y1.C13018c;
import p607z.C13437a1;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: d0.s */
/* JADX INFO: loaded from: classes.dex */
public class C3509s {

    /* JADX INFO: renamed from: a */
    public final boolean f15157a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceFutureC10017x<Void>> f15158b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d0.s$a */
    public static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC10017x<Void> f15159a = C13018c.m49677a(new C13018c.c() { // from class: d0.r
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C3509s.a.m18596a(this.f15156a, aVar);
            }
        });

        /* JADX INFO: renamed from: b */
        public C13018c.a<Void> f15160b;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m18596a(a aVar, C13018c.a aVar2) {
            aVar.f15160b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        /* JADX INFO: renamed from: b */
        public final void m18597b() {
            C13018c.a<Void> aVar = this.f15160b;
            if (aVar != null) {
                aVar.m49680c(null);
                this.f15160b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            m18597b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            m18597b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            m18597b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            m18597b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            m18597b();
        }
    }

    public C3509s(boolean z10) {
        this.f15157a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m18589a(C3509s c3509s, a aVar, InterfaceFutureC10017x interfaceFutureC10017x) {
        c3509s.getClass();
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + c3509s);
        c3509s.f15158b.remove(interfaceFutureC10017x);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m18590b(List list) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final CameraCaptureSession.CaptureCallback m18591c() {
        final a aVar = new a();
        final InterfaceFutureC10017x<Void> interfaceFutureC10017x = aVar.f15159a;
        this.f15158b.add(interfaceFutureC10017x);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        interfaceFutureC10017x.mo39979a(new Runnable() { // from class: d0.q
            @Override // java.lang.Runnable
            public final void run() {
                C3509s.m18589a(this.f15153a, aVar, interfaceFutureC10017x);
            }
        }, C10212c.m40915b());
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public CameraCaptureSession.CaptureCallback m18592d(CameraCaptureSession.CaptureCallback captureCallback) {
        return m18594f() ? C13437a1.m51172b(m18591c(), captureCallback) : captureCallback;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> m18593e() {
        return this.f15158b.isEmpty() ? C10577n.m41845p(null) : C10577n.m41848s(C10577n.m41853x(C10577n.m41852w(new ArrayList(this.f15158b)), new InterfaceC11160a() { // from class: d0.p
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return C3509s.m18590b((List) obj);
            }
        }, C10212c.m40915b()));
    }

    /* JADX INFO: renamed from: f */
    public boolean m18594f() {
        return this.f15157a;
    }

    /* JADX INFO: renamed from: g */
    public void m18595g() {
        LinkedList linkedList = new LinkedList(this.f15158b);
        while (!linkedList.isEmpty()) {
            InterfaceFutureC10017x interfaceFutureC10017x = (InterfaceFutureC10017x) linkedList.poll();
            Objects.requireNonNull(interfaceFutureC10017x);
            interfaceFutureC10017x.cancel(true);
        }
    }
}

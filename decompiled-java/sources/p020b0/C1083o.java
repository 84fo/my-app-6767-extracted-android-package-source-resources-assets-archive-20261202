package p020b0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1083o {

    /* JADX INFO: renamed from: a */
    public final c f4481a;

    /* JADX INFO: renamed from: b0.o$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final List<C1077i> f4484a;

        /* JADX INFO: renamed from: b */
        public final CameraCaptureSession.StateCallback f4485b;

        /* JADX INFO: renamed from: c */
        public final Executor f4486c;

        /* JADX INFO: renamed from: d */
        public final int f4487d;

        /* JADX INFO: renamed from: e */
        public C1076h f4488e = null;

        /* JADX INFO: renamed from: f */
        public CaptureRequest f4489f = null;

        public b(int i10, List<C1077i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f4487d = i10;
            this.f4484a = Collections.unmodifiableList(new ArrayList(list));
            this.f4485b = stateCallback;
            this.f4486c = executor;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: a */
        public C1076h mo6039a() {
            return this.f4488e;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: b */
        public CameraCaptureSession.StateCallback mo6040b() {
            return this.f4485b;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: c */
        public List<C1077i> mo6041c() {
            return this.f4484a;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: d */
        public void mo6042d(C1076h c1076h) {
            if (this.f4487d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f4488e = c1076h;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: e */
        public Object mo6043e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f4488e, bVar.f4488e) && this.f4487d == bVar.f4487d && this.f4484a.size() == bVar.f4484a.size()) {
                    for (int i10 = 0; i10 < this.f4484a.size(); i10++) {
                        if (!this.f4484a.get(i10).equals(bVar.f4484a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: f */
        public int mo6044f() {
            return this.f4487d;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: g */
        public void mo6045g(CaptureRequest captureRequest) {
            this.f4489f = captureRequest;
        }

        @Override // p020b0.C1083o.c
        public Executor getExecutor() {
            return this.f4486c;
        }

        public int hashCode() {
            int iHashCode = this.f4484a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            C1076h c1076h = this.f4488e;
            int iHashCode2 = (c1076h == null ? 0 : c1076h.hashCode()) ^ i10;
            return this.f4487d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    /* JADX INFO: renamed from: b0.o$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        C1076h mo6039a();

        /* JADX INFO: renamed from: b */
        CameraCaptureSession.StateCallback mo6040b();

        /* JADX INFO: renamed from: c */
        List<C1077i> mo6041c();

        /* JADX INFO: renamed from: d */
        void mo6042d(C1076h c1076h);

        /* JADX INFO: renamed from: e */
        Object mo6043e();

        /* JADX INFO: renamed from: f */
        int mo6044f();

        /* JADX INFO: renamed from: g */
        void mo6045g(CaptureRequest captureRequest);

        Executor getExecutor();
    }

    public C1083o(int i10, List<C1077i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f4481a = new b(i10, list, executor, stateCallback);
        } else {
            this.f4481a = new a(i10, list, executor, stateCallback);
        }
    }

    /* JADX INFO: renamed from: h */
    public static List<OutputConfiguration> m6029h(List<C1077i> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C1077i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().m6017i());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static List<C1077i> m6030i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1077i.m6008j(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Executor m6031a() {
        return this.f4481a.getExecutor();
    }

    /* JADX INFO: renamed from: b */
    public C1076h m6032b() {
        return this.f4481a.mo6039a();
    }

    /* JADX INFO: renamed from: c */
    public List<C1077i> m6033c() {
        return this.f4481a.mo6041c();
    }

    /* JADX INFO: renamed from: d */
    public int m6034d() {
        return this.f4481a.mo6044f();
    }

    /* JADX INFO: renamed from: e */
    public CameraCaptureSession.StateCallback m6035e() {
        return this.f4481a.mo6040b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1083o) {
            return this.f4481a.equals(((C1083o) obj).f4481a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m6036f(C1076h c1076h) {
        this.f4481a.mo6042d(c1076h);
    }

    /* JADX INFO: renamed from: g */
    public void m6037g(CaptureRequest captureRequest) {
        this.f4481a.mo6045g(captureRequest);
    }

    public int hashCode() {
        return this.f4481a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public Object m6038j() {
        return this.f4481a.mo6043e();
    }

    /* JADX INFO: renamed from: b0.o$a */
    public static final class a implements c {

        /* JADX INFO: renamed from: a */
        public final SessionConfiguration f4482a;

        /* JADX INFO: renamed from: b */
        public final List<C1077i> f4483b;

        public a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f4482a = sessionConfiguration;
            this.f4483b = Collections.unmodifiableList(C1083o.m6030i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: a */
        public C1076h mo6039a() {
            return C1076h.m6005b(this.f4482a.getInputConfiguration());
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: b */
        public CameraCaptureSession.StateCallback mo6040b() {
            return this.f4482a.getStateCallback();
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: c */
        public List<C1077i> mo6041c() {
            return this.f4483b;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: d */
        public void mo6042d(C1076h c1076h) {
            this.f4482a.setInputConfiguration((InputConfiguration) c1076h.m6006a());
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: e */
        public Object mo6043e() {
            return this.f4482a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f4482a, ((a) obj).f4482a);
            }
            return false;
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: f */
        public int mo6044f() {
            return this.f4482a.getSessionType();
        }

        @Override // p020b0.C1083o.c
        /* JADX INFO: renamed from: g */
        public void mo6045g(CaptureRequest captureRequest) {
            this.f4482a.setSessionParameters(captureRequest);
        }

        @Override // p020b0.C1083o.c
        public Executor getExecutor() {
            return this.f4482a.getExecutor();
        }

        public int hashCode() {
            return this.f4482a.hashCode();
        }

        public a(int i10, List<C1077i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, C1083o.m6029h(list), executor, stateCallback));
        }
    }
}

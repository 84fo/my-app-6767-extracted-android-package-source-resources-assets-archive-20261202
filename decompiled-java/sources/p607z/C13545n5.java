package p607z;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p001a0.C0010d0;
import p001a0.C0015g;
import p020b0.C1077i;
import p020b0.C1083o;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8566x1;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.n5 */
/* JADX INFO: loaded from: classes.dex */
public class C13545n5 extends InterfaceC13497h5.c implements InterfaceC13497h5, InterfaceC13497h5.a {

    /* JADX INFO: renamed from: b */
    public final C13551o3 f49372b;

    /* JADX INFO: renamed from: c */
    public final Handler f49373c;

    /* JADX INFO: renamed from: d */
    public final Executor f49374d;

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f49375e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13497h5.c f49376f;

    /* JADX INFO: renamed from: g */
    public C0015g f49377g;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<Void> f49378h;

    /* JADX INFO: renamed from: i */
    public C13018c.a<Void> f49379i;

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<List<Surface>> f49380j;

    /* JADX INFO: renamed from: a */
    public final Object f49371a = new Object();

    /* JADX INFO: renamed from: k */
    public List<AbstractC8551u1> f49381k = null;

    /* JADX INFO: renamed from: l */
    public boolean f49382l = false;

    /* JADX INFO: renamed from: m */
    public boolean f49383m = false;

    /* JADX INFO: renamed from: n */
    public boolean f49384n = false;

    /* JADX INFO: renamed from: z.n5$a */
    public class a implements InterfaceC10566c<Void> {
        public a() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C13545n5.this.mo51416c();
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.f49372b.m51561i(c13545n5);
        }
    }

    /* JADX INFO: renamed from: z.n5$b */
    public class b extends CameraCaptureSession.StateCallback {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            C13545n5.this.m51547C(cameraCaptureSession);
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.mo51430p(c13545n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            C13545n5.this.m51547C(cameraCaptureSession);
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.mo51431q(c13545n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            C13545n5.this.m51547C(cameraCaptureSession);
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.mo51432r(c13545n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            C13018c.a<Void> aVar;
            try {
                C13545n5.this.m51547C(cameraCaptureSession);
                C13545n5 c13545n5 = C13545n5.this;
                c13545n5.mo51433s(c13545n5);
                synchronized (C13545n5.this.f49371a) {
                    C12778g.m48588h(C13545n5.this.f49379i, "OpenCaptureSession completer should not null");
                    C13545n5 c13545n6 = C13545n5.this;
                    aVar = c13545n6.f49379i;
                    c13545n6.f49379i = null;
                }
            } finally {
                synchronized (C13545n5.this.f49371a) {
                    C12778g.m48588h(C13545n5.this.f49379i, "OpenCaptureSession completer should not null");
                    C13545n5 c13545n7 = C13545n5.this;
                    aVar = c13545n7.f49379i;
                    c13545n7.f49379i = null;
                    aVar.m49683f(new IllegalStateException("onConfigureFailed"));
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            C13018c.a<Void> aVar;
            try {
                C13545n5.this.m51547C(cameraCaptureSession);
                C13545n5 c13545n5 = C13545n5.this;
                c13545n5.mo51434t(c13545n5);
                synchronized (C13545n5.this.f49371a) {
                    C12778g.m48588h(C13545n5.this.f49379i, "OpenCaptureSession completer should not null");
                    C13545n5 c13545n6 = C13545n5.this;
                    aVar = c13545n6.f49379i;
                    c13545n6.f49379i = null;
                }
            } finally {
                synchronized (C13545n5.this.f49371a) {
                    C12778g.m48588h(C13545n5.this.f49379i, "OpenCaptureSession completer should not null");
                    C13545n5 c13545n7 = C13545n5.this;
                    aVar = c13545n7.f49379i;
                    c13545n7.f49379i = null;
                    aVar.m49680c(null);
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            C13545n5.this.m51547C(cameraCaptureSession);
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.mo51435u(c13545n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            C13545n5.this.m51547C(cameraCaptureSession);
            C13545n5 c13545n5 = C13545n5.this;
            c13545n5.mo51437w(c13545n5, surface);
        }
    }

    /* JADX INFO: renamed from: z.n5$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static List<CaptureRequest> m51552a(CameraConstrainedHighSpeedCaptureSession cameraConstrainedHighSpeedCaptureSession, CaptureRequest captureRequest) {
            return cameraConstrainedHighSpeedCaptureSession.createHighSpeedRequestList(captureRequest);
        }
    }

    public C13545n5(C13551o3 c13551o3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f49372b = c13551o3;
        this.f49373c = handler;
        this.f49374d = executor;
        this.f49375e = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ InterfaceFutureC10017x m51542A(C13545n5 c13545n5, List list, List list2) {
        c13545n5.getClass();
        C5555r1.m25289a("SyncCaptureSessionBase", "[" + c13545n5 + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return C10577n.m41843n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? C10577n.m41843n(new AbstractC8551u1.a("Surface closed", (AbstractC8551u1) list.get(list2.indexOf(null)))) : C10577n.m41845p(list2);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m51544x(C13545n5 c13545n5, InterfaceC13497h5 interfaceC13497h5) {
        c13545n5.f49372b.m51559g(c13545n5);
        c13545n5.m51543B(interfaceC13497h5);
        if (c13545n5.f49377g != null) {
            Objects.requireNonNull(c13545n5.f49376f);
            c13545n5.f49376f.mo51432r(interfaceC13497h5);
            return;
        }
        C5555r1.m25300l("SyncCaptureSessionBase", "[" + c13545n5 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ Object m51545y(C13545n5 c13545n5, List list, C0010d0 c0010d0, C1083o c1083o, C13018c.a aVar) {
        String str;
        synchronized (c13545n5.f49371a) {
            c13545n5.m51548D(list);
            C12778g.m48590j(c13545n5.f49379i == null, "The openCaptureSessionCompleter can only set once!");
            c13545n5.f49379i = aVar;
            c0010d0.m23a(c1083o);
            str = "openCaptureSession[session=" + c13545n5 + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m51546z(C13545n5 c13545n5, InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(c13545n5.f49376f);
        c13545n5.f49376f.m51543B(interfaceC13497h5);
    }

    /* JADX INFO: renamed from: C */
    public void m51547C(CameraCaptureSession cameraCaptureSession) {
        if (this.f49377g == null) {
            this.f49377g = C0015g.m35e(cameraCaptureSession, this.f49373c);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m51548D(List<AbstractC8551u1> list) {
        synchronized (this.f49371a) {
            m51550F();
            C8566x1.m35216d(list);
            this.f49381k = list;
        }
    }

    /* JADX INFO: renamed from: E */
    public boolean m51549E() {
        boolean z10;
        synchronized (this.f49371a) {
            z10 = this.f49378h != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: F */
    public void m51550F() {
        synchronized (this.f49371a) {
            try {
                List<AbstractC8551u1> list = this.f49381k;
                if (list != null) {
                    C8566x1.m35215c(list);
                    this.f49381k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: a */
    public void mo51414a() throws CameraAccessException {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        this.f49377g.m39d().stopRepeating();
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: b */
    public InterfaceC13497h5.c mo51415b() {
        return this;
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: c */
    public void mo51416c() {
        m51550F();
    }

    @Override // p607z.InterfaceC13497h5
    public void close() {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        this.f49372b.m51560h(this);
        this.f49377g.m39d().close();
        getExecutor().execute(new Runnable() { // from class: z.l5
            @Override // java.lang.Runnable
            public final void run() {
                C13545n5 c13545n5 = this.f49325a;
                c13545n5.m51543B(c13545n5);
            }
        });
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: d */
    public void mo51417d(int i10) {
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: e */
    public void mo51418e() {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        this.f49377g.m39d().abortCaptures();
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: f */
    public CameraDevice mo51419f() {
        C12778g.m48587g(this.f49377g);
        return this.f49377g.m39d().getDevice();
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: g */
    public int mo51420g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        return this.f49377g.m38c(captureRequest, getExecutor(), captureCallback);
    }

    @Override // p607z.InterfaceC13497h5.a
    public Executor getExecutor() {
        return this.f49374d;
    }

    @Override // p607z.InterfaceC13497h5.a
    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<Void> mo51426h(CameraDevice cameraDevice, final C1083o c1083o, final List<AbstractC8551u1> list) {
        synchronized (this.f49371a) {
            try {
                if (this.f49383m) {
                    return C10577n.m41843n(new CancellationException("Opener is disabled"));
                }
                this.f49372b.m51563k(this);
                final C0010d0 c0010d0M22b = C0010d0.m22b(cameraDevice, this.f49373c);
                InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: z.m5
                    @Override // p579y1.C13018c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo18588a(C13018c.a aVar) {
                        return C13545n5.m51545y(this.f49344a, list, c0010d0M22b, c1083o, aVar);
                    }
                });
                this.f49378h = interfaceFutureC10017xM49677a;
                C10577n.m41839j(interfaceFutureC10017xM49677a, new a(), C10212c.m40915b());
                return C10577n.m41848s(this.f49378h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: i */
    public List<CaptureRequest> mo51421i(CaptureRequest captureRequest) {
        CameraCaptureSession cameraCaptureSessionM39d = ((C0015g) C12778g.m48587g(this.f49377g)).m39d();
        return cameraCaptureSessionM39d instanceof CameraConstrainedHighSpeedCaptureSession ? c.m51552a((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSessionM39d, captureRequest) : Collections.EMPTY_LIST;
    }

    @Override // p607z.InterfaceC13497h5.a
    /* JADX INFO: renamed from: j */
    public InterfaceFutureC10017x<List<Surface>> mo51427j(final List<AbstractC8551u1> list, long j10) {
        synchronized (this.f49371a) {
            try {
                if (this.f49383m) {
                    return C10577n.m41843n(new CancellationException("Opener is disabled"));
                }
                C10567d c10567dM41829g = C10567d.m41825c(C8566x1.m35217e(list, false, j10, getExecutor(), this.f49375e)).m41829g(new InterfaceC10564a() { // from class: z.j5
                    @Override // p404r0.InterfaceC10564a
                    public final InterfaceFutureC10017x apply(Object obj) {
                        return C13545n5.m51542A(this.f49273a, list, (List) obj);
                    }
                }, getExecutor());
                this.f49380j = c10567dM41829g;
                return C10577n.m41848s(c10567dM41829g);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13497h5.a
    /* JADX INFO: renamed from: k */
    public C1083o mo51428k(int i10, List<C1077i> list, InterfaceC13497h5.c cVar) {
        this.f49376f = cVar;
        return new C1083o(i10, list, getExecutor(), new b());
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: l */
    public int mo51422l(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        return this.f49377g.m37b(list, getExecutor(), captureCallback);
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: m */
    public int mo51423m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        C12778g.m48588h(this.f49377g, "Need to call openCaptureSession before using this API.");
        return this.f49377g.m36a(list, getExecutor(), captureCallback);
    }

    @Override // p607z.InterfaceC13497h5
    /* JADX INFO: renamed from: n */
    public C0015g mo51424n() {
        C12778g.m48587g(this.f49377g);
        return this.f49377g;
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: p */
    public void mo51430p(InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(this.f49376f);
        this.f49376f.mo51430p(interfaceC13497h5);
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: q */
    public void mo51431q(InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(this.f49376f);
        this.f49376f.mo51431q(interfaceC13497h5);
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: r */
    public void mo51432r(final InterfaceC13497h5 interfaceC13497h5) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017x;
        synchronized (this.f49371a) {
            try {
                if (this.f49382l) {
                    interfaceFutureC10017x = null;
                } else {
                    this.f49382l = true;
                    C12778g.m48588h(this.f49378h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC10017x = this.f49378h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mo51416c();
        if (interfaceFutureC10017x != null) {
            interfaceFutureC10017x.mo39979a(new Runnable() { // from class: z.i5
                @Override // java.lang.Runnable
                public final void run() {
                    C13545n5.m51544x(this.f49262a, interfaceC13497h5);
                }
            }, C10212c.m40915b());
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: s */
    public void mo51433s(InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(this.f49376f);
        mo51416c();
        this.f49372b.m51561i(this);
        this.f49376f.mo51433s(interfaceC13497h5);
    }

    @Override // p607z.InterfaceC13497h5.a
    public boolean stop() {
        boolean z10;
        InterfaceFutureC10017x<List<Surface>> interfaceFutureC10017x = null;
        try {
            synchronized (this.f49371a) {
                try {
                    if (!this.f49383m) {
                        InterfaceFutureC10017x<List<Surface>> interfaceFutureC10017x2 = this.f49380j;
                        interfaceFutureC10017x = interfaceFutureC10017x2 != null ? interfaceFutureC10017x2 : null;
                        this.f49383m = true;
                    }
                    z10 = !m51549E();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (interfaceFutureC10017x != null) {
                interfaceFutureC10017x.cancel(true);
            }
            return z10;
        } catch (Throwable th3) {
            if (interfaceFutureC10017x != null) {
                interfaceFutureC10017x.cancel(true);
            }
            throw th3;
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: t */
    public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(this.f49376f);
        this.f49372b.m51562j(this);
        this.f49376f.mo51434t(interfaceC13497h5);
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: u */
    public void mo51435u(InterfaceC13497h5 interfaceC13497h5) {
        Objects.requireNonNull(this.f49376f);
        this.f49376f.mo51435u(interfaceC13497h5);
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void m51543B(final InterfaceC13497h5 interfaceC13497h5) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017x;
        synchronized (this.f49371a) {
            try {
                if (this.f49384n) {
                    interfaceFutureC10017x = null;
                } else {
                    this.f49384n = true;
                    C12778g.m48588h(this.f49378h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC10017x = this.f49378h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceFutureC10017x != null) {
            interfaceFutureC10017x.mo39979a(new Runnable() { // from class: z.k5
                @Override // java.lang.Runnable
                public final void run() {
                    C13545n5.m51546z(this.f49312a, interfaceC13497h5);
                }
            }, C10212c.m40915b());
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: w */
    public void mo51437w(InterfaceC13497h5 interfaceC13497h5, Surface surface) {
        Objects.requireNonNull(this.f49376f);
        this.f49376f.mo51437w(interfaceC13497h5, surface);
    }
}

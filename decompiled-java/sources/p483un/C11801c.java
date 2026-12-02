package p483un;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p254ks.InterfaceC7375a;
import p369pu.InterfaceC10125n;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;
import sn.InterfaceC11031i;
import sn.InterfaceC11066y;

/* JADX INFO: renamed from: un.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dBg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0096@¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140 H\u0096@¢\u0006\u0004\b$\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 H\u0096@¢\u0006\u0004\b%\u0010#J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010\u001eJ\u000f\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010\u001aJ\u001f\u0010,\u001a\b\u0012\u0004\u0012\u00020*0+*\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00104R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010>R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020=0)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010FR\u0014\u0010\r\u001a\u00020H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010IR\u0014\u0010L\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010KR\u0014\u0010N\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010M¨\u0006O"}, m29992d2 = {"Lun/c;", "Lsn/i;", "Lun/b0$a;", "camera2ManagerFactoryFactory", "Lun/i0;", "cameraChoiceHelper", "Lav/p0;", "coroutineScope", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lun/k0;", "cameraChoices", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "previewView", "Lun/g;", "analyzer", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "isAudioRequired", "<init>", "(Lun/b0$a;Lun/i0;Lav/p0;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lun/k0;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Lun/g;Lzn/a;Lks/a;Z)V", BuildConfig.FLAVOR, "j", "()V", "destroy", "enable", "a", "(Z)V", "d", "Lzt/n;", "Ljava/io/File;", "g", "(Leu/b;)Ljava/lang/Object;", "i", "k", "enableAnalyzer", "e", "z", "Ldv/p0;", "Lun/s$d;", "Ldv/h;", "w", "(Ldv/p0;)Ldv/h;", "y", "Lun/b0$a;", "b", "Lun/i0;", "c", "Lav/p0;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Lun/b0;", "Lun/b0;", "camera2ManagerFactory", "Lun/s;", "f", "Lun/s;", "currentManager", "Ldv/c0;", "Lsn/y;", "Ldv/c0;", "_previewState", "h", "Z", "recordingOngoing", "Lav/d2;", "Lav/d2;", "currentStateCollectJob", "()Ldv/p0;", "cameraState", "Landroid/view/View;", "()Landroid/view/View;", "Lsn/v;", "()Lsn/v;", "cameraProperties", "()Z", "isRecordingLocally", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11801c implements InterfaceC11031i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11800b0.a camera2ManagerFactoryFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11814i0 cameraChoiceHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11800b0 camera2ManagerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C11833s currentManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3911c0<InterfaceC11066y> _previewState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean recordingOngoing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 currentStateCollectJob;

    /* JADX INFO: renamed from: un.c$a */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, m29992d2 = {"Lun/c$a;", BuildConfig.FLAVOR, "Lun/k0;", "cameraChoices", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "previewView", "Lun/g;", "analyzer", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "isAudioRequired", "Lun/c;", "a", "(Lun/k0;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Lun/g;Lzn/a;Lks/a;Z)Lun/c;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C11801c mo45656a(@NotNull CameraChoices cameraChoices, @NotNull Camera2PreviewView previewView, @NotNull InterfaceC11809g analyzer, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a webRtcManager, boolean isAudioRequired);
    }

    /* JADX INFO: renamed from: un.c$b */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Ldv/i;", "Lun/s$d;", "state", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Lun/s$d;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller$completeWhenDestroyed$1", m26366f = "Camera2Controller.kt", m26367l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super C11833s.d>, C11833s.d, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43201t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f43202u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f43203v;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f43202u;
            C11833s.d dVar = (C11833s.d) this.f43203v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43201t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f43202u = C6015l.m26378a(interfaceC3922i);
                this.f43203v = dVar;
                this.f43201t = 1;
                if (interfaceC3922i.emit(dVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return C6005b.m26361a(!Intrinsics.m30301c(dVar, C11833s.d.b.f43374a));
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super C11833s.d> interfaceC3922i, C11833s.d dVar, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            b bVar = new b(interfaceC4681b);
            bVar.f43202u = interfaceC3922i;
            bVar.f43203v = dVar;
            return bVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: un.c$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller$prepare$2", m26366f = "Camera2Controller.kt", m26367l = {98}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43204t;

        /* JADX INFO: renamed from: un.c$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11801c f43206a;

            public a(C11801c c11801c) {
                this.f43206a = c11801c;
            }

            /* JADX INFO: renamed from: d */
            public static final String m45659d(C11801c c11801c) {
                return "First frame received for camera choice " + c11801c.currentManager.getCameraChoice();
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(C11833s.d dVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (!Intrinsics.m30301c(dVar, C11833s.d.a.f43373a)) {
                    if (dVar instanceof C11833s.d.Started) {
                        C11833s.d.Started c14242d = (C11833s.d.Started) dVar;
                        if (c14242d.getFirstFrameReceived()) {
                            TrackingEventsLogger trackingEventsLogger = this.f43206a.trackingEventsLogger;
                            final C11801c c11801c = this.f43206a;
                            TrackingEventsLogger.logDebugLogEvent$default(trackingEventsLogger, "camera", new Function0() { // from class: un.d
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C11801c.c.a.m45659d(c11801c);
                                }
                            }, false, 4, null);
                        }
                        this.f43206a._previewState.setValue(new InterfaceC11066y.Ready(c14242d.getFirstFrameReceived()));
                    } else if (Intrinsics.m30301c(dVar, C11833s.d.b.f43374a)) {
                        this.f43206a._previewState.setValue(new InterfaceC11066y.Closed(this.f43206a.recordingOngoing, false));
                        C11801c c11801c2 = this.f43206a;
                        c11801c2.currentManager = c11801c2.camera2ManagerFactory.m45637h();
                        this.f43206a.recordingOngoing = false;
                    } else {
                        if (!(dVar instanceof C11833s.d.Error)) {
                            throw new C13944l();
                        }
                        C11833s.c cVarM45808a = ((C11833s.d.Error) dVar).getError();
                        if (cVarM45808a instanceof C11833s.c.a) {
                            this.f43206a.m45655z();
                        } else {
                            if (!(cVarM45808a instanceof C11833s.c.b)) {
                                throw new C13944l();
                            }
                            this.f43206a._previewState.setValue(InterfaceC11066y.c.f40985a);
                        }
                    }
                }
                return Unit.f28062a;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11801c.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43204t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11801c c11801c = C11801c.this;
                InterfaceC3920h interfaceC3920hM20004e = C3924j.m20004e(c11801c.m45653w(c11801c.currentManager.m45795e0()));
                a aVar = new a(C11801c.this);
                this.f43204t = 1;
                if (interfaceC3920hM20004e.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.c$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller$retryPrepareWithNewCameraManager$1", m26366f = "Camera2Controller.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43207t;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11801c.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f43207t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C11801c.this._previewState.setValue(new InterfaceC11066y.Closed(true, true));
            C11801c.this._previewState.setValue(InterfaceC11066y.c.f40985a);
            C11801c.this.mo43378j();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.c$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller", m26366f = "Camera2Controller.kt", m26367l = {159}, m26368m = "startVideo-IoAF18A")
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f43209t;

        /* JADX INFO: renamed from: v */
        public int f43211v;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43209t = obj;
            this.f43211v |= Integer.MIN_VALUE;
            Object objMo43377i = C11801c.this.mo43377i(this);
            return objMo43377i == C5447c.m24843e() ? objMo43377i : C13946n.m52690a(objMo43377i);
        }
    }

    /* JADX INFO: renamed from: un.c$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller", m26366f = "Camera2Controller.kt", m26367l = {170}, m26368m = "stopVideo-IoAF18A")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f43212t;

        /* JADX INFO: renamed from: v */
        public int f43214v;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43212t = obj;
            this.f43214v |= Integer.MIN_VALUE;
            Object objMo43379k = C11801c.this.mo43379k(this);
            return objMo43379k == C5447c.m24843e() ? objMo43379k : C13946n.m52690a(objMo43379k);
        }
    }

    /* JADX INFO: renamed from: un.c$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Controller", m26366f = "Camera2Controller.kt", m26367l = {152}, m26368m = "takePicture-IoAF18A")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f43215t;

        /* JADX INFO: renamed from: v */
        public int f43217v;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43215t = obj;
            this.f43217v |= Integer.MIN_VALUE;
            Object objMo43375g = C11801c.this.mo43375g(this);
            return objMo43375g == C5447c.m24843e() ? objMo43375g : C13946n.m52690a(objMo43375g);
        }
    }

    public C11801c(@NotNull C11800b0.a camera2ManagerFactoryFactory, @NotNull C11814i0 cameraChoiceHelper, @NotNull InterfaceC1021p0 coroutineScope, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull CameraChoices cameraChoices, @NotNull Camera2PreviewView previewView, @NotNull InterfaceC11809g analyzer, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        Intrinsics.checkNotNullParameter(camera2ManagerFactoryFactory, "camera2ManagerFactoryFactory");
        Intrinsics.checkNotNullParameter(cameraChoiceHelper, "cameraChoiceHelper");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(cameraChoices, "cameraChoices");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(analyzer, "analyzer");
        Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
        this.camera2ManagerFactoryFactory = camera2ManagerFactoryFactory;
        this.cameraChoiceHelper = cameraChoiceHelper;
        this.coroutineScope = coroutineScope;
        this.trackingEventsLogger = trackingEventsLogger;
        this._previewState = C3941r0.m20075a(InterfaceC11066y.c.f40985a);
        C11800b0 c11800b0Mo45639a = camera2ManagerFactoryFactory.mo45639a(cameraChoices, previewView, analyzer, videoCaptureMethod, interfaceC7375a, z10);
        this.camera2ManagerFactory = c11800b0Mo45639a;
        this.currentManager = c11800b0Mo45639a.m45637h();
    }

    /* JADX INFO: renamed from: A */
    public static final String m45640A() {
        return "All camera choices exhausted. Emitting CameraState.Error, which surfaces as the \"Unsupported device.\" error.";
    }

    /* JADX INFO: renamed from: x */
    public static final String m45652x(C11801c c11801c) {
        return "Attempting camera choice " + c11801c.currentManager.getCameraChoice();
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: a */
    public void mo43369a(boolean enable) {
        this.currentManager.m45790Z(enable);
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC3937p0<InterfaceC11066y> mo43370b() {
        return this._previewState;
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: c */
    public View getPreviewView() {
        return this.currentManager.getPreviewView();
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: d */
    public void mo43372d() {
        this.currentManager.m45791a0();
    }

    @Override // sn.InterfaceC11031i
    public void destroy() {
        this.currentManager.m45789Y();
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: e */
    public void mo43373e(boolean enableAnalyzer) {
        this.currentManager.m45803q0(enableAnalyzer);
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: f */
    public C11060v mo43374f() {
        return this.currentManager.getCameraProperties();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo43375g(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        g gVar;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f43217v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f43217v = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object obj = gVar.f43215t;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar.f43217v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C13946n) obj).getValue();
        }
        C13947o.m52701b(obj);
        C11833s c11833s = this.currentManager;
        gVar.f43217v = 1;
        Object objM45801o0 = c11833s.m45801o0(gVar);
        return objM45801o0 == objM24843e ? objM24843e : objM45801o0;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getRecordingOngoing() {
        return this.recordingOngoing;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo43377i(@NotNull InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        e eVar;
        Object objM45805x0;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f43211v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f43211v = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object obj = eVar.f43209t;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f43211v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (!(this._previewState.getValue() instanceof InterfaceC11066y.Ready)) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C6005b.m26361a(false));
            }
            C11833s c11833s = this.currentManager;
            eVar.f43211v = 1;
            objM45805x0 = c11833s.m45805x0(eVar);
            if (objM45805x0 == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            objM45805x0 = ((C13946n) obj).getValue();
        }
        if (Intrinsics.m30301c(C13946n.m52696g(objM45805x0) ? null : objM45805x0, C6005b.m26361a(true))) {
            this.recordingOngoing = true;
        }
        return objM45805x0;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: j */
    public void mo43378j() {
        if (Intrinsics.m30301c(this._previewState.getValue(), InterfaceC11066y.c.f40985a) || (this._previewState.getValue() instanceof InterfaceC11066y.Closed)) {
            InterfaceC0965d2 interfaceC0965d2 = this.currentStateCollectJob;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            this._previewState.setValue(InterfaceC11066y.d.f40986a);
            TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.a
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11801c.m45652x(this.f43175a);
                }
            }, false, 4, null);
            this.currentStateCollectJob = C0997k.m5804d(this.coroutineScope, null, null, new c(null), 3, null);
            this.currentManager.m45804r0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo43379k(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        f fVar;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f43214v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f43214v = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object obj = fVar.f43212t;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f43214v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C13946n) obj).getValue();
        }
        C13947o.m52701b(obj);
        this.recordingOngoing = false;
        C11833s c11833s = this.currentManager;
        fVar.f43214v = 1;
        Object objM45806z0 = c11833s.m45806z0(fVar);
        return objM45806z0 == objM24843e ? objM24843e : objM45806z0;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC3920h<C11833s.d> m45653w(InterfaceC3937p0<? extends C11833s.d> interfaceC3937p0) {
        return C3924j.m19999U(interfaceC3937p0, new b(null));
    }

    /* JADX INFO: renamed from: y */
    public final void m45654y() {
        this.currentManager = this.camera2ManagerFactory.m45637h();
        C0997k.m5804d(this.coroutineScope, C0979g1.m5663c(), null, new d(null), 2, null);
    }

    /* JADX INFO: renamed from: z */
    public final void m45655z() {
        this.camera2ManagerFactory.m45636f();
        if (!this.camera2ManagerFactory.m45638i()) {
            TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.b
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11801c.m45640A();
                }
            }, false, 4, null);
            this._previewState.setValue(InterfaceC11066y.b.f40984a);
        } else {
            InterfaceC0965d2 interfaceC0965d2 = this.currentStateCollectJob;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            m45654y();
        }
    }
}

package p483un;

import android.graphics.Point;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import eu.C4684e;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p631zq.C13909a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: un.g0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001=\u0018\u0000 (2\u00020\u0001:\u00013BI\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J9\u0010(\u001a\u00020'2\u0006\u0010!\u001a\u00020 2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J3\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00122\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020'H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010<R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>R\"\u0010D\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010@\u001a\u0004\bA\u00101\"\u0004\bB\u0010CR$\u0010K\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010MR\u0016\u0010*\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010O¨\u0006P"}, m29992d2 = {"Lun/g0;", BuildConfig.FLAVOR, "Lun/h0;", "cameraChoice", BuildConfig.FLAVOR, "Landroid/view/Surface;", "targets", "Landroid/os/Handler;", "handler", "Landroid/hardware/camera2/CameraCharacteristics;", "cameraCharacteristics", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onFrameReceived", "Lav/p0;", "coroutineScope", "<init>", "(Lun/h0;Ljava/util/List;Landroid/os/Handler;Landroid/hardware/camera2/CameraCharacteristics;Lkotlin/jvm/functions/Function0;Lav/p0;)V", "Lzt/n;", "m", "()Ljava/lang/Object;", BuildConfig.FLAVOR, "x", "y", "Landroid/util/Size;", "size", BuildConfig.FLAVOR, "duration", "k", "(IILandroid/util/Size;J)V", "f", "()V", "Landroid/hardware/camera2/CameraDevice;", "device", "Landroid/hardware/camera2/CameraCaptureSession;", "g", "(Landroid/hardware/camera2/CameraDevice;Leu/b;)Ljava/lang/Object;", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "stateCallback", BuildConfig.FLAVOR, "l", "(Landroid/hardware/camera2/CameraDevice;Ljava/util/List;Landroid/os/Handler;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;)Z", "session", "previewStabilization", "surfaces", "Landroid/hardware/camera2/CaptureRequest;", "h", "(Landroid/hardware/camera2/CameraCaptureSession;ZLjava/util/List;)Ljava/lang/Object;", "i", "()Z", "e", "a", "Lun/h0;", "b", "Ljava/util/List;", "c", "Landroid/os/Handler;", "d", "Landroid/hardware/camera2/CameraCharacteristics;", "Lkotlin/jvm/functions/Function0;", "Lav/p0;", "un/g0$b", "Lun/g0$b;", "callback", "Z", "getEnableTorch", "j", "(Z)V", "enableTorch", "Landroid/hardware/camera2/params/MeteringRectangle;", "Landroid/hardware/camera2/params/MeteringRectangle;", "getMeteringRect", "()Landroid/hardware/camera2/params/MeteringRectangle;", "setMeteringRect", "(Landroid/hardware/camera2/params/MeteringRectangle;)V", "meteringRect", "Lav/d2;", "Lav/d2;", "resetFocusJob", "Landroid/hardware/camera2/CameraCaptureSession;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11810g0 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11812h0 cameraChoice;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Surface> targets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CameraCharacteristics cameraCharacteristics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onFrameReceived;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final b callback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean enableTorch;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public MeteringRectangle meteringRect;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 resetFocusJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CameraCaptureSession session;

    /* JADX INFO: renamed from: un.g0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lun/g0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lun/h0;", "cameraChoice", "Landroid/hardware/camera2/CameraCharacteristics;", "cameraCharacteristics", BuildConfig.FLAVOR, "Landroid/view/Surface;", "targets", "Landroid/hardware/camera2/CameraDevice;", "device", "Landroid/os/Handler;", "handler", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onFrameReceived", "Lzq/a;", "coroutineScopeFactory", "Lun/g0;", "a", "(Lun/h0;Landroid/hardware/camera2/CameraCharacteristics;Ljava/util/List;Landroid/hardware/camera2/CameraDevice;Landroid/os/Handler;Lkotlin/jvm/functions/Function0;Lzq/a;Leu/b;)Ljava/lang/Object;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: un.g0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.CameraCaptureSessionWrapper$Companion", m26366f = "CameraCaptureSessionWrapper.kt", m26367l = {54}, m26368m = "create")
        public static final class C14240a extends AbstractC6007d {

            /* JADX INFO: renamed from: A */
            public Object f43246A;

            /* JADX INFO: renamed from: B */
            public Object f43247B;

            /* JADX INFO: renamed from: C */
            public Object f43248C;

            /* JADX INFO: renamed from: D */
            public int f43249D;

            /* JADX INFO: renamed from: E */
            public /* synthetic */ Object f43250E;

            /* JADX INFO: renamed from: G */
            public int f43252G;

            /* JADX INFO: renamed from: t */
            public Object f43253t;

            /* JADX INFO: renamed from: u */
            public Object f43254u;

            /* JADX INFO: renamed from: v */
            public Object f43255v;

            /* JADX INFO: renamed from: w */
            public Object f43256w;

            /* JADX INFO: renamed from: x */
            public Object f43257x;

            /* JADX INFO: renamed from: y */
            public Object f43258y;

            /* JADX INFO: renamed from: z */
            public Object f43259z;

            public C14240a(InterfaceC4681b<? super C14240a> interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f43250E = obj;
                this.f43252G |= Integer.MIN_VALUE;
                return Companion.this.m45689a(null, null, null, null, null, null, null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0015  */
        @Nullable
        /* JADX INFO: renamed from: a */
        public final Object m45689a(@NotNull C11812h0 c11812h0, @NotNull CameraCharacteristics cameraCharacteristics, @NotNull List<? extends Surface> list, @NotNull CameraDevice cameraDevice, @Nullable Handler handler, @NotNull Function0<Unit> function0, @NotNull C13909a c13909a, @NotNull InterfaceC4681b<? super C11810g0> interfaceC4681b) {
            C14240a c14240a;
            C11810g0 c11810g0;
            C11810g0 c11810g1;
            if (interfaceC4681b instanceof C14240a) {
                c14240a = (C14240a) interfaceC4681b;
                int i10 = c14240a.f43252G;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c14240a.f43252G = i10 - Integer.MIN_VALUE;
                } else {
                    c14240a = new C14240a(interfaceC4681b);
                }
            } else {
                c14240a = new C14240a(interfaceC4681b);
            }
            Object objM45682g = c14240a.f43250E;
            Object objM24843e = C5447c.m24843e();
            int i11 = c14240a.f43252G;
            if (i11 == 0) {
                C13947o.m52701b(objM45682g);
                C11810g0 c11810g2 = new C11810g0(c11812h0, list, handler, cameraCharacteristics, function0, c13909a.m52606a(), null);
                c14240a.f43253t = C6015l.m26378a(c11812h0);
                c14240a.f43254u = C6015l.m26378a(cameraCharacteristics);
                c14240a.f43255v = C6015l.m26378a(list);
                c14240a.f43256w = C6015l.m26378a(cameraDevice);
                c14240a.f43257x = C6015l.m26378a(handler);
                c14240a.f43258y = C6015l.m26378a(function0);
                c14240a.f43259z = C6015l.m26378a(c13909a);
                c14240a.f43246A = c11810g2;
                c14240a.f43247B = C6015l.m26378a(c11810g2);
                c14240a.f43248C = c11810g2;
                c14240a.f43249D = 0;
                c14240a.f43252G = 1;
                objM45682g = c11810g2.m45682g(cameraDevice, c14240a);
                if (objM45682g == objM24843e) {
                    return objM24843e;
                }
                c11810g0 = c11810g2;
                c11810g1 = c11810g0;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11810g0 = (C11810g0) c14240a.f43248C;
                c11810g1 = (C11810g0) c14240a.f43246A;
                C13947o.m52701b(objM45682g);
            }
            c11810g0.session = (CameraCaptureSession) objM45682g;
            return c11810g1;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: un.g0$b */
    @Metadata(m29991d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"un/g0$b", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "session", "Landroid/hardware/camera2/CaptureRequest;", "request", "Landroid/hardware/camera2/TotalCaptureResult;", "result", BuildConfig.FLAVOR, "onCaptureCompleted", "(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/TotalCaptureResult;)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends CameraCaptureSession.CaptureCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            super.onCaptureCompleted(session, request, result);
            C11810g0.this.onFrameReceived.invoke();
        }
    }

    /* JADX INFO: renamed from: un.g0$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m29992d2 = {"un/g0$c", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "session", BuildConfig.FLAVOR, "onConfigured", "(Landroid/hardware/camera2/CameraCaptureSession;)V", "onConfigureFailed", "onReady", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4681b<CameraCaptureSession> f43261a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CameraDevice f43262b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC4681b<? super CameraCaptureSession> interfaceC4681b, CameraDevice cameraDevice) {
            this.f43261a = interfaceC4681b;
            this.f43262b = cameraDevice;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            RuntimeException runtimeException = new RuntimeException("Camera " + this.f43262b.getId() + " session configuration failed");
            InterfaceC4681b<CameraCaptureSession> interfaceC4681b = this.f43261a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(runtimeException)));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.f43261a.resumeWith(C13946n.m52691b(session));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
        }
    }

    /* JADX INFO: renamed from: un.g0$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.CameraCaptureSessionWrapper$setFocus$1", m26366f = "CameraCaptureSessionWrapper.kt", m26367l = {185, 187}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43263t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f43264u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11810g0 f43265v;

        /* JADX INFO: renamed from: un.g0$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.CameraCaptureSessionWrapper$setFocus$1$1", m26366f = "CameraCaptureSessionWrapper.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f43266t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C11810g0 f43267u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C11810g0 c11810g0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f43267u = c11810g0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f43267u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f43266t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f43267u.m45680e();
                this.f43267u.m45688m();
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, C11810g0 c11810g0, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f43264u = j10;
            this.f43265v = c11810g0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f43264u, this.f43265v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (p019av.C0987i.m5707g(r7, r1, r6) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43263t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f43264u;
                this.f43263t = 1;
                if (C1061z0.m5964b(j10, this) != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
            a aVar = new a(this.f43265v, null);
            this.f43263t = 2;
        }
    }

    public /* synthetic */ C11810g0(C11812h0 c11812h0, List list, Handler handler, CameraCharacteristics cameraCharacteristics, Function0 function0, InterfaceC1021p0 interfaceC1021p0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c11812h0, list, handler, cameraCharacteristics, function0, interfaceC1021p0);
    }

    /* JADX INFO: renamed from: e */
    public final void m45680e() {
        this.meteringRect = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m45681f() {
        C1025q0.m5916f(this.coroutineScope, null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final Object m45682g(CameraDevice cameraDevice, InterfaceC4681b<? super CameraCaptureSession> interfaceC4681b) throws Throwable {
        C4684e c4684e = new C4684e(C5446b.m24841c(interfaceC4681b));
        m45687l(cameraDevice, this.targets, this.handler, new c(c4684e, cameraDevice));
        Object objM22249a = c4684e.m22249a();
        if (objM22249a == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM22249a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m45683h(CameraCaptureSession session, boolean previewStabilization, List<? extends Surface> surfaces) {
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            CaptureRequest.Builder builderCreateCaptureRequest = session.getDevice().createCaptureRequest(1);
            Iterator<T> it = surfaces.iterator();
            while (it.hasNext()) {
                builderCreateCaptureRequest.addTarget((Surface) it.next());
            }
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.cameraChoice.m45696g());
            if (previewStabilization && Build.VERSION.SDK_INT >= 33) {
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
            }
            if (this.enableTorch) {
                builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 2);
            }
            MeteringRectangle meteringRectangle = this.meteringRect;
            if (meteringRectangle != null && m45684i()) {
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{meteringRectangle});
            }
            return C13946n.m52691b(builderCreateCaptureRequest.build());
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m45684i() {
        Integer num = (Integer) this.cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        return (num != null ? num.intValue() : 0) >= 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m45685j(boolean z10) {
        this.enableTorch = z10;
    }

    /* JADX INFO: renamed from: k */
    public final void m45686k(int x5, int y10, @NotNull Size size, long duration) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.meteringRect = new MeteringRectangle(new Point(x5, y10), size, 1000);
        InterfaceC0965d2 interfaceC0965d2 = this.resetFocusJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.resetFocusJob = C0997k.m5804d(this.coroutineScope, null, null, new d(duration, this, null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m45687l(CameraDevice device, List<? extends Surface> targets, Handler handler, CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        if (Build.VERSION.SDK_INT < 33) {
            device.createCaptureSession(targets, stateCallback, handler);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Surface> it = targets.iterator();
        while (it.hasNext()) {
            OutputConfiguration outputConfiguration = new OutputConfiguration(it.next());
            outputConfiguration.setDynamicRangeProfile(this.cameraChoice.getAdditionalOptions().getDynamicRange());
            arrayList.add(outputConfiguration);
        }
        device.createCaptureSessionByOutputConfigurations(arrayList, stateCallback, handler);
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final Object m45688m() {
        CameraCaptureSession cameraCaptureSession = this.session;
        CameraCaptureSession cameraCaptureSession2 = null;
        if (cameraCaptureSession == null) {
            Intrinsics.m30319u("session");
            cameraCaptureSession = null;
        }
        Object objM45683h = m45683h(cameraCaptureSession, this.cameraChoice.getAdditionalOptions().getPreviewStabilization(), this.targets);
        if (!C13946n.m52697h(objM45683h)) {
            return C13946n.m52691b(objM45683h);
        }
        try {
            CaptureRequest captureRequest = (CaptureRequest) objM45683h;
            CameraCaptureSession cameraCaptureSession3 = this.session;
            if (cameraCaptureSession3 == null) {
                Intrinsics.m30319u("session");
            } else {
                cameraCaptureSession2 = cameraCaptureSession3;
            }
            cameraCaptureSession2.setRepeatingRequest(captureRequest, this.callback, this.handler);
            return C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11810g0(C11812h0 c11812h0, List<? extends Surface> list, Handler handler, CameraCharacteristics cameraCharacteristics, Function0<Unit> function0, InterfaceC1021p0 interfaceC1021p0) {
        this.cameraChoice = c11812h0;
        this.targets = list;
        this.handler = handler;
        this.cameraCharacteristics = cameraCharacteristics;
        this.onFrameReceived = function0;
        this.coroutineScope = interfaceC1021p0;
        this.callback = new b();
    }
}

package p314nq;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.camera.view.PreviewView;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import ir.C6663a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.C7349a0;
import mq.C8301q5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p226jq.C6910g;
import p227jr.C6913a;
import p227jr.C6915c;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p483un.C11808f0;
import p483un.C11812h0;
import p483un.C11826o0;
import p483un.CameraChoices;
import p483un.EnumC11822m0;
import p538wn.C12634b;
import p568xn.EnumC12881a;
import p571xq.C12928g;
import p628zn.EnumC13875a;
import p634zt.C13927a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11037k;
import sn.C11009a1;
import sn.C11012b1;
import sn.C11024f1;
import sn.C11034j;
import sn.C11036j1;
import sn.C11056t;
import sn.C11057t0;
import sn.C11059u0;
import sn.C11060v;
import sn.C11061v0;
import sn.C11062w;
import sn.C11069z0;
import sn.InterfaceC11031i;
import sn.InterfaceC11066y;
import sn.InterfaceC11068z;

/* JADX INFO: renamed from: nq.k0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u00020)*\u00020'2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020$2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010!R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001c0N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR*\u0010_\u001a\u0016\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020$\u0018\u00010Zj\u0004\u0018\u0001`\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001e\u0010c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010!¨\u0006f"}, m29992d2 = {"Lnq/k0;", "Lnn/k;", "Lmq/q5$d$a;", "Landroid/content/Context;", "context", "Lnq/r0;", "viewController", "Lsn/t;", "cameraPreview", "Lsn/b1;", "selfieDirectionFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", BuildConfig.FLAVOR, "useCameraXForVideo", "<init>", "(Landroid/content/Context;Lnq/r0;Lsn/t;Lsn/b1;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Z)V", "rendering", "Lsn/i;", "E", "(Lmq/q5$d$a;)Lsn/i;", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "camera2Preview", "C", "(Lmq/q5$d$a;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;)Lsn/i;", "recordVideo", "D", "(Lmq/q5$d$a;Z)Lsn/i;", "Lsn/v$b;", "Lun/m0;", "Y", "(Lsn/v$b;)Lun/m0;", "Lsn/t$a;", "Z", "(Lsn/v$b;)Lsn/t$a;", "cameraController", BuildConfig.FLAVOR, "F", "(Lsn/i;)V", "Lmq/q5$d$a$b;", "isPreviewMirrored", "Lcom/withpersona/sdk2/inquiry/selfie/view/SelfieOverlayView$e;", "a0", "(Lmq/q5$d$a$b;Z)Lcom/withpersona/sdk2/inquiry/selfie/view/SelfieOverlayView$e;", "on", "G", "(Z)V", "Lnn/z;", "viewEnvironment", "I", "(Lmq/q5$d$a;Lnn/z;)V", "Ljr/a;", "systemUiController", "H", "(Lmq/q5$d$a;Ljr/a;)V", "b", "Landroid/content/Context;", "c", "Lnq/r0;", "d", "Lsn/t;", "e", "Lsn/b1;", "f", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "g", "Landroidx/lifecycle/m;", "h", "Landroidx/lifecycle/m;", "lifecycleScope", "i", "Lsn/i;", "j", "Lsn/v$b;", "currentFacingMode", "k", "Lmq/q5$d$a;", "lastRendering", BuildConfig.FLAVOR, "l", "Ljava/util/List;", "cameraFacingDirections", "Lav/d2;", "m", "Lav/d2;", "cameraStateListenerJob", "n", "maxRecordingLimitJob", "o", "manualCaptureJob", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "p", "Lkotlin/jvm/functions/Function1;", "currentErrorHandler", "Lkotlin/Function0;", "q", "Lkotlin/jvm/functions/Function0;", "permissionChangedHandler", "r", "takingManualCapture", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8994k0 implements InterfaceC8801k<C8301q5.d.a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC9008r0 viewController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11012b1 selfieDirectionFeed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean useCameraXForVideo;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC0704m lifecycleScope;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC11031i cameraController;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public C11060v.b currentFacingMode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public C8301q5.d.a lastRendering;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<? extends C11060v.b> cameraFacingDirections;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 cameraStateListenerJob;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 maxRecordingLimitJob;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 manualCaptureJob;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Throwable, Unit> currentErrorHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> permissionChangedHandler;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean takingManualCapture;

    /* JADX INFO: renamed from: nq.k0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34318a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f34319b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f34320c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f34321d;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12881a.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12881a.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34318a = iArr;
            int[] iArr2 = new int[C8301q5.d.a.b.values().length];
            try {
                iArr2[C8301q5.d.a.b.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C8301q5.d.a.b.FINALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C8301q5.d.a.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[C8301q5.d.a.b.LOOK_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[C8301q5.d.a.b.LOOK_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[C8301q5.d.a.b.LOOK_UP.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[C8301q5.d.a.b.LOOK_DOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            f34319b = iArr2;
            int[] iArr3 = new int[C11060v.b.values().length];
            try {
                iArr3[C11060v.b.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[C11060v.b.Environment.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[C11060v.b.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            f34320c = iArr3;
            int[] iArr4 = new int[EnumC13875a.values().length];
            try {
                iArr4[EnumC13875a.Stream.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[EnumC13875a.Upload.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[EnumC13875a.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            f34321d = iArr4;
        }
    }

    /* JADX INFO: renamed from: nq.k0$b */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"nq/k0$b", "Lsn/z;", BuildConfig.FLAVOR, "a", "()V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC11068z {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8301q5.d.a f34323b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f34324c;

        public b(C8301q5.d.a aVar, boolean z10) {
            this.f34323b = aVar;
            this.f34324c = z10;
        }

        /* JADX INFO: renamed from: c */
        public static final Unit m36815c(C8301q5.d.a aVar, AbstractC11037k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            aVar.m33741r().invoke(it);
            return Unit.f28062a;
        }

        @Override // sn.InterfaceC11068z
        /* JADX INFO: renamed from: a */
        public void mo33370a() {
            C11056t c11056t = C8994k0.this.cameraPreview;
            PreviewView previewViewMo36878k = C8994k0.this.viewController.mo36878k();
            C11056t.a aVarM36812Z = C8994k0.this.m36812Z(this.f34323b.getFacingMode());
            C11012b1 c11012b1 = C8994k0.this.selfieDirectionFeed;
            boolean z10 = this.f34324c;
            final C8301q5.d.a aVar = this.f34323b;
            c11056t.m43542f(previewViewMo36878k, aVarM36812Z, c11012b1, true, z10, new Function1() { // from class: nq.l0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8994k0.b.m36815c(aVar, (AbstractC11037k) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: nq.k0$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"nq/k0$c", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onResume", "(Landroidx/lifecycle/s;)V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC0690f {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC11031i f34326b;

        public c(InterfaceC11031i interfaceC11031i) {
            this.f34326b = interfaceC11031i;
        }

        /* JADX INFO: renamed from: b */
        public static final void m36817b(C8994k0 c8994k0, InterfaceC11031i interfaceC11031i) {
            Function0 function0 = c8994k0.permissionChangedHandler;
            if (function0 != null) {
                function0.invoke();
            }
            c8994k0.m36807F(interfaceC11031i);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            View root = C8994k0.this.viewController.getRoot();
            final C8994k0 c8994k0 = C8994k0.this;
            final InterfaceC11031i interfaceC11031i = this.f34326b;
            root.post(new Runnable() { // from class: nq.m0
                @Override // java.lang.Runnable
                public final void run() {
                    C8994k0.c.m36817b(c8994k0, interfaceC11031i);
                }
            });
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: nq.k0$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$registerCameraStateListener$1", m26366f = "CameraScreenRunner.kt", m26367l = {652}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34327t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC11031i f34328u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8994k0 f34329v;

        /* JADX INFO: renamed from: nq.k0$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8994k0 f34330a;

            public a(C8994k0 c8994k0) {
                this.f34330a = c8994k0;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Function1 function1;
                if (Intrinsics.m30301c(interfaceC11066y, InterfaceC11066y.b.f40984a)) {
                    Function1 function2 = this.f34330a.currentErrorHandler;
                    if (function2 != null) {
                        function2.invoke(new C11036j1());
                    }
                } else if (interfaceC11066y instanceof InterfaceC11066y.Closed) {
                    InterfaceC11066y.Closed closed = (InterfaceC11066y.Closed) interfaceC11066y;
                    if (closed.getWasRecordingInterrupted() && (function1 = this.f34330a.currentErrorHandler) != null) {
                        function1.invoke(new C11069z0(closed.getIsClosedDueToBadCameraConfiguration()));
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34328u = interfaceC11031i;
            this.f34329v = c8994k0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f34328u, this.f34329v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34327t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<InterfaceC11066y> interfaceC3920hM43475a = C11034j.m43475a(this.f34328u.mo43370b());
                a aVar = new a(this.f34329v);
                this.f34327t = 1;
                if (interfaceC3920hM43475a.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: nq.k0$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$12", m26366f = "CameraScreenRunner.kt", m26367l = {403}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34331t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC11031i f34332u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8994k0 f34333v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5.d.a f34334w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34335x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, C8301q5.d.a aVar, C8301q5.d.a.AbstractC14154a abstractC14154a, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34332u = interfaceC11031i;
            this.f34333v = c8994k0;
            this.f34334w = aVar;
            this.f34335x = abstractC14154a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f34332u, this.f34333v, this.f34334w, this.f34335x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo43379k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34331t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = this.f34332u;
                this.f34331t = 1;
                objMo43379k = interfaceC11031i.mo43379k(this);
                if (objMo43379k == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo43379k = ((C13946n) obj).getValue();
            }
            C8994k0 c8994k0 = this.f34333v;
            C8301q5.d.a aVar = this.f34334w;
            C8301q5.d.a.AbstractC14154a abstractC14154a = this.f34335x;
            if (C13946n.m52697h(objMo43379k)) {
                TrackingEventsLogger.logVideoStopEvent$default(c8994k0.trackingEventsLogger, "selfie", aVar.getVideoCaptureMethod().name(), null, null, null, null, false, 124, null);
                C8301q5.d.a.AbstractC14154a.C14156d c14156d = (C8301q5.d.a.AbstractC14154a.C14156d) abstractC14154a;
                c14156d.m33753b().invoke((File) objMo43379k);
                c14156d.m33754c().invoke();
            }
            C8994k0 c8994k1 = this.f34333v;
            C8301q5.d.a aVar2 = this.f34334w;
            C8301q5.d.a.AbstractC14154a abstractC14154a2 = this.f34335x;
            Throwable thM52694e = C13946n.m52694e(objMo43379k);
            if (thM52694e != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(c8994k1.trackingEventsLogger, "selfie", aVar2.getVideoCaptureMethod().name(), null, C13927a.m52661b(thM52694e), false, 20, null);
                if (!(thM52694e instanceof C11057t0)) {
                    aVar2.m33741r().invoke(thM52694e);
                    ((C8301q5.d.a.AbstractC14154a.C14156d) abstractC14154a2).m33754c().invoke();
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: nq.k0$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2", m26366f = "CameraScreenRunner.kt", m26367l = {192, 194}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34336t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC11031i f34337u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8994k0 f34338v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34339w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C8301q5.d.a f34340x;

        /* JADX INFO: renamed from: nq.k0$f$a */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lsn/y;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lsn/y;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$1", m26366f = "CameraScreenRunner.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC11066y, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34341t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f34342u;

            public a(InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(interfaceC4681b);
                aVar.f34342u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                InterfaceC11066y interfaceC11066y = (InterfaceC11066y) this.f34342u;
                C5447c.m24843e();
                if (this.f34341t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(!(interfaceC11066y instanceof InterfaceC11066y.Ready));
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((a) create(interfaceC11066y, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: nq.k0$f$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2", m26366f = "CameraScreenRunner.kt", m26367l = {195, 216}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34343t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC11031i f34344u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C8994k0 f34345v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34346w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ C8301q5.d.a f34347x;

            /* JADX INFO: renamed from: nq.k0$f$b$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$2$2$3$1", m26366f = "CameraScreenRunner.kt", m26367l = {225, 231}, m26368m = "invokeSuspend")
            public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f34348t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34349u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ InterfaceC11031i f34350v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ C8994k0 f34351w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ C8301q5.d.a f34352x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C8301q5.d.a.AbstractC14154a abstractC14154a, InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, C8301q5.d.a aVar, InterfaceC4681b<? super a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f34349u = abstractC14154a;
                    this.f34350v = interfaceC11031i;
                    this.f34351w = c8994k0;
                    this.f34352x = aVar;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new a(this.f34349u, this.f34350v, this.f34351w, this.f34352x, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
                
                    if (r14 == r0) goto L19;
                 */
                @Override // gu.AbstractC6004a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object objMo43379k;
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f34348t;
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        long maxRecordingLengthMs = ((C8301q5.d.a.AbstractC14154a.h) this.f34349u).getMaxRecordingLengthMs();
                        this.f34348t = 1;
                        if (C1061z0.m5964b(maxRecordingLengthMs, this) != objM24843e) {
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
                        objMo43379k = ((C13946n) obj).getValue();
                    }
                    C8994k0 c8994k0 = this.f34351w;
                    C8301q5.d.a aVar = this.f34352x;
                    if (C13946n.m52697h(objMo43379k)) {
                        TrackingEventsLogger.logVideoStopEvent$default(c8994k0.trackingEventsLogger, "selfie", aVar.getVideoCaptureMethod().name(), null, null, null, null, false, 124, null);
                        ((File) objMo43379k).delete();
                    }
                    C8994k0 c8994k1 = this.f34351w;
                    C8301q5.d.a aVar2 = this.f34352x;
                    Throwable thM52694e = C13946n.m52694e(objMo43379k);
                    if (thM52694e != null) {
                        TrackingEventsLogger.logVideoErrorEvent$default(c8994k1.trackingEventsLogger, "selfie", aVar2.getVideoCaptureMethod().name(), null, C13927a.m52661b(thM52694e), false, 20, null);
                    }
                    Function1 function1 = this.f34351w.currentErrorHandler;
                    if (function1 != null) {
                        function1.invoke(new C11009a1());
                    }
                    return Unit.f28062a;
                    if (this.f34350v.mo43370b().getValue() instanceof InterfaceC11066y.Closed) {
                        return Unit.f28062a;
                    }
                    InterfaceC11031i interfaceC11031i = this.f34350v;
                    this.f34348t = 2;
                    objMo43379k = interfaceC11031i.mo43379k(this);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, C8301q5.d.a.AbstractC14154a abstractC14154a, C8301q5.d.a aVar, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34344u = interfaceC11031i;
                this.f34345v = c8994k0;
                this.f34346w = abstractC14154a;
                this.f34347x = aVar;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f34344u, this.f34345v, this.f34346w, this.f34347x, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
            /* JADX WARN: Code duplicated, block: B:35:0x0117  */
            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objMo43379k;
                Object value;
                C8994k0 c8994k0;
                C8301q5.d.a aVar;
                C8301q5.d.a.AbstractC14154a abstractC14154a;
                InterfaceC11031i interfaceC11031i;
                C8301q5.d.a.AbstractC14154a abstractC14154a2;
                C8994k0 c8994k1;
                C8301q5.d.a aVar2;
                Throwable thM52694e;
                boolean zBooleanValue;
                InterfaceC0965d2 interfaceC0965d2;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f34343t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC11031i interfaceC11031i2 = this.f34344u;
                    this.f34343t = 1;
                    objMo43379k = interfaceC11031i2.mo43379k(this);
                    if (objMo43379k != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                    objMo43379k = ((C13946n) obj).getValue();
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    value = ((C13946n) obj).getValue();
                }
                c8994k0 = this.f34345v;
                aVar = this.f34347x;
                abstractC14154a = this.f34346w;
                interfaceC11031i = this.f34344u;
                if (C13946n.m52697h(value)) {
                    zBooleanValue = ((Boolean) value).booleanValue();
                    TrackingEventsLogger.logVideoStartEvent$default(c8994k0.trackingEventsLogger, "selfie", aVar.getVideoCaptureMethod().name(), null, false, 12, null);
                    if (zBooleanValue) {
                        interfaceC0965d2 = c8994k0.maxRecordingLimitJob;
                        if (interfaceC0965d2 != null) {
                            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                        }
                        c8994k0.maxRecordingLimitJob = C0997k.m5804d(c8994k0.lifecycleScope, C0979g1.m5662b(), null, new a(abstractC14154a, interfaceC11031i, c8994k0, aVar, null), 2, null);
                    }
                }
                abstractC14154a2 = this.f34346w;
                c8994k1 = this.f34345v;
                aVar2 = this.f34347x;
                thM52694e = C13946n.m52694e(value);
                if (thM52694e != null) {
                    ((C8301q5.d.a.AbstractC14154a.h) abstractC14154a2).m33763c().invoke(thM52694e);
                    TrackingEventsLogger.logVideoErrorEvent$default(c8994k1.trackingEventsLogger, "selfie", aVar2.getVideoCaptureMethod().name(), null, C13927a.m52661b(thM52694e), false, 20, null);
                }
                ((C8301q5.d.a.AbstractC14154a.h) this.f34346w).m33764d().invoke(this.f34344u.mo43374f());
                return Unit.f28062a;
                C8994k0 c8994k2 = this.f34345v;
                C8301q5.d.a aVar3 = this.f34347x;
                if (C13946n.m52697h(objMo43379k)) {
                    TrackingEventsLogger.logVideoStopEvent$default(c8994k2.trackingEventsLogger, "selfie", aVar3.getVideoCaptureMethod().name(), null, null, null, null, false, 124, null);
                    ((File) objMo43379k).delete();
                }
                C8994k0 c8994k3 = this.f34345v;
                C8301q5.d.a aVar4 = this.f34347x;
                Throwable thM52694e2 = C13946n.m52694e(objMo43379k);
                if (thM52694e2 != null) {
                    TrackingEventsLogger.logVideoErrorEvent$default(c8994k3.trackingEventsLogger, "selfie", aVar4.getVideoCaptureMethod().name(), null, C13927a.m52661b(thM52694e2), false, 20, null);
                }
                TrackingEventsLogger.logCameraInfoEvent$default(this.f34345v.trackingEventsLogger, C11062w.m43560a(this.f34344u.mo43374f()), false, 2, null);
                if (((C8301q5.d.a.AbstractC14154a.h) this.f34346w).getRecordLocalVideo()) {
                    InterfaceC11031i interfaceC11031i3 = this.f34344u;
                    this.f34343t = 2;
                    Object objMo43377i = interfaceC11031i3.mo43377i(this);
                    if (objMo43377i != objM24843e) {
                        value = objMo43377i;
                        c8994k0 = this.f34345v;
                        aVar = this.f34347x;
                        abstractC14154a = this.f34346w;
                        interfaceC11031i = this.f34344u;
                        if (C13946n.m52697h(value)) {
                            zBooleanValue = ((Boolean) value).booleanValue();
                            TrackingEventsLogger.logVideoStartEvent$default(c8994k0.trackingEventsLogger, "selfie", aVar.getVideoCaptureMethod().name(), null, false, 12, null);
                            if (zBooleanValue) {
                                interfaceC0965d2 = c8994k0.maxRecordingLimitJob;
                                if (interfaceC0965d2 != null) {
                                    InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                                }
                                c8994k0.maxRecordingLimitJob = C0997k.m5804d(c8994k0.lifecycleScope, C0979g1.m5662b(), null, new a(abstractC14154a, interfaceC11031i, c8994k0, aVar, null), 2, null);
                            }
                        }
                        abstractC14154a2 = this.f34346w;
                        c8994k1 = this.f34345v;
                        aVar2 = this.f34347x;
                        thM52694e = C13946n.m52694e(value);
                        if (thM52694e != null) {
                            ((C8301q5.d.a.AbstractC14154a.h) abstractC14154a2).m33763c().invoke(thM52694e);
                            TrackingEventsLogger.logVideoErrorEvent$default(c8994k1.trackingEventsLogger, "selfie", aVar2.getVideoCaptureMethod().name(), null, C13927a.m52661b(thM52694e), false, 20, null);
                        }
                    }
                    return objM24843e;
                }
                ((C8301q5.d.a.AbstractC14154a.h) this.f34346w).m33764d().invoke(this.f34344u.mo43374f());
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, C8301q5.d.a.AbstractC14154a abstractC14154a, C8301q5.d.a aVar, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34337u = interfaceC11031i;
            this.f34338v = c8994k0;
            this.f34339w = abstractC14154a;
            this.f34340x = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f34337u, this.f34338v, this.f34339w, this.f34340x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (p019av.C0987i.m5707g(r10, r3, r9) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34336t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19993O = C3924j.m19993O(this.f34337u.mo43370b(), new a(null));
                this.f34336t = 1;
                if (C3924j.m20008i(interfaceC3920hM19993O, this) != objM24843e) {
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
            b bVar = new b(this.f34337u, this.f34338v, this.f34339w, this.f34340x, null);
            this.f34336t = 2;
        }
    }

    /* JADX INFO: renamed from: nq.k0$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$3", m26366f = "CameraScreenRunner.kt", m26367l = {263}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34353t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34354u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC11031i f34355v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8994k0 f34356w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C8301q5.d.a.AbstractC14154a abstractC14154a, InterfaceC11031i interfaceC11031i, C8994k0 c8994k0, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34354u = abstractC14154a;
            this.f34355v = interfaceC11031i;
            this.f34356w = c8994k0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f34354u, this.f34355v, this.f34356w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34353t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long maxRecordingLengthMs = ((C8301q5.d.a.AbstractC14154a.j) this.f34354u).getMaxRecordingLengthMs();
                this.f34353t = 1;
                if (C1061z0.m5964b(maxRecordingLengthMs, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            if (this.f34355v.mo43370b().getValue() instanceof InterfaceC11066y.Closed) {
                return Unit.f28062a;
            }
            TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.f34356w.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.RECORDING_TIMED_OUT, null, null, null, 8, null), false, 2, null);
            Function1 function1 = this.f34356w.currentErrorHandler;
            if (function1 != null) {
                function1.invoke(new C11009a1());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: nq.k0$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$showRendering$takePhoto$1", m26366f = "CameraScreenRunner.kt", m26367l = {344, 349}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34357t;

        /* JADX INFO: renamed from: u */
        public int f34358u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f34359v;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C8301q5.d.a f34361x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC11031i f34362y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ C8301q5.d.a.AbstractC14154a f34363z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C8301q5.d.a aVar, InterfaceC11031i interfaceC11031i, C8301q5.d.a.AbstractC14154a abstractC14154a, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34361x = aVar;
            this.f34362y = interfaceC11031i;
            this.f34363z = abstractC14154a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            h hVar = C8994k0.this.new h(this.f34361x, this.f34362y, this.f34363z, interfaceC4681b);
            hVar.f34359v = obj;
            return hVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0088 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x0015, B:34:0x007d, B:36:0x0088, B:37:0x009d, B:39:0x00a5, B:42:0x00aa, B:44:0x00b5, B:14:0x002c, B:30:0x006a, B:17:0x0033, B:19:0x0040, B:21:0x0048, B:27:0x0056), top: B:49:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x0015, B:34:0x007d, B:36:0x0088, B:37:0x009d, B:39:0x00a5, B:42:0x00aa, B:44:0x00b5, B:14:0x002c, B:30:0x006a, B:17:0x0033, B:19:0x0040, B:21:0x0048, B:27:0x0056), top: B:49:0x000d }] */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            int i10;
            Object objMo43375g;
            int i11;
            C8301q5.d.a.AbstractC14154a abstractC14154a;
            C8301q5.d.a.AbstractC14154a abstractC14154a2;
            Throwable thM52694e;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f34359v;
            Object objM24843e = C5447c.m24843e();
            int i12 = this.f34358u;
            try {
                if (i12 == 0) {
                    C13947o.m52701b(obj);
                    C8994k0.this.takingManualCapture = true;
                    i10 = (this.f34361x.getIsFlashEnabled() || (this.f34361x.getIsAutoFlashOnManualCaptureEnabled() && this.f34361x.getIsDimLightConditions())) ? 1 : 0;
                    if (i10 != 0) {
                        C8994k0.this.m36808G(true);
                        this.f34359v = interfaceC1021p0;
                        this.f34357t = i10;
                        this.f34358u = 1;
                        if (C1061z0.m5964b(1000L, this) == objM24843e) {
                        }
                    }
                    return objM24843e;
                }
                if (i12 == 1) {
                    i10 = this.f34357t;
                    C13947o.m52701b(obj);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.f34357t;
                    C13947o.m52701b(obj);
                    objMo43375g = ((C13946n) obj).getValue();
                }
                C1025q0.m5918h(interfaceC1021p0);
                abstractC14154a = this.f34363z;
                if (C13946n.m52697h(objMo43375g)) {
                    Function1<String, Unit> function1M33758d = ((C8301q5.d.a.AbstractC14154a.e) abstractC14154a).m33758d();
                    String absolutePath = ((File) objMo43375g).getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    function1M33758d.invoke(absolutePath);
                }
                abstractC14154a2 = this.f34363z;
                thM52694e = C13946n.m52694e(objMo43375g);
                if (thM52694e != null && !(thM52694e instanceof C11826o0)) {
                    ((C8301q5.d.a.AbstractC14154a.e) abstractC14154a2).m33757c().invoke(thM52694e);
                }
                if (i11 != 0) {
                    C8994k0.this.m36808G(false);
                }
                C8994k0.this.takingManualCapture = false;
                return Unit.f28062a;
                C1025q0.m5918h(interfaceC1021p0);
                InterfaceC11031i interfaceC11031i = this.f34362y;
                this.f34359v = interfaceC1021p0;
                this.f34357t = i10;
                this.f34358u = 2;
                objMo43375g = interfaceC11031i.mo43375g(this);
                if (objMo43375g != objM24843e) {
                    i11 = i10;
                    C1025q0.m5918h(interfaceC1021p0);
                    abstractC14154a = this.f34363z;
                    if (C13946n.m52697h(objMo43375g)) {
                        Function1<String, Unit> function1M33758d2 = ((C8301q5.d.a.AbstractC14154a.e) abstractC14154a).m33758d();
                        String absolutePath2 = ((File) objMo43375g).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        function1M33758d2.invoke(absolutePath2);
                    }
                    abstractC14154a2 = this.f34363z;
                    thM52694e = C13946n.m52694e(objMo43375g);
                    if (thM52694e != null) {
                        ((C8301q5.d.a.AbstractC14154a.e) abstractC14154a2).m33757c().invoke(thM52694e);
                    }
                    if (i11 != 0) {
                        C8994k0.this.m36808G(false);
                    }
                    C8994k0.this.takingManualCapture = false;
                    return Unit.f28062a;
                }
                return objM24843e;
            } catch (Throwable th2) {
                C8994k0.this.takingManualCapture = false;
                throw th2;
            }
        }
    }

    public C8994k0(@NotNull Context context, @NotNull InterfaceC9008r0 viewController, @NotNull C11056t cameraPreview, @NotNull C11012b1 selfieDirectionFeed, @NotNull TrackingEventsLogger trackingEventsLogger, boolean z10) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.context = context;
        this.viewController = viewController;
        this.cameraPreview = cameraPreview;
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        this.useCameraXForVideo = z10;
        this.lifecycleScope = C0718t.m3722a(C12928g.m49504i(context));
        List<C11812h0> listM45671a = C11808f0.m45671a(context);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM45671a, 10));
        Iterator<T> it = listM45671a.iterator();
        while (it.hasNext()) {
            arrayList.add(((C11812h0) it.next()).getFacing());
        }
        this.cameraFacingDirections = CollectionsKt.m30027X(arrayList);
        this.viewController.mo36866a();
    }

    /* JADX INFO: renamed from: J */
    public static final Unit m36764J(C8994k0 c8994k0, C8301q5.d.a aVar, int i10) {
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(c8994k0.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.SWITCH_CAMERA, null, 2, null), false, 2, null);
        aVar.m33742s().invoke(c8994k0.cameraFacingDirections.get(i10));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K */
    public static final Unit m36765K(C8301q5.d.a aVar, C8994k0 c8994k0) {
        boolean z10 = !aVar.getIsFlashEnabled();
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(c8994k0.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.FLASH, null, 2, null), false, 2, null);
        aVar.m33744u().invoke(Boolean.valueOf(z10));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L */
    public static final Unit m36766L(C8301q5.d.a aVar) {
        aVar.m33740q().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M */
    public static final Unit m36767M(C8301q5.d.a aVar) {
        aVar.m33743t().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N */
    public static final Unit m36768N(C8994k0 c8994k0, C7250c0 c7250c0) {
        TrackingEventsLogger.logSelfieCaptureButtonClickedEvent$default(c8994k0.trackingEventsLogger, new SelfieCaptureButtonEventData(SelfieCaptureButtonType.SHUTTER, null, 2, null), false, 2, null);
        Function0 function0 = (Function0) c7250c0.f28156a;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O */
    public static final Unit m36769O(C8994k0 c8994k0, InterfaceC11031i interfaceC11031i) {
        C12634b.m48298a(c8994k0.selfieDirectionFeed, interfaceC11031i, c8994k0.viewController.mo36867b());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m36770P(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.g) abstractC14154a).m33761b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m36771Q(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.g) abstractC14154a).m33761b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m36772R(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.g) abstractC14154a).m33761b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m36773S(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.g) abstractC14154a).m33761b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m36774T(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.g) abstractC14154a).m33761b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m36775U(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.i) abstractC14154a).m33767c().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m36776V(C8994k0 c8994k0, C8301q5.d.a aVar, InterfaceC11031i interfaceC11031i, C8301q5.d.a.AbstractC14154a abstractC14154a) {
        m36778X(c8994k0, aVar, interfaceC11031i, abstractC14154a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m36777W(C8301q5.d.a.AbstractC14154a abstractC14154a) {
        ((C8301q5.d.a.AbstractC14154a.f) abstractC14154a).m33760b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final void m36778X(C8994k0 c8994k0, C8301q5.d.a aVar, InterfaceC11031i interfaceC11031i, C8301q5.d.a.AbstractC14154a abstractC14154a) {
        if (c8994k0.takingManualCapture) {
            return;
        }
        InterfaceC0965d2 interfaceC0965d2 = c8994k0.manualCaptureJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        c8994k0.manualCaptureJob = C0997k.m5804d(c8994k0.lifecycleScope, C0979g1.m5663c(), null, c8994k0.new h(aVar, interfaceC11031i, abstractC14154a, null), 2, null);
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC11031i m36804C(C8301q5.d.a rendering, Camera2PreviewView camera2Preview) throws CameraAccessException {
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CameraChoices cameraChoicesM45672b = C11808f0.m45672b(applicationContext, m36811Y(rendering.getFacingMode()));
        if (cameraChoicesM45672b != null) {
            return rendering.getCamera2ControllerFactory().mo45656a(cameraChoicesM45672b, camera2Preview, this.selfieDirectionFeed, EnumC13875a.valueOf(rendering.getVideoCaptureMethod().toString()), rendering.getWebRtcManager(), rendering.getIsAudioRequired());
        }
        rendering.m33741r().invoke(new C11061v0());
        return new C11059u0(camera2Preview);
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC11031i m36805D(C8301q5.d.a rendering, boolean recordVideo) {
        return rendering.getCameraXControllerFactory().mo43381a(this.cameraPreview, this.viewController.mo36878k(), new b(rendering, recordVideo), rendering.getIsAudioRequired());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX INFO: renamed from: E */
    public final InterfaceC11031i m36806E(C8301q5.d.a rendering) throws CameraAccessException {
        InterfaceC11031i interfaceC11031iM36804C;
        InterfaceC11031i interfaceC11031i = this.cameraController;
        if (interfaceC11031i != null) {
            if (this.currentFacingMode == rendering.getFacingMode()) {
                interfaceC11031i.mo43378j();
                return interfaceC11031i;
            }
            interfaceC11031i.destroy();
        }
        Camera2PreviewView camera2PreviewViewMo36877j = this.viewController.mo36877j();
        int i10 = a.f34321d[rendering.getVideoCaptureMethod().ordinal()];
        if (i10 == 1) {
            interfaceC11031iM36804C = m36804C(rendering, camera2PreviewViewMo36877j);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C13944l();
                }
            } else if (!this.useCameraXForVideo) {
                interfaceC11031iM36804C = m36804C(rendering, camera2PreviewViewMo36877j);
            }
            interfaceC11031iM36804C = m36805D(rendering, rendering.getVideoCaptureMethod() == EnumC13875a.Upload);
        }
        C12928g.m49504i(this.context).mo3649a().mo3678a(new c(interfaceC11031iM36804C));
        m36807F(interfaceC11031iM36804C);
        interfaceC11031iM36804C.mo43378j();
        this.cameraController = interfaceC11031iM36804C;
        this.currentFacingMode = rendering.getFacingMode();
        return interfaceC11031iM36804C;
    }

    /* JADX INFO: renamed from: F */
    public final void m36807F(InterfaceC11031i cameraController) {
        InterfaceC0965d2 interfaceC0965d2 = this.cameraStateListenerJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.cameraStateListenerJob = C0997k.m5804d(C0718t.m3722a(C12928g.m49504i(this.context)), null, null, new d(cameraController, this, null), 3, null);
    }

    /* JADX INFO: renamed from: G */
    public final void m36808G(boolean on2) {
        Window window;
        Window window2;
        InterfaceC11031i interfaceC11031i = this.cameraController;
        if (interfaceC11031i == null) {
            return;
        }
        C11060v.b facingMode = interfaceC11031i.mo43374f().getFacingMode();
        if (on2) {
            if (facingMode != C11060v.b.User) {
                interfaceC11031i.mo43369a(true);
                return;
            }
            this.viewController.mo36868c();
            ActivityC6690b activityC6690bM49496a = C12928g.m49496a(this.context);
            if (activityC6690bM49496a == null || (window2 = activityC6690bM49496a.getWindow()) == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.screenBrightness = 1.0f;
            window2.setAttributes(attributes);
            return;
        }
        if (facingMode != C11060v.b.User) {
            interfaceC11031i.mo43369a(false);
            return;
        }
        this.viewController.mo36880m();
        ActivityC6690b activityC6690bM49496a2 = C12928g.m49496a(this.context);
        if (activityC6690bM49496a2 == null || (window = activityC6690bM49496a2.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.screenBrightness = -1.0f;
        window.setAttributes(attributes2);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x026c  */
    /* JADX WARN: Code duplicated, block: B:109:0x026e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0282  */
    /* JADX WARN: Code duplicated, block: B:119:0x0298  */
    /* JADX WARN: Code duplicated, block: B:121:0x02aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:143:0x0360  */
    /* JADX WARN: Code duplicated, block: B:147:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0375  */
    /* JADX WARN: Code duplicated, block: B:154:0x0395  */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, nq.y] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, nq.x] */
    /* JADX INFO: renamed from: H */
    public final void m36809H(@NotNull C8301q5.d.a rendering, @Nullable C6913a systemUiController) throws CameraAccessException {
        C11024f1.c cVar;
        boolean isCapturing;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        final int iIndexOf;
        String str;
        TextBasedComponentStyle navBarTitleStyleValue;
        boolean z16;
        boolean z17;
        boolean z18;
        StepStyles.SelfieStepStyle styles;
        int i10;
        String string;
        Function1<? super Throwable, Unit> function1;
        final C8994k0 c8994k0 = this;
        final C8301q5.d.a rendering2 = rendering;
        Intrinsics.checkNotNullParameter(rendering2, "rendering");
        c8994k0.currentErrorHandler = rendering2.m33741r();
        c8994k0.permissionChangedHandler = rendering2.m33745v();
        StepStyles.SelfieStepStyle styles2 = rendering2.getStyles();
        if (styles2 != null) {
            c8994k0.viewController.mo36876i(styles2, systemUiController);
        }
        if (rendering2.getRequestingPermissions()) {
            return;
        }
        final InterfaceC11031i interfaceC11031iM36806E = m36806E(rendering);
        if (rendering2.getRecordingLocallyRequired() && !interfaceC11031iM36806E.getRecordingStarted() && (function1 = c8994k0.currentErrorHandler) != null) {
            function1.invoke(new C11069z0(false));
        }
        interfaceC11031iM36806E.getPreviewView().setVisibility(0);
        C9010s0 c9010s0Mo36882o = c8994k0.viewController.mo36882o(rendering2.getRequireStrictSelfieCapture());
        c8994k0.selfieDirectionFeed.m43391m(c9010s0Mo36882o.getMinFaceRatio(), c9010s0Mo36882o.getMaxFaceRatio(), rendering2.getIsAutoFlashOnManualCaptureEnabled());
        C11012b1 c11012b1 = c8994k0.selfieDirectionFeed;
        EnumC12881a pose = rendering2.getPose();
        int i11 = pose == null ? -1 : a.f34318a[pose.ordinal()];
        if (i11 == -1) {
            cVar = C11024f1.c.None;
        } else if (i11 == 1) {
            cVar = C11024f1.c.Center;
        } else if (i11 == 2) {
            cVar = C11024f1.c.Left;
        } else if (i11 == 3) {
            cVar = C11024f1.c.Right;
        } else if (i11 == 4) {
            cVar = C11024f1.c.Up;
        } else {
            if (i11 != 5) {
                throw new C13944l();
            }
            cVar = C11024f1.c.Down;
        }
        c11012b1.m43392n(cVar);
        if (!c8994k0.takingManualCapture) {
            c8994k0.m36808G(rendering2.getIsFlashOn());
        }
        final C7250c0 c7250c0 = new C7250c0();
        final C8301q5.d.a.AbstractC14154a mode = rendering2.getMode();
        if (!(mode instanceof C8301q5.d.a.AbstractC14154a.h)) {
            if (mode instanceof C8301q5.d.a.AbstractC14154a.j) {
                InterfaceC0965d2 interfaceC0965d2 = c8994k0.maxRecordingLimitJob;
                if (interfaceC0965d2 != null) {
                    InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                }
                c8994k0.maxRecordingLimitJob = C0997k.m5804d(c8994k0.lifecycleScope, C0979g1.m5662b(), null, new g(mode, interfaceC11031iM36806E, c8994k0, null), 2, null);
            } else {
                if (mode instanceof C8301q5.d.a.AbstractC14154a.g) {
                    C8301q5.d.a.AbstractC14154a.g gVar = (C8301q5.d.a.AbstractC14154a.g) mode;
                    switch (a.f34319b[gVar.getOverlay().ordinal()]) {
                        case 1:
                        case 2:
                            gVar.m33761b().invoke();
                            break;
                        case 3:
                            c8994k0.viewController.mo36879l(new Function0() { // from class: nq.w
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36770P(mode);
                                }
                            });
                            break;
                        case 4:
                            c8994k0.viewController.mo36874g(new Function0() { // from class: nq.f0
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36771Q(mode);
                                }
                            });
                            break;
                        case 5:
                            c8994k0.viewController.mo36883p(new Function0() { // from class: nq.g0
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36772R(mode);
                                }
                            });
                            break;
                        case 6:
                            c8994k0.viewController.mo36881n(new Function0() { // from class: nq.h0
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36773S(mode);
                                }
                            });
                            break;
                        case 7:
                            c8994k0.viewController.mo36875h(new Function0() { // from class: nq.i0
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36774T(mode);
                                }
                            });
                            break;
                        default:
                            throw new C13944l();
                    }
                } else {
                    if (mode instanceof C8301q5.d.a.AbstractC14154a.c) {
                        c8994k0.viewController.mo36873f(((C8301q5.d.a.AbstractC14154a.c) mode).getCountDown());
                        z11 = false;
                        z12 = false;
                        isCapturing = false;
                        z13 = true;
                    } else if (mode instanceof C8301q5.d.a.AbstractC14154a.i) {
                        C8301q5.d.a.AbstractC14154a.i iVar = (C8301q5.d.a.AbstractC14154a.i) mode;
                        if (iVar.getImageCaptured()) {
                            c8994k0.viewController.mo36870d(rendering2.getMessage(), rendering2.getDescription(), new Function0() { // from class: nq.j0
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36775U(mode);
                                }
                            });
                        } else {
                            iVar.m33767c().invoke();
                        }
                        z12 = false;
                        z13 = false;
                        isCapturing = false;
                        z11 = true;
                    } else if (mode instanceof C8301q5.d.a.AbstractC14154a.C14155a) {
                        c8994k0 = c8994k0;
                        z12 = false;
                        z13 = false;
                        isCapturing = false;
                        z11 = true;
                        interfaceC11031iM36806E = interfaceC11031iM36806E;
                        rendering2 = rendering2;
                        z10 = true;
                    } else {
                        if (mode instanceof C8301q5.d.a.AbstractC14154a.e) {
                            c7250c0.f28156a = new Function0() { // from class: nq.x
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36776V(this.f34413a, rendering2, interfaceC11031iM36806E, mode);
                                }
                            };
                            C8301q5.d.a.AbstractC14154a.e eVar = (C8301q5.d.a.AbstractC14154a.e) mode;
                            if (eVar.getForceCapture()) {
                                m36778X(c8994k0, rendering2, interfaceC11031iM36806E, mode);
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (eVar.getIsCapturing() || c8994k0.takingManualCapture) {
                                z11 = false;
                            }
                            isCapturing = eVar.getIsCapturing();
                            z12 = false;
                        } else if (mode instanceof C8301q5.d.a.AbstractC14154a.f) {
                            c7250c0.f28156a = new Function0() { // from class: nq.y
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C8994k0.m36777W(mode);
                                }
                            };
                        } else if (mode instanceof C8301q5.d.a.AbstractC14154a.b) {
                            isCapturing = ((C8301q5.d.a.AbstractC14154a.b) mode).getIsCapturing();
                            z11 = false;
                            z12 = false;
                        } else {
                            if (!(mode instanceof C8301q5.d.a.AbstractC14154a.C14156d)) {
                                throw new C13944l();
                            }
                            InterfaceC0965d2 interfaceC0965d3 = c8994k0.maxRecordingLimitJob;
                            if (interfaceC0965d3 != null) {
                                InterfaceC0965d2.a.m5621a(interfaceC0965d3, null, 1, null);
                            }
                            if (((C8301q5.d.a.AbstractC14154a.C14156d) mode).getStartFinalize()) {
                                C0997k.m5804d(c8994k0.lifecycleScope, C0979g1.m5663c(), null, new e(interfaceC11031iM36806E, c8994k0, rendering2, mode, null), 2, null);
                            }
                            isCapturing = false;
                            z10 = true;
                            z11 = true;
                            z12 = true;
                            z13 = true;
                        }
                        z13 = true;
                        interfaceC11031iM36806E = interfaceC11031iM36806E;
                        rendering2 = rendering2;
                        z10 = z12;
                    }
                    interfaceC11031iM36806E = interfaceC11031iM36806E;
                    rendering2 = rendering2;
                    z10 = isCapturing;
                }
                z12 = false;
                isCapturing = false;
                z11 = true;
                z13 = true;
                interfaceC11031iM36806E = interfaceC11031iM36806E;
                rendering2 = rendering2;
                z10 = isCapturing;
            }
            if (rendering2.getFacingMode() == C11060v.b.User) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z10 && c8994k0.cameraFacingDirections.size() >= 2 && rendering2.getAllowSwitchCamera()) {
                z15 = true;
            } else {
                z15 = false;
            }
            iIndexOf = (c8994k0.cameraFacingDirections.indexOf(rendering2.getFacingMode()) + 1) % c8994k0.cameraFacingDirections.size();
            if (z15) {
                i10 = a.f34320c[c8994k0.cameraFacingDirections.get(iIndexOf).ordinal()];
                if (i10 != 1) {
                    Context context = c8994k0.context;
                    string = context.getString(C6910g.f27255Z, context.getString(C6910g.f27262d));
                } else if (i10 != 2) {
                    Context context2 = c8994k0.context;
                    string = context2.getString(C6910g.f27255Z, context2.getString(C6910g.f27260c));
                } else {
                    if (i10 == 3) {
                        throw new C13944l();
                    }
                    string = c8994k0.context.getString(C6910g.f27257a0);
                }
                str = string;
            } else {
                str = null;
            }
            InterfaceC9008r0 interfaceC9008r0 = c8994k0.viewController;
            boolean z19 = z11;
            String title = rendering2.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String();
            String autoCaptureText = rendering2.getAutoCaptureText();
            String realTimeHint = rendering2.getRealTimeHint();
            String message = rendering2.getMessage();
            final InterfaceC11031i interfaceC11031i = interfaceC11031iM36806E;
            String description = rendering2.getDescription();
            String captureSuccessText = rendering2.getCaptureSuccessText();
            String disclaimerText = rendering2.getDisclaimerText();
            boolean isAutoCaptureOn = rendering2.getIsAutoCaptureOn();
            boolean isFlashEnabled = rendering2.getIsFlashEnabled();
            navBarTitleStyleValue = null;
            String hintVerifyingText = rendering2.getHintVerifyingText();
            String hintAutoCaptureTimeoutText = rendering2.getHintAutoCaptureTimeoutText();
            boolean z20 = rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.j;
            if ((rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.j) && !(rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.h)) {
                InterfaceC11066y value = interfaceC11031i.mo43370b().getValue();
                z16 = z10;
                InterfaceC11066y.Ready ready = value instanceof InterfaceC11066y.Ready ? (InterfaceC11066y.Ready) value : null;
                if (ready == null || ready.getFirstFrameReceived()) {
                    z17 = false;
                }
                z18 = true;
                boolean z21 = !z16;
                boolean z22 = !z16;
                if (z13 || !z19 || c7250c0.f28156a == 0) {
                    z18 = false;
                }
                boolean z23 = rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.c;
                C6663a navigationState = rendering2.getNavigationState();
                String navBarTitle = rendering2.getNavBarTitle();
                styles = rendering2.getStyles();
                if (styles != null) {
                    navBarTitleStyleValue = styles.getNavBarTitleStyleValue();
                }
                interfaceC9008r0.mo36871e(systemUiController, title, autoCaptureText, realTimeHint, message, description, captureSuccessText, disclaimerText, hintAutoCaptureTimeoutText, hintVerifyingText, isAutoCaptureOn, isFlashEnabled, z14, z20, z17, z12, str, z15, z13, z21, z13, z22, z18, z23, isCapturing, navigationState, navBarTitle, navBarTitleStyleValue, c8994k0.m36813a0(rendering2.getMode().getOverlay(), z14), rendering2.getPoseScore(), rendering2.getBrightnessInfo(), rendering2.getWatermarkText(), rendering2.getStyles(), new Function0() { // from class: nq.z
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36764J(this.f34418a, rendering2, iIndexOf);
                    }
                }, new Function0() { // from class: nq.a0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36765K(rendering2, c8994k0);
                    }
                }, new Function0() { // from class: nq.b0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36766L(rendering2);
                    }
                }, new Function0() { // from class: nq.c0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36767M(rendering2);
                    }
                }, new Function0() { // from class: nq.d0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36768N(this.f34283a, c7250c0);
                    }
                });
                C7349a0.m30798b(interfaceC11031i.getPreviewView(), new Function0() { // from class: nq.e0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8994k0.m36769O(this.f34287a, interfaceC11031i);
                    }
                });
                c8994k0.lastRendering = rendering2;
            }
            z16 = z10;
            z17 = true;
            z18 = true;
            boolean z24 = !z16;
            boolean z25 = !z16;
            if (z13) {
                z18 = false;
            } else {
                z18 = false;
            }
            boolean z26 = rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.c;
            C6663a navigationState2 = rendering2.getNavigationState();
            String navBarTitle2 = rendering2.getNavBarTitle();
            styles = rendering2.getStyles();
            if (styles != null) {
                navBarTitleStyleValue = styles.getNavBarTitleStyleValue();
            }
            interfaceC9008r0.mo36871e(systemUiController, title, autoCaptureText, realTimeHint, message, description, captureSuccessText, disclaimerText, hintAutoCaptureTimeoutText, hintVerifyingText, isAutoCaptureOn, isFlashEnabled, z14, z20, z17, z12, str, z15, z13, z24, z13, z25, z18, z26, isCapturing, navigationState2, navBarTitle2, navBarTitleStyleValue, c8994k0.m36813a0(rendering2.getMode().getOverlay(), z14), rendering2.getPoseScore(), rendering2.getBrightnessInfo(), rendering2.getWatermarkText(), rendering2.getStyles(), new Function0() { // from class: nq.z
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36764J(this.f34418a, rendering2, iIndexOf);
                }
            }, new Function0() { // from class: nq.a0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36765K(rendering2, c8994k0);
                }
            }, new Function0() { // from class: nq.b0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36766L(rendering2);
                }
            }, new Function0() { // from class: nq.c0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36767M(rendering2);
                }
            }, new Function0() { // from class: nq.d0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36768N(this.f34283a, c7250c0);
                }
            });
            C7349a0.m30798b(interfaceC11031i.getPreviewView(), new Function0() { // from class: nq.e0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8994k0.m36769O(this.f34287a, interfaceC11031i);
                }
            });
            c8994k0.lastRendering = rendering2;
        }
        AbstractC0704m abstractC0704m = c8994k0.lifecycleScope;
        AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
        f fVar = new f(interfaceC11031iM36806E, c8994k0, mode, rendering2, null);
        rendering2 = rendering2;
        C0997k.m5804d(abstractC0704m, abstractC1003l0M5661a, null, fVar, 2, null);
        c8994k0 = c8994k0;
        z12 = false;
        isCapturing = false;
        z11 = true;
        z13 = true;
        interfaceC11031iM36806E = interfaceC11031iM36806E;
        rendering2 = rendering2;
        z10 = true;
        if (rendering2.getFacingMode() == C11060v.b.User) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z10) {
            z15 = false;
        } else {
            z15 = false;
        }
        iIndexOf = (c8994k0.cameraFacingDirections.indexOf(rendering2.getFacingMode()) + 1) % c8994k0.cameraFacingDirections.size();
        if (z15) {
            i10 = a.f34320c[c8994k0.cameraFacingDirections.get(iIndexOf).ordinal()];
            if (i10 != 1) {
                Context context3 = c8994k0.context;
                string = context3.getString(C6910g.f27255Z, context3.getString(C6910g.f27262d));
            } else if (i10 != 2) {
                Context context4 = c8994k0.context;
                string = context4.getString(C6910g.f27255Z, context4.getString(C6910g.f27260c));
            } else {
                if (i10 == 3) {
                    throw new C13944l();
                }
                string = c8994k0.context.getString(C6910g.f27257a0);
            }
            str = string;
        } else {
            str = null;
        }
        InterfaceC9008r0 interfaceC9008r1 = c8994k0.viewController;
        boolean z110 = z11;
        String title2 = rendering2.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String();
        String autoCaptureText2 = rendering2.getAutoCaptureText();
        String realTimeHint2 = rendering2.getRealTimeHint();
        String message2 = rendering2.getMessage();
        final InterfaceC11031i interfaceC11031i2 = interfaceC11031iM36806E;
        String description2 = rendering2.getDescription();
        String captureSuccessText2 = rendering2.getCaptureSuccessText();
        String disclaimerText2 = rendering2.getDisclaimerText();
        boolean isAutoCaptureOn2 = rendering2.getIsAutoCaptureOn();
        boolean isFlashEnabled2 = rendering2.getIsFlashEnabled();
        navBarTitleStyleValue = null;
        String hintVerifyingText2 = rendering2.getHintVerifyingText();
        String hintAutoCaptureTimeoutText2 = rendering2.getHintAutoCaptureTimeoutText();
        boolean z27 = rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.j;
        if (rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.j) {
            z16 = z10;
            z17 = true;
        } else {
            z16 = z10;
            z17 = true;
        }
        z18 = true;
        boolean z28 = !z16;
        boolean z29 = !z16;
        if (z13) {
            z18 = false;
        } else {
            z18 = false;
        }
        boolean z210 = rendering2.getMode() instanceof C8301q5.d.a.AbstractC14154a.c;
        C6663a navigationState3 = rendering2.getNavigationState();
        String navBarTitle3 = rendering2.getNavBarTitle();
        styles = rendering2.getStyles();
        if (styles != null) {
            navBarTitleStyleValue = styles.getNavBarTitleStyleValue();
        }
        interfaceC9008r1.mo36871e(systemUiController, title2, autoCaptureText2, realTimeHint2, message2, description2, captureSuccessText2, disclaimerText2, hintAutoCaptureTimeoutText2, hintVerifyingText2, isAutoCaptureOn2, isFlashEnabled2, z14, z27, z17, z12, str, z15, z13, z28, z13, z29, z18, z210, isCapturing, navigationState3, navBarTitle3, navBarTitleStyleValue, c8994k0.m36813a0(rendering2.getMode().getOverlay(), z14), rendering2.getPoseScore(), rendering2.getBrightnessInfo(), rendering2.getWatermarkText(), rendering2.getStyles(), new Function0() { // from class: nq.z
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36764J(this.f34418a, rendering2, iIndexOf);
            }
        }, new Function0() { // from class: nq.a0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36765K(rendering2, c8994k0);
            }
        }, new Function0() { // from class: nq.b0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36766L(rendering2);
            }
        }, new Function0() { // from class: nq.c0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36767M(rendering2);
            }
        }, new Function0() { // from class: nq.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36768N(this.f34283a, c7250c0);
            }
        });
        C7349a0.m30798b(interfaceC11031i2.getPreviewView(), new Function0() { // from class: nq.e0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8994k0.m36769O(this.f34287a, interfaceC11031i2);
            }
        });
        c8994k0.lastRendering = rendering2;
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8301q5.d.a rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        m36809H(rendering, C6915c.m29018a(viewEnvironment));
    }

    /* JADX INFO: renamed from: Y */
    public final EnumC11822m0 m36811Y(C11060v.b bVar) {
        int i10 = a.f34320c[bVar.ordinal()];
        if (i10 == 1) {
            return EnumC11822m0.FRONT;
        }
        if (i10 == 2) {
            return EnumC11822m0.BACK;
        }
        if (i10 == 3) {
            return EnumC11822m0.EXTERNAL;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: Z */
    public final C11056t.a m36812Z(C11060v.b bVar) {
        int i10 = a.f34320c[bVar.ordinal()];
        if (i10 == 1) {
            return C11056t.a.FRONT;
        }
        if (i10 == 2) {
            return C11056t.a.BACK;
        }
        if (i10 == 3) {
            return C11056t.a.EXTERNAL;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: a0 */
    public final SelfieOverlayView.EnumC3352e m36813a0(C8301q5.d.a.b bVar, boolean z10) {
        switch (a.f34319b[bVar.ordinal()]) {
            case 1:
                return SelfieOverlayView.EnumC3352e.None;
            case 2:
                return SelfieOverlayView.EnumC3352e.Finalizing;
            case 3:
                return SelfieOverlayView.EnumC3352e.Center;
            case 4:
                return z10 ? SelfieOverlayView.EnumC3352e.Left : SelfieOverlayView.EnumC3352e.Right;
            case 5:
                return z10 ? SelfieOverlayView.EnumC3352e.Right : SelfieOverlayView.EnumC3352e.Left;
            case 6:
                return SelfieOverlayView.EnumC3352e.Up;
            case 7:
                return SelfieOverlayView.EnumC3352e.Down;
            default:
                throw new C13944l();
        }
    }
}

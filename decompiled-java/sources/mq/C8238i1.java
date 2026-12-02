package mq;

import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import ir.C6663a;
import ls.C7686g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p254ks.InterfaceC7375a;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p428rq.PoseInfo;
import p461tq.C11507l2;
import p483un.C11801c;
import p568xn.C12882b;
import p568xn.EnumC12881a;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11008a0;
import sn.C11060v;

/* JADX INFO: renamed from: mq.i1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a×\u0002\u00108\u001a\u0002072\u0006\u0010\u0001\u001a\u00020\u00002&\u0010\b\u001a\"0\u0002R\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001cj\u0002`\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u000f2\b\b\u0002\u00104\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u00020\u000f2\b\b\u0002\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b8\u00109\u001a½\u0002\u0010;\u001a\u0002072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050:2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001cj\u0002`\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u000f2\b\b\u0002\u00104\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u00020\u000f2\b\b\u0002\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b;\u0010<\u001a\u001f\u0010=\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010?\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b?\u0010>\u001a\u0013\u0010A\u001a\u00020@*\u00020\u0011H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, m29992d2 = {"Lmq/q5$b;", "renderProps", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/selfie/RenderContext;", "Lln/k;", "Lmq/y0;", "Lmq/q5$c;", BuildConfig.FLAVOR, "context", "Lxn/a;", "pose", BuildConfig.FLAVOR, Title.type, "message", "realTimeHint", BuildConfig.FLAVOR, "isAutoCaptureOn", "Lmq/q5$d$c$b;", "mode", "Lmq/q5$d$c$a;", "assetOverrides", "requireStrictSelfieCapture", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "onCameraError", "onPermissionChanged", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", "isAudioRequired", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", BuildConfig.FLAVOR, "poseScore", "Lxn/b;", "brightnessInfo", "Lsn/v$b;", "facingMode", "isFlashEnabled", "isAutoFlashOnManualCaptureEnabled", "isDimLightConditions", "isFlashOn", "requestingPermissions", "recordingLocallyRequired", "allowSwitchCamera", "Lmq/q5$d;", "m", "(Lmq/q5$b;Lln/k$a;Lxn/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmq/q5$d$c$b;Lmq/q5$d$c$a;ZLir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzn/a;Lks/a;ZLsn/a0$a;Lun/c$a;FLxn/b;Lsn/v$b;ZZZZZZZ)Lmq/q5$d;", "Lls/g;", "g", "(Lmq/q5$b;Lls/g;Lxn/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmq/q5$d$c$b;Lmq/q5$d$c$a;ZLir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzn/a;Lks/a;ZLsn/a0$a;Lun/c$a;FLxn/b;Lsn/v$b;ZZZZZZZ)Lmq/q5$d;", "l", "(Lmq/q5$b;Lxn/a;)Ljava/lang/String;", "k", "Lmq/q5$d$a$a;", "s", "(Lmq/q5$d$c$b;)Lmq/q5$d$a$a;", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8238i1 {

    /* JADX INFO: renamed from: mq.i1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30691a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30692b;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Center.ordinal()] = 3;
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
            f30691a = iArr;
            int[] iArr2 = new int[EnumC8188c.values().length];
            try {
                iArr2[EnumC8188c.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC8188c.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC8188c.K0000.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f30692b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C8301q5.d m33254g(@NotNull C8301q5.Input renderProps, @NotNull final C7686g<AbstractC8352y0> context, @Nullable EnumC12881a enumC12881a, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @NotNull C8301q5.d.c.b mode, @NotNull C8301q5.d.c.AssetOverrides assetOverrides, boolean z11, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull Function1<? super Throwable, Unit> onCameraError, @NotNull Function0<Unit> onPermissionChanged, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z12, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, float f10, @Nullable C12882b c12882b, @NotNull C11060v.b facingMode, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        String cameraLoadingTitle;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(assetOverrides, "assetOverrides");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onCameraError, "onCameraError");
        Intrinsics.checkNotNullParameter(onPermissionChanged, "onPermissionChanged");
        Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(facingMode, "facingMode");
        int i10 = a.f30692b[renderProps.getDesignVersion().ordinal()];
        if (i10 == 1) {
            return new C8301q5.d.c(str, str2, mode, renderProps.getStyles(), assetOverrides, z11, navigationState, onBack, onCancel, onCameraError, onPermissionChanged, videoCaptureMethod, interfaceC7375a, z12, cameraXControllerFactory, camera2ControllerFactory, z18, renderProps.getFlowWatermarkText(), renderProps.getStrings().getCapturePageNavBarTitle());
        }
        if (i10 != 2 && i10 != 3) {
            throw new C13944l();
        }
        if (!(mode instanceof C8301q5.d.c.b.g)) {
            cameraLoadingTitle = mode instanceof C8301q5.d.c.b.i ? renderProps.getStrings().getCameraLoadingTitle() : m33259l(renderProps, enumC12881a);
        } else if (renderProps.getDesignVersion() == EnumC8188c.K0000) {
            PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(renderProps.m33662z());
            EnumC12881a pose = poseInfo != null ? poseInfo.getPose() : null;
            int i11 = pose == null ? -1 : a.f30691a[pose.ordinal()];
            if (i11 == 1 || i11 == 2) {
                cameraLoadingTitle = m33259l(renderProps, enumC12881a);
            } else {
                cameraLoadingTitle = i11 != 3 ? renderProps.getStrings().getCameraLoadingTitle() : m33258k(renderProps, enumC12881a);
            }
        } else {
            cameraLoadingTitle = renderProps.getStrings().getCameraLoadingTitle();
        }
        String strM33258k = m33258k(renderProps, enumC12881a);
        String autoCaptureOn = z10 ? renderProps.getStrings().getAutoCaptureOn() : null;
        String captureSuccess = renderProps.getStrings().getCaptureSuccess();
        String disclaimer = renderProps.getStrings().getDisclaimer();
        String selfieHintVerifying = renderProps.getStrings().getSelfieHintVerifying();
        return new C8301q5.d.a(str, cameraLoadingTitle, strM33258k, autoCaptureOn, captureSuccess, disclaimer, str3, renderProps.getStrings().getSelfieHintAutoCaptureTimeout(), selfieHintVerifying, z10, m33266s(mode), renderProps.getStyles(), z11, navigationState, onBack, onCancel, onCameraError, onPermissionChanged, videoCaptureMethod, interfaceC7375a, z12, cameraXControllerFactory, camera2ControllerFactory, new Function1() { // from class: mq.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33256i(context, (C11060v.b) obj);
            }
        }, f10, c12882b, facingMode, z13, z14, z16, z15, new Function1() { // from class: mq.g1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33257j(context, ((Boolean) obj).booleanValue());
            }
        }, enumC12881a, z17, z18, z19, renderProps.getDesignVersion(), renderProps.getFlowWatermarkText(), renderProps.getStrings().getCapturePageNavBarTitle());
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m33256i(C7686g c7686g, C11060v.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c7686g.m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c7686g, false), it, 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m33257j(C7686g c7686g, boolean z10) {
        Parcelable parcelableM34025z;
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) c7686g.m31756i();
        if (abstractC8352y0 instanceof InterfaceC8172a) {
            if (abstractC8352y0 instanceof AbstractC8352y0.Capture) {
                AbstractC8352y0.Capture capture = (AbstractC8352y0.Capture) abstractC8352y0;
                parcelableM34025z = capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : z10, (57343 & 8192) != 0 ? capture.flashState : null, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.CountdownToManualCapture) {
                AbstractC8352y0.CountdownToManualCapture countdownToManualCapture = (AbstractC8352y0.CountdownToManualCapture) abstractC8352y0;
                parcelableM34025z = countdownToManualCapture.m33966y((4092 & 1) != 0 ? countdownToManualCapture.countDown : 0, (4092 & 2) != 0 ? countdownToManualCapture.selfieError : null, (4092 & 4) != 0 ? countdownToManualCapture.cameraProperties : null, (4092 & 8) != 0 ? countdownToManualCapture.posesNeeded : null, (4092 & 16) != 0 ? countdownToManualCapture.startCaptureTimestamp : 0L, (4092 & 32) != 0 ? countdownToManualCapture.autoCaptureSupported : false, (4092 & 64) != 0 ? countdownToManualCapture.startSelfieTimestamp : 0L, (4092 & Barcode.FORMAT_ITF) != 0 ? countdownToManualCapture.backState : null, (4092 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToManualCapture.poseConfigs : null, (4092 & Barcode.FORMAT_UPC_A) != 0 ? countdownToManualCapture.cameraFacingMode : null, (4092 & Barcode.FORMAT_UPC_E) != 0 ? countdownToManualCapture.isFlashEnabled : z10, (4092 & Barcode.FORMAT_PDF417) != 0 ? countdownToManualCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.StartCapture) {
                AbstractC8352y0.StartCapture startCapture = (AbstractC8352y0.StartCapture) abstractC8352y0;
                parcelableM34025z = startCapture.m34005y((16242 & 1) != 0 ? startCapture.centered : false, (16242 & 2) != 0 ? startCapture.selfieError : null, (16242 & 4) != 0 ? startCapture.poseScore : 0.0f, (16242 & 8) != 0 ? startCapture.brightnessInfo : null, (16242 & 16) != 0 ? startCapture.posesNeeded : null, (16242 & 32) != 0 ? startCapture.selfies : null, (16242 & 64) != 0 ? startCapture.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture.isFlashEnabled : z10, (16242 & 16384) != 0 ? startCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.CountdownToCapture) {
                AbstractC8352y0.CountdownToCapture countdownToCapture = (AbstractC8352y0.CountdownToCapture) abstractC8352y0;
                parcelableM34025z = countdownToCapture.m33959y((32764 & 1) != 0 ? countdownToCapture.countDown : 0, (32764 & 2) != 0 ? countdownToCapture.selfieError : null, (32764 & 4) != 0 ? countdownToCapture.startCaptureTimestamp : 0L, (32764 & 8) != 0 ? countdownToCapture.cameraProperties : null, (32764 & 16) != 0 ? countdownToCapture.startSelfieTimestamp : 0L, (32764 & 32) != 0 ? countdownToCapture.poseScore : 0.0f, (32764 & 64) != 0 ? countdownToCapture.brightnessInfo : null, (32764 & Barcode.FORMAT_ITF) != 0 ? countdownToCapture.posesNeeded : null, (32764 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToCapture.selfies : null, (32764 & Barcode.FORMAT_UPC_A) != 0 ? countdownToCapture.backState : null, (32764 & Barcode.FORMAT_UPC_E) != 0 ? countdownToCapture.poseConfigs : null, (32764 & Barcode.FORMAT_PDF417) != 0 ? countdownToCapture.autoCaptureSupported : false, (32764 & Barcode.FORMAT_AZTEC) != 0 ? countdownToCapture.cameraFacingMode : null, (32764 & 8192) != 0 ? countdownToCapture.isFlashEnabled : z10, (32764 & 16384) != 0 ? countdownToCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.ShowPoseHint) {
                parcelableM34025z = AbstractC8352y0.ShowPoseHint.m33996z((AbstractC8352y0.ShowPoseHint) abstractC8352y0, null, null, false, null, 0L, null, null, null, z10, 255, null);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.StartCaptureFaceDetected) {
                AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected = (AbstractC8352y0.StartCaptureFaceDetected) abstractC8352y0;
                parcelableM34025z = startCaptureFaceDetected.m34013y((6143 & 1) != 0 ? startCaptureFaceDetected.startCaptureTimestamp : 0L, (6143 & 2) != 0 ? startCaptureFaceDetected.cameraProperties : null, (6143 & 4) != 0 ? startCaptureFaceDetected.startSelfieTimestamp : 0L, (6143 & 8) != 0 ? startCaptureFaceDetected.poseScore : 0.0f, (6143 & 16) != 0 ? startCaptureFaceDetected.brightnessInfo : null, (6143 & 32) != 0 ? startCaptureFaceDetected.posesNeeded : null, (6143 & 64) != 0 ? startCaptureFaceDetected.selfies : null, (6143 & Barcode.FORMAT_ITF) != 0 ? startCaptureFaceDetected.backState : null, (6143 & Barcode.FORMAT_QR_CODE) != 0 ? startCaptureFaceDetected.poseConfigs : null, (6143 & Barcode.FORMAT_UPC_A) != 0 ? startCaptureFaceDetected.autoCaptureSupported : false, (6143 & Barcode.FORMAT_UPC_E) != 0 ? startCaptureFaceDetected.cameraFacingMode : null, (6143 & Barcode.FORMAT_PDF417) != 0 ? startCaptureFaceDetected.isFlashEnabled : z10, (6143 & Barcode.FORMAT_AZTEC) != 0 ? startCaptureFaceDetected.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.WaitForWebRtcSetup) {
                parcelableM34025z = AbstractC8352y0.WaitForWebRtcSetup.m34033z((AbstractC8352y0.WaitForWebRtcSetup) abstractC8352y0, null, null, 0L, null, null, null, false, null, z10, 255, null);
            } else {
                if (!(abstractC8352y0 instanceof AbstractC8352y0.AcquireNextPose)) {
                    throw new C13944l();
                }
                parcelableM34025z = AbstractC8352y0.AcquireNextPose.m33933z((AbstractC8352y0.AcquireNextPose) abstractC8352y0, null, 0L, null, null, null, z10, null, null, false, 479, null);
            }
        } else {
            if (!(abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed)) {
                return Unit.f28062a;
            }
            parcelableM34025z = AbstractC8352y0.WaitForCameraFeed.m34025z((AbstractC8352y0.WaitForCameraFeed) abstractC8352y0, false, false, null, null, null, false, null, z10, 127, null);
        }
        c7686g.m31762p(parcelableM34025z);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final String m33258k(C8301q5.Input input, EnumC12881a enumC12881a) {
        int i10 = enumC12881a == null ? -1 : a.f30691a[enumC12881a.ordinal()];
        if (i10 == -1) {
            return null;
        }
        if (i10 == 1) {
            return input.getStrings().getSelfieHintLookLeftDescription();
        }
        if (i10 == 2) {
            return input.getStrings().getSelfieHintLookRightDescription();
        }
        if (i10 == 3) {
            return input.getStrings().getSelfieHintCenterFaceDescription();
        }
        if (i10 == 4) {
            return input.getStrings().getSelfieHintLookUpDescription();
        }
        if (i10 == 5) {
            return input.getStrings().getSelfieHintLookDownDescription();
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: l */
    public static final String m33259l(C8301q5.Input input, EnumC12881a enumC12881a) {
        int i10 = enumC12881a == null ? -1 : a.f30691a[enumC12881a.ordinal()];
        if (i10 == -1) {
            return null;
        }
        if (i10 == 1) {
            return input.getStrings().getSelfieHintLookLeft();
        }
        if (i10 == 2) {
            return input.getStrings().getSelfieHintLookRight();
        }
        if (i10 == 3) {
            return input.getStrings().getSelfieHintCenterFace();
        }
        if (i10 == 4) {
            return input.getStrings().getSelfieHintLookUp();
        }
        if (i10 == 5) {
            return input.getStrings().getSelfieHintLookDown();
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final C8301q5.d m33260m(@NotNull C8301q5.Input renderProps, @NotNull final AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a context, @Nullable EnumC12881a enumC12881a, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @NotNull C8301q5.d.c.b mode, @NotNull C8301q5.d.c.AssetOverrides assetOverrides, boolean z11, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull Function1<? super Throwable, Unit> onCameraError, @NotNull Function0<Unit> onPermissionChanged, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z12, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, float f10, @Nullable C12882b c12882b, @NotNull C11060v.b facingMode, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        String cameraLoadingTitle;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(assetOverrides, "assetOverrides");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onCameraError, "onCameraError");
        Intrinsics.checkNotNullParameter(onPermissionChanged, "onPermissionChanged");
        Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(facingMode, "facingMode");
        int i10 = a.f30692b[renderProps.getDesignVersion().ordinal()];
        if (i10 == 1) {
            return new C8301q5.d.c(str, str2, mode, renderProps.getStyles(), assetOverrides, z11, navigationState, onBack, onCancel, onCameraError, onPermissionChanged, videoCaptureMethod, interfaceC7375a, z12, cameraXControllerFactory, camera2ControllerFactory, z18, renderProps.getFlowWatermarkText(), renderProps.getStrings().getCapturePageNavBarTitle());
        }
        if (i10 != 2 && i10 != 3) {
            throw new C13944l();
        }
        if (!(mode instanceof C8301q5.d.c.b.g)) {
            cameraLoadingTitle = mode instanceof C8301q5.d.c.b.i ? renderProps.getStrings().getCameraLoadingTitle() : m33259l(renderProps, enumC12881a);
        } else if (renderProps.getDesignVersion() == EnumC8188c.K0000) {
            PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(renderProps.m33662z());
            EnumC12881a pose = poseInfo != null ? poseInfo.getPose() : null;
            int i11 = pose == null ? -1 : a.f30691a[pose.ordinal()];
            if (i11 == 1 || i11 == 2) {
                cameraLoadingTitle = m33259l(renderProps, enumC12881a);
            } else {
                cameraLoadingTitle = i11 != 3 ? renderProps.getStrings().getCameraLoadingTitle() : m33258k(renderProps, enumC12881a);
            }
        } else {
            cameraLoadingTitle = renderProps.getStrings().getCameraLoadingTitle();
        }
        String strM33258k = m33258k(renderProps, enumC12881a);
        String autoCaptureOn = z10 ? renderProps.getStrings().getAutoCaptureOn() : null;
        String captureSuccess = renderProps.getStrings().getCaptureSuccess();
        String disclaimer = renderProps.getStrings().getDisclaimer();
        String selfieHintVerifying = renderProps.getStrings().getSelfieHintVerifying();
        return new C8301q5.d.a(str, cameraLoadingTitle, strM33258k, autoCaptureOn, captureSuccess, disclaimer, str3, renderProps.getStrings().getSelfieHintAutoCaptureTimeout(), selfieHintVerifying, z10, m33266s(mode), renderProps.getStyles(), z11, navigationState, onBack, onCancel, onCameraError, onPermissionChanged, videoCaptureMethod, interfaceC7375a, z12, cameraXControllerFactory, camera2ControllerFactory, new Function1() { // from class: mq.c1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33262o(context, (C11060v.b) obj);
            }
        }, f10, c12882b, facingMode, z13, z14, z16, z15, new Function1() { // from class: mq.d1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33264q(context, ((Boolean) obj).booleanValue());
            }
        }, enumC12881a, z17, z18, z19, renderProps.getDesignVersion(), renderProps.getFlowWatermarkText(), renderProps.getStrings().getCapturePageNavBarTitle());
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m33262o(AbstractC7629k.a aVar, final C11060v.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.h1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33263p(it, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m33263p(C11060v.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(new AbstractC8352y0.RestartCamera(false, false, C8251j6.m33285k(action, false), bVar, 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m33264q(AbstractC7629k.a aVar, final boolean z10) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.e1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8238i1.m33265r(z10, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m33265r(boolean z10, AbstractC7636r.c action) {
        Parcelable parcelableM34025z;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) action.m31587c();
        if (abstractC8352y0 instanceof InterfaceC8172a) {
            if (abstractC8352y0 instanceof AbstractC8352y0.Capture) {
                AbstractC8352y0.Capture capture = (AbstractC8352y0.Capture) abstractC8352y0;
                parcelableM34025z = capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : z10, (57343 & 8192) != 0 ? capture.flashState : null, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.CountdownToManualCapture) {
                AbstractC8352y0.CountdownToManualCapture countdownToManualCapture = (AbstractC8352y0.CountdownToManualCapture) abstractC8352y0;
                parcelableM34025z = countdownToManualCapture.m33966y((4092 & 1) != 0 ? countdownToManualCapture.countDown : 0, (4092 & 2) != 0 ? countdownToManualCapture.selfieError : null, (4092 & 4) != 0 ? countdownToManualCapture.cameraProperties : null, (4092 & 8) != 0 ? countdownToManualCapture.posesNeeded : null, (4092 & 16) != 0 ? countdownToManualCapture.startCaptureTimestamp : 0L, (4092 & 32) != 0 ? countdownToManualCapture.autoCaptureSupported : false, (4092 & 64) != 0 ? countdownToManualCapture.startSelfieTimestamp : 0L, (4092 & Barcode.FORMAT_ITF) != 0 ? countdownToManualCapture.backState : null, (4092 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToManualCapture.poseConfigs : null, (4092 & Barcode.FORMAT_UPC_A) != 0 ? countdownToManualCapture.cameraFacingMode : null, (4092 & Barcode.FORMAT_UPC_E) != 0 ? countdownToManualCapture.isFlashEnabled : z10, (4092 & Barcode.FORMAT_PDF417) != 0 ? countdownToManualCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.StartCapture) {
                AbstractC8352y0.StartCapture startCapture = (AbstractC8352y0.StartCapture) abstractC8352y0;
                parcelableM34025z = startCapture.m34005y((16242 & 1) != 0 ? startCapture.centered : false, (16242 & 2) != 0 ? startCapture.selfieError : null, (16242 & 4) != 0 ? startCapture.poseScore : 0.0f, (16242 & 8) != 0 ? startCapture.brightnessInfo : null, (16242 & 16) != 0 ? startCapture.posesNeeded : null, (16242 & 32) != 0 ? startCapture.selfies : null, (16242 & 64) != 0 ? startCapture.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture.isFlashEnabled : z10, (16242 & 16384) != 0 ? startCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.CountdownToCapture) {
                AbstractC8352y0.CountdownToCapture countdownToCapture = (AbstractC8352y0.CountdownToCapture) abstractC8352y0;
                parcelableM34025z = countdownToCapture.m33959y((32764 & 1) != 0 ? countdownToCapture.countDown : 0, (32764 & 2) != 0 ? countdownToCapture.selfieError : null, (32764 & 4) != 0 ? countdownToCapture.startCaptureTimestamp : 0L, (32764 & 8) != 0 ? countdownToCapture.cameraProperties : null, (32764 & 16) != 0 ? countdownToCapture.startSelfieTimestamp : 0L, (32764 & 32) != 0 ? countdownToCapture.poseScore : 0.0f, (32764 & 64) != 0 ? countdownToCapture.brightnessInfo : null, (32764 & Barcode.FORMAT_ITF) != 0 ? countdownToCapture.posesNeeded : null, (32764 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToCapture.selfies : null, (32764 & Barcode.FORMAT_UPC_A) != 0 ? countdownToCapture.backState : null, (32764 & Barcode.FORMAT_UPC_E) != 0 ? countdownToCapture.poseConfigs : null, (32764 & Barcode.FORMAT_PDF417) != 0 ? countdownToCapture.autoCaptureSupported : false, (32764 & Barcode.FORMAT_AZTEC) != 0 ? countdownToCapture.cameraFacingMode : null, (32764 & 8192) != 0 ? countdownToCapture.isFlashEnabled : z10, (32764 & 16384) != 0 ? countdownToCapture.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.ShowPoseHint) {
                parcelableM34025z = AbstractC8352y0.ShowPoseHint.m33996z((AbstractC8352y0.ShowPoseHint) abstractC8352y0, null, null, false, null, 0L, null, null, null, z10, 255, null);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.StartCaptureFaceDetected) {
                AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected = (AbstractC8352y0.StartCaptureFaceDetected) abstractC8352y0;
                parcelableM34025z = startCaptureFaceDetected.m34013y((6143 & 1) != 0 ? startCaptureFaceDetected.startCaptureTimestamp : 0L, (6143 & 2) != 0 ? startCaptureFaceDetected.cameraProperties : null, (6143 & 4) != 0 ? startCaptureFaceDetected.startSelfieTimestamp : 0L, (6143 & 8) != 0 ? startCaptureFaceDetected.poseScore : 0.0f, (6143 & 16) != 0 ? startCaptureFaceDetected.brightnessInfo : null, (6143 & 32) != 0 ? startCaptureFaceDetected.posesNeeded : null, (6143 & 64) != 0 ? startCaptureFaceDetected.selfies : null, (6143 & Barcode.FORMAT_ITF) != 0 ? startCaptureFaceDetected.backState : null, (6143 & Barcode.FORMAT_QR_CODE) != 0 ? startCaptureFaceDetected.poseConfigs : null, (6143 & Barcode.FORMAT_UPC_A) != 0 ? startCaptureFaceDetected.autoCaptureSupported : false, (6143 & Barcode.FORMAT_UPC_E) != 0 ? startCaptureFaceDetected.cameraFacingMode : null, (6143 & Barcode.FORMAT_PDF417) != 0 ? startCaptureFaceDetected.isFlashEnabled : z10, (6143 & Barcode.FORMAT_AZTEC) != 0 ? startCaptureFaceDetected.isDimLightConditions : false);
            } else if (abstractC8352y0 instanceof AbstractC8352y0.WaitForWebRtcSetup) {
                parcelableM34025z = AbstractC8352y0.WaitForWebRtcSetup.m34033z((AbstractC8352y0.WaitForWebRtcSetup) abstractC8352y0, null, null, 0L, null, null, null, false, null, z10, 255, null);
            } else {
                if (!(abstractC8352y0 instanceof AbstractC8352y0.AcquireNextPose)) {
                    throw new C13944l();
                }
                parcelableM34025z = AbstractC8352y0.AcquireNextPose.m33933z((AbstractC8352y0.AcquireNextPose) abstractC8352y0, null, 0L, null, null, null, z10, null, null, false, 479, null);
            }
        } else {
            if (!(abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed)) {
                return Unit.f28062a;
            }
            parcelableM34025z = AbstractC8352y0.WaitForCameraFeed.m34025z((AbstractC8352y0.WaitForCameraFeed) abstractC8352y0, false, false, null, null, null, false, null, z10, 127, null);
        }
        action.m31589e(parcelableM34025z);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final C8301q5.d.a.AbstractC14154a m33266s(C8301q5.d.c.b bVar) {
        if (bVar instanceof C8301q5.d.c.b.a) {
            C8301q5.d.c.b.a aVar = (C8301q5.d.c.b.a) bVar;
            return new C8301q5.d.a.AbstractC14154a.b(C8251j6.m33271E(aVar.getOverlay()), aVar.getIsCapturing());
        }
        if (bVar instanceof C8301q5.d.c.b.C14157b) {
            C8301q5.d.c.b.C14157b c14157b = (C8301q5.d.c.b.C14157b) bVar;
            return new C8301q5.d.a.AbstractC14154a.c(C8251j6.m33271E(c14157b.getOverlay()), c14157b.getCountDown());
        }
        if (bVar instanceof C8301q5.d.c.b.C14158c) {
            C8301q5.d.c.b.C14158c c14158c = (C8301q5.d.c.b.C14158c) bVar;
            return new C8301q5.d.a.AbstractC14154a.C14156d(C8251j6.m33271E(c14158c.getOverlay()), c14158c.m33811b(), c14158c.m33812c(), c14158c.getStartFinalize());
        }
        if (bVar instanceof C8301q5.d.c.b.C14159d) {
            C8301q5.d.c.b.C14159d c14159d = (C8301q5.d.c.b.C14159d) bVar;
            return new C8301q5.d.a.AbstractC14154a.e(C8251j6.m33271E(c14159d.getOverlay()), c14159d.m33817d(), c14159d.m33816c(), c14159d.getForceCapture(), c14159d.getIsCapturing());
        }
        if (bVar instanceof C8301q5.d.c.b.e) {
            C8301q5.d.c.b.e eVar = (C8301q5.d.c.b.e) bVar;
            return new C8301q5.d.a.AbstractC14154a.f(C8251j6.m33271E(eVar.getOverlay()), eVar.m33820b());
        }
        if (bVar instanceof C8301q5.d.c.b.f) {
            C8301q5.d.c.b.f fVar = (C8301q5.d.c.b.f) bVar;
            return new C8301q5.d.a.AbstractC14154a.g(C8251j6.m33271E(fVar.getOverlay()), fVar.m33822b());
        }
        if (bVar instanceof C8301q5.d.c.b.g) {
            C8301q5.d.c.b.g gVar = (C8301q5.d.c.b.g) bVar;
            return new C8301q5.d.a.AbstractC14154a.h(C8251j6.m33271E(gVar.getOverlay()), gVar.getRecordLocalVideo(), gVar.getMaxRecordingLengthMs(), gVar.m33826d(), gVar.m33825c());
        }
        if (bVar instanceof C8301q5.d.c.b.h) {
            C8301q5.d.c.b.h hVar = (C8301q5.d.c.b.h) bVar;
            return new C8301q5.d.a.AbstractC14154a.i(C8251j6.m33271E(hVar.getOverlay()), hVar.m33830c(), hVar.getImageCaptured());
        }
        if (!(bVar instanceof C8301q5.d.c.b.i)) {
            throw new C13944l();
        }
        C8301q5.d.c.b.i iVar = (C8301q5.d.c.b.i) bVar;
        return new C8301q5.d.a.AbstractC14154a.j(C8251j6.m33271E(iVar.getOverlay()), iVar.getMaxRecordingLengthMs());
    }
}

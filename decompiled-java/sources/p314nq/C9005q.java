package p314nq;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import as.C0934d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import kr.C7355g;
import mq.C8337w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p226jq.C6907d;
import p226jq.C6910g;
import p227jr.C6913a;
import p345oq.C9758c;
import p568xn.C12882b;
import p571xq.C12928g;
import p571xq.C12934j;
import p572xr.C12960c;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p634zt.C13947o;
import p634zt.C13952t;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: nq.q */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJÿ\u0002\u0010K\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010B\u001a\u0004\u0018\u00010\t2\b\u0010D\u001a\u0004\u0018\u00010C2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0E2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0E2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0E2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0E2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010EH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\rH\u0016¢\u0006\u0004\bM\u0010\u001eJ\u000f\u0010N\u001a\u00020\rH\u0016¢\u0006\u0004\bN\u0010\u001eJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010O\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010S\u001a\u00020\r2\u0006\u0010D\u001a\u00020C2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020\u000bH\u0016¢\u0006\u0004\bV\u0010WJ1\u0010[\u001a\u00020\r2\b\u0010X\u001a\u0004\u0018\u00010\t2\b\u0010Y\u001a\u0004\u0018\u00010\t2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\u00020\r2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\r2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\b_\u0010^J\u001d\u0010`\u001a\u00020\r2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\b`\u0010^J\u001d\u0010a\u001a\u00020\r2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\ba\u0010^J\u001d\u0010b\u001a\u00020\r2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\r0EH\u0016¢\u0006\u0004\bb\u0010^R\u0014\u0010d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010jR\u0014\u0010n\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010mR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010\u0019R\u0016\u0010p\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010\u0019R\u0016\u0010q\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\u0019R\u0016\u0010r\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\u0019R\u0016\u0010s\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010\u0019R\u0016\u0010u\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010\u0019R\u0016\u0010w\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010\u0019R\u0016\u0010x\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\u0019R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010\u0019R\u0014\u0010|\u001a\u00020y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020}8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010~R\u0017\u0010\u0082\u0001\u001a\u00030\u0080\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bv\u0010\u0081\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001¨\u0006\u0085\u0001"}, m29992d2 = {"Lnq/q;", "Lnq/r0;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", BuildConfig.FLAVOR, Text.type, BuildConfig.FLAVOR, "hideVisibility", BuildConfig.FLAVOR, "c0", "(Landroid/widget/TextView;Ljava/lang/String;I)V", BuildConfig.FLAVOR, "finalizingCoverVisible", "T", "(Z)V", "hintMessage", "hintDescription", "e0", "(Ljava/lang/String;Ljava/lang/String;)V", "messageTitle", "Z", "(Ljava/lang/String;)V", "messageBody", "W", "a", "()V", "Ljr/a;", "systemUiController", "titleText", "autoCaptureText", "realTimeHintText", "captureSuccessText", "disclaimerText", "hintAutoCaptureTimeoutText", "hintVerifyingText", "isAutoCaptureOn", "isFlashEnabled", "mirrorPreview", "isInitializing", "showCameraCover", "isFinalizing", "nextCameraContentDescription", "isNextCameraButtonVisible", "isNextCameraButtonEnabled", "isToggleFlashButtonVisible", "isToggleFlashButtonEnabled", "isCaptureButtonVisible", "isCaptureButtonEnabled", "isCountingDown", "isCapturing", "Lir/a;", "navigationState", "navBarTitle", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "navBarTitleStyle", "Lcom/withpersona/sdk2/inquiry/selfie/view/SelfieOverlayView$e;", "overlayState", BuildConfig.FLAVOR, "poseScore", "Lxn/b;", "brightnessInfo", "watermarkText", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lkotlin/Function0;", "onNextCameraClick", "onToggleFlashClick", "onBackClick", "onCancelClick", "onCaptureClick", "e", "(Ljr/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZLjava/lang/String;ZZZZZZZZLir/a;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;Lcom/withpersona/sdk2/inquiry/selfie/view/SelfieOverlayView$e;FLxn/b;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "c", "m", "strictSelfie", "Lnq/s0;", "o", "(Z)Lnq/s0;", "i", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Ljr/a;)V", "countdownNumber", "f", "(I)V", "nextHintMessage", "nextHintDescription", "onComplete", "d", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "l", "(Lkotlin/jvm/functions/Function0;)V", "g", "p", "n", "h", "I", "confirmHapticFeedbackConst", "Loq/c;", "b", "Loq/c;", "binding", "Ldv/c0;", "Ldv/c0;", "realTimeHintFlow", "Landroidx/lifecycle/m;", "Landroidx/lifecycle/m;", "lifecycleScope", "isPlayingSuccessAnimation", "isCameraCoverAnimatingOut", "isHintTitleAnimatingOut", "isHintTitleAnimatingIn", "isHintBodyAnimatingOut", "j", "isHintBodyAnimatingIn", "k", "isFinalizingCoverAnimatingIn", "isFinalizingCoverAnimatingOut", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "root", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "()Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "camera2PreviewView", "Landroidx/camera/view/PreviewView;", "()Landroidx/camera/view/PreviewView;", "cameraXPreviewView", "M", "pointOfInterestView", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9005q implements InterfaceC9008r0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int confirmHapticFeedbackConst;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9758c binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<String> realTimeHintFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC0704m lifecycleScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isPlayingSuccessAnimation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isCameraCoverAnimatingOut;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isHintTitleAnimatingOut;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isHintTitleAnimatingIn;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isHintBodyAnimatingOut;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isHintBodyAnimatingIn;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isFinalizingCoverAnimatingIn;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isFinalizingCoverAnimatingOut;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean isFlashEnabled;

    /* JADX INFO: renamed from: nq.q$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController$onViewCreated$3", m26366f = "BasicSelfieCaptureViewController.kt", m26367l = {105}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34397t;

        /* JADX INFO: renamed from: nq.q$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14197a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C9005q f34399a;

            public C14197a(C9005q c9005q) {
                this.f34399a = c9005q;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C9005q c9005q = this.f34399a;
                TextView realTimeHint = c9005q.binding.f36667v;
                Intrinsics.checkNotNullExpressionValue(realTimeHint, "realTimeHint");
                C9005q.m36851d0(c9005q, realTimeHint, str, 0, 2, null);
                return Unit.f28062a;
            }
        }

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C9005q.this.new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34397t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM20011l = C3924j.m20011l(C9005q.this.realTimeHintFlow, 300L);
                C14197a c14197a = new C14197a(C9005q.this);
                this.f34397t = 1;
                if (interfaceC3920hM20011l.collect(c14197a, this) == objM24843e) {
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

    public C9005q(@NotNull Context context, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.confirmHapticFeedbackConst = Build.VERSION.SDK_INT >= 30 ? 16 : 3;
        C9758c c9758cM39100c = C9758c.m39100c(LayoutInflater.from(context), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(c9758cM39100c, "inflate(...)");
        this.binding = c9758cM39100c;
        this.realTimeHintFlow = C3941r0.m20075a(null);
        Context context2 = c9758cM39100c.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.lifecycleScope = C0718t.m3722a(C12928g.m49504i(context2));
    }

    /* JADX INFO: renamed from: I */
    public static final void m36835I(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: J */
    public static final void m36836J(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: K */
    public static final void m36837K(C9005q c9005q, C9758c c9758c) {
        c9005q.isCameraCoverAnimatingOut = false;
        c9758c.f36652g.setVisibility(8);
    }

    /* JADX INFO: renamed from: L */
    public static final void m36838L(C9758c c9758c, Function0 function0, View view) {
        c9758c.f36650e.setEnabled(false);
        function0.invoke();
    }

    /* JADX INFO: renamed from: N */
    public static final Unit m36839N(C9005q c9005q, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Space topSpace = c9005q.binding.f36644F;
        Intrinsics.checkNotNullExpressionValue(topSpace, "topSpace");
        ViewGroup.LayoutParams layoutParams = topSpace.getLayoutParams();
        if (layoutParams == null) {
            throw new C13952t("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insetsIgnoringVisibility.top;
        topSpace.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O */
    public static final Unit m36840O(C9005q c9005q, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Space bottomSpace = c9005q.binding.f36649d;
        Intrinsics.checkNotNullExpressionValue(bottomSpace, "bottomSpace");
        ViewGroup.LayoutParams layoutParams = bottomSpace.getLayoutParams();
        if (layoutParams == null) {
            throw new C13952t("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insetsIgnoringVisibility.bottom;
        bottomSpace.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m36841P(C9758c c9758c) {
        c9758c.f36671z.setIntensity(0.0f);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m36842Q(C9005q c9005q, String str, String str2, Function0 function0) {
        c9005q.isPlayingSuccessAnimation = false;
        c9005q.m36872e0(str, str2);
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m36843R() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m36844S() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final void m36845U(C9005q c9005q) {
        c9005q.isFinalizingCoverAnimatingIn = false;
    }

    /* JADX INFO: renamed from: V */
    public static final void m36846V(C9005q c9005q, FrameLayout frameLayout) {
        c9005q.isFinalizingCoverAnimatingOut = false;
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: X */
    public static final void m36847X(C9005q c9005q) {
        c9005q.isHintBodyAnimatingOut = false;
    }

    /* JADX INFO: renamed from: Y */
    public static final void m36848Y(C9005q c9005q) {
        c9005q.isHintBodyAnimatingIn = false;
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m36849a0(C9005q c9005q) {
        c9005q.isHintTitleAnimatingOut = false;
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m36850b0(C9005q c9005q) {
        c9005q.isHintTitleAnimatingIn = false;
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ void m36851d0(C9005q c9005q, TextView textView, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8;
        }
        c9005q.m36869c0(textView, str, i10);
    }

    @Override // p314nq.InterfaceC9008r0
    @NotNull
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public PreviewView mo36867b() {
        PreviewView previewviewSelfieCamera = this.binding.f36665t;
        Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
        return previewviewSelfieCamera;
    }

    /* JADX INFO: renamed from: T */
    public final void m36863T(boolean finalizingCoverVisible) {
        final FrameLayout finalizingCover = this.binding.f36657l;
        Intrinsics.checkNotNullExpressionValue(finalizingCover, "finalizingCover");
        if (!finalizingCoverVisible) {
            if (finalizingCover.getVisibility() == 8 || this.isFinalizingCoverAnimatingOut) {
                return;
            }
            this.isFinalizingCoverAnimatingIn = false;
            this.isFinalizingCoverAnimatingOut = true;
            finalizingCover.animate().cancel();
            finalizingCover.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: nq.e
                @Override // java.lang.Runnable
                public final void run() {
                    C9005q.m36846V(this.f34285a, finalizingCover);
                }
            });
            return;
        }
        if (finalizingCover.getVisibility() == 0 || this.isFinalizingCoverAnimatingIn) {
            return;
        }
        this.isFinalizingCoverAnimatingIn = true;
        this.isFinalizingCoverAnimatingOut = false;
        finalizingCover.setVisibility(0);
        finalizingCover.setAlpha(0.0f);
        finalizingCover.animate().cancel();
        finalizingCover.animate().alpha(1.0f).withEndAction(new Runnable() { // from class: nq.d
            @Override // java.lang.Runnable
            public final void run() {
                C9005q.m36845U(this.f34282a);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public final void m36864W(String messageBody) {
        C9758c c9758c = this.binding;
        if (messageBody == null || StringsKt.m30512p0(messageBody)) {
            if (c9758c.f36658m.getAlpha() == 0.0f || this.isHintBodyAnimatingOut) {
                return;
            }
            this.isHintBodyAnimatingIn = false;
            this.isHintBodyAnimatingOut = true;
            c9758c.f36658m.animate().cancel();
            c9758c.f36658m.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: nq.b
                @Override // java.lang.Runnable
                public final void run() {
                    C9005q.m36847X(this.f34278a);
                }
            });
            return;
        }
        c9758c.f36658m.setText(messageBody);
        if (c9758c.f36658m.getAlpha() == 1.0f || this.isHintBodyAnimatingIn) {
            return;
        }
        this.isHintBodyAnimatingIn = true;
        this.isHintBodyAnimatingOut = false;
        c9758c.f36658m.animate().cancel();
        c9758c.f36658m.animate().alpha(1.0f).withEndAction(new Runnable() { // from class: nq.c
            @Override // java.lang.Runnable
            public final void run() {
                C9005q.m36848Y(this.f34280a);
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public final void m36865Z(String messageTitle) {
        C9758c c9758c = this.binding;
        if (messageTitle == null || StringsKt.m30512p0(messageTitle)) {
            if (c9758c.f36659n.getAlpha() == 0.0f || this.isHintTitleAnimatingOut) {
                return;
            }
            this.isHintTitleAnimatingIn = false;
            this.isHintTitleAnimatingOut = true;
            c9758c.f36659n.animate().cancel();
            c9758c.f36659n.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: nq.f
                @Override // java.lang.Runnable
                public final void run() {
                    C9005q.m36849a0(this.f34289a);
                }
            });
            return;
        }
        c9758c.f36659n.setText(messageTitle);
        if (c9758c.f36659n.getAlpha() == 1.0f || this.isHintTitleAnimatingIn) {
            return;
        }
        this.isHintTitleAnimatingIn = true;
        this.isHintTitleAnimatingOut = false;
        c9758c.f36659n.animate().cancel();
        c9758c.f36659n.animate().alpha(1.0f).withEndAction(new Runnable() { // from class: nq.g
            @Override // java.lang.Runnable
            public final void run() {
                C9005q.m36850b0(this.f34291a);
            }
        });
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: a */
    public void mo36866a() {
        Space topSpace = this.binding.f36644F;
        Intrinsics.checkNotNullExpressionValue(topSpace, "topSpace");
        C7355g.m30814g(topSpace, new Function1() { // from class: nq.k
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9005q.m36839N(this.f34300a, (WindowInsetsCompat) obj);
            }
        });
        Space bottomSpace = this.binding.f36649d;
        Intrinsics.checkNotNullExpressionValue(bottomSpace, "bottomSpace");
        C7355g.m30814g(bottomSpace, new Function1() { // from class: nq.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9005q.m36840O(this.f34364a, (WindowInsetsCompat) obj);
            }
        });
        C0997k.m5804d(this.lifecycleScope, null, null, new a(null), 3, null);
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: c */
    public void mo36868c() {
        this.binding.f36670y.setVisibility(0);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m36869c0(TextView textView, String str, int i10) {
        if (str == null || StringsKt.m30512p0(str)) {
            textView.setVisibility(i10);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: d */
    public void mo36870d(@Nullable final String nextHintMessage, @Nullable final String nextHintDescription, @NotNull final Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        final C9758c c9758c = this.binding;
        ConstraintLayout constraintLayoutM39101b = c9758c.getRoot();
        constraintLayoutM39101b.setHapticFeedbackEnabled(true);
        constraintLayoutM39101b.performHapticFeedback(this.confirmHapticFeedbackConst, 2);
        c9758c.f36671z.setIntensity(1.0f);
        this.isPlayingSuccessAnimation = true;
        View cover = c9758c.f36655j;
        Intrinsics.checkNotNullExpressionValue(cover, "cover");
        C9013v.m36896g(cover, new Function0() { // from class: nq.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9005q.m36841P(c9758c);
            }
        }, new Function0() { // from class: nq.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9005q.m36842Q(this.f34293a, nextHintMessage, nextHintDescription, onComplete);
            }
        });
        TextView captureSuccess = c9758c.f36653h;
        Intrinsics.checkNotNullExpressionValue(captureSuccess, "captureSuccess");
        C9013v.m36896g(captureSuccess, new Function0() { // from class: nq.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9005q.m36843R();
            }
        }, new Function0() { // from class: nq.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9005q.m36844S();
            }
        });
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: e */
    public void mo36871e(@Nullable C6913a systemUiController, @Nullable String titleText, @Nullable String autoCaptureText, @Nullable String realTimeHintText, @Nullable String hintMessage, @Nullable String hintDescription, @Nullable String captureSuccessText, @Nullable String disclaimerText, @Nullable String hintAutoCaptureTimeoutText, @Nullable String hintVerifyingText, boolean isAutoCaptureOn, boolean isFlashEnabled, boolean mirrorPreview, boolean isInitializing, boolean showCameraCover, boolean isFinalizing, @Nullable String nextCameraContentDescription, boolean isNextCameraButtonVisible, boolean isNextCameraButtonEnabled, boolean isToggleFlashButtonVisible, boolean isToggleFlashButtonEnabled, boolean isCaptureButtonVisible, boolean isCaptureButtonEnabled, boolean isCountingDown, boolean isCapturing, @NotNull C6663a navigationState, @Nullable String navBarTitle, @Nullable TextBasedComponentStyle navBarTitleStyle, @NotNull SelfieOverlayView.EnumC3352e overlayState, float poseScore, @Nullable C12882b brightnessInfo, @Nullable String watermarkText, @Nullable StepStyles.SelfieStepStyle styles, @NotNull final Function0<Unit> onNextCameraClick, @NotNull final Function0<Unit> onToggleFlashClick, @NotNull Function0<Unit> onBackClick, @NotNull Function0<Unit> onCancelClick, @Nullable final Function0<Unit> onCaptureClick) {
        int i10;
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(overlayState, "overlayState");
        Intrinsics.checkNotNullParameter(onNextCameraClick, "onNextCameraClick");
        Intrinsics.checkNotNullParameter(onToggleFlashClick, "onToggleFlashClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        final C9758c c9758c = this.binding;
        TextView title = c9758c.f36641C;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        m36851d0(this, title, titleText, 0, 2, null);
        TextView autoCaptureDisclaimer = c9758c.f36647b;
        Intrinsics.checkNotNullExpressionValue(autoCaptureDisclaimer, "autoCaptureDisclaimer");
        m36869c0(autoCaptureDisclaimer, autoCaptureText, 4);
        TextView selfieCaptureDisclaimer = c9758c.f36669x;
        Intrinsics.checkNotNullExpressionValue(selfieCaptureDisclaimer, "selfieCaptureDisclaimer");
        m36851d0(this, selfieCaptureDisclaimer, disclaimerText, 0, 2, null);
        this.realTimeHintFlow.setValue(realTimeHintText);
        m36872e0(hintMessage, hintDescription);
        if (isAutoCaptureOn) {
            c9758c.f36647b.setCompoundDrawablesRelativeWithIntrinsicBounds(C8337w.f31343b, 0, 0, 0);
            c9758c.f36648c.setVisibility(0);
        } else {
            c9758c.f36647b.setCompoundDrawablesRelativeWithIntrinsicBounds(C8337w.f31342a, 0, 0, 0);
            c9758c.f36648c.setVisibility(8);
        }
        if (captureSuccessText == null || StringsKt.m30512p0(captureSuccessText)) {
            c9758c.f36653h.setCompoundDrawablePadding(0);
            c9758c.f36653h.setText((CharSequence) null);
        } else {
            c9758c.f36653h.setCompoundDrawablePadding((int) C12934j.m49514a(16.0d));
            c9758c.f36653h.setText(captureSuccessText);
        }
        if (this.isFlashEnabled != isFlashEnabled || c9758c.f36643E.getContentDescription() == null) {
            this.isFlashEnabled = isFlashEnabled;
            if (isFlashEnabled) {
                c9758c.f36643E.setImageResource(C6907d.f27214b);
                c9758c.f36643E.setContentDescription(c9758c.getRoot().getContext().getString(C6910g.f27253X));
            } else {
                c9758c.f36643E.setImageResource(C6907d.f27213a);
                c9758c.f36643E.setContentDescription(c9758c.getRoot().getContext().getString(C6910g.f27254Y));
            }
        }
        if (nextCameraContentDescription != null) {
            c9758c.f36662q.setContentDescription(nextCameraContentDescription);
        }
        c9758c.f36662q.setOnClickListener(new View.OnClickListener() { // from class: nq.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C9005q.m36835I(onNextCameraClick, view);
            }
        });
        c9758c.f36643E.setOnClickListener(new View.OnClickListener() { // from class: nq.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C9005q.m36836J(onToggleFlashClick, view);
            }
        });
        c9758c.f36671z.setIsPreviewMirrored(mirrorPreview);
        c9758c.f36671z.setCameraStreamBrightnessInfo(brightnessInfo);
        if (!this.isPlayingSuccessAnimation) {
            c9758c.f36671z.setIntensity(poseScore);
        }
        SelfieOverlayView.m17670E(c9758c.f36671z, overlayState, false, 2, null);
        if (isInitializing) {
            c9758c.f36660o.setVisibility(0);
        } else {
            c9758c.f36660o.setVisibility(8);
        }
        Pi2NavigationBar navigationBar = c9758c.f36661p;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout constraintLayoutM39101b = c9758c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39101b, "getRoot(...)");
        C12960c.m49565e(navigationState, onBackClick, onCancelClick, null, navigationBar, constraintLayoutM39101b, styles != null ? C11100h.m43719h(styles) : null, navBarTitle, navBarTitleStyle, 8, null);
        if (showCameraCover) {
            c9758c.f36652g.setVisibility(0);
            c9758c.f36652g.setAlpha(1.0f);
        } else if (!this.isCameraCoverAnimatingOut) {
            this.isCameraCoverAnimatingOut = true;
            c9758c.f36652g.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: nq.o
                @Override // java.lang.Runnable
                public final void run() {
                    C9005q.m36837K(this.f34374a, c9758c);
                }
            });
        }
        m36863T(isFinalizing);
        if (isNextCameraButtonVisible) {
            i10 = 0;
            c9758c.f36662q.setVisibility(0);
        } else {
            i10 = 0;
            c9758c.f36662q.setVisibility(4);
        }
        if (isToggleFlashButtonVisible) {
            c9758c.f36643E.setVisibility(i10);
        } else {
            c9758c.f36643E.setVisibility(4);
        }
        if (isCaptureButtonVisible) {
            c9758c.f36650e.setVisibility(i10);
        } else {
            c9758c.f36650e.setVisibility(4);
        }
        c9758c.f36662q.setEnabled(isNextCameraButtonEnabled);
        c9758c.f36643E.setEnabled(isToggleFlashButtonEnabled);
        c9758c.f36650e.setEnabled(isCaptureButtonEnabled);
        if (onCaptureClick != null) {
            c9758c.f36650e.setOnClickListener(new View.OnClickListener() { // from class: nq.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C9005q.m36838L(c9758c, onCaptureClick, view);
                }
            });
        }
        if (watermarkText == null || StringsKt.m30512p0(watermarkText)) {
            c9758c.f36645G.setVisibility(8);
        } else {
            c9758c.f36645G.setText(watermarkText);
            c9758c.f36645G.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m36872e0(String hintMessage, String hintDescription) {
        if (this.isPlayingSuccessAnimation) {
            m36865Z(null);
            m36864W(null);
        } else {
            m36865Z(hintMessage);
            m36864W(hintDescription);
        }
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: f */
    public void mo36873f(int countdownNumber) {
        C9758c c9758c = this.binding;
        if (Intrinsics.m30301c(c9758c.f36654i.getTag(), Integer.valueOf(countdownNumber))) {
            return;
        }
        TextView countdown = c9758c.f36654i;
        Intrinsics.checkNotNullExpressionValue(countdown, "countdown");
        C9013v.m36894e(countdown);
        c9758c.f36654i.setText(String.valueOf(countdownNumber));
        c9758c.f36654i.setTag(Integer.valueOf(countdownNumber));
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: g */
    public void mo36874g(@NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        onComplete.invoke();
    }

    @Override // p314nq.InterfaceC9008r0
    @NotNull
    public View getRoot() {
        ConstraintLayout constraintLayoutM39101b = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39101b, "getRoot(...)");
        return constraintLayoutM39101b;
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: h */
    public void mo36875h(@NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        onComplete.invoke();
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: i */
    public void mo36876i(@NotNull StepStyles.SelfieStepStyle styles, @Nullable C6913a systemUiController) {
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        StyleElements.SimpleElementColor base3;
        StyleElements.SimpleElementColorValue base4;
        Integer value;
        Intrinsics.checkNotNullParameter(styles, "styles");
        C9758c c9758c = this.binding;
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView hintMessageTitle = c9758c.f36659n;
            Intrinsics.checkNotNullExpressionValue(hintMessageTitle, "hintMessageTitle");
            C13381h0.m51042k(hintMessageTitle, titleStyleValue, C7221p0.m30227c(EnumC13375e0.Margin));
        }
        TextBasedComponentStyle textStyleValue = styles.getTextStyleValue();
        if (textStyleValue != null) {
            TextView hintMessageBody = c9758c.f36658m;
            Intrinsics.checkNotNullExpressionValue(hintMessageBody, "hintMessageBody");
            C13381h0.m51042k(hintMessageBody, textStyleValue, C7221p0.m30227c(EnumC13375e0.Margin));
            Integer textColorValue = textStyleValue.getTextColorValue();
            if (textColorValue != null) {
                int iIntValue = textColorValue.intValue();
                c9758c.f36643E.setImageTintList(ColorStateList.valueOf(iIntValue));
                c9758c.f36662q.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
        }
        TextBasedComponentStyle selfieSmallText = styles.getSelfieSmallText();
        if (selfieSmallText != null) {
            TextView autoCaptureDisclaimer = c9758c.f36647b;
            Intrinsics.checkNotNullExpressionValue(autoCaptureDisclaimer, "autoCaptureDisclaimer");
            C13381h0.m51042k(autoCaptureDisclaimer, selfieSmallText, C7221p0.m30227c(EnumC13375e0.Margin));
            AttributeStyles.TextBasedTextColorStyle textColor = selfieSmallText.getTextColor();
            if (textColor != null && (base3 = textColor.getBase()) != null && (base4 = base3.getBase()) != null && (value = base4.getValue()) != null) {
                c9758c.f36647b.setCompoundDrawableTintList(ColorStateList.valueOf(value.intValue()));
            }
        }
        TextBasedComponentStyle selfieCaptureDisclaimerTextStyle = styles.getSelfieCaptureDisclaimerTextStyle();
        if (selfieCaptureDisclaimerTextStyle != null) {
            TextView selfieCaptureDisclaimer = c9758c.f36669x;
            Intrinsics.checkNotNullExpressionValue(selfieCaptureDisclaimer, "selfieCaptureDisclaimer");
            C13381h0.m51043l(selfieCaptureDisclaimer, selfieCaptureDisclaimerTextStyle, null, 2, null);
        }
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue2 = backgroundColorValue.intValue();
            c9758c.f36639A.setBackgroundColor(iIntValue2);
            if (systemUiController != null) {
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                systemUiController.m29014a(context, iIntValue2);
            }
        }
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM5446a = C0934d.m5446a(styles, context2);
        if (drawableM5446a != null) {
            c9758c.f36639A.setBackground(drawableM5446a);
        }
        Integer headerButtonColorValue = styles.getHeaderButtonColorValue();
        if (headerButtonColorValue != null) {
            this.binding.f36661p.setControlsColor(headerButtonColorValue.intValue());
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f36640B.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f36656k.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    @Override // p314nq.InterfaceC9008r0
    @NotNull
    /* JADX INFO: renamed from: j */
    public Camera2PreviewView mo36877j() {
        Camera2PreviewView camera2Preview = this.binding.f36651f;
        Intrinsics.checkNotNullExpressionValue(camera2Preview, "camera2Preview");
        return camera2Preview;
    }

    @Override // p314nq.InterfaceC9008r0
    @NotNull
    /* JADX INFO: renamed from: k */
    public PreviewView mo36878k() {
        PreviewView previewviewSelfieCamera = this.binding.f36665t;
        Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
        return previewviewSelfieCamera;
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: l */
    public void mo36879l(@NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        onComplete.invoke();
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: m */
    public void mo36880m() {
        this.binding.f36670y.setVisibility(8);
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: n */
    public void mo36881n(@NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        onComplete.invoke();
    }

    @Override // p314nq.InterfaceC9008r0
    @NotNull
    /* JADX INFO: renamed from: o */
    public C9010s0 mo36882o(boolean strictSelfie) {
        return new C9010s0(strictSelfie ? 0.45d : 0.35d, 0.8d);
    }

    @Override // p314nq.InterfaceC9008r0
    /* JADX INFO: renamed from: p */
    public void mo36883p(@NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        onComplete.invoke();
    }
}

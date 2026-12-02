package p569xo;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import as.C0933c;
import com.airbnb.lottie.LottieAnimationView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.governmentid.captureTips.StaticCaptureTipsView;
import com.withpersona.sdk2.inquiry.governmentid.view.ScanningView;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import eu.InterfaceC4681b;
import hu.C6362b;
import hu.InterfaceC6361a;
import ir.C6663a;
import kr.C7349a0;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0878b;
import p183i.C6366a;
import p226jq.C6904a;
import p226jq.C6910g;
import p397qr.C10387d5;
import p397qr.C10543z5;
import p509vo.C12158d;
import p509vo.C12177g3;
import p509vo.C12207m3;
import p509vo.IdConfig;
import p509vo.InterfaceC12267y3;
import p509vo.OverlayAssets;
import p571xq.C12928g;
import p571xq.C12934j;
import p571xq.C12957z;
import p572xr.C12960c;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p629zo.BottomSheetCaptureTipsViewModel;
import p629zo.C13883h;
import p629zo.InterfaceC13884i;
import p629zo.StaticCaptureTipsViewModel;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sn.C11029h0;
import sn.C11056t;
import sn.InterfaceC11031i;
import sr.C11100h;
import to.C11424a0;
import to.C11430e;

/* JADX INFO: renamed from: xo.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u0000 \u0080\u00012\u00020\u0001:\u0002T6B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\u0012*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010\u001fJ9\u0010,\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J1\u0010.\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b.\u0010/J1\u00104\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u00020\u00192\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u0010\u001fJ\u0097\u0002\u0010P\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010<\u001a\u00020;2\u0006\u0010%\u001a\u00020$2\u0006\u0010>\u001a\u00020=2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010?\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010*2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010#\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00120G2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00120G2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00120G2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120G2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00120G2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010O\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bR\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010]R\u001a\u0010c\u001a\u00020_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010`\u001a\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\"\u0010v\u001a\u00020m8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010!\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010dR\u0014\u0010{\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010~\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0014\u0010\u007f\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010}¨\u0006\u0081\u0001"}, m29992d2 = {"Lxo/m;", "Lxo/w;", "Lsn/h0;", "governmentIdFeed", "Lsn/t;", "cameraPreview", "Lto/e;", "featureFlagManager", "Lvo/y3$b;", "initialRendering", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "<init>", "(Lsn/h0;Lsn/t;Lto/e;Lvo/y3$b;Landroid/content/Context;Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "showFinalizeUi", BuildConfig.FLAVOR, "K", "(Z)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "w", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;)Lkotlin/Unit;", "Landroid/view/View;", BuildConfig.FLAVOR, "alpha", "u", "(Landroid/view/View;F)V", "P", "()V", "N", "I", "F", "playSideTransition", "Lvo/d3$e;", "captureSide", "Lvo/j3;", "overlayAssets", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "iconAsset", BuildConfig.FLAVOR, "messageText", "Q", "(ZLvo/d3$e;Lvo/j3;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;)Z", "L", "(Lvo/d3$e;Lvo/j3;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;)V", "hintText", "overlay", "Landroid/widget/TextView;", "overlayText", "O", "(Ljava/lang/String;Lvo/d3$e;Landroid/view/View;Landroid/widget/TextView;)V", "a", "scanInstructionsText", "disclaimerText", "titleText", "descriptionText", "Lvo/y3$b$a;", "captureButtonState", "Lvo/y3$f;", "overlayImage", "waitingOnWebRtcSetup", "Lir/a;", "navigationState", "navBarTitle", "Lzo/i;", "captureTipsViewModel", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;", "assetConfig", "Lkotlin/Function0;", "onBackClick", "onCancelClick", "Lkotlin/Function1;", "onFlashlightToggleClick", "onCaptureClick", "onCaptureTipsClick", "onViewfinderClick", "watermarkText", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvo/y3$b$a;Lvo/d3$e;Lvo/y3$f;Lvo/j3;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;ZZLir/a;Ljava/lang/String;Lzo/i;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Ljava/lang/String;)V", "f", "Lsn/h0;", "b", "Lsn/t;", "c", "Lto/e;", "Lap/b;", "d", "Lap/b;", "binding", "Lzo/h;", "Lzo/h;", "captureTipsBottomSheetController", "Lsn/i;", "Lsn/i;", "g", "()Lsn/i;", "cameraController", "Landroid/view/View;", "currentOverlayAssetView", "Lxo/m$a;", "h", "Lxo/m$a;", "animationState", "i", "Lvo/d3$e;", "lastCaptureSide", BuildConfig.FLAVOR, "j", "Ljava/lang/Integer;", "lockedOverlayGuideHeight", "k", "getCurrentHintAnimation", "()I", "setCurrentHintAnimation", "(I)V", "currentHintAnimation", "l", "customOverlayView", "E", "()Z", "isTransitioning", "getRoot", "()Landroid/view/View;", "root", "pointOfInterestView", "m", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12898m implements InterfaceC12908w {

    /* JADX INFO: renamed from: n */
    public static final int f47320n;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11029h0 governmentIdFeed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0878b binding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C13883h captureTipsBottomSheetController;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11031i cameraController;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View currentOverlayAssetView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public a animationState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public IdConfig.e lastCaptureSide;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Integer lockedOverlayGuideHeight;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int currentHintAnimation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public View customOverlayView;

    /* JADX INFO: renamed from: xo.m$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m29992d2 = {"Lxo/m$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        INITIAL,
        ENTRY_ANIMATING,
        IDLE,
        TRANSITION_COLLAPSING,
        TRANSITION_EXPANDING;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC6361a f47339g = C6362b.m27375a(m49399a());
    }

    /* JADX INFO: renamed from: xo.m$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47340a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f47341b;

        static {
            int[] iArr = new int[InterfaceC12267y3.b.a.values().length];
            try {
                iArr[InterfaceC12267y3.b.a.Disabled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC12267y3.b.a.Enabled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC12267y3.b.a.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47340a = iArr;
            int[] iArr2 = new int[IdConfig.e.values().length];
            try {
                iArr2[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IdConfig.e.FrontOrBack.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IdConfig.e.PassportSignature.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[IdConfig.e.Back.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[IdConfig.e.BarcodePdf417.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f47341b = iArr2;
        }
    }

    /* JADX INFO: renamed from: xo.m$d */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"xo/m$d", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onPause", "(Landroidx/lifecycle/s;)V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements InterfaceC0690f {
        public d() {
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
        public void onPause(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            C12898m.this.m49387N();
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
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

    static {
        f47320n = Build.VERSION.SDK_INT >= 30 ? 16 : 3;
    }

    public C12898m(@NotNull C11029h0 governmentIdFeed, @NotNull C11056t cameraPreview, @NotNull C11430e featureFlagManager, @NotNull InterfaceC12267y3.b initialRendering, @NotNull Context context, @Nullable ViewGroup viewGroup) {
        Context context2;
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(context, "context");
        this.governmentIdFeed = governmentIdFeed;
        this.cameraPreview = cameraPreview;
        this.featureFlagManager = featureFlagManager;
        this.animationState = a.INITIAL;
        C0878b c0878bM5321c = C0878b.m5321c(LayoutInflater.from((viewGroup == null || (context2 = viewGroup.getContext()) == null) ? context : context2).cloneInContext(context));
        Intrinsics.checkNotNullExpressionValue(c0878bM5321c, "inflate(...)");
        Camera2PreviewView camera2Preview = c0878bM5321c.f4074c;
        Intrinsics.checkNotNullExpressionValue(camera2Preview, "camera2Preview");
        PreviewView previewView = c0878bM5321c.f4062A;
        Intrinsics.checkNotNullExpressionValue(previewView, "previewView");
        this.cameraController = C12158d.m46916a(initialRendering, context, cameraPreview, camera2Preview, previewView, governmentIdFeed, featureFlagManager.m44600a(C11424a0.f42025a));
        this.binding = c0878bM5321c;
        FrameLayout frameLayoutM5323b = c0878bM5321c.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5323b, "getRoot(...)");
        this.captureTipsBottomSheetController = new C13883h(frameLayoutM5323b);
    }

    /* JADX INFO: renamed from: A */
    public static final Unit m49357A(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public static final Unit m49358B(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C */
    public static final void m49359C(Function1 function1, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        function1.invoke(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: D */
    public static final void m49360D(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: G */
    public static final Unit m49361G(final C12898m c12898m, C0878b c0878b) {
        a aVar = c12898m.animationState;
        a aVar2 = a.INITIAL;
        if (aVar != aVar2) {
            return Unit.f28062a;
        }
        c12898m.animationState = a.ENTRY_ANIMATING;
        int height = c0878b.f4089r.getHeight() + c0878b.f4090s.getHeight();
        int height2 = c0878b.f4090s.getHeight();
        ConstraintLayout overlayHint = c0878b.f4090s;
        Intrinsics.checkNotNullExpressionValue(overlayHint, "overlayHint");
        boolean z10 = overlayHint.getVisibility() == 0 && c0878b.f4090s.getHeight() == 0;
        if (height == 0 || z10) {
            c12898m.animationState = aVar2;
            return Unit.f28062a;
        }
        float f10 = height;
        float f11 = -(f10 / 2.0f);
        float f12 = height2 / f10;
        c0878b.f4090s.setTranslationY(f11);
        c0878b.f4065D.setTranslationY(f11);
        c0878b.f4089r.setTranslationY(f11);
        ImageView imageView = c0878b.f4089r;
        imageView.setPivotY(imageView.getHeight());
        ScanningView scanningView = c0878b.f4065D;
        scanningView.setPivotY(scanningView.getHeight());
        c0878b.f4065D.setScaleY(f12);
        FrameLayout frameLayoutM5323b = c12898m.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5323b, "getRoot(...)");
        C7349a0.m30798b(frameLayoutM5323b, new Function0() { // from class: xo.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12898m.m49362H(this.f47298a);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H */
    public static final Unit m49362H(C12898m c12898m) {
        c12898m.m49384I();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J */
    public static final void m49363J(C0878b c0878b, C12898m c12898m) {
        c0878b.f4065D.setScanningAnimationEnabled(true);
        c12898m.animationState = a.IDLE;
        c0878b.f4095x.setVisibility(0);
        c0878b.f4095x.animate().alpha(1.0f).setDuration(200L).start();
    }

    /* JADX INFO: renamed from: M */
    public static final void m49364M(C12898m c12898m, IdConfig.e eVar, RemoteImage remoteImage, C0878b c0878b, OverlayAssets overlayAssets, String str) {
        c12898m.animationState = a.TRANSITION_EXPANDING;
        c12898m.lastCaptureSide = eVar;
        if (remoteImage != null) {
            View view = c12898m.currentOverlayAssetView;
            if (view != null) {
                c0878b.f4092u.removeView(view);
            }
            ConstraintLayout overlayIconContainer = c0878b.f4092u;
            Intrinsics.checkNotNullExpressionValue(overlayIconContainer, "overlayIconContainer");
            c12898m.currentOverlayAssetView = C0933c.m5439f(remoteImage, overlayIconContainer, false, 2, null);
            c0878b.f4091t.setVisibility(8);
        } else if (c12898m.currentHintAnimation != overlayAssets.getHintAnimation()) {
            c12898m.currentHintAnimation = overlayAssets.getHintAnimation();
            c0878b.f4091t.setAnimation(overlayAssets.getHintAnimation());
            c0878b.f4091t.setVisibility(0);
        }
        c0878b.f4089r.setImageResource(overlayAssets.getGuideDrawable());
        c0878b.f4093v.setText(str);
        c12898m.m49384I();
    }

    /* JADX INFO: renamed from: v */
    public static final void m49378v(float f10, View view) {
        if (f10 == 0.0f) {
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m49379x(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: y */
    public static final void m49380y(Function0 function0, C12898m c12898m, StepStyles.GovernmentIdStepStyle governmentIdStepStyle, InterfaceC13884i interfaceC13884i, NextStep.GovernmentId.AssetConfig.CapturePage capturePage, View view) {
        function0.invoke();
        c12898m.captureTipsBottomSheetController.m52498l(governmentIdStepStyle, (BottomSheetCaptureTipsViewModel) interfaceC13884i, capturePage);
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m49381z(C12898m c12898m, C10543z5 c10543z5, C0878b c0878b) {
        View view = c12898m.customOverlayView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
            ((ViewGroup.MarginLayoutParams) c0315b).height = 0;
            ((ViewGroup.MarginLayoutParams) c0315b).width = 0;
            c0315b.f1694i = c0878b.f4089r.getId();
            c0315b.f1700l = c0878b.f4089r.getId();
            c0315b.f1716t = c0878b.f4089r.getId();
            c0315b.f1720v = c0878b.f4089r.getId();
            view.setLayoutParams(c0315b);
        }
        c10543z5.m41739c();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m49382E() {
        a aVar = this.animationState;
        return aVar == a.TRANSITION_COLLAPSING || aVar == a.TRANSITION_EXPANDING;
    }

    /* JADX INFO: renamed from: F */
    public final void m49383F() {
        if (this.animationState != a.INITIAL) {
            return;
        }
        final C0878b c0878b = this.binding;
        View overlay = c0878b.f4088q;
        Intrinsics.checkNotNullExpressionValue(overlay, "overlay");
        C7349a0.m30798b(overlay, new Function0() { // from class: xo.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12898m.m49361G(this.f47317a, c0878b);
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public final void m49384I() {
        final C0878b c0878b = this.binding;
        c0878b.f4089r.animate().scaleY(1.0f).translationY(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: xo.b
            @Override // java.lang.Runnable
            public final void run() {
                C12898m.m49363J(c0878b, this);
            }
        }).start();
        c0878b.f4090s.animate().translationY(0.0f).setDuration(200L).start();
        c0878b.f4065D.animate().scaleY(1.0f).translationY(0.0f).setDuration(200L).start();
    }

    /* JADX INFO: renamed from: K */
    public final void m49385K(boolean showFinalizeUi) {
        C0878b c0878b = this.binding;
        if (showFinalizeUi) {
            View previewDim = c0878b.f4096y;
            Intrinsics.checkNotNullExpressionValue(previewDim, "previewDim");
            m49397u(previewDim, 0.66f);
            LottieAnimationView scanningAnimation = c0878b.f4064C;
            Intrinsics.checkNotNullExpressionValue(scanningAnimation, "scanningAnimation");
            m49397u(scanningAnimation, 0.0f);
            ImageView overlayGuide = c0878b.f4089r;
            Intrinsics.checkNotNullExpressionValue(overlayGuide, "overlayGuide");
            m49397u(overlayGuide, 0.0f);
            ConstraintLayout overlayHint = c0878b.f4090s;
            Intrinsics.checkNotNullExpressionValue(overlayHint, "overlayHint");
            m49397u(overlayHint, 0.0f);
            ProgressBar progressBar = c0878b.f4063B;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            m49397u(progressBar, 1.0f);
            if (this.animationState == a.IDLE) {
                c0878b.f4065D.setScanningAnimationEnabled(false);
                return;
            }
            return;
        }
        View previewDim2 = c0878b.f4096y;
        Intrinsics.checkNotNullExpressionValue(previewDim2, "previewDim");
        m49397u(previewDim2, 0.0f);
        LottieAnimationView scanningAnimation2 = c0878b.f4064C;
        Intrinsics.checkNotNullExpressionValue(scanningAnimation2, "scanningAnimation");
        m49397u(scanningAnimation2, 1.0f);
        ImageView overlayGuide2 = c0878b.f4089r;
        Intrinsics.checkNotNullExpressionValue(overlayGuide2, "overlayGuide");
        m49397u(overlayGuide2, 1.0f);
        ImageView overlayGuide3 = c0878b.f4089r;
        Intrinsics.checkNotNullExpressionValue(overlayGuide3, "overlayGuide");
        m49397u(overlayGuide3, 1.0f);
        ProgressBar progressBar2 = c0878b.f4063B;
        Intrinsics.checkNotNullExpressionValue(progressBar2, "progressBar");
        m49397u(progressBar2, 0.0f);
        if (this.animationState == a.IDLE) {
            c0878b.f4065D.setScanningAnimationEnabled(true);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m49386L(final IdConfig.e captureSide, final OverlayAssets overlayAssets, final RemoteImage iconAsset, final String messageText) {
        final C0878b c0878b = this.binding;
        this.animationState = a.TRANSITION_COLLAPSING;
        Integer num = this.lockedOverlayGuideHeight;
        int iIntValue = num != null ? num.intValue() : c0878b.f4089r.getHeight();
        this.lockedOverlayGuideHeight = Integer.valueOf(iIntValue);
        ImageView overlayGuide = c0878b.f4089r;
        Intrinsics.checkNotNullExpressionValue(overlayGuide, "overlayGuide");
        ViewGroup.LayoutParams layoutParams = overlayGuide.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
        ((ViewGroup.MarginLayoutParams) c0315b).height = iIntValue;
        overlayGuide.setLayoutParams(c0315b);
        c0878b.f4095x.setVisibility(4);
        c0878b.f4095x.setAlpha(0.0f);
        c0878b.f4065D.setScanningAnimationEnabled(false);
        int height = c0878b.f4089r.getHeight() + c0878b.f4090s.getHeight();
        int height2 = c0878b.f4090s.getHeight();
        if (height == 0 || height2 == 0) {
            this.animationState = a.IDLE;
            return;
        }
        float f10 = height;
        float f11 = -(f10 / 2.0f);
        float f12 = height2 / f10;
        ImageView imageView = c0878b.f4089r;
        imageView.setPivotY(imageView.getHeight());
        ScanningView scanningView = c0878b.f4065D;
        scanningView.setPivotY(scanningView.getHeight());
        c0878b.f4089r.animate().scaleY(0.0f).translationY(f11).setDuration(200L).withEndAction(new Runnable() { // from class: xo.j
            @Override // java.lang.Runnable
            public final void run() {
                C12898m.m49364M(this.f47309a, captureSide, iconAsset, c0878b, overlayAssets, messageText);
            }
        }).start();
        c0878b.f4090s.animate().translationY(f11).setDuration(200L).start();
        c0878b.f4065D.animate().scaleY(f12).translationY(f11).setDuration(200L).start();
    }

    /* JADX INFO: renamed from: N */
    public final void m49387N() {
        C0878b c0878b = this.binding;
        c0878b.f4089r.animate().cancel();
        c0878b.f4090s.animate().cancel();
        c0878b.f4065D.animate().cancel();
        c0878b.f4095x.animate().cancel();
        c0878b.f4089r.setScaleY(1.0f);
        c0878b.f4089r.setTranslationY(0.0f);
        c0878b.f4090s.setTranslationY(0.0f);
        c0878b.f4065D.setScaleY(1.0f);
        c0878b.f4065D.setTranslationY(0.0f);
        c0878b.f4095x.setAlpha(1.0f);
        c0878b.f4095x.setVisibility(0);
        this.animationState = a.IDLE;
        c0878b.f4065D.setScanningAnimationEnabled(true);
    }

    /* JADX INFO: renamed from: O */
    public final void m49388O(String hintText, IdConfig.e captureSide, View overlay, TextView overlayText) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        if (hintText != null) {
            accessibilityEventObtain.getText().add(hintText);
        } else {
            int i10 = c.f47341b[captureSide.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                accessibilityEventObtain.getText().add(overlayText.getContext().getString(C6910g.f27284z));
            } else if (i10 == 4) {
                accessibilityEventObtain.getText().add(overlayText.getContext().getString(C6910g.f27282x));
            } else {
                if (i10 != 5) {
                    throw new C13944l();
                }
                accessibilityEventObtain.getText().add(overlayText.getContext().getString(C6910g.f27283y));
            }
            accessibilityEventObtain.getText().add(overlay.getContext().getString(C6910g.f27230A));
        }
        overlayText.getParent().requestSendAccessibilityEvent(overlayText, accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: P */
    public final void m49389P() {
        C0878b c0878b = this.binding;
        c0878b.f4089r.setScaleY(0.0f);
        c0878b.f4095x.setAlpha(0.0f);
        c0878b.f4065D.setScanningAnimationEnabled(false);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m49390Q(boolean playSideTransition, IdConfig.e captureSide, OverlayAssets overlayAssets, RemoteImage iconAsset, String messageText) {
        IdConfig.e eVar = this.lastCaptureSide;
        if (eVar == null || eVar == captureSide || m49382E() || !playSideTransition) {
            this.lastCaptureSide = captureSide;
            return false;
        }
        m49386L(captureSide, overlayAssets, iconAsset, messageText);
        return true;
    }

    @Override // p569xo.InterfaceC12908w
    /* JADX INFO: renamed from: a */
    public void mo49391a() {
        ThemeableLottieAnimationView themeableLottieAnimationView = this.binding.f4091t;
        int color = Color.parseColor("#43957D");
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        themeableLottieAnimationView.m17773F(color, C12957z.m49557d(context, C6366a.f24286z, null, false, 6, null));
        FrameLayout innerContentView = this.binding.f4086o;
        Intrinsics.checkNotNullExpressionValue(innerContentView, "innerContentView");
        C7355g.m30811d(innerContentView, false, false, false, false, 15, null);
        m49389P();
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C12928g.m49504i(context2).mo3649a().mo3678a(new d());
    }

    @Override // p569xo.InterfaceC12908w
    @NotNull
    /* JADX INFO: renamed from: b */
    public View mo49392b() {
        View overlay = this.binding.f4088q;
        Intrinsics.checkNotNullExpressionValue(overlay, "overlay");
        return overlay;
    }

    @Override // p569xo.InterfaceC12908w
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo49393d(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return super.mo49393d(interfaceC4681b);
    }

    @Override // p569xo.InterfaceC12908w
    /* JADX INFO: renamed from: e */
    public void mo49394e(@NotNull String messageText, @NotNull String scanInstructionsText, @NotNull String disclaimerText, @NotNull String titleText, @NotNull String descriptionText, @Nullable String hintText, @NotNull InterfaceC12267y3.b.a captureButtonState, @NotNull IdConfig.e captureSide, @NotNull InterfaceC12267y3.f overlayImage, @NotNull OverlayAssets overlayAssets, @Nullable RemoteImage iconAsset, boolean waitingOnWebRtcSetup, boolean showFinalizeUi, @NotNull C6663a navigationState, @Nullable String navBarTitle, @Nullable final InterfaceC13884i captureTipsViewModel, @Nullable final NextStep.GovernmentId.AssetConfig.CapturePage assetConfig, boolean playSideTransition, @NotNull final Function0<Unit> onBackClick, @NotNull final Function0<Unit> onCancelClick, @NotNull final Function1<? super Boolean, Unit> onFlashlightToggleClick, @NotNull final Function0<Unit> onCaptureClick, @NotNull final Function0<Unit> onCaptureTipsClick, @NotNull final Function0<Unit> onViewfinderClick, @Nullable final StepStyles.GovernmentIdStepStyle styles, @Nullable String watermarkText) {
        final C12898m c12898m;
        RemoteImage remoteImage;
        IdConfig.e eVar;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(scanInstructionsText, "scanInstructionsText");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        Intrinsics.checkNotNullParameter(captureButtonState, "captureButtonState");
        Intrinsics.checkNotNullParameter(captureSide, "captureSide");
        Intrinsics.checkNotNullParameter(overlayImage, "overlayImage");
        Intrinsics.checkNotNullParameter(overlayAssets, "overlayAssets");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onFlashlightToggleClick, "onFlashlightToggleClick");
        Intrinsics.checkNotNullParameter(onCaptureClick, "onCaptureClick");
        Intrinsics.checkNotNullParameter(onCaptureTipsClick, "onCaptureTipsClick");
        Intrinsics.checkNotNullParameter(onViewfinderClick, "onViewfinderClick");
        final C0878b c0878b = this.binding;
        Context context = c0878b.getRoot().getContext();
        if (waitingOnWebRtcSetup) {
            c0878b.f4076e.setVisibility(4);
            c0878b.f4075d.setVisibility(0);
            c12898m = this;
            eVar = captureSide;
            remoteImage = iconAsset;
        } else {
            c0878b.f4076e.setVisibility(0);
            c0878b.f4075d.setVisibility(4);
            getCameraController().getPreviewView().setVisibility(0);
            m49383F();
            c12898m = this;
            remoteImage = iconAsset;
            eVar = captureSide;
            if (c12898m.m49390Q(playSideTransition, eVar, overlayAssets, remoteImage, messageText)) {
                return;
            }
        }
        if (!c12898m.m49382E()) {
            c0878b.f4093v.setText(messageText);
        }
        c0878b.f4081j.setText(disclaimerText);
        c0878b.f4069H.setText(titleText);
        c0878b.f4069H.setVisibility(StringsKt.m30512p0(titleText) ? 8 : 0);
        c0878b.f4080i.setText(descriptionText);
        c0878b.f4080i.setVisibility(StringsKt.m30512p0(descriptionText) ? 8 : 0);
        if (StringsKt.m30512p0(disclaimerText)) {
            c0878b.f4082k.setVisibility(8);
            i10 = 0;
        } else {
            LinearLayout linearLayout = c0878b.f4082k;
            i10 = 0;
            linearLayout.setVisibility(0);
        }
        if (hintText == null || waitingOnWebRtcSetup) {
            c0878b.f4085n.setVisibility(8);
        } else {
            c0878b.f4085n.setVisibility(i10);
            c0878b.f4085n.setText(hintText);
        }
        Context context2 = c0878b.f4093v.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (C12928g.m49502g(context2) && c0878b.f4093v.getParent() != null) {
            View overlay = c0878b.f4088q;
            Intrinsics.checkNotNullExpressionValue(overlay, "overlay");
            TextView overlayText = c0878b.f4093v;
            Intrinsics.checkNotNullExpressionValue(overlayText, "overlayText");
            c12898m.m49388O(hintText, eVar, overlay, overlayText);
        }
        int i12 = c.f47340a[captureButtonState.ordinal()];
        if (i12 == 1) {
            c0878b.f4077f.setEnabled(false);
        } else if (i12 == 2) {
            c0878b.f4077f.setVisibility(0);
            c0878b.f4077f.setEnabled(true);
        } else {
            if (i12 != 3) {
                throw new C13944l();
            }
            c0878b.f4077f.setVisibility(4);
        }
        Intrinsics.checkNotNull(context);
        if (C12957z.m49555b(context, C6904a.f27189h, null, false, false, 14, null)) {
            c0878b.f4093v.setGravity(17);
            TextView overlayText2 = c0878b.f4093v;
            Intrinsics.checkNotNullExpressionValue(overlayText2, "overlayText");
            ViewGroup.LayoutParams layoutParams = overlayText2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(0);
            overlayText2.setLayoutParams(marginLayoutParams);
        }
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27197p, null, false, 6, null);
        c0878b.f4081j.setCompoundDrawablesRelativeWithIntrinsicBounds(numM49559f != null ? numM49559f.intValue() : C12207m3.f44736l, 0, 0, 0);
        if (!c12898m.m49382E()) {
            if (remoteImage != null) {
                if (c12898m.currentOverlayAssetView == null) {
                    ConstraintLayout overlayIconContainer = c0878b.f4092u;
                    Intrinsics.checkNotNullExpressionValue(overlayIconContainer, "overlayIconContainer");
                    c12898m.currentOverlayAssetView = C0933c.m5439f(remoteImage, overlayIconContainer, false, 2, null);
                    c0878b.f4091t.setVisibility(8);
                }
            } else if (c12898m.currentHintAnimation != overlayAssets.getHintAnimation()) {
                c12898m.currentHintAnimation = overlayAssets.getHintAnimation();
                c0878b.f4091t.setAnimation(overlayAssets.getHintAnimation());
                c0878b.f4091t.setVisibility(0);
            }
            c0878b.f4089r.setImageResource(overlayAssets.getGuideDrawable());
        }
        Integer numM49559f2 = C12957z.m49559f(context, C6904a.f27193l, null, false, 6, null);
        if (numM49559f2 != null) {
            c0878b.f4064C.setAnimation(numM49559f2.intValue());
            c0878b.f4088q.setVisibility(0);
            c0878b.f4065D.setVisibility(8);
        } else {
            c0878b.f4064C.setVisibility(4);
            c0878b.f4088q.setVisibility(4);
            c0878b.f4065D.setVisibility(0);
        }
        c0878b.f4088q.setBackground(C12177g3.m47166a(context, C6904a.f27188g));
        if ((overlayImage instanceof InterfaceC12267y3.f.c) && c12898m.customOverlayView == null) {
            final C10543z5 c10543z5 = new C10543z5(context);
            InterfaceC12267y3.f.c cVar = (InterfaceC12267y3.f.c) overlayImage;
            View viewM41510n = C10387d5.m41510n(cVar.getCustomImage(), c10543z5, cVar.getConfig());
            c12898m.customOverlayView = viewM41510n;
            c0878b.f4076e.addView(viewM41510n);
            c0878b.f4064C.setVisibility(4);
            c0878b.f4089r.setVisibility(4);
            View view = c12898m.customOverlayView;
            if (view != null) {
                C7349a0.m30798b(view, new Function0() { // from class: xo.a
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C12898m.m49381z(this.f47289a, c10543z5, c0878b);
                    }
                });
            }
        }
        if (styles != 0) {
            c12898m.m49398w(styles);
        }
        Function0 function0 = new Function0() { // from class: xo.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12898m.m49357A(onBackClick);
            }
        };
        Function0 function1 = new Function0() { // from class: xo.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12898m.m49358B(onCancelClick);
            }
        };
        Pi2NavigationBar navigationBar = c0878b.f4087p;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        FrameLayout frameLayoutM5323b = c0878b.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5323b, "getRoot(...)");
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, frameLayoutM5323b, styles != 0 ? C11100h.m43719h(styles) : null, navBarTitle, styles != 0 ? styles.getNavBarTitleStyleValue() : null, 8, null);
        c0878b.f4084m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: xo.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                C12898m.m49359C(onFlashlightToggleClick, compoundButton, z10);
            }
        });
        c0878b.f4077f.setOnClickListener(new View.OnClickListener() { // from class: xo.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C12898m.m49360D(onCaptureClick, view2);
            }
        });
        c12898m.getCameraController().getPreviewView().setOnClickListener(new View.OnClickListener() { // from class: xo.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C12898m.m49379x(onViewfinderClick, view2);
            }
        });
        c12898m.m49385K(showFinalizeUi);
        StaticCaptureTipsView staticCaptureTips = c12898m.binding.f4068G;
        Intrinsics.checkNotNullExpressionValue(staticCaptureTips, "staticCaptureTips");
        staticCaptureTips.setVisibility(8);
        if (captureTipsViewModel instanceof StaticCaptureTipsViewModel) {
            staticCaptureTips.setVisibility(0);
            StaticCaptureTipsViewModel staticCaptureTipsViewModel = (StaticCaptureTipsViewModel) captureTipsViewModel;
            staticCaptureTips.m16744a(staticCaptureTipsViewModel.getTitle(), staticCaptureTipsViewModel.getSubtext(), staticCaptureTipsViewModel.getIconAsset(), styles);
            c0878b.f4079h.setVisibility(8);
        } else if (captureTipsViewModel instanceof BottomSheetCaptureTipsViewModel) {
            BottomSheetCaptureTipsViewModel bottomSheetCaptureTipsViewModel = (BottomSheetCaptureTipsViewModel) captureTipsViewModel;
            if (bottomSheetCaptureTipsViewModel.getHelpButtonText().length() == 0) {
                c0878b.f4079h.setVisibility(4);
            } else {
                c0878b.f4079h.setVisibility(0);
                c0878b.f4079h.setText(bottomSheetCaptureTipsViewModel.getHelpButtonText());
                final C12898m c12898m2 = c12898m;
                c0878b.f4079h.setOnClickListener(new View.OnClickListener() { // from class: xo.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        C12898m.m49380y(onCaptureTipsClick, c12898m2, styles, captureTipsViewModel, assetConfig, view2);
                    }
                });
            }
        } else {
            c0878b.f4079h.setVisibility(4);
        }
        c12898m.captureTipsBottomSheetController.m52499o();
        if (messageText.length() == 0) {
            c0878b.f4090s.setVisibility(8);
            i11 = 0;
        } else {
            i11 = 0;
            c0878b.f4090s.setVisibility(0);
        }
        if (watermarkText == null || StringsKt.m30512p0(watermarkText)) {
            c0878b.f4071J.setVisibility(8);
        } else {
            c0878b.f4071J.setText(watermarkText);
            c0878b.f4071J.setVisibility(i11);
        }
    }

    @Override // p569xo.InterfaceC12908w
    /* JADX INFO: renamed from: f */
    public void mo49395f() {
        C0878b c0878b = this.binding;
        c0878b.getRoot().setHapticFeedbackEnabled(true);
        c0878b.getRoot().performHapticFeedback(f47320n, 2);
    }

    @Override // p569xo.InterfaceC12908w
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public InterfaceC11031i getCameraController() {
        return this.cameraController;
    }

    @Override // p569xo.InterfaceC12908w
    @NotNull
    public View getRoot() {
        FrameLayout frameLayoutM5323b = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5323b, "getRoot(...)");
        return frameLayoutM5323b;
    }

    /* JADX INFO: renamed from: u */
    public final void m49397u(final View view, final float f10) {
        if (view.getAlpha() == f10) {
            if (f10 <= 0.0f) {
                view.setVisibility(4);
            }
        } else {
            if (view.getVisibility() != 0) {
                if (f10 <= 0.0f) {
                    return;
                }
                view.setVisibility(0);
                view.setAlpha(0.0f);
            }
            view.animate().alpha(f10).withEndAction(new Runnable() { // from class: xo.k
                @Override // java.lang.Runnable
                public final void run() {
                    C12898m.m49378v(f10, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w */
    public final Unit m49398w(StepStyles.GovernmentIdStepStyle styles) {
        StyleElements.FontWeight fontWeightValue;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        StepStyles.StepTextBasedComponentStyleContainer base3;
        TextBasedComponentStyle base4;
        StepStyles.StepTextBasedComponentStyleContainer base5;
        TextBasedComponentStyle base6;
        C0878b c0878b = this.binding;
        float fM49514a = (float) C12934j.m49514a(8.0d);
        int iM49514a = (int) C12934j.m49514a(3.0d);
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView title = this.binding.f4069H;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
            this.binding.f4069H.setTextColor(-1);
        }
        TextBasedComponentStyle governmentIdCaptureDescriptionStyle = styles.getGovernmentIdCaptureDescriptionStyle();
        if (governmentIdCaptureDescriptionStyle != null) {
            TextView description = this.binding.f4080i;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            C13381h0.m51043l(description, governmentIdCaptureDescriptionStyle, null, 2, null);
            if (governmentIdCaptureDescriptionStyle.getTextColorValue() == null) {
                this.binding.f4080i.setTextColor(-1);
            }
        }
        Integer governmentIdCaptureFeedBoxBorderColorValue = styles.getGovernmentIdCaptureFeedBoxBorderColorValue();
        if (governmentIdCaptureFeedBoxBorderColorValue != null) {
            c0878b.f4065D.setBorderColor(governmentIdCaptureFeedBoxBorderColorValue.intValue());
        }
        Double governmentIdCaptureFeedBoxBorderRadiusValue = styles.getGovernmentIdCaptureFeedBoxBorderRadiusValue();
        if (governmentIdCaptureFeedBoxBorderRadiusValue != null) {
            fM49514a = (float) C12934j.m49514a(governmentIdCaptureFeedBoxBorderRadiusValue.doubleValue());
        }
        Double governmentIdCaptureFeedBoxBorderWidthValue = styles.getGovernmentIdCaptureFeedBoxBorderWidthValue();
        if (governmentIdCaptureFeedBoxBorderWidthValue != null) {
            iM49514a = (int) Math.ceil(C12934j.m49514a(governmentIdCaptureFeedBoxBorderWidthValue.doubleValue()));
            ImageView imageView = c0878b.f4089r;
            imageView.setPadding(imageView.getPaddingLeft(), ((int) C12934j.m49514a(8.0d)) + iM49514a, c0878b.f4089r.getPaddingRight(), c0878b.f4089r.getPaddingBottom());
        }
        float f10 = iM49514a;
        c0878b.f4066E.setRadius(fM49514a + f10);
        TextBasedComponentStyle governmentIdCaptureHintTextStyle = styles.getGovernmentIdCaptureHintTextStyle();
        if (governmentIdCaptureHintTextStyle != null) {
            TextView overlayText = this.binding.f4093v;
            Intrinsics.checkNotNullExpressionValue(overlayText, "overlayText");
            C13381h0.m51042k(overlayText, governmentIdCaptureHintTextStyle, C7221p0.m30227c(EnumC13375e0.LineHeight));
        }
        TextView disclaimer = this.binding.f4081j;
        Intrinsics.checkNotNullExpressionValue(disclaimer, "disclaimer");
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle = styles.getTextStyle();
        String fontNameValue = (textStyle == null || (base5 = textStyle.getBase()) == null || (base6 = base5.getBase()) == null) ? null : base6.getFontNameValue();
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle2 = styles.getTextStyle();
        if (textStyle2 == null || (base3 = textStyle2.getBase()) == null || (base4 = base3.getBase()) == null || (fontWeightValue = base4.getFontWeightValue()) == null) {
            fontWeightValue = StyleElements.FontWeight.NORMAL;
        }
        C13381h0.m51040i(disclaimer, fontNameValue, fontWeightValue, null, 4, null);
        View view = c0878b.f4088q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(fM49514a);
        gradientDrawable.setStroke(iM49514a, c0878b.f4065D.getBorderColor());
        view.setBackground(gradientDrawable);
        ConstraintLayout constraintLayout = c0878b.f4090s;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fM49514a, fM49514a, fM49514a, fM49514a});
        constraintLayout.setBackground(new InsetDrawable((Drawable) gradientDrawable2, (int) C12934j.m49514a(6.0d)));
        Integer captureHintIconStrokeColor = styles.getCaptureHintIconStrokeColor();
        if (captureHintIconStrokeColor != null) {
            this.binding.f4091t.m17773F(Color.parseColor("#000000"), captureHintIconStrokeColor.intValue());
        }
        Integer captureHintIconFillColor = styles.getCaptureHintIconFillColor();
        if (captureHintIconFillColor != null) {
            this.binding.f4091t.m17773F(Color.parseColor("#43957D"), captureHintIconFillColor.intValue());
        }
        c0878b.f4065D.setStrokeWidth(f10);
        c0878b.f4065D.setCornerRadius(fM49514a);
        Integer governmentIdCaptureFeedBoxStrokeColorValue = styles.getGovernmentIdCaptureFeedBoxStrokeColorValue();
        if (governmentIdCaptureFeedBoxStrokeColorValue != null) {
            c0878b.f4065D.setHighlightColor(governmentIdCaptureFeedBoxStrokeColorValue.intValue());
        }
        Integer capturePageHeaderIconColorValue = styles.getCapturePageHeaderIconColorValue();
        if (capturePageHeaderIconColorValue != null) {
            this.binding.f4087p.setControlsColor(capturePageHeaderIconColorValue.intValue());
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f4067F.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return null;
        }
        this.binding.f4083l.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
        return Unit.f28062a;
    }
}

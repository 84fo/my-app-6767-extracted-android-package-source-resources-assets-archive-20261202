package p629zo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import as.C0933c;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import kr.C7350b;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0879c;
import p226jq.C6909f;
import p313nn.C8789e;
import p509vo.IdConfig;
import p571xq.C12934j;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13378g;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11093a;
import sr.C11100h;

/* JADX INFO: renamed from: zo.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m29992d2 = {"Lzo/h;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "contentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Lzo/a;", "viewModel", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;", "assetConfig", BuildConfig.FLAVOR, "l", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lzo/a;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;)V", "o", "()V", "h", "a", "Landroid/view/ViewGroup;", "Lap/c;", "b", "Lap/c;", "binding", BuildConfig.FLAVOR, "value", "c", "Z", "g", "(Z)V", "isShowing", "d", "setup", "Landroid/view/View;", "e", "Landroid/view/View;", "currentAssetIllustrationView", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13883h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup contentView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C0879c binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isShowing;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean setup;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public View currentAssetIllustrationView;

    /* JADX INFO: renamed from: zo.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50386a;

        static {
            int[] iArr = new int[IdConfig.e.values().length];
            try {
                iArr[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdConfig.e.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdConfig.e.BarcodePdf417.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50386a = iArr;
        }
    }

    public C13883h(@NotNull ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m52490i(C13883h c13883h) {
        c13883h.m52496g(false);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m52491j(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: k */
    public static final void m52492k(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m52493m(C0879c c0879c, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Space bottomInset = c0879c.f4099b;
        Intrinsics.checkNotNullExpressionValue(bottomInset, "bottomInset");
        ViewGroup.LayoutParams layoutParams = bottomInset.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insetsIgnoringVisibility.bottom;
        bottomInset.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final void m52494n(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(3);
        bottomSheetBehavior.m12497Z0(true);
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m52495p(C0879c c0879c) {
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c0879c.f4100c);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12495X0(5);
        FrameLayout root = c0879c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C8789e.m36138c(root, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final void m52496g(boolean z10) {
        this.isShowing = z10;
        m52499o();
    }

    /* JADX INFO: renamed from: h */
    public final void m52497h() {
        C0879c c0879c = this.binding;
        if (c0879c == null || this.setup) {
            return;
        }
        this.setup = true;
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c0879c.f4100c);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Function0 function0 = new Function0() { // from class: zo.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13883h.m52490i(this.f50378a);
            }
        };
        FrameLayout bottomSheet = c0879c.f4100c;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, c0879c.f4101d, c0879c.f4107j);
        c0879c.f4107j.setOnClickListener(new View.OnClickListener() { // from class: zo.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13883h.m52491j(bottomSheetBehaviorM12472q0, view);
            }
        });
        c0879c.f4103f.setOnClickListener(new View.OnClickListener() { // from class: zo.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13883h.m52492k(bottomSheetBehaviorM12472q0, view);
            }
        });
        bottomSheetBehaviorM12472q0.m12497Z0(true);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0145  */
    /* JADX INFO: renamed from: l */
    public final void m52498l(@Nullable StepStyles.GovernmentIdStepStyle styles, @NotNull BottomSheetCaptureTipsViewModel viewModel, @Nullable NextStep.GovernmentId.AssetConfig.CapturePage assetConfig) {
        RemoteImage idFrontHelpModalPictograph;
        int i10;
        StyleElements.SizeSet modalPaddingValue;
        Double dp2;
        StepStyles.GovernmentIdStepPrimaryButtonComponentStyle buttonPrimaryStyle;
        StepStyles.StepSubmitButtonComponentStyleContainer base;
        ButtonSubmitComponentStyle base2;
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle;
        StepStyles.StepTextBasedComponentStyleContainer base3;
        TextBasedComponentStyle base4;
        StepStyles.GovernmentIdStepTitleComponentStyle titleStyle;
        StepStyles.StepTextBasedComponentStyleContainer base5;
        TextBasedComponentStyle base6;
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle2;
        StepStyles.StepTextBasedComponentStyleContainer base7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C0879c c0879cM5325c = this.binding;
        if (c0879cM5325c == null) {
            c0879cM5325c = C0879c.m5325c(LayoutInflater.from(this.contentView.getContext()), this.contentView, true);
            Intrinsics.checkNotNullExpressionValue(c0879cM5325c, "inflate(...)");
        }
        this.binding = c0879cM5325c;
        m52497h();
        m52496g(true);
        TextView title = c0879cM5325c.f4109l;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C11100h.m43716e(title, viewModel.getTitle());
        TextView prompt = c0879cM5325c.f4106i;
        Intrinsics.checkNotNullExpressionValue(prompt, "prompt");
        C11100h.m43716e(prompt, viewModel.getPrompt());
        c0879cM5325c.f4103f.setText(viewModel.getButtonText());
        LinearLayout tipsContainer = c0879cM5325c.f4108k;
        Intrinsics.checkNotNullExpressionValue(tipsContainer, "tipsContainer");
        C11093a.m43680e(tipsContainer, viewModel.getTips(), (styles == null || (textStyle2 = styles.getTextStyle()) == null || (base7 = textStyle2.getBase()) == null) ? null : base7.getBase());
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c0879cM5325c.f4100c);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        if (styles != null && (titleStyle = styles.getTitleStyle()) != null && (base5 = titleStyle.getBase()) != null && (base6 = base5.getBase()) != null) {
            TextView title2 = c0879cM5325c.f4109l;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            C13381h0.m51043l(title2, base6, null, 2, null);
        }
        if (styles != null && (textStyle = styles.getTextStyle()) != null && (base3 = textStyle.getBase()) != null && (base4 = base3.getBase()) != null) {
            TextView prompt2 = c0879cM5325c.f4106i;
            Intrinsics.checkNotNullExpressionValue(prompt2, "prompt");
            C13381h0.m51043l(prompt2, base4, null, 2, null);
        }
        if (styles != null && (buttonPrimaryStyle = styles.getButtonPrimaryStyle()) != null && (base = buttonPrimaryStyle.getBase()) != null && (base2 = base.getBase()) != null) {
            PersonaMaterialButton continueButton = c0879cM5325c.f4103f;
            Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
            C13374e.m51015h(continueButton, base2, false, false, false, 14, null);
        }
        LinearLayout bottomSheetContent = c0879cM5325c.f4101d;
        Intrinsics.checkNotNullExpressionValue(bottomSheetContent, "bottomSheetContent");
        C13370c.m50985c(bottomSheetContent, styles, null, null, false, 14, null);
        if (styles != null && (modalPaddingValue = styles.getModalPaddingValue()) != null) {
            PersonaMaterialButton continueButton2 = c0879cM5325c.f4103f;
            Intrinsics.checkNotNullExpressionValue(continueButton2, "continueButton");
            ViewGroup.LayoutParams layoutParams = continueButton2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            StyleElements.Size top = modalPaddingValue.getTop();
            if (top != null && (dp2 = top.getDp()) != null) {
                marginLayoutParams.topMargin = (int) C12934j.m49514a(dp2.doubleValue());
            }
            continueButton2.setLayoutParams(marginLayoutParams);
        }
        IdConfig.e side = viewModel.getSide();
        int[] iArr = a.f50386a;
        int i11 = iArr[side.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (assetConfig != null) {
                        idFrontHelpModalPictograph = assetConfig.getIdFrontHelpModalPictograph();
                    } else {
                        idFrontHelpModalPictograph = null;
                    }
                } else if (assetConfig != null) {
                    idFrontHelpModalPictograph = assetConfig.getBarcodeHelpModalPictograph();
                } else {
                    idFrontHelpModalPictograph = null;
                }
            } else if (assetConfig != null) {
                idFrontHelpModalPictograph = assetConfig.getIdBackHelpModalPictograph();
            } else {
                idFrontHelpModalPictograph = null;
            }
        } else if (assetConfig != null) {
            idFrontHelpModalPictograph = assetConfig.getIdFrontHelpModalPictograph();
        } else {
            idFrontHelpModalPictograph = null;
        }
        if (idFrontHelpModalPictograph == null) {
            int i12 = iArr[viewModel.getSide().ordinal()];
            if (i12 == 1) {
                i10 = C6909f.f27219c;
            } else if (i12 != 2) {
                i10 = i12 != 3 ? C6909f.f27219c : C6909f.f27218b;
            } else {
                i10 = C6909f.f27217a;
            }
            c0879cM5325c.f4104g.setAnimation(i10);
            int i13 = iArr[viewModel.getSide().ordinal()];
            if (i13 == 2) {
                ThemeableLottieAnimationView illustration = c0879cM5325c.f4104g;
                Intrinsics.checkNotNullExpressionValue(illustration, "illustration");
                C13378g.m51031m(illustration, styles != null ? styles.getCaptureHintIconStrokeColor() : null, styles != null ? styles.getCaptureHintIconFillColor() : null, null, null, new String[]{"#000000", "#190051"}, new String[]{"#AA84FF"}, null, new String[0], 68, null);
            } else if (i13 != 3) {
                ThemeableLottieAnimationView illustration2 = c0879cM5325c.f4104g;
                Intrinsics.checkNotNullExpressionValue(illustration2, "illustration");
                C13378g.m51031m(illustration2, styles != null ? styles.getCaptureHintIconStrokeColor() : null, styles != null ? styles.getCaptureHintIconFillColor() : null, null, null, new String[]{"#000000"}, new String[]{"#8751FF"}, null, new String[0], 68, null);
            } else {
                ThemeableLottieAnimationView illustration3 = c0879cM5325c.f4104g;
                Intrinsics.checkNotNullExpressionValue(illustration3, "illustration");
                C13378g.m51031m(illustration3, styles != null ? styles.getCaptureHintIconStrokeColor() : null, styles != null ? styles.getCaptureHintIconFillColor() : null, null, null, new String[]{"#190051"}, new String[]{"#AA84FF", "#AA85FF"}, null, new String[0], 68, null);
            }
        } else if (this.currentAssetIllustrationView == null) {
            ConstraintLayout illustrationContainer = c0879cM5325c.f4105h;
            Intrinsics.checkNotNullExpressionValue(illustrationContainer, "illustrationContainer");
            this.currentAssetIllustrationView = C0933c.m5439f(idFrontHelpModalPictograph, illustrationContainer, false, 2, null);
            c0879cM5325c.f4104g.setVisibility(8);
        }
        Space bottomInset = c0879cM5325c.f4099b;
        Intrinsics.checkNotNullExpressionValue(bottomInset, "bottomInset");
        C7355g.m30814g(bottomInset, new Function1() { // from class: zo.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13883h.m52493m(c0879cM5325c, (WindowInsetsCompat) obj);
            }
        });
        c0879cM5325c.getRoot().postDelayed(new Runnable() { // from class: zo.c
            @Override // java.lang.Runnable
            public final void run() {
                C13883h.m52494n(bottomSheetBehaviorM12472q0);
            }
        }, 200L);
    }

    /* JADX INFO: renamed from: o */
    public final void m52499o() {
        final C0879c c0879c = this.binding;
        if (c0879c == null) {
            return;
        }
        if (this.isShowing) {
            FrameLayout root = c0879c.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C8789e.m36138c(root, new Function0() { // from class: zo.d
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13883h.m52495p(c0879c);
                }
            });
        } else {
            FrameLayout root2 = c0879c.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            C8789e.m36138c(root2, null);
        }
    }
}

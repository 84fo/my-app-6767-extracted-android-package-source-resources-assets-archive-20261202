package es;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ESignature;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ESignatureComponent;
import kr.C7350b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p138fs.C5424b;
import p313nn.ViewEnvironment;
import p571xq.C12934j;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: es.f2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001f\u0010$\u001a\r\u0012\t\u0012\u00070 ¢\u0006\u0002\b!0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R,\u0010*\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b+\u0010,*\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Les/f2;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "contentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/ESignatureComponent;", "component", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature;", "config", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "stepStyles", "Lnn/z;", "viewEnvironment", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Landroid/graphics/Bitmap;", BuildConfig.FLAVOR, "onComplete", "p", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/ESignatureComponent;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Lnn/z;Lkotlin/jvm/functions/Function2;)V", "h", "()Z", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature$ESignatureComponentStyle;", "styles", "g", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature$ESignatureComponentStyle;)V", "k", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Lnn/z;)V", "a", "Landroid/view/ViewGroup;", "Lzt/h;", "Lfs/b;", "Lkotlin/jvm/internal/EnhancedNullability;", "b", "Lzt/h;", "lazyBinding", "c", "Z", "setup", "d", "Lkotlin/jvm/functions/Function2;", "currentOnCompleteListener", "i", "()Lfs/b;", "getBinding$delegate", "(Les/f2;)Ljava/lang/Object;", "binding", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4512f2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup contentView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<C5424b> lazyBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean setup;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super Bitmap, Unit> currentOnCompleteListener;

    public C4512f2(@NotNull ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        this.lazyBinding = C13941i.m52686a(new Function0() { // from class: es.z1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4512f2.m21657j(this.f18866a);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static final C5424b m21657j(C4512f2 c4512f2) {
        return C5424b.m24807c(LayoutInflater.from(c4512f2.contentView.getContext()), c4512f2.contentView, true);
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m21658l(C4512f2 c4512f2) {
        Function2<? super Boolean, ? super Bitmap, Unit> function2 = c4512f2.currentOnCompleteListener;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, null);
        }
        c4512f2.currentOnCompleteListener = null;
        c4512f2.m21665i().f21313h.m18126j();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final void m21659m(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: n */
    public static final void m21660n(C4512f2 c4512f2, View view) {
        c4512f2.m21665i().f21313h.m18126j();
    }

    /* JADX INFO: renamed from: o */
    public static final void m21661o(C4512f2 c4512f2, BottomSheetBehavior bottomSheetBehavior, View view) {
        Function2<? super Boolean, ? super Bitmap, Unit> function2 = c4512f2.currentOnCompleteListener;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, c4512f2.m21665i().f21313h.m18129m());
        }
        c4512f2.currentOnCompleteListener = null;
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: q */
    public static final void m21662q(C4512f2 c4512f2) {
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c4512f2.m21665i().f21307b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12495X0(3);
    }

    /* JADX INFO: renamed from: g */
    public final void m21663g(ESignature.ESignatureComponentStyle styles) {
        TextBasedComponentStyle dialogTitleStyle = styles.getDialogTitleStyle();
        if (dialogTitleStyle != null) {
            TextView signatureLabel = m21665i().f21315j;
            Intrinsics.checkNotNullExpressionValue(signatureLabel, "signatureLabel");
            C13381h0.m51043l(signatureLabel, dialogTitleStyle, null, 2, null);
        }
        TextBasedComponentStyle dialogTextStyle = styles.getDialogTextStyle();
        if (dialogTextStyle != null) {
            TextView signatureDescription = m21665i().f21314i;
            Intrinsics.checkNotNullExpressionValue(signatureDescription, "signatureDescription");
            C13381h0.m51043l(signatureDescription, dialogTextStyle, null, 2, null);
        }
        Integer baseBackgroundColorValue = styles.getInputTextStyle().getBaseBackgroundColorValue();
        if (baseBackgroundColorValue != null) {
            m21665i().f21313h.setCardBackgroundColor(baseBackgroundColorValue.intValue());
        }
        Double borderRadiusValue = styles.getInputTextStyle().getBorderRadiusValue();
        if (borderRadiusValue != null) {
            m21665i().f21313h.setRadius((float) Math.ceil(C12934j.m49514a(borderRadiusValue.doubleValue())));
        }
        Double borderWidthValue = styles.getInputTextStyle().getBorderWidthValue();
        if (borderWidthValue != null) {
            m21665i().f21313h.setStrokeWidth((int) Math.ceil(C12934j.m49514a(borderWidthValue.doubleValue())));
        }
        Integer baseBorderColorValue = styles.getInputTextStyle().getBaseBorderColorValue();
        if (baseBorderColorValue != null) {
            m21665i().f21313h.setStrokeColor(baseBorderColorValue.intValue());
        }
        ButtonSubmitComponentStyle submitButtonStyle = styles.getSubmitButtonStyle();
        if (submitButtonStyle != null) {
            Button saveButton = m21665i().f21311f;
            Intrinsics.checkNotNullExpressionValue(saveButton, "saveButton");
            C13374e.m51015h(saveButton, submitButtonStyle, false, false, false, 14, null);
        }
        ButtonCancelComponentStyle clearSignatureButtonStyle = styles.getClearSignatureButtonStyle();
        if (clearSignatureButtonStyle != null) {
            Button clearButton = m21665i().f21308c;
            Intrinsics.checkNotNullExpressionValue(clearButton, "clearButton");
            C13374e.m51015h(clearButton, clearSignatureButtonStyle, false, false, false, 14, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m21664h() {
        if (!this.lazyBinding.isInitialized()) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m21665i().f21307b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        if (bottomSheetBehaviorM12472q0.m12533v0() == 5) {
            return false;
        }
        bottomSheetBehaviorM12472q0.m12495X0(5);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final C5424b m21665i() {
        return this.lazyBinding.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final void m21666k(StepStyles.UiStepStyle stepStyles, ViewEnvironment viewEnvironment) {
        if (this.setup) {
            return;
        }
        this.setup = true;
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m21665i().f21307b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Function0 function0 = new Function0() { // from class: es.b2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4512f2.m21658l(this.f18196a);
            }
        };
        FrameLayout bottomSheet = m21665i().f21307b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, m21665i().f21316k, m21665i().f21312g);
        bottomSheetBehaviorM12472q0.m12482K0(false);
        m21665i().f21309d.setOnClickListener(new View.OnClickListener() { // from class: es.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4512f2.m21659m(bottomSheetBehaviorM12472q0, view);
            }
        });
        m21665i().f21308c.setOnClickListener(new View.OnClickListener() { // from class: es.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4512f2.m21660n(this.f18231a, view);
            }
        });
        m21665i().f21311f.setOnClickListener(new View.OnClickListener() { // from class: es.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4512f2.m21661o(this.f18248a, bottomSheetBehaviorM12472q0, view);
            }
        });
        ConstraintLayout signatureSheet = m21665i().f21316k;
        Intrinsics.checkNotNullExpressionValue(signatureSheet, "signatureSheet");
        C13370c.m50985c(signatureSheet, stepStyles, null, new Rect(0, (int) C12934j.m49514a(12.0d), 0, 0), false, 10, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m21667p(@NotNull ESignatureComponent component, @NotNull ESignature config, @Nullable StepStyles.UiStepStyle stepStyles, @NotNull ViewEnvironment viewEnvironment, @NotNull Function2<? super Boolean, ? super Bitmap, Unit> onComplete) {
        String dialogText;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        m21666k(stepStyles, viewEnvironment);
        this.currentOnCompleteListener = onComplete;
        m21665i().f21313h.m18126j();
        TextView textView = m21665i().f21315j;
        ESignature.Attributes attributes = config.getAttributes();
        textView.setText(attributes != null ? attributes.getDialogTitle() : null);
        TextView textView2 = m21665i().f21314i;
        ESignature.Attributes attributes2 = config.getAttributes();
        if (attributes2 == null || (dialogText = attributes2.getDialogText()) == null) {
            dialogText = BuildConfig.FLAVOR;
        }
        textView2.setText(dialogText);
        ESignature.ESignatureComponentStyle styles = config.getStyles();
        if (styles != null) {
            m21663g(styles);
        }
        m21665i().getRoot().postDelayed(new Runnable() { // from class: es.a2
            @Override // java.lang.Runnable
            public final void run() {
                C4512f2.m21662q(this.f18180a);
            }
        }, 100L);
    }
}

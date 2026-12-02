package p137fq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import gq.C5993c;
import kr.C7349a0;
import kr.C7350b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p058cq.C3442g;
import p217jc.C6833b;
import p571xq.C12957z;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: fq.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, m29992d2 = {"Lfq/h;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "titleText", "messageText", "positiveButtonText", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "styles", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onPositiveButtonClick", "negativeButtonText", "onNegativeButtonClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lgq/c;", "binding", "i", "(Lgq/c;)V", "rendering", "n", "(Lgq/c;Lfq/h;)V", BuildConfig.FLAVOR, "isWrappingButtons", "h", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Lgq/c;Z)V", "a", "Ljava/lang/String;", "b", "c", "d", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "e", "Lkotlin/jvm/functions/Function0;", "f", "g", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5362h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String titleText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String messageText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String positiveButtonText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final StepStyle styles;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onPositiveButtonClick;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String negativeButtonText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onNegativeButtonClick;

    public C5362h(@NotNull String titleText, @NotNull String messageText, @NotNull String positiveButtonText, @Nullable StepStyle stepStyle, @NotNull Function0<Unit> onPositiveButtonClick, @NotNull String negativeButtonText, @NotNull Function0<Unit> onNegativeButtonClick) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(onNegativeButtonClick, "onNegativeButtonClick");
        this.titleText = titleText;
        this.messageText = messageText;
        this.positiveButtonText = positiveButtonText;
        this.styles = stepStyle;
        this.onPositiveButtonClick = onPositiveButtonClick;
        this.negativeButtonText = negativeButtonText;
        this.onNegativeButtonClick = onNegativeButtonClick;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m24568j(C5362h c5362h) {
        c5362h.onNegativeButtonClick.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final void m24569k(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(3);
    }

    /* JADX INFO: renamed from: l */
    public static final void m24570l(View view) {
    }

    /* JADX INFO: renamed from: m */
    public static final void m24571m(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: o */
    public static final void m24572o(C5362h c5362h, View view) {
        c5362h.onPositiveButtonClick.invoke();
    }

    /* JADX INFO: renamed from: p */
    public static final void m24573p(C5362h c5362h, View view) {
        c5362h.onNegativeButtonClick.invoke();
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m24574q(C5993c c5993c, C5362h c5362h) {
        boolean z10 = true;
        if (c5993c.f23219f.getLineCount() > 1 || c5993c.f23220g.getLineCount() > 1) {
            PersonaMaterialButton negativeButton = c5993c.f23219f;
            Intrinsics.checkNotNullExpressionValue(negativeButton, "negativeButton");
            ViewGroup.LayoutParams layoutParams = negativeButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = c5993c.f23217d.getWidth();
            negativeButton.setLayoutParams(layoutParams);
            PersonaMaterialButton positiveButton = c5993c.f23220g;
            Intrinsics.checkNotNullExpressionValue(positiveButton, "positiveButton");
            ViewGroup.LayoutParams layoutParams2 = positiveButton.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.width = c5993c.f23217d.getWidth();
            positiveButton.setLayoutParams(layoutParams2);
            c5993c.f23217d.setReferencedIds(new int[]{c5993c.f23220g.getId(), c5993c.f23219f.getId()});
        } else {
            z10 = false;
        }
        c5362h.m24575h(c5362h.styles, c5993c, z10);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public final void m24575h(StepStyle styles, C5993c binding, boolean isWrappingButtons) {
        ButtonCancelComponentStyle buttonSecondaryStyleValue;
        ButtonSubmitComponentStyle buttonPrimaryStyleValue;
        TextBasedComponentStyle textStyleValue;
        TextBasedComponentStyle titleStyleValue;
        FrameLayout bottomSheet = binding.f23215b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        ConstraintLayout bottomSheetContent = binding.f23216c;
        Intrinsics.checkNotNullExpressionValue(bottomSheetContent, "bottomSheetContent");
        C13370c.m50985c(bottomSheet, styles, bottomSheetContent, null, false, 12, null);
        if (styles != null && (titleStyleValue = styles.getTitleStyleValue()) != null) {
            TextView title = binding.f23222i;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
        }
        if (styles != null && (textStyleValue = styles.getTextStyleValue()) != null) {
            TextView message = binding.f23218e;
            Intrinsics.checkNotNullExpressionValue(message, "message");
            C13381h0.m51043l(message, textStyleValue, null, 2, null);
        }
        if (styles != null && (buttonPrimaryStyleValue = styles.getButtonPrimaryStyleValue()) != null) {
            PersonaMaterialButton positiveButton = binding.f23220g;
            Intrinsics.checkNotNullExpressionValue(positiveButton, "positiveButton");
            C13374e.m51015h(positiveButton, buttonPrimaryStyleValue, false, !isWrappingButtons, false, 10, null);
        }
        if (styles == null || (buttonSecondaryStyleValue = styles.getButtonSecondaryStyleValue()) == null) {
            return;
        }
        PersonaMaterialButton negativeButton = binding.f23219f;
        Intrinsics.checkNotNullExpressionValue(negativeButton, "negativeButton");
        C13374e.m51015h(negativeButton, buttonSecondaryStyleValue, false, !isWrappingButtons, false, 10, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m24576i(@NotNull C5993c binding) {
        int iM49557d;
        Integer backgroundColorValue;
        Intrinsics.checkNotNullParameter(binding, "binding");
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(binding.f23215b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Function0 function0 = new Function0() { // from class: fq.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5362h.m24568j(this.f21049a);
            }
        };
        FrameLayout bottomSheet = binding.f23215b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, null, binding.f23221h);
        binding.getRoot().postDelayed(new Runnable() { // from class: fq.e
            @Override // java.lang.Runnable
            public final void run() {
                C5362h.m24569k(bottomSheetBehaviorM12472q0);
            }
        }, 100L);
        binding.f23215b.setOnClickListener(new View.OnClickListener() { // from class: fq.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5362h.m24570l(view);
            }
        });
        binding.f23221h.setOnClickListener(new View.OnClickListener() { // from class: fq.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5362h.m24571m(bottomSheetBehaviorM12472q0, view);
            }
        });
        StepStyle stepStyle = this.styles;
        if (stepStyle == null || (backgroundColorValue = stepStyle.getBackgroundColorValue()) == null) {
            Context context = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM49557d = C12957z.m49557d(context, C6833b.f26324o, null, false, 6, null);
        } else {
            iM49557d = backgroundColorValue.intValue();
        }
        binding.getRoot().setTag(C3442g.f15030a, Integer.valueOf(iM49557d));
    }

    /* JADX INFO: renamed from: n */
    public final void m24577n(@NotNull final C5993c binding, @NotNull final C5362h rendering) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        if (this.titleText.length() > 0) {
            TextView title = binding.f23222i;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C11100h.m43716e(title, this.titleText);
        } else {
            binding.f23222i.setVisibility(8);
        }
        TextView message = binding.f23218e;
        Intrinsics.checkNotNullExpressionValue(message, "message");
        C11100h.m43716e(message, this.messageText);
        binding.f23220g.setText(rendering.positiveButtonText);
        binding.f23220g.setOnClickListener(new View.OnClickListener() { // from class: fq.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5362h.m24572o(this.f21032a, view);
            }
        });
        binding.f23219f.setText(rendering.negativeButtonText);
        binding.f23219f.setOnClickListener(new View.OnClickListener() { // from class: fq.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5362h.m24573p(this.f21041a, view);
            }
        });
        PersonaMaterialButton negativeButton = binding.f23219f;
        Intrinsics.checkNotNullExpressionValue(negativeButton, "negativeButton");
        C7349a0.m30798b(negativeButton, new Function0() { // from class: fq.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5362h.m24574q(binding, this);
            }
        });
    }
}

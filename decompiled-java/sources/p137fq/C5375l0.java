package p137fq;

import android.content.Context;
import android.view.LayoutInflater;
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
import p313nn.C8789e;
import p313nn.C8816y;
import p313nn.InterfaceC8783b;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p571xq.C12957z;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: fq.l0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00000&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010)¨\u0006+"}, m29992d2 = {"Lfq/l0;", "Lnn/b;", BuildConfig.FLAVOR, "titleText", "messageText", "positiveButtonText", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "styles", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onPositiveButtonClick", "negativeButtonText", "onNegativeButtonClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lgq/c;", "binding", "l", "(Lgq/c;)V", "rendering", "Lnn/z;", "viewEnvironment", "p", "(Lgq/c;Lfq/l0;Lnn/z;)V", BuildConfig.FLAVOR, "isWrappingButtons", "k", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Lgq/c;Z)V", "a", "Ljava/lang/String;", "b", "c", "d", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "e", "Lkotlin/jvm/functions/Function0;", "f", "g", "Lnn/b0;", "h", "Lnn/b0;", "()Lnn/b0;", "viewFactory", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5375l0 implements InterfaceC8783b<C5375l0> {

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

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8784b0<C5375l0> viewFactory;

    /* JADX INFO: renamed from: fq.l0$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"fq/l0$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> f21122a;

        public a(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
            this.f21122a = bottomSheetBehavior;
        }

        /* JADX INFO: renamed from: b */
        public static final void m24614b(BottomSheetBehavior bottomSheetBehavior) {
            bottomSheetBehavior.m12495X0(3);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            final BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f21122a;
            view.postDelayed(new Runnable() { // from class: fq.k0
                @Override // java.lang.Runnable
                public final void run() {
                    C5375l0.a.m24614b(bottomSheetBehavior);
                }
            }, 100L);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: renamed from: fq.l0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C5993c> {

        /* JADX INFO: renamed from: a */
        public static final b f21123a = new b();

        public b() {
            super(3, C5993c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/permissions/databinding/Pi2RequestPermissionRationaleBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C5993c m24615d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C5993c.m26322c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C5993c invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m24615d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public C5375l0(@NotNull String titleText, @NotNull String messageText, @NotNull String positiveButtonText, @Nullable StepStyle stepStyle, @NotNull Function0<Unit> onPositiveButtonClick, @NotNull String negativeButtonText, @NotNull Function0<Unit> onNegativeButtonClick) {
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
        InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
        this.viewFactory = new C8816y(C7252d0.m30323b(C5375l0.class), b.f21123a, new Function1() { // from class: fq.b0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5375l0.m24607u(this.f21042a, (C5993c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m24600m(C5375l0 c5375l0) {
        c5375l0.onNegativeButtonClick.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final void m24601n(View view) {
    }

    /* JADX INFO: renamed from: o */
    public static final void m24602o(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m24603q(C5993c c5993c, C5375l0 c5375l0) {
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
        c5375l0.m24610k(c5375l0.styles, c5993c, z10);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final void m24604r(C5375l0 c5375l0, View view) {
        c5375l0.onPositiveButtonClick.invoke();
    }

    /* JADX INFO: renamed from: s */
    public static final void m24605s(C5375l0 c5375l0, View view) {
        c5375l0.onNegativeButtonClick.invoke();
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m24606t(C5375l0 c5375l0) {
        c5375l0.onNegativeButtonClick.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC8801k m24607u(final C5375l0 c5375l0, final C5993c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c5375l0.m24611l(it);
        return new InterfaceC8801k() { // from class: fq.c0
            @Override // p313nn.InterfaceC8801k
            /* JADX INFO: renamed from: a */
            public final void mo21782a(Object obj, ViewEnvironment viewEnvironment) {
                C5375l0.m24608v(this.f21047b, it, (C5375l0) obj, viewEnvironment);
            }
        };
    }

    /* JADX INFO: renamed from: v */
    public static final void m24608v(C5375l0 c5375l0, C5993c c5993c, C5375l0 rendering, ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Intrinsics.checkNotNull(c5993c);
        c5375l0.m24612p(c5993c, rendering, viewEnvironment);
    }

    @Override // p313nn.InterfaceC8783b
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC8784b0<C5375l0> mo24609a() {
        return this.viewFactory;
    }

    /* JADX INFO: renamed from: k */
    public final void m24610k(StepStyle styles, C5993c binding, boolean isWrappingButtons) {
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

    /* JADX INFO: renamed from: l */
    public final void m24611l(C5993c binding) {
        int iM49557d;
        Integer backgroundColorValue;
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(binding.f23215b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Function0 function0 = new Function0() { // from class: fq.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5375l0.m24600m(this.f21074a);
            }
        };
        FrameLayout bottomSheet = binding.f23215b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, null, binding.f23221h);
        binding.getRoot().addOnAttachStateChangeListener(new a(bottomSheetBehaviorM12472q0));
        binding.f23215b.setOnClickListener(new View.OnClickListener() { // from class: fq.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5375l0.m24601n(view);
            }
        });
        binding.f23221h.setOnClickListener(new View.OnClickListener() { // from class: fq.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5375l0.m24602o(bottomSheetBehaviorM12472q0, view);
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

    /* JADX INFO: renamed from: p */
    public final void m24612p(final C5993c binding, final C5375l0 rendering, ViewEnvironment viewEnvironment) {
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
        binding.f23220g.setOnClickListener(new View.OnClickListener() { // from class: fq.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5375l0.m24604r(this.f21050a, view);
            }
        });
        binding.f23219f.setText(rendering.negativeButtonText);
        binding.f23219f.setOnClickListener(new View.OnClickListener() { // from class: fq.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5375l0.m24605s(this.f21054a, view);
            }
        });
        FrameLayout bottomSheet = binding.f23215b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C8789e.m36138c(bottomSheet, new Function0() { // from class: fq.f0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5375l0.m24606t(this.f21057a);
            }
        });
        PersonaMaterialButton negativeButton = binding.f23219f;
        Intrinsics.checkNotNullExpressionValue(negativeButton, "negativeButton");
        C7349a0.m30798b(negativeButton, new Function0() { // from class: fq.g0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5375l0.m24603q(binding, this);
            }
        });
    }
}

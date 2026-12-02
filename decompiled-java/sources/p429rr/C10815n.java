package p429rr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;
import br.C1392d;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.HelpBottomSheetComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.dotsIndicator.Pi2DotsTabIndicator;
import kr.C7350b;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8789e;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rr.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JS\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001f\u001a\r\u0012\t\u0012\u00070\u001b¢\u0006\u0002\b\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010*\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00128\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b'\u0010!\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b+\u0010,*\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Lrr/n;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "contentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "styles", "Lrr/o;", "viewModel", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onDismissed", "onLaunchAction", "onSecondaryLaunchAction", "x", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Lrr/o;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onClose", BuildConfig.FLAVOR, "n", "(Lkotlin/jvm/functions/Function0;)Z", "F", "()V", "u", "a", "Landroid/view/ViewGroup;", "Lzt/h;", "Lbr/d;", "Lkotlin/jvm/internal/EnhancedNullability;", "b", "Lzt/h;", "lazyBinding", "c", "Z", "setup", "d", "Lkotlin/jvm/functions/Function0;", "currentOnDismissed", "value", "e", "t", "(Z)V", "isShowing", "r", "()Lbr/d;", "getBinding$delegate", "(Lrr/n;)Ljava/lang/Object;", "binding", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10815n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup contentView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<C1392d> lazyBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean setup;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> currentOnDismissed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isShowing;

    /* JADX INFO: renamed from: rr.n$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"rr/n$a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", BuildConfig.FLAVOR, "newState", BuildConfig.FLAVOR, "c", "(Landroid/view/View;I)V", BuildConfig.FLAVOR, "slideOffset", "b", "(Landroid/view/View;F)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends BottomSheetBehavior.AbstractC2623g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function0<Unit> f40017a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> f40018b;

        public a(Function0<Unit> function0, BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
            this.f40017a = function0;
            this.f40018b = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (newState == 5) {
                this.f40017a.invoke();
                this.f40018b.m12478F0(this);
            }
        }
    }

    public C10815n(@NotNull ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        this.lazyBinding = C13941i.m52686a(new Function0() { // from class: rr.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10815n.m42513s(this.f40002a);
            }
        });
        this.currentOnDismissed = new Function0() { // from class: rr.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10815n.m42512q();
            }
        };
    }

    /* JADX INFO: renamed from: A */
    public static final void m42491A(C10815n c10815n) {
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c10815n.m42520r().f5889d);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12495X0(3);
    }

    /* JADX INFO: renamed from: B */
    public static final void m42492B(C10815n c10815n, final Function0 function0, View view) {
        c10815n.m42519n(new Function0() { // from class: rr.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10815n.m42493C(function0);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public static final Unit m42493C(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D */
    public static final void m42494D(C10815n c10815n, final Function0 function0, View view) {
        c10815n.m42519n(new Function0() { // from class: rr.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10815n.m42495E(function0);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public static final Unit m42495E(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G */
    public static final Unit m42496G(C1392d c1392d) {
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(c1392d.f5889d);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12495X0(5);
        FrameLayout frameLayoutM7615b = c1392d.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM7615b, "getRoot(...)");
        C8789e.m36138c(frameLayoutM7615b, null);
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ boolean m42510o(C10815n c10815n, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = new Function0() { // from class: rr.a
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10815n.m42511p();
                }
            };
        }
        return c10815n.m42519n(function0);
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m42511p() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m42512q() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final C1392d m42513s(C10815n c10815n) {
        return C1392d.m7614c(LayoutInflater.from(c10815n.contentView.getContext()), c10815n.contentView, true);
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m42514v(C10815n c10815n) {
        c10815n.m42521t(false);
        c10815n.currentOnDismissed.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w */
    public static final void m42515w(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: y */
    public static final void m42516y(C10815n c10815n, View view) {
        m42510o(c10815n, null, 1, null);
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m42517z(C10815n c10815n, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Space bottomInset = c10815n.m42520r().f5888c;
        Intrinsics.checkNotNullExpressionValue(bottomInset, "bottomInset");
        ViewGroup.LayoutParams layoutParams = bottomInset.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insetsIgnoringVisibility.bottom;
        bottomInset.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F */
    public final void m42518F() {
        final C1392d c1392dM42520r = m42520r();
        if (c1392dM42520r == null) {
            return;
        }
        if (this.isShowing) {
            FrameLayout frameLayoutM7615b = c1392dM42520r.getRoot();
            Intrinsics.checkNotNullExpressionValue(frameLayoutM7615b, "getRoot(...)");
            C8789e.m36138c(frameLayoutM7615b, new Function0() { // from class: rr.l
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10815n.m42496G(c1392dM42520r);
                }
            });
        } else {
            FrameLayout frameLayoutM7615b2 = c1392dM42520r.getRoot();
            Intrinsics.checkNotNullExpressionValue(frameLayoutM7615b2, "getRoot(...)");
            C8789e.m36138c(frameLayoutM7615b2, null);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m42519n(@Nullable Function0<Unit> onClose) {
        if (!this.lazyBinding.isInitialized()) {
            return false;
        }
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m42520r().f5889d);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        if (onClose != null) {
            bottomSheetBehaviorM12472q0.m12504c0(new a(onClose, bottomSheetBehaviorM12472q0));
        }
        if (bottomSheetBehaviorM12472q0.m12533v0() == 5) {
            return false;
        }
        bottomSheetBehaviorM12472q0.m12495X0(5);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final C1392d m42520r() {
        return this.lazyBinding.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m42521t(boolean z10) {
        this.isShowing = z10;
        m42518F();
    }

    /* JADX INFO: renamed from: u */
    public final void m42522u() {
        if (this.setup) {
            return;
        }
        this.setup = true;
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m42520r().f5889d);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12497Z0(true);
        Function0 function0 = new Function0() { // from class: rr.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10815n.m42514v(this.f40000a);
            }
        };
        FrameLayout bottomSheet = m42520r().f5889d;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, m42520r().f5890e, m42520r().f5895j);
        m42520r().f5895j.setOnClickListener(new View.OnClickListener() { // from class: rr.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10815n.m42515w(bottomSheetBehaviorM12472q0, view);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public final void m42523x(@Nullable StepStyles.UiStepStyle styles, @NotNull HelpBottomSheetViewModel viewModel, @NotNull Function0<Unit> onDismissed, @Nullable final Function0<Unit> onLaunchAction, @Nullable final Function0<Unit> onSecondaryLaunchAction) {
        ButtonSubmitComponentStyle secondaryButtonStyle;
        ButtonSubmitComponentStyle launchButtonStyle;
        StepStyles.UiStepTitleComponentStyle titleStyle;
        StepStyles.StepTextBasedComponentStyleContainer base;
        TextBasedComponentStyle base2;
        Integer fillColorValue;
        Integer strokeColorValue;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDismissed, "onDismissed");
        this.currentOnDismissed = onDismissed;
        m42522u();
        m42521t(true);
        if (onLaunchAction != null) {
            m42520r().f5887b.setOnClickListener(new View.OnClickListener() { // from class: rr.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10815n.m42492B(this.f40003a, onLaunchAction, view);
                }
            });
        }
        if (onSecondaryLaunchAction != null) {
            m42520r().f5894i.setOnClickListener(new View.OnClickListener() { // from class: rr.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10815n.m42494D(this.f40005a, onSecondaryLaunchAction, view);
                }
            });
        }
        C10819r c10819r = new C10819r(viewModel.getComponentStyle());
        c10819r.m42534G(viewModel.m42528e());
        m42520r().f5897l.setAdapter(c10819r);
        Pi2DotsTabIndicator dotsIndicator = m42520r().f5892g;
        Intrinsics.checkNotNullExpressionValue(dotsIndicator, "dotsIndicator");
        if (c10819r.mo4216e() > 1) {
            dotsIndicator.setVisibility(0);
        } else {
            dotsIndicator.setVisibility(8);
        }
        if (styles != null && (strokeColorValue = styles.getStrokeColorValue()) != null) {
            dotsIndicator.setSelectedDotColor(strokeColorValue.intValue());
        }
        if (styles != null && (fillColorValue = styles.getFillColorValue()) != null) {
            dotsIndicator.setDotsColor(fillColorValue.intValue());
        }
        ViewPager2 viewPager = m42520r().f5897l;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        dotsIndicator.m17800n(viewPager);
        String strM42529f = viewModel.getTitle();
        if (strM42529f != null) {
            m42520r().f5896k.setText(strM42529f);
        }
        if (styles != null && (titleStyle = styles.getTitleStyle()) != null && (base = titleStyle.getBase()) != null && (base2 = base.getBase()) != null) {
            TextView title = m42520r().f5896k;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51042k(title, base2, C7223q0.m30234g(EnumC13375e0.Margin, EnumC13375e0.LineHeight));
        }
        if (onLaunchAction != null) {
            String strM42524a = viewModel.getButtonText();
            if (strM42524a != null) {
                m42520r().f5887b.setText(strM42524a);
            }
            HelpBottomSheetComponentStyle helpBottomSheetComponentStyleM42525b = viewModel.getComponentStyle();
            if (helpBottomSheetComponentStyleM42525b != null && (launchButtonStyle = helpBottomSheetComponentStyleM42525b.getLaunchButtonStyle()) != null) {
                MaterialButton actionButton = m42520r().f5887b;
                Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
                C13374e.m51015h(actionButton, launchButtonStyle, false, false, true, 6, null);
            }
            m42520r().f5887b.setVisibility(0);
        } else {
            m42520r().f5887b.setVisibility(8);
        }
        if (onSecondaryLaunchAction == null || viewModel.getSecondaryButtonActionComponentName() == null) {
            m42520r().f5894i.setVisibility(8);
        } else {
            String strM42527d = viewModel.getSecondaryButtonText();
            if (strM42527d != null) {
                m42520r().f5894i.setText(strM42527d);
            }
            HelpBottomSheetComponentStyle helpBottomSheetComponentStyleM42525b2 = viewModel.getComponentStyle();
            if (helpBottomSheetComponentStyleM42525b2 != null && (secondaryButtonStyle = helpBottomSheetComponentStyleM42525b2.getSecondaryButtonStyle()) != null) {
                MaterialButton secondaryActionButton = m42520r().f5894i;
                Intrinsics.checkNotNullExpressionValue(secondaryActionButton, "secondaryActionButton");
                C13374e.m51015h(secondaryActionButton, secondaryButtonStyle, false, false, true, 6, null);
            }
            m42520r().f5894i.setVisibility(0);
        }
        m42520r().f5891f.setOnClickListener(new View.OnClickListener() { // from class: rr.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10815n.m42516y(this.f40007a, view);
            }
        });
        LinearLayout bottomSheetContent = m42520r().f5890e;
        Intrinsics.checkNotNullExpressionValue(bottomSheetContent, "bottomSheetContent");
        C13370c.m50985c(bottomSheetContent, styles, null, null, true, 6, null);
        Space bottomInset = m42520r().f5888c;
        Intrinsics.checkNotNullExpressionValue(bottomInset, "bottomInset");
        C7355g.m30814g(bottomInset, new Function1() { // from class: rr.j
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10815n.m42517z(this.f40008a, (WindowInsetsCompat) obj);
            }
        });
        m42520r().getRoot().postDelayed(new Runnable() { // from class: rr.k
            @Override // java.lang.Runnable
            public final void run() {
                C10815n.m42491A(this.f40009a);
            }
        }, 100L);
    }
}

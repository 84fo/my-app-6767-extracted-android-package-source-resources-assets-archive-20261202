package p460tp;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p637lifecycle.InterfaceC0716s;
import as.C0934d;
import com.airbnb.lottie.LottieAnimationView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import cr.AbstractC3443a;
import np.AbstractC8929a0;
import np.C8945i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.AbstractC3979m0;
import p089e.C3985p0;
import p151g7.InterfaceC5745o0;
import p183i.C6366a;
import p217jc.C6833b;
import p226jq.C6904a;
import p227jr.C6913a;
import p289m7.C7894e;
import p367pp.C10101g;
import p369pu.InterfaceC10125n;
import p472u7.C11671b;
import p472u7.InterfaceC11674e;
import p510vp.C12318u0;
import p571xq.C12957z;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tp.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r*\u0001\u001c\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u0011*\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\t2\b\b\u0001\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00104\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, m29992d2 = {"Ltp/f;", "Lcr/a;", "Lpp/g;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lvp/u0;", "model", "s2", "(Lvp/u0;)V", "Landroid/content/Context;", BuildConfig.FLAVOR, "attrColor", "Landroid/util/TypedValue;", "typedValue", BuildConfig.FLAVOR, "resolveRefs", "m2", "(Landroid/content/Context;ILandroid/util/TypedValue;Z)I", "animationResId", "w2", "(I)V", "tp/f$c", "j0", "Ltp/f$c;", "onBackPressedCallback", "Lkotlin/Function0;", "k0", "Lkotlin/jvm/functions/Function0;", "onBackPressHandler", "l0", "Ljava/lang/Integer;", "currentAnimationRes", "m0", "Lvp/u0;", "currentModel", "Ljr/a;", "n0", "Ljr/a;", "p2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "o2", "()Ljava/lang/Integer;", "customAnimation", "o0", "b", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11457f extends AbstractC3443a<C10101g> {

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final c onBackPressedCallback;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onBackPressHandler;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    @Nullable
    public Integer currentAnimationRes;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public C12318u0 currentModel;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: tp.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C10101g> {

        /* JADX INFO: renamed from: a */
        public static final a f42094a = new a();

        public a() {
            super(3, C10101g.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/internal/databinding/Pi2InquiryInitializingBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C10101g m44674d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C10101g.m40295c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C10101g invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m44674d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: tp.f$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Ltp/f$b;", BuildConfig.FLAVOR, "<init>", "()V", "Ltp/f;", "a", "()Ltp/f;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C11457f m44675a() {
            return new C11457f();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: tp.f$c */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"tp/f$c", "Le/m0;", BuildConfig.FLAVOR, "handleOnBackPressed", "()V", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends AbstractC3979m0 {
        public c() {
            super(false);
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            Function0 function0 = C11457f.this.onBackPressHandler;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public C11457f() {
        super(a.f42094a);
        this.onBackPressedCallback = new c();
    }

    /* JADX INFO: renamed from: n2 */
    public static /* synthetic */ int m44663n2(C11457f c11457f, Context context, int i10, TypedValue typedValue, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return c11457f.m44669m2(context, i10, typedValue, z10);
    }

    /* JADX INFO: renamed from: q2 */
    public static final Integer m44664q2(C11457f c11457f, View view, C11671b c11671b) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(m44663n2(c11457f, context, C6833b.f26322m, null, false, 6, null));
    }

    /* JADX INFO: renamed from: r2 */
    public static final Integer m44665r2(C11457f c11457f, View view, C11671b c11671b) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(m44663n2(c11457f, context, C6366a.f24286z, null, false, 6, null));
    }

    /* JADX INFO: renamed from: t2 */
    public static final Integer m44666t2(int i10, C11671b c11671b) {
        return Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: u2 */
    public static final Integer m44667u2(int i10, C11671b c11671b) {
        return Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: v2 */
    public static final Unit m44668v2(AbstractC8929a0.a aVar) {
        aVar.m36616a().invoke();
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        Integer numM44670o2 = m44670o2();
        LottieAnimationView animationviewInquiryInitializingspinner = ((C10101g) m50977b2()).f37927b;
        Intrinsics.checkNotNullExpressionValue(animationviewInquiryInitializingspinner, "animationviewInquiryInitializingspinner");
        if (numM44670o2 != null) {
            m44673w2(numM44670o2.intValue());
            animationviewInquiryInitializingspinner.m9156x();
        } else {
            animationviewInquiryInitializingspinner.m9144l(new C7894e("**"), InterfaceC5745o0.f22718b, new InterfaceC11674e() { // from class: tp.a
                @Override // p472u7.InterfaceC11674e
                /* JADX INFO: renamed from: a */
                public final Object mo44656a(C11671b c11671b) {
                    return C11457f.m44664q2(this.f42081a, view, c11671b);
                }
            });
            animationviewInquiryInitializingspinner.m9144l(new C7894e("**"), InterfaceC5745o0.f22717a, new InterfaceC11674e() { // from class: tp.b
                @Override // p472u7.InterfaceC11674e
                /* JADX INFO: renamed from: a */
                public final Object mo44656a(C11671b c11671b) {
                    return C11457f.m44665r2(this.f42083a, view, c11671b);
                }
            });
        }
        C3985p0 c3985p0Mo20180P = m23448H1().mo20180P();
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        c3985p0Mo20180P.m20216d(interfaceC0716sM23504k0, this.onBackPressedCallback);
        C12318u0 c12318u0 = this.currentModel;
        if (c12318u0 != null) {
            m44672s2(c12318u0);
        }
    }

    /* JADX INFO: renamed from: m2 */
    public final int m44669m2(Context context, int i10, TypedValue typedValue, boolean z10) {
        context.getTheme().resolveAttribute(i10, typedValue, z10);
        return typedValue.data;
    }

    /* JADX INFO: renamed from: o2 */
    public final Integer m44670o2() {
        Context contextMo17065v = mo17065v();
        if (contextMo17065v != null) {
            return C12957z.m49559f(contextMo17065v, C6904a.f27195n, null, false, 6, null);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: p2 */
    public final C6913a m44671p2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s2 */
    public final void m44672s2(@NotNull C12318u0 model) {
        C11457f c11457f;
        int iM44663n2;
        Integer backgroundColorValue;
        Intrinsics.checkNotNullParameter(model, "model");
        this.currentModel = model;
        if (m50979d2()) {
            ConstraintLayout root = ((C10101g) m50977b2()).getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final AbstractC8929a0.a inquiryLoadingScreen = model.getInquiryLoadingScreen();
            Integer numM44670o2 = m44670o2();
            if (inquiryLoadingScreen.getUseBasicSpinner() && numM44670o2 == null) {
                m44673w2(C8945i0.f34144a);
                ((C10101g) m50977b2()).f37927b.setScaleX(0.5f);
                ((C10101g) m50977b2()).f37927b.setScaleY(0.5f);
            }
            if (inquiryLoadingScreen.getUseBasicSpinner()) {
                Context context = root.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Integer numM49559f = C12957z.m49559f(context, C6904a.f27194m, null, false, 6, null);
                if (numM49559f != null) {
                    root.setBackgroundResource(numM49559f.intValue());
                }
            }
            StepStyle styles = inquiryLoadingScreen.getStyles();
            if (styles == null || (backgroundColorValue = styles.getBackgroundColorValue()) == null) {
                Context context2 = root.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c11457f = this;
                iM44663n2 = m44663n2(c11457f, context2, R.attr.colorBackground, null, false, 6, null);
            } else {
                iM44663n2 = backgroundColorValue.intValue();
                c11457f = this;
            }
            C6913a c6913aM44671p2 = m44671p2();
            Context context3 = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c6913aM44671p2.m29014a(context3, iM44663n2);
            StepStyle styles2 = inquiryLoadingScreen.getStyles();
            if (styles2 != null) {
                Integer backgroundColorValue2 = styles2.getBackgroundColorValue();
                if (backgroundColorValue2 != null) {
                    root.setBackgroundColor(backgroundColorValue2.intValue());
                }
                Context context4 = root.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                Drawable drawableM5446a = C0934d.m5446a(styles2, context4);
                if (drawableM5446a != null) {
                    root.setBackground(drawableM5446a);
                }
                if (numM44670o2 == null) {
                    Integer fillColorValue = styles2.getFillColorValue();
                    if (fillColorValue != null) {
                        final int iIntValue = fillColorValue.intValue();
                        ((C10101g) m50977b2()).f37927b.m9144l(new C7894e("**"), InterfaceC5745o0.f22717a, new InterfaceC11674e() { // from class: tp.c
                            @Override // p472u7.InterfaceC11674e
                            /* JADX INFO: renamed from: a */
                            public final Object mo44656a(C11671b c11671b) {
                                return C11457f.m44667u2(iIntValue, c11671b);
                            }
                        });
                    }
                    Integer strokeColorValue = styles2.getStrokeColorValue();
                    if (strokeColorValue != null) {
                        final int iIntValue2 = strokeColorValue.intValue();
                        ((C10101g) m50977b2()).f37927b.m9144l(new C7894e("**"), InterfaceC5745o0.f22718b, new InterfaceC11674e() { // from class: tp.d
                            @Override // p472u7.InterfaceC11674e
                            /* JADX INFO: renamed from: a */
                            public final Object mo44656a(C11671b c11671b) {
                                return C11457f.m44666t2(iIntValue2, c11671b);
                            }
                        });
                    }
                }
            }
            c11457f.onBackPressedCallback.setEnabled(true);
            c11457f.onBackPressHandler = new Function0() { // from class: tp.e
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11457f.m44668v2(inquiryLoadingScreen);
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w2 */
    public final void m44673w2(int animationResId) {
        Integer num = this.currentAnimationRes;
        if (num != null && num.intValue() == animationResId) {
            return;
        }
        this.currentAnimationRes = Integer.valueOf(animationResId);
        LottieAnimationView lottieAnimationView = ((C10101g) m50977b2()).f37927b;
        lottieAnimationView.m9145m();
        lottieAnimationView.setMinFrame(0);
        lottieAnimationView.setAnimation(animationResId);
        lottieAnimationView.m9154v();
    }
}

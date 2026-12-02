package p346or;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import br.C1389a;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import java.util.List;
import java.util.Map;
import kr.C7350b;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8789e;
import p313nn.C8816y;
import p313nn.InterfaceC8783b;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p397qr.InterfaceC10529x5;
import p438s5.InterfaceC10880a;
import p571xq.C12928g;
import p603yr.C13370c;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: or.s, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00050\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R2\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R \u0010C\u001a\b\u0012\u0004\u0012\u00020\u00000@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\b&\u0010B¨\u0006D"}, m29992d2 = {"Lor/s;", "Lnn/b;", "Lor/i;", "uiScreen", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", BuildConfig.FLAVOR, "componentNamesToActions", "Lkotlin/Function0;", "onCancelled", "cancelButtonName", BuildConfig.FLAVOR, "hideWhenTappedOutside", "<init>", "(Lor/i;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Z)V", "Landroid/view/ViewGroup;", "container", "k", "(Landroid/view/ViewGroup;)V", "Lbr/a;", "binding", "rendering", "l", "(Lbr/a;Lor/s;)V", "j", "()V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lor/i;", "b", "Ljava/util/List;", "c", "Lkotlin/jvm/functions/Function0;", "d", "Ljava/lang/String;", "e", "Z", "Lor/j;", "f", "Lor/j;", "i", "()Lor/j;", "setUiScreenGenerationResult", "(Lor/j;)V", "uiScreenGenerationResult", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "g", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "h", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBottomSheetBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "bottomSheetBehavior", "Lnn/b0;", "Lnn/b0;", "()Lnn/b0;", "viewFactory", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class UiStepBottomSheet implements InterfaceC8783b<UiStepBottomSheet> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UiComponentScreen uiScreen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> componentNamesToActions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onCancelled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String cancelButtonName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean hideWhenTappedOutside;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C9774j uiScreenGenerationResult;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public BottomSheetBehavior<?> bottomSheetBehavior;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8784b0<UiStepBottomSheet> viewFactory;

    /* JADX INFO: renamed from: or.s$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"or/s$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1389a f36864a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BottomSheetBehavior<?> f36865b;

        public a(C1389a c1389a, BottomSheetBehavior<?> bottomSheetBehavior) {
            this.f36864a = c1389a;
            this.f36865b = bottomSheetBehavior;
        }

        /* JADX INFO: renamed from: b */
        public static final void m39160b(BottomSheetBehavior bottomSheetBehavior) {
            bottomSheetBehavior.m12495X0(3);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Context context = this.f36864a.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C12928g.m49499d(context);
            final BottomSheetBehavior<?> bottomSheetBehavior = this.f36865b;
            view.postDelayed(new Runnable() { // from class: or.r
                @Override // java.lang.Runnable
                public final void run() {
                    UiStepBottomSheet.a.m39160b(bottomSheetBehavior);
                }
            }, 100L);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: renamed from: or.s$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0003\u0018\u0001*\u00020\u0002\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"Ls5/a;", "BindingT", BuildConfig.FLAVOR, "RenderingT", "binding", "Lnn/k;", "a", "(Ls5/a;)Lnn/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class b extends AbstractC7267m implements Function1<C1389a, InterfaceC8801k<UiStepBottomSheet>> {

        /* JADX INFO: renamed from: or.s$b$a */
        @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0003\u0018\u0001*\u00020\u0002\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"Ls5/a;", "BindingT", BuildConfig.FLAVOR, "RenderingT", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Lnn/z;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        public static final class a<RenderingT> implements InterfaceC8801k {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC10880a f36867b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ UiStepBottomSheet f36868c;

            public a(InterfaceC10880a interfaceC10880a, UiStepBottomSheet uiStepBottomSheet) {
                this.f36867b = interfaceC10880a;
                this.f36868c = uiStepBottomSheet;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p313nn.InterfaceC8801k
            /* JADX INFO: renamed from: a */
            public final void mo21782a(@NotNull RenderingT rendering, @NotNull ViewEnvironment viewEnvironment) {
                Intrinsics.checkNotNullParameter(rendering, "rendering");
                Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
                C1389a c1389a = (C1389a) this.f36867b;
                UiStepBottomSheet uiStepBottomSheet = this.f36868c;
                Intrinsics.checkNotNull(c1389a);
                uiStepBottomSheet.m39158l(c1389a, (UiStepBottomSheet) rendering);
            }
        }

        public b() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8801k<UiStepBottomSheet> invoke(@NotNull C1389a binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            return new a(binding, UiStepBottomSheet.this);
        }
    }

    /* JADX INFO: renamed from: or.s$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C1389a> {

        /* JADX INFO: renamed from: a */
        public static final c f36869a = new c();

        public c() {
            super(3, C1389a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepBottomSheetBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C1389a m39162d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C1389a.m7606c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C1389a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m39162d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiStepBottomSheet(@NotNull UiComponentScreen uiScreen, @NotNull List<? extends Pair<String, ? extends Function1<? super InterfaceC10529x5, Unit>>> componentNamesToActions, @NotNull Function0<Unit> onCancelled, @Nullable String str, boolean z10) {
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        Intrinsics.checkNotNullParameter(componentNamesToActions, "componentNamesToActions");
        Intrinsics.checkNotNullParameter(onCancelled, "onCancelled");
        this.uiScreen = uiScreen;
        this.componentNamesToActions = componentNamesToActions;
        this.onCancelled = onCancelled;
        this.cancelButtonName = str;
        this.hideWhenTappedOutside = z10;
        InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
        this.viewFactory = new C8816y(C7252d0.m30323b(UiStepBottomSheet.class), c.f36869a, new b());
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m39148m(UiStepBottomSheet uiStepBottomSheet) {
        uiStepBottomSheet.onCancelled.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final void m39149n(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(3);
    }

    /* JADX INFO: renamed from: o */
    public static final void m39150o(Function1 function1, ComponentView componentView, View view) {
        function1.invoke(componentView.m39122c());
    }

    /* JADX INFO: renamed from: p */
    public static final void m39151p(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m39152q(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(5);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final void m39153r(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    @Override // p313nn.InterfaceC8783b
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC8784b0<UiStepBottomSheet> mo24609a() {
        return this.viewFactory;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiStepBottomSheet)) {
            return false;
        }
        UiStepBottomSheet uiStepBottomSheet = (UiStepBottomSheet) other;
        return Intrinsics.m30301c(this.uiScreen, uiStepBottomSheet.uiScreen) && Intrinsics.m30301c(this.componentNamesToActions, uiStepBottomSheet.componentNamesToActions) && Intrinsics.m30301c(this.onCancelled, uiStepBottomSheet.onCancelled) && Intrinsics.m30301c(this.cancelButtonName, uiStepBottomSheet.cancelButtonName) && this.hideWhenTappedOutside == uiStepBottomSheet.hideWhenTappedOutside;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final BottomSheetBehavior<?> m39154h() {
        return this.bottomSheetBehavior;
    }

    public int hashCode() {
        int iHashCode = ((((this.uiScreen.hashCode() * 31) + this.componentNamesToActions.hashCode()) * 31) + this.onCancelled.hashCode()) * 31;
        String str = this.cancelButtonName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hideWhenTappedOutside);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C9774j getUiScreenGenerationResult() {
        return this.uiScreenGenerationResult;
    }

    /* JADX INFO: renamed from: j */
    public final void m39156j() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m12495X0(5);
        }
        this.bottomSheetBehavior = null;
    }

    /* JADX INFO: renamed from: k */
    public final void m39157k(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.bottomSheetBehavior != null) {
            return;
        }
        C1389a c1389aM7606c = C1389a.m7606c(LayoutInflater.from(container.getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(c1389aM7606c, "inflate(...)");
        m39158l(c1389aM7606c, this);
        container.removeAllViews();
        container.addView(c1389aM7606c.getRoot());
    }

    /* JADX INFO: renamed from: l */
    public final void m39158l(@NotNull C1389a binding, @NotNull final UiStepBottomSheet rendering) {
        View viewM39123d;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        ViewGroup.LayoutParams layoutParams = binding.f5872b.getLayoutParams();
        Intrinsics.m30302d(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.AbstractC0325c abstractC0325cM1874f = ((CoordinatorLayout.C0328f) layoutParams).m1874f();
        Intrinsics.m30302d(abstractC0325cM1874f, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
        final BottomSheetBehavior<?> bottomSheetBehavior = (BottomSheetBehavior) abstractC0325cM1874f;
        if (!C7355g.m30813f()) {
            CoordinatorLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C7355g.m30811d(root, false, false, false, false, 14, null);
        }
        Function0 function0 = new Function0() { // from class: or.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UiStepBottomSheet.m39148m(this.f36848a);
            }
        };
        ConstraintLayout bottomSheet = binding.f5872b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehavior, function0, bottomSheet, binding.f5874d, binding.f5875e);
        this.bottomSheetBehavior = bottomSheetBehavior;
        if (binding.getRoot().isAttachedToWindow()) {
            Context context = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C12928g.m49499d(context);
            binding.getRoot().postDelayed(new Runnable() { // from class: or.m
                @Override // java.lang.Runnable
                public final void run() {
                    UiStepBottomSheet.m39149n(bottomSheetBehavior);
                }
            }, 100L);
        } else {
            binding.getRoot().addOnAttachStateChangeListener(new a(binding, bottomSheetBehavior));
        }
        Context context2 = binding.getRoot().getContext();
        C9786v c9786v = C9786v.f36872a;
        Intrinsics.checkNotNull(context2);
        C9774j c9774jM39166h = C9786v.m39166h(c9786v, context2, this.uiScreen, false, true, false, 16, null);
        this.uiScreenGenerationResult = c9774jM39166h;
        binding.f5873c.addView(c9774jM39166h.getContentView());
        Map<String, ComponentView> mapM39141a = c9774jM39166h.getViewBindings().m39141a();
        for (Pair<String, Function1<InterfaceC10529x5, Unit>> pair : this.componentNamesToActions) {
            String strM30000c = pair.m30000c();
            final Function1<InterfaceC10529x5, Unit> function1M30001d = pair.m30001d();
            final ComponentView componentView = mapM39141a.get(strM30000c);
            if (componentView != null) {
                componentView.m39123d().setOnClickListener(new View.OnClickListener() { // from class: or.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UiStepBottomSheet.m39150o(function1M30001d, componentView, view);
                    }
                });
            }
        }
        ComponentView componentView2 = mapM39141a.get(this.cancelButtonName);
        if (componentView2 != null && (viewM39123d = componentView2.m39123d()) != null) {
            viewM39123d.setOnClickListener(new View.OnClickListener() { // from class: or.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UiStepBottomSheet.m39151p(bottomSheetBehavior, view);
                }
            });
        }
        ConstraintLayout bottomSheet2 = binding.f5872b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet2, "bottomSheet");
        C8789e.m36138c(bottomSheet2, new Function0() { // from class: or.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UiStepBottomSheet.m39152q(bottomSheetBehavior);
            }
        });
        if (rendering.hideWhenTappedOutside) {
            binding.f5875e.setOnClickListener(new View.OnClickListener() { // from class: or.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UiStepBottomSheet.m39153r(bottomSheetBehavior, view);
                }
            });
        } else {
            binding.f5875e.setOnClickListener(null);
        }
        NestedScrollView contentScrollView = binding.f5874d;
        Intrinsics.checkNotNullExpressionValue(contentScrollView, "contentScrollView");
        StepStyles.UiStepStyle styles = this.uiScreen.getStyles();
        FrameLayout contentContainer = binding.f5873c;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        C13370c.m50985c(contentScrollView, styles, contentContainer, null, false, 12, null);
    }

    @NotNull
    public String toString() {
        return "UiStepBottomSheet(uiScreen=" + this.uiScreen + ", componentNamesToActions=" + this.componentNamesToActions + ", onCancelled=" + this.onCancelled + ", cancelButtonName=" + this.cancelButtonName + ", hideWhenTappedOutside=" + this.hideWhenTappedOutside + ")";
    }

    public /* synthetic */ UiStepBottomSheet(UiComponentScreen uiComponentScreen, List list, Function0 function0, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uiComponentScreen, list, function0, str, (i10 & 16) != 0 ? true : z10);
    }
}

package no;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import java.util.List;
import java.util.Map;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8783b;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p346or.C9774j;
import p346or.C9786v;
import p346or.ComponentView;
import p346or.UiComponentScreen;
import p346or.UiStepBottomSheet;
import p369pu.InterfaceC10125n;
import p397qr.InterfaceC10529x5;
import p572xr.C12960c;
import p603yr.C13389p;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: no.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B}\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012$\u0010\u000b\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00060\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R5\u0010\u000b\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00060\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b$\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u00108\u001a\u0004\b9\u0010:R&\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00000;8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b?\u0010@\u001a\u0004\b \u0010>¨\u0006B"}, m29992d2 = {"Lno/j;", "Lnn/b;", "Lno/u2$d;", "Lor/i;", "uiScreen", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", BuildConfig.FLAVOR, "componentNamesToActions", "Lir/a;", "navigationState", "Lkotlin/Function0;", "onBack", "onCancel", "Lor/s;", "bottomSheet", "navBarTitle", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "<init>", "(Lor/i;Ljava/util/List;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lor/s;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;)V", "Lbr/b;", "binding", "rendering", BuildConfig.FLAVOR, "Lor/a;", "componentNameToComponentView", "h", "(Lbr/b;Lno/j;Ljava/util/Map;)V", "a", "Lor/i;", "g", "()Lor/i;", "b", "Ljava/util/List;", "getComponentNamesToActions", "()Ljava/util/List;", "c", "Lir/a;", "getNavigationState", "()Lir/a;", "d", "Lkotlin/jvm/functions/Function0;", "getOnBack", "()Lkotlin/jvm/functions/Function0;", "e", "getOnCancel", "f", "Lor/s;", "()Lor/s;", "Ljava/lang/String;", "getNavBarTitle", "()Ljava/lang/String;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "Lnn/b0;", "i", "Lnn/b0;", "()Lnn/b0;", "getViewFactory$annotations", "()V", "viewFactory", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8860j implements InterfaceC8783b<C8860j>, C8907u2.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UiComponentScreen uiScreen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> componentNamesToActions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C6663a navigationState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onCancel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final UiStepBottomSheet bottomSheet;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String navBarTitle;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final StepStyles.DocumentStepStyle styles;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8784b0<C8860j> viewFactory;

    /* JADX INFO: renamed from: no.j$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C1390b> {

        /* JADX INFO: renamed from: a */
        public static final a f33737a = new a();

        public a() {
            super(3, C1390b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C1390b m36258d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C1390b.m7609c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C1390b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m36258d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: no.j$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements Function1<C1390b, InterfaceC8801k<C8860j>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ UiComponentScreen f33738a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function2 f33739b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f33740c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f33741d;

        /* JADX INFO: renamed from: no.j$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<RenderingT> implements InterfaceC8801k {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ UiComponentScreen f33742b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C1390b f33743c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC10125n f33744d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C9774j f33745e;

            public a(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
                this.f33742b = uiComponentScreen;
                this.f33743c = c1390b;
                this.f33744d = interfaceC10125n;
                this.f33745e = c9774j;
            }

            @Override // p313nn.InterfaceC8801k
            /* JADX INFO: renamed from: a */
            public final void mo21782a(RenderingT rendering, ViewEnvironment viewEnvironment) {
                Intrinsics.checkNotNullParameter(rendering, "rendering");
                Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
                Integer numM39133i = this.f33742b.m39133i();
                if (numM39133i != null) {
                    C1390b c1390b = this.f33743c;
                    int iIntValue = numM39133i.intValue();
                    c1390b.getRoot().setBackgroundColor(iIntValue);
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C6915c.m29019b(viewEnvironment, context, iIntValue);
                }
                UiComponentScreen uiComponentScreen = this.f33742b;
                Context context2 = this.f33743c.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
                if (drawableM39131a != null) {
                    C1390b c1390b2 = this.f33743c;
                    c1390b2.getRoot().setBackground(drawableM39131a);
                    c1390b2.f5879d.setBackgroundColor(0);
                }
                InterfaceC10125n interfaceC10125n = this.f33744d;
                C1390b c1390b3 = this.f33743c;
                Intrinsics.checkNotNull(c1390b3);
                interfaceC10125n.invoke(c1390b3, rendering, this.f33745e.getViewBindings().m39141a());
            }
        }

        public b(UiComponentScreen uiComponentScreen, Function2 function2, boolean z10, InterfaceC10125n interfaceC10125n) {
            this.f33738a = uiComponentScreen;
            this.f33739b = function2;
            this.f33740c = z10;
            this.f33741d = interfaceC10125n;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8801k<C8860j> invoke(C1390b binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            return new a(this.f33738a, binding, this.f33741d, C9786v.f36872a.m39174l(binding, this.f33738a, this.f33739b, this.f33740c));
        }
    }

    /* JADX INFO: renamed from: no.j$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements InterfaceC10125n<C1390b, C8860j, Map<String, ? extends ComponentView>, Unit> {
        public c(Object obj) {
            super(3, obj, C8860j.class, "showRendering", "showRendering$document_release(Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;Lcom/withpersona/sdk2/inquiry/document/DocumentInstructionsView;Ljava/util/Map;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m36260d(C1390b p8, C8860j p10, Map<String, ComponentView> p11) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            ((C8860j) this.receiver).m36257h(p8, p10, p11);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C1390b c1390b, C8860j c8860j, Map<String, ? extends ComponentView> map) {
            m36260d(c1390b, c8860j, map);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8860j(@NotNull UiComponentScreen uiScreen, @NotNull List<? extends Pair<String, ? extends Function1<? super InterfaceC10529x5, Unit>>> componentNamesToActions, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable UiStepBottomSheet uiStepBottomSheet, @Nullable String str, @Nullable StepStyles.DocumentStepStyle documentStepStyle) {
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        Intrinsics.checkNotNullParameter(componentNamesToActions, "componentNamesToActions");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        this.uiScreen = uiScreen;
        this.componentNamesToActions = componentNamesToActions;
        this.navigationState = navigationState;
        this.onBack = onBack;
        this.onCancel = onCancel;
        this.bottomSheet = uiStepBottomSheet;
        this.navBarTitle = str;
        this.styles = documentStepStyle;
        C9786v c9786v = C9786v.f36872a;
        Function2 function2 = new Function2() { // from class: no.i
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C8860j.m36254l((C1390b) obj, (Map) obj2);
            }
        };
        c cVar = new c(this);
        InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
        this.viewFactory = new C8816y(C7252d0.m30323b(C8860j.class), a.f33737a, new b(uiScreen, function2, true, cVar));
    }

    /* JADX INFO: renamed from: i */
    public static final void m36251i(Function1 function1, ComponentView componentView, View view) {
        function1.invoke(componentView.m39122c());
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m36252j(C8860j c8860j) {
        c8860j.onBack.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m36253k(C8860j c8860j) {
        c8860j.onCancel.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m36254l(C1390b binding, Map map) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
        return Unit.f28062a;
    }

    @Override // p313nn.InterfaceC8783b
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC8784b0<C8860j> mo24609a() {
        return this.viewFactory;
    }

    @Override // no.C8907u2.d
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public UiStepBottomSheet getBottomSheet() {
        return this.bottomSheet;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final UiComponentScreen getUiScreen() {
        return this.uiScreen;
    }

    /* JADX INFO: renamed from: h */
    public final void m36257h(@NotNull C1390b binding, @NotNull final C8860j rendering, @NotNull Map<String, ComponentView> componentNameToComponentView) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(componentNameToComponentView, "componentNameToComponentView");
        for (Pair<String, Function1<InterfaceC10529x5, Unit>> pair : this.componentNamesToActions) {
            String strM30000c = pair.m30000c();
            final Function1<InterfaceC10529x5, Unit> function1M30001d = pair.m30001d();
            final ComponentView componentView = componentNameToComponentView.get(strM30000c);
            if (componentView != null) {
                componentView.m39123d().setOnClickListener(new View.OnClickListener() { // from class: no.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C8860j.m36251i(function1M30001d, componentView, view);
                    }
                });
            }
        }
        C6663a c6663a = rendering.navigationState;
        Function0 function0 = new Function0() { // from class: no.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8860j.m36252j(this.f33704a);
            }
        };
        Function0 function1 = new Function0() { // from class: no.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8860j.m36253k(this.f33711a);
            }
        };
        Pi2NavigationBar navigationBar = binding.f5880e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.DocumentStepStyle documentStepStyle = rendering.styles;
        Rect rectM43719h = documentStepStyle != null ? C11100h.m43719h(documentStepStyle) : null;
        String str = rendering.navBarTitle;
        StepStyles.DocumentStepStyle documentStepStyle2 = rendering.styles;
        C12960c.m49565e(c6663a, function0, function1, null, navigationBar, root, rectM43719h, str, documentStepStyle2 != null ? documentStepStyle2.getNavBarTitleStyleValue() : null, 8, null);
        FrameLayout contentContainer = binding.f5877b;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        C13389p.m51061b(contentContainer, rendering.styles, false, false, 6, null);
    }

    public /* synthetic */ C8860j(UiComponentScreen uiComponentScreen, List list, C6663a c6663a, Function0 function0, Function0 function1, UiStepBottomSheet uiStepBottomSheet, String str, StepStyles.DocumentStepStyle documentStepStyle, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uiComponentScreen, list, c6663a, function0, function1, (i10 & 32) != 0 ? null : uiStepBottomSheet, (i10 & 64) != 0 ? null : str, (i10 & Barcode.FORMAT_ITF) != 0 ? null : documentStepStyle);
    }
}

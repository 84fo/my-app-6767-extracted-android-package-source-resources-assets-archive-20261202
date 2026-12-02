package p279lp;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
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
import p369pu.InterfaceC10125n;
import p397qr.ActionButtonComponent;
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
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: lp.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012$\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e0\f0\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00002\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R5\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e0\f0\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u0012\u00109R&\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00000:8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b>\u0010?\u001a\u0004\b%\u0010=¨\u0006A"}, m29992d2 = {"Llp/m;", "Lnn/b;", "Landroid/os/Parcelable;", "Lor/i;", "uiScreen", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", "componentNameToAction", BuildConfig.FLAVOR, "isLoading", "<init>", "(Lor/i;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/List;Z)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/b;", "binding", "rendering", BuildConfig.FLAVOR, "Lor/a;", "componentNameToComponentView", "l", "(Lbr/b;Llp/m;Ljava/util/Map;)V", "a", "Lor/i;", "getUiScreen", "()Lor/i;", "b", "Lir/a;", "getNavigationState", "()Lir/a;", "c", "Lkotlin/jvm/functions/Function0;", "getOnBack", "()Lkotlin/jvm/functions/Function0;", "d", "getOnCancel", "e", "Ljava/util/List;", "getComponentNameToAction", "()Ljava/util/List;", "f", "Z", "()Z", "Lnn/b0;", "g", "Lnn/b0;", "()Lnn/b0;", "getViewFactory$annotations", "()V", "viewFactory", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7660m implements InterfaceC8783b<C7660m>, Parcelable {

    @NotNull
    public static final Parcelable.Creator<C7660m> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UiComponentScreen uiScreen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6663a navigationState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBack;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onCancel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> componentNameToAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isLoading;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8784b0<C7660m> viewFactory;

    /* JADX INFO: renamed from: lp.m$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Parcelable.Creator<C7660m> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7660m createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            UiComponentScreen uiComponentScreen = (UiComponentScreen) parcel.readParcelable(C7660m.class.getClassLoader());
            C6663a c6663a = (C6663a) parcel.readParcelable(C7660m.class.getClassLoader());
            Function0 function0 = (Function0) parcel.readSerializable();
            Function0 function1 = (Function0) parcel.readSerializable();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(parcel.readSerializable());
            }
            return new C7660m(uiComponentScreen, c6663a, function0, function1, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C7660m[] newArray(int i10) {
            return new C7660m[i10];
        }
    }

    /* JADX INFO: renamed from: lp.m$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C1390b> {

        /* JADX INFO: renamed from: a */
        public static final b f29183a = new b();

        public b() {
            super(3, C1390b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C1390b m31683d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C1390b.m7609c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C1390b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m31683d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: lp.m$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Function1<C1390b, InterfaceC8801k<C7660m>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ UiComponentScreen f29184a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function2 f29185b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f29186c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f29187d;

        /* JADX INFO: renamed from: lp.m$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<RenderingT> implements InterfaceC8801k {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ UiComponentScreen f29188b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C1390b f29189c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC10125n f29190d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C9774j f29191e;

            public a(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
                this.f29188b = uiComponentScreen;
                this.f29189c = c1390b;
                this.f29190d = interfaceC10125n;
                this.f29191e = c9774j;
            }

            @Override // p313nn.InterfaceC8801k
            /* JADX INFO: renamed from: a */
            public final void mo21782a(RenderingT rendering, ViewEnvironment viewEnvironment) {
                Intrinsics.checkNotNullParameter(rendering, "rendering");
                Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
                Integer numM39133i = this.f29188b.m39133i();
                if (numM39133i != null) {
                    C1390b c1390b = this.f29189c;
                    int iIntValue = numM39133i.intValue();
                    c1390b.getRoot().setBackgroundColor(iIntValue);
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C6915c.m29019b(viewEnvironment, context, iIntValue);
                }
                UiComponentScreen uiComponentScreen = this.f29188b;
                Context context2 = this.f29189c.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
                if (drawableM39131a != null) {
                    C1390b c1390b2 = this.f29189c;
                    c1390b2.getRoot().setBackground(drawableM39131a);
                    c1390b2.f5879d.setBackgroundColor(0);
                }
                InterfaceC10125n interfaceC10125n = this.f29190d;
                C1390b c1390b3 = this.f29189c;
                Intrinsics.checkNotNull(c1390b3);
                interfaceC10125n.invoke(c1390b3, rendering, this.f29191e.getViewBindings().m39141a());
            }
        }

        public c(UiComponentScreen uiComponentScreen, Function2 function2, boolean z10, InterfaceC10125n interfaceC10125n) {
            this.f29184a = uiComponentScreen;
            this.f29185b = function2;
            this.f29186c = z10;
            this.f29187d = interfaceC10125n;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8801k<C7660m> invoke(C1390b binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            return new a(this.f29184a, binding, this.f29187d, C9786v.f36872a.m39174l(binding, this.f29184a, this.f29185b, this.f29186c));
        }
    }

    /* JADX INFO: renamed from: lp.m$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d extends C7265k implements InterfaceC10125n<C1390b, C7660m, Map<String, ? extends ComponentView>, Unit> {
        public d(Object obj) {
            super(3, obj, C7660m.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;Lcom/withpersona/sdk2/inquiry/integration/IntegrationView;Ljava/util/Map;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m31685d(C1390b p8, C7660m p10, Map<String, ComponentView> p11) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            ((C7660m) this.receiver).m31680l(p8, p10, p11);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C1390b c1390b, C7660m c7660m, Map<String, ? extends ComponentView> map) {
            m31685d(c1390b, c7660m, map);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7660m(@NotNull UiComponentScreen uiScreen, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull List<? extends Pair<String, ? extends Function1<? super InterfaceC10529x5, Unit>>> componentNameToAction, boolean z10) {
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(componentNameToAction, "componentNameToAction");
        this.uiScreen = uiScreen;
        this.navigationState = navigationState;
        this.onBack = onBack;
        this.onCancel = onCancel;
        this.componentNameToAction = componentNameToAction;
        this.isLoading = z10;
        C9786v c9786v = C9786v.f36872a;
        Function2 function2 = new Function2() { // from class: lp.i
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C7660m.m31679q((C1390b) obj, (Map) obj2);
            }
        };
        d dVar = new d(this);
        InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
        this.viewFactory = new C8816y(C7252d0.m30323b(C7660m.class), b.f29183a, new c(uiScreen, function2, true, dVar));
    }

    /* JADX INFO: renamed from: n */
    public static final void m31676n(Function1 function1, ComponentView componentView, View view) {
        function1.invoke(componentView.m39122c());
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m31677o(C7660m c7660m) {
        c7660m.onBack.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m31678p(C7660m c7660m) {
        c7660m.onCancel.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m31679q(C1390b binding, Map map) {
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
    public InterfaceC8784b0<C7660m> mo24609a() {
        return this.viewFactory;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m31680l(C1390b binding, final C7660m rendering, Map<String, ComponentView> componentNameToComponentView) {
        for (Pair<String, Function1<InterfaceC10529x5, Unit>> pair : this.componentNameToAction) {
            String strM30000c = pair.m30000c();
            final Function1<InterfaceC10529x5, Unit> function1M30001d = pair.m30001d();
            final ComponentView componentView = componentNameToComponentView.get(strM30000c);
            if (componentView != null) {
                componentView.m39123d().setOnClickListener(new View.OnClickListener() { // from class: lp.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7660m.m31676n(function1M30001d, componentView, view);
                    }
                });
                if (componentView.m39122c() instanceof ActionButtonComponent) {
                    View viewM39123d = componentView.m39123d();
                    Intrinsics.m30302d(viewM39123d, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator");
                    ((ButtonWithLoadingIndicator) viewM39123d).setIsLoading(rendering.isLoading);
                }
            }
        }
        C6663a c6663a = rendering.navigationState;
        Function0 function0 = new Function0() { // from class: lp.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7660m.m31677o(this.f29174a);
            }
        };
        Function0 function1 = new Function0() { // from class: lp.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7660m.m31678p(this.f29175a);
            }
        };
        Pi2NavigationBar navigationBar = binding.f5880e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.UiStepStyle styles = rendering.uiScreen.getStyles();
        C12960c.m49565e(c6663a, function0, function1, null, navigationBar, root, styles != null ? C11100h.m43719h(styles) : null, null, null, 392, null);
        FrameLayout contentContainer = binding.f5877b;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        C13389p.m51061b(contentContainer, rendering.uiScreen.getStyles(), false, false, 6, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.uiScreen, flags);
        dest.writeParcelable(this.navigationState, flags);
        dest.writeSerializable((Serializable) this.onBack);
        dest.writeSerializable((Serializable) this.onCancel);
        List<Pair<String, Function1<InterfaceC10529x5, Unit>>> list = this.componentNameToAction;
        dest.writeInt(list.size());
        Iterator<Pair<String, Function1<InterfaceC10529x5, Unit>>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeInt(this.isLoading ? 1 : 0);
    }
}

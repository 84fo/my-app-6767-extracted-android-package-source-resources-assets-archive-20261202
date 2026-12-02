package gp;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Footer;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.LocalImageComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import ir.C6663a;
import kr.C7349a0;
import kr.C7355g;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0877a;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p509vo.InterfaceC12267y3;
import p571xq.C12953v;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13374e;
import p603yr.C13378g;
import p603yr.C13381h0;
import p603yr.C13389p;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: gp.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJO\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m29992d2 = {"Lgp/j;", "Lnn/k;", "Lvo/y3$d;", "Lap/a;", "binding", "<init>", "(Lap/a;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "g", "(Lvo/y3$d;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Landroid/view/View;", "root", "Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;", "navigationBar", "Landroid/widget/TextView;", Title.type, "Landroid/widget/Button;", "continueButton", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentContainer", "Landroid/widget/LinearLayout;", Footer.type, "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Landroid/view/View;Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;Landroid/widget/TextView;Landroid/widget/Button;Lnn/z;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/LinearLayout;)V", "b", "Lap/a;", "c", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5984j implements InterfaceC8801k<InterfaceC12267y3.d> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0877a binding;

    /* JADX INFO: renamed from: gp.j$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lgp/j$a;", "Lnn/b0;", "Lvo/y3$d;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lvo/y3$d;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.d> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<InterfaceC12267y3.d> f23194a;

        /* JADX INFO: renamed from: gp.j$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14101a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0877a> {

            /* JADX INFO: renamed from: a */
            public static final C14101a f23195a = new C14101a();

            public C14101a() {
                super(3, C0877a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2ErrorBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C0877a m26297d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C0877a.m5318c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C0877a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m26297d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: gp.j$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C0877a, C5984j> {

            /* JADX INFO: renamed from: a */
            public static final b f23196a = new b();

            public b() {
                super(1, C5984j.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2ErrorBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C5984j invoke(C0877a p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C5984j(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.d initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f23194a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.d> getType() {
            return this.f23194a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f23194a = new C8816y(C7252d0.m30323b(InterfaceC12267y3.d.class), C14101a.f23195a, b.f23196a);
        }
    }

    public C5984j(@NotNull C0877a binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        CoordinatorLayout coordinatorLayoutM5319b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5319b, "getRoot(...)");
        C7355g.m30811d(coordinatorLayoutM5319b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m26290h(InterfaceC12267y3.d dVar) {
        dVar.m47492f().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m26291i(InterfaceC12267y3.d dVar) {
        dVar.m47493g().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m26292j(C0877a c0877a, LocalImageComponentStyle localImageComponentStyle) {
        ThemeableLottieAnimationView illustration = c0877a.f4058e;
        Intrinsics.checkNotNullExpressionValue(illustration, "illustration");
        C13378g.m51023e(illustration, localImageComponentStyle, new String[]{"#190051"}, new String[]{"#AA84FF"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final void m26293k(InterfaceC12267y3.d dVar, View view) {
        dVar.m47494h().invoke();
    }

    /* JADX INFO: renamed from: f */
    public final void m26294f(StepStyles.GovernmentIdStepStyle styles, View root, Pi2NavigationBar navigationBar, TextView title, Button continueButton, ViewEnvironment viewEnvironment, ConstraintLayout contentContainer, LinearLayout footer) {
        StepStyles.StepSubmitButtonComponentStyleContainer base;
        ButtonSubmitComponentStyle base2;
        StepStyles.StepTextBasedComponentStyleContainer base3;
        TextBasedComponentStyle base4;
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            root.setBackgroundColor(iIntValue);
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context, iIntValue);
        }
        StepStyles.GovernmentIdStepTitleComponentStyle titleStyle = styles.getTitleStyle();
        if (titleStyle != null && (base3 = titleStyle.getBase()) != null && (base4 = base3.getBase()) != null) {
            C13381h0.m51043l(title, base4, null, 2, null);
        }
        StepStyles.GovernmentIdStepPrimaryButtonComponentStyle buttonPrimaryStyle = styles.getButtonPrimaryStyle();
        if (buttonPrimaryStyle != null && (base = buttonPrimaryStyle.getBase()) != null && (base2 = base.getBase()) != null) {
            C13374e.m51015h(continueButton, base2, false, false, false, 14, null);
        }
        C13389p.m51061b(contentContainer, styles, false, false, 6, null);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.d rendering, @NotNull ViewEnvironment viewEnvironment) {
        StepStyles.GovernmentIdStepImageLocalStyle imageLocalStyle;
        StepStyles.GovernmentIdStepImageLocalStyleContainer illustration;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        final C0877a c0877a = this.binding;
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: gp.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5984j.m26290h(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: gp.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5984j.m26291i(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c0877a.f4060g;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM5319b = c0877a.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5319b, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        final LocalImageComponentStyle base = null;
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, coordinatorLayoutM5319b, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        if (styles3 != null && (imageLocalStyle = styles3.getImageLocalStyle()) != null && (illustration = imageLocalStyle.getIllustration()) != null) {
            base = illustration.getBase();
        }
        c0877a.f4058e.setAnimation(C12953v.f47559l);
        if (base != null) {
            CoordinatorLayout coordinatorLayoutM5319b2 = c0877a.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5319b2, "getRoot(...)");
            C7349a0.m30798b(coordinatorLayoutM5319b2, new Function0() { // from class: gp.h
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5984j.m26292j(c0877a, base);
                }
            });
        }
        TextView title = c0877a.f4061h;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C7369u.m30836b(title, rendering.getTitleText());
        c0877a.f4056c.setText(rendering.getContinueButtonText());
        c0877a.f4056c.setOnClickListener(new View.OnClickListener() { // from class: gp.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5984j.m26293k(rendering, view);
            }
        });
        StepStyles.GovernmentIdStepStyle styles4 = rendering.getStyles();
        if (styles4 != null) {
            CoordinatorLayout coordinatorLayoutM5319b3 = c0877a.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5319b3, "getRoot(...)");
            Pi2NavigationBar navigationBar2 = c0877a.f4060g;
            Intrinsics.checkNotNullExpressionValue(navigationBar2, "navigationBar");
            TextView title2 = c0877a.f4061h;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            Button continueButton = c0877a.f4056c;
            Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
            ConstraintLayout innerContent = c0877a.f4059f;
            Intrinsics.checkNotNullExpressionValue(innerContent, "innerContent");
            LinearLayout footer = c0877a.f4057d;
            Intrinsics.checkNotNullExpressionValue(footer, "footer");
            m26294f(styles4, coordinatorLayoutM5319b3, navigationBar2, title2, continueButton, viewEnvironment, innerContent, footer);
        }
    }
}

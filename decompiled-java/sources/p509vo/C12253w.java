package p509vo;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.C0793h;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import as.C0933c;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import kr.C7349a0;
import kr.C7355g;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0883g;
import p226jq.C6904a;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p571xq.C12929g0;
import p571xq.C12934j;
import p571xq.C12957z;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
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
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: vo.w */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m29992d2 = {"Lvo/w;", "Lnn/k;", "Lvo/y3$e;", "Lap/g;", "binding", "<init>", "(Lap/g;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "h", "(Lvo/y3$e;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lnn/z;)V", "b", "Lap/g;", BuildConfig.FLAVOR, "c", "Z", "shouldHideSeparators", "Landroidx/recyclerview/widget/h;", "d", "Landroidx/recyclerview/widget/h;", "dividerItemDecoration", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12253w implements InterfaceC8801k<InterfaceC12267y3.e> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0883g binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean shouldHideSeparators;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0793h dividerItemDecoration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView recyclerView;

    /* JADX INFO: renamed from: vo.w$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lvo/w$a;", "Lnn/b0;", "Lvo/y3$e;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lvo/y3$e;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<InterfaceC12267y3.e> f44979a;

        /* JADX INFO: renamed from: vo.w$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14260a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0883g> {

            /* JADX INFO: renamed from: a */
            public static final C14260a f44980a = new C14260a();

            public C14260a() {
                super(3, C0883g.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidInstructionsBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C0883g m47388d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C0883g.m5337c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C0883g invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m47388d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: vo.w$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C0883g, C12253w> {

            /* JADX INFO: renamed from: a */
            public static final b f44981a = new b();

            public b() {
                super(1, C12253w.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidInstructionsBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C12253w invoke(C0883g p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C12253w(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.e initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f44979a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.e> getType() {
            return this.f44979a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f44979a = new C8816y(C7252d0.m30323b(InterfaceC12267y3.e.class), C14260a.f44980a, b.f44981a);
        }
    }

    public C12253w(@NotNull C0883g binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zM49555b = C12957z.m49555b(context, C6904a.f27186e, null, false, false, 14, null);
        this.shouldHideSeparators = zM49555b;
        C0793h c0793h = new C0793h(binding.getRoot().getContext(), 1);
        this.dividerItemDecoration = c0793h;
        RecyclerView recyclerView = binding.f4136h;
        recyclerView.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext()));
        if (!zM49555b) {
            recyclerView.m4060j(c0793h);
        }
        Intrinsics.checkNotNullExpressionValue(recyclerView, "apply(...)");
        this.recyclerView = recyclerView;
        CoordinatorLayout coordinatorLayoutM5338b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5338b, "getRoot(...)");
        C7355g.m30811d(coordinatorLayoutM5338b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m47381g(C12253w c12253w, double d10) {
        View view = c12253w.binding.f4134f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (d10 > 0.0d) {
            layoutParams.height = (int) C12934j.m49514a(d10);
        } else {
            c12253w.binding.f4134f.setVisibility(8);
        }
        view.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m47382i(InterfaceC12267y3.e eVar, IdConfig idClass) {
        Intrinsics.checkNotNullParameter(idClass, "idClass");
        eVar.m47510o().invoke(idClass);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m47383j(InterfaceC12267y3.e eVar) {
        eVar.m47506k().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m47384k(InterfaceC12267y3.e eVar) {
        eVar.m47507l().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public final void m47385f(StepStyles.GovernmentIdStepStyle styles, ViewEnvironment viewEnvironment) {
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            this.binding.getRoot().setBackgroundColor(iIntValue);
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context, iIntValue);
        }
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM5446a = C0934d.m5446a(styles, context2);
        if (drawableM5446a != null) {
            this.binding.getRoot().setBackground(drawableM5446a);
        }
        Integer headerButtonColorValue = styles.getHeaderButtonColorValue();
        if (headerButtonColorValue != null) {
            this.binding.f4135g.setControlsColor(headerButtonColorValue.intValue());
        }
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView textviewGovernmentidInstructionsTitle = this.binding.f4139k;
            Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsTitle, "textviewGovernmentidInstructionsTitle");
            C13381h0.m51043l(textviewGovernmentidInstructionsTitle, titleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle textStyleValue = styles.getTextStyleValue();
        if (textStyleValue != null) {
            TextView textviewGovernmentidInstructionsBody = this.binding.f4137i;
            Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsBody, "textviewGovernmentidInstructionsBody");
            C13381h0.m51043l(textviewGovernmentidInstructionsBody, textStyleValue, null, 2, null);
            TextView textviewGovernmentidInstructionslistheader = this.binding.f4140l;
            Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionslistheader, "textviewGovernmentidInstructionslistheader");
            C13381h0.m51043l(textviewGovernmentidInstructionslistheader, textStyleValue, null, 2, null);
        }
        TextBasedComponentStyle disclaimerStyleValue = styles.getDisclaimerStyleValue();
        if (disclaimerStyleValue != null) {
            TextView textviewGovernmentidInstructionsDisclaimer = this.binding.f4138j;
            Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsDisclaimer, "textviewGovernmentidInstructionsDisclaimer");
            C13381h0.m51043l(textviewGovernmentidInstructionsDisclaimer, disclaimerStyleValue, null, 2, null);
        }
        Integer governmentIdSelectOptionBorderColorValue = styles.getGovernmentIdSelectOptionBorderColorValue();
        if (governmentIdSelectOptionBorderColorValue != null) {
            int iIntValue2 = governmentIdSelectOptionBorderColorValue.intValue();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iIntValue2, iIntValue2});
            gradientDrawable.setSize((int) Math.ceil(C12934j.m49514a(1.0d)), (int) Math.ceil(C12934j.m49514a(1.0d)));
            this.dividerItemDecoration.m4690m(gradientDrawable);
            this.binding.f4134f.setBackgroundColor(iIntValue2);
        }
        Double governmentIdOptionBorderWidthValue = styles.getGovernmentIdOptionBorderWidthValue();
        if (governmentIdOptionBorderWidthValue != null) {
            final double dDoubleValue = governmentIdOptionBorderWidthValue.doubleValue();
            GradientDrawable gradientDrawable2 = (GradientDrawable) this.dividerItemDecoration.m4689l();
            if (gradientDrawable2 != null) {
                gradientDrawable2.setSize((int) Math.ceil(C12934j.m49514a(dDoubleValue)), (int) Math.ceil(C12934j.m49514a(dDoubleValue)));
            }
            View listDivider = this.binding.f4134f;
            Intrinsics.checkNotNullExpressionValue(listDivider, "listDivider");
            C7349a0.m30798b(listDivider, new Function0() { // from class: vo.v
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12253w.m47381g(this.f44964a, dDoubleValue);
                }
            });
        }
        ConstraintLayout contentContainer = this.binding.f4130b;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        C13389p.m51061b(contentContainer, styles, false, false, 6, null);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.e rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27184c, null, false, 6, null);
        NextStep.GovernmentId.AssetConfig.SelectPage assetConfig = rendering.getAssetConfig();
        RemoteImage headerPictograph = assetConfig != null ? assetConfig.getHeaderPictograph() : null;
        if (numM49559f != null) {
            this.binding.f4133e.setImageResource(numM49559f.intValue());
            TextView textviewGovernmentidInstructionsTitle = this.binding.f4139k;
            Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsTitle, "textviewGovernmentidInstructionsTitle");
            ViewGroup.LayoutParams layoutParams = textviewGovernmentidInstructionsTitle.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            textviewGovernmentidInstructionsTitle.setLayoutParams(marginLayoutParams);
            this.binding.f4132d.setVisibility(8);
            this.binding.f4133e.setVisibility(0);
        } else if (headerPictograph != null) {
            ConstraintLayout governmentidHeaderImageContainer = this.binding.f4132d;
            Intrinsics.checkNotNullExpressionValue(governmentidHeaderImageContainer, "governmentidHeaderImageContainer");
            C0933c.m5439f(headerPictograph, governmentidHeaderImageContainer, false, 2, null);
            this.binding.f4132d.setVisibility(0);
            this.binding.f4133e.setVisibility(8);
        } else {
            this.binding.f4132d.setVisibility(8);
            this.binding.f4133e.setVisibility(8);
        }
        TextView textviewGovernmentidInstructionsTitle2 = this.binding.f4139k;
        Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsTitle2, "textviewGovernmentidInstructionsTitle");
        C7369u.m30836b(textviewGovernmentidInstructionsTitle2, rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String());
        TextView textviewGovernmentidInstructionsBody = this.binding.f4137i;
        Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsBody, "textviewGovernmentidInstructionsBody");
        C7369u.m30836b(textviewGovernmentidInstructionsBody, rendering.getPrompt());
        TextView textviewGovernmentidInstructionslistheader = this.binding.f4140l;
        Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionslistheader, "textviewGovernmentidInstructionslistheader");
        C7369u.m30836b(textviewGovernmentidInstructionslistheader, rendering.getChooseText());
        TextView textviewGovernmentidInstructionsDisclaimer = this.binding.f4138j;
        Intrinsics.checkNotNullExpressionValue(textviewGovernmentidInstructionsDisclaimer, "textviewGovernmentidInstructionsDisclaimer");
        C7369u.m30836b(textviewGovernmentidInstructionsDisclaimer, rendering.getDisclaimer());
        if (!StringsKt.m30512p0(rendering.getDisclaimer())) {
            this.binding.f4135g.setAccessibilityTraversalAfter(C12212n3.f44776H0);
        }
        this.binding.f4134f.setVisibility(this.shouldHideSeparators ? 8 : 0);
        RecyclerView.AbstractC0761h adapter = this.recyclerView.getAdapter();
        C12268z c12268z = adapter instanceof C12268z ? (C12268z) adapter : null;
        if (c12268z == null) {
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c12268z = new C12268z(context2, rendering.m47501f(), rendering.getStyles(), rendering.getAssetConfig(), rendering.getIconStyle(), new Function1() { // from class: vo.s
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12253w.m47382i(rendering, (IdConfig) obj);
                }
            });
        }
        if (this.recyclerView.getAdapter() == null) {
            this.recyclerView.setAdapter(c12268z);
        }
        c12268z.m47593I(rendering.getIsEnabled());
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: vo.t
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12253w.m47383j(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: vo.u
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12253w.m47384k(rendering);
            }
        };
        Pi2NavigationBar navigationBar = this.binding.f4135g;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM5338b = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5338b, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, coordinatorLayoutM5338b, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        CoordinatorLayout coordinatorLayoutM5338b2 = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5338b2, "getRoot(...)");
        C12929g0.m49507b(coordinatorLayoutM5338b2, rendering.getError(), rendering.m47508m(), null, 0, 0, 56, null);
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        if (styles3 != null) {
            m47385f(styles3, viewEnvironment);
        }
    }
}

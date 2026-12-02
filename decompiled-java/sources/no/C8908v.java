package no;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import as.C0934d;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import kr.C7352d;
import kr.C7355g;
import kr.C7369u;
import lt.AbstractC7694e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6913a;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p343oo.C9748c;
import p346or.InterfaceC9772h;
import p369pu.InterfaceC10125n;
import p571xq.C12929g0;
import p571xq.C12934j;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: no.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m29992d2 = {"Lno/v;", "Lnn/k;", "Lno/u2$d$c;", "Lor/h;", "Loo/c;", "binding", "<init>", "(Loo/c;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "m", "(Lno/u2$d$c;Lnn/z;)V", "Ljr/a;", "systemUiController", "h", "(Lno/u2$d$c;Ljr/a;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "g", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Ljr/a;)V", "b", "Loo/c;", "c", "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8908v implements InterfaceC8801k<C8907u2.d.ReviewCaptures>, InterfaceC9772h<C8907u2.d.ReviewCaptures> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9748c binding;

    /* JADX INFO: renamed from: no.v$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lno/v$a;", "Lnn/b0;", "Lno/u2$d$c;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lno/u2$d$c;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C8907u2.d.ReviewCaptures> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<C8907u2.d.ReviewCaptures> f33977a;

        /* JADX INFO: renamed from: no.v$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14189a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9748c> {

            /* JADX INFO: renamed from: a */
            public static final C14189a f33978a = new C14189a();

            public C14189a() {
                super(3, C9748c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/document/databinding/Pi2DocumentReviewBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C9748c m36565d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C9748c.m39071c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C9748c invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m36565d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: no.v$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C9748c, C8908v> {

            /* JADX INFO: renamed from: a */
            public static final b f33979a = new b();

            public b() {
                super(1, C8908v.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/document/databinding/Pi2DocumentReviewBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C8908v invoke(C9748c p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C8908v(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C8907u2.d.ReviewCaptures initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f33977a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C8907u2.d.ReviewCaptures> getType() {
            return this.f33977a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f33977a = new C8816y(C7252d0.m30323b(C8907u2.d.ReviewCaptures.class), C14189a.f33978a, b.f33979a);
        }
    }

    public C8908v(@NotNull C9748c binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        CoordinatorLayout coordinatorLayoutM39072b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM39072b, "getRoot(...)");
        C7355g.m30811d(coordinatorLayoutM39072b, false, false, false, false, 15, null);
        binding.f36593g.m4060j(new C7352d((int) C12934j.m49514a(8.0d), false, false, false, 8, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final Unit m36557i(C8907u2.d.ReviewCaptures cVar, AbstractC8838e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC8838e.Remote) {
            cVar.m36493m().invoke(it);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m36558j(C8907u2.d.ReviewCaptures cVar, View view) {
        cVar.m36494n().invoke();
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m36559k(C8907u2.d.ReviewCaptures cVar) {
        cVar.m36490j().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m36560l(C8907u2.d.ReviewCaptures cVar) {
        cVar.m36491k().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final void m36561g(StepStyles.DocumentStepStyle styles, C6913a systemUiController) {
        StepStyles.StepPaddingStyle padding;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyle padding2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        ButtonSubmitComponentStyle buttonPrimaryStyleValue;
        TextBasedComponentStyle disclaimerStyleValue;
        TextBasedComponentStyle textStyleValue;
        TextBasedComponentStyle titleStyleValue;
        Integer headerButtonColorValue;
        Integer backgroundColorValue;
        if (styles != null && (backgroundColorValue = styles.getBackgroundColorValue()) != null) {
            int iIntValue = backgroundColorValue.intValue();
            this.binding.getRoot().setBackgroundColor(iIntValue);
            if (systemUiController != null) {
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                systemUiController.m29014a(context, iIntValue);
            }
        }
        if (styles != null) {
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM5446a = C0934d.m5446a(styles, context2);
            if (drawableM5446a != null) {
                this.binding.getRoot().setBackground(drawableM5446a);
            }
        }
        if (styles != null && (headerButtonColorValue = styles.getHeaderButtonColorValue()) != null) {
            this.binding.f36592f.setControlsColor(headerButtonColorValue.intValue());
        }
        if (styles != null && (titleStyleValue = styles.getTitleStyleValue()) != null) {
            TextView title = this.binding.f36596j;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
        }
        if (styles != null && (textStyleValue = styles.getTextStyleValue()) != null) {
            TextView body = this.binding.f36588b;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            C13381h0.m51043l(body, textStyleValue, null, 2, null);
        }
        if (styles != null && (disclaimerStyleValue = styles.getDisclaimerStyleValue()) != null) {
            TextView disclaimer = this.binding.f36590d;
            Intrinsics.checkNotNullExpressionValue(disclaimer, "disclaimer");
            C13381h0.m51043l(disclaimer, disclaimerStyleValue, null, 2, null);
        }
        if (styles != null && (buttonPrimaryStyleValue = styles.getButtonPrimaryStyleValue()) != null) {
            PersonaMaterialButton submitButton = this.binding.f36595i;
            Intrinsics.checkNotNullExpressionValue(submitButton, "submitButton");
            C13374e.m51015h(submitButton, buttonPrimaryStyleValue, false, false, false, 14, null);
        }
        if (styles != null && (padding2 = styles.getPadding()) != null && (screen2 = padding2.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f36594h.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        if (styles == null || (padding = styles.getPadding()) == null || (screen = padding.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f36591e.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    @Override // p346or.InterfaceC9772h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21376b(@NotNull final C8907u2.d.ReviewCaptures rendering, @Nullable C6913a systemUiController) {
        C8924z c8924z;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        C9748c c9748c = this.binding;
        TextView title = c9748c.f36596j;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C7369u.m30836b(title, rendering.getTitle());
        String strM36496p = rendering.getPrompt();
        if (strM36496p != null) {
            AbstractC7694e.m31781b(this.binding.getRoot().getContext()).mo31782c(c9748c.f36588b, strM36496p);
        }
        c9748c.f36590d.setText(rendering.getDisclaimer());
        if (c9748c.f36593g.getAdapter() == null) {
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c8924z = new C8924z(context, rendering.getImageLoader(), rendering.m36495o(), rendering.getStyles());
            c9748c.f36593g.setAdapter(c8924z);
        } else {
            RecyclerView.AbstractC0761h adapter = c9748c.f36593g.getAdapter();
            Intrinsics.m30302d(adapter, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.document.DocumentTileAdapter");
            c8924z = (C8924z) adapter;
        }
        c8924z.m36599K(!rendering.getDisabled() && rendering.getAddButtonEnabled(), rendering.m36485e());
        c8924z.m36598J(new Function1() { // from class: no.r
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8908v.m36557i(rendering, (AbstractC8838e) obj);
            }
        });
        c9748c.f36595i.setText(rendering.getSubmitButtonText());
        c9748c.f36595i.setEnabled(rendering.getSubmitButtonEnabled());
        c9748c.f36595i.setOnClickListener(new View.OnClickListener() { // from class: no.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8908v.m36558j(rendering, view);
            }
        });
        C6663a c6663aM36489i = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: no.t
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8908v.m36559k(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: no.u
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8908v.m36560l(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c9748c.f36592f;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM39072b = c9748c.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM39072b, "getRoot(...)");
        StepStyles.DocumentStepStyle documentStepStyleM36497q = rendering.getStyles();
        Rect rectM43719h = documentStepStyleM36497q != null ? C11100h.m43719h(documentStepStyleM36497q) : null;
        String strM36488h = rendering.getNavBarTitle();
        StepStyles.DocumentStepStyle documentStepStyleM36497q2 = rendering.getStyles();
        C12960c.m49565e(c6663aM36489i, function0, function1, null, navigationBar, coordinatorLayoutM39072b, rectM43719h, strM36488h, documentStepStyleM36497q2 != null ? documentStepStyleM36497q2.getNavBarTitleStyleValue() : null, 8, null);
        CoordinatorLayout coordinatorLayoutM39072b2 = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM39072b2, "getRoot(...)");
        C12929g0.m49506a(coordinatorLayoutM39072b2, rendering.getError(), rendering.m36492l(), this.binding.f36595i, 4, BacktraceMetrics.defaultTimeBetweenRetriesMs);
        m36561g(rendering.getStyles(), systemUiController);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8907u2.d.ReviewCaptures rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        mo21376b(rendering, C6915c.m29018a(viewEnvironment));
    }
}

package no;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import as.C0933c;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import ir.C6663a;
import kr.C7349a0;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p183i.C6366a;
import p226jq.C6904a;
import p227jr.C6913a;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p343oo.C9746a;
import p346or.InterfaceC9772h;
import p369pu.InterfaceC10125n;
import p571xq.C12957z;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13381h0;
import p603yr.C13389p;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: no.q */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001(B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0019\u001a\u00020\u0013*\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, m29992d2 = {"Lno/q;", "Lnn/k;", "Lno/u2$d$a;", "Lor/h;", "Loo/a;", "binding", "<init>", "(Loo/a;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "k", "(Lno/u2$d$a;Lnn/z;)V", "Ljr/a;", "systemUiController", "h", "(Lno/u2$d$a;Ljr/a;)V", "Landroid/content/Context;", BuildConfig.FLAVOR, "attrColor", "Landroid/util/TypedValue;", "typedValue", BuildConfig.FLAVOR, "resolveRefs", "f", "(Landroid/content/Context;ILandroid/util/TypedValue;Z)I", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "textPosition", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Ljr/a;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;)V", "b", "Loo/a;", "Landroid/view/View;", "c", "Landroid/view/View;", "currentLoadingAssetView", "d", "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8888q implements InterfaceC8801k<C8907u2.d.LoadingAnimation>, InterfaceC9772h<C8907u2.d.LoadingAnimation> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9746a binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public View currentLoadingAssetView;

    /* JADX INFO: renamed from: no.q$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lno/q$a;", "Lnn/b0;", "Lno/u2$d$a;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lno/u2$d$a;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C8907u2.d.LoadingAnimation> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<C8907u2.d.LoadingAnimation> f33794a;

        /* JADX INFO: renamed from: no.q$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14183a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9746a> {

            /* JADX INFO: renamed from: a */
            public static final C14183a f33795a = new C14183a();

            public C14183a() {
                super(3, C9746a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/document/databinding/Pi2DocumentLoadingBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C9746a m36280d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C9746a.m39066c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C9746a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m36280d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: no.q$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C9746a, C8888q> {

            /* JADX INFO: renamed from: a */
            public static final b f33796a = new b();

            public b() {
                super(1, C8888q.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/document/databinding/Pi2DocumentLoadingBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C8888q invoke(C9746a p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C8888q(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C8907u2.d.LoadingAnimation initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f33794a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C8907u2.d.LoadingAnimation> getType() {
            return this.f33794a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f33794a = new C8816y(C7252d0.m30323b(C8907u2.d.LoadingAnimation.class), C14183a.f33795a, b.f33796a);
        }
    }

    /* JADX INFO: renamed from: no.q$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33797a;

        static {
            int[] iArr = new int[StyleElements.PositionType.values().length];
            try {
                iArr[StyleElements.PositionType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleElements.PositionType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleElements.PositionType.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33797a = iArr;
        }
    }

    public C8888q(@NotNull C9746a binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27195n, null, false, 6, null);
        if (numM49559f != null) {
            binding.f36582f.setAnimation(numM49559f.intValue());
            binding.f36582f.m9156x();
        } else {
            ThemeableLottieAnimationView themeableLottieAnimationView = binding.f36582f;
            int color = Color.parseColor("#4600EB");
            Context context2 = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            themeableLottieAnimationView.m17773F(color, m36272g(this, context2, C6366a.f24286z, null, false, 6, null));
        }
        ConstraintLayout constraintLayoutM39067b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39067b, "getRoot(...)");
        C7355g.m30811d(constraintLayoutM39067b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m36272g(C8888q c8888q, Context context, int i10, TypedValue typedValue, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return c8888q.m36276f(context, i10, typedValue, z10);
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m36273i(C8907u2.d.LoadingAnimation aVar) {
        aVar.m36470d().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m36274j(C8907u2.d.LoadingAnimation aVar) {
        aVar.m36471e().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public final void m36275e(StepStyles.DocumentStepStyle styles, C6913a systemUiController, PendingPageTextPosition textPosition) {
        float f10;
        StyleElements.PositionType pendingPageAlignmentValue = styles.getPendingPageAlignmentValue();
        if (pendingPageAlignmentValue == null) {
            pendingPageAlignmentValue = textPosition == PendingPageTextPosition.TOP ? StyleElements.PositionType.START : StyleElements.PositionType.CENTER;
        }
        int[] iArr = textPosition == PendingPageTextPosition.TOP ? new int[]{this.binding.f36583g.getId(), this.binding.f36579c.getId(), this.binding.f36578b.getId()} : new int[]{this.binding.f36578b.getId(), this.binding.f36583g.getId(), this.binding.f36579c.getId()};
        C0320c c0320c = new C0320c();
        c0320c.m1753f(this.binding.f36580d);
        int i10 = b.f33797a[pendingPageAlignmentValue.ordinal()];
        if (i10 == 1) {
            f10 = 0.0f;
        } else if (i10 == 2) {
            f10 = 0.5f;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            f10 = 1.0f;
        }
        c0320c.m1764q(0, 3, 0, 4, iArr, null, 2);
        c0320c.m1747F(C7214m.m30165K(iArr), f10);
        c0320c.m1750c(this.binding.f36580d);
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            this.binding.getRoot().setBackgroundColor(iIntValue);
            if (systemUiController != null) {
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                systemUiController.m29014a(context, iIntValue);
            }
        }
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM5446a = C0934d.m5446a(styles, context2);
        if (drawableM5446a != null) {
            this.binding.getRoot().setBackground(drawableM5446a);
        }
        TextBasedComponentStyle processingTitleStyleValue = styles.getProcessingTitleStyleValue();
        if (processingTitleStyleValue != null) {
            TextView title = this.binding.f36583g;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, processingTitleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle processingTextStyleValue = styles.getProcessingTextStyleValue();
        if (processingTextStyleValue != null) {
            TextView body = this.binding.f36579c;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            C13381h0.m51043l(body, processingTextStyleValue, null, 2, null);
        }
        Integer fillColorValue = styles.getFillColorValue();
        if (fillColorValue != null) {
            this.binding.f36582f.m17773F(Color.parseColor("#4600EB"), fillColorValue.intValue());
        }
        Integer strokeColorValue = styles.getStrokeColorValue();
        if (strokeColorValue != null) {
            int iIntValue2 = strokeColorValue.intValue();
            this.binding.f36582f.m17773F(Color.parseColor("#180052"), iIntValue2);
            this.binding.f36582f.m17773F(Color.parseColor("#190052"), iIntValue2);
        }
        ConstraintLayout contentContainer = this.binding.f36580d;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        C13389p.m51061b(contentContainer, styles, false, false, 6, null);
    }

    /* JADX INFO: renamed from: f */
    public final int m36276f(Context context, int i10, TypedValue typedValue, boolean z10) {
        context.getTheme().resolveAttribute(i10, typedValue, z10);
        return typedValue.data;
    }

    @Override // p346or.InterfaceC9772h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21376b(@NotNull final C8907u2.d.LoadingAnimation rendering, @Nullable C6913a systemUiController) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        C9746a c9746a = this.binding;
        C6663a c6663aM36469c = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: no.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8888q.m36273i(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: no.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8888q.m36274j(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c9746a.f36581e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout constraintLayoutM39067b = c9746a.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39067b, "getRoot(...)");
        StepStyles.DocumentStepStyle documentStepStyleM36474h = rendering.getStyles();
        Rect rectM43719h = documentStepStyleM36474h != null ? C11100h.m43719h(documentStepStyleM36474h) : null;
        StepStyles.DocumentStepStyle documentStepStyleM36474h2 = rendering.getStyles();
        C12960c.m49565e(c6663aM36469c, function0, function1, null, navigationBar, constraintLayoutM39067b, rectM43719h, null, documentStepStyleM36474h2 != null ? documentStepStyleM36474h2.getNavBarTitleStyleValue() : null, 136, null);
        String strM36475i = rendering.getTitle();
        if (strM36475i == null || StringsKt.m30512p0(strM36475i)) {
            c9746a.f36583g.setVisibility(8);
        } else {
            c9746a.f36583g.setVisibility(0);
            c9746a.f36583g.setText(rendering.getTitle());
            TextView title = c9746a.f36583g;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C7349a0.m30802f(title);
        }
        String strM36473g = rendering.getPrompt();
        if (strM36473g == null || strM36473g.length() == 0) {
            c9746a.f36579c.setVisibility(8);
        } else {
            c9746a.f36579c.setText(rendering.getPrompt());
        }
        NextStep.Document.AssetConfig.PendingPage pendingPageM36468a = rendering.getAssetConfig();
        RemoteImage loadingPictograph = pendingPageM36468a != null ? pendingPageM36468a.getLoadingPictograph() : null;
        if (loadingPictograph != null && this.currentLoadingAssetView == null) {
            ConstraintLayout animationContainer = c9746a.f36578b;
            Intrinsics.checkNotNullExpressionValue(animationContainer, "animationContainer");
            this.currentLoadingAssetView = C0933c.m5438e(loadingPictograph, animationContainer, true);
            c9746a.f36582f.setVisibility(8);
        }
        StepStyles.DocumentStepStyle documentStepStyleM36474h3 = rendering.getStyles();
        if (documentStepStyleM36474h3 != null) {
            m36275e(documentStepStyleM36474h3, systemUiController, rendering.getPendingPageTextVerticalPosition());
        }
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8907u2.d.LoadingAnimation rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        mo21376b(rendering, C6915c.m29018a(viewEnvironment));
    }
}

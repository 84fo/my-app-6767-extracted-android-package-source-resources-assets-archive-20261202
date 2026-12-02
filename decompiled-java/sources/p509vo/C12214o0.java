package p509vo;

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
import ir.C6663a;
import kr.C7349a0;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0889m;
import p151g7.InterfaceC5745o0;
import p183i.C6366a;
import p226jq.C6904a;
import p227jr.C6915c;
import p289m7.C7894e;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p472u7.C11671b;
import p472u7.InterfaceC11674e;
import p571xq.C12957z;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13381h0;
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

/* JADX INFO: renamed from: vo.o0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\b*\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, m29992d2 = {"Lvo/o0;", "Lnn/k;", "Lvo/y3$k;", "Lap/m;", "binding", "<init>", "(Lap/m;)V", "Landroid/content/Context;", BuildConfig.FLAVOR, "attrColor", "Landroid/util/TypedValue;", "typedValue", BuildConfig.FLAVOR, "resolveRefs", "f", "(Landroid/content/Context;ILandroid/util/TypedValue;Z)I", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "h", "(Lvo/y3$k;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "textPosition", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lnn/z;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;)V", "b", "Lap/m;", "Landroid/view/View;", "c", "Landroid/view/View;", "currentLoadingAssetView", "d", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12214o0 implements InterfaceC8801k<InterfaceC12267y3.k> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0889m binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public View currentLoadingAssetView;

    /* JADX INFO: renamed from: vo.o0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lvo/o0$a;", "Lnn/b0;", "Lvo/y3$k;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lvo/y3$k;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.k> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<InterfaceC12267y3.k> f44878a;

        /* JADX INFO: renamed from: vo.o0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14259a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0889m> {

            /* JADX INFO: renamed from: a */
            public static final C14259a f44879a = new C14259a();

            public C14259a() {
                super(3, C0889m.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidSubmittingScreenBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C0889m m47366d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C0889m.m5355c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C0889m invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m47366d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: vo.o0$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C0889m, C12214o0> {

            /* JADX INFO: renamed from: a */
            public static final b f44880a = new b();

            public b() {
                super(1, C12214o0.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidSubmittingScreenBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C12214o0 invoke(C0889m p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C12214o0(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.k initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f44878a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.k> getType() {
            return this.f44878a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f44878a = new C8816y(C7252d0.m30323b(InterfaceC12267y3.k.class), C14259a.f44879a, b.f44880a);
        }
    }

    /* JADX INFO: renamed from: vo.o0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44881a;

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
            f44881a = iArr;
        }
    }

    public C12214o0(@NotNull final C0889m binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27195n, null, false, 6, null);
        if (numM49559f != null) {
            binding.f4201f.setAnimation(numM49559f.intValue());
            binding.f4201f.m9156x();
        } else {
            binding.f4201f.m9144l(new C7894e("scanner", "**"), InterfaceC5745o0.f22717a, new InterfaceC11674e() { // from class: vo.n0
                @Override // p472u7.InterfaceC11674e
                /* JADX INFO: renamed from: a */
                public final Object mo44656a(C11671b c11671b) {
                    return C12214o0.m47357c(this.f44757a, binding, c11671b);
                }
            });
        }
        ConstraintLayout constraintLayoutM5356b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM5356b, "getRoot(...)");
        C7355g.m30811d(constraintLayoutM5356b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: c */
    public static Integer m47357c(C12214o0 c12214o0, C0889m c0889m, C11671b c11671b) {
        Context context = c0889m.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(m47360g(c12214o0, context, C6366a.f24286z, null, false, 6, null));
    }

    /* JADX INFO: renamed from: f */
    private final int m47359f(Context context, int i10, TypedValue typedValue, boolean z10) {
        context.getTheme().resolveAttribute(i10, typedValue, z10);
        return typedValue.data;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m47360g(C12214o0 c12214o0, Context context, int i10, TypedValue typedValue, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return c12214o0.m47359f(context, i10, typedValue, z10);
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m47361i(InterfaceC12267y3.k kVar) {
        kVar.m47581g().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m47362j(InterfaceC12267y3.k kVar) {
        kVar.m47582h().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public final void m47363e(StepStyles.GovernmentIdStepStyle styles, ViewEnvironment viewEnvironment, PendingPageTextPosition textPosition) {
        float f10;
        StyleElements.PositionType pendingPageAlignmentValue = styles.getPendingPageAlignmentValue();
        if (pendingPageAlignmentValue == null) {
            pendingPageAlignmentValue = textPosition == PendingPageTextPosition.TOP ? StyleElements.PositionType.START : StyleElements.PositionType.CENTER;
        }
        int[] iArr = textPosition == PendingPageTextPosition.TOP ? new int[]{this.binding.f4202g.getId(), this.binding.f4198c.getId(), this.binding.f4197b.getId()} : new int[]{this.binding.f4197b.getId(), this.binding.f4202g.getId(), this.binding.f4198c.getId()};
        C0320c c0320c = new C0320c();
        c0320c.m1753f(this.binding.f4199d);
        int i10 = b.f44881a[pendingPageAlignmentValue.ordinal()];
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
        c0320c.m1750c(this.binding.f4199d);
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
        TextBasedComponentStyle processingTitleStyleValue = styles.getProcessingTitleStyleValue();
        if (processingTitleStyleValue != null) {
            TextView title = this.binding.f4202g;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, processingTitleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle processingTextStyleValue = styles.getProcessingTextStyleValue();
        if (processingTextStyleValue != null) {
            TextView body = this.binding.f4198c;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            C13381h0.m51043l(body, processingTextStyleValue, null, 2, null);
        }
        Integer fillColorValue = styles.getFillColorValue();
        if (fillColorValue != null) {
            int iIntValue2 = fillColorValue.intValue();
            this.binding.f4201f.m17773F(Color.parseColor("#AA85FF"), iIntValue2);
            this.binding.f4201f.m17773F(Color.parseColor("#4600EB"), iIntValue2);
        }
        Integer strokeColorValue = styles.getStrokeColorValue();
        if (strokeColorValue != null) {
            this.binding.f4201f.m17773F(Color.parseColor("#190052"), strokeColorValue.intValue());
        }
        Integer backgroundColorValue2 = styles.getBackgroundColorValue();
        if (backgroundColorValue2 != null) {
            int iIntValue3 = backgroundColorValue2.intValue();
            this.binding.f4201f.m17773F(Color.parseColor("#FFFFFF"), iIntValue3);
            this.binding.f4201f.m17773F(Color.parseColor("#F1EBFF"), iIntValue3);
        }
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.k rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        C0889m c0889m = this.binding;
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: vo.l0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12214o0.m47361i(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: vo.m0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12214o0.m47362j(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c0889m.f4200e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout constraintLayoutM5356b = c0889m.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM5356b, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, constraintLayoutM5356b, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        if (StringsKt.m30512p0(rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String())) {
            c0889m.f4202g.setVisibility(8);
        } else {
            c0889m.f4202g.setVisibility(0);
            c0889m.f4202g.setText(rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String());
            TextView title = c0889m.f4202g;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C7349a0.m30802f(title);
        }
        if (rendering.getDescription().length() == 0) {
            c0889m.f4198c.setVisibility(8);
        } else {
            c0889m.f4198c.setText(rendering.getDescription());
        }
        NextStep.GovernmentId.AssetConfig.PendingPage assetConfig = rendering.getAssetConfig();
        RemoteImage loadingPictograph = assetConfig != null ? assetConfig.getLoadingPictograph() : null;
        if (loadingPictograph != null && this.currentLoadingAssetView == null) {
            ConstraintLayout animationContainer = this.binding.f4197b;
            Intrinsics.checkNotNullExpressionValue(animationContainer, "animationContainer");
            this.currentLoadingAssetView = C0933c.m5438e(loadingPictograph, animationContainer, true);
            c0889m.f4201f.setVisibility(8);
        }
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        if (styles3 != null) {
            m47363e(styles3, viewEnvironment, rendering.getPendingPageTextVerticalPosition());
        }
    }
}

package gp;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import java.io.File;
import kr.C7355g;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0886j;
import p227jr.C6915c;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p509vo.InterfaceC12267y3;
import p571xq.C12929g0;
import p571xq.C12934j;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p584y6.C13151j;
import p584y6.ImageRequest;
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
import p638kotlin.text.C7318x;
import sr.C11100h;

/* JADX INFO: renamed from: gp.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJO\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m29992d2 = {"Lgp/p;", "Lnn/k;", "Lvo/y3$j;", "Lap/j;", "binding", "<init>", "(Lap/j;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "g", "(Lvo/y3$j;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Landroid/view/View;", "root", "Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;", "navigationBar", "Landroid/widget/TextView;", Title.type, "body", "Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", "usePhotoButton", "Landroid/widget/Button;", "chooseNewPhotoButton", "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Landroid/view/View;Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;Landroid/widget/Button;Lnn/z;)V", "b", "Lap/j;", "c", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5990p implements InterfaceC8801k<InterfaceC12267y3.j> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0886j binding;

    /* JADX INFO: renamed from: gp.p$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lgp/p$a;", "Lnn/b0;", "Lvo/y3$j;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lvo/y3$j;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.j> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<InterfaceC12267y3.j> f23208a;

        /* JADX INFO: renamed from: gp.p$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14103a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0886j> {

            /* JADX INFO: renamed from: a */
            public static final C14103a f23209a = new C14103a();

            public C14103a() {
                super(3, C0886j.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidReviewSelectedImageBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C0886j m26314d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C0886j.m5346c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C0886j invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m26314d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: gp.p$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C0886j, C5990p> {

            /* JADX INFO: renamed from: a */
            public static final b f23210a = new b();

            public b() {
                super(1, C5990p.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidReviewSelectedImageBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C5990p invoke(C0886j p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C5990p(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.j initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f23208a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.j> getType() {
            return this.f23208a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f23208a = new C8816y(C7252d0.m30323b(InterfaceC12267y3.j.class), C14103a.f23209a, b.f23210a);
        }
    }

    public C5990p(@NotNull C0886j binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        CoordinatorLayout coordinatorLayoutM5347b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5347b, "getRoot(...)");
        C7355g.m30811d(coordinatorLayoutM5347b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: h */
    public static final void m26307h(InterfaceC12267y3.j jVar, View view) {
        jVar.m47573q().invoke();
    }

    /* JADX INFO: renamed from: i */
    public static final void m26308i(InterfaceC12267y3.j jVar, View view) {
        jVar.m47571o().invoke();
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m26309j(InterfaceC12267y3.j jVar) {
        jVar.m47569m().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m26310k(InterfaceC12267y3.j jVar) {
        jVar.m47570n().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public final void m26311f(StepStyles.GovernmentIdStepStyle styles, View root, Pi2NavigationBar navigationBar, TextView title, TextView body, ButtonWithLoadingIndicator usePhotoButton, Button chooseNewPhotoButton, ViewEnvironment viewEnvironment) {
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            root.setBackgroundColor(iIntValue);
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context, iIntValue);
        }
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM5446a = C0934d.m5446a(styles, context2);
        if (drawableM5446a != null) {
            root.setBackground(drawableM5446a);
        }
        Integer headerButtonColorValue = styles.getHeaderButtonColorValue();
        if (headerButtonColorValue != null) {
            navigationBar.setControlsColor(headerButtonColorValue.intValue());
        }
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle textStyleValue = styles.getTextStyleValue();
        if (textStyleValue != null) {
            C13381h0.m51043l(body, textStyleValue, null, 2, null);
        }
        ButtonSubmitComponentStyle buttonPrimaryStyleValue = styles.getButtonPrimaryStyleValue();
        if (buttonPrimaryStyleValue != null) {
            C13374e.m51016i(usePhotoButton, buttonPrimaryStyleValue, false, 2, null);
        }
        ButtonCancelComponentStyle buttonSecondaryStyleValue = styles.getButtonSecondaryStyleValue();
        if (buttonSecondaryStyleValue != null) {
            C13374e.m51015h(chooseNewPhotoButton, buttonSecondaryStyleValue, false, false, false, 14, null);
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f4177j.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f4171d.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.j rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        C0886j c0886j = this.binding;
        TextView title = c0886j.f4178k;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C7369u.m30836b(title, rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String());
        c0886j.f4169b.setText(rendering.getBody());
        c0886j.f4179l.setText(rendering.getConfirmButtonText());
        c0886j.f4179l.setOnClickListener(new View.OnClickListener() { // from class: gp.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5990p.m26307h(rendering, view);
            }
        });
        c0886j.f4170c.setText(rendering.getChooseNewPhotoText());
        c0886j.f4170c.setOnClickListener(new View.OnClickListener() { // from class: gp.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5990p.m26308i(rendering, view);
            }
        });
        File file = new File(rendering.getFileToReviewPath());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(rendering.getFileToReviewPath(), options);
        if (C7318x.m30637T(rendering.getFileMimeType(), "image/", false, 2, null)) {
            ImageView imageView = c0886j.f4174g;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            InterfaceC7468s imageLoader = rendering.getImageLoader();
            ImageRequest.a aVarM50342q = C13151j.m50342q(new ImageRequest.a(imageView.getContext()).m50267c(file), imageView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setSize(options.outWidth, options.outHeight);
            gradientDrawable.setColor(0);
            aVarM50342q.m50279o(C7471v.m31145c(gradientDrawable));
            imageLoader.mo31125d(aVarM50342q.m50266b());
        } else {
            c0886j.f4174g.setVisibility(8);
            c0886j.f4172e.setVisibility(0);
            c0886j.f4173f.setVisibility(0);
            c0886j.f4173f.setText(rendering.getFileName());
        }
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: gp.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5990p.m26309j(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: gp.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5990p.m26310k(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c0886j.f4176i;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM5347b = c0886j.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5347b, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, coordinatorLayoutM5347b, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        c0886j.f4179l.setIsLoading(rendering.getIsAutoClassifying());
        CoordinatorLayout coordinatorLayoutM5347b2 = c0886j.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5347b2, "getRoot(...)");
        C12929g0.m49507b(coordinatorLayoutM5347b2, rendering.getError(), rendering.m47572p(), null, 0, 0, 56, null);
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        if (styles3 != null) {
            CoordinatorLayout coordinatorLayoutM5347b3 = c0886j.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5347b3, "getRoot(...)");
            Pi2NavigationBar navigationBar2 = c0886j.f4176i;
            Intrinsics.checkNotNullExpressionValue(navigationBar2, "navigationBar");
            TextView title2 = c0886j.f4178k;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            TextView body = c0886j.f4169b;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            ButtonWithLoadingIndicator usePhotoButton = c0886j.f4179l;
            Intrinsics.checkNotNullExpressionValue(usePhotoButton, "usePhotoButton");
            PersonaMaterialButton chooseNewPhotoButton = c0886j.f4170c;
            Intrinsics.checkNotNullExpressionValue(chooseNewPhotoButton, "chooseNewPhotoButton");
            m26311f(styles3, coordinatorLayoutM5347b3, navigationBar2, title2, body, usePhotoButton, chooseNewPhotoButton, viewEnvironment);
        }
    }
}

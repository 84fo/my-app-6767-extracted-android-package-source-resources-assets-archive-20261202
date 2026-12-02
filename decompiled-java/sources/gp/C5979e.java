package gp;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import as.C0933c;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.button.MaterialButton;
import com.withpersona.sdk2.inquiry.network.dto.government_id.CaptureOptionNativeMobile;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import ir.C6663a;
import kr.C7355g;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0880d;
import p227jr.C6915c;
import p232k.C6936a;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p509vo.C12207m3;
import p509vo.InterfaceC12267y3;
import p571xq.C12929g0;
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
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: gp.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJg\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, m29992d2 = {"Lgp/e;", "Lnn/k;", "Lvo/y3$c;", "Lap/d;", "binding", "<init>", "(Lap/d;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "g", "(Lvo/y3$c;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Landroid/view/View;", "root", "Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;", "navigationBar", "Landroid/widget/TextView;", Title.type, "body", "Lcom/google/android/material/button/MaterialButton;", "cameraButton", "Landroid/widget/Button;", "uploadButton", "Lcom/withpersona/sdk2/inquiry/shared/ui/ThemeableLottieAnimationView;", "idImage", "idImageContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentContainer", "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Landroid/view/View;Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/google/android/material/button/MaterialButton;Landroid/widget/Button;Lcom/withpersona/sdk2/inquiry/shared/ui/ThemeableLottieAnimationView;Landroid/view/View;Lnn/z;Landroidx/constraintlayout/widget/ConstraintLayout;)V", "b", "Lap/d;", "c", "Landroid/view/View;", "currentPictographAssetView", "d", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5979e implements InterfaceC8801k<InterfaceC12267y3.c> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0880d binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public View currentPictographAssetView;

    /* JADX INFO: renamed from: gp.e$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lgp/e$a;", "Lnn/b0;", "Lvo/y3$c;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lvo/y3$c;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<InterfaceC12267y3.c> f23184a;

        /* JADX INFO: renamed from: gp.e$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14100a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0880d> {

            /* JADX INFO: renamed from: a */
            public static final C14100a f23185a = new C14100a();

            public C14100a() {
                super(3, C0880d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidChooseCaptureMethodBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C0880d m26284d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C0880d.m5328c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C0880d invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m26284d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: gp.e$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C0880d, C5979e> {

            /* JADX INFO: renamed from: a */
            public static final b f23186a = new b();

            public b() {
                super(1, C5979e.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidChooseCaptureMethodBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C5979e invoke(C0880d p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C5979e(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.c initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f23184a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.c> getType() {
            return this.f23184a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f23184a = new C8816y(C7252d0.m30323b(InterfaceC12267y3.c.class), C14100a.f23185a, b.f23186a);
        }
    }

    public C5979e(@NotNull C0880d binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        CoordinatorLayout coordinatorLayoutM5329b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5329b, "getRoot(...)");
        C7355g.m30811d(coordinatorLayoutM5329b, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: h */
    public static final void m26277h(InterfaceC12267y3.c cVar, View view) {
        cVar.m47481k().invoke();
    }

    /* JADX INFO: renamed from: i */
    public static final void m26278i(InterfaceC12267y3.c cVar, View view) {
        cVar.m47484n().invoke();
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m26279j(InterfaceC12267y3.c cVar) {
        cVar.m47480j().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m26280k(InterfaceC12267y3.c cVar) {
        cVar.m47482l().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public final void m26281f(StepStyles.GovernmentIdStepStyle styles, View root, Pi2NavigationBar navigationBar, TextView title, TextView body, MaterialButton cameraButton, Button uploadButton, ThemeableLottieAnimationView idImage, View idImageContainer, ViewEnvironment viewEnvironment, ConstraintLayout contentContainer) {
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
            C13374e.m51015h(cameraButton, buttonPrimaryStyleValue, false, false, false, 14, null);
        }
        ButtonCancelComponentStyle buttonSecondaryStyleValue = styles.getButtonSecondaryStyleValue();
        if (buttonSecondaryStyleValue != null) {
            C13374e.m51015h(uploadButton, buttonSecondaryStyleValue, false, false, false, 14, null);
        }
        Integer fillColorValue = styles.getFillColorValue();
        if (fillColorValue != null) {
            idImageContainer.setBackground(new ColorDrawable(fillColorValue.intValue()));
        }
        C13378g.m51031m(idImage, styles.getStrokeColorValue(), styles.getFillColorValue(), null, null, new String[]{"#000000", "#190052", "#190051"}, new String[]{"#8751FF", "#AA85FF", "#AA84FF"}, null, new String[0], 68, null);
        C13389p.m51061b(contentContainer, styles, false, false, 6, null);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.c rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        C0880d c0880d = this.binding;
        Context context = c0880d.getRoot().getContext();
        TextView title = c0880d.f4119j;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C7369u.m30836b(title, rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String());
        c0880d.f4111b.setText(rendering.getBody());
        if (rendering.m47475e().contains(CaptureOptionNativeMobile.MOBILE_CAMERA)) {
            if (StringsKt.m30512p0(rendering.getCameraText())) {
                c0880d.f4112c.setText((CharSequence) null);
                c0880d.f4112c.setIcon(C6936a.m29095b(context, C12207m3.f44727c));
            } else {
                c0880d.f4112c.setText(rendering.getCameraText());
                c0880d.f4112c.setIcon(null);
            }
            c0880d.f4112c.setOnClickListener(new View.OnClickListener() { // from class: gp.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5979e.m26277h(rendering, view);
                }
            });
        }
        if (rendering.m47475e().contains(CaptureOptionNativeMobile.UPLOAD)) {
            c0880d.f4120k.setText(rendering.getUploadButtonText());
            c0880d.f4120k.setOnClickListener(new View.OnClickListener() { // from class: gp.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5979e.m26278i(rendering, view);
                }
            });
        }
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: gp.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5979e.m26279j(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: gp.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5979e.m26280k(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c0880d.f4118i;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM5329b = c0880d.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5329b, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, coordinatorLayoutM5329b, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        CoordinatorLayout coordinatorLayoutM5329b2 = c0880d.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5329b2, "getRoot(...)");
        C12929g0.m49507b(coordinatorLayoutM5329b2, rendering.getError(), rendering.m47483m(), null, 0, 0, 56, null);
        if (rendering.getPictographAsset() == null) {
            c0880d.f4114e.setAnimation(rendering.getLocalAsset());
        } else if (this.currentPictographAssetView == null) {
            RemoteImage pictographAsset = rendering.getPictographAsset();
            ConstraintLayout imageViewContainer = c0880d.f4116g;
            Intrinsics.checkNotNullExpressionValue(imageViewContainer, "imageViewContainer");
            this.currentPictographAssetView = C0933c.m5439f(pictographAsset, imageViewContainer, false, 2, null);
            c0880d.f4117h.setVisibility(8);
        }
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        if (styles3 != null) {
            CoordinatorLayout coordinatorLayoutM5329b3 = c0880d.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM5329b3, "getRoot(...)");
            Pi2NavigationBar navigationBar2 = c0880d.f4118i;
            Intrinsics.checkNotNullExpressionValue(navigationBar2, "navigationBar");
            TextView title2 = c0880d.f4119j;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            TextView body = c0880d.f4111b;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            PersonaMaterialButton cameraButton = c0880d.f4112c;
            Intrinsics.checkNotNullExpressionValue(cameraButton, "cameraButton");
            PersonaMaterialButton uploadButton = c0880d.f4120k;
            Intrinsics.checkNotNullExpressionValue(uploadButton, "uploadButton");
            ThemeableLottieAnimationView idImage = c0880d.f4114e;
            Intrinsics.checkNotNullExpressionValue(idImage, "idImage");
            View idImageContainer = c0880d.f4115f;
            Intrinsics.checkNotNullExpressionValue(idImageContainer, "idImageContainer");
            ConstraintLayout content = c0880d.f4113d;
            Intrinsics.checkNotNullExpressionValue(content, "content");
            m26281f(styles3, coordinatorLayoutM5329b3, navigationBar2, title2, body, cameraButton, uploadButton, idImage, idImageContainer, viewEnvironment, content);
        }
    }
}

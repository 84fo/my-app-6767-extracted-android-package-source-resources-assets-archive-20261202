package p179hp;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0363b0;
import as.C0933c;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import ir.C6663a;
import java.io.File;
import kr.C7349a0;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0885i;
import p151g7.C5732i;
import p151g7.InterfaceC5743n0;
import p183i.C6366a;
import p226jq.C6904a;
import p226jq.C6905b;
import p226jq.C6908e;
import p227jr.C6915c;
import p261l2.C7418b;
import p265l6.InterfaceC7468s;
import p313nn.ViewEnvironment;
import p358p5.C9909a;
import p358p5.C9911b;
import p358p5.C9912b0;
import p358p5.C9913c;
import p358p5.C9915d;
import p358p5.C9917e;
import p358p5.C9949y;
import p509vo.C12177g3;
import p509vo.C12202l3;
import p509vo.C12212n3;
import p509vo.C12217o3;
import p509vo.InterfaceC12267y3;
import p509vo.OverlayAssets;
import p571xq.C12929g0;
import p571xq.C12934j;
import p571xq.C12957z;
import p572xr.C12960c;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p603yr.C13374e;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: hp.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJß\u0001\u0010,\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0'H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\b2\u0006\u00102\u001a\u00020$2\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\nR\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m29992d2 = {"Lhp/j;", "Lhp/k;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "a", "()V", "Lnn/z;", "viewEnvironment", "Ll6/s;", "imageLoader", BuildConfig.FLAVOR, "imagePath", "messageText", "disclaimerText", "acceptText", "retryText", "confirmCaptureTitle", "Lvo/y3$f;", "overlayImage", "Lvo/j3;", "overlayAssets", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "iconAsset", "Lir/a;", "navigationState", BuildConfig.FLAVOR, "isEnabled", "isProcessing", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "error", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;", "reviewCaptureButtonsAxis", "navBarTitle", "Lkotlin/Function0;", "onAcceptImageClick", "onRetryClick", "onCancelClick", "onErrorDismissed", "b", "(Lnn/z;Ll6/s;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvo/y3$f;Lvo/j3;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Lir/a;ZZLcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "y", "(Z)V", "l", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;)Lkotlin/Unit;", "preferredAxis", BuildConfig.FLAVOR, "originalCallTimestamp", "u", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;J)V", "t", "Lap/i;", "Lap/i;", "binding", "Landroidx/constraintlayout/widget/c;", "Landroidx/constraintlayout/widget/c;", "constraintSet", "Landroid/view/View;", "c", "Landroid/view/View;", "currentOverlayAssetView", "d", "Z", "getRoot", "()Landroid/view/View;", "root", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6270j implements InterfaceC6271k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0885i binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0320c constraintSet;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public View currentOverlayAssetView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isProcessing;

    public C6270j(@NotNull Context context, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0885i c0885iM5343c = C0885i.m5343c(LayoutInflater.from(context), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(c0885iM5343c, "inflate(...)");
        this.binding = c0885iM5343c;
        this.constraintSet = new C0320c();
    }

    /* JADX INFO: renamed from: m */
    public static final void m27122m(C0885i c0885i) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(c0885i.f4151j, "alpha", 0.9f, 0.0f).setDuration(500L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
        c0885i.getRoot().setHapticFeedbackEnabled(true);
        c0885i.getRoot().performHapticFeedback(1, 2);
    }

    /* JADX INFO: renamed from: n */
    public static final void m27123n(C0885i c0885i, C5732i c5732i) {
        c0885i.f4157p.setProgress(1.0f);
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m27124o(C0885i c0885i, String str, InterfaceC7468s interfaceC7468s) {
        int iM30411f = C7285d.m30411f(c0885i.f4163v.getMeasuredWidth(), 2000);
        if (iM30411f > 0) {
            c0885i.f4163v.setTag(C6908e.f27216a, str);
            ImageView reviewImage = c0885i.f4163v;
            Intrinsics.checkNotNullExpressionValue(reviewImage, "reviewImage");
            ImageRequest.a aVarM50342q = C13151j.m50342q(new ImageRequest.a(reviewImage.getContext()).m50267c(new File(str)), reviewImage);
            aVarM50342q.m50282s(iM30411f, iM30411f);
            aVarM50342q.m50274j(str);
            interfaceC7468s.mo31125d(aVarM50342q.m50266b());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m27125p(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m27126q(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final void m27127r(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: s */
    public static final void m27128s(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m27129v(C6270j c6270j, StyleElements.Axis axis, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = System.currentTimeMillis();
        }
        c6270j.m27136u(axis, j10);
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m27130w(C0885i c0885i, long j10, final C6270j c6270j, StyleElements.Axis axis) {
        boolean z10 = (c0885i.f4143b.getLineCount() == 0 || c0885i.f4162u.getLineCount() == 0) ? false : true;
        boolean z11 = System.currentTimeMillis() - j10 > 300;
        if (!z10 && !z11) {
            c6270j.m27136u(axis, j10);
            return Unit.f28062a;
        }
        if (z10 && (c0885i.f4143b.getLineCount() > 1 || c0885i.f4162u.getLineCount() > 1 || axis == StyleElements.Axis.VERTICAL)) {
            PersonaMaterialButton acceptButton = c0885i.f4143b;
            Intrinsics.checkNotNullExpressionValue(acceptButton, "acceptButton");
            ViewGroup.LayoutParams layoutParams = acceptButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = c0885i.f4152k.getWidth();
            acceptButton.setLayoutParams(layoutParams);
            PersonaMaterialButton retryButton = c0885i.f4162u;
            Intrinsics.checkNotNullExpressionValue(retryButton, "retryButton");
            ViewGroup.LayoutParams layoutParams2 = retryButton.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.width = c0885i.f4152k.getWidth();
            retryButton.setLayoutParams(layoutParams2);
            c0885i.f4152k.setReferencedIds(new int[]{c0885i.f4143b.getId(), c0885i.f4162u.getId()});
            c6270j.binding.f4153l.setAccessibilityTraversalAfter(C12212n3.f44848w0);
        }
        ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(c0885i.f4143b, new Runnable() { // from class: hp.i
            @Override // java.lang.Runnable
            public final void run() {
                C6270j.m27131x(this.f23910a);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final void m27131x(C6270j c6270j) {
        c6270j.m27135t();
    }

    @Override // p179hp.InterfaceC6271k
    /* JADX INFO: renamed from: a */
    public void mo27132a() {
        CoordinatorLayout cameraScreenContent = this.binding.f4145d;
        Intrinsics.checkNotNullExpressionValue(cameraScreenContent, "cameraScreenContent");
        C7355g.m30811d(cameraScreenContent, false, false, false, false, 15, null);
        ThemeableLottieAnimationView themeableLottieAnimationView = this.binding.f4157p;
        int color = Color.parseColor("#43957D");
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        themeableLottieAnimationView.m17773F(color, C12957z.m49557d(context, C6366a.f24286z, null, false, 6, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p179hp.InterfaceC6271k
    /* JADX INFO: renamed from: b */
    public void mo27133b(@NotNull ViewEnvironment viewEnvironment, @NotNull final InterfaceC7468s imageLoader, @NotNull final String imagePath, @NotNull String messageText, @NotNull String disclaimerText, @NotNull String acceptText, @NotNull String retryText, @NotNull String confirmCaptureTitle, @NotNull InterfaceC12267y3.f overlayImage, @NotNull OverlayAssets overlayAssets, @Nullable RemoteImage iconAsset, @NotNull C6663a navigationState, boolean isEnabled, boolean isProcessing, @Nullable StepStyles.GovernmentIdStepStyle styles, @Nullable String error, @NotNull StyleElements.Axis reviewCaptureButtonsAxis, @Nullable String navBarTitle, @NotNull final Function0<Unit> onAcceptImageClick, @NotNull final Function0<Unit> onRetryClick, @NotNull final Function0<Unit> onCancelClick, @NotNull Function0<Unit> onErrorDismissed) {
        TextBasedComponentStyle textBasedComponentStyle;
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        Intrinsics.checkNotNullParameter(acceptText, "acceptText");
        Intrinsics.checkNotNullParameter(retryText, "retryText");
        Intrinsics.checkNotNullParameter(confirmCaptureTitle, "confirmCaptureTitle");
        Intrinsics.checkNotNullParameter(overlayImage, "overlayImage");
        Intrinsics.checkNotNullParameter(overlayAssets, "overlayAssets");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(reviewCaptureButtonsAxis, "reviewCaptureButtonsAxis");
        Intrinsics.checkNotNullParameter(onAcceptImageClick, "onAcceptImageClick");
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onErrorDismissed, "onErrorDismissed");
        final C0885i c0885i = this.binding;
        if (c0885i.f4144c.isChecked()) {
            c0885i.f4157p.m9142j(new InterfaceC5743n0() { // from class: hp.b
                @Override // p151g7.InterfaceC5743n0
                /* JADX INFO: renamed from: a */
                public final void mo25891a(C5732i c5732i) {
                    C6270j.m27123n(c0885i, c5732i);
                }
            });
        } else {
            c0885i.f4144c.setChecked(true);
            c0885i.getRoot().post(new Runnable() { // from class: hp.a
                @Override // java.lang.Runnable
                public final void run() {
                    C6270j.m27122m(c0885i);
                }
            });
        }
        Object tag = c0885i.f4163v.getTag(C6908e.f27216a);
        if (!Intrinsics.m30301c(tag instanceof String ? (String) tag : null, imagePath)) {
            ImageView reviewImage = c0885i.f4163v;
            Intrinsics.checkNotNullExpressionValue(reviewImage, "reviewImage");
            C7349a0.m30798b(reviewImage, new Function0() { // from class: hp.c
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C6270j.m27124o(c0885i, imagePath, imageLoader);
                }
            });
        }
        c0885i.f4159r.setText(messageText);
        c0885i.f4148g.setVisibility(StringsKt.m30512p0(disclaimerText) ? 8 : 0);
        c0885i.f4147f.setVisibility(StringsKt.m30512p0(disclaimerText) ? 8 : 0);
        c0885i.f4147f.setText(disclaimerText);
        c0885i.f4143b.setText(acceptText);
        c0885i.f4162u.setText(retryText);
        c0885i.f4167z.setText(confirmCaptureTitle);
        TextView textView = c0885i.f4167z;
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView.setVisibility(StringsKt.m30512p0(text) ? 8 : 0);
        Context context = c0885i.getRoot().getContext();
        View view = c0885i.f4154m;
        Intrinsics.checkNotNull(context);
        view.setBackground(C12177g3.m47166a(context, C6904a.f27192k));
        if (C12957z.m49555b(context, C6904a.f27189h, null, false, false, 14, null)) {
            c0885i.f4159r.setGravity(17);
            TextView overlayText = c0885i.f4159r;
            Intrinsics.checkNotNullExpressionValue(overlayText, "overlayText");
            ViewGroup.LayoutParams layoutParams = overlayText.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(0);
            overlayText.setLayoutParams(marginLayoutParams);
        }
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27197p, null, false, 6, null);
        if (numM49559f != null) {
            c0885i.f4148g.setImageResource(numM49559f.intValue());
        }
        c0885i.f4155n.setImageResource(overlayAssets.getGuideDrawable());
        if (iconAsset == null) {
            textBasedComponentStyle = null;
            c0885i.f4157p.setAnimation(overlayAssets.getHintAnimation());
        } else if (this.currentOverlayAssetView == null) {
            ConstraintLayout overlayIconContainer = c0885i.f4158q;
            Intrinsics.checkNotNullExpressionValue(overlayIconContainer, "overlayIconContainer");
            textBasedComponentStyle = null;
            this.currentOverlayAssetView = C0933c.m5439f(iconAsset, overlayIconContainer, false, 2, null);
            c0885i.f4157p.setVisibility(8);
        } else {
            textBasedComponentStyle = null;
        }
        Function0 function0 = new Function0() { // from class: hp.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6270j.m27125p(onRetryClick);
            }
        };
        Function0 function1 = new Function0() { // from class: hp.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6270j.m27126q(onCancelClick);
            }
        };
        Pi2NavigationBar navigationBar = c0885i.f4153l;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        FrameLayout frameLayoutM5344b = c0885i.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5344b, "getRoot(...)");
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, frameLayoutM5344b, styles != null ? C11100h.m43719h(styles) : textBasedComponentStyle, navBarTitle, styles != null ? styles.getNavBarTitleStyleValue() : textBasedComponentStyle, 8, null);
        c0885i.f4143b.setOnClickListener(new View.OnClickListener() { // from class: hp.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C6270j.m27127r(onAcceptImageClick, view2);
            }
        });
        c0885i.f4162u.setOnClickListener(new View.OnClickListener() { // from class: hp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C6270j.m27128s(onRetryClick, view2);
            }
        });
        c0885i.f4143b.setEnabled(isEnabled);
        c0885i.f4162u.setEnabled(isEnabled);
        m27137y(isProcessing);
        if (styles != null) {
            m27134l(styles);
            int iM30983c = C7418b.m30983c(this.binding.getRoot().getContext(), C6905b.f27202a);
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context2, iM30983c);
        }
        m27129v(this, reviewCaptureButtonsAxis, 0L, 2, null);
        CoordinatorLayout cameraScreenContent = this.binding.f4145d;
        Intrinsics.checkNotNullExpressionValue(cameraScreenContent, "cameraScreenContent");
        C12929g0.m49507b(cameraScreenContent, error, onErrorDismissed, null, 0, 0, 56, null);
    }

    @Override // p179hp.InterfaceC6271k
    @NotNull
    public View getRoot() {
        FrameLayout frameLayoutM5344b = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(frameLayoutM5344b, "getRoot(...)");
        return frameLayoutM5344b;
    }

    /* JADX INFO: renamed from: l */
    public final Unit m27134l(StepStyles.GovernmentIdStepStyle styles) {
        int iIntValue;
        StyleElements.FontWeight fontWeightValue;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        StepStyles.StepTextBasedComponentStyleContainer base3;
        TextBasedComponentStyle base4;
        StepStyles.StepTextBasedComponentStyleContainer base5;
        TextBasedComponentStyle base6;
        C0885i c0885i = this.binding;
        float fM49514a = (float) C12934j.m49514a(8.0d);
        int iM49514a = (int) C12934j.m49514a(3.0d);
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView title = this.binding.f4167z;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
            this.binding.f4167z.setTextColor(-1);
        }
        TextBasedComponentStyle governmentIdCaptureHintTextStyle = styles.getGovernmentIdCaptureHintTextStyle();
        if (governmentIdCaptureHintTextStyle != null) {
            TextView overlayText = this.binding.f4159r;
            Intrinsics.checkNotNullExpressionValue(overlayText, "overlayText");
            C13381h0.m51042k(overlayText, governmentIdCaptureHintTextStyle, C7221p0.m30227c(EnumC13375e0.LineHeight));
        }
        Integer governmentIdReviewImageBoxBorderColorValue = styles.getGovernmentIdReviewImageBoxBorderColorValue();
        if (governmentIdReviewImageBoxBorderColorValue != null) {
            iIntValue = governmentIdReviewImageBoxBorderColorValue.intValue();
            c0885i.f4161t.setIndeterminateTintList(new ColorStateList(new int[][]{new int[0]}, new int[]{iIntValue}));
        } else {
            iIntValue = -1;
        }
        TextView disclaimer = this.binding.f4147f;
        Intrinsics.checkNotNullExpressionValue(disclaimer, "disclaimer");
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle = styles.getTextStyle();
        String fontNameValue = (textStyle == null || (base5 = textStyle.getBase()) == null || (base6 = base5.getBase()) == null) ? null : base6.getFontNameValue();
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle2 = styles.getTextStyle();
        if (textStyle2 == null || (base3 = textStyle2.getBase()) == null || (base4 = base3.getBase()) == null || (fontWeightValue = base4.getFontWeightValue()) == null) {
            fontWeightValue = StyleElements.FontWeight.NORMAL;
        }
        C13381h0.m51040i(disclaimer, fontNameValue, fontWeightValue, null, 4, null);
        Double governmentIdReviewImageBoxBorderRadiusValue = styles.getGovernmentIdReviewImageBoxBorderRadiusValue();
        if (governmentIdReviewImageBoxBorderRadiusValue != null) {
            fM49514a = (float) C12934j.m49514a(governmentIdReviewImageBoxBorderRadiusValue.doubleValue());
        }
        Double governmentIdReviewImageBoxBorderWidthValue = styles.getGovernmentIdReviewImageBoxBorderWidthValue();
        if (governmentIdReviewImageBoxBorderWidthValue != null) {
            iM49514a = (int) Math.ceil(C12934j.m49514a(governmentIdReviewImageBoxBorderWidthValue.doubleValue()));
        }
        c0885i.f4164w.setRadius(iM49514a + fM49514a);
        View view = c0885i.f4154m;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(fM49514a);
        gradientDrawable.setStroke(iM49514a, iIntValue);
        view.setBackground(gradientDrawable);
        ConstraintLayout constraintLayout = c0885i.f4156o;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fM49514a, fM49514a, fM49514a, fM49514a});
        constraintLayout.setBackground(new InsetDrawable((Drawable) gradientDrawable2, (int) C12934j.m49514a(6.0d)));
        ButtonSubmitComponentStyle submitPhotoButtonStyleValue = styles.getSubmitPhotoButtonStyleValue();
        if (submitPhotoButtonStyleValue != null) {
            PersonaMaterialButton acceptButton = c0885i.f4143b;
            Intrinsics.checkNotNullExpressionValue(acceptButton, "acceptButton");
            C13374e.m51015h(acceptButton, submitPhotoButtonStyleValue, false, false, false, 10, null);
        }
        ButtonCancelComponentStyle retakePhotoButtonStyleValue = styles.getRetakePhotoButtonStyleValue();
        if (retakePhotoButtonStyleValue != null) {
            PersonaMaterialButton retryButton = c0885i.f4162u;
            Intrinsics.checkNotNullExpressionValue(retryButton, "retryButton");
            C13374e.m51015h(retryButton, retakePhotoButtonStyleValue, false, false, false, 10, null);
        }
        Integer captureHintIconStrokeColor = styles.getCaptureHintIconStrokeColor();
        if (captureHintIconStrokeColor != null) {
            this.binding.f4157p.m17773F(Color.parseColor("#000000"), captureHintIconStrokeColor.intValue());
        }
        Integer captureHintIconFillColor = styles.getCaptureHintIconFillColor();
        if (captureHintIconFillColor != null) {
            this.binding.f4157p.m17773F(Color.parseColor("#43957D"), captureHintIconFillColor.intValue());
        }
        Integer capturePageHeaderIconColorValue = styles.getCapturePageHeaderIconColorValue();
        if (capturePageHeaderIconColorValue != null) {
            this.binding.f4153l.setControlsColor(capturePageHeaderIconColorValue.intValue());
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f4166y.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return null;
        }
        this.binding.f4150i.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public final void m27135t() {
        C0885i c0885i = this.binding;
        if (c0885i.f4143b.getTop() < c0885i.f4149h.getBottom() + c0885i.getRoot().getContext().getResources().getDimensionPixelOffset(C12202l3.f44718a)) {
            this.constraintSet.m1752e(c0885i.getRoot().getContext(), C12217o3.f44894j);
            C9949y.m39756a(this.binding.f4145d, new C9909a());
            this.constraintSet.m1750c(this.binding.f4146e);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m27136u(final StyleElements.Axis preferredAxis, final long originalCallTimestamp) {
        final C0885i c0885i = this.binding;
        PersonaMaterialButton acceptButton = c0885i.f4143b;
        Intrinsics.checkNotNullExpressionValue(acceptButton, "acceptButton");
        C7349a0.m30798b(acceptButton, new Function0() { // from class: hp.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6270j.m27130w(c0885i, originalCallTimestamp, this, preferredAxis);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final void m27137y(boolean isProcessing) {
        if (this.isProcessing == isProcessing) {
            return;
        }
        this.isProcessing = isProcessing;
        C0885i c0885i = this.binding;
        C9912b0 c9912b0Mo39600x0 = new C9912b0().m39574H0(new C9917e(3)).m39574H0(new C9911b()).m39574H0(new C9913c()).m39574H0(new C9915d()).m39583Q0(0).mo39600x0(300L);
        Intrinsics.checkNotNullExpressionValue(c9912b0Mo39600x0, "setDuration(...)");
        C9949y.m39756a(c0885i.getRoot(), c9912b0Mo39600x0);
        if (isProcessing) {
            c0885i.f4160s.setVisibility(0);
            c0885i.f4149h.setVisibility(4);
            c0885i.f4143b.setVisibility(4);
            c0885i.f4162u.setVisibility(4);
            c0885i.f4156o.setVisibility(4);
            return;
        }
        c0885i.f4160s.setVisibility(4);
        c0885i.f4149h.setVisibility(0);
        c0885i.f4143b.setVisibility(0);
        c0885i.f4162u.setVisibility(0);
        c0885i.f4156o.setVisibility(0);
    }
}

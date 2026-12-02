package p603yr;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0412u0;
import as.C0934d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p217jc.C6833b;
import p571xq.C12934j;
import p571xq.C12957z;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: yr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Landroid/view/ViewGroup;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "styles", "Landroid/view/View;", "innerView", "Landroid/graphics/Rect;", "viewBuiltInPadding", BuildConfig.FLAVOR, "skipModalPadding", BuildConfig.FLAVOR, "b", "(Landroid/view/ViewGroup;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Landroid/view/View;Landroid/graphics/Rect;Z)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Size;", "cornerRadius", "Landroid/graphics/drawable/GradientDrawable;", "d", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Size;)Landroid/graphics/drawable/GradientDrawable;", "Landroid/graphics/drawable/Drawable;", "backgroundImage", "e", "(Landroid/view/ViewGroup;Landroid/graphics/drawable/Drawable;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13370c {
    /* JADX INFO: renamed from: b */
    public static final void m50984b(@NotNull ViewGroup viewGroup, @Nullable StepStyle stepStyle, @NotNull View innerView, @Nullable Rect rect, boolean z10) {
        int iM49557d;
        StyleElements.SizeSet modalPaddingValue;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Double dp2;
        Double dp3;
        Double dp4;
        Double dp5;
        Integer backgroundColorValue;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(innerView, "innerView");
        if (stepStyle == null || (backgroundColorValue = stepStyle.getBackgroundColorValue()) == null) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM49557d = C12957z.m49557d(context, C6833b.f26324o, null, false, 6, null);
        } else {
            iM49557d = backgroundColorValue.intValue();
        }
        viewGroup.setBackgroundTintList(ColorStateList.valueOf(iM49557d));
        if (stepStyle != null) {
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM5446a = C0934d.m5446a(stepStyle, context2);
            if (drawableM5446a != null) {
                m50987e(viewGroup, drawableM5446a);
            }
        }
        if (!z10 && stepStyle != null && (modalPaddingValue = stepStyle.getModalPaddingValue()) != null) {
            StyleElements.Size left = modalPaddingValue.getLeft();
            if (left == null || (dp5 = left.getDp()) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((int) C12934j.m49514a(dp5.doubleValue())) - (rect != null ? rect.left : 0));
            }
            StyleElements.Size top = modalPaddingValue.getTop();
            if (top == null || (dp4 = top.getDp()) == null) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(((int) C12934j.m49514a(dp4.doubleValue())) - (rect != null ? rect.top : 0));
            }
            StyleElements.Size right = modalPaddingValue.getRight();
            if (right == null || (dp3 = right.getDp()) == null) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(((int) C12934j.m49514a(dp3.doubleValue())) - (rect != null ? rect.right : 0));
            }
            StyleElements.Size bottom = modalPaddingValue.getBottom();
            if (bottom == null || (dp2 = bottom.getDp()) == null) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(((int) C12934j.m49514a(dp2.doubleValue())) - (rect != null ? rect.bottom : 0));
            }
            innerView.setPadding(numValueOf != null ? numValueOf.intValue() : viewGroup.getPaddingLeft(), numValueOf2 != null ? numValueOf2.intValue() : viewGroup.getPaddingTop(), numValueOf3 != null ? numValueOf3.intValue() : viewGroup.getPaddingRight(), numValueOf4 != null ? numValueOf4.intValue() : viewGroup.getPaddingBottom());
        }
        viewGroup.setBackground(m50986d(stepStyle != null ? stepStyle.getModalBorderRadiusValue() : null));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m50985c(ViewGroup viewGroup, StepStyle stepStyle, View view, Rect rect, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view = viewGroup;
        }
        if ((i10 & 4) != 0) {
            rect = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        m50984b(viewGroup, stepStyle, view, rect, z10);
    }

    /* JADX INFO: renamed from: d */
    public static final GradientDrawable m50986d(StyleElements.Size size) {
        Double dp2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fM49514a = (float) C12934j.m49514a((size == null || (dp2 = size.getDp()) == null) ? 12.0d : dp2.doubleValue());
        gradientDrawable.setCornerRadii(new float[]{fM49514a, fM49514a, fM49514a, fM49514a, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(ColorStateList.valueOf(-1));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: e */
    public static final void m50987e(ViewGroup viewGroup, Drawable drawable) {
        Sequence sequenceM51122p = C13422p.m51122p(C0412u0.m2441a(viewGroup), new Function1() { // from class: yr.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C13370c.m50988f((View) obj));
            }
        });
        if (C13422p.m51119m(sequenceM51122p)) {
            ((View) C13422p.m51126t(sequenceM51122p)).setBackground(drawable);
            return;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View c13366a = new C13366a(context);
        c13366a.setBackground(drawable);
        viewGroup.addView(c13366a, 0);
        ViewGroup.LayoutParams layoutParams = c13366a.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
        ((ViewGroup.MarginLayoutParams) c0315b).height = 0;
        c0315b.f1716t = viewGroup.getId();
        c0315b.f1720v = viewGroup.getId();
        c0315b.f1694i = viewGroup.getId();
        c0315b.f1700l = viewGroup.getId();
        c13366a.setLayoutParams(c0315b);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m50988f(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof C13366a;
    }
}

package p397qr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p226jq.C6907d;
import p571xq.C12934j;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lqr/f;", "Lqr/z5;", "uiComponentHelper", "Landroid/view/View;", "b", "(Lqr/f;Lqr/z5;)Landroid/view/View;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10411h {
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final View m41561b(@NotNull BrandingComponent brandingComponent, @NotNull C10543z5 uiComponentHelper) {
        Intrinsics.checkNotNullParameter(brandingComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Context context = uiComponentHelper.getContext();
        if (!brandingComponent.getShowBranding()) {
            return null;
        }
        final ShapeableImageView shapeableImageView = new ShapeableImageView(context);
        shapeableImageView.setImageResource(C6907d.f27215c);
        shapeableImageView.setAdjustViewBounds(true);
        shapeableImageView.setContentDescription(brandingComponent.getContentDescription());
        shapeableImageView.setPadding(shapeableImageView.getPaddingLeft(), (int) C12934j.m49514a(16.0d), shapeableImageView.getPaddingRight(), shapeableImageView.getPaddingBottom());
        uiComponentHelper.m41740d(new Function0() { // from class: qr.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10411h.m41562c(shapeableImageView);
            }
        });
        return shapeableImageView;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41562c(ShapeableImageView shapeableImageView) {
        ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
        c0315b.f1658G = 1.0f;
        ((ViewGroup.MarginLayoutParams) c0315b).width = -2;
        ((ViewGroup.MarginLayoutParams) c0315b).height = -2;
        shapeableImageView.setLayoutParams(c0315b);
        return Unit.f28062a;
    }
}

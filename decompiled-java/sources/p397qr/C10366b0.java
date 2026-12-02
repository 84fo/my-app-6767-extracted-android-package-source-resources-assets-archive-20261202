package p397qr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Footer;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p346or.ComponentView;
import p487ur.C11884g;
import p571xq.C12934j;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: qr.b0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001aM\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lqr/a0;", "Lqr/z5;", "uiComponentHelper", BuildConfig.FLAVOR, "Lor/a;", "componentViews", "Landroid/view/View;", "children", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Footer;", "config", BuildConfig.FLAVOR, "minLeftPadding", "minRightPadding", "a", "(Lqr/a0;Lqr/z5;Ljava/util/List;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Footer;II)Landroid/view/View;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10366b0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final View m41405a(@NotNull FooterComponent footerComponent, @NotNull C10543z5 uiComponentHelper, @NotNull List<ComponentView> componentViews, @NotNull List<? extends View> children, @NotNull Footer config, int i10, int i11) {
        Double dp2;
        Double dp3;
        Double dp4;
        Double dp5;
        Double dp6;
        Intrinsics.checkNotNullParameter(footerComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(componentViews, "componentViews");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(config, "config");
        C11884g c11884gM45995c = C11884g.m45995c(LayoutInflater.from(uiComponentHelper.getContext()));
        Intrinsics.checkNotNullExpressionValue(c11884gM45995c, "inflate(...)");
        Integer backgroundColor = config.getBackgroundColor();
        if (backgroundColor != null) {
            c11884gM45995c.f43571b.setBackgroundColor(backgroundColor.intValue());
        }
        StyleElements.SizeSet padding = config.getPadding();
        if (padding != null) {
            StyleElements.Size left = padding.getLeft();
            int iM30408c = C7285d.m30408c((left == null || (dp6 = left.getDp()) == null) ? 0 : (int) C12934j.m49514a(dp6.doubleValue()), i10);
            StyleElements.Size right = padding.getRight();
            int iM30408c2 = C7285d.m30408c((right == null || (dp5 = right.getDp()) == null) ? 0 : (int) C12934j.m49514a(dp5.doubleValue()), i11);
            ConstraintLayout constraintLayout = c11884gM45995c.f43572c;
            StyleElements.Size top = padding.getTop();
            int iM49514a = (top == null || (dp4 = top.getDp()) == null) ? 0 : (int) C12934j.m49514a(dp4.doubleValue());
            StyleElements.Size bottom = padding.getBottom();
            constraintLayout.setPadding(iM30408c, iM49514a, iM30408c2, (bottom == null || (dp3 = bottom.getDp()) == null) ? 0 : (int) C12934j.m49514a(dp3.doubleValue()));
        }
        StyleElements.SizeSet borderWidth = config.getBorderWidth();
        if (borderWidth != null) {
            View hairline = c11884gM45995c.f43573d;
            Intrinsics.checkNotNullExpressionValue(hairline, "hairline");
            ViewGroup.LayoutParams layoutParams = hairline.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            StyleElements.Size top2 = borderWidth.getTop();
            layoutParams.height = (top2 == null || (dp2 = top2.getDp()) == null) ? 0 : (int) C12934j.m49514a(dp2.doubleValue());
            hairline.setLayoutParams(layoutParams);
        } else {
            View hairline2 = c11884gM45995c.f43573d;
            Intrinsics.checkNotNullExpressionValue(hairline2, "hairline");
            ViewGroup.LayoutParams layoutParams2 = hairline2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.height = (int) C12934j.m49514a(1.0d);
            hairline2.setLayoutParams(layoutParams2);
        }
        C0320c c0320c = new C0320c();
        c0320c.m1753f(c11884gM45995c.f43572c);
        ConstraintLayout footerContainerInner = c11884gM45995c.f43572c;
        Intrinsics.checkNotNullExpressionValue(footerContainerInner, "footerContainerInner");
        List<? extends View> list = children;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (View view : list) {
            view.setId(View.generateViewId());
            view.setSaveEnabled(false);
            footerContainerInner.addView(view);
            arrayList.add(Integer.valueOf(view.getId()));
        }
        C10459n5.m41638b(footerContainerInner, c0320c, componentViews, arrayList, StyleElements.PositionType.CENTER, null, 0);
        c0320c.m1750c(c11884gM45995c.f43572c);
        LinearLayout root = c11884gM45995c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}

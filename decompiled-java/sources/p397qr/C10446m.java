package p397qr;

import android.view.View;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ClickableStack;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ClickableStackComponent;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p346or.ComponentView;
import p487ur.C11882e;
import p571xq.C12934j;
import p603yr.C13391r;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/ClickableStackComponent;", "Lqr/z5;", "uiComponentHelper", BuildConfig.FLAVOR, "Lor/a;", "componentViews", "Landroid/view/View;", "children", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ClickableStack;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/ClickableStackComponent;Lqr/z5;Ljava/util/List;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ClickableStack;)Landroidx/constraintlayout/widget/ConstraintLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10446m {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ConstraintLayout m41613b(@NotNull ClickableStackComponent clickableStackComponent, @NotNull C10543z5 uiComponentHelper, @NotNull List<ComponentView> componentViews, @NotNull List<? extends View> children, @NotNull ClickableStack config) {
        StyleElements.Axis axisValue;
        StyleElements.Size gapValue;
        Double dp2;
        Intrinsics.checkNotNullParameter(clickableStackComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(componentViews, "componentViews");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11882e c11882eM45987c = C11882e.m45987c(uiComponentHelper.getLayoutInflater());
        C0320c c0320c = new C0320c();
        c0320c.m1753f(c11882eM45987c.getRoot());
        List<? extends View> list = children;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (View view : list) {
            view.setId(View.generateViewId());
            view.setSaveEnabled(false);
            c11882eM45987c.getRoot().addView(view);
            arrayList.add(Integer.valueOf(view.getId()));
        }
        final ClickableStack.ClickableStackComponentStyle styles = config.getStyles();
        int iM49514a = (int) C12934j.m49514a((styles == null || (gapValue = styles.getGapValue()) == null || (dp2 = gapValue.getDp()) == null) ? 16.0d : dp2.doubleValue());
        if (styles == null || (axisValue = styles.getAxisValue()) == null) {
            axisValue = StyleElements.Axis.HORIZONTAL;
        }
        if (axisValue == StyleElements.Axis.HORIZONTAL) {
            ConstraintLayout root = c11882eM45987c.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C10459n5.m41637a(root, c0320c, componentViews, arrayList, styles != null ? styles.getChildSizesValue() : null, styles != null ? styles.getAlignmentValue() : null, styles != null ? styles.getJustifyValue() : null, iM49514a);
        } else {
            ConstraintLayout root2 = c11882eM45987c.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            C10459n5.m41638b(root2, c0320c, componentViews, arrayList, styles != null ? styles.getAlignmentValue() : null, styles != null ? styles.getJustifyValue() : null, iM49514a);
        }
        if (styles != null) {
            uiComponentHelper.m41740d(new Function0() { // from class: qr.l
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10446m.m41614c(c11882eM45987c, styles);
                }
            });
        }
        c0320c.m1750c(c11882eM45987c.getRoot());
        ConstraintLayout root3 = c11882eM45987c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        return root3;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41614c(C11882e c11882e, ClickableStack.ClickableStackComponentStyle clickableStackComponentStyle) {
        ConstraintLayout root = c11882e.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C13391r.m51064b(root, clickableStackComponentStyle);
        return Unit.f28062a;
    }
}

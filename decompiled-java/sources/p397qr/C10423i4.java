package p397qr;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Mdoc;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.MdocComponent;
import org.jetbrains.annotations.NotNull;
import p346or.C9770f;
import p487ur.C11903z;
import p571xq.C12934j;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.i4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/f;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Mdoc;", "config", "Landroid/widget/LinearLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/f;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Mdoc;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10423i4 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final LinearLayout m41584b(@NotNull MdocComponent mdocComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final Mdoc config) {
        Intrinsics.checkNotNullParameter(mdocComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        LinearLayout linearLayout = new LinearLayout(uiComponentHelper.getContext());
        linearLayout.setOrientation(1);
        C11903z c11903zM46070c = C11903z.m46070c(LayoutInflater.from(linearLayout.getContext()), linearLayout, false);
        Intrinsics.checkNotNullExpressionValue(c11903zM46070c, "inflate(...)");
        linearLayout.addView(c11903zM46070c.getRoot());
        ConstraintLayout root = c11903zM46070c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 17;
        root.setLayoutParams(layoutParams2);
        final TextView textView = new TextView(linearLayout.getContext());
        textView.setId(C9770f.f36783k0);
        uiComponentHelper.m41740d(new Function0() { // from class: qr.h4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10423i4.m41585c(textView, config);
            }
        });
        linearLayout.addView(textView);
        ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = (int) C12934j.m49514a(8.0d);
        layoutParams4.gravity = 17;
        textView.setLayoutParams(layoutParams4);
        ConstraintLayout root2 = c11903zM46070c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        linearLayout.setTag(new C10430j4(root2, textView));
        return linearLayout;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41585c(TextView textView, Mdoc mdoc) {
        TextBasedComponentStyle errorLabelStyle;
        textView.setVisibility(8);
        Mdoc.MdocComponentStyle styles = mdoc.getStyles();
        if (styles != null && (errorLabelStyle = styles.getErrorLabelStyle()) != null) {
            C13381h0.m51043l(textView, errorLabelStyle, null, 2, null);
        }
        return Unit.f28062a;
    }
}

package p397qr;

import android.view.View;
import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: qr.m5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lqr/k5;", "Lqr/z5;", "uiComponentHelper", "Landroid/view/View;", "b", "(Lqr/k5;Lqr/z5;)Landroid/view/View;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10452m5 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final View m41628b(@NotNull final SpacerComponent spacerComponent, @NotNull C10543z5 uiComponentHelper) {
        Intrinsics.checkNotNullParameter(spacerComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        final View view = new View(uiComponentHelper.getContext());
        uiComponentHelper.m41740d(new Function0() { // from class: qr.l5
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10452m5.m41629c(view, spacerComponent);
            }
        });
        return view;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41629c(View view, SpacerComponent spacerComponent) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = C7285d.m30408c(spacerComponent.getHeight(), 1);
        layoutParams.width = C7285d.m30408c(spacerComponent.getWidth(), 1);
        view.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }
}

package p397qr;

import android.widget.ImageView;
import br.C1396h;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CombinedStepImagePreview;
import org.jetbrains.annotations.NotNull;
import p603yr.C13378g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.n0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lqr/l0;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/CombinedStepImagePreview;", "config", "Landroid/widget/ImageView;", "b", "(Lqr/l0;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/CombinedStepImagePreview;)Landroid/widget/ImageView;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10454n0 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ImageView m41633b(@NotNull ImagePreviewComponent imagePreviewComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final CombinedStepImagePreview config) {
        Intrinsics.checkNotNullParameter(imagePreviewComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C1396h c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
        uiComponentHelper.m41740d(new Function0() { // from class: qr.m0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10454n0.m41634c(c1396hM7626c, config);
            }
        });
        ImageView root = c1396hM7626c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41634c(C1396h c1396h, CombinedStepImagePreview combinedStepImagePreview) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C13378g.m51020b(imageView, combinedStepImagePreview.getStyles());
        return Unit.f28062a;
    }
}

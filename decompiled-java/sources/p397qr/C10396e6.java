package p397qr;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.VerifyPersonaButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.e6 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lqr/d6;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/VerifyPersonaButton;", "config", "Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", "a", "(Lqr/d6;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/VerifyPersonaButton;)Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10396e6 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final ButtonWithLoadingIndicator m41535a(@NotNull C10388d6 c10388d6, @NotNull C10543z5 uiComponentHelper, @NotNull VerifyPersonaButton config) {
        Intrinsics.checkNotNullParameter(c10388d6, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        if (c10388d6.getUrl() != null) {
            return C3390g.m18104e(c10388d6, uiComponentHelper, config);
        }
        return null;
    }
}

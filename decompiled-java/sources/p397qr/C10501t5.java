package p397qr;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextView;
import org.jetbrains.annotations.NotNull;
import p487ur.C11901x;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: qr.t5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lqr/r5;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Text;", "config", "Lcom/withpersona/sdk2/inquiry/shared/ui/PersonaTextView;", "b", "(Lqr/r5;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Text;)Lcom/withpersona/sdk2/inquiry/shared/ui/PersonaTextView;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10501t5 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final PersonaTextView m41688b(@NotNull TextComponent textComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final Text config) {
        Intrinsics.checkNotNullParameter(textComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11901x c11901xM46062c = C11901x.m46062c(uiComponentHelper.getLayoutInflater());
        Text.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            PersonaTextView textView = c11901xM46062c.f43634b;
            Intrinsics.checkNotNullExpressionValue(textView, "textView");
            C11100h.m43716e(textView, attributes.getText());
            uiComponentHelper.m41740d(new Function0() { // from class: qr.s5
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10501t5.m41689c(config, c11901xM46062c);
                }
            });
        }
        PersonaTextView root = c11901xM46062c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41689c(Text text, C11901x c11901x) {
        TextBasedComponentStyle styles = text.getStyles();
        if (styles != null) {
            PersonaTextView textView = c11901x.f43634b;
            Intrinsics.checkNotNullExpressionValue(textView, "textView");
            C13381h0.m51043l(textView, styles, null, 2, null);
        }
        return Unit.f28062a;
    }
}

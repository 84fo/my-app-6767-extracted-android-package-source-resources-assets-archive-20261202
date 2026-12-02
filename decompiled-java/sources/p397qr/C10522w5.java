package p397qr;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextView;
import org.jetbrains.annotations.NotNull;
import p487ur.C11902y;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: qr.w5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lqr/u5;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Title;", "config", "Lcom/withpersona/sdk2/inquiry/shared/ui/PersonaTextView;", "b", "(Lqr/u5;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Title;)Lcom/withpersona/sdk2/inquiry/shared/ui/PersonaTextView;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10522w5 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final PersonaTextView m41719b(@NotNull TitleComponent titleComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final Title config) {
        Intrinsics.checkNotNullParameter(titleComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11902y c11902yM46066c = C11902y.m46066c(uiComponentHelper.getLayoutInflater());
        Title.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            if (StringsKt.m30512p0(attributes.getText())) {
                c11902yM46066c.getRoot().setVisibility(8);
            } else {
                PersonaTextView textView = c11902yM46066c.f43636b;
                Intrinsics.checkNotNullExpressionValue(textView, "textView");
                C11100h.m43716e(textView, attributes.getText());
                uiComponentHelper.m41740d(new Function0() { // from class: qr.v5
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10522w5.m41720c(config, c11902yM46066c);
                    }
                });
            }
        }
        PersonaTextView root = c11902yM46066c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41720c(Title title, C11902y c11902y) {
        TextBasedComponentStyle styles = title.getStyles();
        if (styles != null) {
            PersonaTextView textView = c11902y.f43636b;
            Intrinsics.checkNotNullExpressionValue(textView, "textView");
            C13381h0.m51043l(textView, styles, null, 2, null);
        }
        return Unit.f28062a;
    }
}

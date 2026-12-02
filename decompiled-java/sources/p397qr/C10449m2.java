package p397qr;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputTextArea;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextAreaComponent;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p313nn.C8811t;
import p313nn.InterfaceC8810s;
import p487ur.C11892o;
import p603yr.C13373d0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.m2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputTextAreaComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputTextArea;", "config", "Lcom/google/android/material/textfield/TextInputLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputTextAreaComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputTextArea;)Lcom/google/android/material/textfield/TextInputLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10449m2 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final TextInputLayout m41616b(@NotNull InputTextAreaComponent inputTextAreaComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputTextArea config) {
        Intrinsics.checkNotNullParameter(inputTextAreaComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11892o c11892oM46027c = C11892o.m46027c(uiComponentHelper.getLayoutInflater());
        InputTextArea.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            InterfaceC8810s textController = inputTextAreaComponent.getTextController();
            TextInputEditText editText = c11892oM46027c.f43599b;
            Intrinsics.checkNotNullExpressionValue(editText, "editText");
            C8811t.m36197b(textController, editText);
            String label = attributes.getLabel();
            if (label != null) {
                c11892oM46027c.f43600c.setHint(label);
            }
            String placeholder = attributes.getPlaceholder();
            if (placeholder != null) {
                c11892oM46027c.f43600c.setPlaceholderText(placeholder);
                TextInputLayout inputLayout = c11892oM46027c.f43600c;
                Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
                C7368t.m30834a(inputLayout);
            }
            Integer rows = attributes.getRows();
            if (rows != null) {
                int iIntValue = rows.intValue();
                c11892oM46027c.f43599b.setMaxLines(iIntValue);
                c11892oM46027c.f43599b.setMinLines(iIntValue);
                c11892oM46027c.f43599b.setVerticalScrollBarEnabled(true);
            }
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.l2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10449m2.m41617c(config, c11892oM46027c);
            }
        });
        TextInputLayout root = c11892oM46027c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41617c(InputTextArea inputTextArea, C11892o c11892o) {
        InputTextBasedComponentStyle styles = inputTextArea.getStyles();
        if (styles != null) {
            TextInputLayout inputLayout = c11892o.f43600c;
            Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
            C13373d0.m50999k(inputLayout, styles);
        }
        return Unit.f28062a;
    }
}

package p397qr;

import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMultiSelect;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputSelectComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextInputLayout;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMultiSelectComponent;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p487ur.C11896s;
import p603yr.C13388o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: qr.w1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/d;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMultiSelect;", "config", "Lcom/google/android/material/textfield/TextInputLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/d;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMultiSelect;)Lcom/google/android/material/textfield/TextInputLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10518w1 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final TextInputLayout m41716b(@NotNull InputMultiSelectComponent inputMultiSelectComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputMultiSelect config) {
        Intrinsics.checkNotNullParameter(inputMultiSelectComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11896s c11896sM46042c = C11896s.m46042c(uiComponentHelper.getLayoutInflater());
        InputMultiSelect.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            String placeholder = attributes.getPlaceholder();
            if (placeholder != null && !StringsKt.m30512p0(placeholder)) {
                c11896sM46042c.getRoot().setPlaceholderText(attributes.getPlaceholder());
                c11896sM46042c.getRoot().setExpandedHintEnabled(false);
                PersonaTextInputLayout root = c11896sM46042c.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                C7368t.m30834a(root);
            }
            String label = attributes.getLabel();
            if (label != null) {
                c11896sM46042c.getRoot().setHint(label);
            }
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.v1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10518w1.m41717c(config, c11896sM46042c);
            }
        });
        PersonaTextInputLayout root2 = c11896sM46042c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41717c(InputMultiSelect inputMultiSelect, C11896s c11896s) {
        InputSelectComponentStyle styles = inputMultiSelect.getStyles();
        if (styles != null) {
            PersonaTextInputLayout listSelector = c11896s.f43619b;
            Intrinsics.checkNotNullExpressionValue(listSelector, "listSelector");
            C13388o.m51052i(listSelector, styles);
        }
        return Unit.f28062a;
    }
}

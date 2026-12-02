package p397qr;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMaskedText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMaskedTextComponent;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p226jq.C6910g;
import p261l2.C7418b;
import p313nn.C8811t;
import p346or.C9769e;
import p346or.C9770f;
import p487ur.C11899v;
import p603yr.C13373d0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: qr.u1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\n*\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputMaskedTextComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMaskedText;", "config", "Lcom/google/android/material/textfield/TextInputLayout;", "h", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputMaskedTextComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMaskedText;)Lcom/google/android/material/textfield/TextInputLayout;", "Lqr/f4;", "newState", BuildConfig.FLAVOR, "d", "(Lcom/google/android/material/textfield/TextInputLayout;Lqr/f4;)V", BuildConfig.FLAVOR, "mask", BuildConfig.FLAVOR, "g", "(Ljava/lang/String;)Z", "Landroid/text/Editable;", "f", "(Landroid/text/Editable;Ljava/lang/String;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10504u1 {
    /* JADX INFO: renamed from: d */
    public static final void m41701d(@NotNull final TextInputLayout textInputLayout, @NotNull MaskTextInputState newState) {
        EditText editText;
        final String mask;
        EditText editText2;
        EditText editText3;
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Object tag = textInputLayout.getTag(C9770f.f36775g0);
        if (Intrinsics.m30301c(tag instanceof MaskTextInputState ? (MaskTextInputState) tag : null, newState)) {
            return;
        }
        textInputLayout.setTag(C9770f.f36775g0, newState);
        String prefill = newState.getPrefill();
        if (prefill != null && (editText3 = textInputLayout.getEditText()) != null) {
            editText3.setText(prefill);
        }
        String label = newState.getLabel();
        if (label != null) {
            textInputLayout.setHint(label);
        }
        String placeholder = newState.getPlaceholder();
        if (placeholder != null) {
            textInputLayout.setPlaceholderText(placeholder);
            C7368t.m30834a(textInputLayout);
        }
        if (m41704g(newState.getMask()) && (editText2 = textInputLayout.getEditText()) != null) {
            editText2.setRawInputType(2);
        }
        if (Intrinsics.m30301c(newState.getSecure(), Boolean.TRUE) && (mask = newState.getMask()) != null) {
            textInputLayout.setEndIconMode(-1);
            textInputLayout.setEndIconDrawable(C7418b.m30986f(textInputLayout.getContext(), C9769e.f36719c));
            textInputLayout.setEndIconContentDescription(textInputLayout.getContext().getString(C6910g.f27259b0));
            EditText editText4 = textInputLayout.getEditText();
            if (editText4 != null) {
                editText4.setTransformationMethod(new C10395e5(mask));
            }
            textInputLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: qr.t1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10504u1.m41702e(textInputLayout, mask, view);
                }
            });
        }
        Object tag2 = textInputLayout.getTag(C9770f.f36797r0);
        C10409g4 c10409g4 = tag2 instanceof C10409g4 ? (C10409g4) tag2 : null;
        if (c10409g4 != null && (editText = textInputLayout.getEditText()) != null) {
            editText.removeTextChangedListener(c10409g4);
        }
        String mask2 = newState.getMask();
        if (mask2 == null || StringsKt.m30512p0(mask2)) {
            return;
        }
        C10409g4 c10409g5 = new C10409g4(newState.getMask());
        EditText editText5 = textInputLayout.getEditText();
        if (editText5 != null) {
            editText5.addTextChangedListener(c10409g5);
        }
        textInputLayout.setTag(C9770f.f36797r0, c10409g5);
    }

    /* JADX INFO: renamed from: e */
    public static final void m41702e(TextInputLayout textInputLayout, String str, View view) {
        EditText editText = textInputLayout.getEditText();
        boolean z10 = (editText != null ? editText.getTransformationMethod() : null) != null;
        EditText editText2 = textInputLayout.getEditText();
        if (editText2 != null) {
            editText2.setTransformationMethod(z10 ? null : new C10395e5(str));
        }
        textInputLayout.setEndIconDrawable(C7418b.m30986f(textInputLayout.getContext(), z10 ? C9769e.f36718b : C9769e.f36719c));
    }

    /* JADX INFO: renamed from: f */
    public static final void m41703f(Editable editable, String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            AbstractC10394e4 abstractC10394e4M41531a = AbstractC10394e4.INSTANCE.m41531a(cCharAt);
            while (i10 < editable.length()) {
                char cCharAt2 = editable.charAt(i10);
                if (abstractC10394e4M41531a.m41530a(cCharAt2)) {
                    sb2.append(cCharAt2);
                    i10++;
                    break;
                } else {
                    if (abstractC10394e4M41531a instanceof AbstractC10394e4.Literal) {
                        sb2.append(cCharAt);
                        break;
                    }
                    i10++;
                }
            }
        }
        editable.replace(0, editable.length(), sb2);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m41704g(String str) {
        if (str != null && !StringsKt.m30512p0(str)) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                AbstractC10394e4 abstractC10394e4M41531a = AbstractC10394e4.INSTANCE.m41531a(str.charAt(i10));
                if ((abstractC10394e4M41531a instanceof AbstractC10394e4.b) || (abstractC10394e4M41531a instanceof AbstractC10394e4.Literal)) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final TextInputLayout m41705h(@NotNull InputMaskedTextComponent inputMaskedTextComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputMaskedText config) {
        Intrinsics.checkNotNullParameter(inputMaskedTextComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11899v c11899vM46054c = C11899v.m46054c(uiComponentHelper.getLayoutInflater());
        TextInputLayout root = c11899vM46054c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        InputMaskedText.Attributes attributes = config.getAttributes();
        String prefill = attributes != null ? attributes.getPrefill() : null;
        InputMaskedText.Attributes attributes2 = config.getAttributes();
        String mask = attributes2 != null ? attributes2.getMask() : null;
        InputMaskedText.Attributes attributes3 = config.getAttributes();
        Boolean secure = attributes3 != null ? attributes3.getSecure() : null;
        InputMaskedText.Attributes attributes4 = config.getAttributes();
        String label = attributes4 != null ? attributes4.getLabel() : null;
        InputMaskedText.Attributes attributes5 = config.getAttributes();
        m41701d(root, new MaskTextInputState(prefill, mask, secure, label, attributes5 != null ? attributes5.getPlaceholder() : null));
        EditText editText = c11899vM46054c.getRoot().getEditText();
        if (editText != null) {
            C8811t.m36197b(inputMaskedTextComponent.getTextController(), editText);
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.s1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10504u1.m41706i(config, c11899vM46054c);
            }
        });
        TextInputLayout root2 = c11899vM46054c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m41706i(InputMaskedText inputMaskedText, C11899v c11899v) {
        InputTextBasedComponentStyle styles = inputMaskedText.getStyles();
        if (styles != null) {
            TextInputLayout root = c11899v.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C13373d0.m50999k(root, styles);
        }
        return Unit.f28062a;
    }
}

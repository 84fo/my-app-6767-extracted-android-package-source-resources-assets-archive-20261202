package p397qr;

import android.content.Context;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputPhoneNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputPhoneNumberComponent;
import java.util.List;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p313nn.C8811t;
import p487ur.C11890m;
import p571xq.C12931h0;
import p603yr.C13373d0;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11098f;
import sr.C11100h;

/* JADX INFO: renamed from: qr.b2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\r\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputPhoneNumberComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputPhoneNumber;", "config", "Lcom/google/android/material/textfield/TextInputLayout;", "c", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputPhoneNumberComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputPhoneNumber;)Lcom/google/android/material/textfield/TextInputLayout;", "Lur/m;", "binding", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onCountryInputClick", "e", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputPhoneNumberComponent;Lur/m;Lkotlin/jvm/functions/Function0;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10368b2 {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final TextInputLayout m41408c(@NotNull InputPhoneNumberComponent inputPhoneNumberComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputPhoneNumber config) {
        EditText editText;
        Intrinsics.checkNotNullParameter(inputPhoneNumberComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11890m c11890mM46019c = C11890m.m46019c(uiComponentHelper.getLayoutInflater());
        InputPhoneNumber.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            String prefill = attributes.getPrefill();
            if (prefill != null && (editText = c11890mM46019c.f43593b.getEditText()) != null) {
                editText.setText(prefill);
            }
            String label = attributes.getLabel();
            if (label != null) {
                c11890mM46019c.f43593b.setHint(label);
            }
            String placeholder = attributes.getPlaceholder();
            if (placeholder != null) {
                c11890mM46019c.f43593b.setPlaceholderText(placeholder);
                TextInputLayout inputLayout = c11890mM46019c.f43593b;
                Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
                C7368t.m30834a(inputLayout);
            }
            EditText editText2 = c11890mM46019c.f43593b.getEditText();
            if (editText2 != null) {
                C8811t.m36197b(inputPhoneNumberComponent.getTextController(), editText2);
                C12931h0.m49510a(editText2, new PhoneNumberFormattingTextWatcher(inputPhoneNumberComponent.getSelectedCountryCode()));
            }
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.a2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10368b2.m41409d(config, c11890mM46019c);
            }
        });
        c11890mM46019c.getRoot().setTag(c11890mM46019c);
        TextInputLayout root = c11890mM46019c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m41409d(InputPhoneNumber inputPhoneNumber, C11890m c11890m) {
        InputTextBasedComponentStyle styles = inputPhoneNumber.getStyles();
        if (styles != null) {
            TextView prefixTextView = c11890m.f43593b.getPrefixTextView();
            Intrinsics.checkNotNullExpressionValue(prefixTextView, "getPrefixTextView(...)");
            C13381h0.m51043l(prefixTextView, styles.getTextBasedStyle(), null, 2, null);
            TextInputLayout inputLayout = c11890m.f43593b;
            Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
            C13373d0.m50999k(inputLayout, styles);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m41410e(@NotNull InputPhoneNumberComponent inputPhoneNumberComponent, @NotNull C11890m binding, @NotNull final Function0<Unit> onCountryInputClick) {
        Intrinsics.checkNotNullParameter(inputPhoneNumberComponent, "<this>");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onCountryInputClick, "onCountryInputClick");
        binding.f43593b.setPrefixText(C11098f.f41140a.m43698i((Option) CollectionsKt.m30033d0(inputPhoneNumberComponent.getCountryCodeOptionsController().m43739b())));
        String selectedCountryCode = inputPhoneNumberComponent.getSelectedCountryCode();
        List<Option> listM17961l = inputPhoneNumberComponent.m17961l();
        if (selectedCountryCode == null && listM17961l.size() == 1) {
            inputPhoneNumberComponent.getCountryCodeOptionsController().m43740c(C7218o.m30201d(CollectionsKt.m30033d0(listM17961l)));
        }
        if (inputPhoneNumberComponent.getDisableCountryCodeSelection()) {
            binding.f43593b.getPrefixTextView().setOnClickListener(null);
            binding.f43593b.getPrefixTextView().setClickable(false);
        } else {
            binding.f43593b.getPrefixTextView().setOnClickListener(new View.OnClickListener() { // from class: qr.z1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10368b2.m41411f(onCountryInputClick, view);
                }
            });
        }
        TextView prefixTextView = binding.f43593b.getPrefixTextView();
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        prefixTextView.setBackground(C11100h.m43713b(context, binding.f43593b.getPrefixTextView().getTextColors().getDefaultColor(), (int) binding.f43593b.getPrefixTextView().getPaint().measureText(String.valueOf(binding.f43593b.getPrefixText())), inputPhoneNumberComponent.getActiveOptionBackgroundColor()));
        EditText editText = binding.f43593b.getEditText();
        if (editText != null) {
            C12931h0.m49510a(editText, new PhoneNumberFormattingTextWatcher(inputPhoneNumberComponent.getSelectedCountryCode()));
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m41411f(Function0 function0, View view) {
        function0.invoke();
    }
}

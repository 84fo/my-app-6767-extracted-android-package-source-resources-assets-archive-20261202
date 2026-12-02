package p397qr;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import org.jetbrains.annotations.NotNull;
import p313nn.C8811t;
import p313nn.InterfaceC8810s;
import p487ur.C11881d;
import p603yr.C13373d0;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11109q;

/* JADX INFO: renamed from: qr.q0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputAddress;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "g", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputAddress;)Landroidx/constraintlayout/widget/ConstraintLayout;", "other", "f", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;)Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;", BuildConfig.FLAVOR, "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputAddress;)Z", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10475q0 {
    /* JADX INFO: renamed from: e */
    public static final boolean m41658e(InputAddress inputAddress) {
        InputAddress.Attributes attributes = inputAddress.getAttributes();
        String prefillAddressStreet1 = attributes != null ? attributes.getPrefillAddressStreet1() : null;
        if (prefillAddressStreet1 != null && !StringsKt.m30512p0(prefillAddressStreet1)) {
            return false;
        }
        InputAddress.Attributes attributes2 = inputAddress.getAttributes();
        String prefillAddressStreet2 = attributes2 != null ? attributes2.getPrefillAddressStreet2() : null;
        if (prefillAddressStreet2 != null && !StringsKt.m30512p0(prefillAddressStreet2)) {
            return false;
        }
        InputAddress.Attributes attributes3 = inputAddress.getAttributes();
        String prefillAddressCity = attributes3 != null ? attributes3.getPrefillAddressCity() : null;
        if (prefillAddressCity != null && !StringsKt.m30512p0(prefillAddressCity)) {
            return false;
        }
        InputAddress.Attributes attributes4 = inputAddress.getAttributes();
        String prefillAddressPostalCode = attributes4 != null ? attributes4.getPrefillAddressPostalCode() : null;
        if (prefillAddressPostalCode != null && !StringsKt.m30512p0(prefillAddressPostalCode)) {
            return false;
        }
        InputAddress.Attributes attributes5 = inputAddress.getAttributes();
        String prefillAddressSubdivision = attributes5 != null ? attributes5.getPrefillAddressSubdivision() : null;
        return prefillAddressSubdivision == null || StringsKt.m30512p0(prefillAddressSubdivision);
    }

    /* JADX INFO: renamed from: f */
    public static final InputAddressComponent m41659f(InputAddressComponent inputAddressComponent, InputAddressComponent inputAddressComponent2) {
        inputAddressComponent.m17862L(inputAddressComponent2.getIsAddressFieldCollapsed());
        inputAddressComponent.m17865O(inputAddressComponent2.getTextControllerForAddressStreet1());
        inputAddressComponent.m17866P(inputAddressComponent2.getTextControllerForAddressStreet2());
        inputAddressComponent.m17863M(inputAddressComponent2.getTextControllerForAddressCity());
        inputAddressComponent.m17867R(inputAddressComponent2.getTextControllerForAddressSubdivision());
        inputAddressComponent.m17864N(inputAddressComponent2.getTextControllerForAddressPostalCode());
        return inputAddressComponent;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final ConstraintLayout m41660g(@NotNull final InputAddressComponent inputAddressComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputAddress config) {
        Intrinsics.checkNotNullParameter(inputAddressComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11881d c11881dM45983c = C11881d.m45983c(uiComponentHelper.getLayoutInflater());
        InputAddress.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            InterfaceC8810s interfaceC8810sMo17877l = inputAddressComponent.getTextControllerForAddressStreet1();
            EditText editText = c11881dM45983c.f43542d.getEditText();
            Intrinsics.checkNotNull(editText);
            C8811t.m36197b(interfaceC8810sMo17877l, editText);
            InterfaceC8810s interfaceC8810sMo17877l2 = inputAddressComponent.getTextControllerForAddressStreet1();
            EditText editText2 = c11881dM45983c.f43544f.getEditText();
            Intrinsics.checkNotNull(editText2);
            C8811t.m36197b(interfaceC8810sMo17877l2, editText2);
            InterfaceC8810s interfaceC8810sMo17878n = inputAddressComponent.getTextControllerForAddressStreet2();
            EditText editText3 = c11881dM45983c.f43552n.getEditText();
            Intrinsics.checkNotNull(editText3);
            C8811t.m36197b(interfaceC8810sMo17878n, editText3);
            InterfaceC8810s interfaceC8810sMo17872a = inputAddressComponent.getTextControllerForAddressCity();
            EditText editText4 = c11881dM45983c.f43540b.getEditText();
            Intrinsics.checkNotNull(editText4);
            C8811t.m36197b(interfaceC8810sMo17872a, editText4);
            InterfaceC8810s interfaceC8810sMo17874g = inputAddressComponent.getTextControllerForAddressSubdivision();
            EditText editText5 = c11881dM45983c.f43551m.getEditText();
            Intrinsics.checkNotNull(editText5);
            C8811t.m36197b(interfaceC8810sMo17874g, editText5);
            InterfaceC8810s interfaceC8810sMo17873f = inputAddressComponent.getTextControllerForAddressPostalCode();
            EditText editText6 = c11881dM45983c.f43550l.getEditText();
            Intrinsics.checkNotNull(editText6);
            C8811t.m36197b(interfaceC8810sMo17873f, editText6);
            String placeholderAutocomplete = attributes.getPlaceholderAutocomplete();
            if (placeholderAutocomplete != null) {
                c11881dM45983c.f43542d.setHint(placeholderAutocomplete);
            }
            String placeholderAddressStreet1 = attributes.getPlaceholderAddressStreet1();
            if (placeholderAddressStreet1 != null) {
                c11881dM45983c.f43544f.setHint(placeholderAddressStreet1);
            }
            String placeholderAddressStreet2 = attributes.getPlaceholderAddressStreet2();
            if (placeholderAddressStreet2 != null) {
                c11881dM45983c.f43552n.setHint(placeholderAddressStreet2);
            }
            String placeholderAddressCity = attributes.getPlaceholderAddressCity();
            if (placeholderAddressCity != null) {
                c11881dM45983c.f43540b.setHint(placeholderAddressCity);
            }
            boolean zM30301c = Intrinsics.m30301c(attributes.getSelectedCountryCode(), "US");
            c11881dM45983c.f43551m.setHint(zM30301c ? attributes.getPlaceholderAddressSubdivisionUs() : attributes.getPlaceholderAddressSubdivision());
            c11881dM45983c.f43550l.setHint(zM30301c ? attributes.getPlaceholderAddressPostalCodeUs() : attributes.getPlaceholderAddressPostalCode());
            String label = attributes.getLabel();
            if (label != null) {
                c11881dM45983c.f43549k.setText(label);
            }
            String editAddressManuallyPrompt = attributes.getEditAddressManuallyPrompt();
            if (editAddressManuallyPrompt != null) {
                c11881dM45983c.f43541c.setText(editAddressManuallyPrompt);
            }
        }
        c11881dM45983c.getRoot().setTag(c11881dM45983c);
        uiComponentHelper.m41740d(new Function0() { // from class: qr.o0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10475q0.m41662i(config, c11881dM45983c);
            }
        });
        c11881dM45983c.f43541c.setOnClickListener(new View.OnClickListener() { // from class: qr.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10475q0.m41661h(inputAddressComponent, view);
            }
        });
        c11881dM45983c.getRoot().setTag(c11881dM45983c);
        ConstraintLayout constraintLayoutM45985b = c11881dM45983c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM45985b, "getRoot(...)");
        return constraintLayoutM45985b;
    }

    /* JADX INFO: renamed from: h */
    public static final void m41661h(InputAddressComponent inputAddressComponent, View view) {
        inputAddressComponent.m17861J(Boolean.FALSE);
        C11109q c11109qMo17882r = inputAddressComponent.getIsAddressFieldCollapsed();
        Boolean boolM17860H = inputAddressComponent.getIsAddressComponentsCollapsed();
        c11109qMo17882r.m43749c(boolM17860H != null ? boolM17860H.booleanValue() : false);
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m41662i(InputAddress inputAddress, C11881d c11881d) {
        InputTextBasedComponentStyle inputTextStyle;
        TextBasedComponentStyle expandComponentsButtonStyle;
        InputAddress.AddressComponentStyle styles = inputAddress.getStyles();
        if (styles != null && (expandComponentsButtonStyle = styles.getExpandComponentsButtonStyle()) != null) {
            TextView addressExpandComponentsButton = c11881d.f43541c;
            Intrinsics.checkNotNullExpressionValue(addressExpandComponentsButton, "addressExpandComponentsButton");
            C13381h0.m51043l(addressExpandComponentsButton, expandComponentsButtonStyle, null, 2, null);
        }
        InputAddress.AddressComponentStyle styles2 = inputAddress.getStyles();
        if (styles2 != null && (inputTextStyle = styles2.getInputTextStyle()) != null) {
            TextView addressLabel = c11881d.f43549k;
            Intrinsics.checkNotNullExpressionValue(addressLabel, "addressLabel");
            C13381h0.m51043l(addressLabel, inputTextStyle.getLabelTextBasedStyle(), null, 2, null);
            TextInputLayout addressFieldCollapsed = c11881d.f43542d;
            Intrinsics.checkNotNullExpressionValue(addressFieldCollapsed, "addressFieldCollapsed");
            C13373d0.m50999k(addressFieldCollapsed, inputTextStyle);
            TextInputLayout addressFieldExpanded = c11881d.f43544f;
            Intrinsics.checkNotNullExpressionValue(addressFieldExpanded, "addressFieldExpanded");
            C13373d0.m50999k(addressFieldExpanded, inputTextStyle);
            TextInputLayout addressSuite = c11881d.f43552n;
            Intrinsics.checkNotNullExpressionValue(addressSuite, "addressSuite");
            C13373d0.m50999k(addressSuite, inputTextStyle);
            TextInputLayout addressCity = c11881d.f43540b;
            Intrinsics.checkNotNullExpressionValue(addressCity, "addressCity");
            C13373d0.m50999k(addressCity, inputTextStyle);
            TextInputLayout addressSubdivision = c11881d.f43551m;
            Intrinsics.checkNotNullExpressionValue(addressSubdivision, "addressSubdivision");
            C13373d0.m50999k(addressSubdivision, inputTextStyle);
            TextInputLayout addressPostalCode = c11881d.f43550l;
            Intrinsics.checkNotNullExpressionValue(addressPostalCode, "addressPostalCode");
            C13373d0.m50999k(addressPostalCode, inputTextStyle);
        }
        return Unit.f28062a;
    }
}

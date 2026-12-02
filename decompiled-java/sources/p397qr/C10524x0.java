package p397qr;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckbox;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckboxGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.OptionWithDescription;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxGroupComponent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p487ur.C11886i;
import p487ur.C11887j;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11107o;

/* JADX INFO: renamed from: qr.x0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckboxGroup;", "config", "Landroid/widget/LinearLayout;", "c", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckboxGroup;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10524x0 {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final LinearLayout m41723c(@NotNull final InputCheckboxGroupComponent inputCheckboxGroupComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputCheckboxGroup config) {
        List<OptionWithDescription> listM30215k;
        String str;
        TextBasedComponentStyle errorTextStyle;
        List<String> prefill;
        Intrinsics.checkNotNullParameter(inputCheckboxGroupComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11887j c11887jM46007c = C11887j.m46007c(uiComponentHelper.getLayoutInflater());
        InputCheckboxGroup.Attributes attributes = config.getAttributes();
        final ArrayList arrayList = new ArrayList();
        Set setQ0 = (attributes == null || (prefill = attributes.getPrefill()) == null) ? null : CollectionsKt.m30018Q0(prefill);
        if (attributes == null || (listM30215k = attributes.getOptions()) == null) {
            listM30215k = C7220p.m30215k();
        }
        for (OptionWithDescription optionWithDescription : listM30215k) {
            InputCheckbox inputCheckbox = new InputCheckbox(optionWithDescription.getValue(), new InputCheckbox.Attributes(Boolean.valueOf(setQ0 != null && setQ0.contains(optionWithDescription.getValue())), optionWithDescription.getText(), optionWithDescription.getDescriptionText(), attributes != null ? attributes.getHidden() : null, attributes != null ? attributes.getDisabled() : null), config.getStyles());
            InputCheckboxComponent inputCheckboxComponent = new InputCheckboxComponent(inputCheckbox, setQ0 != null && setQ0.contains(optionWithDescription.getValue()) == r17);
            C11886i c11886iM46004d = C11886i.m46004d(uiComponentHelper.getLayoutInflater(), c11887jM46007c.f43581b, false);
            Intrinsics.checkNotNullExpressionValue(c11886iM46004d, "inflate(...)");
            c11887jM46007c.f43581b.addView(C10503u0.m41694e(inputCheckboxComponent, uiComponentHelper, c11886iM46004d, inputCheckbox));
            c11886iM46004d.f43576b.setTag(optionWithDescription.getValue());
            if (inputCheckboxGroupComponent.getStringSetController().m43742b().contains(optionWithDescription.getValue())) {
                c11886iM46004d.f43576b.setChecked(r17);
            }
            MaterialCheckBox checkbox = c11886iM46004d.f43576b;
            Intrinsics.checkNotNullExpressionValue(checkbox, "checkbox");
            arrayList.add(checkbox);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((MaterialCheckBox) obj).m12739c(new MaterialCheckBox.InterfaceC2645b() { // from class: qr.v0
                @Override // com.google.android.material.checkbox.MaterialCheckBox.InterfaceC2645b
                /* JADX INFO: renamed from: a */
                public final void mo12749a(MaterialCheckBox materialCheckBox, int i11) {
                    C10524x0.m41724d(inputCheckboxGroupComponent, arrayList, materialCheckBox, i11);
                }
            });
        }
        InputCheckbox.InputCheckboxComponentStyle styles = config.getStyles();
        if (styles == null || (errorTextStyle = styles.getErrorTextStyle()) == null) {
            str = null;
        } else {
            TextView checkboxGroupError = c11887jM46007c.f43582c;
            Intrinsics.checkNotNullExpressionValue(checkboxGroupError, "checkboxGroupError");
            str = null;
            C13381h0.m51043l(checkboxGroupError, errorTextStyle, null, 2, null);
        }
        String label = attributes != null ? attributes.getLabel() : str;
        if (label == null || label.length() == 0) {
            c11887jM46007c.f43583d.setVisibility(8);
        } else {
            c11887jM46007c.f43583d.setVisibility(0);
            c11887jM46007c.f43583d.setText(label);
            uiComponentHelper.m41740d(new Function0() { // from class: qr.w0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10524x0.m41725e(config, c11887jM46007c);
                }
            });
        }
        c11887jM46007c.getRoot().setTag(c11887jM46007c);
        LinearLayout root = c11887jM46007c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: d */
    public static final void m41724d(InputCheckboxGroupComponent inputCheckboxGroupComponent, List list, MaterialCheckBox checkBox, int i10) {
        Intrinsics.checkNotNullParameter(checkBox, "checkBox");
        m41726f(inputCheckboxGroupComponent, list);
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m41725e(InputCheckboxGroup inputCheckboxGroup, C11887j c11887j) {
        TextBasedComponentStyle textBasedStyle;
        InputCheckbox.InputCheckboxComponentStyle styles = inputCheckboxGroup.getStyles();
        if (styles != null && (textBasedStyle = styles.getTextBasedStyle()) != null) {
            TextView checkboxGroupLabel = c11887j.f43583d;
            Intrinsics.checkNotNullExpressionValue(checkboxGroupLabel, "checkboxGroupLabel");
            C13381h0.m51043l(checkboxGroupLabel, textBasedStyle, null, 2, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public static final void m41726f(InputCheckboxGroupComponent inputCheckboxGroupComponent, List<MaterialCheckBox> list) {
        String str;
        C11107o stringSetController = inputCheckboxGroupComponent.getStringSetController();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MaterialCheckBox materialCheckBox : list) {
            if (materialCheckBox.isChecked()) {
                Object tag = materialCheckBox.getTag();
                Intrinsics.m30302d(tag, "null cannot be cast to non-null type kotlin.String");
                str = (String) tag;
            } else {
                str = null;
            }
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        stringSetController.m43743c(linkedHashSet);
    }
}

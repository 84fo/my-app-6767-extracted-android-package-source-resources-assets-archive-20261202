package p397qr;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.graphics.C0339c;
import bs.C1400d;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputRadioGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.OptionWithDescription;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputRadioGroupComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p217jc.C6833b;
import p217jc.C6835d;
import p299n2.C8591h;
import p487ur.C11879b;
import p487ur.C11891n;
import p571xq.C12957z;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: qr.h2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputRadioGroupComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputRadioGroup;", "config", "Landroid/widget/LinearLayout;", "f", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputRadioGroupComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputRadioGroup;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10414h2 {
    @NotNull
    /* JADX INFO: renamed from: f */
    public static final LinearLayout m41572f(@NotNull final InputRadioGroupComponent inputRadioGroupComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputRadioGroup config) {
        List<OptionWithDescription> listM30215k;
        TextBasedComponentStyle errorTextStyle;
        Intrinsics.checkNotNullParameter(inputRadioGroupComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11891n c11891nM46023c = C11891n.m46023c(uiComponentHelper.getLayoutInflater());
        InputRadioGroup.Attributes attributes = config.getAttributes();
        final ArrayList arrayList = new ArrayList();
        if (attributes == null || (listM30215k = attributes.getOptions()) == null) {
            listM30215k = C7220p.m30215k();
        }
        for (final OptionWithDescription optionWithDescription : listM30215k) {
            final C11879b c11879bM45976c = C11879b.m45976c(uiComponentHelper.getLayoutInflater(), c11891nM46023c.getRoot(), false);
            TextView radioButtonLabel = c11879bM45976c.f43531d;
            Intrinsics.checkNotNullExpressionValue(radioButtonLabel, "radioButtonLabel");
            C11100h.m43716e(radioButtonLabel, optionWithDescription.getText());
            String descriptionText = optionWithDescription.getDescriptionText();
            if (descriptionText == null || StringsKt.m30512p0(descriptionText)) {
                c11879bM45976c.f43530c.setVisibility(8);
            } else {
                c11879bM45976c.f43530c.setVisibility(0);
                TextView radioButtonDescription = c11879bM45976c.f43530c;
                Intrinsics.checkNotNullExpressionValue(radioButtonDescription, "radioButtonDescription");
                C11100h.m43716e(radioButtonDescription, descriptionText);
            }
            uiComponentHelper.m41740d(new Function0() { // from class: qr.c2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10414h2.m41574h(config, c11879bM45976c);
                }
            });
            c11879bM45976c.f43529b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qr.d2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    C10414h2.m41575i(arrayList, config, optionWithDescription, inputRadioGroupComponent, compoundButton, z10);
                }
            });
            c11879bM45976c.getRoot().setOnClickListener(new View.OnClickListener() { // from class: qr.e2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10414h2.m41573g(c11879bM45976c, view);
                }
            });
            c11891nM46023c.f43595b.addView(c11879bM45976c.getRoot());
            MaterialRadioButton radioButton = c11879bM45976c.f43529b;
            Intrinsics.checkNotNullExpressionValue(radioButton, "radioButton");
            arrayList.add(radioButton);
            if (Intrinsics.m30301c(inputRadioGroupComponent.getTextController().mo36194b(), optionWithDescription.getValue())) {
                c11879bM45976c.f43529b.setChecked(true);
            }
        }
        InputRadioGroup.InputRadioGroupComponentStyle styles = config.getStyles();
        if (styles != null && (errorTextStyle = styles.getErrorTextStyle()) != null) {
            TextView radioGroupError = c11891nM46023c.f43596c;
            Intrinsics.checkNotNullExpressionValue(radioGroupError, "radioGroupError");
            C13381h0.m51043l(radioGroupError, errorTextStyle, null, 2, null);
        }
        String label = attributes != null ? attributes.getLabel() : null;
        if (label == null || label.length() == 0) {
            c11891nM46023c.f43597d.setVisibility(8);
        } else {
            c11891nM46023c.f43597d.setVisibility(0);
            c11891nM46023c.f43597d.setText(label);
            uiComponentHelper.m41740d(new Function0() { // from class: qr.f2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10414h2.m41576j(config, c11891nM46023c);
                }
            });
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.g2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10414h2.m41577k(config, c11891nM46023c);
            }
        });
        c11891nM46023c.getRoot().setTag(c11891nM46023c);
        LinearLayout root = c11891nM46023c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: g */
    public static final void m41573g(C11879b c11879b, View view) {
        if (c11879b.f43529b.isChecked()) {
            return;
        }
        c11879b.f43529b.setChecked(true);
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m41574h(InputRadioGroup inputRadioGroup, C11879b c11879b) {
        AttributeStyles.TextBasedTextColorStyle textColorHighlight;
        StyleElements.SimpleElementColor base;
        StyleElements.SimpleElementColorValue base2;
        Integer value;
        int iM49557d;
        TextBasedComponentStyle textBasedStyle;
        AttributeStyles.TextBasedTextColorStyle textColor;
        StyleElements.SimpleElementColor base3;
        StyleElements.SimpleElementColorValue base4;
        Integer value2;
        TextBasedComponentStyle descriptionTextStyle;
        TextBasedComponentStyle textBasedStyle2;
        InputRadioGroup.InputRadioGroupComponentStyle styles = inputRadioGroup.getStyles();
        if (styles != null && (textBasedStyle2 = styles.getTextBasedStyle()) != null) {
            TextView radioButtonLabel = c11879b.f43531d;
            Intrinsics.checkNotNullExpressionValue(radioButtonLabel, "radioButtonLabel");
            C13381h0.m51043l(radioButtonLabel, textBasedStyle2, null, 2, null);
        }
        InputRadioGroup.InputRadioGroupComponentStyle styles2 = inputRadioGroup.getStyles();
        if (styles2 != null && (descriptionTextStyle = styles2.getDescriptionTextStyle()) != null) {
            TextView radioButtonDescription = c11879b.f43530c;
            Intrinsics.checkNotNullExpressionValue(radioButtonDescription, "radioButtonDescription");
            C13381h0.m51043l(radioButtonDescription, descriptionTextStyle, null, 2, null);
        }
        InputRadioGroup.InputRadioGroupComponentStyle styles3 = inputRadioGroup.getStyles();
        if (styles3 == null || (textColorHighlight = styles3.getTextColorHighlight()) == null || (base = textColorHighlight.getBase()) == null || (base2 = base.getBase()) == null || (value = base2.getValue()) == null) {
            c11879b.f43529b.setButtonTintList(ColorStateList.valueOf(C0339c.m1924l(c11879b.f43531d.getCurrentTextColor(), 150)));
        } else {
            int iIntValue = value.intValue();
            InputRadioGroup.InputRadioGroupComponentStyle styles4 = inputRadioGroup.getStyles();
            if (styles4 == null || (textBasedStyle = styles4.getTextBasedStyle()) == null || (textColor = textBasedStyle.getTextColor()) == null || (base3 = textColor.getBase()) == null || (base4 = base3.getBase()) == null || (value2 = base4.getValue()) == null) {
                Context context = c11879b.f43531d.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iM49557d = C12957z.m49557d(context, C6833b.f26319j, null, false, 6, null);
            } else {
                iM49557d = value2.intValue();
            }
            c11879b.f43529b.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{C0339c.m1924l(iM49557d, (int) (C8591h.m35378g(c11879b.f43531d.getContext().getResources(), C6835d.f26346A) * 255)), iM49557d, iIntValue}));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public static final void m41575i(List list, InputRadioGroup inputRadioGroup, OptionWithDescription optionWithDescription, InputRadioGroupComponent inputRadioGroupComponent, CompoundButton button, boolean z10) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (z10) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.m30301c((RadioButton) obj, button)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                ((RadioButton) obj2).setChecked(false);
            }
            m41578l(inputRadioGroupComponent, inputRadioGroup, optionWithDescription.getText());
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m41576j(InputRadioGroup inputRadioGroup, C11891n c11891n) {
        TextBasedComponentStyle textBasedStyle;
        InputRadioGroup.InputRadioGroupComponentStyle styles = inputRadioGroup.getStyles();
        if (styles != null && (textBasedStyle = styles.getTextBasedStyle()) != null) {
            TextView radioGroupLabel = c11891n.f43597d;
            Intrinsics.checkNotNullExpressionValue(radioGroupLabel, "radioGroupLabel");
            C13381h0.m51043l(radioGroupLabel, textBasedStyle, null, 2, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m41577k(InputRadioGroup inputRadioGroup, C11891n c11891n) {
        StyleElements.SizeSet margins;
        InputRadioGroup.InputRadioGroupComponentStyle styles = inputRadioGroup.getStyles();
        if (styles != null && (margins = styles.getMargins()) != null) {
            LinearLayout root = c11891n.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C1400d.m7632c(root, margins);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final void m41578l(InputRadioGroupComponent inputRadioGroupComponent, InputRadioGroup inputRadioGroup, String str) {
        List<OptionWithDescription> options;
        Object next;
        InputRadioGroup.Attributes attributes = inputRadioGroup.getAttributes();
        String value = null;
        if (attributes != null && (options = attributes.getOptions()) != null) {
            Iterator<T> it = options.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m30301c(((OptionWithDescription) next).getText(), str));
            OptionWithDescription optionWithDescription = (OptionWithDescription) next;
            if (optionWithDescription != null) {
                value = optionWithDescription.getValue();
            }
        }
        if (value != null) {
            inputRadioGroupComponent.getTextController().mo36195c(value);
        }
    }
}

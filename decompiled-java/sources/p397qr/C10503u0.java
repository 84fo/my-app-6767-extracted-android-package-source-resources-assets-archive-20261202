package p397qr;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.C0339c;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckbox;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxComponent;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import p217jc.C6833b;
import p217jc.C6835d;
import p299n2.C8591h;
import p487ur.C11886i;
import p571xq.C12934j;
import p571xq.C12957z;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: qr.u0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckbox;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "d", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckbox;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Lur/i;", "binding", "e", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxComponent;Lqr/z5;Lur/i;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckbox;)Landroidx/constraintlayout/widget/ConstraintLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10503u0 {
    @NotNull
    /* JADX INFO: renamed from: d */
    public static final ConstraintLayout m41693d(@NotNull InputCheckboxComponent inputCheckboxComponent, @NotNull C10543z5 uiComponentHelper, @NotNull InputCheckbox config) {
        Intrinsics.checkNotNullParameter(inputCheckboxComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        C11886i c11886iM46003c = C11886i.m46003c(uiComponentHelper.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c11886iM46003c, "inflate(...)");
        return m41694e(inputCheckboxComponent, uiComponentHelper, c11886iM46003c, config);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final ConstraintLayout m41694e(@NotNull final InputCheckboxComponent inputCheckboxComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final C11886i binding, @NotNull final InputCheckbox config) {
        AttributeStyles.TextBasedTextColorStyle textColorHighlight;
        StyleElements.SimpleElementColor base;
        StyleElements.SimpleElementColorValue base2;
        Integer value;
        StyleElements.SimpleElementColor base3;
        StyleElements.SimpleElementColorValue base4;
        Integer value2;
        Intrinsics.checkNotNullParameter(inputCheckboxComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = uiComponentHelper.getContext();
        binding.f43576b.setChecked(inputCheckboxComponent.getTwoStateViewController().m43748b());
        binding.f43576b.setClickable(false);
        binding.f43576b.setFocusable(false);
        InputCheckbox.Attributes attributes = config.getAttributes();
        String label = attributes != null ? attributes.getLabel() : null;
        if (label == null || StringsKt.m30512p0(label)) {
            binding.f43579e.setVisibility(8);
        } else {
            binding.f43579e.setVisibility(0);
            TextView checkboxLabel = binding.f43579e;
            Intrinsics.checkNotNullExpressionValue(checkboxLabel, "checkboxLabel");
            C11100h.m43716e(checkboxLabel, label);
        }
        InputCheckbox.Attributes attributes2 = config.getAttributes();
        String descriptionText = attributes2 != null ? attributes2.getDescriptionText() : null;
        if (descriptionText == null || StringsKt.m30512p0(descriptionText)) {
            binding.f43577c.setVisibility(8);
        } else {
            binding.f43577c.setVisibility(0);
            TextView checkboxDescription = binding.f43577c;
            Intrinsics.checkNotNullExpressionValue(checkboxDescription, "checkboxDescription");
            C11100h.m43716e(checkboxDescription, descriptionText);
        }
        binding.f43576b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qr.r0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                C10503u0.m41695f(inputCheckboxComponent, compoundButton, z10);
            }
        });
        binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: qr.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10503u0.m41696g(binding, view);
            }
        });
        InputCheckbox.InputCheckboxComponentStyle styles = config.getStyles();
        if (styles != null && (textColorHighlight = styles.getTextColorHighlight()) != null && (base = textColorHighlight.getBase()) != null && (base2 = base.getBase()) != null && (value = base2.getValue()) != null) {
            int iIntValue = value.intValue();
            AttributeStyles.InputCheckboxTextColorStyle textColor = styles.getTextColor();
            int iM49557d = (textColor == null || (base3 = textColor.getBase()) == null || (base4 = base3.getBase()) == null || (value2 = base4.getValue()) == null) ? C12957z.m49557d(context, C6833b.f26319j, null, false, 6, null) : value2.intValue();
            binding.f43576b.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{C0339c.m1924l(iM49557d, (int) (C8591h.m35378g(context.getResources(), C6835d.f26346A) * 255)), iM49557d, iIntValue}));
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.t0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10503u0.m41697h(config, binding);
            }
        });
        binding.getRoot().setTag(binding);
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: f */
    public static final void m41695f(InputCheckboxComponent inputCheckboxComponent, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        inputCheckboxComponent.getTwoStateViewController().m43749c(z10);
    }

    /* JADX INFO: renamed from: g */
    public static final void m41696g(C11886i c11886i, View view) {
        c11886i.f43576b.toggle();
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m41697h(InputCheckbox inputCheckbox, C11886i c11886i) {
        TextBasedComponentStyle errorTextStyle;
        TextBasedComponentStyle descriptionTextStyle;
        TextBasedComponentStyle textBasedStyle;
        InputCheckbox.InputCheckboxComponentStyle styles = inputCheckbox.getStyles();
        if (styles != null && (textBasedStyle = styles.getTextBasedStyle()) != null) {
            TextView checkboxLabel = c11886i.f43579e;
            Intrinsics.checkNotNullExpressionValue(checkboxLabel, "checkboxLabel");
            C13381h0.m51043l(checkboxLabel, textBasedStyle, null, 2, null);
        }
        InputCheckbox.InputCheckboxComponentStyle styles2 = inputCheckbox.getStyles();
        if (styles2 != null && (descriptionTextStyle = styles2.getDescriptionTextStyle()) != null) {
            TextView checkboxDescription = c11886i.f43577c;
            Intrinsics.checkNotNullExpressionValue(checkboxDescription, "checkboxDescription");
            C13381h0.m51043l(checkboxDescription, descriptionTextStyle, null, 2, null);
        }
        InputCheckbox.InputCheckboxComponentStyle styles3 = inputCheckbox.getStyles();
        if (styles3 != null && (errorTextStyle = styles3.getErrorTextStyle()) != null) {
            TextView checkboxError = c11886i.f43578d;
            Intrinsics.checkNotNullExpressionValue(checkboxError, "checkboxError");
            C13381h0.m51043l(checkboxError, errorTextStyle, null, 2, null);
        }
        TextView checkboxLabel2 = c11886i.f43579e;
        Intrinsics.checkNotNullExpressionValue(checkboxLabel2, "checkboxLabel");
        ViewGroup.LayoutParams layoutParams = checkboxLabel2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
        TextView checkboxLabel3 = c11886i.f43579e;
        Intrinsics.checkNotNullExpressionValue(checkboxLabel3, "checkboxLabel");
        int iM30835a = C7369u.m30835a(checkboxLabel3);
        TextView checkboxDescription2 = c11886i.f43577c;
        Intrinsics.checkNotNullExpressionValue(checkboxDescription2, "checkboxDescription");
        int iM30835a2 = iM30835a + C7369u.m30835a(checkboxDescription2);
        if (iM30835a2 != 0) {
            if (iM30835a2 != 1) {
                ((ViewGroup.MarginLayoutParams) c0315b).topMargin = (int) C12934j.m49514a(4.0d);
            } else {
                ((ViewGroup.MarginLayoutParams) c0315b).topMargin = (int) C12934j.m49514a(0.0d);
            }
        }
        checkboxLabel2.setLayoutParams(c0315b);
        return Unit.f28062a;
    }
}

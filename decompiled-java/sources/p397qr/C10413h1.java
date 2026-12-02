package p397qr;

import android.graphics.drawable.ColorDrawable;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bs.C1400d;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputDate;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputSelectComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputDateComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p313nn.C8811t;
import p313nn.InterfaceC8810s;
import p346or.C9771g;
import p487ur.C11883f;
import p603yr.C13373d0;
import p603yr.C13381h0;
import p603yr.C13388o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import pr.C10104a;
import sr.C11099g;

/* JADX INFO: renamed from: qr.h1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputDateComponent;", "Lqr/z5;", "uiComponentHelper", "Lsr/g;", "dateController", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputDate;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputDateComponent;Lqr/z5;Lsr/g;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputDate;)Landroidx/constraintlayout/widget/ConstraintLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10413h1 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ConstraintLayout m41564b(@NotNull InputDateComponent inputDateComponent, @NotNull C10543z5 uiComponentHelper, @NotNull C11099g dateController, @NotNull InputDate config) {
        AttributeStyles.DateSelectBackgroundColorStyle backgroundColor;
        Integer inputSelectBackgroundColor;
        InputSelectComponentStyle inputSelectStyle;
        Intrinsics.checkNotNullParameter(inputDateComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(dateController, "dateController");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11883f c11883fM45991c = C11883f.m45991c(uiComponentHelper.getLayoutInflater());
        final InputDate.InputDateComponentStyle styles = config.getStyles();
        InputDate.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            c11883fM45991c.f43562b.setText(attributes.getLabel());
            List<String> textMonths = attributes.getTextMonths();
            if (textMonths == null) {
                textMonths = C7220p.m30215k();
            }
            C10104a c10104a = new C10104a(uiComponentHelper.getContext(), C9771g.f36821g, textMonths, (styles == null || (inputSelectStyle = styles.getInputSelectStyle()) == null) ? null : inputSelectStyle.getTextBasedStyle());
            InterfaceC8810s interfaceC8810sM43706d = dateController.getMonthController();
            AutoCompleteTextView monthEditText = c11883fM45991c.f43567g;
            Intrinsics.checkNotNullExpressionValue(monthEditText, "monthEditText");
            C8811t.m36197b(interfaceC8810sM43706d, monthEditText);
            c11883fM45991c.f43567g.setAdapter(c10104a);
            if (styles != null && (backgroundColor = styles.getBackgroundColor()) != null && (inputSelectBackgroundColor = backgroundColor.getInputSelectBackgroundColor()) != null) {
                c11883fM45991c.f43567g.setDropDownBackgroundDrawable(new ColorDrawable(inputSelectBackgroundColor.intValue()));
            }
            c11883fM45991c.f43563c.setHint(attributes.getPlaceholderDay());
            InterfaceC8810s interfaceC8810sM43705c = dateController.getDayController();
            TextInputEditText dayEditText = c11883fM45991c.f43564d;
            Intrinsics.checkNotNullExpressionValue(dayEditText, "dayEditText");
            C8811t.m36197b(interfaceC8810sM43705c, dayEditText);
            c11883fM45991c.f43568h.setHint(attributes.getPlaceholderYear());
            InterfaceC8810s interfaceC8810sM43709g = dateController.getYearController();
            TextInputEditText yearEditText = c11883fM45991c.f43569i;
            Intrinsics.checkNotNullExpressionValue(yearEditText, "yearEditText");
            C8811t.m36197b(interfaceC8810sM43709g, yearEditText);
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.g1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10413h1.m41566d(styles, c11883fM45991c);
            }
        });
        c11883fM45991c.getRoot().setTag(c11883fM45991c);
        ConstraintLayout constraintLayoutM45993b = c11883fM45991c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM45993b, "getRoot(...)");
        return constraintLayoutM45993b;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ConstraintLayout m41565c(InputDateComponent inputDateComponent, C10543z5 c10543z5, C11099g c11099g, InputDate inputDate, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c11099g = inputDateComponent.getDateController();
        }
        return m41564b(inputDateComponent, c10543z5, c11099g, inputDate);
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m41566d(InputDate.InputDateComponentStyle inputDateComponentStyle, C11883f c11883f) {
        InputTextBasedComponentStyle inputTextStyle;
        InputTextBasedComponentStyle inputTextStyle2;
        InputSelectComponentStyle inputSelectStyle;
        InputSelectComponentStyle inputSelectStyle2;
        TextBasedComponentStyle errorTextStyle;
        InputSelectComponentStyle inputSelectStyle3;
        TextBasedComponentStyle labelStyle;
        AttributeStyles.InputMarginStyle margin;
        StyleElements.MeasurementSet base;
        StyleElements.SizeSet base2;
        if (inputDateComponentStyle != null && (margin = inputDateComponentStyle.getMargin()) != null && (base = margin.getBase()) != null && (base2 = base.getBase()) != null) {
            ConstraintLayout constraintLayoutM45993b = c11883f.getRoot();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutM45993b, "getRoot(...)");
            C1400d.m7632c(constraintLayoutM45993b, base2);
        }
        if (inputDateComponentStyle != null && (inputSelectStyle3 = inputDateComponentStyle.getInputSelectStyle()) != null && (labelStyle = inputSelectStyle3.getLabelStyle()) != null) {
            TextView dateLabel = c11883f.f43562b;
            Intrinsics.checkNotNullExpressionValue(dateLabel, "dateLabel");
            C13381h0.m51043l(dateLabel, labelStyle, null, 2, null);
        }
        if (inputDateComponentStyle != null && (inputSelectStyle2 = inputDateComponentStyle.getInputSelectStyle()) != null && (errorTextStyle = inputSelectStyle2.getErrorTextStyle()) != null) {
            TextView errorLabel = c11883f.f43565e;
            Intrinsics.checkNotNullExpressionValue(errorLabel, "errorLabel");
            C13381h0.m51043l(errorLabel, errorTextStyle, null, 2, null);
        }
        if (inputDateComponentStyle != null && (inputSelectStyle = inputDateComponentStyle.getInputSelectStyle()) != null) {
            TextInputLayout month = c11883f.f43566f;
            Intrinsics.checkNotNullExpressionValue(month, "month");
            C13388o.m51052i(month, inputSelectStyle);
        }
        if (inputDateComponentStyle != null && (inputTextStyle2 = inputDateComponentStyle.getInputTextStyle()) != null) {
            TextInputLayout day = c11883f.f43563c;
            Intrinsics.checkNotNullExpressionValue(day, "day");
            C13373d0.m50999k(day, inputTextStyle2);
        }
        if (inputDateComponentStyle != null && (inputTextStyle = inputDateComponentStyle.getInputTextStyle()) != null) {
            TextInputLayout year = c11883f.f43568h;
            Intrinsics.checkNotNullExpressionValue(year, "year");
            C13373d0.m50999k(year, inputTextStyle);
        }
        return Unit.f28062a;
    }
}

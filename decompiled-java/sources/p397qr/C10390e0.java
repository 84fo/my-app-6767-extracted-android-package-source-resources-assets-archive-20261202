package p397qr;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.BasicButtonAttributes;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Button;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputDate;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.SubmitButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputDateComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p346or.C9770f;
import p487ur.C11883f;
import p571xq.C12934j;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: qr.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan;", "config", "Landroid/widget/LinearLayout;", "c", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10390e0 {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final LinearLayout m41527c(@NotNull GovernmentIdNfcScanComponent governmentIdNfcScanComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final GovernmentIdNfcScan config) {
        String launchButtonText;
        String errorModalTroubleshootingTipsButtonText;
        ButtonSubmitComponentStyle secondaryButtonStyle;
        List<GovernmentIdNfcScan.ScanHint> scanHints;
        Boolean hidePrefilledInputs;
        Intrinsics.checkNotNullParameter(governmentIdNfcScanComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        LinearLayout linearLayout = new LinearLayout(uiComponentHelper.getContext());
        linearLayout.setOrientation(1);
        GovernmentIdNfcScan.Attributes attributes = config.getAttributes();
        View viewM41669a = null;
        buttonSubmitComponentStyle = null;
        ButtonSubmitComponentStyle buttonSubmitComponentStyle = null;
        viewM41669a = null;
        String cardAccessNumberLabel = attributes != null ? attributes.getCardAccessNumberLabel() : null;
        GovernmentIdNfcScan.Attributes attributes2 = config.getAttributes();
        String prefillCardAccessNumber = attributes2 != null ? attributes2.getPrefillCardAccessNumber() : null;
        InputText.InputType inputType = InputText.InputType.TEXT;
        GovernmentIdNfcScan.Attributes attributes3 = config.getAttributes();
        JsonLogicBoolean disabled = attributes3 != null ? attributes3.getDisabled() : null;
        GovernmentIdNfcScan.Attributes attributes4 = config.getAttributes();
        InputText.Attributes attributes5 = new InputText.Attributes(prefillCardAccessNumber, cardAccessNumberLabel, null, inputType, null, attributes4 != null ? attributes4.getHidden() : null, disabled);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles = config.getStyles();
        InputText inputText = new InputText("can_access_code", attributes5, styles != null ? styles.getDocumentNumberStyle() : null);
        final TextInputLayout textInputLayoutM41641b = C10463o2.m41641b(new InputTextComponent(inputText), uiComponentHelper, inputText, governmentIdNfcScanComponent.getCardAccessNumberController());
        textInputLayoutM41641b.setId(C9770f.f36777h0);
        linearLayout.addView(textInputLayoutM41641b);
        GovernmentIdNfcScan.Attributes attributes6 = config.getAttributes();
        String documentNumberLabel = attributes6 != null ? attributes6.getDocumentNumberLabel() : null;
        GovernmentIdNfcScan.Attributes attributes7 = config.getAttributes();
        String prefillDocumentNumber = attributes7 != null ? attributes7.getPrefillDocumentNumber() : null;
        GovernmentIdNfcScan.Attributes attributes8 = config.getAttributes();
        JsonLogicBoolean disabled2 = attributes8 != null ? attributes8.getDisabled() : null;
        GovernmentIdNfcScan.Attributes attributes9 = config.getAttributes();
        InputText.Attributes attributes10 = new InputText.Attributes(prefillDocumentNumber, documentNumberLabel, null, inputType, null, attributes9 != null ? attributes9.getHidden() : null, disabled2);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles2 = config.getStyles();
        InputText inputText2 = new InputText("doc_number", attributes10, styles2 != null ? styles2.getDocumentNumberStyle() : null);
        final TextInputLayout textInputLayoutM41641b2 = C10463o2.m41641b(new InputTextComponent(inputText2), uiComponentHelper, inputText2, governmentIdNfcScanComponent.getDocumentNumberController());
        textInputLayoutM41641b2.setId(C9770f.f36781j0);
        linearLayout.addView(textInputLayoutM41641b2);
        GovernmentIdNfcScan.Attributes attributes11 = config.getAttributes();
        String dateOfBirthLabel = attributes11 != null ? attributes11.getDateOfBirthLabel() : null;
        GovernmentIdNfcScan.Attributes attributes12 = config.getAttributes();
        String prefillDateOfBirth = attributes12 != null ? attributes12.getPrefillDateOfBirth() : null;
        GovernmentIdNfcScan.Companion companion = GovernmentIdNfcScan.INSTANCE;
        List<String> listGenerateTextMonths = companion.generateTextMonths();
        GovernmentIdNfcScan.Attributes attributes13 = config.getAttributes();
        JsonLogicBoolean disabled3 = attributes13 != null ? attributes13.getDisabled() : null;
        GovernmentIdNfcScan.Attributes attributes14 = config.getAttributes();
        InputDate.Attributes attributes15 = new InputDate.Attributes(prefillDateOfBirth, dateOfBirthLabel, null, null, null, listGenerateTextMonths, attributes14 != null ? attributes14.getHidden() : null, disabled3, 28, null);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles3 = config.getStyles();
        InputDate inputDate = new InputDate("dob", styles3 != null ? styles3.getDateStyle() : null, attributes15);
        final ConstraintLayout constraintLayoutM41564b = C10413h1.m41564b(new InputDateComponent(inputDate), uiComponentHelper, governmentIdNfcScanComponent.getDateOfBirthController(), inputDate);
        constraintLayoutM41564b.setId(C9770f.f36779i0);
        linearLayout.addView(constraintLayoutM41564b);
        GovernmentIdNfcScan.Attributes attributes16 = config.getAttributes();
        String expirationDateLabel = attributes16 != null ? attributes16.getExpirationDateLabel() : null;
        GovernmentIdNfcScan.Attributes attributes17 = config.getAttributes();
        String prefillExpirationDate = attributes17 != null ? attributes17.getPrefillExpirationDate() : null;
        List<String> listGenerateTextMonths2 = companion.generateTextMonths();
        GovernmentIdNfcScan.Attributes attributes18 = config.getAttributes();
        JsonLogicBoolean disabled4 = attributes18 != null ? attributes18.getDisabled() : null;
        GovernmentIdNfcScan.Attributes attributes19 = config.getAttributes();
        InputDate.Attributes attributes20 = new InputDate.Attributes(prefillExpirationDate, expirationDateLabel, null, null, null, listGenerateTextMonths2, attributes19 != null ? attributes19.getHidden() : null, disabled4, 28, null);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles4 = config.getStyles();
        InputDate inputDate2 = new InputDate(GovernmentIdNfcScan.expirationDateName, styles4 != null ? styles4.getDateStyle() : null, attributes20);
        final ConstraintLayout constraintLayoutM41564b2 = C10413h1.m41564b(new InputDateComponent(inputDate2), uiComponentHelper, governmentIdNfcScanComponent.getExpirationDateController(), inputDate2);
        constraintLayoutM41564b2.setId(C9770f.f36785l0);
        linearLayout.addView(constraintLayoutM41564b2);
        GovernmentIdNfcScan.Attributes attributes21 = config.getAttributes();
        if (attributes21 == null || (launchButtonText = attributes21.getLaunchButtonText()) == null) {
            launchButtonText = BuildConfig.FLAVOR;
        }
        BasicButtonAttributes basicButtonAttributes = new BasicButtonAttributes(launchButtonText, Button.ButtonType.PRIMARY, null, null, null, null, 60, null);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles5 = config.getStyles();
        SubmitButton submitButton = new SubmitButton(GovernmentIdNfcScan.launchButtonName, basicButtonAttributes, styles5 != null ? styles5.getLaunchButtonStyle() : null);
        ButtonWithLoadingIndicator buttonWithLoadingIndicatorM41669a = C10480q5.m41669a(new SubmitButtonComponent(submitButton), uiComponentHelper, submitButton);
        buttonWithLoadingIndicatorM41669a.setId(C9770f.f36787m0);
        linearLayout.addView(buttonWithLoadingIndicatorM41669a);
        GovernmentIdNfcScan.Attributes attributes22 = config.getAttributes();
        String prefillCardAccessNumber2 = attributes22 != null ? attributes22.getPrefillCardAccessNumber() : null;
        if (prefillCardAccessNumber2 == null || StringsKt.m30512p0(prefillCardAccessNumber2)) {
            textInputLayoutM41641b.setVisibility(8);
        }
        GovernmentIdNfcScan.Attributes attributes23 = config.getAttributes();
        if (attributes23 != null && (hidePrefilledInputs = attributes23.getHidePrefilledInputs()) != null && hidePrefilledInputs.booleanValue()) {
            uiComponentHelper.m41740d(new Function0() { // from class: qr.c0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10390e0.m41528d(textInputLayoutM41641b, textInputLayoutM41641b2, constraintLayoutM41564b, constraintLayoutM41564b2);
                }
            });
        }
        GovernmentIdNfcScan.Attributes attributes24 = config.getAttributes();
        if (((attributes24 == null || (scanHints = attributes24.getScanHints()) == null || !(scanHints.isEmpty() ^ true)) ? false : true) && governmentIdNfcScanComponent.m17846p() == GovernmentIdNfcScan.TipsButtonLocation.OnScreen) {
            GovernmentIdNfcScan.Attributes attributes25 = config.getAttributes();
            if (attributes25 == null || (errorModalTroubleshootingTipsButtonText = attributes25.getErrorModalTroubleshootingTipsButtonText()) == null) {
                errorModalTroubleshootingTipsButtonText = "Troubleshooting tips";
            }
            BasicButtonAttributes basicButtonAttributes2 = new BasicButtonAttributes(errorModalTroubleshootingTipsButtonText, Button.ButtonType.SECONDARY, null, null, null, null, 60, null);
            GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles6 = config.getStyles();
            if (styles6 != null && (secondaryButtonStyle = styles6.getSecondaryButtonStyle()) != null) {
                buttonSubmitComponentStyle = new ButtonSubmitComponentStyle(secondaryButtonStyle.getPadding(), null, secondaryButtonStyle.getJustify(), secondaryButtonStyle.getFontFamily(), secondaryButtonStyle.getFontSize(), secondaryButtonStyle.getFontWeight(), secondaryButtonStyle.getLetterSpacing(), secondaryButtonStyle.getLineHeight(), secondaryButtonStyle.getTextColor(), secondaryButtonStyle.getHeight(), secondaryButtonStyle.getWidth(), secondaryButtonStyle.getBackgroundColor(), secondaryButtonStyle.getBorderColor(), secondaryButtonStyle.getBorderRadius(), secondaryButtonStyle.getBorderWidth());
            }
            SubmitButton submitButton2 = new SubmitButton("nfc_tips_button", basicButtonAttributes2, buttonSubmitComponentStyle);
            viewM41669a = C10480q5.m41669a(new SubmitButtonComponent(submitButton2), uiComponentHelper, submitButton2);
            viewM41669a.setId(C9770f.f36789n0);
            linearLayout.addView(viewM41669a);
            ViewGroup.LayoutParams layoutParams = viewM41669a.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = (int) C12934j.m49514a(8.0d);
            viewM41669a.setLayoutParams(layoutParams2);
        }
        View view = viewM41669a;
        final TextView textView = new TextView(linearLayout.getContext());
        textView.setId(C9770f.f36783k0);
        uiComponentHelper.m41740d(new Function0() { // from class: qr.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10390e0.m41529e(textView, config);
            }
        });
        linearLayout.addView(textView);
        Object tag = constraintLayoutM41564b.getTag();
        Intrinsics.m30302d(tag, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiDateFieldBinding");
        C11883f c11883f = (C11883f) tag;
        Object tag2 = constraintLayoutM41564b2.getTag();
        Intrinsics.m30302d(tag2, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiDateFieldBinding");
        linearLayout.setTag(new C10398f0(textInputLayoutM41641b, textInputLayoutM41641b2, c11883f, (C11883f) tag2, buttonWithLoadingIndicatorM41669a, view, textView));
        return linearLayout;
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m41528d(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        textInputLayout.setVisibility(8);
        textInputLayout2.setVisibility(8);
        constraintLayout.setVisibility(8);
        constraintLayout2.setVisibility(8);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m41529e(TextView textView, GovernmentIdNfcScan governmentIdNfcScan) {
        TextBasedComponentStyle errorLabelStyle;
        textView.setVisibility(8);
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles = governmentIdNfcScan.getStyles();
        if (styles != null && (errorLabelStyle = styles.getErrorLabelStyle()) != null) {
            C13381h0.m51043l(textView, errorLabelStyle, null, 2, null);
        }
        return Unit.f28062a;
    }
}

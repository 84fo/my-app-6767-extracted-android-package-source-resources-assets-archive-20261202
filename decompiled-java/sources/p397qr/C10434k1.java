package p397qr;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bs.C1400d;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputFileUploadComponent;
import org.jetbrains.annotations.NotNull;
import p487ur.C11888k;
import p603yr.C13374e;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: qr.k1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputFileUploadComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputFileUpload;", "config", "Landroid/widget/LinearLayout;", "c", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputFileUploadComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputFileUpload;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10434k1 {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final LinearLayout m41596c(@NotNull final InputFileUploadComponent inputFileUploadComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputFileUpload config) {
        String label;
        Intrinsics.checkNotNullParameter(inputFileUploadComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11888k c11888kM46011c = C11888k.m46011c(uiComponentHelper.getLayoutInflater());
        InputFileUpload.Attributes attributes = config.getAttributes();
        if (attributes != null && (label = attributes.getLabel()) != null) {
            TextView labelText = c11888kM46011c.f43588e;
            Intrinsics.checkNotNullExpressionValue(labelText, "labelText");
            C11100h.m43716e(labelText, label);
            c11888kM46011c.f43588e.setVisibility(0);
        }
        c11888kM46011c.f43585b.setOnClickListener(new View.OnClickListener() { // from class: qr.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10434k1.m41597d(inputFileUploadComponent, view);
            }
        });
        uiComponentHelper.m41740d(new Function0() { // from class: qr.j1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10434k1.m41598e(config, c11888kM46011c);
            }
        });
        c11888kM46011c.getRoot().setTag(c11888kM46011c);
        LinearLayout root = c11888kM46011c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: d */
    public static final void m41597d(InputFileUploadComponent inputFileUploadComponent, View view) {
        inputFileUploadComponent.getFileUploadController().m41735b();
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m41598e(InputFileUpload inputFileUpload, C11888k c11888k) {
        ButtonCancelComponentStyle chooseFileButtonStyle;
        InputTextBasedComponentStyle inputTextStyle;
        TextBasedComponentStyle errorTextStyle;
        InputTextBasedComponentStyle inputTextStyle2;
        TextBasedComponentStyle placeholderTextBasedStyle;
        InputTextBasedComponentStyle inputTextStyle3;
        TextBasedComponentStyle labelTextBasedStyle;
        AttributeStyles.InputMarginStyle margin;
        StyleElements.MeasurementSet base;
        StyleElements.SizeSet base2;
        InputFileUpload.InputFileUploadComponentStyle styles = inputFileUpload.getStyles();
        if (styles != null && (margin = styles.getMargin()) != null && (base = margin.getBase()) != null && (base2 = base.getBase()) != null) {
            LinearLayout root = c11888k.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C1400d.m7632c(root, base2);
        }
        InputFileUpload.InputFileUploadComponentStyle styles2 = inputFileUpload.getStyles();
        if (styles2 != null && (inputTextStyle3 = styles2.getInputTextStyle()) != null && (labelTextBasedStyle = inputTextStyle3.getLabelTextBasedStyle()) != null) {
            TextView labelText = c11888k.f43588e;
            Intrinsics.checkNotNullExpressionValue(labelText, "labelText");
            C13381h0.m51043l(labelText, labelTextBasedStyle, null, 2, null);
        }
        InputFileUpload.InputFileUploadComponentStyle styles3 = inputFileUpload.getStyles();
        if (styles3 != null && (inputTextStyle2 = styles3.getInputTextStyle()) != null && (placeholderTextBasedStyle = inputTextStyle2.getPlaceholderTextBasedStyle()) != null) {
            TextView chosenFilesList = c11888k.f43586c;
            Intrinsics.checkNotNullExpressionValue(chosenFilesList, "chosenFilesList");
            C13381h0.m51043l(chosenFilesList, placeholderTextBasedStyle, null, 2, null);
        }
        InputFileUpload.InputFileUploadComponentStyle styles4 = inputFileUpload.getStyles();
        if (styles4 != null && (inputTextStyle = styles4.getInputTextStyle()) != null && (errorTextStyle = inputTextStyle.getErrorTextStyle()) != null) {
            TextView errorText = c11888k.f43587d;
            Intrinsics.checkNotNullExpressionValue(errorText, "errorText");
            C13381h0.m51043l(errorText, errorTextStyle, null, 2, null);
        }
        InputFileUpload.InputFileUploadComponentStyle styles5 = inputFileUpload.getStyles();
        if (styles5 != null && (chooseFileButtonStyle = styles5.getChooseFileButtonStyle()) != null) {
            PersonaMaterialButton chooseFileButton = c11888k.f43585b;
            Intrinsics.checkNotNullExpressionValue(chooseFileButton, "chooseFileButton");
            C13374e.m51015h(chooseFileButton, chooseFileButtonStyle, false, false, false, 14, null);
        }
        return Unit.f28062a;
    }
}

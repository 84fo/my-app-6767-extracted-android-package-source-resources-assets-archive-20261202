package p397qr;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.BasicButtonAttributes;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Button;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.SubmitButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import org.jetbrains.annotations.NotNull;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.q2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan;", "config", "Landroid/widget/LinearLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan;)Landroid/widget/LinearLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10477q2 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final LinearLayout m41664b(@NotNull JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final JpMyNumberNfcScan config) {
        String buttonText;
        Intrinsics.checkNotNullParameter(jpMyNumberNfcScanComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        LinearLayout linearLayout = new LinearLayout(uiComponentHelper.getContext());
        linearLayout.setOrientation(1);
        String str = config.getName() + "_scan_button";
        JpMyNumberNfcScan.Attributes attributes = config.getAttributes();
        if (attributes == null || (buttonText = attributes.getButtonText()) == null) {
            buttonText = BuildConfig.FLAVOR;
        }
        BasicButtonAttributes basicButtonAttributes = new BasicButtonAttributes(buttonText, Button.ButtonType.PRIMARY, null, null, null, null, 60, null);
        JpMyNumberNfcScan.JpMyNumberNfcScanStyles styles = config.getStyles();
        SubmitButton submitButton = new SubmitButton(str, basicButtonAttributes, styles != null ? styles.getScanButtonStyle() : null);
        ButtonWithLoadingIndicator buttonWithLoadingIndicatorM41669a = C10480q5.m41669a(new SubmitButtonComponent(submitButton), uiComponentHelper, submitButton);
        linearLayout.addView(buttonWithLoadingIndicatorM41669a);
        final TextView textView = new TextView(linearLayout.getContext());
        uiComponentHelper.m41740d(new Function0() { // from class: qr.p2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10477q2.m41665c(textView, config);
            }
        });
        linearLayout.addView(textView);
        linearLayout.setTag(new C10484r2(buttonWithLoadingIndicatorM41669a, textView));
        return linearLayout;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41665c(TextView textView, JpMyNumberNfcScan jpMyNumberNfcScan) {
        TextBasedComponentStyle errorLabelStyle;
        textView.setVisibility(8);
        JpMyNumberNfcScan.JpMyNumberNfcScanStyles styles = jpMyNumberNfcScan.getStyles();
        if (styles != null && (errorLabelStyle = styles.getErrorLabelStyle()) != null) {
            C13381h0.m51043l(textView, errorLabelStyle, null, 2, null);
        }
        return Unit.f28062a;
    }
}

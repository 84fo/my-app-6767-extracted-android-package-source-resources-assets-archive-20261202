package com.withpersona.sdk2.inquiry.network.dto.p053ui.components;

import android.os.Parcelable;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.UiComponentAttributes;
import hn.AbstractC6234h;
import in.C6622b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\"\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,¨\u0006-À\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "Landroid/os/Parcelable;", "name", BuildConfig.FLAVOR, "getName", "()Ljava/lang/String;", "attributes", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/UiComponentAttributes;", "getAttributes", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/UiComponentAttributes;", "Companion", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Branding;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/CombinedStepImagePreview;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/CreatePersonaSheet;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputAddress;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckbox;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckboxGroup;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputConfirmationCode;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCurrency;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputDate;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputFileUpload;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputInternationalDb;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMaskedText;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputMultiSelect;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputNumber;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputPhoneNumber;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputRadioGroup;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputSelect;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputTextArea;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/LocalImage;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Mdoc;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/PhoneNumberSna;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/PrivacyPolicy;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/QRCode;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Spacer;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Text;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Title;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentContainerConfig;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UnknownComponentConfig;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface UiComponentConfig extends Parcelable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig$Companion;", BuildConfig.FLAVOR, "<init>", "()V", "Lhn/h$e;", "createAdapter", "()Lhn/h$e;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final AbstractC6234h.e createAdapter() {
            C6622b c6622bM28035e = C6622b.m28031b(UiComponentConfig.class, Payload.TYPE).m28033c(UnknownComponentConfig.INSTANCE).m28035e(Text.class, Text.type).m28035e(Title.class, Title.type).m28035e(PrivacyPolicy.class, PrivacyPolicy.type).m28035e(LocalImage.class, LocalImage.type).m28035e(RemoteImage.class, RemoteImage.type).m28035e(CompleteButton.class, CompleteButton.type).m28035e(SubmitButton.class, SubmitButton.type).m28035e(ActionButton.class, ActionButton.type).m28035e(LinkButton.class, LinkButton.type).m28035e(CancelButton.class, CancelButton.type).m28035e(CombinedStepButton.class, CombinedStepButton.type).m28035e(Footer.class, Footer.type).m28035e(Branding.class, Branding.type).m28035e(InputText.class, InputText.type).m28035e(InputTextArea.class, InputTextArea.type).m28035e(InputDate.class, InputDate.type).m28035e(InputSelect.class, InputSelect.type).m28035e(InputMultiSelect.class, InputMultiSelect.type).m28035e(Spacer.class, Spacer.type).m28035e(InputMaskedText.class, InputMaskedText.type).m28035e(HorizontalStack.class, HorizontalStack.type).m28035e(InputAddress.class, InputAddress.type).m28035e(InputInternationalDb.class, InputInternationalDb.type).m28035e(InputPhoneNumber.class, InputPhoneNumber.type).m28035e(InputConfirmationCode.class, InputConfirmationCode.type).m28035e(ClickableStack.class, ClickableStack.TYPE).m28035e(InputCheckbox.class, InputCheckbox.type).m28035e(InputCheckboxGroup.class, InputCheckboxGroup.type).m28035e(InputNumber.class, InputNumber.type).m28035e(InputCurrency.class, InputCurrency.type).m28035e(QRCode.class, QRCode.type).m28035e(CombinedStepImagePreview.class, CombinedStepImagePreview.type).m28035e(ESignature.class, ESignature.type).m28035e(GovernmentIdNfcScan.class, GovernmentIdNfcScan.type).m28035e(JpMyNumberNfcScan.class, JpMyNumberNfcScan.type).m28035e(InputRadioGroup.class, InputRadioGroup.type).m28035e(CreatePersonaSheet.class, CreatePersonaSheet.type).m28035e(VerifyPersonaButton.class, VerifyPersonaButton.type).m28035e(PhoneNumberSna.class, PhoneNumberSna.type).m28035e(Mdoc.class, Mdoc.type).m28035e(InputFileUpload.class, InputFileUpload.type);
            Intrinsics.checkNotNullExpressionValue(c6622bM28035e, "withSubtype(...)");
            return c6622bM28035e;
        }
    }

    @Nullable
    UiComponentAttributes getAttributes();

    @NotNull
    String getName();
}

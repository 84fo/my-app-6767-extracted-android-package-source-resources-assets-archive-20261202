package com.withpersona.sdk2.inquiry.steps.p055ui.components;

import com.github.luben.zstd.BuildConfig;
import com.google.android.material.button.MaterialButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.BaseButtonAttributes;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ActionButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Branding;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Button;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CancelButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ClickableStack;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CombinedStepButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CombinedStepImagePreview;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CompleteButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CreatePersonaSheet;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ESignature;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Footer;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.HorizontalStack;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckbox;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckboxGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputConfirmationCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCurrency;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputDate;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputInternationalDb;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMaskedText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMultiSelect;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputPhoneNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputRadioGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputSelect;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputTextArea;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.LinkButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.LocalImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Mdoc;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.PhoneNumberSna;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.PrivacyPolicy;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.QRCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Spacer;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.SubmitButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentContainerConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UnknownComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.VerifyPersonaButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.BaseButtonComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p217jc.C6833b;
import p226jq.C6904a;
import p397qr.ActionButtonComponent;
import p397qr.BrandingComponent;
import p397qr.C10388d6;
import p397qr.C10543z5;
import p397qr.CancelButtonComponent;
import p397qr.CombinedStepButtonComponent;
import p397qr.CompleteButtonComponent;
import p397qr.FooterComponent;
import p397qr.HorizontalStackComponent;
import p397qr.ImagePreviewComponent;
import p397qr.InterfaceC10418i;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p397qr.LinkButtonComponent;
import p397qr.LocalImageComponent;
import p397qr.PhoneNumberSnaComponent;
import p397qr.PrivacyPolicyComponent;
import p397qr.QRCodeComponent;
import p397qr.RemoteImageComponent;
import p397qr.SpacerComponent;
import p397qr.SubmitButtonComponent;
import p397qr.TextComponent;
import p397qr.TitleComponent;
import p603yr.C13374e;
import p630zp.C13902q;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.steps.ui.components.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\n0\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\r*\b\u0012\u0004\u0012\u00020\n0\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001c\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u001e*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020!*\u00020\u0019H\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m29992d2 = {BuildConfig.FLAVOR, "Lqr/x5;", "old", "new", "m", "(Ljava/util/List;Lqr/x5;Lqr/x5;)Ljava/util/List;", BuildConfig.FLAVOR, "name", "g", "(Ljava/util/List;Ljava/lang/String;)Lqr/x5;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "i", "(Ljava/util/List;)Ljava/util/List;", BuildConfig.FLAVOR, "j", "(Ljava/util/List;)Ljava/util/Map;", "l", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;)Lqr/x5;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "Lqr/t4;", "k", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;)Lqr/t4;", "Lqr/i;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button;", "config", "Lcom/google/android/material/button/MaterialButton;", "c", "(Lqr/i;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button;)Lcom/google/android/material/button/MaterialButton;", "Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", "e", "(Lqr/i;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button;)Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", BuildConfig.FLAVOR, "h", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button;)I", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3390g {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.steps.ui.components.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14839a;

        static {
            int[] iArr = new int[Button.ButtonType.values().length];
            try {
                iArr[Button.ButtonType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Button.ButtonType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14839a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final MaterialButton m18102c(@NotNull InterfaceC10418i interfaceC10418i, @NotNull C10543z5 uiComponentHelper, @NotNull Button config) {
        Intrinsics.checkNotNullParameter(interfaceC10418i, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final BaseButtonComponentStyle styles = config.getStyles();
        if (styles == null) {
            PersonaMaterialButton personaMaterialButton = new PersonaMaterialButton(uiComponentHelper.getContext(), null, m18107h(config));
            BaseButtonAttributes attributes = config.getAttributes();
            if (attributes != null) {
                personaMaterialButton.setText(attributes.getText());
            }
            return personaMaterialButton;
        }
        final PersonaMaterialButton personaMaterialButton2 = new PersonaMaterialButton(uiComponentHelper.getContext());
        BaseButtonAttributes attributes2 = config.getAttributes();
        if (attributes2 != null) {
            personaMaterialButton2.setText(attributes2.getText());
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.b6
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C3390g.m18103d(personaMaterialButton2, styles);
            }
        });
        return personaMaterialButton2;
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m18103d(PersonaMaterialButton personaMaterialButton, BaseButtonComponentStyle baseButtonComponentStyle) {
        C13374e.m51015h(personaMaterialButton, baseButtonComponentStyle, false, false, false, 14, null);
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final ButtonWithLoadingIndicator m18104e(@NotNull InterfaceC10418i interfaceC10418i, @NotNull C10543z5 uiComponentHelper, @NotNull Button config) {
        Intrinsics.checkNotNullParameter(interfaceC10418i, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final BaseButtonComponentStyle styles = config.getStyles();
        if (styles == null) {
            ButtonWithLoadingIndicator buttonWithLoadingIndicator = new ButtonWithLoadingIndicator(uiComponentHelper.getContext(), m18107h(config));
            BaseButtonAttributes attributes = config.getAttributes();
            if (attributes != null) {
                buttonWithLoadingIndicator.setText(attributes.getText());
            }
            return buttonWithLoadingIndicator;
        }
        final ButtonWithLoadingIndicator buttonWithLoadingIndicator2 = new ButtonWithLoadingIndicator(uiComponentHelper.getContext(), 0);
        BaseButtonAttributes attributes2 = config.getAttributes();
        if (attributes2 != null) {
            buttonWithLoadingIndicator2.setText(attributes2.getText());
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.a6
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C3390g.m18105f(buttonWithLoadingIndicator2, styles);
            }
        });
        return buttonWithLoadingIndicator2;
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m18105f(ButtonWithLoadingIndicator buttonWithLoadingIndicator, BaseButtonComponentStyle baseButtonComponentStyle) {
        C13374e.m51016i(buttonWithLoadingIndicator, baseButtonComponentStyle, false, 2, null);
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final InterfaceC10529x5 m18106g(@NotNull List<? extends InterfaceC10529x5> list, @NotNull String name) {
        InterfaceC10529x5 interfaceC10529x5M18106g;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        for (InterfaceC10529x5 interfaceC10529x5 : list) {
            if (Intrinsics.m30301c(interfaceC10529x5.getName(), name)) {
                return interfaceC10529x5;
            }
            if ((interfaceC10529x5 instanceof InterfaceC10536y5) && (interfaceC10529x5M18106g = m18106g(((InterfaceC10536y5) interfaceC10529x5).getChildren(), name)) != null) {
                return interfaceC10529x5M18106g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final int m18107h(Button button) {
        BaseButtonAttributes attributes = button.getAttributes();
        Button.ButtonType buttonType = attributes != null ? attributes.getButtonType() : null;
        int i10 = buttonType == null ? -1 : a.f14839a[buttonType.ordinal()];
        if (i10 != -1 && i10 != 1) {
            if (i10 == 2) {
                return C6904a.f27182a;
            }
            throw new C13944l();
        }
        return C6833b.f26333x;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final List<InterfaceC10529x5> m18108i(@NotNull List<? extends UiComponentConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC10529x5 interfaceC10529x5M18111l = m18111l((UiComponentConfig) it.next());
            if (interfaceC10529x5M18111l != null) {
                arrayList.add(interfaceC10529x5M18111l);
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final Map<String, UiComponentConfig> m18109j(@NotNull List<? extends UiComponentConfig> list) {
        UiComponentConfig uiComponentConfig;
        Intrinsics.checkNotNullParameter(list, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        while (!linkedList.isEmpty() && (uiComponentConfig = (UiComponentConfig) linkedList.poll()) != null) {
            if (uiComponentConfig instanceof UiComponentContainerConfig) {
                linkedHashMap.put(uiComponentConfig.getName(), uiComponentConfig);
                List<UiComponentConfig> children = ((UiComponentContainerConfig) uiComponentConfig).getChildren();
                if (children == null) {
                    children = C7220p.m30215k();
                }
                linkedList.addAll(children);
            } else {
                linkedHashMap.put(uiComponentConfig.getName(), uiComponentConfig);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final RemoteImageComponent m18110k(@NotNull RemoteImage remoteImage) {
        Intrinsics.checkNotNullParameter(remoteImage, "<this>");
        return new RemoteImageComponent(remoteImage);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public static final InterfaceC10529x5 m18111l(@NotNull UiComponentConfig uiComponentConfig) {
        Intrinsics.checkNotNullParameter(uiComponentConfig, "<this>");
        if (uiComponentConfig instanceof Branding) {
            return new BrandingComponent((Branding) uiComponentConfig);
        }
        if (uiComponentConfig instanceof Button) {
            Button button = (Button) uiComponentConfig;
            if (button instanceof ActionButton) {
                return new ActionButtonComponent((ActionButton) uiComponentConfig);
            }
            if (button instanceof CancelButton) {
                return new CancelButtonComponent((CancelButton) uiComponentConfig);
            }
            if (button instanceof CombinedStepButton) {
                return new CombinedStepButtonComponent((CombinedStepButton) uiComponentConfig);
            }
            if (button instanceof CompleteButton) {
                return new CompleteButtonComponent((CompleteButton) uiComponentConfig);
            }
            if (button instanceof LinkButton) {
                return new LinkButtonComponent((LinkButton) uiComponentConfig);
            }
            if (button instanceof SubmitButton) {
                return new SubmitButtonComponent((SubmitButton) uiComponentConfig);
            }
            if (button instanceof VerifyPersonaButton) {
                return new C10388d6((VerifyPersonaButton) uiComponentConfig);
            }
            throw new C13944l();
        }
        if (uiComponentConfig instanceof UiComponentContainerConfig) {
            UiComponentContainerConfig uiComponentContainerConfig = (UiComponentContainerConfig) uiComponentConfig;
            if (uiComponentContainerConfig instanceof ClickableStack) {
                return new ClickableStackComponent((ClickableStack) uiComponentConfig);
            }
            if (uiComponentContainerConfig instanceof Footer) {
                return new FooterComponent((Footer) uiComponentConfig);
            }
            if (uiComponentContainerConfig instanceof HorizontalStack) {
                return new HorizontalStackComponent((HorizontalStack) uiComponentConfig);
            }
            throw new C13944l();
        }
        if (uiComponentConfig instanceof CombinedStepImagePreview) {
            return new ImagePreviewComponent((CombinedStepImagePreview) uiComponentConfig);
        }
        if (uiComponentConfig instanceof ESignature) {
            return new ESignatureComponent((ESignature) uiComponentConfig);
        }
        if (uiComponentConfig instanceof GovernmentIdNfcScan) {
            return new GovernmentIdNfcScanComponent((GovernmentIdNfcScan) uiComponentConfig);
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (uiComponentConfig instanceof JpMyNumberNfcScan) {
            if (C13902q.f50467a.m52581b()) {
                return new JpMyNumberNfcScanComponent((JpMyNumberNfcScan) uiComponentConfig);
            }
            return null;
        }
        if (uiComponentConfig instanceof InputAddress) {
            return InputAddressComponent.INSTANCE.m17890a((InputAddress) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputCheckbox) {
            return new InputCheckboxComponent((InputCheckbox) uiComponentConfig, false, 2, defaultConstructorMarker);
        }
        if (uiComponentConfig instanceof InputCheckboxGroup) {
            return new InputCheckboxGroupComponent((InputCheckboxGroup) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputConfirmationCode) {
            return new InputConfirmationCodeComponent((InputConfirmationCode) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputDate) {
            return new InputDateComponent((InputDate) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputFileUpload) {
            return new InputFileUploadComponent((InputFileUpload) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputMaskedText) {
            return new InputMaskedTextComponent((InputMaskedText) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputMultiSelect) {
            return InputMultiSelectComponent.INSTANCE.m18075a((InputMultiSelect) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputNumber) {
            return new InputNumberComponent((InputNumber) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputPhoneNumber) {
            return InputPhoneNumberComponent.INSTANCE.m17975a((InputPhoneNumber) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputRadioGroup) {
            return new InputRadioGroupComponent((InputRadioGroup) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputSelect) {
            return InputSelectComponent.INSTANCE.m18083a((InputSelect) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputText) {
            return new InputTextComponent((InputText) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputTextArea) {
            return new InputTextAreaComponent((InputTextArea) uiComponentConfig);
        }
        if (uiComponentConfig instanceof LocalImage) {
            return new LocalImageComponent((LocalImage) uiComponentConfig);
        }
        if (uiComponentConfig instanceof PrivacyPolicy) {
            return new PrivacyPolicyComponent((PrivacyPolicy) uiComponentConfig);
        }
        if (uiComponentConfig instanceof QRCode) {
            return new QRCodeComponent((QRCode) uiComponentConfig);
        }
        if (uiComponentConfig instanceof RemoteImage) {
            return m18110k((RemoteImage) uiComponentConfig);
        }
        if (uiComponentConfig instanceof Spacer) {
            return new SpacerComponent((Spacer) uiComponentConfig);
        }
        if (uiComponentConfig instanceof Text) {
            return new TextComponent((Text) uiComponentConfig);
        }
        if (uiComponentConfig instanceof Title) {
            return new TitleComponent((Title) uiComponentConfig);
        }
        if (uiComponentConfig instanceof CreatePersonaSheet) {
            return CreatePersonaSheetComponent.INSTANCE.m18017a((CreatePersonaSheet) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputCurrency) {
            return new InputCurrencyComponent((InputCurrency) uiComponentConfig);
        }
        if (uiComponentConfig instanceof InputInternationalDb) {
            return InputInternationalDbComponent.INSTANCE.m18041a((InputInternationalDb) uiComponentConfig);
        }
        if (uiComponentConfig instanceof Mdoc) {
            return MdocComponent.INSTANCE.m18097a((Mdoc) uiComponentConfig);
        }
        if (uiComponentConfig instanceof PhoneNumberSna) {
            return new PhoneNumberSnaComponent((PhoneNumberSna) uiComponentConfig);
        }
        if (Intrinsics.m30301c(uiComponentConfig, UnknownComponentConfig.INSTANCE)) {
            return null;
        }
        throw new C13944l();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @NotNull
    /* JADX INFO: renamed from: m */
    public static final List<InterfaceC10529x5> m18112m(@NotNull List<? extends InterfaceC10529x5> list, @NotNull InterfaceC10529x5 old, @NotNull InterfaceC10529x5 interfaceC10529x5) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(interfaceC10529x5, "new");
        List<? extends InterfaceC10529x5> list2 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
        for (InterfaceC10529x5 interfaceC10529x5Mo17822s1 : list2) {
            if (interfaceC10529x5Mo17822s1 instanceof InterfaceC10536y5) {
                if (Intrinsics.m30301c(interfaceC10529x5Mo17822s1, old)) {
                    interfaceC10529x5Mo17822s1 = interfaceC10529x5;
                } else {
                    InterfaceC10536y5 interfaceC10536y5 = (InterfaceC10536y5) interfaceC10529x5Mo17822s1;
                    interfaceC10529x5Mo17822s1 = interfaceC10536y5.mo17822s1(m18112m(interfaceC10536y5.getChildren(), old, interfaceC10529x5));
                }
            } else if (Intrinsics.m30301c(interfaceC10529x5Mo17822s1, old)) {
                interfaceC10529x5Mo17822s1 = interfaceC10529x5;
            }
            arrayList.add(interfaceC10529x5Mo17822s1);
        }
        return arrayList;
    }
}

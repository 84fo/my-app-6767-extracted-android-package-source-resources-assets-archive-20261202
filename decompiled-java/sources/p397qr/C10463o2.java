package p397qr;

import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextComponent;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p313nn.C8811t;
import p313nn.InterfaceC8810s;
import p487ur.C11893p;
import p603yr.C13373d0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.o2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputTextComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText;", "config", "Lnn/s;", "textController", "Lcom/google/android/material/textfield/TextInputLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputTextComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText;Lnn/s;)Lcom/google/android/material/textfield/TextInputLayout;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText$InputType;", BuildConfig.FLAVOR, "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText$InputType;)I", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText$AutofillHint;", BuildConfig.FLAVOR, "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputText$AutofillHint;)Ljava/lang/String;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10463o2 {

    /* JADX INFO: renamed from: qr.o2$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39285a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f39286b;

        static {
            int[] iArr = new int[InputText.InputType.values().length];
            try {
                iArr[InputText.InputType.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputText.InputType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputText.InputType.NUMBER_PAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39285a = iArr;
            int[] iArr2 = new int[InputText.AutofillHint.values().length];
            try {
                iArr2[InputText.AutofillHint.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InputText.AutofillHint.NAME_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InputText.AutofillHint.NAME_MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InputText.AutofillHint.NAME_LAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InputText.AutofillHint.EMAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[InputText.AutofillHint.ADDRESS_LINE_1.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[InputText.AutofillHint.ADDRESS_LINE_2.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[InputText.AutofillHint.CITY.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[InputText.AutofillHint.COUNTRY.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[InputText.AutofillHint.POSTAL_CODE.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            f39286b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final TextInputLayout m41641b(@NotNull InputTextComponent inputTextComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputText config, @NotNull InterfaceC8810s textController) {
        Intrinsics.checkNotNullParameter(inputTextComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(textController, "textController");
        final C11893p c11893pM46031c = C11893p.m46031c(uiComponentHelper.getLayoutInflater());
        TextInputEditText editText = c11893pM46031c.f43602b;
        Intrinsics.checkNotNullExpressionValue(editText, "editText");
        C8811t.m36197b(textController, editText);
        InputText.Attributes attributes = config.getAttributes();
        if (attributes != null) {
            String label = attributes.getLabel();
            if (label != null) {
                c11893pM46031c.f43603c.setHint(label);
            }
            String placeholder = attributes.getPlaceholder();
            if (placeholder != null) {
                c11893pM46031c.f43603c.setPlaceholderText(placeholder);
                TextInputLayout inputLayout = c11893pM46031c.f43603c;
                Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
                C7368t.m30834a(inputLayout);
            }
            c11893pM46031c.f43602b.setInputType(m41644e(attributes.getInputType()));
            InputText.AutofillHint autofillHint = attributes.getAutofillHint();
            c11893pM46031c.f43603c.setAutofillHints(autofillHint != null ? m41645f(autofillHint) : null);
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.n2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10463o2.m41643d(config, c11893pM46031c);
            }
        });
        TextInputLayout textInputLayoutM46033b = c11893pM46031c.getRoot();
        Intrinsics.checkNotNullExpressionValue(textInputLayoutM46033b, "getRoot(...)");
        return textInputLayoutM46033b;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ TextInputLayout m41642c(InputTextComponent inputTextComponent, C10543z5 c10543z5, InputText inputText, InterfaceC8810s interfaceC8810s, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC8810s = inputTextComponent.getTextController();
        }
        return m41641b(inputTextComponent, c10543z5, inputText, interfaceC8810s);
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m41643d(InputText inputText, C11893p c11893p) {
        InputTextBasedComponentStyle styles = inputText.getStyles();
        if (styles != null) {
            TextInputLayout inputLayout = c11893p.f43603c;
            Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
            C13373d0.m50999k(inputLayout, styles);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static final int m41644e(InputText.InputType inputType) {
        int i10 = a.f39285a[inputType.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 32;
        }
        if (i10 == 3) {
            return 2;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: f */
    public static final String m41645f(InputText.AutofillHint autofillHint) {
        switch (a.f39286b[autofillHint.ordinal()]) {
            case 1:
                return "personName";
            case 2:
                return "personGivenName";
            case 3:
                return "personMiddleName";
            case 4:
                return "personFamilyName";
            case 5:
                return "emailAddress";
            case 6:
                return "streetAddress";
            case 7:
                return "extendedAddress";
            case 8:
                return "addressLocality";
            case 9:
                return "addressCountry";
            case 10:
                return "postalCode";
            default:
                throw new C13944l();
        }
    }
}

package p397qr;

import android.text.Editable;
import android.text.TextWatcher;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCurrency;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCurrencyComponent;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Currency;
import java.util.regex.Pattern;
import kr.C7368t;
import org.jetbrains.annotations.NotNull;
import p487ur.C11889l;
import p603yr.C13373d0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: qr.f1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCurrencyComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCurrency;", "config", "Lcom/google/android/material/textfield/TextInputLayout;", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCurrencyComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCurrency;)Lcom/google/android/material/textfield/TextInputLayout;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10399f1 {

    /* JADX INFO: renamed from: qr.f1$a */
    @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"qr/f1$a", "Landroid/text/TextWatcher;", BuildConfig.FLAVOR, "s", BuildConfig.FLAVOR, "start", "count", "after", BuildConfig.FLAVOR, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7250c0<String> f39181a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11889l f39182b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Currency f39183c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ NumberFormat f39184d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NumberFormat f39185e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InputCurrencyComponent f39186f;

        public a(C7250c0<String> c7250c0, C11889l c11889l, Currency currency, NumberFormat numberFormat, NumberFormat numberFormat2, InputCurrencyComponent inputCurrencyComponent) {
            this.f39181a = c7250c0;
            this.f39182b = c11889l;
            this.f39183c = currency;
            this.f39184d = numberFormat;
            this.f39185e = numberFormat2;
            this.f39186f = inputCurrencyComponent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.CharSequence, java.lang.String] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s8) throws IOException, ParseException {
            if (Intrinsics.m30301c(String.valueOf(s8), this.f39181a.f28156a) || s8 == null || StringsKt.m30512p0(s8)) {
                return;
            }
            this.f39182b.f43590b.removeTextChangedListener(this);
            String strQuote = Pattern.quote(this.f39183c.getSymbol());
            Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
            String strReplace = new Regex(strQuote).replace(s8, BuildConfig.FLAVOR);
            StringBuilder sb2 = new StringBuilder();
            int length = strReplace.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = strReplace.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            Number number = this.f39184d.parse(sb2.toString());
            if (number != null) {
                double dDoubleValue = number.doubleValue() / 100.0d;
                ?? r10 = this.f39185e.format(dDoubleValue);
                this.f39181a.f28156a = r10;
                this.f39182b.f43590b.setText((CharSequence) r10);
                this.f39182b.f43590b.setSelection(r10.length());
                this.f39182b.f43590b.addTextChangedListener(this);
                this.f39186f.getNumberController().m43735c(Double.valueOf(dDoubleValue));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s8, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s8, int start, int before, int count) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final TextInputLayout m41548b(@NotNull InputCurrencyComponent inputCurrencyComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputCurrency config) {
        Intrinsics.checkNotNullParameter(inputCurrencyComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11889l c11889lM46015c = C11889l.m46015c(uiComponentHelper.getLayoutInflater());
        InputCurrency.Attributes attributes = config.getAttributes();
        String str = "USD";
        if (attributes != null) {
            String label = attributes.getLabel();
            if (label != null) {
                c11889lM46015c.f43591c.setHint(label);
            }
            String placeholder = attributes.getPlaceholder();
            if (placeholder != null) {
                c11889lM46015c.f43591c.setPlaceholderText(placeholder);
                TextInputLayout inputLayout = c11889lM46015c.f43591c;
                Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
                C7368t.m30834a(inputLayout);
            }
            String currencyCode = attributes.getCurrencyCode();
            if (currencyCode != null) {
                str = currencyCode;
            }
        }
        Currency currency = Currency.getInstance(str);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        currencyInstance.setCurrency(currency);
        NumberFormat numberFormat = NumberFormat.getInstance();
        C7250c0 c7250c0 = new C7250c0();
        Editable text = c11889lM46015c.f43590b.getText();
        c7250c0.f28156a = text != null ? text.toString() : 0;
        a aVar = new a(c7250c0, c11889lM46015c, currency, numberFormat, currencyInstance, inputCurrencyComponent);
        if (inputCurrencyComponent.getValue() != null) {
            try {
                c11889lM46015c.f43590b.setText(currencyInstance.format(inputCurrencyComponent.getValue().doubleValue()));
            } catch (Exception unused) {
            }
        }
        c11889lM46015c.f43590b.addTextChangedListener(aVar);
        uiComponentHelper.m41740d(new Function0() { // from class: qr.e1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10399f1.m41549c(config, c11889lM46015c);
            }
        });
        TextInputLayout root = c11889lM46015c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41549c(InputCurrency inputCurrency, C11889l c11889l) {
        InputTextBasedComponentStyle styles = inputCurrency.getStyles();
        if (styles != null) {
            TextInputLayout inputLayout = c11889l.f43591c;
            Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
            C13373d0.m50999k(inputLayout, styles);
        }
        return Unit.f28062a;
    }
}

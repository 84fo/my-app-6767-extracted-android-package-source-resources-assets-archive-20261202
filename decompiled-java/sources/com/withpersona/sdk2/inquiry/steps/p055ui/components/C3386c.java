package com.withpersona.sdk2.inquiry.steps.p055ui.components;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputInternationalDb;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputSelectComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3386c;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8811t;
import p397qr.C10504u1;
import p397qr.C10543z5;
import p397qr.MaskTextInputState;
import p397qr.Option;
import p487ur.C11894q;
import p603yr.C13373d0;
import p603yr.C13381h0;
import p603yr.C13388o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.steps.ui.components.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001aS\u0010\u0019\u001a\u00020\u0012*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/b$c;", "Lqr/l4;", "l", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/b$c;)Lqr/l4;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/b$e;", "m", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/b$e;)Lqr/l4;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/b;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputInternationalDb;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "j", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/b;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputInternationalDb;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Lur/q;", "binding", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onCountryInputClick", "onIdTypeInputClick", BuildConfig.FLAVOR, "countryError", "idTypeError", "valueError", "n", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/b;Lur/q;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3386c {
    @NotNull
    /* JADX INFO: renamed from: j */
    public static final ConstraintLayout m18057j(@NotNull InputInternationalDbComponent inputInternationalDbComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputInternationalDb config) {
        Intrinsics.checkNotNullParameter(inputInternationalDbComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11894q c11894qM46035c = C11894q.m46035c(uiComponentHelper.getLayoutInflater());
        InputInternationalDb.Attributes attributes = config.getAttributes();
        c11894qM46035c.f43611h.setText(attributes != null ? attributes.getLabel() : null);
        c11894qM46035c.f43606c.setHint(attributes != null ? attributes.getLabelIdbCountry() : null);
        c11894qM46035c.f43609f.setHint(attributes != null ? attributes.getLabelIdbType() : null);
        c11894qM46035c.f43612i.setHint(attributes != null ? attributes.getLabelIdbValue() : null);
        EditText editText = c11894qM46035c.f43612i.getEditText();
        if (editText != null) {
            C8811t.m36197b(inputInternationalDbComponent.getIdValueController(), editText);
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.l1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C3386c.m18058k(config, c11894qM46035c);
            }
        });
        c11894qM46035c.getRoot().setTag(c11894qM46035c);
        ConstraintLayout root = c11894qM46035c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m18058k(InputInternationalDb inputInternationalDb, C11894q c11894q) {
        InputInternationalDb.InputInternationalDbComponentStyle styles = inputInternationalDb.getStyles();
        if (styles != null) {
            InputSelectComponentStyle inputSelectStyle = styles.getInputSelectStyle();
            if (inputSelectStyle != null) {
                TextInputLayout idbCountryInput = c11894q.f43606c;
                Intrinsics.checkNotNullExpressionValue(idbCountryInput, "idbCountryInput");
                C13388o.m51052i(idbCountryInput, inputSelectStyle);
                TextInputLayout idbIdTypeInput = c11894q.f43609f;
                Intrinsics.checkNotNullExpressionValue(idbIdTypeInput, "idbIdTypeInput");
                C13388o.m51052i(idbIdTypeInput, inputSelectStyle);
            }
            InputTextBasedComponentStyle inputTextStyle = styles.getInputTextStyle();
            if (inputTextStyle != null) {
                TextInputLayout idbValueInput = c11894q.f43612i;
                Intrinsics.checkNotNullExpressionValue(idbValueInput, "idbValueInput");
                C13373d0.m50999k(idbValueInput, inputTextStyle);
            }
            TextBasedComponentStyle textStyle = styles.getTextStyle();
            if (textStyle != null) {
                TextView idbDescription = c11894q.f43608e;
                Intrinsics.checkNotNullExpressionValue(idbDescription, "idbDescription");
                C13381h0.m51043l(idbDescription, textStyle, null, 2, null);
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Option m18059l(InputInternationalDbComponent.CountryOption countryOption) {
        return new Option(countryOption.getCountryName(), countryOption.getCountryCode(), null, 4, null);
    }

    /* JADX INFO: renamed from: m */
    public static final Option m18060m(InputInternationalDbComponent.IdOption idOption) {
        return new Option(idOption.getName(), idOption.getIdType(), null, 4, null);
    }

    /* JADX INFO: renamed from: n */
    public static final void m18061n(@NotNull InputInternationalDbComponent inputInternationalDbComponent, @NotNull C11894q binding, @NotNull final Function0<Unit> onCountryInputClick, @NotNull final Function0<Unit> onIdTypeInputClick, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        InputInternationalDb.IdType idType;
        Object next;
        Intrinsics.checkNotNullParameter(inputInternationalDbComponent, "<this>");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onCountryInputClick, "onCountryInputClick");
        Intrinsics.checkNotNullParameter(onIdTypeInputClick, "onIdTypeInputClick");
        EditText editText = binding.f43606c.getEditText();
        if (editText != null) {
            editText.setText(CollectionsKt.m30042m0(inputInternationalDbComponent.getCountryOptionsController().m43739b(), "\n", null, null, 0, null, new Function1() { // from class: qr.m1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3386c.m18066s((Option) obj);
                }
            }, 30, null));
        }
        EditText editText2 = binding.f43609f.getEditText();
        if (editText2 != null) {
            editText2.setText(CollectionsKt.m30042m0(inputInternationalDbComponent.getIdTypeOptionsController().m43739b(), "\n", null, null, 0, null, new Function1() { // from class: qr.n1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3386c.m18067t((Option) obj);
                }
            }, 30, null));
        }
        String selectedCountry = inputInternationalDbComponent.getSelectedCountry();
        String selectedIdType = inputInternationalDbComponent.getSelectedIdType();
        List<InputInternationalDbComponent.CountryOption> listM18025j = inputInternationalDbComponent.m18025j();
        List<InputInternationalDbComponent.IdOption> listM18032r = inputInternationalDbComponent.m18032r();
        boolean hideCountryField = inputInternationalDbComponent.getHideCountryField();
        boolean hideIdTypeField = inputInternationalDbComponent.getHideIdTypeField();
        if (selectedCountry == null) {
            binding.f43609f.setEnabled(false);
        } else {
            binding.f43609f.setEnabled(true);
        }
        if (selectedCountry == null && listM18025j != null && listM18025j.size() == 1) {
            inputInternationalDbComponent.getCountryOptionsController().m43740c(C7218o.m30201d(m18059l((InputInternationalDbComponent.CountryOption) CollectionsKt.m30033d0(listM18025j))));
            if (Intrinsics.m30301c(inputInternationalDbComponent.getHideCountryIfSingleChoice(), Boolean.TRUE)) {
                hideCountryField = true;
            }
        }
        if (selectedCountry != null && listM18032r != null && listM18032r.size() == 1) {
            inputInternationalDbComponent.getIdTypeOptionsController().m43740c(C7218o.m30201d(m18060m((InputInternationalDbComponent.IdOption) CollectionsKt.m30033d0(listM18032r))));
            if (Intrinsics.m30301c(inputInternationalDbComponent.getHideTypeIfSingleChoice(), Boolean.TRUE)) {
                hideIdTypeField = true;
            }
        }
        binding.f43606c.setVisibility(hideCountryField ? 8 : 0);
        binding.f43609f.setVisibility(hideIdTypeField ? 8 : 0);
        if (selectedCountry == null || selectedIdType == null) {
            binding.f43612i.setEnabled(false);
            binding.f43608e.setVisibility(8);
        } else {
            binding.f43612i.setEnabled(true);
            List<InputInternationalDb.IdType> listM18024g = inputInternationalDbComponent.m18024g();
            if (listM18024g != null) {
                Iterator<T> it = listM18024g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    InputInternationalDb.IdType idType2 = (InputInternationalDb.IdType) next;
                    if (Intrinsics.m30301c(idType2.getCountryCode(), selectedCountry) && Intrinsics.m30301c(idType2.getIdType(), selectedIdType)) {
                        break;
                    }
                }
                idType = (InputInternationalDb.IdType) next;
            } else {
                idType = null;
            }
            TextInputLayout idbValueInput = binding.f43612i;
            Intrinsics.checkNotNullExpressionValue(idbValueInput, "idbValueInput");
            C10504u1.m41701d(idbValueInput, new MaskTextInputState(null, idType != null ? idType.getMask() : null, idType != null ? idType.getSecure() : null, null, idType != null ? idType.getPlaceholder() : null));
            String description = idType != null ? idType.getDescription() : null;
            if (description == null || StringsKt.m30512p0(description)) {
                binding.f43608e.setVisibility(8);
            } else {
                binding.f43608e.setVisibility(0);
                binding.f43608e.setText(idType != null ? idType.getDescription() : null);
            }
        }
        binding.f43606c.setOnClickListener(new View.OnClickListener() { // from class: qr.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3386c.m18062o(onCountryInputClick, view);
            }
        });
        EditText editText3 = binding.f43606c.getEditText();
        if (editText3 != null) {
            editText3.setOnClickListener(new View.OnClickListener() { // from class: qr.p1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3386c.m18063p(onCountryInputClick, view);
                }
            });
        }
        binding.f43609f.setOnClickListener(new View.OnClickListener() { // from class: qr.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3386c.m18064q(onIdTypeInputClick, view);
            }
        });
        EditText editText4 = binding.f43609f.getEditText();
        if (editText4 != null) {
            editText4.setOnClickListener(new View.OnClickListener() { // from class: qr.r1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3386c.m18065r(onIdTypeInputClick, view);
                }
            });
        }
        binding.f43606c.setError(str);
        binding.f43609f.setError(str2);
        binding.f43612i.setError(str3);
    }

    /* JADX INFO: renamed from: o */
    public static final void m18062o(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: p */
    public static final void m18063p(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: q */
    public static final void m18064q(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: r */
    public static final void m18065r(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: s */
    public static final CharSequence m18066s(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: renamed from: t */
    public static final CharSequence m18067t(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}

package p397qr;

import android.content.Context;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0412u0;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputConfirmationCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputConfirmationCodeComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p313nn.InterfaceC8810s;
import p487ur.C11880c;
import p571xq.C12928g;
import p571xq.C12931h0;
import p603yr.C13373d0;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.collections.IndexedValue;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;
import p638kotlin.text.C7297c0;
import p638kotlin.text.StringsKt;
import tr.C11552a;

/* JADX INFO: renamed from: qr.d1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\r\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputConfirmationCodeComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputConfirmationCode;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "f", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputConfirmationCodeComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputConfirmationCode;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/EditText;", "editText", "Lkotlin/Function0;", BuildConfig.FLAVOR, "moveToPreviousEditText", "l", "(Landroid/widget/EditText;Lkotlin/jvm/functions/Function0;)V", "n", "(Landroid/widget/EditText;)V", BuildConfig.FLAVOR, "originalString", "k", "(Landroid/widget/EditText;Ljava/lang/String;)V", "code", BuildConfig.FLAVOR, "editTexts", "j", "(Ljava/lang/String;Ljava/util/List;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10383d1 {

    /* JADX INFO: renamed from: qr.d1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f39141a = new a();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof TextInputLayout);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final ConstraintLayout m41418f(@NotNull InputConfirmationCodeComponent inputConfirmationCodeComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final InputConfirmationCode config) {
        final InputConfirmationCodeComponent inputConfirmationCodeComponent2;
        Intrinsics.checkNotNullParameter(inputConfirmationCodeComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11880c c11880cM45979c = C11880c.m45979c(uiComponentHelper.getLayoutInflater());
        String strMo36194b = inputConfirmationCodeComponent.getTextController().mo36194b();
        final List listM30218n = C7220p.m30218n(c11880cM45979c.f43533b.getEditText(), c11880cM45979c.f43536e.getEditText(), c11880cM45979c.f43538g.getEditText(), c11880cM45979c.f43535d.getEditText());
        for (IndexedValue indexedValue : CollectionsKt.m30020S0(listM30218n)) {
            int index = indexedValue.getIndex();
            final EditText editText = (EditText) indexedValue.m30057b();
            final EditText editText2 = (EditText) CollectionsKt.m30035f0(listM30218n, index - 1);
            final EditText editText3 = (EditText) CollectionsKt.m30035f0(listM30218n, index + 1);
            Character chM30541v1 = C7297c0.m30541v1(strMo36194b, index);
            if (chM30541v1 != null) {
                char cCharValue = chM30541v1.charValue();
                if (editText != null) {
                    editText.setText(String.valueOf(cCharValue));
                }
            }
            if (editText != null) {
                inputConfirmationCodeComponent2 = inputConfirmationCodeComponent;
                C12931h0.m49511b(editText, new Function1() { // from class: qr.y0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C10383d1.m41419g(inputConfirmationCodeComponent2, c11880cM45979c, listM30218n, editText, editText2, editText3, (String) obj);
                    }
                });
            } else {
                inputConfirmationCodeComponent2 = inputConfirmationCodeComponent;
            }
            if (editText2 != null) {
                m41424l(editText, new Function0() { // from class: qr.z0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10383d1.m41420h(editText2);
                    }
                });
            }
            m41426n(editText);
            inputConfirmationCodeComponent = inputConfirmationCodeComponent2;
        }
        uiComponentHelper.m41740d(new Function0() { // from class: qr.a1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10383d1.m41421i(c11880cM45979c, config);
            }
        });
        ConstraintLayout root = c11880cM45979c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m41419g(InputConfirmationCodeComponent inputConfirmationCodeComponent, C11880c c11880c, List list, EditText editText, EditText editText2, EditText editText3, String newText) {
        Context context;
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC8810s textController = inputConfirmationCodeComponent.getTextController();
        C11552a c11552a = C11552a.f42320a;
        ConstraintLayout root = c11880c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        textController.mo36195c(c11552a.m44913a(root));
        if (newText.length() >= list.size()) {
            m41422j(newText, list);
        } else if (newText.length() > 1) {
            m41423k(editText, newText);
        } else if (StringsKt.m30512p0(newText) && editText2 != null) {
            editText2.requestFocus();
            editText2.setSelection(editText2.length());
        } else if (!StringsKt.m30512p0(newText) && editText3 != null) {
            editText3.requestFocus();
        } else if (!StringsKt.m30512p0(newText)) {
            inputConfirmationCodeComponent.getSubmitCodeHelper().m44917b().invoke();
            EditText editText4 = c11880c.f43535d.getEditText();
            if (editText4 != null && (context = editText4.getContext()) != null) {
                C12928g.m49499d(context);
            }
            EditText editText5 = c11880c.f43535d.getEditText();
            if (editText5 != null) {
                editText5.clearFocus();
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m41420h(EditText editText) {
        editText.requestFocus();
        editText.setSelection(editText.length());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m41421i(C11880c c11880c, InputConfirmationCode inputConfirmationCode) {
        ConstraintLayout root = c11880c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Sequence<TextInputLayout> sequenceM51122p = C13422p.m51122p(C0412u0.m2441a(root), a.f39141a);
        Intrinsics.m30302d(sequenceM51122p, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (TextInputLayout textInputLayout : sequenceM51122p) {
            InputTextBasedComponentStyle styles = inputConfirmationCode.getStyles();
            if (styles != null) {
                C13373d0.m50999k(textInputLayout, styles);
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m41422j(String str, List<? extends EditText> list) {
        if (str.length() >= list.size()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                int length = (str.length() - list.size()) + i10;
                EditText editText = list.get(i10);
                if (editText != null) {
                    editText.setText(String.valueOf(str.charAt(length)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m41423k(EditText editText, String str) {
        if (editText.getSelectionStart() == 1) {
            editText.setText(String.valueOf(C7297c0.m30540u1(str)));
        } else {
            editText.setText(String.valueOf(C7297c0.m30542w1(str)));
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m41424l(final EditText editText, final Function0<Unit> function0) {
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: qr.c1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                    return C10383d1.m41425m(editText, function0, view, i10, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m41425m(EditText editText, Function0 function0, View view, int i10, KeyEvent keyEvent) {
        if (i10 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() != 0) {
            return false;
        }
        function0.invoke();
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final void m41426n(final EditText editText) {
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: qr.b1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    C10383d1.m41427o(editText, view, z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m41427o(EditText editText, View view, boolean z10) {
        if (z10) {
            Editable text = editText.getText();
            editText.setSelection(text != null ? text.length() : 0);
        }
    }
}

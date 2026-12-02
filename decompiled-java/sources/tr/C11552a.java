package tr;

import android.view.View;
import android.widget.EditText;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import org.jetbrains.annotations.NotNull;
import p346or.C9770f;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Ltr/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "a", "(Landroid/view/View;)Ljava/lang/String;", BuildConfig.FLAVOR, "b", "(Landroid/view/View;)Z", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11552a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11552a f42320a = new C11552a();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m44913a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(C9770f.f36739J);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(C9770f.f36726C0);
        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(C9770f.f36744L0);
        TextInputLayout textInputLayout4 = (TextInputLayout) view.findViewById(C9770f.f36745M);
        EditText editText = textInputLayout.getEditText();
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        EditText editText2 = textInputLayout2.getEditText();
        String strValueOf2 = String.valueOf(editText2 != null ? editText2.getText() : null);
        EditText editText3 = textInputLayout3.getEditText();
        String strValueOf3 = String.valueOf(editText3 != null ? editText3.getText() : null);
        EditText editText4 = textInputLayout4.getEditText();
        return CollectionsKt.m30042m0(C7220p.m30218n(strValueOf, strValueOf2, strValueOf3, String.valueOf(editText4 != null ? editText4.getText() : null)), BuildConfig.FLAVOR, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m44914b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return m44913a(view).length() == 4;
    }
}

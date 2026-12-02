package md;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.C2730a;
import p217jc.C6836e;
import p217jc.C6840i;

/* JADX INFO: renamed from: md.w */
/* JADX INFO: loaded from: classes2.dex */
public class C8041w extends AbstractC8036r {

    /* JADX INFO: renamed from: e */
    public int f30167e;

    /* JADX INFO: renamed from: f */
    public EditText f30168f;

    /* JADX INFO: renamed from: g */
    public final View.OnClickListener f30169g;

    public C8041w(@NonNull C2730a c2730a, int i10) {
        super(c2730a);
        this.f30167e = C6836e.f26410a;
        this.f30169g = new View.OnClickListener() { // from class: md.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8041w.m32764v(this.f30166a, view);
            }
        };
        if (i10 != 0) {
            this.f30167e = i10;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m32764v(C8041w c8041w, View view) {
        EditText editText = c8041w.f30168f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c8041w.m32766w()) {
            c8041w.f30168f.setTransformationMethod(null);
        } else {
            c8041w.f30168f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c8041w.f30168f.setSelection(selectionEnd);
        }
        c8041w.m32708r();
    }

    /* JADX INFO: renamed from: x */
    public static boolean m32765x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: b */
    public void mo32707b(CharSequence charSequence, int i10, int i11, int i12) {
        m32708r();
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: c */
    public int mo32664c() {
        return C6840i.f26519v;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: d */
    public int mo32665d() {
        return this.f30167e;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo32667f() {
        return this.f30169g;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: l */
    public boolean mo32701l() {
        return true;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: m */
    public boolean mo32702m() {
        return !m32766w();
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: n */
    public void mo32669n(EditText editText) {
        this.f30168f = editText;
        m32708r();
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: s */
    public void mo32671s() {
        if (m32765x(this.f30168f)) {
            this.f30168f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: u */
    public void mo32672u() {
        EditText editText = this.f30168f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m32766w() {
        EditText editText = this.f30168f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}

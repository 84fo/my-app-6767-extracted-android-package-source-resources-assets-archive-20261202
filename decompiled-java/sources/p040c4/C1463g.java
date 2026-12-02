package p040c4;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C0670c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: c4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1463g implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f6207a;

    /* JADX INFO: renamed from: b */
    public final boolean f6208b;

    /* JADX INFO: renamed from: c */
    public C0670c.f f6209c;

    /* JADX INFO: renamed from: d */
    public int f6210d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    public int f6211e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f6212f = true;

    /* JADX INFO: renamed from: c4.g$a */
    public static class a extends C0670c.f {

        /* JADX INFO: renamed from: a */
        public final Reference<EditText> f6213a;

        public a(EditText editText) {
            this.f6213a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C0670c.f
        /* JADX INFO: renamed from: b */
        public void mo1136b() {
            super.mo1136b();
            C1463g.m8043b(this.f6213a.get(), 1);
        }
    }

    public C1463g(EditText editText, boolean z10) {
        this.f6207a = editText;
        this.f6208b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m8043b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0670c.m3510c().m3523p(editableText);
            C1460d.m8020b(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0670c.f m8044a() {
        if (this.f6209c == null) {
            this.f6209c = new a(this.f6207a);
        }
        return this.f6209c;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX INFO: renamed from: c */
    public void m8045c(boolean z10) {
        if (this.f6212f != z10) {
            if (this.f6209c != null) {
                C0670c.m3510c().m3528u(this.f6209c);
            }
            this.f6212f = z10;
            if (z10) {
                m8043b(this.f6207a, C0670c.m3510c().m3516e());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8046d() {
        if (this.f6212f) {
            return (this.f6208b || C0670c.m3514i()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f6207a.isInEditMode() || m8046d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM3516e = C0670c.m3510c().m3516e();
        if (iM3516e != 0) {
            if (iM3516e == 1) {
                C0670c.m3510c().m3526s((Spannable) charSequence, i10, i10 + i12, this.f6210d, this.f6211e);
                return;
            } else if (iM3516e != 3) {
                return;
            }
        }
        C0670c.m3510c().m3527t(m8044a());
    }
}

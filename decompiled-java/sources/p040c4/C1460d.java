package p040c4;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: c4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1460d implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f6196a;

    /* JADX INFO: renamed from: b */
    public C0670c.f f6197b;

    /* JADX INFO: renamed from: c4.d$a */
    public static class a extends C0670c.f {

        /* JADX INFO: renamed from: a */
        public final Reference<TextView> f6198a;

        /* JADX INFO: renamed from: b */
        public final Reference<C1460d> f6199b;

        public a(TextView textView, C1460d c1460d) {
            this.f6198a = new WeakReference(textView);
            this.f6199b = new WeakReference(c1460d);
        }

        @Override // androidx.emoji2.text.C0670c.f
        /* JADX INFO: renamed from: b */
        public void mo1136b() {
            CharSequence text;
            CharSequence charSequenceM3523p;
            super.mo1136b();
            TextView textView = this.f6198a.get();
            if (m8022c(textView, this.f6199b.get()) && textView.isAttachedToWindow() && text != (charSequenceM3523p = C0670c.m3510c().m3523p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM3523p);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM3523p);
                textView.setText(charSequenceM3523p);
                if (charSequenceM3523p instanceof Spannable) {
                    C1460d.m8020b((Spannable) charSequenceM3523p, selectionStart, selectionEnd);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m8022c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public C1460d(@NonNull TextView textView) {
        this.f6196a = textView;
    }

    /* JADX INFO: renamed from: b */
    public static void m8020b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0670c.f m8021a() {
        if (this.f6197b == null) {
            this.f6197b = new a(this.f6196a, this);
        }
        return this.f6197b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f6196a.isInEditMode()) {
            return charSequence;
        }
        int iM3516e = C0670c.m3510c().m3516e();
        if (iM3516e != 0) {
            if (iM3516e == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f6196a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return C0670c.m3510c().m3524q(charSequence, 0, charSequence.length());
            }
            if (iM3516e != 3) {
                return charSequence;
            }
        }
        C0670c.m3510c().m3527t(m8021a());
        return charSequence;
    }
}

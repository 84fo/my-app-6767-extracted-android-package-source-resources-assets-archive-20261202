package p040c4;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;

/* JADX INFO: renamed from: c4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1459c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final TextView f6194a;

    /* JADX INFO: renamed from: b */
    public final a f6195b;

    /* JADX INFO: renamed from: c4.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m8018a(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
            return C0670c.m3511f(inputConnection, editable, i10, i11, z10);
        }

        /* JADX INFO: renamed from: b */
        public void m8019b(@NonNull EditorInfo editorInfo) {
            if (C0670c.m3514i()) {
                C0670c.m3510c().m3529v(editorInfo);
            }
        }
    }

    public C1459c(@NonNull TextView textView, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    /* JADX INFO: renamed from: a */
    public final Editable m8017a() {
        return this.f6194a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        return this.f6195b.m8018a(this, m8017a(), i10, i11, false) || super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        return this.f6195b.m8018a(this, m8017a(), i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11);
    }

    public C1459c(@NonNull TextView textView, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull a aVar) {
        super(inputConnection, false);
        this.f6194a = textView;
        this.f6195b = aVar;
        aVar.m8019b(editorInfo);
    }
}

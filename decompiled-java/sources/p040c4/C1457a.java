package p040c4;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import p549x2.C12778g;

/* JADX INFO: renamed from: c4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1457a {

    /* JADX INFO: renamed from: a */
    public final b f6186a;

    /* JADX INFO: renamed from: b */
    public int f6187b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public int f6188c = 0;

    /* JADX INFO: renamed from: c4.a$a */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final EditText f6189a;

        /* JADX INFO: renamed from: b */
        public final C1463g f6190b;

        public a(@NonNull EditText editText, boolean z10) {
            this.f6189a = editText;
            C1463g c1463g = new C1463g(editText, z10);
            this.f6190b = c1463g;
            editText.addTextChangedListener(c1463g);
            editText.setEditableFactory(C1458b.getInstance());
        }

        @Override // p040c4.C1457a.b
        /* JADX INFO: renamed from: a */
        public KeyListener mo8014a(KeyListener keyListener) {
            if (keyListener instanceof C1461e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C1461e(keyListener);
        }

        @Override // p040c4.C1457a.b
        /* JADX INFO: renamed from: b */
        public InputConnection mo8015b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            return inputConnection instanceof C1459c ? inputConnection : new C1459c(this.f6189a, inputConnection, editorInfo);
        }

        @Override // p040c4.C1457a.b
        /* JADX INFO: renamed from: c */
        public void mo8016c(boolean z10) {
            this.f6190b.m8045c(z10);
        }
    }

    /* JADX INFO: renamed from: c4.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public KeyListener mo8014a(KeyListener keyListener) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public InputConnection mo8015b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo8016c(boolean z10) {
            throw null;
        }
    }

    public C1457a(@NonNull EditText editText, boolean z10) {
        C12778g.m48588h(editText, "editText cannot be null");
        this.f6186a = new a(editText, z10);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m8011a(KeyListener keyListener) {
        return this.f6186a.mo8014a(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public InputConnection m8012b(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f6186a.mo8015b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m8013c(boolean z10) {
        this.f6186a.mo8016c(z10);
    }
}

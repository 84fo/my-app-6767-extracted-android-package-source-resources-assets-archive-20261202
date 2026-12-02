package p371q;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import p040c4.C1457a;
import p183i.C6375j;

/* JADX INFO: renamed from: q.m */
/* JADX INFO: loaded from: classes.dex */
public class C10182m {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final EditText f38281a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C1457a f38282b;

    public C10182m(@NonNull EditText editText) {
        this.f38281a = editText;
        this.f38282b = new C1457a(editText, false);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m40711a(KeyListener keyListener) {
        return m40712b(keyListener) ? this.f38282b.m8011a(keyListener) : keyListener;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40712b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: renamed from: c */
    public void m40713c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f38281a.getContext().obtainStyledAttributes(attributeSet, C6375j.f24606i0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(C6375j.f24676w0) ? typedArrayObtainStyledAttributes.getBoolean(C6375j.f24676w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m40715e(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public InputConnection m40714d(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return this.f38282b.m8012b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: e */
    public void m40715e(boolean z10) {
        this.f38282b.m8013c(z10);
    }
}

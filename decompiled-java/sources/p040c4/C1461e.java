package p040c4;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;

/* JADX INFO: renamed from: c4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1461e implements KeyListener {

    /* JADX INFO: renamed from: a */
    public final KeyListener f6200a;

    /* JADX INFO: renamed from: b */
    public final a f6201b;

    /* JADX INFO: renamed from: c4.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m8023a(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
            return C0670c.m3512g(editable, i10, keyEvent);
        }
    }

    public C1461e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f6200a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f6200a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f6201b.m8023a(editable, i10, keyEvent) || this.f6200a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f6200a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f6200a.onKeyUp(view, editable, i10, keyEvent);
    }

    public C1461e(KeyListener keyListener, a aVar) {
        this.f6200a = keyListener;
        this.f6201b = aVar;
    }
}

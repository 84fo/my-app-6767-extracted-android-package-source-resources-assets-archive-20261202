package p371q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.core.view.C0368d;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0360a0;
import p004a3.C0062a;
import p004a3.C0064c;
import p065d3.C3552i;
import p065d3.C3553j;
import p183i.C6366a;

/* JADX INFO: renamed from: q.l */
/* JADX INFO: loaded from: classes.dex */
public class C10180l extends EditText implements InterfaceC0360a0 {

    /* JADX INFO: renamed from: a */
    public final C10161e f38265a;

    /* JADX INFO: renamed from: b */
    public final C10153b0 f38266b;

    /* JADX INFO: renamed from: c */
    public final C10150a0 f38267c;

    /* JADX INFO: renamed from: d */
    public final C3553j f38268d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final C10182m f38269e;

    /* JADX INFO: renamed from: f */
    public a f38270f;

    /* JADX INFO: renamed from: q.l$a */
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public TextClassifier m40702a() {
            return C10180l.super.getTextClassifier();
        }

        /* JADX INFO: renamed from: b */
        public void m40703b(TextClassifier textClassifier) {
            C10180l.super.setTextClassifier(textClassifier);
        }
    }

    public C10180l(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24247D);
    }

    @NonNull
    private a getSuperCaller() {
        if (this.f38270f == null) {
            this.f38270f = new a();
        }
        return this.f38270f;
    }

    @Override // androidx.core.view.InterfaceC0360a0
    /* JADX INFO: renamed from: a */
    public C0368d mo2048a(@NonNull C0368d c0368d) {
        return this.f38268d.mo2479a(this, c0368d);
    }

    /* JADX INFO: renamed from: d */
    public void m40701d(C10182m c10182m) {
        KeyListener keyListener = getKeyListener();
        if (c10182m.m40712b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM40711a = c10182m.m40711a(keyListener);
            if (keyListenerM40711a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM40711a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10153b0 c10153b0 = this.f38266b;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38266b.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38266b.m40520k();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        C10150a0 c10150a0;
        return (Build.VERSION.SDK_INT >= 28 || (c10150a0 = this.f38267c) == null) ? getSuperCaller().m40702a() : c10150a0.m40503a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        String[] strArrM2225C;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f38266b.m40527r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM40746a = C10186o.m40746a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM40746a != null && Build.VERSION.SDK_INT <= 30 && (strArrM2225C = C0400o0.m2225C(this)) != null) {
            C0062a.m130c(editorInfo, strArrM2225C);
            inputConnectionM40746a = C0064c.m139c(this, inputConnectionM40746a, editorInfo);
        }
        return this.f38269e.m40714d(inputConnectionM40746a, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C10202w.m40873a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (C10202w.m40874b(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38266b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38266b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f38269e.m40715e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f38269e.m40711a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38265a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38266b.m40532w(colorStateList);
        this.f38266b.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38266b.m40533x(mode);
        this.f38266b.m40512b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10153b0 c10153b0 = this.f38266b;
        if (c10153b0 != null) {
            c10153b0.m40526q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C10150a0 c10150a0;
        if (Build.VERSION.SDK_INT >= 28 || (c10150a0 = this.f38267c) == null) {
            getSuperCaller().m40703b(textClassifier);
        } else {
            c10150a0.m40504b(textClassifier);
        }
    }

    public C10180l(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10161e c10161e = new C10161e(this);
        this.f38265a = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38266b = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10153b0.m40512b();
        this.f38267c = new C10150a0(this);
        this.f38268d = new C3553j();
        C10182m c10182m = new C10182m(this);
        this.f38269e = c10182m;
        c10182m.m40713c(attributeSet, i10);
        m40701d(c10182m);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}

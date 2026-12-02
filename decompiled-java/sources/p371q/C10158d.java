package p371q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import p065d3.C3552i;
import p183i.C6366a;
import p232k.C6936a;

/* JADX INFO: renamed from: q.d */
/* JADX INFO: loaded from: classes.dex */
public class C10158d extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    public static final int[] f38200d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    public final C10161e f38201a;

    /* JADX INFO: renamed from: b */
    public final C10153b0 f38202b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C10182m f38203c;

    public C10158d(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24277q);
    }

    /* JADX INFO: renamed from: a */
    public void m40609a(C10182m c10182m) {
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
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10153b0 c10153b0 = this.f38202b;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38202b.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38202b.m40520k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f38203c.m40714d(C10186o.m40746a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38202b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38202b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f38203c.m40715e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f38203c.m40711a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38201a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38202b.m40532w(colorStateList);
        this.f38202b.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38202b.m40533x(mode);
        this.f38202b.m40512b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10153b0 c10153b0 = this.f38202b;
        if (c10153b0 != null) {
            c10153b0.m40526q(context, i10);
        }
    }

    public C10158d(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10154b1 c10154b1M40545v = C10154b1.m40545v(getContext(), attributeSet, f38200d, i10, 0);
        if (c10154b1M40545v.m40564s(0)) {
            setDropDownBackgroundDrawable(c10154b1M40545v.m40552g(0));
        }
        c10154b1M40545v.m40566x();
        C10161e c10161e = new C10161e(this);
        this.f38201a = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38202b = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10153b0.m40512b();
        C10182m c10182m = new C10182m(this);
        this.f38203c = c10182m;
        c10182m.m40713c(attributeSet, i10);
        m40609a(c10182m);
    }
}

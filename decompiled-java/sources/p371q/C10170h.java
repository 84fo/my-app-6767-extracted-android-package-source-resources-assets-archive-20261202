package p371q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import p065d3.C3552i;
import p183i.C6366a;
import p232k.C6936a;

/* JADX INFO: renamed from: q.h */
/* JADX INFO: loaded from: classes.dex */
public class C10170h extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C10173i f38237a;

    /* JADX INFO: renamed from: b */
    public final C10161e f38238b;

    /* JADX INFO: renamed from: c */
    public final C10153b0 f38239c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public C10184n f38240d;

    public C10170h(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24280t);
    }

    @NonNull
    private C10184n getEmojiTextViewHelper() {
        if (this.f38240d == null) {
            this.f38240d = new C10184n(this);
        }
        return this.f38240d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10153b0 c10153b0 = this.f38239c;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            c10173i.m40659a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            return c10173i.m40660b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            return c10173i.m40661c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38239c.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38239c.m40520k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        return C10186o.m40746a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m40742d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            c10173i.m40663e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38239c;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38239c;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m40743e(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38238b;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            c10173i.m40664f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C10173i c10173i = this.f38237a;
        if (c10173i != null) {
            c10173i.m40665g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38239c.m40532w(colorStateList);
        this.f38239c.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38239c.m40533x(mode);
        this.f38239c.m40512b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10153b0 c10153b0 = this.f38239c;
        if (c10153b0 != null) {
            c10153b0.m40526q(context, i10);
        }
    }

    public C10170h(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38239c = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10153b0.m40512b();
        C10161e c10161e = new C10161e(this);
        this.f38238b = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10173i c10173i = new C10173i(this);
        this.f38237a = c10173i;
        c10173i.m40662d(attributeSet, i10);
        getEmojiTextViewHelper().m40741c(attributeSet, i10);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(C6936a.m29095b(getContext(), i10));
    }
}

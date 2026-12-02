package p371q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import p065d3.InterfaceC3554k;
import p183i.C6366a;
import p232k.C6936a;

/* JADX INFO: renamed from: q.g */
/* JADX INFO: loaded from: classes.dex */
public class C10167g extends CheckBox implements InterfaceC3554k {

    /* JADX INFO: renamed from: a */
    public final C10176j f38231a;

    /* JADX INFO: renamed from: b */
    public final C10161e f38232b;

    /* JADX INFO: renamed from: c */
    public final C10153b0 f38233c;

    /* JADX INFO: renamed from: d */
    public C10184n f38234d;

    public C10167g(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24279s);
    }

    @NonNull
    private C10184n getEmojiTextViewHelper() {
        if (this.f38234d == null) {
            this.f38234d = new C10184n(this);
        }
        return this.f38234d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10153b0 c10153b0 = this.f38233c;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    @Override // p065d3.InterfaceC3554k
    public ColorStateList getSupportButtonTintList() {
        C10176j c10176j = this.f38231a;
        if (c10176j != null) {
            return c10176j.m40669b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C10176j c10176j = this.f38231a;
        if (c10176j != null) {
            return c10176j.m40670c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38233c.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38233c.m40520k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m40742d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C10176j c10176j = this.f38231a;
        if (c10176j != null) {
            c10176j.m40672e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38233c;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38233c;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m40743e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m40739a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38232b;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    @Override // p065d3.InterfaceC3554k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C10176j c10176j = this.f38231a;
        if (c10176j != null) {
            c10176j.m40673f(colorStateList);
        }
    }

    @Override // p065d3.InterfaceC3554k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C10176j c10176j = this.f38231a;
        if (c10176j != null) {
            c10176j.m40674g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38233c.m40532w(colorStateList);
        this.f38233c.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38233c.m40533x(mode);
        this.f38233c.m40512b();
    }

    public C10167g(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10176j c10176j = new C10176j(this);
        this.f38231a = c10176j;
        c10176j.m40671d(attributeSet, i10);
        C10161e c10161e = new C10161e(this);
        this.f38232b = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38233c = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        getEmojiTextViewHelper().m40741c(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C6936a.m29095b(getContext(), i10));
    }
}

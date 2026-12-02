package p371q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.NonNull;
import p065d3.C3552i;
import p065d3.InterfaceC3545b;
import p183i.C6366a;

/* JADX INFO: renamed from: q.f */
/* JADX INFO: loaded from: classes.dex */
public class C10164f extends Button implements InterfaceC3545b {

    /* JADX INFO: renamed from: a */
    public final C10161e f38228a;

    /* JADX INFO: renamed from: b */
    public final C10153b0 f38229b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public C10184n f38230c;

    public C10164f(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24278r);
    }

    @NonNull
    private C10184n getEmojiTextViewHelper() {
        if (this.f38230c == null) {
            this.f38230c = new C10184n(this);
        }
        return this.f38230c;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C10172h1.f38243c) {
            return super.getAutoSizeMaxTextSize();
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            return c10153b0.m40514e();
        }
        return -1;
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public int getAutoSizeMinTextSize() {
        if (C10172h1.f38243c) {
            return super.getAutoSizeMinTextSize();
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            return c10153b0.m40515f();
        }
        return -1;
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public int getAutoSizeStepGranularity() {
        if (C10172h1.f38243c) {
            return super.getAutoSizeStepGranularity();
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            return c10153b0.m40516g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C10172h1.f38243c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C10153b0 c10153b0 = this.f38229b;
        return c10153b0 != null ? c10153b0.m40517h() : new int[0];
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C10172h1.f38243c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            return c10153b0.m40518i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38229b.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38229b.m40520k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40524o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 == null || C10172h1.f38243c || !c10153b0.m40521l()) {
            return;
        }
        this.f38229b.m40513c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m40742d(z10);
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (C10172h1.f38243c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40529t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) {
        if (C10172h1.f38243c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40530u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (C10172h1.f38243c) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40531v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m40743e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m40739a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z10) {
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40528s(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38228a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38229b.m40532w(colorStateList);
        this.f38229b.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38229b.m40533x(mode);
        this.f38229b.m40512b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40526q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (C10172h1.f38243c) {
            super.setTextSize(i10, f10);
            return;
        }
        C10153b0 c10153b0 = this.f38229b;
        if (c10153b0 != null) {
            c10153b0.m40508A(i10, f10);
        }
    }

    public C10164f(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10161e c10161e = new C10161e(this);
        this.f38228a = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38229b = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10153b0.m40512b();
        getEmojiTextViewHelper().m40741c(attributeSet, i10);
    }
}

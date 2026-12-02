package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1200o;
import bd.C1203r;
import id.C6503h;
import id.C6506k;
import id.InterfaceC6509n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p065d3.C3552i;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p332oc.C9635a;
import p333od.C9636a;
import p371q.C10164f;
import p374q2.C10220a;
import p407r3.AbstractC10584a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends C10164f implements Checkable, InterfaceC6509n {

    /* JADX INFO: renamed from: r */
    public static final int[] f9880r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s */
    public static final int[] f9881s = {R.attr.state_checked};

    /* JADX INFO: renamed from: t */
    public static final int f9882t = C6841j.f26540p;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final C9635a f9883d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final LinkedHashSet<InterfaceC2628a> f9884e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2629b f9885f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f9886g;

    /* JADX INFO: renamed from: h */
    public ColorStateList f9887h;

    /* JADX INFO: renamed from: i */
    public Drawable f9888i;

    /* JADX INFO: renamed from: j */
    public String f9889j;

    /* JADX INFO: renamed from: k */
    public int f9890k;

    /* JADX INFO: renamed from: l */
    public int f9891l;

    /* JADX INFO: renamed from: m */
    public int f9892m;

    /* JADX INFO: renamed from: n */
    public int f9893n;

    /* JADX INFO: renamed from: o */
    public boolean f9894o;

    /* JADX INFO: renamed from: p */
    public boolean f9895p;

    /* JADX INFO: renamed from: q */
    public int f9896q;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$a */
    public interface InterfaceC2628a {
        /* JADX INFO: renamed from: a */
        void m12577a(MaterialButton materialButton, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$b */
    public interface InterfaceC2629b {
        /* JADX INFO: renamed from: a */
        void mo12578a(MaterialButton materialButton, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c */
    public static class C2630c extends AbstractC10584a {
        public static final Parcelable.Creator<C2630c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f9897c;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c$a */
        public class a implements Parcelable.ClassLoaderCreator<C2630c> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2630c createFromParcel(@NonNull Parcel parcel) {
                return new C2630c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2630c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2630c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2630c[] newArray(int i10) {
                return new C2630c[i10];
            }
        }

        public C2630c(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: f */
        public final void m12579f(@NonNull Parcel parcel) {
            this.f9897c = parcel.readInt() == 1;
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f9897c ? 1 : 0);
        }

        public C2630c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m12579f(parcel);
        }
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: a */
    public boolean m12568a() {
        C9635a c9635a = this.f9883d;
        return c9635a != null && c9635a.m38594p();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12569b() {
        int i10 = this.f9896q;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12570c() {
        int i10 = this.f9896q;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12571d() {
        int i10 = this.f9896q;
        return i10 == 16 || i10 == 32;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12572e() {
        return C0400o0.m2308z(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12573f() {
        C9635a c9635a = this.f9883d;
        return (c9635a == null || c9635a.m38593o()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final void m12574g() {
        if (m12570c()) {
            C3552i.m18843m(this, this.f9888i, null, null, null);
        } else if (m12569b()) {
            C3552i.m18843m(this, null, null, this.f9888i, null);
        } else if (m12571d()) {
            C3552i.m18843m(this, null, this.f9888i, null, null);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f9889j)) {
            return (m12568a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f9889j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m12573f()) {
            return this.f9883d.m38580b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f9888i;
    }

    public int getIconGravity() {
        return this.f9896q;
    }

    public int getIconPadding() {
        return this.f9893n;
    }

    public int getIconSize() {
        return this.f9890k;
    }

    public ColorStateList getIconTint() {
        return this.f9887h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f9886g;
    }

    public int getInsetBottom() {
        return this.f9883d.m38581c();
    }

    public int getInsetTop() {
        return this.f9883d.m38582d();
    }

    public ColorStateList getRippleColor() {
        if (m12573f()) {
            return this.f9883d.m38586h();
        }
        return null;
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        if (m12573f()) {
            return this.f9883d.m38587i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m12573f()) {
            return this.f9883d.m38588j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m12573f()) {
            return this.f9883d.m38589k();
        }
        return 0;
    }

    @Override // p371q.C10164f
    public ColorStateList getSupportBackgroundTintList() {
        return m12573f() ? this.f9883d.m38590l() : super.getSupportBackgroundTintList();
    }

    @Override // p371q.C10164f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m12573f() ? this.f9883d.m38591m() : super.getSupportBackgroundTintMode();
    }

    /* JADX INFO: renamed from: h */
    public final void m12575h(boolean z10) {
        Drawable drawable = this.f9888i;
        if (drawable != null) {
            Drawable drawableMutate = C10220a.m40955r(drawable).mutate();
            this.f9888i = drawableMutate;
            C10220a.m40952o(drawableMutate, this.f9887h);
            PorterDuff.Mode mode = this.f9886g;
            if (mode != null) {
                C10220a.m40953p(this.f9888i, mode);
            }
            int intrinsicWidth = this.f9890k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f9888i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f9890k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f9888i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f9888i;
            int i10 = this.f9891l;
            int i11 = this.f9892m;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f9888i.setVisible(true, z10);
        }
        if (z10) {
            m12574g();
            return;
        }
        Drawable[] drawableArrM18834d = C3552i.m18834d(this);
        Drawable drawable3 = drawableArrM18834d[0];
        Drawable drawable4 = drawableArrM18834d[1];
        Drawable drawable5 = drawableArrM18834d[2];
        if ((!m12570c() || drawable3 == this.f9888i) && ((!m12569b() || drawable5 == this.f9888i) && (!m12571d() || drawable4 == this.f9888i))) {
            return;
        }
        m12574g();
    }

    /* JADX INFO: renamed from: i */
    public final void m12576i(int i10, int i11) {
        if (this.f9888i == null || getLayout() == null) {
            return;
        }
        if (!m12570c() && !m12569b()) {
            if (m12571d()) {
                this.f9891l = 0;
                if (this.f9896q == 16) {
                    this.f9892m = 0;
                    m12575h(false);
                    return;
                }
                int intrinsicHeight = this.f9890k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f9888i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f9893n) - getPaddingBottom()) / 2);
                if (this.f9892m != iMax) {
                    this.f9892m = iMax;
                    m12575h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f9892m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f9896q;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f9891l = 0;
            m12575h(false);
            return;
        }
        int intrinsicWidth = this.f9890k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f9888i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - C0400o0.m2227D(this)) - intrinsicWidth) - this.f9893n) - C0400o0.m2229E(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m12572e() != (this.f9896q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f9891l != textLayoutWidth) {
            this.f9891l = textLayoutWidth;
            m12575h(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f9894o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m12573f()) {
            C6503h.m27735f(this, this.f9883d.m38584f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (m12568a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9880r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9881s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p371q.C10164f, android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // p371q.C10164f, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m12568a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p371q.C10164f, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m12576i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2630c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2630c c2630c = (C2630c) parcelable;
        super.onRestoreInstanceState(c2630c.m41866a());
        setChecked(c2630c.f9897c);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        C2630c c2630c = new C2630c(super.onSaveInstanceState());
        c2630c.f9897c = this.f9894o;
        return c2630c;
    }

    @Override // p371q.C10164f, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        m12576i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f9883d.m38595q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f9888i != null) {
            if (this.f9888i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f9889j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (m12573f()) {
            this.f9883d.m38597s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // p371q.C10164f, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m12573f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f9883d.m38598t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // p371q.C10164f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (m12573f()) {
            this.f9883d.m38599u(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (m12568a() && isEnabled() && this.f9894o != z10) {
            this.f9894o = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m12596m(this, this.f9894o);
            }
            if (this.f9895p) {
                return;
            }
            this.f9895p = true;
            Iterator<InterfaceC2628a> it = this.f9884e.iterator();
            while (it.hasNext()) {
                it.next().m12577a(this, this.f9894o);
            }
            this.f9895p = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (m12573f()) {
            this.f9883d.m38600v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (m12573f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (m12573f()) {
            this.f9883d.m38584f().m27693Z(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f9888i != drawable) {
            this.f9888i = drawable;
            m12575h(true);
            m12576i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f9896q != i10) {
            this.f9896q = i10;
            m12576i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f9893n != i10) {
            this.f9893n = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f9890k != i10) {
            this.f9890k = i10;
            m12575h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f9887h != colorStateList) {
            this.f9887h = colorStateList;
            m12575h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f9886g != mode) {
            this.f9886g = mode;
            m12575h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(C6936a.m29094a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f9883d.m38601w(i10);
    }

    public void setInsetTop(int i10) {
        this.f9883d.m38602x(i10);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC2629b interfaceC2629b) {
        this.f9885f = interfaceC2629b;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        InterfaceC2629b interfaceC2629b = this.f9885f;
        if (interfaceC2629b != null) {
            interfaceC2629b.mo12578a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m12573f()) {
            this.f9883d.m38603y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (m12573f()) {
            setRippleColor(C6936a.m29094a(getContext(), i10));
        }
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        if (!m12573f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f9883d.m38604z(c6506k);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (m12573f()) {
            this.f9883d.m38568A(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m12573f()) {
            this.f9883d.m38569B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (m12573f()) {
            setStrokeColor(C6936a.m29094a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (m12573f()) {
            this.f9883d.m38570C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (m12573f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // p371q.C10164f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m12573f()) {
            this.f9883d.m38571D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // p371q.C10164f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m12573f()) {
            this.f9883d.m38572E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        m12576i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f9883d.m38573F(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f9894o);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26333x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f9882t;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f9884e = new LinkedHashSet<>();
        this.f9894o = false;
        this.f9895p = false;
        Context context2 = getContext();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26599F2, i10, i11, new int[0]);
        this.f9893n = typedArrayM6584i.getDimensionPixelSize(C6842k.f26716S2, 0);
        this.f9886g = C1203r.m6602i(typedArrayM6584i.getInt(C6842k.f26743V2, -1), PorterDuff.Mode.SRC_IN);
        this.f9887h = C5155c.m24055a(getContext(), typedArrayM6584i, C6842k.f26734U2);
        this.f9888i = C5155c.m24058d(getContext(), typedArrayM6584i, C6842k.f26698Q2);
        this.f9896q = typedArrayM6584i.getInteger(C6842k.f26707R2, 1);
        this.f9890k = typedArrayM6584i.getDimensionPixelSize(C6842k.f26725T2, 0);
        C9635a c9635a = new C9635a(this, C6506k.m27741e(context2, attributeSet, i10, i11).m27781m());
        this.f9883d = c9635a;
        c9635a.m38596r(typedArrayM6584i);
        typedArrayM6584i.recycle();
        setCompoundDrawablePadding(this.f9893n);
        m12575h(this.f9888i != null);
    }
}

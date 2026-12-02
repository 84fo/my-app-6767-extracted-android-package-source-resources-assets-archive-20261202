package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import bd.C1200o;
import id.C6503h;
import id.C6506k;
import id.InterfaceC6509n;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p333od.C9636a;
import p382qc.C10267b;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC6509n {

    /* JADX INFO: renamed from: n */
    public static final int[] f9917n = {R.attr.state_checkable};

    /* JADX INFO: renamed from: o */
    public static final int[] f9918o = {R.attr.state_checked};

    /* JADX INFO: renamed from: p */
    public static final int[] f9919p = {C6833b.f26300Z};

    /* JADX INFO: renamed from: q */
    public static final int f9920q = C6841j.f26541q;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final C10267b f9921j;

    /* JADX INFO: renamed from: k */
    public boolean f9922k;

    /* JADX INFO: renamed from: l */
    public boolean f9923l;

    /* JADX INFO: renamed from: m */
    public boolean f9924m;

    /* JADX INFO: renamed from: com.google.android.material.card.MaterialCardView$a */
    public interface InterfaceC2636a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26275A);
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f9921j.m41126l().getBounds());
        return rectF;
    }

    /* JADX INFO: renamed from: f */
    public final void m12612f() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f9921j.m41124k();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m12613g() {
        C10267b c10267b = this.f9921j;
        return c10267b != null && c10267b.m41084F();
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f9921j.m41128m();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f9921j.m41129n();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f9921j.m41130o();
    }

    public int getCheckedIconGravity() {
        return this.f9921j.m41131p();
    }

    public int getCheckedIconMargin() {
        return this.f9921j.m41132q();
    }

    public int getCheckedIconSize() {
        return this.f9921j.m41133r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f9921j.m41134s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f9921j.m41081C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f9921j.m41081C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f9921j.m41081C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f9921j.m41081C().top;
    }

    public float getProgress() {
        return this.f9921j.m41138w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f9921j.m41136u();
    }

    public ColorStateList getRippleColor() {
        return this.f9921j.m41139x();
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        return this.f9921j.m41140y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f9921j.m41141z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f9921j.m41079A();
    }

    public int getStrokeWidth() {
        return this.f9921j.m41080B();
    }

    /* JADX INFO: renamed from: h */
    public boolean m12614h() {
        return this.f9924m;
    }

    /* JADX INFO: renamed from: i */
    public void m12615i(int i10, int i11, int i12, int i13) {
        super.m1676d(i10, i11, i12, i13);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f9923l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9921j.m41115f0();
        C6503h.m27735f(this, this.f9921j.m41126l());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (m12613g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9917n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9918o);
        }
        if (m12614h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9919p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m12613g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f9921j.m41088J(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f9922k) {
            if (!this.f9921j.m41083E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f9921j.m41089K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f9921j.m41090L(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f9921j.m41119h0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f9921j.m41091M(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f9921j.m41092N(z10);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f9923l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f9921j.m41095Q(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f9921j.m41131p() != i10) {
            this.f9921j.m41096R(i10);
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f9921j.m41097S(i10);
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f9921j.m41097S(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f9921j.m41095Q(C6936a.m29095b(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f9921j.m41098T(i10);
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f9921j.m41098T(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f9921j.m41099U(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        C10267b c10267b = this.f9921j;
        if (c10267b != null) {
            c10267b.m41115f0();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f9924m != z10) {
            this.f9924m = z10;
            refreshDrawableState();
            m12612f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f9921j.m41123j0();
    }

    public void setOnCheckedChangeListener(InterfaceC2636a interfaceC2636a) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f9921j.m41123j0();
        this.f9921j.m41117g0();
    }

    public void setProgress(float f10) {
        this.f9921j.m41101W(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f9921j.m41100V(f10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f9921j.m41102X(colorStateList);
    }

    public void setRippleColorResource(int i10) {
        this.f9921j.m41102X(C6936a.m29094a(getContext(), i10));
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        setClipToOutline(c6506k.m27757u(getBoundsAsRectF()));
        this.f9921j.m41103Y(c6506k);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        this.f9921j.m41105a0(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f9921j.m41123j0();
        this.f9921j.m41117g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m12613g() && isEnabled()) {
            this.f9923l = !this.f9923l;
            refreshDrawableState();
            m12612f();
            this.f9921j.m41094P(this.f9923l, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f9920q;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f9923l = false;
        this.f9924m = false;
        this.f9922k = true;
        TypedArray typedArrayM6584i = C1200o.m6584i(getContext(), attributeSet, C6842k.f26555A3, i10, i11, new int[0]);
        C10267b c10267b = new C10267b(this, attributeSet, i10, i11);
        this.f9921j = c10267b;
        c10267b.m41090L(super.getCardBackgroundColor());
        c10267b.m41107b0(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c10267b.m41087I(typedArrayM6584i);
        typedArrayM6584i.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f9921j.m41090L(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f9921j.m41104Z(colorStateList);
        invalidate();
    }
}

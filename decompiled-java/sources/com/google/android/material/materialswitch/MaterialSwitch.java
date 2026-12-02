package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.C0339c;
import bd.C1200o;
import bd.C1203r;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p333od.C9636a;
import p371q.C10154b1;
import p374q2.C10220a;
import p557xc.C12832c;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: k0 */
    public static final int f10405k0 = C6841j.f26535k;

    /* JADX INFO: renamed from: l0 */
    public static final int[] f10406l0 = {C6833b.f26310e0};

    /* JADX INFO: renamed from: U */
    public Drawable f10407U;

    /* JADX INFO: renamed from: V */
    public Drawable f10408V;

    /* JADX INFO: renamed from: W */
    public int f10409W;

    /* JADX INFO: renamed from: a0 */
    public Drawable f10410a0;

    /* JADX INFO: renamed from: b0 */
    public Drawable f10411b0;

    /* JADX INFO: renamed from: c0 */
    public ColorStateList f10412c0;

    /* JADX INFO: renamed from: d0 */
    public ColorStateList f10413d0;

    /* JADX INFO: renamed from: e0 */
    @NonNull
    public PorterDuff.Mode f10414e0;

    /* JADX INFO: renamed from: f0 */
    public ColorStateList f10415f0;

    /* JADX INFO: renamed from: g0 */
    public ColorStateList f10416g0;

    /* JADX INFO: renamed from: h0 */
    @NonNull
    public PorterDuff.Mode f10417h0;

    /* JADX INFO: renamed from: i0 */
    public int[] f10418i0;

    /* JADX INFO: renamed from: j0 */
    public int[] f10419j0;

    public MaterialSwitch(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26278D);
    }

    /* JADX INFO: renamed from: t */
    public static void m13220t(Drawable drawable, ColorStateList colorStateList, @NonNull int[] iArr, @NonNull int[] iArr2, float f10) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        C10220a.m40951n(drawable, C0339c.m1915c(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f10));
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.f10407U;
    }

    public Drawable getThumbIconDrawable() {
        return this.f10408V;
    }

    public int getThumbIconSize() {
        return this.f10409W;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f10413d0;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f10414e0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.f10412c0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f10411b0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f10416g0;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f10417h0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.f10410a0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.f10415f0;
    }

    @Override // android.view.View
    public void invalidate() {
        m13223u();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.f10408V != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f10406l0);
        }
        this.f10418i0 = C12832c.m49121j(iArrOnCreateDrawableState);
        this.f10419j0 = C12832c.m49117f(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    /* JADX INFO: renamed from: r */
    public final void m13221r() {
        this.f10407U = C12832c.m49114c(this.f10407U, this.f10412c0, getThumbTintMode());
        this.f10408V = C12832c.m49114c(this.f10408V, this.f10413d0, this.f10414e0);
        m13223u();
        Drawable drawable = this.f10407U;
        Drawable drawable2 = this.f10408V;
        int i10 = this.f10409W;
        super.setThumbDrawable(C12832c.m49113b(drawable, drawable2, i10, i10));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: s */
    public final void m13222s() {
        this.f10410a0 = C12832c.m49114c(this.f10410a0, this.f10415f0, getTrackTintMode());
        this.f10411b0 = C12832c.m49114c(this.f10411b0, this.f10416g0, this.f10417h0);
        m13223u();
        Drawable layerDrawable = this.f10410a0;
        if (layerDrawable != null && this.f10411b0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.f10410a0, this.f10411b0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f10411b0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.f10407U = drawable;
        m13221r();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.f10408V = drawable;
        m13221r();
    }

    public void setThumbIconResource(int i10) {
        setThumbIconDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setThumbIconSize(int i10) {
        if (this.f10409W != i10) {
            this.f10409W = i10;
            m13221r();
        }
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f10413d0 = colorStateList;
        m13221r();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.f10414e0 = mode;
        m13221r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f10412c0 = colorStateList;
        m13221r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m13221r();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f10411b0 = drawable;
        m13222s();
    }

    public void setTrackDecorationResource(int i10) {
        setTrackDecorationDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f10416g0 = colorStateList;
        m13222s();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.f10417h0 = mode;
        m13222s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.f10410a0 = drawable;
        m13222s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f10415f0 = colorStateList;
        m13222s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m13222s();
    }

    /* JADX INFO: renamed from: u */
    public final void m13223u() {
        if (this.f10412c0 == null && this.f10413d0 == null && this.f10415f0 == null && this.f10416g0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f10412c0;
        if (colorStateList != null) {
            m13220t(this.f10407U, colorStateList, this.f10418i0, this.f10419j0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f10413d0;
        if (colorStateList2 != null) {
            m13220t(this.f10408V, colorStateList2, this.f10418i0, this.f10419j0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f10415f0;
        if (colorStateList3 != null) {
            m13220t(this.f10410a0, colorStateList3, this.f10418i0, this.f10419j0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f10416g0;
        if (colorStateList4 != null) {
            m13220t(this.f10411b0, colorStateList4, this.f10418i0, this.f10419j0, thumbPosition);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialSwitch(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10405k0;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f10409W = -1;
        Context context2 = getContext();
        this.f10407U = super.getThumbDrawable();
        this.f10412c0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.f10410a0 = super.getTrackDrawable();
        this.f10415f0 = super.getTrackTintList();
        super.setTrackTintList(null);
        C10154b1 c10154b1M6585j = C1200o.m6585j(context2, attributeSet, C6842k.f26865i4, i10, i11, new int[0]);
        this.f10408V = c10154b1M6585j.m40552g(C6842k.f26874j4);
        this.f10409W = c10154b1M6585j.m40551f(C6842k.f26883k4, -1);
        this.f10413d0 = c10154b1M6585j.m40548c(C6842k.f26892l4);
        int iM40556k = c10154b1M6585j.m40556k(C6842k.f26901m4, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f10414e0 = C1203r.m6602i(iM40556k, mode);
        this.f10411b0 = c10154b1M6585j.m40552g(C6842k.f26910n4);
        this.f10416g0 = c10154b1M6585j.m40548c(C6842k.f26919o4);
        this.f10417h0 = C1203r.m6602i(c10154b1M6585j.m40556k(C6842k.f26928p4, -1), mode);
        c10154b1M6585j.m40566x();
        setEnforceSwitchWidth(false);
        m13221r();
        m13222s();
    }
}

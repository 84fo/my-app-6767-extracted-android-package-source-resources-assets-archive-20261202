package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1200o;
import bd.C1203r;
import bd.InterfaceC1194i;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.chip.Chip;
import gd.C5873b;
import id.C6503h;
import id.C6506k;
import id.InterfaceC6509n;
import java.util.List;
import p129fd.AbstractC5158f;
import p129fd.C5156d;
import p217jc.C6833b;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p245kc.C7105h;
import p333od.C9636a;
import p371q.C10167g;
import p436s3.AbstractC10876a;
import p580y2.C13038p;
import sc.C10915b;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends C10167g implements C2651a.a, InterfaceC6509n, Checkable {

    /* JADX INFO: renamed from: w */
    public static final int f10004w = C6841j.f26543s;

    /* JADX INFO: renamed from: x */
    public static final Rect f10005x = new Rect();

    /* JADX INFO: renamed from: y */
    public static final int[] f10006y = {R.attr.state_selected};

    /* JADX INFO: renamed from: z */
    public static final int[] f10007z = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e */
    public C2651a f10008e;

    /* JADX INFO: renamed from: f */
    public InsetDrawable f10009f;

    /* JADX INFO: renamed from: g */
    public RippleDrawable f10010g;

    /* JADX INFO: renamed from: h */
    public View.OnClickListener f10011h;

    /* JADX INFO: renamed from: i */
    public CompoundButton.OnCheckedChangeListener f10012i;

    /* JADX INFO: renamed from: j */
    public boolean f10013j;

    /* JADX INFO: renamed from: k */
    public boolean f10014k;

    /* JADX INFO: renamed from: l */
    public boolean f10015l;

    /* JADX INFO: renamed from: m */
    public boolean f10016m;

    /* JADX INFO: renamed from: n */
    public boolean f10017n;

    /* JADX INFO: renamed from: o */
    public int f10018o;

    /* JADX INFO: renamed from: p */
    public int f10019p;

    /* JADX INFO: renamed from: q */
    public CharSequence f10020q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public final C2650c f10021r;

    /* JADX INFO: renamed from: s */
    public boolean f10022s;

    /* JADX INFO: renamed from: t */
    public final Rect f10023t;

    /* JADX INFO: renamed from: u */
    public final RectF f10024u;

    /* JADX INFO: renamed from: v */
    public final AbstractC5158f f10025v;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$a */
    public class C2648a extends AbstractC5158f {
        public C2648a() {
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: a */
        public void mo6573a(int i10) {
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: b */
        public void mo6574b(@NonNull Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.f10008e.m12841P2() ? Chip.this.f10008e.m12888k1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$b */
    public class C2649b extends ViewOutlineProvider {
        public C2649b() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, @NonNull Outline outline) {
            if (Chip.this.f10008e != null) {
                Chip.this.f10008e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$c */
    public class C2650c extends AbstractC10876a {
        public C2650c(Chip chip) {
            super(chip);
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: B */
        public int mo12783B(float f10, float f11) {
            return (Chip.this.m12770n() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: C */
        public void mo12784C(@NonNull List<Integer> list) {
            list.add(0);
            if (Chip.this.m12770n() && Chip.this.m12775s() && Chip.this.f10011h != null) {
                list.add(1);
            }
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: J */
        public boolean mo12785J(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.m12776t();
            }
            return false;
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: M */
        public void mo12786M(@NonNull C13038p c13038p) {
            c13038p.m49770j0(Chip.this.m12774r());
            c13038p.m49776m0(Chip.this.isClickable());
            c13038p.m49774l0(Chip.this.getAccessibilityClassName());
            c13038p.m49736K0(Chip.this.getText());
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: N */
        public void mo12787N(int i10, @NonNull C13038p c13038p) {
            CharSequence charSequence = BuildConfig.FLAVOR;
            if (i10 != 1) {
                c13038p.m49782p0(BuildConfig.FLAVOR);
                c13038p.m49764g0(Chip.f10005x);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c13038p.m49782p0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i11 = C6840i.f26508k;
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                c13038p.m49782p0(context.getString(i11, charSequence).trim());
            }
            c13038p.m49764g0(Chip.this.getCloseIconTouchBoundsInt());
            c13038p.m49754b(C13038p.a.f47758i);
            c13038p.m49785r0(Chip.this.isEnabled());
        }

        @Override // p436s3.AbstractC10876a
        /* JADX INFO: renamed from: O */
        public void mo12788O(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.f10016m = z10;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26309e);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m12754b(Chip chip, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f10012i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f10024u.setEmpty();
        if (m12770n() && this.f10011h != null) {
            this.f10008e.m12870b1(this.f10024u);
        }
        return this.f10024u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f10023t.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f10023t;
    }

    private C5156d getTextAppearance() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12890l1();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f10015l != z10) {
            this.f10015l = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f10014k != z10) {
            this.f10014k = z10;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m12762A() {
        C2651a c2651a;
        if (TextUtils.isEmpty(getText()) || (c2651a = this.f10008e) == null) {
            return;
        }
        int iM12830M0 = (int) (c2651a.m12830M0() + this.f10008e.m12892m1() + this.f10008e.m12911t0());
        int iM12845R0 = (int) (this.f10008e.m12845R0() + this.f10008e.m12895n1() + this.f10008e.m12900p0());
        if (this.f10009f != null) {
            Rect rect = new Rect();
            this.f10009f.getPadding(rect);
            iM12845R0 += rect.left;
            iM12830M0 += rect.right;
        }
        C0400o0.m2224B0(this, iM12845R0, getPaddingTop(), iM12830M0, getPaddingBottom());
    }

    /* JADX INFO: renamed from: B */
    public final void m12763B() {
        TextPaint paint = getPaint();
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            paint.drawableState = c2651a.getState();
        }
        C5156d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m24076n(getContext(), paint, this.f10025v);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m12764C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    @Override // com.google.android.material.chip.C2651a.a
    /* JADX INFO: renamed from: a */
    public void mo12765a() {
        m12768l(this.f10019p);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        if (this.f10022s) {
            return this.f10021r.m42922v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f10022s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f10021r.m42923w(keyEvent) || this.f10021r.m42900A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // p371q.C10167g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C2651a c2651a = this.f10008e;
        if ((c2651a == null || !c2651a.m12909s1()) ? false : this.f10008e.m12899o2(m12767k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f10020q)) {
            return this.f10020q;
        }
        if (!m12774r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof C10915b) && ((C10915b) parent).m43079f()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f10009f;
        return insetDrawable == null ? this.f10008e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12818I0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12821J0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12824K0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return Math.max(0.0f, c2651a.m12827L0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f10008e;
    }

    public float getChipEndPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12830M0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12833N0();
        }
        return null;
    }

    public float getChipIconSize() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12836O0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12839P0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12842Q0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12845R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12848S0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12851T0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12854U0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12857V0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12860W0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12862X0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12864Y0();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12868a1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12876e1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@NonNull Rect rect) {
        if (this.f10022s && (this.f10021r.m42900A() == 1 || this.f10021r.m42924x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C7105h getHideMotionSpec() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12878f1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12880g1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12882h1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12884i1();
        }
        return null;
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        return this.f10008e.m27673E();
    }

    public C7105h getShowMotionSpec() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12886j1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12892m1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            return c2651a.m12895n1();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: j */
    public final void m12766j(@NonNull C2651a c2651a) {
        c2651a.m12910s2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @NonNull
    /* JADX INFO: renamed from: k */
    public final int[] m12767k() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.f10016m) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.f10015l) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.f10014k) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.f10016m) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.f10015l) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.f10014k) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public boolean m12768l(int i10) {
        this.f10019p = i10;
        if (!m12778v()) {
            if (this.f10009f != null) {
                m12777u();
            } else {
                m12781y();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.f10008e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.f10008e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f10009f != null) {
                m12777u();
            } else {
                m12781y();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f10009f != null) {
            Rect rect = new Rect();
            this.f10009f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                m12781y();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        m12773q(i11, i12, i11, i12);
        m12781y();
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m12769m() {
        if (getBackgroundDrawable() == this.f10009f && this.f10008e.getCallback() == null) {
            this.f10008e.setCallback(this.f10009f);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m12770n() {
        C2651a c2651a = this.f10008e;
        return (c2651a == null || c2651a.m12854U0() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public final void m12771o(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayM6584i = C1200o.m6584i(context, attributeSet, C6842k.f26915o0, i10, f10004w, new int[0]);
        this.f10017n = typedArrayM6584i.getBoolean(C6842k.f26732U0, false);
        this.f10019p = (int) Math.ceil(typedArrayM6584i.getDimension(C6842k.f26624I0, (float) Math.ceil(C1203r.m6597d(getContext(), 48))));
        typedArrayM6584i.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27735f(this, this.f10008e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f10006y);
        }
        if (m12774r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f10007z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f10022s) {
            this.f10021r.m42904I(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m12774r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof C10915b) {
            C10915b c10915b = (C10915b) getParent();
            C13038p.m49708O0(accessibilityNodeInfo).m49780o0(C13038p.g.m49821b(c10915b.m6546b(this), 1, c10915b.mo6547c() ? c10915b.m43077d(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f10018o != i10) {
            this.f10018o = i10;
            m12762A();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f10014k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f10014k) {
                    m12776t();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m12772p() {
        setOutlineProvider(new C2649b());
    }

    /* JADX INFO: renamed from: q */
    public final void m12773q(int i10, int i11, int i12, int i13) {
        this.f10009f = new InsetDrawable((Drawable) this.f10008e, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: r */
    public boolean m12774r() {
        C2651a c2651a = this.f10008e;
        return c2651a != null && c2651a.m12906r1();
    }

    /* JADX INFO: renamed from: s */
    public boolean m12775s() {
        C2651a c2651a = this.f10008e;
        return c2651a != null && c2651a.m12912t1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f10020q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f10010g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // p371q.C10167g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f10010g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // p371q.C10167g, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12795A1(z10);
        }
    }

    public void setCheckableResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12798B1(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        C2651a c2651a = this.f10008e;
        if (c2651a == null) {
            this.f10013j = z10;
        } else if (c2651a.m12906r1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12801C1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12804D1(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12807E1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12810F1(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12813G1(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12819I1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12822J1(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12825K1(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12828L1(i10);
        }
    }

    public void setChipDrawable(@NonNull C2651a c2651a) {
        C2651a c2651a2 = this.f10008e;
        if (c2651a2 != c2651a) {
            m12779w(c2651a2);
            this.f10008e = c2651a;
            c2651a.m12805D2(false);
            m12766j(this.f10008e);
            m12768l(this.f10019p);
        }
    }

    public void setChipEndPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12831M1(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12834N1(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12837O1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12840P1(i10);
        }
    }

    public void setChipIconSize(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12843Q1(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12846R1(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12849S1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12852T1(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12855U1(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12861W1(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12863X1(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12865Y1(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12867Z1(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12869a2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12871b2(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12873c2(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12875d2(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12879f2(drawable);
        }
        m12780x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12881g2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12883h2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12885i2(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12887j2(i10);
        }
        m12780x();
    }

    public void setCloseIconSize(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12889k2(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12891l2(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12893m2(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12896n2(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12902p2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12904q2(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // p371q.C10167g, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p371q.C10167g, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m27693Z(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f10008e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12913t2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f10017n = z10;
        m12768l(this.f10019p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(C7105h c7105h) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12915u2(c7105h);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12917v2(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12919w2(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12922x2(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12924y2(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12927z2(i10);
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC1194i<Chip> interfaceC1194i) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f10008e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12796A2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f10012i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f10011h = onClickListener;
        m12780x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12799B2(colorStateList);
        }
        if (this.f10008e.m12901p1()) {
            return;
        }
        m12782z();
    }

    public void setRippleColorResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12802C2(i10);
            if (this.f10008e.m12901p1()) {
                return;
            }
            m12782z();
        }
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        this.f10008e.setShapeAppearanceModel(c6506k);
    }

    public void setShowMotionSpec(C7105h c7105h) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12808E2(c7105h);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12811F2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C2651a c2651a = this.f10008e;
        if (c2651a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        super.setText(c2651a.m12841P2() ? null : charSequence, bufferType);
        C2651a c2651a2 = this.f10008e;
        if (c2651a2 != null) {
            c2651a2.m12814G2(charSequence);
        }
    }

    public void setTextAppearance(C5156d c5156d) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12817H2(c5156d);
        }
        m12763B();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12823J2(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12826K2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12829L2(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        m12763B();
    }

    public void setTextStartPadding(float f10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12832M2(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12835N2(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m12776t() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f10011h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f10022s) {
            this.f10021r.m42912U(1, 1);
        }
        return z10;
    }

    /* JADX INFO: renamed from: u */
    public final void m12777u() {
        if (this.f10009f != null) {
            this.f10009f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m12781y();
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m12778v() {
        return this.f10017n;
    }

    /* JADX INFO: renamed from: w */
    public final void m12779w(C2651a c2651a) {
        if (c2651a != null) {
            c2651a.m12910s2(null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12780x() {
        if (m12770n() && m12775s() && this.f10011h != null) {
            C0400o0.m2283m0(this, this.f10021r);
            this.f10022s = true;
        } else {
            C0400o0.m2283m0(this, null);
            this.f10022s = false;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m12781y() {
        if (C5873b.f22947a) {
            m12782z();
            return;
        }
        this.f10008e.m12838O2(true);
        C0400o0.m2291q0(this, getBackgroundDrawable());
        m12762A();
        m12769m();
    }

    /* JADX INFO: renamed from: z */
    public final void m12782z() {
        this.f10010g = new RippleDrawable(C5873b.m26069a(this.f10008e.m12884i1()), getBackgroundDrawable(), null);
        this.f10008e.m12838O2(false);
        C0400o0.m2291q0(this, this.f10010g);
        m12762A();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10004w;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f10023t = new Rect();
        this.f10024u = new RectF();
        this.f10025v = new C2648a();
        Context context2 = getContext();
        m12764C(attributeSet);
        C2651a c2651aM12793y0 = C2651a.m12793y0(context2, attributeSet, i10, i11);
        m12771o(context2, attributeSet, i10);
        setChipDrawable(c2651aM12793y0);
        c2651aM12793y0.m27693Z(C0400o0.m2298u(this));
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26915o0, i10, i11, new int[0]);
        boolean zHasValue = typedArrayM6584i.hasValue(C6842k.f26777Z0);
        typedArrayM6584i.recycle();
        this.f10021r = new C2650c(this);
        m12780x();
        if (!zHasValue) {
            m12772p();
        }
        setChecked(this.f10013j);
        setText(c2651aM12793y0.m12888k1());
        setEllipsize(c2651aM12793y0.m12876e1());
        m12763B();
        if (!this.f10008e.m12841P2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m12762A();
        if (m12778v()) {
            setMinHeight(this.f10019p);
        }
        this.f10018o = C0400o0.m2308z(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: sc.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.m12754b(this.f40424a, compoundButton, z10);
            }
        });
    }

    public void setCloseIconVisible(boolean z10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12907r2(z10);
        }
        m12780x();
    }

    public void setCheckedIconVisible(boolean z10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12816H1(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12858V1(z10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12820I2(i10);
        }
        m12763B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        C2651a c2651a = this.f10008e;
        if (c2651a != null) {
            c2651a.m12820I2(i10);
        }
        m12763B();
    }
}

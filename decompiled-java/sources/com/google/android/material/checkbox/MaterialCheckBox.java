package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import bd.C1200o;
import bd.C1203r;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p065d3.C3547d;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6836e;
import p217jc.C6837f;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p333od.C9636a;
import p371q.C10154b1;
import p371q.C10167g;
import p374q2.C10220a;
import p377q5.AbstractC10229b;
import p377q5.C10230c;
import p557xc.C12832c;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialCheckBox extends C10167g {

    /* JADX INFO: renamed from: A */
    public static final int[] f9977A;

    /* JADX INFO: renamed from: B */
    public static final int[][] f9978B;

    /* JADX INFO: renamed from: C */
    @SuppressLint({"DiscouragedApi"})
    public static final int f9979C;

    /* JADX INFO: renamed from: y */
    public static final int f9980y = C6841j.f26545u;

    /* JADX INFO: renamed from: z */
    public static final int[] f9981z = {C6833b.f26304b0};

    /* JADX INFO: renamed from: e */
    @NonNull
    public final LinkedHashSet<InterfaceC2646c> f9982e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final LinkedHashSet<InterfaceC2645b> f9983f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f9984g;

    /* JADX INFO: renamed from: h */
    public boolean f9985h;

    /* JADX INFO: renamed from: i */
    public boolean f9986i;

    /* JADX INFO: renamed from: j */
    public boolean f9987j;

    /* JADX INFO: renamed from: k */
    public CharSequence f9988k;

    /* JADX INFO: renamed from: l */
    public Drawable f9989l;

    /* JADX INFO: renamed from: m */
    public Drawable f9990m;

    /* JADX INFO: renamed from: n */
    public boolean f9991n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f9992o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f9993p;

    /* JADX INFO: renamed from: q */
    @NonNull
    public PorterDuff.Mode f9994q;

    /* JADX INFO: renamed from: r */
    public int f9995r;

    /* JADX INFO: renamed from: s */
    public int[] f9996s;

    /* JADX INFO: renamed from: t */
    public boolean f9997t;

    /* JADX INFO: renamed from: u */
    public CharSequence f9998u;

    /* JADX INFO: renamed from: v */
    public CompoundButton.OnCheckedChangeListener f9999v;

    /* JADX INFO: renamed from: w */
    public final C10230c f10000w;

    /* JADX INFO: renamed from: x */
    public final AbstractC10229b f10001x;

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$a */
    public class C2644a extends AbstractC10229b {
        public C2644a() {
        }

        @Override // p377q5.AbstractC10229b
        /* JADX INFO: renamed from: b */
        public void mo12747b(Drawable drawable) {
            super.mo12747b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f9992o;
            if (colorStateList != null) {
                C10220a.m40952o(drawable, colorStateList);
            }
        }

        @Override // p377q5.AbstractC10229b
        /* JADX INFO: renamed from: c */
        public void mo12748c(Drawable drawable) {
            super.mo12748c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f9992o;
            if (colorStateList != null) {
                C10220a.m40951n(drawable, colorStateList.getColorForState(materialCheckBox.f9996s, MaterialCheckBox.this.f9992o.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$b */
    public interface InterfaceC2645b {
        /* JADX INFO: renamed from: a */
        void mo12749a(@NonNull MaterialCheckBox materialCheckBox, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$c */
    public interface InterfaceC2646c {
        /* JADX INFO: renamed from: a */
        void m12750a(@NonNull MaterialCheckBox materialCheckBox, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$d */
    public static class C2647d extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<C2647d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f10003a;

        /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$d$a */
        public class a implements Parcelable.Creator<C2647d> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2647d createFromParcel(Parcel parcel) {
                return new C2647d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2647d[] newArray(int i10) {
                return new C2647d[i10];
            }
        }

        public /* synthetic */ C2647d(Parcel parcel, C2644a c2644a) {
            this(parcel);
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public final String m12751a() {
            int i10 = this.f10003a;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        @NonNull
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m12751a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f10003a));
        }

        public C2647d(Parcelable parcelable) {
            super(parcelable);
        }

        public C2647d(Parcel parcel) {
            super(parcel);
            this.f10003a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = C6833b.f26302a0;
        f9977A = new int[]{i10};
        f9978B = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f9979C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26307d);
    }

    @NonNull
    private String getButtonStateDescription() {
        int i10 = this.f9995r;
        if (i10 == 1) {
            return getResources().getString(C6840i.f26505h);
        }
        return i10 == 0 ? getResources().getString(C6840i.f26507j) : getResources().getString(C6840i.f26506i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f9984g == null) {
            int[][] iArr = f9978B;
            int[] iArr2 = new int[iArr.length];
            int iM46588d = C12025a.m46588d(this, C6833b.f26313g);
            int iM46588d2 = C12025a.m46588d(this, C6833b.f26317i);
            int iM46588d3 = C12025a.m46588d(this, C6833b.f26324o);
            int iM46588d4 = C12025a.m46588d(this, C6833b.f26319j);
            iArr2[0] = C12025a.m46594j(iM46588d3, iM46588d2, 1.0f);
            iArr2[1] = C12025a.m46594j(iM46588d3, iM46588d, 1.0f);
            iArr2[2] = C12025a.m46594j(iM46588d3, iM46588d4, 0.54f);
            iArr2[3] = C12025a.m46594j(iM46588d3, iM46588d4, 0.38f);
            iArr2[4] = C12025a.m46594j(iM46588d3, iM46588d4, 0.38f);
            this.f9984g = new ColorStateList(iArr, iArr2);
        }
        return this.f9984g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f9992o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: c */
    public void m12739c(@NonNull InterfaceC2645b interfaceC2645b) {
        this.f9983f.add(interfaceC2645b);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12740d(C10154b1 c10154b1) {
        return c10154b1.m40559n(C6842k.f26663M3, 0) == f9979C && c10154b1.m40559n(C6842k.f26672N3, 0) == 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m12741e() {
        return this.f9987j;
    }

    /* JADX INFO: renamed from: f */
    public final void m12742f() {
        this.f9989l = C12832c.m49115d(this.f9989l, this.f9992o, C3547d.m18802c(this));
        this.f9990m = C12832c.m49115d(this.f9990m, this.f9993p, this.f9994q);
        m12744h();
        m12745i();
        super.setButtonDrawable(C12832c.m49112a(this.f9989l, this.f9990m));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: g */
    public final void m12743g() {
        if (Build.VERSION.SDK_INT < 30 || this.f9998u != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f9989l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f9990m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f9993p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f9994q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f9992o;
    }

    public int getCheckedState() {
        return this.f9995r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f9988k;
    }

    /* JADX INFO: renamed from: h */
    public final void m12744h() {
        C10230c c10230c;
        if (this.f9991n) {
            C10230c c10230c2 = this.f10000w;
            if (c10230c2 != null) {
                c10230c2.m40987f(this.f10001x);
                this.f10000w.m40984b(this.f10001x);
            }
            Drawable drawable = this.f9989l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (c10230c = this.f10000w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(C6837f.f26447b, C6837f.f26445W, c10230c, false);
            ((AnimatedStateListDrawable) this.f9989l).addTransition(C6837f.f26455j, C6837f.f26445W, this.f10000w, false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12745i() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f9989l;
        if (drawable != null && (colorStateList2 = this.f9992o) != null) {
            C10220a.m40952o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f9990m;
        if (drawable2 == null || (colorStateList = this.f9993p) == null) {
            return;
        }
        C10220a.m40952o(drawable2, colorStateList);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f9995r == 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m12746j() {
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f9985h && this.f9992o == null && this.f9993p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9981z);
        }
        if (m12741e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9977A);
        }
        this.f9996s = C12832c.m49117f(iArrOnCreateDrawableState);
        m12746j();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableM18800a;
        if (!this.f9986i || !TextUtils.isEmpty(getText()) || (drawableM18800a = C3547d.m18800a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM18800a.getIntrinsicWidth()) / 2) * (C1203r.m6601h(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM18800a.getBounds();
            C10220a.m40949l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m12741e()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f9988k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2647d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2647d c2647d = (C2647d) parcelable;
        super.onRestoreInstanceState(c2647d.getSuperState());
        setCheckedState(c2647d.f10003a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C2647d c2647d = new C2647d(super.onSaveInstanceState());
        c2647d.f10003a = getCheckedState();
        return c2647d;
    }

    @Override // p371q.C10167g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f9990m = drawable;
        m12742f();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f9993p == colorStateList) {
            return;
        }
        this.f9993p = colorStateList;
        m12742f();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f9994q == mode) {
            return;
        }
        this.f9994q = mode;
        m12742f();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f9992o == colorStateList) {
            return;
        }
        this.f9992o = colorStateList;
        m12742f();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m12742f();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f9986i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f9995r != i10) {
            this.f9995r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            m12743g();
            if (this.f9997t) {
                return;
            }
            this.f9997t = true;
            LinkedHashSet<InterfaceC2645b> linkedHashSet = this.f9983f;
            if (linkedHashSet != null) {
                Iterator<InterfaceC2645b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().mo12749a(this, this.f9995r);
                }
            }
            if (this.f9995r != 2 && (onCheckedChangeListener = this.f9999v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f9997t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        m12746j();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f9988k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f9987j == z10) {
            return;
        }
        this.f9987j = z10;
        refreshDrawableState();
        Iterator<InterfaceC2646c> it = this.f9982e.iterator();
        while (it.hasNext()) {
            it.next().m12750a(this, this.f9987j);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f9999v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f9998u = charSequence;
        if (charSequence == null) {
            m12743g();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f9985h = z10;
        if (z10) {
            C3547d.m18803d(this, getMaterialThemeColorsTintList());
        } else {
            C3547d.m18803d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f9980y;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f9982e = new LinkedHashSet<>();
        this.f9983f = new LinkedHashSet<>();
        this.f10000w = C10230c.m40981a(getContext(), C6836e.f26417h);
        this.f10001x = new C2644a();
        Context context2 = getContext();
        this.f9989l = C3547d.m18800a(this);
        this.f9992o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C10154b1 c10154b1M6585j = C1200o.m6585j(context2, attributeSet, C6842k.f26654L3, i10, i11, new int[0]);
        this.f9990m = c10154b1M6585j.m40552g(C6842k.f26681O3);
        if (this.f9989l != null && C1200o.m6582g(context2) && m12740d(c10154b1M6585j)) {
            super.setButtonDrawable((Drawable) null);
            this.f9989l = C6936a.m29095b(context2, C6836e.f26416g);
            this.f9991n = true;
            if (this.f9990m == null) {
                this.f9990m = C6936a.m29095b(context2, C6836e.f26418i);
            }
        }
        this.f9993p = C5155c.m24056b(context2, c10154b1M6585j, C6842k.f26690P3);
        this.f9994q = C1203r.m6602i(c10154b1M6585j.m40556k(C6842k.f26699Q3, -1), PorterDuff.Mode.SRC_IN);
        this.f9985h = c10154b1M6585j.m40546a(C6842k.f26744V3, false);
        this.f9986i = c10154b1M6585j.m40546a(C6842k.f26708R3, true);
        this.f9987j = c10154b1M6585j.m40546a(C6842k.f26735U3, false);
        this.f9988k = c10154b1M6585j.m40561p(C6842k.f26726T3);
        if (c10154b1M6585j.m40564s(C6842k.f26717S3)) {
            setCheckedState(c10154b1M6585j.m40556k(C6842k.f26717S3, 0));
        }
        c10154b1M6585j.m40566x();
        m12742f();
    }

    @Override // p371q.C10167g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f9989l = drawable;
        this.f9991n = false;
        m12742f();
    }
}

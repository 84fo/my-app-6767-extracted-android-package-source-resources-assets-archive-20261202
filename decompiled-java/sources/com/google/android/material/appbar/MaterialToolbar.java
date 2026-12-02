package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0400o0;
import bd.C1200o;
import bd.C1201p;
import id.C6502g;
import id.C6503h;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p374q2.C10220a;
import p557xc.C12832c;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: b0 */
    public static final int f9690b0 = C6841j.f26524D;

    /* JADX INFO: renamed from: c0 */
    public static final ImageView.ScaleType[] f9691c0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: T */
    public Integer f9692T;

    /* JADX INFO: renamed from: U */
    public boolean f9693U;

    /* JADX INFO: renamed from: V */
    public boolean f9694V;

    /* JADX INFO: renamed from: W */
    public ImageView.ScaleType f9695W;

    /* JADX INFO: renamed from: a0 */
    public Boolean f9696a0;

    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26318i0);
    }

    /* JADX INFO: renamed from: T */
    public final Pair<Integer, Integer> m12357T(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: U */
    public final void m12358U(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : C12832c.m49118g(background);
        if (colorStateListValueOf != null) {
            C6502g c6502g = new C6502g();
            c6502g.m27694a0(colorStateListValueOf);
            c6502g.m27685Q(context);
            c6502g.m27693Z(C0400o0.m2298u(this));
            C0400o0.m2291q0(this, c6502g);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m12359V(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    /* JADX INFO: renamed from: W */
    public final void m12360W() {
        if (this.f9693U || this.f9694V) {
            TextView textViewM6592g = C1201p.m6592g(this);
            TextView textViewM6590e = C1201p.m6590e(this);
            if (textViewM6592g == null && textViewM6590e == null) {
                return;
            }
            Pair<Integer, Integer> pairM12357T = m12357T(textViewM6592g, textViewM6590e);
            if (this.f9693U && textViewM6592g != null) {
                m12359V(textViewM6592g, pairM12357T);
            }
            if (!this.f9694V || textViewM6590e == null) {
                return;
            }
            m12359V(textViewM6590e, pairM12357T);
        }
    }

    /* JADX INFO: renamed from: X */
    public final Drawable m12361X(Drawable drawable) {
        if (drawable == null || this.f9692T == null) {
            return drawable;
        }
        Drawable drawableM40955r = C10220a.m40955r(drawable.mutate());
        C10220a.m40951n(drawableM40955r, this.f9692T.intValue());
        return drawableM40955r;
    }

    /* JADX INFO: renamed from: Y */
    public final void m12362Y() {
        ImageView imageViewM6588c = C1201p.m6588c(this);
        if (imageViewM6588c != null) {
            Boolean bool = this.f9696a0;
            if (bool != null) {
                imageViewM6588c.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f9695W;
            if (scaleType != null) {
                imageViewM6588c.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f9695W;
    }

    public Integer getNavigationIconTint() {
        return this.f9692T;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27734e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m12360W();
        m12362Y();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C6503h.m27733d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f9696a0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f9696a0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f9695W != scaleType) {
            this.f9695W = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m12361X(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f9692T = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f9694V != z10) {
            this.f9694V = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f9693U != z10) {
            this.f9693U = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: x */
    public void mo1180x(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof C0227e;
        if (z10) {
            ((C0227e) menu).m902e0();
        }
        super.mo1180x(i10);
        if (z10) {
            ((C0227e) menu).m900d0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f9690b0;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f27018z4, i10, i11, new int[0]);
        if (typedArrayM6584i.hasValue(C6842k.f26574C4)) {
            setNavigationIconTint(typedArrayM6584i.getColor(C6842k.f26574C4, -1));
        }
        this.f9693U = typedArrayM6584i.getBoolean(C6842k.f26592E4, false);
        this.f9694V = typedArrayM6584i.getBoolean(C6842k.f26583D4, false);
        int i12 = typedArrayM6584i.getInt(C6842k.f26565B4, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f9691c0;
            if (i12 < scaleTypeArr.length) {
                this.f9695W = scaleTypeArr[i12];
            }
        }
        if (typedArrayM6584i.hasValue(C6842k.f26556A4)) {
            this.f9696a0 = Boolean.valueOf(typedArrayM6584i.getBoolean(C6842k.f26556A4, false));
        }
        typedArrayM6584i.recycle();
        m12358U(context2);
    }
}

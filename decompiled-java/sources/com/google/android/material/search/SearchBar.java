package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import bd.C1201p;
import com.google.android.material.appbar.AppBarLayout;
import id.C6502g;
import id.C6503h;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6836e;
import p217jc.C6841j;
import p374q2.C10220a;
import p407r3.AbstractC10584a;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: i0 */
    public static final int f10444i0 = C6841j.f26536l;

    /* JADX INFO: renamed from: T */
    public final TextView f10445T;

    /* JADX INFO: renamed from: U */
    public final boolean f10446U;

    /* JADX INFO: renamed from: V */
    public final boolean f10447V;

    /* JADX INFO: renamed from: W */
    public final Drawable f10448W;

    /* JADX INFO: renamed from: a0 */
    public final boolean f10449a0;

    /* JADX INFO: renamed from: b0 */
    public final boolean f10450b0;

    /* JADX INFO: renamed from: c0 */
    public View f10451c0;

    /* JADX INFO: renamed from: d0 */
    public Integer f10452d0;

    /* JADX INFO: renamed from: e0 */
    public Drawable f10453e0;

    /* JADX INFO: renamed from: f0 */
    public int f10454f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f10455g0;

    /* JADX INFO: renamed from: h0 */
    public C6502g f10456h0;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a */
    public static class C2690a extends AbstractC10584a {
        public static final Parcelable.Creator<C2690a> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public String f10458c;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a */
        public class a implements Parcelable.ClassLoaderCreator<C2690a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2690a createFromParcel(Parcel parcel) {
                return new C2690a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2690a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C2690a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2690a[] newArray(int i10) {
                return new C2690a[i10];
            }
        }

        public C2690a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f10458c);
        }

        public C2690a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10458c = parcel.readString();
        }

        public C2690a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: W */
    private Drawable m13243W(Drawable drawable) {
        int iM46588d;
        if (!this.f10449a0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f10452d0;
        if (num != null) {
            iM46588d = num.intValue();
        } else {
            iM46588d = C12025a.m46588d(this, drawable == this.f10448W ? C6833b.f26320k : C6833b.f26319j);
        }
        Drawable drawableM40955r = C10220a.m40955r(drawable.mutate());
        C10220a.m40951n(drawableM40955r, iM46588d);
        return drawableM40955r;
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonM6589d = C1201p.m6589d(this);
        if (imageButtonM6589d == null) {
            return;
        }
        imageButtonM6589d.setClickable(!z10);
        imageButtonM6589d.setFocusable(!z10);
        Drawable background = imageButtonM6589d.getBackground();
        if (background != null) {
            this.f10453e0 = background;
        }
        imageButtonM6589d.setBackgroundDrawable(z10 ? null : this.f10453e0);
        m13249Z();
    }

    /* JADX INFO: renamed from: T */
    public final int m13244T(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    /* JADX INFO: renamed from: U */
    public final void m13245U() {
        View view = this.f10451c0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f10451c0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m13246V(this.f10451c0, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    /* JADX INFO: renamed from: V */
    public final void m13246V(View view, int i10, int i11, int i12, int i13) {
        if (C0400o0.m2308z(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m13247X(int i10, int i11) {
        View view = this.f10451c0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m13248Y() {
        if (this.f10447V && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C6835d.f26402s);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m13244T(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m13244T(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m13244T(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m13244T(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m13249Z() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonM6589d = C1201p.m6589d(this);
        if (imageButtonM6589d == null || !imageButtonM6589d.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonM6589d.getLeft() : imageButtonM6589d.getRight();
        }
        ActionMenuView actionMenuViewM6586a = C1201p.m6586a(this);
        if (actionMenuViewM6586a != null) {
            right = z10 ? actionMenuViewM6586a.getRight() : getWidth() - actionMenuViewM6586a.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13250a0() {
        if (getLayoutParams() instanceof AppBarLayout.C2601d) {
            AppBarLayout.C2601d c2601d = (AppBarLayout.C2601d) getLayoutParams();
            if (this.f10455g0) {
                if (c2601d.m12352c() == 0) {
                    c2601d.m12356g(53);
                }
            } else if (c2601d.m12352c() == 53) {
                c2601d.m12356g(0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f10446U && this.f10451c0 == null && !(view instanceof ActionMenuView)) {
            this.f10451c0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f10451c0;
    }

    public float getCompatElevation() {
        C6502g c6502g = this.f10456h0;
        return c6502g != null ? c6502g.m27723w() : C0400o0.m2298u(this);
    }

    public float getCornerSize() {
        return this.f10456h0.m27678J();
    }

    public int getDefaultMarginVerticalResource() {
        return C6835d.f26403t;
    }

    public int getDefaultNavigationIconResource() {
        return C6836e.f26412c;
    }

    public CharSequence getHint() {
        return this.f10445T.getHint();
    }

    public int getMenuResId() {
        return this.f10454f0;
    }

    public int getStrokeColor() {
        return this.f10456h0.m27674F().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f10456h0.m27676H();
    }

    @NonNull
    public CharSequence getText() {
        return this.f10445T.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f10445T;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27735f(this, this.f10456h0);
        m13248Y();
        m13250a0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m13245U();
        m13249Z();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m13247X(i10, i11);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2690a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2690a c2690a = (C2690a) parcelable;
        super.onRestoreInstanceState(c2690a.m41866a());
        setText(c2690a.f10458c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        C2690a c2690a = new C2690a(super.onSaveInstanceState());
        CharSequence text = getText();
        c2690a.f10458c = text == null ? null : text.toString();
        return c2690a;
    }

    public void setCenterView(View view) {
        View view2 = this.f10451c0;
        if (view2 != null) {
            removeView(view2);
            this.f10451c0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f10455g0 = z10;
        m13250a0();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C6502g c6502g = this.f10456h0;
        if (c6502g != null) {
            c6502g.m27693Z(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f10445T.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m13243W(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f10450b0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        throw null;
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f10456h0.m27706i0(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            this.f10456h0.m27708j0(f10);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.f10445T.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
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
        this.f10454f0 = i10;
        if (z10) {
            ((C0227e) menu).m900d0();
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: h */
        public boolean f10457h;

        public ScrollingViewBehavior() {
            this.f10457h = false;
        }

        @Override // lc.AbstractC7533b
        /* JADX INFO: renamed from: T */
        public boolean mo13251T() {
            return true;
        }

        /* JADX INFO: renamed from: Y */
        public final void m13252Y(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: l */
        public boolean mo1854l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            boolean zMo1854l = super.mo1854l(coordinatorLayout, view, view2);
            if (!this.f10457h && (view2 instanceof AppBarLayout)) {
                this.f10457h = true;
                m13252Y((AppBarLayout) view2);
            }
            return zMo1854l;
        }

        public ScrollingViewBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10457h = false;
        }
    }

    public void setHint(int i10) {
        this.f10445T.setHint(i10);
    }

    public void setText(int i10) {
        this.f10445T.setText(i10);
    }
}

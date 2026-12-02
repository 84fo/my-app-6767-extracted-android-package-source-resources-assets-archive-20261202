package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.InterfaceC0232j;
import androidx.appcompat.widget.C0288b;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import bd.C1192g;
import com.google.mlkit.vision.barcode.common.Barcode;
import p065d3.C3552i;
import p183i.C6366a;
import p217jc.C6835d;
import p217jc.C6836e;
import p217jc.C6837f;
import p217jc.C6839h;
import p299n2.C8591h;
import p371q.C10166f1;
import p374q2.C10220a;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends C1192g implements InterfaceC0232j.a {

    /* JADX INFO: renamed from: G */
    public static final int[] f10391G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public FrameLayout f10392A;

    /* JADX INFO: renamed from: B */
    public C0229g f10393B;

    /* JADX INFO: renamed from: C */
    public ColorStateList f10394C;

    /* JADX INFO: renamed from: D */
    public boolean f10395D;

    /* JADX INFO: renamed from: E */
    public Drawable f10396E;

    /* JADX INFO: renamed from: F */
    public final C0359a f10397F;

    /* JADX INFO: renamed from: v */
    public int f10398v;

    /* JADX INFO: renamed from: w */
    public boolean f10399w;

    /* JADX INFO: renamed from: x */
    public boolean f10400x;

    /* JADX INFO: renamed from: y */
    public boolean f10401y;

    /* JADX INFO: renamed from: z */
    public final CheckedTextView f10402z;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    public class C2688a extends C0359a {
        public C2688a() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49770j0(NavigationMenuItemView.this.f10400x);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f10392A == null) {
                this.f10392A = (FrameLayout) ((ViewStub) findViewById(C6837f.f26452g)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f10392A.removeAllViews();
            this.f10392A.addView(view);
        }
    }

    /* JADX INFO: renamed from: A */
    public final StateListDrawable m13217A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C6366a.f24284x, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f10391G, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m13218B() {
        return this.f10393B.getTitle() == null && this.f10393B.getIcon() == null && this.f10393B.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: c */
    public void mo804c(@NonNull C0229g c0229g, int i10) {
        this.f10393B = c0229g;
        if (c0229g.getItemId() > 0) {
            setId(c0229g.getItemId());
        }
        setVisibility(c0229g.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C0400o0.m2291q0(this, m13217A());
        }
        setCheckable(c0229g.isCheckable());
        setChecked(c0229g.isChecked());
        setEnabled(c0229g.isEnabled());
        setTitle(c0229g.getTitle());
        setIcon(c0229g.getIcon());
        setActionView(c0229g.getActionView());
        setContentDescription(c0229g.getContentDescription());
        C10166f1.m40650a(this, c0229g.getTooltipText());
        m13219z();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: d */
    public boolean mo805d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    public C0229g getItemData() {
        return this.f10393B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C0229g c0229g = this.f10393B;
        if (c0229g != null && c0229g.isCheckable() && this.f10393B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f10391G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f10400x != z10) {
            this.f10400x = z10;
            this.f10397F.mo2046l(this.f10402z, Barcode.FORMAT_PDF417);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f10402z.setChecked(z10);
        CheckedTextView checkedTextView = this.f10402z;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f10401y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f10395D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C10220a.m40955r(drawable).mutate();
                C10220a.m40952o(drawable, this.f10394C);
            }
            int i10 = this.f10398v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f10399w) {
            if (this.f10396E == null) {
                Drawable drawableM35376e = C8591h.m35376e(getResources(), C6836e.f26422m, getContext().getTheme());
                this.f10396E = drawableM35376e;
                if (drawableM35376e != null) {
                    int i11 = this.f10398v;
                    drawableM35376e.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f10396E;
        }
        C3552i.m18843m(this.f10402z, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f10402z.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f10398v = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f10394C = colorStateList;
        this.f10395D = colorStateList != null;
        C0229g c0229g = this.f10393B;
        if (c0229g != null) {
            setIcon(c0229g.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f10402z.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f10399w = z10;
    }

    public void setTextAppearance(int i10) {
        C3552i.m18849s(this.f10402z, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f10402z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f10402z.setText(charSequence);
    }

    /* JADX INFO: renamed from: z */
    public final void m13219z() {
        if (m13218B()) {
            this.f10402z.setVisibility(8);
            FrameLayout frameLayout = this.f10392A;
            if (frameLayout != null) {
                C0288b.a aVar = (C0288b.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f10392A.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f10402z.setVisibility(0);
        FrameLayout frameLayout2 = this.f10392A;
        if (frameLayout2 != null) {
            C0288b.a aVar2 = (C0288b.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f10392A.setLayoutParams(aVar2);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10401y = true;
        C2688a c2688a = new C2688a();
        this.f10397F = c2688a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C6839h.f26478d, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C6835d.f26378d));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C6837f.f26453h);
        this.f10402z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C0400o0.m2283m0(checkedTextView, c2688a);
    }
}

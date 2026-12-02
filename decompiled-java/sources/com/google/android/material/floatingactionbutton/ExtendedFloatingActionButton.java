package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import bd.C1188c;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import p217jc.C6841j;
import p217jc.C6842k;
import p245kc.C7105h;

/* JADX INFO: loaded from: classes2.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC0324b {

    /* JADX INFO: renamed from: C */
    public static final int f10253C = C6841j.f26547w;

    /* JADX INFO: renamed from: D */
    public static final Property<View, Float> f10254D = new C2675a(Float.class, "width");

    /* JADX INFO: renamed from: E */
    public static final Property<View, Float> f10255E = new C2676b(Float.class, "height");

    /* JADX INFO: renamed from: F */
    public static final Property<View, Float> f10256F = new C2677c(Float.class, "paddingStart");

    /* JADX INFO: renamed from: G */
    public static final Property<View, Float> f10257G = new C2678d(Float.class, "paddingEnd");

    /* JADX INFO: renamed from: A */
    public boolean f10258A;

    /* JADX INFO: renamed from: B */
    @NonNull
    public ColorStateList f10259B;

    /* JADX INFO: renamed from: u */
    public final int f10260u;

    /* JADX INFO: renamed from: v */
    public int f10261v;

    /* JADX INFO: renamed from: w */
    public int f10262w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public final CoordinatorLayout.AbstractC0325c<ExtendedFloatingActionButton> f10263x;

    /* JADX INFO: renamed from: y */
    public boolean f10264y;

    /* JADX INFO: renamed from: z */
    public boolean f10265z;

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    public class C2675a extends Property<View, Float> {
        public C2675a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f10) {
            view.getLayoutParams().width = f10.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    public class C2676b extends Property<View, Float> {
        public C2676b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f10) {
            view.getLayoutParams().height = f10.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    public class C2677c extends Property<View, Float> {
        public C2677c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(C0400o0.m2229E(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f10) {
            C0400o0.m2224B0(view, f10.intValue(), view.getPaddingTop(), C0400o0.m2227D(view), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    public class C2678d extends Property<View, Float> {
        public C2678d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(C0400o0.m2227D(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f10) {
            C0400o0.m2224B0(view, C0400o0.m2229E(view), view.getPaddingTop(), f10.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    public static abstract class AbstractC2679e {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0324b
    @NonNull
    public CoordinatorLayout.AbstractC0325c<ExtendedFloatingActionButton> getBehavior() {
        return this.f10263x;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.f10260u;
        return i10 < 0 ? (Math.min(C0400o0.m2229E(this), C0400o0.m2227D(this)) * 2) + getIconSize() : i10;
    }

    public C7105h getExtendMotionSpec() {
        throw null;
    }

    public C7105h getHideMotionSpec() {
        throw null;
    }

    public C7105h getShowMotionSpec() {
        throw null;
    }

    public C7105h getShrinkMotionSpec() {
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final void m13098k(int i10, AbstractC2679e abstractC2679e) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
            throw null;
        }
        throw new IllegalStateException("Unknown strategy type: " + i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m13099l() {
        this.f10259B = getTextColors();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10264y && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f10264y = false;
            throw null;
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f10258A = z10;
    }

    public void setExtendMotionSpec(C7105h c7105h) {
        throw null;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f10264y != z10) {
            throw null;
        }
    }

    public void setHideMotionSpec(C7105h c7105h) {
        throw null;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f10264y || this.f10265z) {
            return;
        }
        this.f10261v = C0400o0.m2229E(this);
        this.f10262w = C0400o0.m2227D(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f10264y || this.f10265z) {
            return;
        }
        this.f10261v = i10;
        this.f10262w = i12;
    }

    public void setShowMotionSpec(C7105h c7105h) {
        throw null;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    public void setShrinkMotionSpec(C7105h c7105h) {
        throw null;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        m13099l();
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0325c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f10266a;

        /* JADX INFO: renamed from: b */
        public boolean f10267b;

        /* JADX INFO: renamed from: c */
        public boolean f10268c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f10267b = false;
            this.f10268c = true;
        }

        /* JADX INFO: renamed from: K */
        public static boolean m13100K(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0328f) {
                return ((CoordinatorLayout.C0328f) layoutParams).m1874f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: I */
        public void m13101I(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m13098k(this.f10268c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public boolean mo1848f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, @NonNull Rect rect) {
            return super.mo1848f(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo1854l(CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m13107P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m13100K(view)) {
                return false;
            }
            m13108Q(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List<View> listM1829r = coordinatorLayout.m1829r(extendedFloatingActionButton);
            int size = listM1829r.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = listM1829r.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (m13100K(view) && m13108Q(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m13107P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m1809I(extendedFloatingActionButton, i10);
            return true;
        }

        /* JADX INFO: renamed from: N */
        public final boolean m13105N(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f10267b || this.f10268c) && ((CoordinatorLayout.C0328f) extendedFloatingActionButton.getLayoutParams()).m1873e() == view.getId();
        }

        /* JADX INFO: renamed from: O */
        public void m13106O(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m13098k(this.f10268c ? 2 : 1, null);
        }

        /* JADX INFO: renamed from: P */
        public final boolean m13107P(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m13105N(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f10266a == null) {
                this.f10266a = new Rect();
            }
            Rect rect = this.f10266a;
            C1188c.m6535a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m13106O(extendedFloatingActionButton);
                return true;
            }
            m13101I(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: Q */
        public final boolean m13108Q(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m13105N(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0328f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m13106O(extendedFloatingActionButton);
                return true;
            }
            m13101I(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: k */
        public void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
            if (c0328f.f1948h == 0) {
                c0328f.f1948h = 80;
            }
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26580D1);
            this.f10267b = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26589E1, false);
            this.f10268c = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26598F1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m13099l();
    }
}

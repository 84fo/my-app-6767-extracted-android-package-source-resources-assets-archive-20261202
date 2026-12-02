package com.google.android.material.floatingactionbutton;

import ad.C0160b;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import bd.C1188c;
import bd.C1200o;
import bd.C1203r;
import bd.C1204s;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import id.C6506k;
import id.InterfaceC6509n;
import java.util.List;
import p129fd.C5155c;
import p171hd.InterfaceC6181b;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6841j;
import p217jc.C6842k;
import p245kc.C7105h;
import p245kc.InterfaceC7108k;
import p269ld.C7537a;
import p333od.C9636a;
import p371q.C10178k;
import p371q.C10188p;
import p374q2.C10220a;
import p549x2.C12778g;
import p618zc.C13800b;
import p618zc.InterfaceC13799a;

/* JADX INFO: loaded from: classes2.dex */
public class FloatingActionButton extends C1204s implements InterfaceC13799a, InterfaceC6509n, CoordinatorLayout.InterfaceC0324b {

    /* JADX INFO: renamed from: r */
    public static final int f10269r = C6841j.f26532h;

    /* JADX INFO: renamed from: b */
    public ColorStateList f10270b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f10271c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f10272d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f10273e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f10274f;

    /* JADX INFO: renamed from: g */
    public int f10275g;

    /* JADX INFO: renamed from: h */
    public int f10276h;

    /* JADX INFO: renamed from: i */
    public int f10277i;

    /* JADX INFO: renamed from: j */
    public int f10278j;

    /* JADX INFO: renamed from: k */
    public int f10279k;

    /* JADX INFO: renamed from: l */
    public boolean f10280l;

    /* JADX INFO: renamed from: m */
    public final Rect f10281m;

    /* JADX INFO: renamed from: n */
    public final Rect f10282n;

    /* JADX INFO: renamed from: o */
    @NonNull
    public final C10188p f10283o;

    /* JADX INFO: renamed from: p */
    @NonNull
    public final C13800b f10284p;

    /* JADX INFO: renamed from: q */
    public C2684a f10285q;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo1848f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.mo1848f(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: L */
        public /* bridge */ /* synthetic */ boolean mo1854l(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            return super.mo1854l(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: M */
        public /* bridge */ /* synthetic */ boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i10) {
            return super.mo1858p(coordinatorLayout, floatingActionButton, i10);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
            super.mo1853k(c0328f);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    public class C2680a implements C2684a.k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC2681b f10289a;

        public C2680a(AbstractC2681b abstractC2681b) {
            this.f10289a = abstractC2681b;
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.k
        /* JADX INFO: renamed from: a */
        public void mo13145a() {
            this.f10289a.mo12446b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.k
        /* JADX INFO: renamed from: b */
        public void mo13146b() {
            this.f10289a.mo12445a(FloatingActionButton.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    public static abstract class AbstractC2681b {
        /* JADX INFO: renamed from: a */
        public void mo12445a(FloatingActionButton floatingActionButton) {
        }

        /* JADX INFO: renamed from: b */
        public void mo12446b(FloatingActionButton floatingActionButton) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    public class C2682c implements InterfaceC6181b {
        public C2682c() {
        }

        @Override // p171hd.InterfaceC6181b
        /* JADX INFO: renamed from: a */
        public void mo13147a(int i10, int i11, int i12, int i13) {
            FloatingActionButton.this.f10281m.set(i10, i11, i12, i13);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i10 + floatingActionButton.f10278j, i11 + FloatingActionButton.this.f10278j, i12 + FloatingActionButton.this.f10278j, i13 + FloatingActionButton.this.f10278j);
        }

        @Override // p171hd.InterfaceC6181b
        /* JADX INFO: renamed from: b */
        public void mo13148b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p171hd.InterfaceC6181b
        /* JADX INFO: renamed from: c */
        public boolean mo13149c() {
            return FloatingActionButton.this.f10280l;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    public class C2683d<T extends FloatingActionButton> implements C2684a.j {
        public C2683d(InterfaceC7108k<T> interfaceC7108k) {
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.j
        /* JADX INFO: renamed from: a */
        public void mo13150a() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.j
        /* JADX INFO: renamed from: b */
        public void mo13151b() {
            throw null;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2683d) {
                throw null;
            }
            return false;
        }

        public int hashCode() {
            throw null;
        }
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26330u);
    }

    private C2684a getImpl() {
        if (this.f10285q == null) {
            this.f10285q = m13123h();
        }
        return this.f10285q;
    }

    @Override // p618zc.InterfaceC13799a
    /* JADX INFO: renamed from: a */
    public boolean mo13119a() {
        return this.f10284p.m52317c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo458E(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public void m13120e(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m13178e(animatorListener);
    }

    /* JADX INFO: renamed from: f */
    public void m13121f(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m13180f(animatorListener);
    }

    /* JADX INFO: renamed from: g */
    public void m13122g(@NonNull InterfaceC7108k<? extends FloatingActionButton> interfaceC7108k) {
        getImpl().m13182g(new C2683d(interfaceC7108k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f10270b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f10271c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0324b
    @NonNull
    public CoordinatorLayout.AbstractC0325c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo468m();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m13192p();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m13194s();
    }

    public Drawable getContentBackground() {
        return getImpl().m13189l();
    }

    public int getCustomSize() {
        return this.f10277i;
    }

    public int getExpandedComponentIdHint() {
        return this.f10284p.m52316b();
    }

    public C7105h getHideMotionSpec() {
        return getImpl().m13191o();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f10274f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f10274f;
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        return (C6506k) C12778g.m48587g(getImpl().m13195t());
    }

    public C7105h getShowMotionSpec() {
        return getImpl().m13196u();
    }

    public int getSize() {
        return this.f10276h;
    }

    public int getSizeDimension() {
        return m13126k(this.f10276h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f10272d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f10273e;
    }

    public boolean getUseCompatPadding() {
        return this.f10280l;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public final C2684a m13123h() {
        return new C0160b(this, new C2682c());
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public boolean m13124i(@NonNull Rect rect) {
        if (!C0400o0.m2249R(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m13132q(rect);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m13125j(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m13132q(rect);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo456A();
    }

    /* JADX INFO: renamed from: k */
    public final int m13126k(int i10) {
        int i11 = this.f10277i;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(C6835d.f26376c) : resources.getDimensionPixelSize(C6835d.f26374b);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m13126k(1) : m13126k(0);
    }

    /* JADX INFO: renamed from: l */
    public final void m13127l(@NonNull Rect rect) {
        m13125j(rect);
        int i10 = -this.f10285q.m13197v();
        rect.inset(i10, i10);
    }

    /* JADX INFO: renamed from: m */
    public void m13128m(AbstractC2681b abstractC2681b) {
        m13129n(abstractC2681b, true);
    }

    /* JADX INFO: renamed from: n */
    public void m13129n(AbstractC2681b abstractC2681b, boolean z10) {
        getImpl().m13198w(m13136u(abstractC2681b), z10);
    }

    /* JADX INFO: renamed from: o */
    public boolean m13130o() {
        return getImpl().m13199y();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m13156B();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m13157D();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f10278j = (sizeDimension - this.f10279k) / 2;
        getImpl().m13181f0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f10281m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C7537a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C7537a c7537a = (C7537a) parcelable;
        super.onRestoreInstanceState(c7537a.m41866a());
        this.f10284p.m52318d((Bundle) C12778g.m48587g(c7537a.f28780c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        C7537a c7537a = new C7537a(parcelableOnSaveInstanceState);
        c7537a.f28780c.put("expandableWidgetHelper", this.f10284p.m52319e());
        return c7537a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m13127l(this.f10282n);
            if (!this.f10282n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public boolean m13131p() {
        return getImpl().m13200z();
    }

    /* JADX INFO: renamed from: q */
    public final void m13132q(@NonNull Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f10281m;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* JADX INFO: renamed from: r */
    public final void m13133r() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f10272d;
        if (colorStateList == null) {
            C10220a.m40940c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f10273e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C10178k.m40678e(colorForState, mode));
    }

    /* JADX INFO: renamed from: s */
    public void m13134s(AbstractC2681b abstractC2681b) {
        m13135t(abstractC2681b, true);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f10270b != colorStateList) {
            this.f10270b = colorStateList;
            getImpl().m13162L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f10271c != mode) {
            this.f10271c = mode;
            getImpl().m13163M(mode);
        }
    }

    public void setCompatElevation(float f10) {
        getImpl().m13164N(f10);
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        getImpl().m13167Q(f10);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        getImpl().m13171U(f10);
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f10277i) {
            this.f10277i = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        getImpl().m13183g0(f10);
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().m13190n()) {
            getImpl().m13165O(z10);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f10284p.m52320f(i10);
    }

    public void setHideMotionSpec(C7105h c7105h) {
        getImpl().m13166P(c7105h);
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m13179e0();
            if (this.f10272d != null) {
                m13133r();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f10283o.m40762i(i10);
        m13133r();
    }

    public void setMaxImageSize(int i10) {
        this.f10279k = i10;
        getImpl().m13169S(i10);
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        getImpl().m13160I();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        getImpl().m13160I();
    }

    public void setShadowPaddingEnabled(boolean z10) {
        getImpl().m13172W(z10);
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        getImpl().m13173X(c6506k);
    }

    public void setShowMotionSpec(C7105h c7105h) {
        getImpl().m13174Y(c7105h);
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C7105h.m29619c(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f10277i = 0;
        if (i10 != this.f10276h) {
            this.f10276h = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f10272d != colorStateList) {
            this.f10272d = colorStateList;
            m13133r();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f10273e != mode) {
            this.f10273e = mode;
            m13133r();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().m13161J();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().m13161J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().m13161J();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f10280l != z10) {
            this.f10280l = z10;
            getImpl().mo457C();
        }
    }

    @Override // bd.C1204s, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    /* JADX INFO: renamed from: t */
    public void m13135t(AbstractC2681b abstractC2681b, boolean z10) {
        getImpl().m13177c0(m13136u(abstractC2681b), z10);
    }

    /* JADX INFO: renamed from: u */
    public final C2684a.k m13136u(AbstractC2681b abstractC2681b) {
        if (abstractC2681b == null) {
            return null;
        }
        return new C2680a(abstractC2681b);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0325c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f10286a;

        /* JADX INFO: renamed from: b */
        public AbstractC2681b f10287b;

        /* JADX INFO: renamed from: c */
        public boolean f10288c;

        public BaseBehavior() {
            this.f10288c = true;
        }

        /* JADX INFO: renamed from: J */
        private static boolean m13137J(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0328f) {
                return ((CoordinatorLayout.C0328f) layoutParams).m1874f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo1848f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f10281m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* JADX INFO: renamed from: K */
        public final void m13139K(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton) {
            int i10;
            Rect rect = floatingActionButton.f10281m;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0328f c0328f = (CoordinatorLayout.C0328f) floatingActionButton.getLayoutParams();
            int i11 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin) {
                i10 = rect.right;
            } else {
                i10 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0328f).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0328f).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                C0400o0.m2255X(floatingActionButton, i11);
            }
            if (i10 != 0) {
                C0400o0.m2254W(floatingActionButton, i10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo1854l(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m13143O(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m13137J(view)) {
                return false;
            }
            m13144P(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i10) {
            List<View> listM1829r = coordinatorLayout.m1829r(floatingActionButton);
            int size = listM1829r.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = listM1829r.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (m13137J(view) && m13144P(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m13143O(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m1809I(floatingActionButton, i10);
            m13139K(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: N */
        public final boolean m13142N(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            return this.f10288c && ((CoordinatorLayout.C0328f) floatingActionButton.getLayoutParams()).m1873e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* JADX INFO: renamed from: O */
        public final boolean m13143O(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!m13142N(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f10286a == null) {
                this.f10286a = new Rect();
            }
            Rect rect = this.f10286a;
            C1188c.m6535a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m13129n(this.f10287b, false);
                return true;
            }
            floatingActionButton.m13135t(this.f10287b, false);
            return true;
        }

        /* JADX INFO: renamed from: P */
        public final boolean m13144P(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!m13142N(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0328f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m13129n(this.f10287b, false);
                return true;
            }
            floatingActionButton.m13135t(this.f10287b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: k */
        public void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
            if (c0328f.f1948h == 0) {
                c0328f.f1948h = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26751W1);
            this.f10288c = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26760X1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10269r;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f10281m = new Rect();
        this.f10282n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26607G1, i10, i11, new int[0]);
        this.f10270b = C5155c.m24055a(context2, typedArrayM6584i, C6842k.f26625I1);
        this.f10271c = C1203r.m6602i(typedArrayM6584i.getInt(C6842k.f26634J1, -1), null);
        this.f10274f = C5155c.m24055a(context2, typedArrayM6584i, C6842k.f26724T1);
        this.f10276h = typedArrayM6584i.getInt(C6842k.f26679O1, -1);
        this.f10277i = typedArrayM6584i.getDimensionPixelSize(C6842k.f26670N1, 0);
        this.f10275g = typedArrayM6584i.getDimensionPixelSize(C6842k.f26643K1, 0);
        float dimension = typedArrayM6584i.getDimension(C6842k.f26652L1, 0.0f);
        float dimension2 = typedArrayM6584i.getDimension(C6842k.f26697Q1, 0.0f);
        float dimension3 = typedArrayM6584i.getDimension(C6842k.f26715S1, 0.0f);
        this.f10280l = typedArrayM6584i.getBoolean(C6842k.f26742V1, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C6835d.f26375b0);
        setMaxImageSize(typedArrayM6584i.getDimensionPixelSize(C6842k.f26706R1, 0));
        C7105h c7105hM29618b = C7105h.m29618b(context2, typedArrayM6584i, C6842k.f26733U1);
        C7105h c7105hM29618b2 = C7105h.m29618b(context2, typedArrayM6584i, C6842k.f26688P1);
        C6506k c6506kM27781m = C6506k.m27743g(context2, attributeSet, i10, i11, C6506k.f25196m).m27781m();
        boolean z10 = typedArrayM6584i.getBoolean(C6842k.f26661M1, false);
        setEnabled(typedArrayM6584i.getBoolean(C6842k.f26616H1, true));
        typedArrayM6584i.recycle();
        C10188p c10188p = new C10188p(this);
        this.f10283o = c10188p;
        c10188p.m40760g(attributeSet, i10);
        this.f10284p = new C13800b(this);
        getImpl().m13173X(c6506kM27781m);
        getImpl().mo470x(this.f10270b, this.f10271c, this.f10274f, this.f10275g);
        getImpl().m13170T(dimensionPixelSize);
        getImpl().m13164N(dimension);
        getImpl().m13167Q(dimension2);
        getImpl().m13171U(dimension3);
        getImpl().m13174Y(c7105hM29618b);
        getImpl().m13166P(c7105hM29618b2);
        getImpl().m13165O(z10);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f10274f != colorStateList) {
            this.f10274f = colorStateList;
            getImpl().mo461V(this.f10274f);
        }
    }
}

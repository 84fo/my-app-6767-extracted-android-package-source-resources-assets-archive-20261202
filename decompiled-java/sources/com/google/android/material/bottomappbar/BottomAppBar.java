package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import bd.C1203r;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.mlkit.common.MlKitException;
import id.C6502g;
import id.C6503h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import mc.C8018b;
import p074dd.C3707h;
import p217jc.C6832a;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6841j;
import p245kc.C7098a;
import p374q2.C10220a;
import p407r3.AbstractC10584a;

/* JADX INFO: loaded from: classes2.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC0324b {

    /* JADX INFO: renamed from: s0 */
    public static final int f9728s0 = C6841j.f26539o;

    /* JADX INFO: renamed from: t0 */
    public static final int f9729t0 = C6833b.f26280F;

    /* JADX INFO: renamed from: u0 */
    public static final int f9730u0 = C6833b.f26290P;

    /* JADX INFO: renamed from: T */
    public Integer f9731T;

    /* JADX INFO: renamed from: U */
    public final C6502g f9732U;

    /* JADX INFO: renamed from: V */
    public Animator f9733V;

    /* JADX INFO: renamed from: W */
    public Animator f9734W;

    /* JADX INFO: renamed from: a0 */
    public int f9735a0;

    /* JADX INFO: renamed from: b0 */
    public int f9736b0;

    /* JADX INFO: renamed from: c0 */
    public int f9737c0;

    /* JADX INFO: renamed from: d0 */
    public final int f9738d0;

    /* JADX INFO: renamed from: e0 */
    public int f9739e0;

    /* JADX INFO: renamed from: f0 */
    public int f9740f0;

    /* JADX INFO: renamed from: g0 */
    public final boolean f9741g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f9742h0;

    /* JADX INFO: renamed from: i0 */
    public int f9743i0;

    /* JADX INFO: renamed from: j0 */
    public ArrayList<InterfaceC2615g> f9744j0;

    /* JADX INFO: renamed from: k0 */
    public int f9745k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f9746l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f9747m0;

    /* JADX INFO: renamed from: n0 */
    public Behavior f9748n0;

    /* JADX INFO: renamed from: o0 */
    public int f9749o0;

    /* JADX INFO: renamed from: p0 */
    public int f9750p0;

    /* JADX INFO: renamed from: q0 */
    public int f9751q0;

    /* JADX INFO: renamed from: r0 */
    @NonNull
    public AnimatorListenerAdapter f9752r0;

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    public class C2609a extends AnimatorListenerAdapter {
        public C2609a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m12435v0();
            BottomAppBar.this.f9733V = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m12436w0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    public class C2610b extends FloatingActionButton.AbstractC2681b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f9759a;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$b$a */
        public class a extends FloatingActionButton.AbstractC2681b {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC2681b
            /* JADX INFO: renamed from: b */
            public void mo12446b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m12435v0();
            }
        }

        public C2610b(int i10) {
            this.f9759a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC2681b
        /* JADX INFO: renamed from: a */
        public void mo12445a(@NonNull FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m12419A0(this.f9759a));
            floatingActionButton.m13134s(new a());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    public class C2611c extends AnimatorListenerAdapter {
        public C2611c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m12435v0();
            BottomAppBar.this.f9746l0 = false;
            BottomAppBar.this.f9734W = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m12436w0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    public class C2612d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f9763a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ActionMenuView f9764b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f9765c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f9766d;

        public C2612d(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f9764b = actionMenuView;
            this.f9765c = i10;
            this.f9766d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9763a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f9763a) {
                return;
            }
            boolean z10 = BottomAppBar.this.f9745k0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m12423F0(bottomAppBar.f9745k0);
            BottomAppBar.this.m12429L0(this.f9764b, this.f9765c, this.f9766d, z10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    public class RunnableC2613e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActionMenuView f9768a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f9769b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f9770c;

        public RunnableC2613e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f9768a = actionMenuView;
            this.f9769b = i10;
            this.f9770c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f9768a;
            actionMenuView.setTranslationX(BottomAppBar.this.m12439z0(actionMenuView, this.f9769b, this.f9770c));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    public class C2614f extends AnimatorListenerAdapter {
        public C2614f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f9752r0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonM12437x0 = BottomAppBar.this.m12437x0();
            if (floatingActionButtonM12437x0 != null) {
                floatingActionButtonM12437x0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    public interface InterfaceC2615g {
        /* JADX INFO: renamed from: a */
        void m12447a(BottomAppBar bottomAppBar);

        /* JADX INFO: renamed from: b */
        void m12448b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    public static class C2616h extends AbstractC10584a {
        public static final Parcelable.Creator<C2616h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f9773c;

        /* JADX INFO: renamed from: d */
        public boolean f9774d;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$h$a */
        public class a implements Parcelable.ClassLoaderCreator<C2616h> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2616h createFromParcel(@NonNull Parcel parcel) {
                return new C2616h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2616h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2616h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2616h[] newArray(int i10) {
                return new C2616h[i10];
            }
        }

        public C2616h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f9773c);
            parcel.writeInt(this.f9774d ? 1 : 0);
        }

        public C2616h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9773c = parcel.readInt();
            this.f9774d = parcel.readInt() != 0;
        }
    }

    /* JADX INFO: renamed from: E0 */
    private Drawable m12396E0(Drawable drawable) {
        if (drawable == null || this.f9731T == null) {
            return drawable;
        }
        Drawable drawableM40955r = C10220a.m40955r(drawable.mutate());
        C10220a.m40951n(drawableM40955r, this.f9731T.intValue());
        return drawableM40955r;
    }

    /* JADX INFO: renamed from: M0 */
    public static void m12397M0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C0328f c0328f = (CoordinatorLayout.C0328f) view.getLayoutParams();
        c0328f.f1944d = 17;
        int i10 = bottomAppBar.f9737c0;
        if (i10 == 1) {
            c0328f.f1944d = 17 | 48;
        }
        if (i10 == 0) {
            c0328f.f1944d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f9749o0;
    }

    private int getFabAlignmentAnimationDuration() {
        return C3707h.m19257f(getContext(), f9729t0, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m12419A0(this.f9735a0);
    }

    private float getFabTranslationY() {
        if (this.f9737c0 == 1) {
            return -getTopEdgeTreatment().m32642c();
        }
        View viewM12438y0 = m12438y0();
        return viewM12438y0 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewM12438y0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f9751q0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f9750p0;
    }

    @NonNull
    private C8018b getTopEdgeTreatment() {
        return (C8018b) this.f9732U.m27673E().m27752p();
    }

    /* JADX INFO: renamed from: A0 */
    public final float m12419A0(int i10) {
        boolean zM6601h = C1203r.m6601h(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewM12438y0 = m12438y0();
        return ((getMeasuredWidth() / 2) - ((zM6601h ? this.f9751q0 : this.f9750p0) + ((this.f9739e0 == -1 || viewM12438y0 == null) ? this.f9738d0 : (viewM12438y0.getMeasuredWidth() / 2) + this.f9739e0))) * (zM6601h ? -1 : 1);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m12420B0() {
        FloatingActionButton floatingActionButtonM12437x0 = m12437x0();
        return floatingActionButtonM12437x0 != null && floatingActionButtonM12437x0.m13131p();
    }

    /* JADX INFO: renamed from: C0 */
    public final void m12421C0(int i10, boolean z10) {
        if (!C0400o0.m2249R(this)) {
            this.f9746l0 = false;
            m12423F0(this.f9745k0);
            return;
        }
        Animator animator = this.f9734W;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m12420B0()) {
            i10 = 0;
            z10 = false;
        }
        m12434u0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f9734W = animatorSet;
        animatorSet.addListener(new C2611c());
        this.f9734W.start();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m12422D0(int i10) {
        if (this.f9735a0 == i10 || !C0400o0.m2249R(this)) {
            return;
        }
        Animator animator = this.f9733V;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f9736b0 == 1) {
            m12433t0(i10, arrayList);
        } else {
            m12432s0(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(C3707h.m19258g(getContext(), f9730u0, C7098a.f27837a));
        this.f9733V = animatorSet;
        animatorSet.addListener(new C2609a());
        this.f9733V.start();
    }

    /* JADX INFO: renamed from: F0 */
    public void m12423F0(int i10) {
        if (i10 != 0) {
            this.f9745k0 = 0;
            getMenu().clear();
            mo1180x(i10);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m12424G0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f9734W != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m12420B0()) {
            m12428K0(actionMenuView, this.f9735a0, this.f9747m0);
        } else {
            m12428K0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m12425H0() {
        getTopEdgeTreatment().m32652s(getFabTranslationX());
        this.f9732U.m27695b0((this.f9747m0 && m12420B0() && this.f9737c0 == 1) ? 1.0f : 0.0f);
        View viewM12438y0 = m12438y0();
        if (viewM12438y0 != null) {
            viewM12438y0.setTranslationY(getFabTranslationY());
            viewM12438y0.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: renamed from: I0 */
    public void m12426I0(int i10, int i11) {
        this.f9745k0 = i11;
        this.f9746l0 = true;
        m12421C0(i10, this.f9747m0);
        m12422D0(i10);
        this.f9735a0 = i10;
    }

    /* JADX INFO: renamed from: J0 */
    public boolean m12427J0(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().m32646k()) {
            return false;
        }
        getTopEdgeTreatment().m32651r(f10);
        this.f9732U.invalidateSelf();
        return true;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m12428K0(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        m12429L0(actionMenuView, i10, z10, false);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m12429L0(@NonNull ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        RunnableC2613e runnableC2613e = new RunnableC2613e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(runnableC2613e);
        } else {
            runnableC2613e.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f9732U.m27677I();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m32642c();
    }

    public int getFabAlignmentMode() {
        return this.f9735a0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f9739e0;
    }

    public int getFabAnchorMode() {
        return this.f9737c0;
    }

    public int getFabAnimationMode() {
        return this.f9736b0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m32644f();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m32645i();
    }

    public boolean getHideOnScroll() {
        return this.f9742h0;
    }

    public int getMenuAlignmentMode() {
        return this.f9740f0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27735f(this, this.f9732U);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m12431r0();
            m12425H0();
            final View viewM12438y0 = m12438y0();
            if (viewM12438y0 != null && C0400o0.m2249R(viewM12438y0)) {
                viewM12438y0.post(new Runnable() { // from class: mc.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewM12438y0.requestLayout();
                    }
                });
            }
        }
        m12424G0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2616h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2616h c2616h = (C2616h) parcelable;
        super.onRestoreInstanceState(c2616h.m41866a());
        this.f9735a0 = c2616h.f9773c;
        this.f9747m0 = c2616h.f9774d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        C2616h c2616h = new C2616h(super.onSaveInstanceState());
        c2616h.f9773c = this.f9735a0;
        c2616h.f9774d = this.f9747m0;
        return c2616h;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m12430q0(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.m13120e(this.f9752r0);
        floatingActionButton.m13121f(new C2614f());
        floatingActionButton.m13122g(null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m12431r0() {
        Animator animator = this.f9734W;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f9733V;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public void m12432s0(int i10, List<Animator> list) {
        FloatingActionButton floatingActionButtonM12437x0 = m12437x0();
        if (floatingActionButtonM12437x0 == null || floatingActionButtonM12437x0.m13130o()) {
            return;
        }
        m12436w0();
        floatingActionButtonM12437x0.m13128m(new C2610b(i10));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C10220a.m40952o(this.f9732U, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m32647l(f10);
            this.f9732U.invalidateSelf();
            m12425H0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.f9732U.m27693Z(f10);
        getBehavior().m12367M(this, this.f9732U.m27672D() - this.f9732U.m27671C());
    }

    public void setFabAlignmentMode(int i10) {
        m12426I0(i10, 0);
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f9739e0 != i10) {
            this.f9739e0 = i10;
            m12425H0();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f9737c0 = i10;
        m12425H0();
        View viewM12438y0 = m12438y0();
        if (viewM12438y0 != null) {
            m12397M0(this, viewM12438y0);
            viewM12438y0.requestLayout();
            this.f9732U.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f9736b0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().m32643e()) {
            getTopEdgeTreatment().m32648o(f10);
            this.f9732U.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().m32649p(f10);
            this.f9732U.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m32650q(f10);
            this.f9732U.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f9742h0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f9740f0 != i10) {
            this.f9740f0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m12428K0(actionMenuView, this.f9735a0, m12420B0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m12396E0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f9731T = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: t0 */
    public final void m12433t0(int i10, @NonNull List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m12437x0(), "translationX", m12419A0(i10));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m12434u0(int i10, boolean z10, @NonNull List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m12439z0(actionMenuView, i10, z10)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new C2612d(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m12435v0() {
        ArrayList<InterfaceC2615g> arrayList;
        int i10 = this.f9743i0 - 1;
        this.f9743i0 = i10;
        if (i10 != 0 || (arrayList = this.f9744j0) == null) {
            return;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            InterfaceC2615g interfaceC2615g = arrayList.get(i11);
            i11++;
            interfaceC2615g.m12447a(this);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m12436w0() {
        ArrayList<InterfaceC2615g> arrayList;
        int i10 = this.f9743i0;
        this.f9743i0 = i10 + 1;
        if (i10 != 0 || (arrayList = this.f9744j0) == null) {
            return;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            InterfaceC2615g interfaceC2615g = arrayList.get(i11);
            i11++;
            interfaceC2615g.m12448b(this);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final FloatingActionButton m12437x0() {
        View viewM12438y0 = m12438y0();
        if (viewM12438y0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM12438y0;
        }
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final View m12438y0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m1830s(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public int m12439z0(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        int dimensionPixelOffset = 0;
        if (this.f9740f0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zM6601h = C1203r.m6601h(this);
        int measuredWidth = zM6601h ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0283g) && (((Toolbar.C0283g) childAt.getLayoutParams()).f25686a & 8388615) == 8388611) {
                measuredWidth = zM6601h ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM6601h ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i12 = zM6601h ? this.f9750p0 : -this.f9751q0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(C6835d.f26396m);
            if (!zM6601h) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i12) + dimensionPixelOffset);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0324b
    @NonNull
    public Behavior getBehavior() {
        if (this.f9748n0 == null) {
            this.f9748n0 = new Behavior();
        }
        return this.f9748n0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: m */
        @NonNull
        public final Rect f9753m;

        /* JADX INFO: renamed from: n */
        public WeakReference<BottomAppBar> f9754n;

        /* JADX INFO: renamed from: o */
        public int f9755o;

        /* JADX INFO: renamed from: p */
        public final View.OnLayoutChangeListener f9756p;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        public class ViewOnLayoutChangeListenerC2608a implements View.OnLayoutChangeListener {
            public ViewOnLayoutChangeListenerC2608a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f9754n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.m13125j(Behavior.this.f9753m);
                    int iHeight = Behavior.this.f9753m.height();
                    bottomAppBar.m12427J0(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m27754r().mo27658a(new RectF(Behavior.this.f9753m)));
                    height = iHeight;
                }
                CoordinatorLayout.C0328f c0328f = (CoordinatorLayout.C0328f) view.getLayoutParams();
                if (Behavior.this.f9755o == 0) {
                    if (bottomAppBar.f9737c0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C6835d.f26359N) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c0328f).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0328f).rightMargin = bottomAppBar.getRightInset();
                    if (C1203r.m6601h(view)) {
                        ((ViewGroup.MarginLayoutParams) c0328f).leftMargin += bottomAppBar.f9738d0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0328f).rightMargin += bottomAppBar.f9738d0;
                    }
                }
                bottomAppBar.m12425H0();
            }
        }

        public Behavior() {
            this.f9756p = new ViewOnLayoutChangeListenerC2608a();
            this.f9753m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, int i10) {
            this.f9754n = new WeakReference<>(bottomAppBar);
            View viewM12438y0 = bottomAppBar.m12438y0();
            if (viewM12438y0 != null && !C0400o0.m2249R(viewM12438y0)) {
                BottomAppBar.m12397M0(bottomAppBar, viewM12438y0);
                this.f9755o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0328f) viewM12438y0.getLayoutParams())).bottomMargin;
                if (viewM12438y0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM12438y0;
                    if (bottomAppBar.f9737c0 == 0 && bottomAppBar.f9741g0) {
                        C0400o0.m2299u0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(C6832a.f26272b);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(C6832a.f26271a);
                    }
                    bottomAppBar.m12430q0(floatingActionButton);
                }
                viewM12438y0.addOnLayoutChangeListener(this.f9756p);
                bottomAppBar.m12425H0();
            }
            coordinatorLayout.m1809I(bottomAppBar, i10);
            return super.mo1858p(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.mo1843E(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9756p = new ViewOnLayoutChangeListenerC2608a();
            this.f9753m = new Rect();
        }
    }
}

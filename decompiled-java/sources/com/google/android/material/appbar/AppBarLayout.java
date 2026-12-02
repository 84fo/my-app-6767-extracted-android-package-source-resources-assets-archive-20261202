package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0409t;
import androidx.core.view.WindowInsetsCompat;
import id.C6502g;
import id.C6503h;
import java.lang.ref.WeakReference;
import java.util.List;
import lc.AbstractC7532a;
import lc.AbstractC7533b;
import lc.C7536e;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p245kc.C7098a;
import p374q2.C10220a;
import p407r3.AbstractC10584a;
import p435s2.C10875a;
import p557xc.C12832c;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC0324b {

    /* JADX INFO: renamed from: y */
    public static final int f9644y = C6841j.f26530f;

    /* JADX INFO: renamed from: a */
    public int f9645a;

    /* JADX INFO: renamed from: b */
    public int f9646b;

    /* JADX INFO: renamed from: c */
    public int f9647c;

    /* JADX INFO: renamed from: d */
    public int f9648d;

    /* JADX INFO: renamed from: e */
    public boolean f9649e;

    /* JADX INFO: renamed from: f */
    public int f9650f;

    /* JADX INFO: renamed from: g */
    public WindowInsetsCompat f9651g;

    /* JADX INFO: renamed from: h */
    public List<InterfaceC2598a> f9652h;

    /* JADX INFO: renamed from: i */
    public boolean f9653i;

    /* JADX INFO: renamed from: j */
    public boolean f9654j;

    /* JADX INFO: renamed from: k */
    public boolean f9655k;

    /* JADX INFO: renamed from: l */
    public boolean f9656l;

    /* JADX INFO: renamed from: m */
    public int f9657m;

    /* JADX INFO: renamed from: n */
    public WeakReference<View> f9658n;

    /* JADX INFO: renamed from: o */
    public final boolean f9659o;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f9660p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator.AnimatorUpdateListener f9661q;

    /* JADX INFO: renamed from: r */
    public final long f9662r;

    /* JADX INFO: renamed from: s */
    public final TimeInterpolator f9663s;

    /* JADX INFO: renamed from: t */
    public int[] f9664t;

    /* JADX INFO: renamed from: u */
    public Drawable f9665u;

    /* JADX INFO: renamed from: v */
    public Integer f9666v;

    /* JADX INFO: renamed from: w */
    public final float f9667w;

    /* JADX INFO: renamed from: x */
    public Behavior f9668x;

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC7532a<T> {

        /* JADX INFO: renamed from: k */
        public int f9669k;

        /* JADX INFO: renamed from: l */
        public int f9670l;

        /* JADX INFO: renamed from: m */
        public ValueAnimator f9671m;

        /* JADX INFO: renamed from: n */
        public C2597c f9672n;

        /* JADX INFO: renamed from: o */
        public WeakReference<View> f9673o;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        public class C2595a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CoordinatorLayout f9674a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AppBarLayout f9675b;

            public C2595a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f9674a = coordinatorLayout;
                this.f9675b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                BaseBehavior.this.m31255T(this.f9674a, this.f9675b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        public class C2596b extends C0359a {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AppBarLayout f9677d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CoordinatorLayout f9678e;

            public C2596b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f9677d = appBarLayout;
                this.f9678e = coordinatorLayout;
            }

            @Override // androidx.core.view.C0359a
            /* JADX INFO: renamed from: g */
            public void mo2041g(View view, @NonNull C13038p c13038p) {
                View viewM12318j0;
                super.mo2041g(view, c13038p);
                c13038p.m49774l0(ScrollView.class.getName());
                if (this.f9677d.getTotalScrollRange() == 0 || (viewM12318j0 = BaseBehavior.this.m12318j0(this.f9678e)) == null || !BaseBehavior.this.m12315f0(this.f9677d)) {
                    return;
                }
                if (BaseBehavior.this.mo12306Q() != (-this.f9677d.getTotalScrollRange())) {
                    c13038p.m49754b(C13038p.a.f47766q);
                    c13038p.m49728G0(true);
                }
                if (BaseBehavior.this.mo12306Q() != 0) {
                    if (!viewM12318j0.canScrollVertically(-1)) {
                        c13038p.m49754b(C13038p.a.f47767r);
                        c13038p.m49728G0(true);
                    } else if ((-this.f9677d.getDownNestedPreScrollRange()) != 0) {
                        c13038p.m49754b(C13038p.a.f47767r);
                        c13038p.m49728G0(true);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.core.view.C0359a
            /* JADX INFO: renamed from: j */
            public boolean mo2044j(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    this.f9677d.setExpanded(false);
                    return true;
                }
                if (i10 != 8192) {
                    return super.mo2044j(view, i10, bundle);
                }
                if (BaseBehavior.this.mo12306Q() != 0) {
                    View viewM12318j0 = BaseBehavior.this.m12318j0(this.f9678e);
                    if (!viewM12318j0.canScrollVertically(-1)) {
                        this.f9677d.setExpanded(true);
                        return true;
                    }
                    int i11 = -this.f9677d.getDownNestedPreScrollRange();
                    if (i11 != 0) {
                        BaseBehavior.this.mo1863u(this.f9678e, this.f9677d, viewM12318j0, 0, i11, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: e0 */
        public static boolean m12299e0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        /* JADX INFO: renamed from: h0 */
        public static View m12300h0(@NonNull AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: A0 */
        public final void m12301A0(CoordinatorLayout coordinatorLayout, @NonNull T t8) {
            int topInset = t8.getTopInset() + t8.getPaddingTop();
            int iMo12306Q = mo12306Q() - topInset;
            int iM12317i0 = m12317i0(t8, iMo12306Q);
            if (iM12317i0 >= 0) {
                View childAt = t8.getChildAt(iM12317i0);
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                int iM12352c = c2601d.m12352c();
                if ((iM12352c & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iM2221A = -childAt.getBottom();
                    if (iM12317i0 == 0 && C0400o0.m2302w(t8) && C0400o0.m2302w(childAt)) {
                        topInset2 -= t8.getTopInset();
                    }
                    if (m12299e0(iM12352c, 2)) {
                        iM2221A += C0400o0.m2221A(childAt);
                    } else if (m12299e0(iM12352c, 5)) {
                        int iM2221A2 = C0400o0.m2221A(childAt) + iM2221A;
                        if (iMo12306Q < iM2221A2) {
                            topInset2 = iM2221A2;
                        } else {
                            iM2221A = iM2221A2;
                        }
                    }
                    if (m12299e0(iM12352c, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) c2601d).topMargin;
                        iM2221A -= ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                    }
                    m12310Z(coordinatorLayout, t8, C10875a.m42897c(m12312b0(iMo12306Q, iM2221A, topInset2) + topInset, -t8.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* JADX INFO: renamed from: B0 */
        public final void m12302B0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, int i10, int i11, boolean z10) {
            View viewM12300h0 = m12300h0(t8, i10);
            boolean zM12292u = false;
            if (viewM12300h0 != null) {
                int iM12352c = ((C2601d) viewM12300h0.getLayoutParams()).m12352c();
                if ((iM12352c & 1) != 0) {
                    int iM2221A = C0400o0.m2221A(viewM12300h0);
                    if (i11 <= 0 || (iM12352c & 12) == 0 ? !((iM12352c & 2) == 0 || (-i10) < (viewM12300h0.getBottom() - iM2221A) - t8.getTopInset()) : (-i10) >= (viewM12300h0.getBottom() - iM2221A) - t8.getTopInset()) {
                        zM12292u = true;
                    }
                }
            }
            if (t8.m12282k()) {
                zM12292u = t8.m12292u(m12316g0(coordinatorLayout));
            }
            boolean zM12289r = t8.m12289r(zM12292u);
            if (z10 || (zM12289r && m12334z0(coordinatorLayout, t8))) {
                if (t8.getBackground() != null) {
                    t8.getBackground().jumpToCurrentState();
                }
                if (t8.getForeground() != null) {
                    t8.getForeground().jumpToCurrentState();
                }
                if (t8.getStateListAnimator() != null) {
                    t8.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: Q */
        public int mo12306Q() {
            return mo12338I() + this.f9669k;
        }

        /* JADX INFO: renamed from: Y */
        public final void m12309Y(CoordinatorLayout coordinatorLayout, @NonNull T t8) {
            if (C0400o0.m2244M(coordinatorLayout)) {
                return;
            }
            C0400o0.m2283m0(coordinatorLayout, new C2596b(t8, coordinatorLayout));
        }

        /* JADX INFO: renamed from: Z */
        public final void m12310Z(CoordinatorLayout coordinatorLayout, @NonNull T t8, int i10, float f10) {
            int iAbs = Math.abs(mo12306Q() - i10);
            float fAbs = Math.abs(f10);
            m12311a0(coordinatorLayout, t8, i10, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t8.getHeight()) + 1.0f) * 150.0f));
        }

        /* JADX INFO: renamed from: a0 */
        public final void m12311a0(CoordinatorLayout coordinatorLayout, T t8, int i10, int i11) {
            int iMo12306Q = mo12306Q();
            if (iMo12306Q == i10) {
                ValueAnimator valueAnimator = this.f9671m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f9671m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f9671m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f9671m = valueAnimator3;
                valueAnimator3.setInterpolator(C7098a.f27841e);
                this.f9671m.addUpdateListener(new C2595a(coordinatorLayout, t8));
            } else {
                valueAnimator2.cancel();
            }
            this.f9671m.setDuration(Math.min(i11, 600));
            this.f9671m.setIntValues(iMo12306Q, i10);
            this.f9671m.start();
        }

        /* JADX INFO: renamed from: b0 */
        public final int m12312b0(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public boolean mo12303L(T t8) {
            WeakReference<View> weakReference = this.f9673o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: renamed from: d0 */
        public final boolean m12314d0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, @NonNull View view) {
            return t8.m12280i() && coordinatorLayout.getHeight() - view.getHeight() <= t8.getHeight();
        }

        /* JADX INFO: renamed from: f0 */
        public final boolean m12315f0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((C2601d) appBarLayout.getChildAt(i10).getLayoutParams()).f9687a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g0 */
        public final View m12316g0(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC0409t) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i0 */
        public final int m12317i0(@NonNull T t8, int i10) {
            int childCount = t8.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t8.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                if (m12299e0(c2601d.m12352c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c2601d).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: j0 */
        public final View m12318j0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.C0328f) childAt.getLayoutParams()).m1874f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int mo12304O(@NonNull T t8) {
            return (-t8.getDownNestedScrollRange()) + t8.getTopInset();
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public int mo12305P(@NonNull T t8) {
            return t8.getTotalScrollRange();
        }

        /* JADX INFO: renamed from: m0 */
        public final int m12321m0(@NonNull T t8, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = t8.getChildCount();
            int topInset = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t8.getChildAt(i11);
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                Interpolator interpolatorM12353d = c2601d.m12353d();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorM12353d == null) {
                        break;
                    }
                    int iM12352c = c2601d.m12352c();
                    if ((iM12352c & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c2601d).topMargin + ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                        if ((iM12352c & 2) != 0) {
                            topInset -= C0400o0.m2221A(childAt);
                        }
                    }
                    if (C0400o0.m2302w(childAt)) {
                        topInset -= t8.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f10 = topInset;
                    return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * interpolatorM12353d.getInterpolation((iAbs - childAt.getTop()) / f10)));
                }
            }
            return i10;
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void mo12307R(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8) {
            m12301A0(coordinatorLayout, t8);
            if (t8.m12282k()) {
                t8.m12289r(t8.m12292u(m12316g0(coordinatorLayout)));
            }
        }

        @Override // lc.C7534c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, int i10) {
            boolean zMo1858p = super.mo1858p(coordinatorLayout, t8, i10);
            int pendingAction = t8.getPendingAction();
            C2597c c2597c = this.f9672n;
            if (c2597c == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -t8.getUpNestedPreScrollRange();
                        if (z10) {
                            m12310Z(coordinatorLayout, t8, i11, 0.0f);
                        } else {
                            m31255T(coordinatorLayout, t8, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            m12310Z(coordinatorLayout, t8, 0, 0.0f);
                        } else {
                            m31255T(coordinatorLayout, t8, 0);
                        }
                    }
                }
            } else if (c2597c.f9680c) {
                m31255T(coordinatorLayout, t8, -t8.getTotalScrollRange());
            } else if (c2597c.f9681d) {
                m31255T(coordinatorLayout, t8, 0);
            } else {
                View childAt = t8.getChildAt(c2597c.f9682e);
                m31255T(coordinatorLayout, t8, (-childAt.getBottom()) + (this.f9672n.f9684g ? C0400o0.m2221A(childAt) + t8.getTopInset() : Math.round(childAt.getHeight() * this.f9672n.f9683f)));
            }
            t8.m12285n();
            this.f9672n = null;
            mo12339K(C10875a.m42897c(mo12338I(), -t8.getTotalScrollRange(), 0));
            m12302B0(coordinatorLayout, t8, mo12338I(), 0, true);
            t8.m12284m(mo12338I());
            m12309Y(coordinatorLayout, t8);
            return zMo1858p;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0328f) t8.getLayoutParams())).height != -2) {
                return super.mo1859q(coordinatorLayout, t8, i10, i11, i12, i13);
            }
            coordinatorLayout.m1810J(t8, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public void mo1863u(CoordinatorLayout coordinatorLayout, @NonNull T t8, View view, int i10, int i11, int[] iArr, int i12) {
            T t10;
            int i13;
            int downNestedPreScrollRange;
            if (i11 == 0) {
                t10 = t8;
            } else {
                if (i11 < 0) {
                    i13 = -t8.getTotalScrollRange();
                    downNestedPreScrollRange = t8.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t8.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i14 = i13;
                int i15 = downNestedPreScrollRange;
                if (i14 != i15) {
                    t10 = t8;
                    iArr[1] = m31254S(coordinatorLayout, t10, i11, i14, i15);
                } else {
                    t10 = t8;
                }
            }
            if (t10.m12282k()) {
                t10.m12289r(t10.m12292u(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void mo1866x(CoordinatorLayout coordinatorLayout, @NonNull T t8, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            T t10;
            int i15;
            if (i13 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                t10 = t8;
                i15 = i13;
                iArr[1] = m31254S(coordinatorLayout2, t10, i15, -t8.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                t10 = t8;
                i15 = i13;
            }
            if (i15 == 0) {
                m12309Y(coordinatorLayout2, t10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void mo1840B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, Parcelable parcelable) {
            if (parcelable instanceof C2597c) {
                m12331w0((C2597c) parcelable, true);
                super.mo1840B(coordinatorLayout, t8, this.f9672n.m41866a());
            } else {
                super.mo1840B(coordinatorLayout, t8, parcelable);
                this.f9672n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Parcelable mo1841C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8) {
            Parcelable parcelableMo1841C = super.mo1841C(coordinatorLayout, t8);
            C2597c c2597cM12332x0 = m12332x0(parcelableMo1841C, t8);
            return c2597cM12332x0 == null ? parcelableMo1841C : c2597cM12332x0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, @NonNull View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t8.m12282k() || m12314d0(coordinatorLayout, t8, view));
            if (z10 && (valueAnimator = this.f9671m) != null) {
                valueAnimator.cancel();
            }
            this.f9673o = null;
            this.f9670l = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public void mo1845G(CoordinatorLayout coordinatorLayout, @NonNull T t8, View view, int i10) {
            if (this.f9670l == 0 || i10 == 1) {
                m12301A0(coordinatorLayout, t8);
                if (t8.m12282k()) {
                    t8.m12289r(t8.m12292u(view));
                }
            }
            this.f9673o = new WeakReference<>(view);
        }

        /* JADX INFO: renamed from: w0 */
        public void m12331w0(C2597c c2597c, boolean z10) {
            if (this.f9672n == null || z10) {
                this.f9672n = c2597c;
            }
        }

        /* JADX INFO: renamed from: x0 */
        public C2597c m12332x0(Parcelable parcelable, @NonNull T t8) {
            int iMo12338I = mo12338I();
            int childCount = t8.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t8.getChildAt(i10);
                int bottom = childAt.getBottom() + iMo12338I;
                if (childAt.getTop() + iMo12338I <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC10584a.f39539b;
                    }
                    C2597c c2597c = new C2597c(parcelable);
                    boolean z10 = iMo12338I == 0;
                    c2597c.f9681d = z10;
                    c2597c.f9680c = !z10 && (-iMo12338I) >= t8.getTotalScrollRange();
                    c2597c.f9682e = i10;
                    c2597c.f9684g = bottom == C0400o0.m2221A(childAt) + t8.getTopInset();
                    c2597c.f9683f = bottom / childAt.getHeight();
                    return c2597c;
                }
            }
            return null;
        }

        @Override // lc.AbstractC7532a
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public int mo12308U(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8, int i10, int i11, int i12) {
            CoordinatorLayout coordinatorLayout2;
            T t10;
            int iMo12306Q = mo12306Q();
            int i13 = 0;
            if (i11 == 0 || iMo12306Q < i11 || iMo12306Q > i12) {
                coordinatorLayout2 = coordinatorLayout;
                t10 = t8;
                this.f9669k = 0;
            } else {
                int iM42897c = C10875a.m42897c(i10, i11, i12);
                if (iMo12306Q != iM42897c) {
                    int iM12321m0 = t8.m12278g() ? m12321m0(t8, iM42897c) : iM42897c;
                    boolean zMo12339K = mo12339K(iM12321m0);
                    int i14 = iMo12306Q - iM42897c;
                    this.f9669k = iM42897c - iM12321m0;
                    if (zMo12339K) {
                        while (i13 < t8.getChildCount()) {
                            C2601d c2601d = (C2601d) t8.getChildAt(i13).getLayoutParams();
                            AbstractC2599b abstractC2599bM12351b = c2601d.m12351b();
                            if (abstractC2599bM12351b != null && (c2601d.m12352c() & 1) != 0) {
                                abstractC2599bM12351b.mo12348a(t8, t8.getChildAt(i13), mo12338I());
                            }
                            i13++;
                        }
                    }
                    if (!zMo12339K && t8.m12278g()) {
                        coordinatorLayout.m1823f(t8);
                    }
                    t8.m12284m(mo12338I());
                    coordinatorLayout2 = coordinatorLayout;
                    t10 = t8;
                    m12302B0(coordinatorLayout2, t10, iM42897c, iM42897c < iMo12306Q ? -1 : 1, false);
                    i13 = i14;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    t10 = t8;
                }
            }
            m12309Y(coordinatorLayout2, t10);
            return i13;
        }

        /* JADX INFO: renamed from: z0 */
        public final boolean m12334z0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t8) {
            List<View> listM1830s = coordinatorLayout.m1830s(t8);
            int size = listM1830s.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.AbstractC0325c abstractC0325cM1874f = ((CoordinatorLayout.C0328f) listM1830s.get(i10).getLayoutParams()).m1874f();
                if (abstractC0325cM1874f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) abstractC0325cM1874f).m31259O() != 0;
                }
            }
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        public static class C2597c extends AbstractC10584a {
            public static final Parcelable.Creator<C2597c> CREATOR = new a();

            /* JADX INFO: renamed from: c */
            public boolean f9680c;

            /* JADX INFO: renamed from: d */
            public boolean f9681d;

            /* JADX INFO: renamed from: e */
            public int f9682e;

            /* JADX INFO: renamed from: f */
            public float f9683f;

            /* JADX INFO: renamed from: g */
            public boolean f9684g;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c$a */
            public class a implements Parcelable.ClassLoaderCreator<C2597c> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public C2597c createFromParcel(@NonNull Parcel parcel) {
                    return new C2597c(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                @NonNull
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public C2597c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                    return new C2597c(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @NonNull
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public C2597c[] newArray(int i10) {
                    return new C2597c[i10];
                }
            }

            public C2597c(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f9680c = parcel.readByte() != 0;
                this.f9681d = parcel.readByte() != 0;
                this.f9682e = parcel.readInt();
                this.f9683f = parcel.readFloat();
                this.f9684g = parcel.readByte() != 0;
            }

            @Override // p407r3.AbstractC10584a, android.os.Parcelable
            public void writeToParcel(@NonNull Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f9680c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f9681d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f9682e);
                parcel.writeFloat(this.f9683f);
                parcel.writeByte(this.f9684g ? (byte) 1 : (byte) 0);
            }

            public C2597c(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // lc.AbstractC7532a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo1846H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.mo1846H(coordinatorLayout, view, motionEvent);
        }

        @Override // lc.C7534c
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ int mo12338I() {
            return super.mo12338I();
        }

        @Override // lc.C7534c
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ boolean mo12339K(int i10) {
            return super.mo12339K(i10);
        }

        @Override // lc.AbstractC7532a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: o */
        public /* bridge */ /* synthetic */ boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.mo1857o(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10) {
            return super.mo1858p(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.mo1859q(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ void mo1863u(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.mo1863u(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ void mo1866x(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.mo1866x(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: s0 */
        public /* bridge */ /* synthetic */ void mo1840B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo1840B(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: t0 */
        public /* bridge */ /* synthetic */ Parcelable mo1841C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout) {
            return super.mo1841C(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: u0 */
        public /* bridge */ /* synthetic */ boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, View view2, int i10, int i11) {
            return super.mo1843E(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: v0 */
        public /* bridge */ /* synthetic */ void mo1845G(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10) {
            super.mo1845G(coordinatorLayout, appBarLayout, view, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC7533b {
        public ScrollingViewBehavior() {
        }

        /* JADX INFO: renamed from: V */
        public static int m12340V(@NonNull AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0325c abstractC0325cM1874f = ((CoordinatorLayout.C0328f) appBarLayout.getLayoutParams()).m1874f();
            if (abstractC0325cM1874f instanceof BaseBehavior) {
                return ((BaseBehavior) abstractC0325cM1874f).mo12306Q();
            }
            return 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: A */
        public boolean mo1839A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z10) {
            AppBarLayout appBarLayoutMo12341L = mo12341L(coordinatorLayout.m1829r(view));
            if (appBarLayoutMo12341L != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f28765d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutMo12341L.m12286o(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // lc.AbstractC7533b
        /* JADX INFO: renamed from: N */
        public float mo12342N(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM12340V = m12340V(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM12340V > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM12340V / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // lc.AbstractC7533b
        /* JADX INFO: renamed from: P */
        public int mo12343P(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo12343P(view);
        }

        @Override // lc.AbstractC7533b
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo12341L(@NonNull List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: W */
        public final void m12345W(@NonNull View view, @NonNull View view2) {
            CoordinatorLayout.AbstractC0325c abstractC0325cM1874f = ((CoordinatorLayout.C0328f) view2.getLayoutParams()).m1874f();
            if (abstractC0325cM1874f instanceof BaseBehavior) {
                C0400o0.m2255X(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC0325cM1874f).f9669k) + m31260Q()) - m31258M(view2));
            }
        }

        /* JADX INFO: renamed from: X */
        public final void m12346X(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m12282k()) {
                    appBarLayout.m12289r(appBarLayout.m12292u(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: i */
        public boolean mo1851i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: l */
        public boolean mo1854l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            m12345W(view, view2);
            m12346X(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: m */
        public void mo1855m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                C0400o0.m2283m0(coordinatorLayout, null);
            }
        }

        @Override // lc.C7534c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: p */
        public /* bridge */ /* synthetic */ boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            return super.mo1858p(coordinatorLayout, view, i10);
        }

        @Override // lc.AbstractC7533b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, int i13) {
            return super.mo1859q(coordinatorLayout, view, i10, i11, i12, i13);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26830e5);
            m31261S(typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26839f5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$a */
    public interface InterfaceC2598a<T extends AppBarLayout> {
        /* JADX INFO: renamed from: a */
        void m12347a(T t8, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$b */
    public static abstract class AbstractC2599b {
        /* JADX INFO: renamed from: a */
        public abstract void mo12348a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f10);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$c */
    public static class C2600c extends AbstractC2599b {

        /* JADX INFO: renamed from: a */
        public final Rect f9685a = new Rect();

        /* JADX INFO: renamed from: b */
        public final Rect f9686b = new Rect();

        /* JADX INFO: renamed from: b */
        public static void m12349b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC2599b
        /* JADX INFO: renamed from: a */
        public void mo12348a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f10) {
            m12349b(this.f9685a, appBarLayout, view);
            float fAbs = this.f9685a.top - Math.abs(f10);
            if (fAbs > 0.0f) {
                C0400o0.m2297t0(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float fM42896b = 1.0f - C10875a.m42896b(Math.abs(fAbs / this.f9685a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f9685a.height() * 0.3f) * (1.0f - (fM42896b * fM42896b)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f9686b);
            this.f9686b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f9686b.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            C0400o0.m2297t0(view, this.f9686b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12272a() {
        WeakReference<View> weakReference = this.f9658n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f9658n = null;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m12273b() {
        Drawable drawable = this.f9665u;
        if (drawable instanceof C6502g) {
            return Integer.valueOf(((C6502g) drawable).m27669A());
        }
        ColorStateList colorStateListM49118g = C12832c.m49118g(drawable);
        if (colorStateListM49118g != null) {
            return Integer.valueOf(colorStateListM49118g.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final View m12274c(View view) {
        int i10;
        if (this.f9658n == null && (i10 = this.f9657m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f9657m);
            }
            if (viewFindViewById != null) {
                this.f9658n = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f9658n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2601d;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2601d generateDefaultLayoutParams() {
        return new C2601d(-1, -2);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (m12291t()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f9645a);
            this.f9665u.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f9665u;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C2601d generateLayoutParams(AttributeSet attributeSet) {
        return new C2601d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2601d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new C2601d((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2601d((ViewGroup.MarginLayoutParams) layoutParams) : new C2601d(layoutParams);
    }

    /* JADX INFO: renamed from: g */
    public boolean m12278g() {
        return this.f9649e;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0324b
    @NonNull
    public CoordinatorLayout.AbstractC0325c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f9668x = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iM2221A;
        int i10 = this.f9647c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c2601d.f9687a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) c2601d).topMargin + ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                    if ((i12 & 8) != 0) {
                        iM2221A = C0400o0.m2221A(childAt);
                    } else {
                        if ((i12 & 2) != 0) {
                            iM2221A = measuredHeight - C0400o0.m2221A(childAt);
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0 && C0400o0.m2302w(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i11 += iMin;
                    }
                    iMin = i13 + iM2221A;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f9647c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f9648d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iM2221A = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c2601d).topMargin + ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                int i12 = c2601d.f9687a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iM2221A += measuredHeight;
                if ((i12 & 2) != 0) {
                    iM2221A -= C0400o0.m2221A(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM2221A);
        this.f9648d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f9657m;
    }

    public C6502g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C6502g) {
            return (C6502g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM2221A = C0400o0.m2221A(this);
        if (iM2221A == 0) {
            int childCount = getChildCount();
            iM2221A = childCount >= 1 ? C0400o0.m2221A(getChildAt(childCount - 1)) : 0;
            if (iM2221A == 0) {
                return getHeight() / 3;
            }
        }
        return (iM2221A * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f9650f;
    }

    public Drawable getStatusBarForeground() {
        return this.f9665u;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f9651g;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.getSystemWindowInsetTop();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f9646b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iM2221A = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C2601d c2601d = (C2601d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c2601d.f9687a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iM2221A += measuredHeight + ((LinearLayout.LayoutParams) c2601d).topMargin + ((LinearLayout.LayoutParams) c2601d).bottomMargin;
                if (i11 == 0 && C0400o0.m2302w(childAt)) {
                    iM2221A -= getTopInset();
                }
                if ((i12 & 2) != 0) {
                    iM2221A -= C0400o0.m2221A(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM2221A);
        this.f9646b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12279h() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((C2601d) getChildAt(i10).getLayoutParams()).m12354e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public boolean m12280i() {
        return getTotalScrollRange() != 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m12281j() {
        Behavior behavior = this.f9668x;
        BaseBehavior.C2597c c2597cM12332x0 = (behavior == null || this.f9646b == -1 || this.f9650f != 0) ? null : behavior.m12332x0(AbstractC10584a.f39539b, this);
        this.f9646b = -1;
        this.f9647c = -1;
        this.f9648d = -1;
        if (c2597cM12332x0 != null) {
            this.f9668x.m12331w0(c2597cM12332x0, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m12282k() {
        return this.f9656l;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m12283l() {
        return getBackground() instanceof C6502g;
    }

    /* JADX INFO: renamed from: m */
    public void m12284m(int i10) {
        this.f9645a = i10;
        if (!willNotDraw()) {
            C0400o0.m2265d0(this);
        }
        List<InterfaceC2598a> list = this.f9652h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC2598a interfaceC2598a = this.f9652h.get(i11);
                if (interfaceC2598a != null) {
                    interfaceC2598a.m12347a(this, i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m12285n() {
        this.f9650f = 0;
    }

    /* JADX INFO: renamed from: o */
    public void m12286o(boolean z10, boolean z11) {
        m12287p(z10, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27734e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (this.f9664t == null) {
            this.f9664t = new int[4];
        }
        int[] iArr = this.f9664t;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f9654j;
        int i11 = C6833b.f26306c0;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.f9655k) ? C6833b.f26308d0 : -C6833b.f26308d0;
        int i12 = C6833b.f26299Y;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.f9655k) ? C6833b.f26298X : -C6833b.f26298X;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12272a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (C0400o0.m2302w(this) && m12293v()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C0400o0.m2255X(getChildAt(childCount), topInset);
            }
        }
        m12281j();
        this.f9649e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((C2601d) getChildAt(i14).getLayoutParams()).m12353d() != null) {
                this.f9649e = true;
                break;
            }
        }
        Drawable drawable = this.f9665u;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f9653i) {
            return;
        }
        if (!this.f9656l && !m12279h()) {
            z11 = false;
        }
        m12288q(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && C0400o0.m2302w(this) && m12293v()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C10875a.m42897c(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m12281j();
    }

    /* JADX INFO: renamed from: p */
    public final void m12287p(boolean z10, boolean z11, boolean z12) {
        this.f9650f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m12288q(boolean z10) {
        if (this.f9654j == z10) {
            return false;
        }
        this.f9654j = z10;
        refreshDrawableState();
        return true;
    }

    /* JADX INFO: renamed from: r */
    public boolean m12289r(boolean z10) {
        return m12290s(z10, !this.f9653i);
    }

    /* JADX INFO: renamed from: s */
    public boolean m12290s(boolean z10, boolean z11) {
        if (!z11 || this.f9655k == z10) {
            return false;
        }
        this.f9655k = z10;
        refreshDrawableState();
        if (!m12283l()) {
            return true;
        }
        if (this.f9659o) {
            m12294w(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f9656l) {
            return true;
        }
        m12294w(z10 ? 0.0f : this.f9667w, z10 ? this.f9667w : 0.0f);
        return true;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C6503h.m27733d(this, f10);
    }

    public void setExpanded(boolean z10) {
        m12286o(z10, C0400o0.m2249R(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.f9656l = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f9657m = -1;
        if (view == null) {
            m12272a();
        } else {
            this.f9658n = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f9657m = i10;
        m12272a();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f9653i = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f9665u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f9665u = drawable != null ? drawable.mutate() : null;
            this.f9666v = m12273b();
            Drawable drawable3 = this.f9665u;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f9665u.setState(getDrawableState());
                }
                C10220a.m40950m(this.f9665u, C0400o0.m2308z(this));
                this.f9665u.setVisible(getVisibility() == 0, false);
                this.f9665u.setCallback(this);
            }
            m12295x();
            C0400o0.m2265d0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(C6936a.m29095b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        C7536e.m31267a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f9665u;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m12291t() {
        return this.f9665u != null && getTopInset() > 0;
    }

    /* JADX INFO: renamed from: u */
    public boolean m12292u(View view) {
        View viewM12274c = m12274c(view);
        if (viewM12274c != null) {
            view = viewM12274c;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m12293v() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !C0400o0.m2302w(childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f9665u;
    }

    /* JADX INFO: renamed from: w */
    public final void m12294w(float f10, float f11) {
        ValueAnimator valueAnimator = this.f9660p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f9660p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f9662r);
        this.f9660p.setInterpolator(this.f9663s);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f9661q;
        if (animatorUpdateListener != null) {
            this.f9660p.addUpdateListener(animatorUpdateListener);
        }
        this.f9660p.start();
    }

    /* JADX INFO: renamed from: x */
    public final void m12295x() {
        setWillNotDraw(!m12291t());
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$d */
    public static class C2601d extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f9687a;

        /* JADX INFO: renamed from: b */
        public AbstractC2599b f9688b;

        /* JADX INFO: renamed from: c */
        public Interpolator f9689c;

        public C2601d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9687a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26896m);
            this.f9687a = typedArrayObtainStyledAttributes.getInt(C6842k.f26914o, 0);
            m12355f(typedArrayObtainStyledAttributes.getInt(C6842k.f26905n, 0));
            if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26923p)) {
                this.f9689c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26923p, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2599b m12350a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new C2600c();
        }

        /* JADX INFO: renamed from: b */
        public AbstractC2599b m12351b() {
            return this.f9688b;
        }

        /* JADX INFO: renamed from: c */
        public int m12352c() {
            return this.f9687a;
        }

        /* JADX INFO: renamed from: d */
        public Interpolator m12353d() {
            return this.f9689c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m12354e() {
            int i10 = this.f9687a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        /* JADX INFO: renamed from: f */
        public void m12355f(int i10) {
            this.f9688b = m12350a(i10);
        }

        /* JADX INFO: renamed from: g */
        public void m12356g(int i10) {
            this.f9687a = i10;
        }

        public C2601d(int i10, int i11) {
            super(i10, i11);
            this.f9687a = 1;
        }

        public C2601d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9687a = 1;
        }

        public C2601d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9687a = 1;
        }

        public C2601d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9687a = 1;
        }
    }
}

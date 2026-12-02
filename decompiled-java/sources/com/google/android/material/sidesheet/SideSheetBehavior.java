package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import com.google.android.material.sidesheet.SideSheetBehavior;
import id.C6502g;
import id.C6506k;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p074dd.C3706g;
import p074dd.InterfaceC3701b;
import p089e.BackEventCompat;
import p129fd.C5155c;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p218jd.AbstractC6846d;
import p218jd.AbstractC6852j;
import p218jd.C6843a;
import p218jd.C6844b;
import p218jd.C6847e;
import p245kc.C7098a;
import p407r3.AbstractC10584a;
import p435s2.C10875a;
import p436s3.C10878c;
import p580y2.C13038p;
import p580y2.InterfaceC13041s;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0325c<V> implements InterfaceC3701b {

    /* JADX INFO: renamed from: a */
    public AbstractC6846d f10492a;

    /* JADX INFO: renamed from: b */
    public float f10493b;

    /* JADX INFO: renamed from: c */
    public C6502g f10494c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f10495d;

    /* JADX INFO: renamed from: e */
    public C6506k f10496e;

    /* JADX INFO: renamed from: f */
    public final SideSheetBehavior<V>.C2697d f10497f;

    /* JADX INFO: renamed from: g */
    public float f10498g;

    /* JADX INFO: renamed from: h */
    public boolean f10499h;

    /* JADX INFO: renamed from: i */
    public int f10500i;

    /* JADX INFO: renamed from: j */
    public int f10501j;

    /* JADX INFO: renamed from: k */
    public C10878c f10502k;

    /* JADX INFO: renamed from: l */
    public boolean f10503l;

    /* JADX INFO: renamed from: m */
    public float f10504m;

    /* JADX INFO: renamed from: n */
    public int f10505n;

    /* JADX INFO: renamed from: o */
    public int f10506o;

    /* JADX INFO: renamed from: p */
    public int f10507p;

    /* JADX INFO: renamed from: q */
    public int f10508q;

    /* JADX INFO: renamed from: r */
    public WeakReference<V> f10509r;

    /* JADX INFO: renamed from: s */
    public WeakReference<View> f10510s;

    /* JADX INFO: renamed from: t */
    public int f10511t;

    /* JADX INFO: renamed from: u */
    public VelocityTracker f10512u;

    /* JADX INFO: renamed from: v */
    public C3706g f10513v;

    /* JADX INFO: renamed from: w */
    public int f10514w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public final Set<AbstractC6852j> f10515x;

    /* JADX INFO: renamed from: y */
    public final C10878c.c f10516y;

    /* JADX INFO: renamed from: z */
    public static final int f10491z = C6840i.f26520w;

    /* JADX INFO: renamed from: A */
    public static final int f10490A = C6841j.f26538n;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    public class C2694a extends C10878c.c {
        public C2694a() {
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: a */
        public int mo12385a(@NonNull View view, int i10, int i11) {
            return C10875a.m42897c(i10, SideSheetBehavior.this.f10492a.mo28806g(), SideSheetBehavior.this.f10492a.mo28805f());
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: b */
        public int mo12386b(@NonNull View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: d */
        public int mo12387d(@NonNull View view) {
            return SideSheetBehavior.this.f10505n + SideSheetBehavior.this.m13314k0();
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: j */
        public void mo12389j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f10499h) {
                SideSheetBehavior.this.m13294G0(1);
            }
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: k */
        public void mo12390k(@NonNull View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM13309f0 = SideSheetBehavior.this.m13309f0();
            if (viewM13309f0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM13309f0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f10492a.mo28815p(marginLayoutParams, view.getLeft(), view.getRight());
                viewM13309f0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m13305a0(view, i10);
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: l */
        public void mo12391l(@NonNull View view, float f10, float f11) {
            int iM13303W = SideSheetBehavior.this.m13303W(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m13275L0(view, iM13303W, sideSheetBehavior.m13297K0());
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: m */
        public boolean mo12392m(@NonNull View view, int i10) {
            return (SideSheetBehavior.this.f10500i == 1 || SideSheetBehavior.this.f10509r == null || SideSheetBehavior.this.f10509r.get() != view) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    public class C2695b extends AnimatorListenerAdapter {
        public C2695b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.m13294G0(5);
            if (SideSheetBehavior.this.f10509r == null || SideSheetBehavior.this.f10509r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f10509r.get()).requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$d */
    public class C2697d {

        /* JADX INFO: renamed from: a */
        public int f10520a;

        /* JADX INFO: renamed from: b */
        public boolean f10521b;

        /* JADX INFO: renamed from: c */
        public final Runnable f10522c = new Runnable() { // from class: jd.i
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C2697d.m13332a(this.f27032a);
            }
        };

        public C2697d() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m13332a(C2697d c2697d) {
            c2697d.f10521b = false;
            if (SideSheetBehavior.this.f10502k != null && SideSheetBehavior.this.f10502k.m42972k(true)) {
                c2697d.m13333b(c2697d.f10520a);
            } else if (SideSheetBehavior.this.f10500i == 2) {
                SideSheetBehavior.this.m13294G0(c2697d.f10520a);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m13333b(int i10) {
            if (SideSheetBehavior.this.f10509r == null || SideSheetBehavior.this.f10509r.get() == null) {
                return;
            }
            this.f10520a = i10;
            if (this.f10521b) {
                return;
            }
            C0400o0.m2267e0((View) SideSheetBehavior.this.f10509r.get(), this.f10522c);
            this.f10521b = true;
        }
    }

    public SideSheetBehavior() {
        this.f10497f = new C2697d();
        this.f10499h = true;
        this.f10500i = 5;
        this.f10501j = 5;
        this.f10504m = 0.1f;
        this.f10511t = -1;
        this.f10515x = new LinkedHashSet();
        this.f10516y = new C2694a();
    }

    /* JADX INFO: renamed from: A0 */
    private void m13269A0(@NonNull V v8, Runnable runnable) {
        if (m13325v0(v8)) {
            v8.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: H0 */
    private boolean m13270H0() {
        if (this.f10502k != null) {
            return this.f10499h || this.f10500i == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ boolean m13271I(SideSheetBehavior sideSheetBehavior, int i10, View view, InterfaceC13041s.a aVar) {
        sideSheetBehavior.m13293F0(i10);
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m13272J(SideSheetBehavior sideSheetBehavior, int i10) {
        V v8 = sideSheetBehavior.f10509r.get();
        if (v8 != null) {
            sideSheetBehavior.m13275L0(v8, i10, false);
        }
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m13273K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f10492a.mo28814o(marginLayoutParams, C7098a.m29607c(i10, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public void m13275L0(View view, int i10, boolean z10) {
        if (!m13326w0(view, i10, z10)) {
            m13294G0(i10);
        } else {
            m13294G0(2);
            this.f10497f.m13333b(i10);
        }
    }

    /* JADX INFO: renamed from: M0 */
    private void m13277M0() {
        V v8;
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference == null || (v8 = weakReference.get()) == null) {
            return;
        }
        C0400o0.m2271g0(v8, 262144);
        C0400o0.m2271g0(v8, 1048576);
        if (this.f10500i != 5) {
            m13288y0(v8, C13038p.a.f47774y, 5);
        }
        if (this.f10500i != 3) {
            m13288y0(v8, C13038p.a.f47772w, 3);
        }
    }

    /* JADX INFO: renamed from: Y */
    private InterfaceC13041s m13285Y(final int i10) {
        return new InterfaceC13041s() { // from class: jd.g
            @Override // p580y2.InterfaceC13041s
            /* JADX INFO: renamed from: a */
            public final boolean mo4937a(View view, InterfaceC13041s.a aVar) {
                return SideSheetBehavior.m13271I(this.f27026a, i10, view, aVar);
            }
        };
    }

    /* JADX INFO: renamed from: Z */
    private void m13286Z(@NonNull Context context) {
        if (this.f10496e == null) {
            return;
        }
        C6502g c6502g = new C6502g(this.f10496e);
        this.f10494c = c6502g;
        c6502g.m27685Q(context);
        ColorStateList colorStateList = this.f10495d;
        if (colorStateList != null) {
            this.f10494c.m27694a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f10494c.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: c0 */
    private int m13287c0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: y0 */
    private void m13288y0(V v8, C13038p.a aVar, int i10) {
        C0400o0.m2275i0(v8, aVar, null, m13285Y(i10));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: B */
    public void mo1840B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull Parcelable parcelable) {
        C2696c c2696c = (C2696c) parcelable;
        if (c2696c.m41866a() != null) {
            super.mo1840B(coordinatorLayout, v8, c2696c.m41866a());
        }
        int i10 = c2696c.f10519c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f10500i = i10;
        this.f10501j = i10;
    }

    /* JADX INFO: renamed from: B0 */
    public void m13289B0(int i10) {
        this.f10511t = i10;
        m13304X();
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference != null) {
            V v8 = weakReference.get();
            if (i10 == -1 || !C0400o0.m2249R(v8)) {
                return;
            }
            v8.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    @NonNull
    /* JADX INFO: renamed from: C */
    public Parcelable mo1841C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
        return new C2696c(super.mo1841C(coordinatorLayout, v8), (SideSheetBehavior<?>) this);
    }

    /* JADX INFO: renamed from: C0 */
    public void m13290C0(boolean z10) {
        this.f10499h = z10;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m13291D0(int i10) {
        AbstractC6846d abstractC6846d = this.f10492a;
        if (abstractC6846d == null || abstractC6846d.mo28809j() != i10) {
            if (i10 == 0) {
                this.f10492a = new C6844b(this);
                if (this.f10496e == null || m13322s0()) {
                    return;
                }
                C6506k.b bVarM27758v = this.f10496e.m27758v();
                bVarM27758v.m27779E(0.0f).m27790w(0.0f);
                m13299O0(bVarM27758v.m27781m());
                return;
            }
            if (i10 == 1) {
                this.f10492a = new C6843a(this);
                if (this.f10496e == null || m13321r0()) {
                    return;
                }
                C6506k.b bVarM27758v2 = this.f10496e.m27758v();
                bVarM27758v2.m27775A(0.0f).m27786s(0.0f);
                m13299O0(bVarM27758v2.m27781m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m13292E0(@NonNull V v8, int i10) {
        m13291D0(C0389k.m2173b(((CoordinatorLayout.C0328f) v8.getLayoutParams()).f1943c, i10) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: F0 */
    public void m13293F0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference == null || weakReference.get() == null) {
            m13294G0(i10);
        } else {
            m13269A0(this.f10509r.get(), new Runnable() { // from class: jd.f
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m13272J(this.f27024a, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m13294G0(int i10) {
        V v8;
        if (this.f10500i == i10) {
            return;
        }
        this.f10500i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f10501j = i10;
        }
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference == null || (v8 = weakReference.get()) == null) {
            return;
        }
        m13300P0(v8);
        Iterator<AbstractC6852j> it = this.f10515x.iterator();
        while (it.hasNext()) {
            it.next().m28816a(v8, i10);
        }
        m13277M0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: H */
    public boolean mo1846H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        if (!v8.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f10500i == 1 && actionMasked == 0) {
            return true;
        }
        if (m13270H0()) {
            this.f10502k.m42985z(motionEvent);
        }
        if (actionMasked == 0) {
            m13328z0();
        }
        if (this.f10512u == null) {
            this.f10512u = VelocityTracker.obtain();
        }
        this.f10512u.addMovement(motionEvent);
        if (m13270H0() && actionMasked == 2 && !this.f10503l && m13323t0(motionEvent)) {
            this.f10502k.m42963b(v8, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f10503l;
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m13295I0(@NonNull View view, float f10) {
        return this.f10492a.mo28813n(view, f10);
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m13296J0(@NonNull V v8) {
        return (v8.isShown() || C0400o0.m2286o(v8) != null) && this.f10499h;
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m13297K0() {
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m13298N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v8 = this.f10509r.get();
        View viewM13309f0 = m13309f0();
        if (viewM13309f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM13309f0.getLayoutParams()) == null) {
            return;
        }
        this.f10492a.mo28814o(marginLayoutParams, (int) ((this.f10505n * v8.getScaleX()) + this.f10508q));
        viewM13309f0.requestLayout();
    }

    /* JADX INFO: renamed from: O0 */
    public final void m13299O0(@NonNull C6506k c6506k) {
        C6502g c6502g = this.f10494c;
        if (c6502g != null) {
            c6502g.setShapeAppearanceModel(c6506k);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m13300P0(@NonNull View view) {
        int i10 = this.f10500i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: U */
    public final int m13301U(int i10, V v8) {
        int i11 = this.f10500i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f10492a.mo28807h(v8);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f10492a.mo28804e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f10500i);
    }

    /* JADX INFO: renamed from: V */
    public final float m13302V(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: renamed from: W */
    public final int m13303W(@NonNull View view, float f10, float f11) {
        if (m13324u0(f10)) {
            return 3;
        }
        if (m13295I0(view, f10)) {
            return (this.f10492a.mo28812m(f10, f11) || this.f10492a.mo28811l(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && C6847e.m28818a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m13310g0()) < Math.abs(left - this.f10492a.mo28804e()) ? 3 : 5;
    }

    /* JADX INFO: renamed from: X */
    public final void m13304X() {
        WeakReference<View> weakReference = this.f10510s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f10510s = null;
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: a */
    public void mo12498a(@NonNull BackEventCompat backEventCompat) {
        C3706g c3706g = this.f10513v;
        if (c3706g == null) {
            return;
        }
        c3706g.m19251l(backEventCompat, m13311h0());
        m13298N0();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13305a0(@NonNull View view, int i10) {
        if (this.f10515x.isEmpty()) {
            return;
        }
        float fMo28801b = this.f10492a.mo28801b(i10);
        Iterator<AbstractC6852j> it = this.f10515x.iterator();
        while (it.hasNext()) {
            it.next().m28817b(view, fMo28801b);
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: b */
    public void mo12500b() {
        C3706g c3706g = this.f10513v;
        if (c3706g == null) {
            return;
        }
        c3706g.m19245f();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m13306b0(View view) {
        if (C0400o0.m2286o(view) == null) {
            C0400o0.m2289p0(view, view.getResources().getString(f10491z));
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: c */
    public void mo12503c(@NonNull BackEventCompat backEventCompat) {
        C3706g c3706g = this.f10513v;
        if (c3706g == null) {
            return;
        }
        c3706g.m19249j(backEventCompat);
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: d */
    public void mo12506d() {
        C3706g c3706g = this.f10513v;
        if (c3706g == null) {
            return;
        }
        BackEventCompat backEventCompatM19227c = c3706g.m19227c();
        if (backEventCompatM19227c == null || Build.VERSION.SDK_INT < 34) {
            m13293F0(5);
        } else {
            this.f10513v.m19247h(backEventCompatM19227c, m13311h0(), new C2695b(), m13308e0());
        }
    }

    /* JADX INFO: renamed from: d0 */
    public int m13307d0() {
        return this.f10505n;
    }

    /* JADX INFO: renamed from: e0 */
    public final ValueAnimator.AnimatorUpdateListener m13308e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewM13309f0 = m13309f0();
        if (viewM13309f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM13309f0.getLayoutParams()) == null) {
            return null;
        }
        final int iMo28802c = this.f10492a.mo28802c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: jd.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.m13273K(this.f27028a, marginLayoutParams, iMo28802c, viewM13309f0, valueAnimator);
            }
        };
    }

    /* JADX INFO: renamed from: f0 */
    public View m13309f0() {
        WeakReference<View> weakReference = this.f10510s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public int m13310g0() {
        return this.f10492a.mo28803d();
    }

    /* JADX INFO: renamed from: h0 */
    public final int m13311h0() {
        AbstractC6846d abstractC6846d = this.f10492a;
        return (abstractC6846d == null || abstractC6846d.mo28809j() == 0) ? 5 : 3;
    }

    /* JADX INFO: renamed from: i0 */
    public float m13312i0() {
        return this.f10504m;
    }

    /* JADX INFO: renamed from: j0 */
    public float m13313j0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: k */
    public void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
        super.mo1853k(c0328f);
        this.f10509r = null;
        this.f10502k = null;
        this.f10513v = null;
    }

    /* JADX INFO: renamed from: k0 */
    public int m13314k0() {
        return this.f10508q;
    }

    /* JADX INFO: renamed from: l0 */
    public int m13315l0(int i10) {
        if (i10 == 3) {
            return m13310g0();
        }
        if (i10 == 5) {
            return this.f10492a.mo28804e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    /* JADX INFO: renamed from: m0 */
    public int m13316m0() {
        return this.f10507p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: n */
    public void mo1856n() {
        super.mo1856n();
        this.f10509r = null;
        this.f10502k = null;
        this.f10513v = null;
    }

    /* JADX INFO: renamed from: n0 */
    public int m13317n0() {
        return this.f10506o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: o */
    public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        C10878c c10878c;
        if (!m13296J0(v8)) {
            this.f10503l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m13328z0();
        }
        if (this.f10512u == null) {
            this.f10512u = VelocityTracker.obtain();
        }
        this.f10512u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f10514w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f10503l) {
            this.f10503l = false;
            return false;
        }
        return (this.f10503l || (c10878c = this.f10502k) == null || !c10878c.m42959G(motionEvent)) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public int m13318o0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        if (C0400o0.m2302w(coordinatorLayout) && !C0400o0.m2302w(v8)) {
            v8.setFitsSystemWindows(true);
        }
        if (this.f10509r == null) {
            this.f10509r = new WeakReference<>(v8);
            this.f10513v = new C3706g(v8);
            C6502g c6502g = this.f10494c;
            if (c6502g != null) {
                C0400o0.m2291q0(v8, c6502g);
                C6502g c6502g2 = this.f10494c;
                float fM2298u = this.f10498g;
                if (fM2298u == -1.0f) {
                    fM2298u = C0400o0.m2298u(v8);
                }
                c6502g2.m27693Z(fM2298u);
            } else {
                ColorStateList colorStateList = this.f10495d;
                if (colorStateList != null) {
                    C0400o0.m2293r0(v8, colorStateList);
                }
            }
            m13300P0(v8);
            m13277M0();
            if (C0400o0.m2304x(v8) == 0) {
                C0400o0.m2303w0(v8, 1);
            }
            m13306b0(v8);
        }
        m13292E0(v8, i10);
        if (this.f10502k == null) {
            this.f10502k = C10878c.m42952m(coordinatorLayout, this.f10516y);
        }
        int iMo28807h = this.f10492a.mo28807h(v8);
        coordinatorLayout.m1809I(v8, i10);
        this.f10506o = coordinatorLayout.getWidth();
        this.f10507p = this.f10492a.mo28808i(coordinatorLayout);
        this.f10505n = v8.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v8.getLayoutParams();
        this.f10508q = marginLayoutParams != null ? this.f10492a.mo28800a(marginLayoutParams) : 0;
        C0400o0.m2254W(v8, m13301U(iMo28807h, v8));
        m13327x0(coordinatorLayout);
        for (AbstractC6852j abstractC6852j : this.f10515x) {
            if (abstractC6852j instanceof AbstractC6852j) {
                abstractC6852j.m28819c(v8);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public C10878c m13319p0() {
        return this.f10502k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: q */
    public boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v8.getLayoutParams();
        v8.measure(m13287c0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), m13287c0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public final CoordinatorLayout.C0328f m13320q0() {
        V v8;
        WeakReference<V> weakReference = this.f10509r;
        if (weakReference == null || (v8 = weakReference.get()) == null || !(v8.getLayoutParams() instanceof CoordinatorLayout.C0328f)) {
            return null;
        }
        return (CoordinatorLayout.C0328f) v8.getLayoutParams();
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m13321r0() {
        CoordinatorLayout.C0328f c0328fM13320q0 = m13320q0();
        return c0328fM13320q0 != null && ((ViewGroup.MarginLayoutParams) c0328fM13320q0).leftMargin > 0;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m13322s0() {
        CoordinatorLayout.C0328f c0328fM13320q0 = m13320q0();
        return c0328fM13320q0 != null && ((ViewGroup.MarginLayoutParams) c0328fM13320q0).rightMargin > 0;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m13323t0(@NonNull MotionEvent motionEvent) {
        return m13270H0() && m13302V((float) this.f10514w, motionEvent.getX()) > ((float) this.f10502k.m42980u());
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m13324u0(float f10) {
        return this.f10492a.mo28810k(f10);
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m13325v0(@NonNull V v8) {
        ViewParent parent = v8.getParent();
        return parent != null && parent.isLayoutRequested() && C0400o0.m2248Q(v8);
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m13326w0(View view, int i10, boolean z10) {
        int iM13315l0 = m13315l0(i10);
        C10878c c10878cM13319p0 = m13319p0();
        if (c10878cM13319p0 == null) {
            return false;
        }
        if (z10) {
            return c10878cM13319p0.m42958F(iM13315l0, view.getTop());
        }
        return c10878cM13319p0.m42960H(view, iM13315l0, view.getTop());
    }

    /* JADX INFO: renamed from: x0 */
    public final void m13327x0(@NonNull CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f10510s != null || (i10 = this.f10511t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f10510s = new WeakReference<>(viewFindViewById);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m13328z0() {
        VelocityTracker velocityTracker = this.f10512u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10512u = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    public static class C2696c extends AbstractC10584a {
        public static final Parcelable.Creator<C2696c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public final int f10519c;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c$a */
        public class a implements Parcelable.ClassLoaderCreator<C2696c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2696c createFromParcel(@NonNull Parcel parcel) {
                return new C2696c(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2696c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2696c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2696c[] newArray(int i10) {
                return new C2696c[i10];
            }
        }

        public C2696c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10519c = parcel.readInt();
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10519c);
        }

        public C2696c(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f10519c = sideSheetBehavior.f10500i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10497f = new C2697d();
        this.f10499h = true;
        this.f10500i = 5;
        this.f10501j = 5;
        this.f10504m = 0.1f;
        this.f10511t = -1;
        this.f10515x = new LinkedHashSet();
        this.f10516y = new C2694a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26584D5);
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26602F5)) {
            this.f10495d = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26602F5);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26629I5)) {
            this.f10496e = C6506k.m27741e(context, attributeSet, 0, f10490A).m27781m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26620H5)) {
            m13289B0(typedArrayObtainStyledAttributes.getResourceId(C6842k.f26620H5, -1));
        }
        m13286Z(context);
        this.f10498g = typedArrayObtainStyledAttributes.getDimension(C6842k.f26593E5, -1.0f);
        m13290C0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26611G5, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f10493b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}

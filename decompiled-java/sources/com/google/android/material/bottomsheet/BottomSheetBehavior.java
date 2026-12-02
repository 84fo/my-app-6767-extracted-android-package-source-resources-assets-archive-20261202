package com.google.android.material.bottomsheet;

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
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import bd.C1203r;
import id.C6502g;
import id.C6506k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import nc.C8665a;
import p074dd.C3704e;
import p074dd.InterfaceC3701b;
import p089e.BackEventCompat;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p407r3.AbstractC10584a;
import p435s2.C10875a;
import p436s3.C10878c;
import p580y2.C13038p;
import p580y2.InterfaceC13041s;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0325c<V> implements InterfaceC3701b {

    /* JADX INFO: renamed from: i0 */
    public static final int f9775i0 = C6841j.f26531g;

    /* JADX INFO: renamed from: A */
    public boolean f9776A;

    /* JADX INFO: renamed from: B */
    public final BottomSheetBehavior<V>.C2625i f9777B;

    /* JADX INFO: renamed from: C */
    public ValueAnimator f9778C;

    /* JADX INFO: renamed from: D */
    public int f9779D;

    /* JADX INFO: renamed from: E */
    public int f9780E;

    /* JADX INFO: renamed from: F */
    public int f9781F;

    /* JADX INFO: renamed from: G */
    public float f9782G;

    /* JADX INFO: renamed from: H */
    public int f9783H;

    /* JADX INFO: renamed from: I */
    public float f9784I;

    /* JADX INFO: renamed from: J */
    public boolean f9785J;

    /* JADX INFO: renamed from: K */
    public boolean f9786K;

    /* JADX INFO: renamed from: L */
    public boolean f9787L;

    /* JADX INFO: renamed from: M */
    public int f9788M;

    /* JADX INFO: renamed from: N */
    public int f9789N;

    /* JADX INFO: renamed from: O */
    public C10878c f9790O;

    /* JADX INFO: renamed from: P */
    public boolean f9791P;

    /* JADX INFO: renamed from: Q */
    public int f9792Q;

    /* JADX INFO: renamed from: R */
    public boolean f9793R;

    /* JADX INFO: renamed from: S */
    public float f9794S;

    /* JADX INFO: renamed from: T */
    public int f9795T;

    /* JADX INFO: renamed from: U */
    public int f9796U;

    /* JADX INFO: renamed from: V */
    public int f9797V;

    /* JADX INFO: renamed from: W */
    public WeakReference<V> f9798W;

    /* JADX INFO: renamed from: X */
    public WeakReference<View> f9799X;

    /* JADX INFO: renamed from: Y */
    public WeakReference<View> f9800Y;

    /* JADX INFO: renamed from: Z */
    @NonNull
    public final ArrayList<AbstractC2623g> f9801Z;

    /* JADX INFO: renamed from: a */
    public int f9802a;

    /* JADX INFO: renamed from: a0 */
    public VelocityTracker f9803a0;

    /* JADX INFO: renamed from: b */
    public boolean f9804b;

    /* JADX INFO: renamed from: b0 */
    public C3704e f9805b0;

    /* JADX INFO: renamed from: c */
    public boolean f9806c;

    /* JADX INFO: renamed from: c0 */
    public int f9807c0;

    /* JADX INFO: renamed from: d */
    public float f9808d;

    /* JADX INFO: renamed from: d0 */
    public int f9809d0;

    /* JADX INFO: renamed from: e */
    public int f9810e;

    /* JADX INFO: renamed from: e0 */
    public boolean f9811e0;

    /* JADX INFO: renamed from: f */
    public int f9812f;

    /* JADX INFO: renamed from: f0 */
    public Map<View, Integer> f9813f0;

    /* JADX INFO: renamed from: g */
    public boolean f9814g;

    /* JADX INFO: renamed from: g0 */
    public final SparseIntArray f9815g0;

    /* JADX INFO: renamed from: h */
    public int f9816h;

    /* JADX INFO: renamed from: h0 */
    public final C10878c.c f9817h0;

    /* JADX INFO: renamed from: i */
    public int f9818i;

    /* JADX INFO: renamed from: j */
    public C6502g f9819j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f9820k;

    /* JADX INFO: renamed from: l */
    public int f9821l;

    /* JADX INFO: renamed from: m */
    public int f9822m;

    /* JADX INFO: renamed from: n */
    public int f9823n;

    /* JADX INFO: renamed from: o */
    public boolean f9824o;

    /* JADX INFO: renamed from: p */
    public boolean f9825p;

    /* JADX INFO: renamed from: q */
    public boolean f9826q;

    /* JADX INFO: renamed from: r */
    public boolean f9827r;

    /* JADX INFO: renamed from: s */
    public boolean f9828s;

    /* JADX INFO: renamed from: t */
    public boolean f9829t;

    /* JADX INFO: renamed from: u */
    public boolean f9830u;

    /* JADX INFO: renamed from: v */
    public boolean f9831v;

    /* JADX INFO: renamed from: w */
    public int f9832w;

    /* JADX INFO: renamed from: x */
    public int f9833x;

    /* JADX INFO: renamed from: y */
    public boolean f9834y;

    /* JADX INFO: renamed from: z */
    public C6506k f9835z;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    public class RunnableC2617a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f9836a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f9837b;

        public RunnableC2617a(View view, int i10) {
            this.f9836a = view;
            this.f9837b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m12514g1(this.f9836a, this.f9837b, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    public class C2618b extends AnimatorListenerAdapter {
        public C2618b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.m12496Y0(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.f9798W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.f9798W.get().requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    public class C2619c implements ValueAnimator.AnimatorUpdateListener {
        public C2619c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f9819j != null) {
                BottomSheetBehavior.this.f9819j.m27695b0(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    public class C2620d implements C1203r.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f9841a;

        public C2620d(boolean z10) {
            this.f9841a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // bd.C1203r.c
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo6608a(View view, WindowInsetsCompat windowInsetsCompat, C1203r.d dVar) {
            boolean z10;
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.mandatorySystemGestures());
            BottomSheetBehavior.this.f9833x = insets.top;
            boolean zM6601h = C1203r.m6601h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f9825p) {
                BottomSheetBehavior.this.f9832w = windowInsetsCompat.getSystemWindowInsetBottom();
                paddingBottom = dVar.f5025d + BottomSheetBehavior.this.f9832w;
            }
            if (BottomSheetBehavior.this.f9826q) {
                paddingLeft = (zM6601h ? dVar.f5024c : dVar.f5022a) + insets.left;
            }
            if (BottomSheetBehavior.this.f9827r) {
                paddingRight = (zM6601h ? dVar.f5022a : dVar.f5024c) + insets.right;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f9829t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = insets.left;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f9830u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = insets.right;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f9831v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = insets.top;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f9841a) {
                BottomSheetBehavior.this.f9823n = insets2.bottom;
            }
            if (!BottomSheetBehavior.this.f9825p && !this.f9841a) {
                return windowInsetsCompat;
            }
            BottomSheetBehavior.this.m12524l1(false);
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    public class C2621e extends C10878c.c {

        /* JADX INFO: renamed from: a */
        public long f9843a;

        public C2621e() {
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: a */
        public int mo12385a(@NonNull View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: b */
        public int mo12386b(@NonNull View view, int i10, int i11) {
            return C10875a.m42897c(i10, BottomSheetBehavior.this.m12530s0(), mo12538e(view));
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: e */
        public int mo12538e(@NonNull View view) {
            return BottomSheetBehavior.this.m12519j0() ? BottomSheetBehavior.this.f9797V : BottomSheetBehavior.this.f9783H;
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: j */
        public void mo12389j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f9787L) {
                BottomSheetBehavior.this.m12496Y0(1);
            }
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: k */
        public void mo12390k(@NonNull View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.m12527o0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: l */
        public void mo12391l(@NonNull View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f9785J && bottomSheetBehavior.m12508d1(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f9810e) || m12539n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f9804b || Math.abs(view.getTop() - BottomSheetBehavior.this.m12530s0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f9781F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f9804b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f9781F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f9783H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.m12510e1()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f9783H) || BottomSheetBehavior.this.m12510e1()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f9780E) < Math.abs(top - BottomSheetBehavior.this.f9783H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f9804b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f9781F) >= Math.abs(top2 - BottomSheetBehavior.this.f9783H) || BottomSheetBehavior.this.m12510e1()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f9804b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f9843a;
                if (BottomSheetBehavior.this.m12510e1()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.m12502b1(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f9797V)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f9781F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.m12514g1(view, i10, bottomSheetBehavior4.m12512f1());
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: m */
        public boolean mo12392m(@NonNull View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f9788M;
            if (i11 == 1 || bottomSheetBehavior.f9811e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f9807c0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f9800Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f9843a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f9798W;
            return weakReference2 != null && weakReference2.get() == view;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m12539n(@NonNull View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f9797V + bottomSheetBehavior.m12530s0()) / 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    public class C2622f implements InterfaceC13041s {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f9845a;

        public C2622f(int i10) {
            this.f9845a = i10;
        }

        @Override // p580y2.InterfaceC13041s
        /* JADX INFO: renamed from: a */
        public boolean mo4937a(@NonNull View view, InterfaceC13041s.a aVar) {
            BottomSheetBehavior.this.m12495X0(this.f9845a);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    public static abstract class AbstractC2623g {
        /* JADX INFO: renamed from: a */
        public void mo12540a(@NonNull View view) {
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo12541b(@NonNull View view, float f10);

        /* JADX INFO: renamed from: c */
        public abstract void mo12542c(@NonNull View view, int i10);
    }

    public BottomSheetBehavior() {
        this.f9802a = 0;
        this.f9804b = true;
        this.f9806c = false;
        this.f9821l = -1;
        this.f9822m = -1;
        this.f9777B = new C2625i(this, null);
        this.f9782G = 0.5f;
        this.f9784I = -1.0f;
        this.f9787L = true;
        this.f9788M = 4;
        this.f9789N = 4;
        this.f9794S = 0.1f;
        this.f9801Z = new ArrayList<>();
        this.f9809d0 = -1;
        this.f9815g0 = new SparseIntArray();
        this.f9817h0 = new C2621e();
    }

    /* JADX INFO: renamed from: H0 */
    private void m12452H0() {
        this.f9807c0 = -1;
        this.f9809d0 = -1;
        VelocityTracker velocityTracker = this.f9803a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9803a0 = null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: q0 */
    public static <V extends View> BottomSheetBehavior<V> m12472q0(@NonNull V v8) {
        ViewGroup.LayoutParams layoutParams = v8.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C0328f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.AbstractC0325c abstractC0325cM1874f = ((CoordinatorLayout.C0328f) layoutParams).m1874f();
        if (abstractC0325cM1874f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC0325cM1874f;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m12473A0() {
        return this.f9824o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: B */
    public void mo1840B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull Parcelable parcelable) {
        C2624h c2624h = (C2624h) parcelable;
        super.mo1840B(coordinatorLayout, v8, c2624h.m41866a());
        m12480I0(c2624h);
        int i10 = c2624h.f9847c;
        if (i10 == 1 || i10 == 2) {
            this.f9788M = 4;
            this.f9789N = 4;
        } else {
            this.f9788M = i10;
            this.f9789N = i10;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m12474B0() {
        return this.f9785J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    @NonNull
    /* JADX INFO: renamed from: C */
    public Parcelable mo1841C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
        return new C2624h(super.mo1841C(coordinatorLayout, v8), (BottomSheetBehavior<?>) this);
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m12475C0() {
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m12476D0(V v8) {
        ViewParent parent = v8.getParent();
        return parent != null && parent.isLayoutRequested() && C0400o0.m2248Q(v8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: E */
    public boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f9792Q = 0;
        this.f9793R = false;
        return (i10 & 2) != 0;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m12477E0() {
        return true;
    }

    /* JADX INFO: renamed from: F0 */
    public void m12478F0(@NonNull AbstractC2623g abstractC2623g) {
        this.f9801Z.remove(abstractC2623g);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: G */
    public void mo1845G(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (v8.getTop() == m12530s0()) {
            m12496Y0(3);
            return;
        }
        if (!m12477E0() || ((weakReference = this.f9800Y) != null && view == weakReference.get() && this.f9793R)) {
            if (this.f9792Q > 0) {
                if (!this.f9804b && v8.getTop() > this.f9781F) {
                    i11 = 6;
                }
            } else if (this.f9785J && m12508d1(v8, m12535x0())) {
                i11 = 5;
            } else if (this.f9792Q == 0) {
                int top = v8.getTop();
                if (!this.f9804b) {
                    int i12 = this.f9781F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f9783H)) {
                            if (m12510e1()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f9783H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f9780E) >= Math.abs(top - this.f9783H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f9804b) {
                    int top2 = v8.getTop();
                    if (Math.abs(top2 - this.f9781F) < Math.abs(top2 - this.f9783H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            m12514g1(v8, i11, false);
            this.f9793R = false;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m12479G0(View view, C13038p.a aVar, int i10) {
        C0400o0.m2275i0(view, aVar, null, m12523l0(i10));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: H */
    public boolean mo1846H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        if (!v8.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f9788M == 1 && actionMasked == 0) {
            return true;
        }
        if (m12505c1()) {
            this.f9790O.m42985z(motionEvent);
        }
        if (actionMasked == 0) {
            m12452H0();
        }
        if (this.f9803a0 == null) {
            this.f9803a0 = VelocityTracker.obtain();
        }
        this.f9803a0.addMovement(motionEvent);
        if (m12505c1() && actionMasked == 2 && !this.f9791P && Math.abs(this.f9809d0 - motionEvent.getY()) > this.f9790O.m42980u()) {
            this.f9790O.m42963b(v8, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f9791P;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m12480I0(@NonNull C2624h c2624h) {
        int i10 = this.f9802a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f9812f = c2624h.f9848d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f9804b = c2624h.f9849e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f9785J = c2624h.f9850f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f9786K = c2624h.f9851g;
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m12481J0(V v8, Runnable runnable) {
        if (m12476D0(v8)) {
            v8.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m12482K0(boolean z10) {
        this.f9787L = z10;
    }

    /* JADX INFO: renamed from: L0 */
    public void m12483L0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f9779D = i10;
        m12520j1(this.f9788M, true);
    }

    /* JADX INFO: renamed from: M0 */
    public void m12484M0(boolean z10) {
        if (this.f9804b == z10) {
            return;
        }
        this.f9804b = z10;
        if (this.f9798W != null) {
            m12507d0();
        }
        m12496Y0((this.f9804b && this.f9788M == 6) ? 3 : this.f9788M);
        m12520j1(this.f9788M, true);
        m12516h1();
    }

    /* JADX INFO: renamed from: N0 */
    public void m12485N0(boolean z10) {
        this.f9824o = z10;
    }

    /* JADX INFO: renamed from: O0 */
    public void m12486O0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f9782G = f10;
        if (this.f9798W != null) {
            m12511f0();
        }
    }

    /* JADX INFO: renamed from: P0 */
    public void m12487P0(boolean z10) {
        if (this.f9785J != z10) {
            this.f9785J = z10;
            if (!z10 && this.f9788M == 5) {
                m12495X0(4);
            }
            m12516h1();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public void m12488Q0(int i10) {
        this.f9822m = i10;
    }

    /* JADX INFO: renamed from: R0 */
    public void m12489R0(int i10) {
        this.f9821l = i10;
    }

    /* JADX INFO: renamed from: S0 */
    public void m12490S0(int i10) {
        m12491T0(i10, false);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m12491T0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f9814g) {
                return;
            } else {
                this.f9814g = true;
            }
        } else {
            if (!this.f9814g && this.f9812f == i10) {
                return;
            }
            this.f9814g = false;
            this.f9812f = Math.max(0, i10);
        }
        m12524l1(z10);
    }

    /* JADX INFO: renamed from: U0 */
    public void m12492U0(int i10) {
        this.f9802a = i10;
    }

    /* JADX INFO: renamed from: V0 */
    public void m12493V0(int i10) {
        this.f9810e = i10;
    }

    /* JADX INFO: renamed from: W0 */
    public void m12494W0(boolean z10) {
        this.f9786K = z10;
    }

    /* JADX INFO: renamed from: X0 */
    public void m12495X0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f9785J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f9804b && m12534w0(i10) <= this.f9780E) ? 3 : i10;
        WeakReference<V> weakReference = this.f9798W;
        if (weakReference == null || weakReference.get() == null) {
            m12496Y0(i10);
        } else {
            V v8 = this.f9798W.get();
            m12481J0(v8, new RunnableC2617a(v8, i11));
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public void m12496Y0(int i10) {
        V v8;
        if (this.f9788M == i10) {
            return;
        }
        this.f9788M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f9785J && i10 == 5)) {
            this.f9789N = i10;
        }
        WeakReference<V> weakReference = this.f9798W;
        if (weakReference == null || (v8 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            m12522k1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            m12522k1(false);
        }
        m12520j1(i10, true);
        for (int i11 = 0; i11 < this.f9801Z.size(); i11++) {
            this.f9801Z.get(i11).mo12542c(v8, i10);
        }
        m12516h1();
    }

    /* JADX INFO: renamed from: Z0 */
    public void m12497Z0(boolean z10) {
        this.f9806c = z10;
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: a */
    public void mo12498a(@NonNull BackEventCompat backEventCompat) {
        C3704e c3704e = this.f9805b0;
        if (c3704e == null) {
            return;
        }
        c3704e.m19244l(backEventCompat);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m12499a1(@NonNull View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || m12473A0() || this.f9814g) ? false : true;
        if (this.f9825p || this.f9826q || this.f9827r || this.f9829t || this.f9830u || this.f9831v || z10) {
            C1203r.m6596c(view, new C2620d(z10));
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: b */
    public void mo12500b() {
        C3704e c3704e = this.f9805b0;
        if (c3704e == null) {
            return;
        }
        c3704e.m19238f();
    }

    /* JADX INFO: renamed from: b0 */
    public final int m12501b0(View view, int i10, int i11) {
        return C0400o0.m2262c(view, view.getResources().getString(i10), m12523l0(i11));
    }

    /* JADX INFO: renamed from: b1 */
    public boolean m12502b1(long j10, float f10) {
        return false;
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: c */
    public void mo12503c(@NonNull BackEventCompat backEventCompat) {
        C3704e c3704e = this.f9805b0;
        if (c3704e == null) {
            return;
        }
        c3704e.m19242j(backEventCompat);
    }

    /* JADX INFO: renamed from: c0 */
    public void m12504c0(@NonNull AbstractC2623g abstractC2623g) {
        if (this.f9801Z.contains(abstractC2623g)) {
            return;
        }
        this.f9801Z.add(abstractC2623g);
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m12505c1() {
        if (this.f9790O != null) {
            return this.f9787L || this.f9788M == 1;
        }
        return false;
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: d */
    public void mo12506d() {
        C3704e c3704e = this.f9805b0;
        if (c3704e == null) {
            return;
        }
        BackEventCompat backEventCompatM19227c = c3704e.m19227c();
        if (backEventCompatM19227c == null || Build.VERSION.SDK_INT < 34) {
            m12495X0(this.f9785J ? 5 : 4);
        } else if (this.f9785J) {
            this.f9805b0.m19240h(backEventCompatM19227c, new C2618b());
        } else {
            this.f9805b0.m19241i(backEventCompatM19227c, null);
            m12495X0(4);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m12507d0() {
        int iM12515h0 = m12515h0();
        if (this.f9804b) {
            this.f9783H = Math.max(this.f9797V - iM12515h0, this.f9780E);
        } else {
            this.f9783H = this.f9797V - iM12515h0;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public boolean m12508d1(@NonNull View view, float f10) {
        if (this.f9786K) {
            return true;
        }
        if (m12475C0() && view.getTop() >= this.f9783H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f9794S)) - ((float) this.f9783H)) / ((float) m12515h0()) > 0.5f;
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    public final float m12509e0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m12510e1() {
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m12511f0() {
        this.f9781F = (int) (this.f9797V * (1.0f - this.f9782G));
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m12512f1() {
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public final float m12513g0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.f9819j == null || (weakReference = this.f9798W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v8 = this.f9798W.get();
        if (!m12536y0() || (rootWindowInsets = v8.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m12509e0(this.f9819j.m27678J(), rootWindowInsets.getRoundedCorner(0)), m12509e0(this.f9819j.m27679K(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: g1 */
    public final void m12514g1(View view, int i10, boolean z10) {
        int iM12534w0 = m12534w0(i10);
        C10878c c10878c = this.f9790O;
        if (c10878c == null || (!z10 ? c10878c.m42960H(view, view.getLeft(), iM12534w0) : c10878c.m42958F(view.getLeft(), iM12534w0))) {
            m12496Y0(i10);
            return;
        }
        m12496Y0(2);
        m12520j1(i10, true);
        this.f9777B.m12548c(i10);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m12515h0() {
        int i10;
        if (this.f9814g) {
            return Math.min(Math.max(this.f9816h, this.f9797V - ((this.f9796U * 9) / 16)), this.f9795T) + this.f9832w;
        }
        return (this.f9824o || this.f9825p || (i10 = this.f9823n) <= 0) ? this.f9812f + this.f9832w : Math.max(this.f9812f, i10 + this.f9818i);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m12516h1() {
        WeakReference<V> weakReference = this.f9798W;
        if (weakReference != null) {
            m12518i1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f9799X;
        if (weakReference2 != null) {
            m12518i1(weakReference2.get(), 1);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final float m12517i0(int i10) {
        float f10;
        float fM12530s0;
        int i11 = this.f9783H;
        if (i10 > i11 || i11 == m12530s0()) {
            int i12 = this.f9783H;
            f10 = i12 - i10;
            fM12530s0 = this.f9797V - i12;
        } else {
            int i13 = this.f9783H;
            f10 = i13 - i10;
            fM12530s0 = i13 - m12530s0();
        }
        return f10 / fM12530s0;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m12518i1(View view, int i10) {
        if (view == null) {
            return;
        }
        m12521k0(view, i10);
        if (!this.f9804b && this.f9788M != 6) {
            this.f9815g0.put(i10, m12501b0(view, C6840i.f26498a, 6));
        }
        if (this.f9785J && m12475C0() && this.f9788M != 5) {
            m12479G0(view, C13038p.a.f47774y, 5);
        }
        int i11 = this.f9788M;
        if (i11 == 3) {
            m12479G0(view, C13038p.a.f47773x, this.f9804b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            m12479G0(view, C13038p.a.f47772w, this.f9804b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            m12479G0(view, C13038p.a.f47773x, 4);
            m12479G0(view, C13038p.a.f47772w, 3);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m12519j0() {
        return m12474B0() && m12475C0();
    }

    /* JADX INFO: renamed from: j1 */
    public final void m12520j1(int i10, boolean z10) {
        boolean zM12537z0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f9776A == (zM12537z0 = m12537z0()) || this.f9819j == null) {
            return;
        }
        this.f9776A = zM12537z0;
        if (!z10 || (valueAnimator = this.f9778C) == null) {
            ValueAnimator valueAnimator2 = this.f9778C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f9778C.cancel();
            }
            this.f9819j.m27695b0(this.f9776A ? m12513g0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f9778C.reverse();
        } else {
            this.f9778C.setFloatValues(this.f9819j.m27725y(), zM12537z0 ? m12513g0() : 1.0f);
            this.f9778C.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: k */
    public void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
        super.mo1853k(c0328f);
        this.f9798W = null;
        this.f9790O = null;
        this.f9805b0 = null;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12521k0(View view, int i10) {
        if (view == null) {
            return;
        }
        C0400o0.m2271g0(view, 524288);
        C0400o0.m2271g0(view, 262144);
        C0400o0.m2271g0(view, 1048576);
        int i11 = this.f9815g0.get(i10, -1);
        if (i11 != -1) {
            C0400o0.m2271g0(view, i11);
            this.f9815g0.delete(i10);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final void m12522k1(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f9798W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f9813f0 != null) {
                    return;
                } else {
                    this.f9813f0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f9798W.get()) {
                    if (z10) {
                        this.f9813f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f9806c) {
                            C0400o0.m2303w0(childAt, 4);
                        }
                    } else if (this.f9806c && (map = this.f9813f0) != null && map.containsKey(childAt)) {
                        C0400o0.m2303w0(childAt, this.f9813f0.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.f9813f0 = null;
            } else if (this.f9806c) {
                this.f9798W.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC13041s m12523l0(int i10) {
        return new C2622f(i10);
    }

    /* JADX INFO: renamed from: l1 */
    public final void m12524l1(boolean z10) {
        V v8;
        if (this.f9798W != null) {
            m12507d0();
            if (this.f9788M != 4 || (v8 = this.f9798W.get()) == null) {
                return;
            }
            if (z10) {
                m12495X0(4);
            } else {
                v8.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m12525m0(@NonNull Context context) {
        if (this.f9835z == null) {
            return;
        }
        C6502g c6502g = new C6502g(this.f9835z);
        this.f9819j = c6502g;
        c6502g.m27685Q(context);
        ColorStateList colorStateList = this.f9820k;
        if (colorStateList != null) {
            this.f9819j.m27694a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f9819j.setTint(typedValue.data);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: n */
    public void mo1856n() {
        super.mo1856n();
        this.f9798W = null;
        this.f9790O = null;
        this.f9805b0 = null;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m12526n0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m12513g0(), 1.0f);
        this.f9778C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f9778C.addUpdateListener(new C2619c());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: o */
    public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        int i10;
        C10878c c10878c;
        if (!v8.isShown() || !this.f9787L) {
            this.f9791P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m12452H0();
        }
        if (this.f9803a0 == null) {
            this.f9803a0 = VelocityTracker.obtain();
        }
        this.f9803a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x5 = (int) motionEvent.getX();
            this.f9809d0 = (int) motionEvent.getY();
            if (this.f9788M != 2) {
                WeakReference<View> weakReference = this.f9800Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m1802B(view, x5, this.f9809d0)) {
                    this.f9807c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f9811e0 = true;
                }
            }
            this.f9791P = this.f9807c0 == -1 && !coordinatorLayout.m1802B(v8, x5, this.f9809d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f9811e0 = false;
            this.f9807c0 = -1;
            if (this.f9791P) {
                this.f9791P = false;
                return false;
            }
        }
        if (!this.f9791P && (c10878c = this.f9790O) != null && c10878c.m42959G(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f9800Y;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f9791P || this.f9788M == 1 || coordinatorLayout.m1802B(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f9790O == null || (i10 = this.f9809d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f9790O.m42980u())) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public void m12527o0(int i10) {
        V v8 = this.f9798W.get();
        if (v8 == null || this.f9801Z.isEmpty()) {
            return;
        }
        float fM12517i0 = m12517i0(i10);
        for (int i11 = 0; i11 < this.f9801Z.size(); i11++) {
            this.f9801Z.get(i11).mo12541b(v8, fM12517i0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        if (C0400o0.m2302w(coordinatorLayout) && !C0400o0.m2302w(v8)) {
            v8.setFitsSystemWindows(true);
        }
        if (this.f9798W == null) {
            this.f9816h = coordinatorLayout.getResources().getDimensionPixelSize(C6835d.f26372a);
            m12499a1(v8);
            C0400o0.m2236H0(v8, new C8665a(v8));
            this.f9798W = new WeakReference<>(v8);
            this.f9805b0 = new C3704e(v8);
            C6502g c6502g = this.f9819j;
            if (c6502g != null) {
                C0400o0.m2291q0(v8, c6502g);
                C6502g c6502g2 = this.f9819j;
                float fM2298u = this.f9784I;
                if (fM2298u == -1.0f) {
                    fM2298u = C0400o0.m2298u(v8);
                }
                c6502g2.m27693Z(fM2298u);
            } else {
                ColorStateList colorStateList = this.f9820k;
                if (colorStateList != null) {
                    C0400o0.m2293r0(v8, colorStateList);
                }
            }
            m12516h1();
            if (C0400o0.m2304x(v8) == 0) {
                C0400o0.m2303w0(v8, 1);
            }
        }
        if (this.f9790O == null) {
            this.f9790O = C10878c.m42952m(coordinatorLayout, this.f9817h0);
        }
        int top = v8.getTop();
        coordinatorLayout.m1809I(v8, i10);
        this.f9796U = coordinatorLayout.getWidth();
        this.f9797V = coordinatorLayout.getHeight();
        int height = v8.getHeight();
        this.f9795T = height;
        int iMin = this.f9797V;
        int i11 = iMin - height;
        int i12 = this.f9833x;
        if (i11 < i12) {
            if (this.f9828s) {
                int i13 = this.f9822m;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f9795T = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f9822m;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.f9795T = iMin2;
            }
        }
        this.f9780E = Math.max(0, this.f9797V - this.f9795T);
        m12511f0();
        m12507d0();
        int i15 = this.f9788M;
        if (i15 == 3) {
            C0400o0.m2255X(v8, m12530s0());
        } else if (i15 == 6) {
            C0400o0.m2255X(v8, this.f9781F);
        } else if (this.f9785J && i15 == 5) {
            C0400o0.m2255X(v8, this.f9797V);
        } else if (i15 == 4) {
            C0400o0.m2255X(v8, this.f9783H);
        } else if (i15 == 1 || i15 == 2) {
            C0400o0.m2255X(v8, top - v8.getTop());
        }
        m12520j1(this.f9788M, false);
        this.f9800Y = new WeakReference<>(m12528p0(v8));
        for (int i16 = 0; i16 < this.f9801Z.size(); i16++) {
            this.f9801Z.get(i16).mo12540a(v8);
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public View m12528p0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C0400o0.m2250S(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewM12528p0 = m12528p0(viewGroup.getChildAt(i10));
                if (viewM12528p0 != null) {
                    return viewM12528p0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: q */
    public boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v8.getLayoutParams();
        v8.measure(m12529r0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f9821l, marginLayoutParams.width), m12529r0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f9822m, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    public final int m12529r0(int i10, int i11, int i12, int i13) {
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

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: s */
    public boolean mo1861s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, float f10, float f11) {
        WeakReference<View> weakReference;
        return m12477E0() && (weakReference = this.f9800Y) != null && view == weakReference.get() && (this.f9788M != 3 || super.mo1861s(coordinatorLayout, v8, view, f10, f11));
    }

    /* JADX INFO: renamed from: s0 */
    public int m12530s0() {
        if (this.f9804b) {
            return this.f9780E;
        }
        return Math.max(this.f9779D, this.f9828s ? 0 : this.f9833x);
    }

    /* JADX INFO: renamed from: t0 */
    public C6502g m12531t0() {
        return this.f9819j;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: u */
    public void mo1863u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f9800Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!m12477E0() || view == view2) {
            int top = v8.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < m12530s0()) {
                    int iM12530s0 = top - m12530s0();
                    iArr[1] = iM12530s0;
                    C0400o0.m2255X(v8, -iM12530s0);
                    m12496Y0(3);
                } else {
                    if (!this.f9787L) {
                        return;
                    }
                    iArr[1] = i11;
                    C0400o0.m2255X(v8, -i11);
                    m12496Y0(1);
                }
            } else if (i11 < 0 && !view.canScrollVertically(-1)) {
                if (i13 > this.f9783H && !m12519j0()) {
                    int i14 = top - this.f9783H;
                    iArr[1] = i14;
                    C0400o0.m2255X(v8, -i14);
                    m12496Y0(4);
                } else {
                    if (!this.f9787L) {
                        return;
                    }
                    iArr[1] = i11;
                    C0400o0.m2255X(v8, -i11);
                    m12496Y0(1);
                }
            }
            m12527o0(v8.getTop());
            this.f9792Q = i11;
            this.f9793R = true;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public int m12532u0() {
        if (this.f9814g) {
            return -1;
        }
        return this.f9812f;
    }

    /* JADX INFO: renamed from: v0 */
    public int m12533v0() {
        return this.f9788M;
    }

    /* JADX INFO: renamed from: w0 */
    public final int m12534w0(int i10) {
        if (i10 == 3) {
            return m12530s0();
        }
        if (i10 == 4) {
            return this.f9783H;
        }
        if (i10 == 5) {
            return this.f9797V;
        }
        if (i10 == 6) {
            return this.f9781F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: x */
    public void mo1866x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
    }

    /* JADX INFO: renamed from: x0 */
    public final float m12535x0() {
        VelocityTracker velocityTracker = this.f9803a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f9808d);
        return this.f9803a0.getYVelocity(this.f9807c0);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m12536y0() {
        WeakReference<V> weakReference = this.f9798W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.f9798W.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m12537z0() {
        if (this.f9788M == 3) {
            return this.f9834y || m12536y0();
        }
        return false;
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$i */
    public class C2625i {

        /* JADX INFO: renamed from: a */
        public int f9852a;

        /* JADX INFO: renamed from: b */
        public boolean f9853b;

        /* JADX INFO: renamed from: c */
        public final Runnable f9854c;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$i$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2625i.this.f9853b = false;
                C10878c c10878c = BottomSheetBehavior.this.f9790O;
                if (c10878c != null && c10878c.m42972k(true)) {
                    C2625i c2625i = C2625i.this;
                    c2625i.m12548c(c2625i.f9852a);
                    return;
                }
                C2625i c2625i2 = C2625i.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f9788M == 2) {
                    bottomSheetBehavior.m12496Y0(c2625i2.f9852a);
                }
            }
        }

        public C2625i() {
            this.f9854c = new a();
        }

        /* JADX INFO: renamed from: c */
        public void m12548c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f9798W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f9852a = i10;
            if (this.f9853b) {
                return;
            }
            C0400o0.m2267e0(BottomSheetBehavior.this.f9798W.get(), this.f9854c);
            this.f9853b = true;
        }

        public /* synthetic */ C2625i(BottomSheetBehavior bottomSheetBehavior, RunnableC2617a runnableC2617a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    public static class C2624h extends AbstractC10584a {
        public static final Parcelable.Creator<C2624h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public final int f9847c;

        /* JADX INFO: renamed from: d */
        public int f9848d;

        /* JADX INFO: renamed from: e */
        public boolean f9849e;

        /* JADX INFO: renamed from: f */
        public boolean f9850f;

        /* JADX INFO: renamed from: g */
        public boolean f9851g;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h$a */
        public class a implements Parcelable.ClassLoaderCreator<C2624h> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2624h createFromParcel(@NonNull Parcel parcel) {
                return new C2624h(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2624h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2624h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2624h[] newArray(int i10) {
                return new C2624h[i10];
            }
        }

        public C2624h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9847c = parcel.readInt();
            this.f9848d = parcel.readInt();
            this.f9849e = parcel.readInt() == 1;
            this.f9850f = parcel.readInt() == 1;
            this.f9851g = parcel.readInt() == 1;
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f9847c);
            parcel.writeInt(this.f9848d);
            parcel.writeInt(this.f9849e ? 1 : 0);
            parcel.writeInt(this.f9850f ? 1 : 0);
            parcel.writeInt(this.f9851g ? 1 : 0);
        }

        public C2624h(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f9847c = bottomSheetBehavior.f9788M;
            this.f9848d = bottomSheetBehavior.f9812f;
            this.f9849e = bottomSheetBehavior.f9804b;
            this.f9850f = bottomSheetBehavior.f9785J;
            this.f9851g = bottomSheetBehavior.f9786K;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f9802a = 0;
        this.f9804b = true;
        this.f9806c = false;
        this.f9821l = -1;
        this.f9822m = -1;
        this.f9777B = new C2625i(this, null);
        this.f9782G = 0.5f;
        this.f9784I = -1.0f;
        this.f9787L = true;
        this.f9788M = 4;
        this.f9789N = 4;
        this.f9794S = 0.1f;
        this.f9801Z = new ArrayList<>();
        this.f9809d0 = -1;
        this.f9815g0 = new SparseIntArray();
        this.f9817h0 = new C2621e();
        this.f9818i = context.getResources().getDimensionPixelSize(C6835d.f26377c0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26632J);
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26668N)) {
            this.f9820k = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26668N);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26834f0)) {
            this.f9835z = C6506k.m27741e(context, attributeSet, C6833b.f26305c, f9775i0).m27781m();
        }
        m12525m0(context);
        m12526n0();
        this.f9784I = typedArrayObtainStyledAttributes.getDimension(C6842k.f26659M, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26641K)) {
            m12489R0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26641K, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26650L)) {
            m12488Q0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26650L, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(C6842k.f26722T);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            m12490S0(i10);
        } else {
            m12490S0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26722T, -1));
        }
        m12487P0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26713S, false));
        m12485N0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26758X, false));
        m12484M0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26695Q, true));
        m12494W0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26749W, false));
        m12482K0(typedArrayObtainStyledAttributes.getBoolean(C6842k.f26677O, true));
        m12492U0(typedArrayObtainStyledAttributes.getInt(C6842k.f26731U, 0));
        m12486O0(typedArrayObtainStyledAttributes.getFloat(C6842k.f26704R, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(C6842k.f26686P);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m12483L0(typedValuePeekValue2.data);
        } else {
            m12483L0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6842k.f26686P, 0));
        }
        m12493V0(typedArrayObtainStyledAttributes.getInt(C6842k.f26740V, 500));
        this.f9825p = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26796b0, false);
        this.f9826q = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26806c0, false);
        this.f9827r = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26816d0, false);
        this.f9828s = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26825e0, true);
        this.f9829t = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26767Y, false);
        this.f9830u = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26776Z, false);
        this.f9831v = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26786a0, false);
        this.f9834y = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26843g0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f9808d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}

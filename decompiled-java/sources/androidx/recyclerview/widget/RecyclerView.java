package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0380h;
import androidx.core.view.C0400o0;
import androidx.core.view.C0406r0;
import androidx.core.view.C0407s;
import androidx.core.view.C0411u;
import androidx.core.view.InterfaceC0378g0;
import androidx.core.view.InterfaceC0383i;
import androidx.core.view.InterfaceC0409t;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import p065d3.C3548e;
import p375q3.C10222a;
import p407r3.AbstractC10584a;
import p467u2.C11592o;
import p522w4.C12419a;
import p522w4.C12420b;
import p522w4.C12421c;
import p549x2.C12778g;
import p580y2.C13024b;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0378g0, InterfaceC0409t {

    /* JADX INFO: renamed from: F0 */
    public static boolean f3192F0 = false;

    /* JADX INFO: renamed from: G0 */
    public static boolean f3193G0 = false;

    /* JADX INFO: renamed from: H0 */
    public static final int[] f3194H0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: I0 */
    public static final float f3195I0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: J0 */
    public static final boolean f3196J0 = false;

    /* JADX INFO: renamed from: K0 */
    public static final boolean f3197K0 = true;

    /* JADX INFO: renamed from: L0 */
    public static final boolean f3198L0 = true;

    /* JADX INFO: renamed from: M0 */
    public static final Class<?>[] f3199M0;

    /* JADX INFO: renamed from: N0 */
    public static final Interpolator f3200N0;

    /* JADX INFO: renamed from: O0 */
    public static final C0754d0 f3201O0;

    /* JADX INFO: renamed from: A */
    public boolean f3202A;

    /* JADX INFO: renamed from: A0 */
    public int f3203A0;

    /* JADX INFO: renamed from: B */
    public int f3204B;

    /* JADX INFO: renamed from: B0 */
    public boolean f3205B0;

    /* JADX INFO: renamed from: C */
    public boolean f3206C;

    /* JADX INFO: renamed from: C0 */
    public final C0806u.b f3207C0;

    /* JADX INFO: renamed from: D */
    public final AccessibilityManager f3208D;

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC0383i f3209D0;

    /* JADX INFO: renamed from: E */
    public List<InterfaceC0772s> f3210E;

    /* JADX INFO: renamed from: E0 */
    public C0380h f3211E0;

    /* JADX INFO: renamed from: F */
    public boolean f3212F;

    /* JADX INFO: renamed from: G */
    public boolean f3213G;

    /* JADX INFO: renamed from: H */
    public int f3214H;

    /* JADX INFO: renamed from: I */
    public int f3215I;

    /* JADX INFO: renamed from: J */
    @NonNull
    public C0766m f3216J;

    /* JADX INFO: renamed from: K */
    public EdgeEffect f3217K;

    /* JADX INFO: renamed from: L */
    public EdgeEffect f3218L;

    /* JADX INFO: renamed from: M */
    public EdgeEffect f3219M;

    /* JADX INFO: renamed from: N */
    public EdgeEffect f3220N;

    /* JADX INFO: renamed from: O */
    public AbstractC0767n f3221O;

    /* JADX INFO: renamed from: P */
    public int f3222P;

    /* JADX INFO: renamed from: Q */
    public int f3223Q;

    /* JADX INFO: renamed from: R */
    public VelocityTracker f3224R;

    /* JADX INFO: renamed from: S */
    public int f3225S;

    /* JADX INFO: renamed from: T */
    public int f3226T;

    /* JADX INFO: renamed from: U */
    public int f3227U;

    /* JADX INFO: renamed from: V */
    public int f3228V;

    /* JADX INFO: renamed from: W */
    public int f3229W;

    /* JADX INFO: renamed from: a */
    public final float f3230a;

    /* JADX INFO: renamed from: a0 */
    public AbstractC0773t f3231a0;

    /* JADX INFO: renamed from: b */
    public final C0779z f3232b;

    /* JADX INFO: renamed from: b0 */
    public final int f3233b0;

    /* JADX INFO: renamed from: c */
    public final C0777x f3234c;

    /* JADX INFO: renamed from: c0 */
    public final int f3235c0;

    /* JADX INFO: renamed from: d */
    public C0748a0 f3236d;

    /* JADX INFO: renamed from: d0 */
    public float f3237d0;

    /* JADX INFO: renamed from: e */
    public C0786a f3238e;

    /* JADX INFO: renamed from: e0 */
    public float f3239e0;

    /* JADX INFO: renamed from: f */
    public C0790e f3240f;

    /* JADX INFO: renamed from: f0 */
    public boolean f3241f0;

    /* JADX INFO: renamed from: g */
    public final C0806u f3242g;

    /* JADX INFO: renamed from: g0 */
    public final RunnableC0758f0 f3243g0;

    /* JADX INFO: renamed from: h */
    public boolean f3244h;

    /* JADX INFO: renamed from: h0 */
    public RunnableC0795j f3245h0;

    /* JADX INFO: renamed from: i */
    public final Runnable f3246i;

    /* JADX INFO: renamed from: i0 */
    public RunnableC0795j.b f3247i0;

    /* JADX INFO: renamed from: j */
    public final Rect f3248j;

    /* JADX INFO: renamed from: j0 */
    public final C0752c0 f3249j0;

    /* JADX INFO: renamed from: k */
    public final Rect f3250k;

    /* JADX INFO: renamed from: k0 */
    public AbstractC0775v f3251k0;

    /* JADX INFO: renamed from: l */
    public final RectF f3252l;

    /* JADX INFO: renamed from: l0 */
    public List<AbstractC0775v> f3253l0;

    /* JADX INFO: renamed from: m */
    public AbstractC0761h f3254m;

    /* JADX INFO: renamed from: m0 */
    public boolean f3255m0;

    /* JADX INFO: renamed from: n */
    public AbstractC0770q f3256n;

    /* JADX INFO: renamed from: n0 */
    public boolean f3257n0;

    /* JADX INFO: renamed from: o */
    public InterfaceC0778y f3258o;

    /* JADX INFO: renamed from: o0 */
    public AbstractC0767n.b f3259o0;

    /* JADX INFO: renamed from: p */
    public final List<InterfaceC0778y> f3260p;

    /* JADX INFO: renamed from: p0 */
    public boolean f3261p0;

    /* JADX INFO: renamed from: q */
    public final ArrayList<AbstractC0769p> f3262q;

    /* JADX INFO: renamed from: q0 */
    public C0801p f3263q0;

    /* JADX INFO: renamed from: r */
    public final ArrayList<InterfaceC0774u> f3264r;

    /* JADX INFO: renamed from: r0 */
    public final int[] f3265r0;

    /* JADX INFO: renamed from: s */
    public InterfaceC0774u f3266s;

    /* JADX INFO: renamed from: s0 */
    public C0411u f3267s0;

    /* JADX INFO: renamed from: t */
    public boolean f3268t;

    /* JADX INFO: renamed from: t0 */
    public final int[] f3269t0;

    /* JADX INFO: renamed from: u */
    public boolean f3270u;

    /* JADX INFO: renamed from: u0 */
    public final int[] f3271u0;

    /* JADX INFO: renamed from: v */
    public boolean f3272v;

    /* JADX INFO: renamed from: v0 */
    public final int[] f3273v0;

    /* JADX INFO: renamed from: w */
    public boolean f3274w;

    /* JADX INFO: renamed from: w0 */
    public final List<AbstractC0760g0> f3275w0;

    /* JADX INFO: renamed from: x */
    public int f3276x;

    /* JADX INFO: renamed from: x0 */
    public Runnable f3277x0;

    /* JADX INFO: renamed from: y */
    public boolean f3278y;

    /* JADX INFO: renamed from: y0 */
    public boolean f3279y0;

    /* JADX INFO: renamed from: z */
    public boolean f3280z;

    /* JADX INFO: renamed from: z0 */
    public int f3281z0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a */
    public class RunnableC0747a implements Runnable {
        public RunnableC0747a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f3274w || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f3268t) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f3280z) {
                recyclerView2.f3278y = true;
            } else {
                recyclerView2.m3979A();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b */
    public class RunnableC0749b implements Runnable {
        public RunnableC0749b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0767n abstractC0767n = RecyclerView.this.f3221O;
            if (abstractC0767n != null) {
                abstractC0767n.mo4273u();
            }
            RecyclerView.this.f3261p0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    public static abstract class AbstractC0750b0 {

        /* JADX INFO: renamed from: b */
        public RecyclerView f3286b;

        /* JADX INFO: renamed from: c */
        public AbstractC0770q f3287c;

        /* JADX INFO: renamed from: d */
        public boolean f3288d;

        /* JADX INFO: renamed from: e */
        public boolean f3289e;

        /* JADX INFO: renamed from: f */
        public View f3290f;

        /* JADX INFO: renamed from: h */
        public boolean f3292h;

        /* JADX INFO: renamed from: a */
        public int f3285a = -1;

        /* JADX INFO: renamed from: g */
        public final a f3291g = new a(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b0$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f3293a;

            /* JADX INFO: renamed from: b */
            public int f3294b;

            /* JADX INFO: renamed from: c */
            public int f3295c;

            /* JADX INFO: renamed from: d */
            public int f3296d;

            /* JADX INFO: renamed from: e */
            public Interpolator f3297e;

            /* JADX INFO: renamed from: f */
            public boolean f3298f;

            /* JADX INFO: renamed from: g */
            public int f3299g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            /* JADX INFO: renamed from: a */
            public boolean m4129a() {
                return this.f3296d >= 0;
            }

            /* JADX INFO: renamed from: b */
            public void m4130b(int i10) {
                this.f3296d = i10;
            }

            /* JADX INFO: renamed from: c */
            public void m4131c(RecyclerView recyclerView) {
                int i10 = this.f3296d;
                if (i10 >= 0) {
                    this.f3296d = -1;
                    recyclerView.m3995F0(i10);
                    this.f3298f = false;
                } else {
                    if (!this.f3298f) {
                        this.f3299g = 0;
                        return;
                    }
                    m4133e();
                    recyclerView.f3243g0.m4160e(this.f3293a, this.f3294b, this.f3295c, this.f3297e);
                    int i11 = this.f3299g + 1;
                    this.f3299g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f3298f = false;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m4132d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f3293a = i10;
                this.f3294b = i11;
                this.f3295c = i12;
                this.f3297e = interpolator;
                this.f3298f = true;
            }

            /* JADX INFO: renamed from: e */
            public final void m4133e() {
                if (this.f3297e != null && this.f3295c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f3295c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f3296d = -1;
                this.f3298f = false;
                this.f3299g = 0;
                this.f3293a = i10;
                this.f3294b = i11;
                this.f3295c = i12;
                this.f3297e = interpolator;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b0$b */
        public interface b {
            /* JADX INFO: renamed from: c */
            PointF mo3920c(int i10);
        }

        /* JADX INFO: renamed from: a */
        public PointF mo4111a(int i10) {
            Object objM4115e = m4115e();
            if (objM4115e instanceof b) {
                return ((b) objM4115e).mo3920c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: b */
        public View m4112b(int i10) {
            return this.f3286b.f3256n.mo3897H(i10);
        }

        /* JADX INFO: renamed from: c */
        public int m4113c() {
            return this.f3286b.f3256n.m4317O();
        }

        /* JADX INFO: renamed from: d */
        public int m4114d(View view) {
            return this.f3286b.m4067l0(view);
        }

        /* JADX INFO: renamed from: e */
        public AbstractC0770q m4115e() {
            return this.f3287c;
        }

        /* JADX INFO: renamed from: f */
        public int m4116f() {
            return this.f3285a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m4117g() {
            return this.f3288d;
        }

        /* JADX INFO: renamed from: h */
        public boolean m4118h() {
            return this.f3289e;
        }

        /* JADX INFO: renamed from: i */
        public void m4119i(@NonNull PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: j */
        public void m4120j(int i10, int i11) {
            PointF pointFMo4111a;
            RecyclerView recyclerView = this.f3286b;
            if (this.f3285a == -1 || recyclerView == null) {
                m4128r();
            }
            if (this.f3288d && this.f3290f == null && this.f3287c != null && (pointFMo4111a = mo4111a(this.f3285a)) != null) {
                float f10 = pointFMo4111a.x;
                if (f10 != 0.0f || pointFMo4111a.y != 0.0f) {
                    recyclerView.m4087s1((int) Math.signum(f10), (int) Math.signum(pointFMo4111a.y), null);
                }
            }
            this.f3288d = false;
            View view = this.f3290f;
            if (view != null) {
                if (m4114d(view) == this.f3285a) {
                    mo4125o(this.f3290f, recyclerView.f3249j0, this.f3291g);
                    this.f3291g.m4131c(recyclerView);
                    m4128r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f3290f = null;
                }
            }
            if (this.f3289e) {
                mo4122l(i10, i11, recyclerView.f3249j0, this.f3291g);
                boolean zM4129a = this.f3291g.m4129a();
                this.f3291g.m4131c(recyclerView);
                if (zM4129a && this.f3289e) {
                    this.f3288d = true;
                    recyclerView.f3243g0.m4159d();
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public void m4121k(View view) {
            if (m4114d(view) == m4116f()) {
                this.f3290f = view;
                if (RecyclerView.f3193G0) {
                    Log.d("RecyclerView", "smooth scroll target view has been attached");
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public abstract void mo4122l(int i10, int i11, @NonNull C0752c0 c0752c0, @NonNull a aVar);

        /* JADX INFO: renamed from: m */
        public abstract void mo4123m();

        /* JADX INFO: renamed from: n */
        public abstract void mo4124n();

        /* JADX INFO: renamed from: o */
        public abstract void mo4125o(@NonNull View view, @NonNull C0752c0 c0752c0, @NonNull a aVar);

        /* JADX INFO: renamed from: p */
        public void m4126p(int i10) {
            this.f3285a = i10;
        }

        /* JADX INFO: renamed from: q */
        public void m4127q(RecyclerView recyclerView, AbstractC0770q abstractC0770q) {
            recyclerView.f3243g0.m4161f();
            if (this.f3292h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f3286b = recyclerView;
            this.f3287c = abstractC0770q;
            int i10 = this.f3285a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f3249j0.f3300a = i10;
            this.f3289e = true;
            this.f3288d = true;
            this.f3290f = m4112b(m4116f());
            mo4123m();
            this.f3286b.f3243g0.m4159d();
            this.f3292h = true;
        }

        /* JADX INFO: renamed from: r */
        public final void m4128r() {
            if (this.f3289e) {
                this.f3289e = false;
                mo4124n();
                this.f3286b.f3249j0.f3300a = -1;
                this.f3290f = null;
                this.f3285a = -1;
                this.f3288d = false;
                this.f3287c.m4355k1(this);
                this.f3287c = null;
                this.f3286b = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c */
    public class InterpolatorC0751c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c0 */
    public static class C0752c0 {

        /* JADX INFO: renamed from: b */
        public SparseArray<Object> f3301b;

        /* JADX INFO: renamed from: m */
        public int f3312m;

        /* JADX INFO: renamed from: n */
        public long f3313n;

        /* JADX INFO: renamed from: o */
        public int f3314o;

        /* JADX INFO: renamed from: p */
        public int f3315p;

        /* JADX INFO: renamed from: q */
        public int f3316q;

        /* JADX INFO: renamed from: a */
        public int f3300a = -1;

        /* JADX INFO: renamed from: c */
        public int f3302c = 0;

        /* JADX INFO: renamed from: d */
        public int f3303d = 0;

        /* JADX INFO: renamed from: e */
        public int f3304e = 1;

        /* JADX INFO: renamed from: f */
        public int f3305f = 0;

        /* JADX INFO: renamed from: g */
        public boolean f3306g = false;

        /* JADX INFO: renamed from: h */
        public boolean f3307h = false;

        /* JADX INFO: renamed from: i */
        public boolean f3308i = false;

        /* JADX INFO: renamed from: j */
        public boolean f3309j = false;

        /* JADX INFO: renamed from: k */
        public boolean f3310k = false;

        /* JADX INFO: renamed from: l */
        public boolean f3311l = false;

        /* JADX INFO: renamed from: a */
        public void m4134a(int i10) {
            if ((this.f3304e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f3304e));
        }

        /* JADX INFO: renamed from: b */
        public int m4135b() {
            return this.f3307h ? this.f3302c - this.f3303d : this.f3305f;
        }

        /* JADX INFO: renamed from: c */
        public int m4136c() {
            return this.f3300a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m4137d() {
            return this.f3300a != -1;
        }

        /* JADX INFO: renamed from: e */
        public boolean m4138e() {
            return this.f3307h;
        }

        /* JADX INFO: renamed from: f */
        public void m4139f(AbstractC0761h abstractC0761h) {
            this.f3304e = 1;
            this.f3305f = abstractC0761h.mo4216e();
            this.f3307h = false;
            this.f3308i = false;
            this.f3309j = false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m4140g() {
            return this.f3311l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f3300a + ", mData=" + this.f3301b + ", mItemCount=" + this.f3305f + ", mIsMeasuring=" + this.f3309j + ", mPreviousLayoutItemCount=" + this.f3302c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3303d + ", mStructureChanged=" + this.f3306g + ", mInPreLayout=" + this.f3307h + ", mRunSimpleAnimations=" + this.f3310k + ", mRunPredictiveAnimations=" + this.f3311l + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d */
    public class C0753d implements C0806u.b {
        public C0753d() {
        }

        @Override // androidx.recyclerview.widget.C0806u.b
        /* JADX INFO: renamed from: a */
        public void mo4141a(AbstractC0760g0 abstractC0760g0, AbstractC0767n.c cVar, AbstractC0767n.c cVar2) {
            RecyclerView.this.m4074o(abstractC0760g0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C0806u.b
        /* JADX INFO: renamed from: b */
        public void mo4142b(AbstractC0760g0 abstractC0760g0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3256n.m4369r1(abstractC0760g0.f3329a, recyclerView.f3234c);
        }

        @Override // androidx.recyclerview.widget.C0806u.b
        /* JADX INFO: renamed from: c */
        public void mo4143c(AbstractC0760g0 abstractC0760g0, @NonNull AbstractC0767n.c cVar, AbstractC0767n.c cVar2) {
            RecyclerView.this.f3234c.m4432O(abstractC0760g0);
            RecyclerView.this.m4079q(abstractC0760g0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C0806u.b
        /* JADX INFO: renamed from: d */
        public void mo4144d(AbstractC0760g0 abstractC0760g0, @NonNull AbstractC0767n.c cVar, @NonNull AbstractC0767n.c cVar2) {
            abstractC0760g0.m4178H(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3212F) {
                if (recyclerView.f3221O.mo4255b(abstractC0760g0, abstractC0760g0, cVar, cVar2)) {
                    RecyclerView.this.m4035W0();
                }
            } else if (recyclerView.f3221O.mo4257d(abstractC0760g0, cVar, cVar2)) {
                RecyclerView.this.m4035W0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d0 */
    public static class C0754d0 extends C0766m {
        @Override // androidx.recyclerview.widget.RecyclerView.C0766m
        @NonNull
        /* JADX INFO: renamed from: a */
        public EdgeEffect mo4145a(@NonNull RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e */
    public class C0755e implements InterfaceC0383i {
        public C0755e() {
        }

        @Override // androidx.core.view.InterfaceC0383i
        /* JADX INFO: renamed from: a */
        public boolean mo2149a(float f10) {
            int i10;
            int i11;
            if (RecyclerView.this.f3256n.mo3936q()) {
                i11 = (int) f10;
                i10 = 0;
            } else if (RecyclerView.this.f3256n.mo3934p()) {
                i10 = (int) f10;
                i11 = 0;
            } else {
                i10 = 0;
                i11 = 0;
            }
            if (i10 == 0 && i11 == 0) {
                return false;
            }
            RecyclerView.this.m4007J1();
            return RecyclerView.this.m4058i0(i10, i11);
        }

        @Override // androidx.core.view.InterfaceC0383i
        /* JADX INFO: renamed from: b */
        public float mo2150b() {
            float f10;
            if (RecyclerView.this.f3256n.mo3936q()) {
                f10 = RecyclerView.this.f3239e0;
            } else {
                if (!RecyclerView.this.f3256n.mo3934p()) {
                    return 0.0f;
                }
                f10 = RecyclerView.this.f3237d0;
            }
            return -f10;
        }

        @Override // androidx.core.view.InterfaceC0383i
        /* JADX INFO: renamed from: c */
        public void mo2151c() {
            RecyclerView.this.m4007J1();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e0 */
    public static abstract class AbstractC0756e0 {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f */
    public class C0757f implements C0790e.b {
        public C0757f() {
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: a */
        public View mo4146a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        public void addView(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.m3991E(view);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: b */
        public void mo4147b(View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0 != null) {
                abstractC0760g0M3975n0.m4173C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: c */
        public int mo4148c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: d */
        public AbstractC0760g0 mo4149d(View view) {
            return RecyclerView.m3975n0(view);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: e */
        public void mo4150e(int i10) {
            View viewMo4146a = mo4146a(i10);
            if (viewMo4146a != null) {
                AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(viewMo4146a);
                if (abstractC0760g0M3975n0 != null) {
                    if (abstractC0760g0M3975n0.m4208y() && !abstractC0760g0M3975n0.m4181K()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + abstractC0760g0M3975n0 + RecyclerView.this.m4032V());
                    }
                    if (RecyclerView.f3193G0) {
                        Log.d("RecyclerView", "tmpDetach " + abstractC0760g0M3975n0);
                    }
                    abstractC0760g0M3975n0.m4185b(Barcode.FORMAT_QR_CODE);
                }
            } else if (RecyclerView.f3192F0) {
                throw new IllegalArgumentException("No view at offset " + i10 + RecyclerView.this.m4032V());
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: f */
        public void mo4151f() {
            int iMo4148c = mo4148c();
            for (int i10 = 0; i10 < iMo4148c; i10++) {
                View viewMo4146a = mo4146a(i10);
                RecyclerView.this.m3994F(viewMo4146a);
                viewMo4146a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: g */
        public int mo4152g(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: h */
        public void mo4153h(View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0 != null) {
                abstractC0760g0M3975n0.m4174D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: i */
        public void mo4154i(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.m3994F(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.C0790e.b
        /* JADX INFO: renamed from: j */
        public void mo4155j(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0 != null) {
                if (!abstractC0760g0M3975n0.m4208y() && !abstractC0760g0M3975n0.m4181K()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC0760g0M3975n0 + RecyclerView.this.m4032V());
                }
                if (RecyclerView.f3193G0) {
                    Log.d("RecyclerView", "reAttach " + abstractC0760g0M3975n0);
                }
                abstractC0760g0M3975n0.m4189f();
            } else if (RecyclerView.f3192F0) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i10 + RecyclerView.this.m4032V());
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f0 */
    public class RunnableC0758f0 implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f3320a;

        /* JADX INFO: renamed from: b */
        public int f3321b;

        /* JADX INFO: renamed from: c */
        public OverScroller f3322c;

        /* JADX INFO: renamed from: d */
        public Interpolator f3323d;

        /* JADX INFO: renamed from: e */
        public boolean f3324e;

        /* JADX INFO: renamed from: f */
        public boolean f3325f;

        public RunnableC0758f0() {
            Interpolator interpolator = RecyclerView.f3200N0;
            this.f3323d = interpolator;
            this.f3324e = false;
            this.f3325f = false;
            this.f3322c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX INFO: renamed from: a */
        public final int m4156a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* JADX INFO: renamed from: b */
        public void m4157b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f3321b = 0;
            this.f3320a = 0;
            Interpolator interpolator = this.f3323d;
            Interpolator interpolator2 = RecyclerView.f3200N0;
            if (interpolator != interpolator2) {
                this.f3323d = interpolator2;
                this.f3322c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f3322c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m4159d();
        }

        /* JADX INFO: renamed from: c */
        public final void m4158c() {
            RecyclerView.this.removeCallbacks(this);
            C0400o0.m2267e0(RecyclerView.this, this);
        }

        /* JADX INFO: renamed from: d */
        public void m4159d() {
            if (this.f3324e) {
                this.f3325f = true;
            } else {
                m4158c();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m4160e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = m4156a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f3200N0;
            }
            if (this.f3323d != interpolator) {
                this.f3323d = interpolator;
                this.f3322c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f3321b = 0;
            this.f3320a = 0;
            RecyclerView.this.setScrollState(2);
            this.f3322c.startScroll(0, 0, i10, i11, i13);
            m4159d();
        }

        /* JADX INFO: renamed from: f */
        public void m4161f() {
            RecyclerView.this.removeCallbacks(this);
            this.f3322c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3256n == null) {
                m4161f();
                return;
            }
            this.f3325f = false;
            this.f3324e = true;
            recyclerView.m3979A();
            OverScroller overScroller = this.f3322c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f3320a;
                int i14 = currY - this.f3321b;
                this.f3320a = currX;
                this.f3321b = currY;
                int iM4098x = RecyclerView.this.m4098x(i13);
                int iM4104z = RecyclerView.this.m4104z(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f3273v0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m4011L(iM4098x, iM4104z, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f3273v0;
                    iM4098x -= iArr2[0];
                    iM4104z -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m4095w(iM4098x, iM4104z);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f3254m != null) {
                    int[] iArr3 = recyclerView3.f3273v0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m4087s1(iM4098x, iM4104z, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f3273v0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iM4098x -= i15;
                    iM4104z -= i16;
                    AbstractC0750b0 abstractC0750b0 = recyclerView4.f3256n.f3372g;
                    if (abstractC0750b0 != null && !abstractC0750b0.m4117g() && abstractC0750b0.m4118h()) {
                        int iM4135b = RecyclerView.this.f3249j0.m4135b();
                        if (iM4135b == 0) {
                            abstractC0750b0.m4128r();
                        } else if (abstractC0750b0.m4116f() >= iM4135b) {
                            abstractC0750b0.m4126p(iM4135b - 1);
                            abstractC0750b0.m4120j(i15, i16);
                        } else {
                            abstractC0750b0.m4120j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = iM4098x;
                int i18 = iM4104z;
                if (!RecyclerView.this.f3262q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f3273v0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m4014M(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f3273v0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.m4018O(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                AbstractC0750b0 abstractC0750b1 = RecyclerView.this.f3256n.f3372g;
                if ((abstractC0750b1 == null || !abstractC0750b1.m4117g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m4044b(i12, currVelocity);
                    }
                    if (RecyclerView.f3198L0) {
                        RecyclerView.this.f3247i0.m4723b();
                    }
                } else {
                    m4159d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC0795j runnableC0795j = recyclerView7.f3245h0;
                    if (runnableC0795j != null) {
                        runnableC0795j.m4717f(recyclerView7, i10, i11);
                    }
                }
                if (Build.VERSION.SDK_INT >= 35) {
                    C0764k.m4252a(RecyclerView.this, Math.abs(overScroller.getCurrVelocity()));
                }
            }
            AbstractC0750b0 abstractC0750b2 = RecyclerView.this.f3256n.f3372g;
            if (abstractC0750b2 != null && abstractC0750b2.m4117g()) {
                abstractC0750b2.m4120j(0, 0);
            }
            this.f3324e = false;
            if (this.f3325f) {
                m4158c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m4004I1(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g */
    public class C0759g implements C0786a.a {
        public C0759g() {
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: a */
        public void mo4162a(int i10, int i11) {
            RecyclerView.this.m4015M0(i10, i11);
            RecyclerView.this.f3255m0 = true;
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: b */
        public void mo4163b(C0786a.b bVar) {
            m4170i(bVar);
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: c */
        public void mo4164c(C0786a.b bVar) {
            m4170i(bVar);
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: d */
        public void mo4165d(int i10, int i11) {
            RecyclerView.this.m4017N0(i10, i11, false);
            RecyclerView.this.f3255m0 = true;
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: e */
        public void mo4166e(int i10, int i11, Object obj) {
            RecyclerView.this.m4013L1(i10, i11, obj);
            RecyclerView.this.f3257n0 = true;
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: f */
        public AbstractC0760g0 mo4167f(int i10) {
            AbstractC0760g0 abstractC0760g0M4052f0 = RecyclerView.this.m4052f0(i10, true);
            if (abstractC0760g0M4052f0 == null) {
                return null;
            }
            if (!RecyclerView.this.f3240f.m4631n(abstractC0760g0M4052f0.f3329a)) {
                return abstractC0760g0M4052f0;
            }
            if (RecyclerView.f3193G0) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: g */
        public void mo4168g(int i10, int i11) {
            RecyclerView.this.m4012L0(i10, i11);
            RecyclerView.this.f3255m0 = true;
        }

        @Override // androidx.recyclerview.widget.C0786a.a
        /* JADX INFO: renamed from: h */
        public void mo4169h(int i10, int i11) {
            RecyclerView.this.m4017N0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3255m0 = true;
            recyclerView.f3249j0.f3303d += i11;
        }

        /* JADX INFO: renamed from: i */
        public void m4170i(C0786a.b bVar) {
            int i10 = bVar.f3474a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f3256n.mo3835W0(recyclerView, bVar.f3475b, bVar.f3477d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f3256n.mo3841Z0(recyclerView2, bVar.f3475b, bVar.f3477d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f3256n.mo3844b1(recyclerView3, bVar.f3475b, bVar.f3477d, bVar.f3476c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f3256n.mo3839Y0(recyclerView4, bVar.f3475b, bVar.f3477d, 1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g0 */
    public static abstract class AbstractC0760g0 {

        /* JADX INFO: renamed from: t */
        public static final List<Object> f3328t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a */
        @NonNull
        public final View f3329a;

        /* JADX INFO: renamed from: b */
        public WeakReference<RecyclerView> f3330b;

        /* JADX INFO: renamed from: j */
        public int f3338j;

        /* JADX INFO: renamed from: r */
        public RecyclerView f3346r;

        /* JADX INFO: renamed from: s */
        public AbstractC0761h<? extends AbstractC0760g0> f3347s;

        /* JADX INFO: renamed from: c */
        public int f3331c = -1;

        /* JADX INFO: renamed from: d */
        public int f3332d = -1;

        /* JADX INFO: renamed from: e */
        public long f3333e = -1;

        /* JADX INFO: renamed from: f */
        public int f3334f = -1;

        /* JADX INFO: renamed from: g */
        public int f3335g = -1;

        /* JADX INFO: renamed from: h */
        public AbstractC0760g0 f3336h = null;

        /* JADX INFO: renamed from: i */
        public AbstractC0760g0 f3337i = null;

        /* JADX INFO: renamed from: k */
        public List<Object> f3339k = null;

        /* JADX INFO: renamed from: l */
        public List<Object> f3340l = null;

        /* JADX INFO: renamed from: m */
        public int f3341m = 0;

        /* JADX INFO: renamed from: n */
        public C0777x f3342n = null;

        /* JADX INFO: renamed from: o */
        public boolean f3343o = false;

        /* JADX INFO: renamed from: p */
        public int f3344p = 0;

        /* JADX INFO: renamed from: q */
        public int f3345q = -1;

        public AbstractC0760g0(@NonNull View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f3329a = view;
        }

        /* JADX INFO: renamed from: A */
        public boolean m4171A() {
            return (this.f3338j & 2) != 0;
        }

        /* JADX INFO: renamed from: B */
        public void m4172B(int i10, boolean z10) {
            if (this.f3332d == -1) {
                this.f3332d = this.f3331c;
            }
            if (this.f3335g == -1) {
                this.f3335g = this.f3331c;
            }
            if (z10) {
                this.f3335g += i10;
            }
            this.f3331c += i10;
            if (this.f3329a.getLayoutParams() != null) {
                ((C0771r) this.f3329a.getLayoutParams()).f3392c = true;
            }
        }

        /* JADX INFO: renamed from: C */
        public void m4173C(RecyclerView recyclerView) {
            int i10 = this.f3345q;
            if (i10 != -1) {
                this.f3344p = i10;
            } else {
                this.f3344p = this.f3329a.getImportantForAccessibility();
            }
            recyclerView.m4094v1(this, 4);
        }

        /* JADX INFO: renamed from: D */
        public void m4174D(RecyclerView recyclerView) {
            recyclerView.m4094v1(this, this.f3344p);
            this.f3344p = 0;
        }

        /* JADX INFO: renamed from: E */
        public void m4175E() {
            if (RecyclerView.f3192F0 && m4208y()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.f3338j = 0;
            this.f3331c = -1;
            this.f3332d = -1;
            this.f3333e = -1L;
            this.f3335g = -1;
            this.f3341m = 0;
            this.f3336h = null;
            this.f3337i = null;
            m4187d();
            this.f3344p = 0;
            this.f3345q = -1;
            RecyclerView.m3978u(this);
        }

        /* JADX INFO: renamed from: F */
        public void m4176F() {
            if (this.f3332d == -1) {
                this.f3332d = this.f3331c;
            }
        }

        /* JADX INFO: renamed from: G */
        public void m4177G(int i10, int i11) {
            this.f3338j = (i10 & i11) | (this.f3338j & (~i11));
        }

        /* JADX INFO: renamed from: H */
        public final void m4178H(boolean z10) {
            int i10 = this.f3341m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f3341m = i11;
            if (i11 < 0) {
                this.f3341m = 0;
                if (RecyclerView.f3192F0) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z10 && i11 == 1) {
                this.f3338j |= 16;
            } else if (z10 && i11 == 0) {
                this.f3338j &= -17;
            }
            if (RecyclerView.f3193G0) {
                Log.d("RecyclerView", "setIsRecyclable val:" + z10 + ":" + this);
            }
        }

        /* JADX INFO: renamed from: I */
        public void m4179I(C0777x c0777x, boolean z10) {
            this.f3342n = c0777x;
            this.f3343o = z10;
        }

        /* JADX INFO: renamed from: J */
        public boolean m4180J() {
            return (this.f3338j & 16) != 0;
        }

        /* JADX INFO: renamed from: K */
        public boolean m4181K() {
            return (this.f3338j & Barcode.FORMAT_ITF) != 0;
        }

        /* JADX INFO: renamed from: L */
        public void m4182L() {
            this.f3342n.m4432O(this);
        }

        /* JADX INFO: renamed from: M */
        public boolean m4183M() {
            return (this.f3338j & 32) != 0;
        }

        /* JADX INFO: renamed from: a */
        public void m4184a(Object obj) {
            if (obj == null) {
                m4185b(Barcode.FORMAT_UPC_E);
            } else if ((1024 & this.f3338j) == 0) {
                m4190g();
                this.f3339k.add(obj);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m4185b(int i10) {
            this.f3338j = i10 | this.f3338j;
        }

        /* JADX INFO: renamed from: c */
        public void m4186c() {
            this.f3332d = -1;
            this.f3335g = -1;
        }

        /* JADX INFO: renamed from: d */
        public void m4187d() {
            List<Object> list = this.f3339k;
            if (list != null) {
                list.clear();
            }
            this.f3338j &= -1025;
        }

        /* JADX INFO: renamed from: e */
        public void m4188e() {
            this.f3338j &= -33;
        }

        /* JADX INFO: renamed from: f */
        public void m4189f() {
            this.f3338j &= -257;
        }

        /* JADX INFO: renamed from: g */
        public final void m4190g() {
            if (this.f3339k == null) {
                ArrayList arrayList = new ArrayList();
                this.f3339k = arrayList;
                this.f3340l = Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: renamed from: h */
        public boolean m4191h() {
            return (this.f3338j & 16) == 0 && C0400o0.m2246O(this.f3329a);
        }

        /* JADX INFO: renamed from: i */
        public void m4192i(int i10, int i11, boolean z10) {
            m4185b(8);
            m4172B(i11, z10);
            this.f3331c = i10;
        }

        /* JADX INFO: renamed from: j */
        public final int m4193j() {
            RecyclerView recyclerView = this.f3346r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m4061j0(this);
        }

        /* JADX INFO: renamed from: k */
        public final int m4194k() {
            RecyclerView recyclerView;
            AbstractC0761h adapter;
            int iM4061j0;
            if (this.f3347s == null || (recyclerView = this.f3346r) == null || (adapter = recyclerView.getAdapter()) == null || (iM4061j0 = this.f3346r.m4061j0(this)) == -1) {
                return -1;
            }
            return adapter.m4215d(this.f3347s, this, iM4061j0);
        }

        /* JADX INFO: renamed from: l */
        public final long m4195l() {
            return this.f3333e;
        }

        /* JADX INFO: renamed from: m */
        public final int m4196m() {
            return this.f3334f;
        }

        /* JADX INFO: renamed from: n */
        public final int m4197n() {
            int i10 = this.f3335g;
            return i10 == -1 ? this.f3331c : i10;
        }

        /* JADX INFO: renamed from: o */
        public final int m4198o() {
            return this.f3332d;
        }

        /* JADX INFO: renamed from: p */
        public List<Object> m4199p() {
            if ((this.f3338j & Barcode.FORMAT_UPC_E) != 0) {
                return f3328t;
            }
            List<Object> list = this.f3339k;
            return (list == null || list.size() == 0) ? f3328t : this.f3340l;
        }

        /* JADX INFO: renamed from: q */
        public boolean m4200q(int i10) {
            return (i10 & this.f3338j) != 0;
        }

        /* JADX INFO: renamed from: r */
        public boolean m4201r() {
            return (this.f3338j & Barcode.FORMAT_UPC_A) != 0 || m4204u();
        }

        /* JADX INFO: renamed from: s */
        public boolean m4202s() {
            return (this.f3329a.getParent() == null || this.f3329a.getParent() == this.f3346r) ? false : true;
        }

        /* JADX INFO: renamed from: t */
        public boolean m4203t() {
            return (this.f3338j & 1) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f3331c + " id=" + this.f3333e + ", oldPos=" + this.f3332d + ", pLpos:" + this.f3335g);
            if (m4207x()) {
                sb2.append(" scrap ");
                sb2.append(this.f3343o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m4204u()) {
                sb2.append(" invalid");
            }
            if (!m4203t()) {
                sb2.append(" unbound");
            }
            if (m4171A()) {
                sb2.append(" update");
            }
            if (m4206w()) {
                sb2.append(" removed");
            }
            if (m4181K()) {
                sb2.append(" ignored");
            }
            if (m4208y()) {
                sb2.append(" tmpDetached");
            }
            if (!m4205v()) {
                sb2.append(" not recyclable(" + this.f3341m + ")");
            }
            if (m4201r()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f3329a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: u */
        public boolean m4204u() {
            return (this.f3338j & 4) != 0;
        }

        /* JADX INFO: renamed from: v */
        public final boolean m4205v() {
            return (this.f3338j & 16) == 0 && !C0400o0.m2246O(this.f3329a);
        }

        /* JADX INFO: renamed from: w */
        public boolean m4206w() {
            return (this.f3338j & 8) != 0;
        }

        /* JADX INFO: renamed from: x */
        public boolean m4207x() {
            return this.f3342n != null;
        }

        /* JADX INFO: renamed from: y */
        public boolean m4208y() {
            return (this.f3338j & Barcode.FORMAT_QR_CODE) != 0;
        }

        /* JADX INFO: renamed from: z */
        public boolean m4209z() {
            return (this.f3338j & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h */
    public static abstract class AbstractC0761h<VH extends AbstractC0760g0> {

        /* JADX INFO: renamed from: a */
        public final C0762i f3348a = new C0762i();

        /* JADX INFO: renamed from: b */
        public boolean f3349b = false;

        /* JADX INFO: renamed from: c */
        public a f3350c = a.ALLOW;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX INFO: renamed from: A */
        public void m4210A(boolean z10) {
            if (m4219h()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f3349b = z10;
        }

        /* JADX INFO: renamed from: B */
        public void m4211B(@NonNull AbstractC0763j abstractC0763j) {
            this.f3348a.unregisterObserver(abstractC0763j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4212a(@NonNull VH vh2, int i10) {
            boolean z10 = vh2.f3347s == null;
            if (z10) {
                vh2.f3331c = i10;
                if (m4220i()) {
                    vh2.f3333e = mo4217f(i10);
                }
                vh2.m4177G(1, 519);
                if (C11592o.m45004c()) {
                    Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(vh2.f3334f)));
                }
            }
            vh2.f3347s = this;
            if (RecyclerView.f3192F0) {
                if (vh2.f3329a.getParent() == null && vh2.f3329a.isAttachedToWindow() != vh2.m4208y()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vh2.m4208y() + ", attached to window: " + vh2.f3329a.isAttachedToWindow() + ", holder: " + vh2);
                }
                if (vh2.f3329a.getParent() == null && vh2.f3329a.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vh2);
                }
            }
            m4230s(vh2, i10, vh2.m4199p());
            if (z10) {
                vh2.m4187d();
                ViewGroup.LayoutParams layoutParams = vh2.f3329a.getLayoutParams();
                if (layoutParams instanceof C0771r) {
                    ((C0771r) layoutParams).f3392c = true;
                }
                Trace.endSection();
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m4213b() {
            int iOrdinal = this.f3350c.ordinal();
            if (iOrdinal != 1) {
                return iOrdinal != 2;
            }
            return mo4216e() > 0;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public final VH m4214c(@NonNull ViewGroup viewGroup, int i10) {
            try {
                if (C11592o.m45004c()) {
                    Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i10)));
                }
                VH vh2 = (VH) mo4231t(viewGroup, i10);
                if (vh2.f3329a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh2.f3334f = i10;
                Trace.endSection();
                return vh2;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: d */
        public int m4215d(@NonNull AbstractC0761h<? extends AbstractC0760g0> abstractC0761h, @NonNull AbstractC0760g0 abstractC0760g0, int i10) {
            if (abstractC0761h == this) {
                return i10;
            }
            return -1;
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo4216e();

        /* JADX INFO: renamed from: f */
        public long mo4217f(int i10) {
            return -1L;
        }

        /* JADX INFO: renamed from: g */
        public int mo4218g(int i10) {
            return 0;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m4219h() {
            return this.f3348a.m4239a();
        }

        /* JADX INFO: renamed from: i */
        public final boolean m4220i() {
            return this.f3349b;
        }

        /* JADX INFO: renamed from: j */
        public final void m4221j() {
            this.f3348a.m4240b();
        }

        /* JADX INFO: renamed from: k */
        public final void m4222k(int i10) {
            this.f3348a.m4242d(i10, 1);
        }

        /* JADX INFO: renamed from: l */
        public final void m4223l(int i10, Object obj) {
            this.f3348a.m4243e(i10, 1, obj);
        }

        /* JADX INFO: renamed from: m */
        public final void m4224m(int i10, int i11) {
            this.f3348a.m4241c(i10, i11);
        }

        /* JADX INFO: renamed from: n */
        public final void m4225n(int i10, int i11, Object obj) {
            this.f3348a.m4243e(i10, i11, obj);
        }

        /* JADX INFO: renamed from: o */
        public final void m4226o(int i10, int i11) {
            this.f3348a.m4244f(i10, i11);
        }

        /* JADX INFO: renamed from: p */
        public final void m4227p(int i10, int i11) {
            this.f3348a.m4245g(i10, i11);
        }

        /* JADX INFO: renamed from: q */
        public void m4228q(@NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: r */
        public abstract void mo4229r(@NonNull VH vh2, int i10);

        /* JADX INFO: renamed from: s */
        public void m4230s(@NonNull VH vh2, int i10, @NonNull List<Object> list) {
            mo4229r(vh2, i10);
        }

        @NonNull
        /* JADX INFO: renamed from: t */
        public abstract VH mo4231t(@NonNull ViewGroup viewGroup, int i10);

        /* JADX INFO: renamed from: u */
        public void m4232u(@NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: v */
        public boolean m4233v(@NonNull VH vh2) {
            return false;
        }

        /* JADX INFO: renamed from: w */
        public void m4234w(@NonNull VH vh2) {
        }

        /* JADX INFO: renamed from: x */
        public void m4235x(@NonNull VH vh2) {
        }

        /* JADX INFO: renamed from: y */
        public void m4236y(@NonNull VH vh2) {
        }

        /* JADX INFO: renamed from: z */
        public void m4237z(@NonNull AbstractC0763j abstractC0763j) {
            this.f3348a.registerObserver(abstractC0763j);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$i */
    public static class C0762i extends Observable<AbstractC0763j> {
        /* JADX INFO: renamed from: a */
        public boolean m4239a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: b */
        public void m4240b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0763j) ((Observable) this).mObservers.get(size)).mo4246a();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m4241c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0763j) ((Observable) this).mObservers.get(size)).mo4250e(i10, i11, 1);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m4242d(int i10, int i11) {
            m4243e(i10, i11, null);
        }

        /* JADX INFO: renamed from: e */
        public void m4243e(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0763j) ((Observable) this).mObservers.get(size)).mo4248c(i10, i11, obj);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m4244f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0763j) ((Observable) this).mObservers.get(size)).mo4249d(i10, i11);
            }
        }

        /* JADX INFO: renamed from: g */
        public void m4245g(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0763j) ((Observable) this).mObservers.get(size)).mo4251f(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$j */
    public static abstract class AbstractC0763j {
        /* JADX INFO: renamed from: a */
        public void mo4246a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo4247b(int i10, int i11) {
        }

        /* JADX INFO: renamed from: c */
        public void mo4248c(int i10, int i11, Object obj) {
            mo4247b(i10, i11);
        }

        /* JADX INFO: renamed from: d */
        public void mo4249d(int i10, int i11) {
        }

        /* JADX INFO: renamed from: e */
        public void mo4250e(int i10, int i11, int i12) {
        }

        /* JADX INFO: renamed from: f */
        public void mo4251f(int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k */
    public static final class C0764k {
        /* JADX INFO: renamed from: a */
        public static void m4252a(View view, float f10) {
            try {
                view.setFrameContentVelocity(f10);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$l */
    public interface InterfaceC0765l {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m */
    public static class C0766m {
        @NonNull
        /* JADX INFO: renamed from: a */
        public EdgeEffect mo4145a(@NonNull RecyclerView recyclerView, int i10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n */
    public static abstract class AbstractC0767n {

        /* JADX INFO: renamed from: a */
        public b f3355a = null;

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f3356b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public long f3357c = 120;

        /* JADX INFO: renamed from: d */
        public long f3358d = 120;

        /* JADX INFO: renamed from: e */
        public long f3359e = 250;

        /* JADX INFO: renamed from: f */
        public long f3360f = 250;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            void m4275a();
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$b */
        public interface b {
            /* JADX INFO: renamed from: a */
            void mo4276a(@NonNull AbstractC0760g0 abstractC0760g0);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$c */
        public static class c {

            /* JADX INFO: renamed from: a */
            public int f3361a;

            /* JADX INFO: renamed from: b */
            public int f3362b;

            /* JADX INFO: renamed from: c */
            public int f3363c;

            /* JADX INFO: renamed from: d */
            public int f3364d;

            @NonNull
            /* JADX INFO: renamed from: a */
            public c m4277a(@NonNull AbstractC0760g0 abstractC0760g0) {
                return m4278b(abstractC0760g0, 0);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public c m4278b(@NonNull AbstractC0760g0 abstractC0760g0, int i10) {
                View view = abstractC0760g0.f3329a;
                this.f3361a = view.getLeft();
                this.f3362b = view.getTop();
                this.f3363c = view.getRight();
                this.f3364d = view.getBottom();
                return this;
            }
        }

        /* JADX INFO: renamed from: e */
        public static int m4253e(AbstractC0760g0 abstractC0760g0) {
            int i10 = abstractC0760g0.f3338j;
            int i11 = i10 & 14;
            if (abstractC0760g0.m4204u()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int iM4198o = abstractC0760g0.m4198o();
                int iM4193j = abstractC0760g0.m4193j();
                if (iM4198o != -1 && iM4193j != -1 && iM4198o != iM4193j) {
                    return i11 | Barcode.FORMAT_PDF417;
                }
            }
            return i11;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo4254a(@NonNull AbstractC0760g0 abstractC0760g0, c cVar, @NonNull c cVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo4255b(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull AbstractC0760g0 abstractC0760g1, @NonNull c cVar, @NonNull c cVar2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo4256c(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull c cVar, c cVar2);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo4257d(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull c cVar, @NonNull c cVar2);

        /* JADX INFO: renamed from: f */
        public abstract boolean mo4258f(@NonNull AbstractC0760g0 abstractC0760g0);

        /* JADX INFO: renamed from: g */
        public boolean mo4259g(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull List<Object> list) {
            return mo4258f(abstractC0760g0);
        }

        /* JADX INFO: renamed from: h */
        public final void m4260h(@NonNull AbstractC0760g0 abstractC0760g0) {
            m4270r(abstractC0760g0);
            b bVar = this.f3355a;
            if (bVar != null) {
                bVar.mo4276a(abstractC0760g0);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m4261i() {
            int size = this.f3356b.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3356b.get(i10).m4275a();
            }
            this.f3356b.clear();
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo4262j(@NonNull AbstractC0760g0 abstractC0760g0);

        /* JADX INFO: renamed from: k */
        public abstract void mo4263k();

        /* JADX INFO: renamed from: l */
        public long m4264l() {
            return this.f3357c;
        }

        /* JADX INFO: renamed from: m */
        public long m4265m() {
            return this.f3360f;
        }

        /* JADX INFO: renamed from: n */
        public long m4266n() {
            return this.f3359e;
        }

        /* JADX INFO: renamed from: o */
        public long m4267o() {
            return this.f3358d;
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo4268p();

        @NonNull
        /* JADX INFO: renamed from: q */
        public c m4269q() {
            return new c();
        }

        /* JADX INFO: renamed from: r */
        public void m4270r(@NonNull AbstractC0760g0 abstractC0760g0) {
        }

        @NonNull
        /* JADX INFO: renamed from: s */
        public c m4271s(@NonNull C0752c0 c0752c0, @NonNull AbstractC0760g0 abstractC0760g0) {
            return m4269q().m4277a(abstractC0760g0);
        }

        @NonNull
        /* JADX INFO: renamed from: t */
        public c m4272t(@NonNull C0752c0 c0752c0, @NonNull AbstractC0760g0 abstractC0760g0, int i10, @NonNull List<Object> list) {
            return m4269q().m4277a(abstractC0760g0);
        }

        /* JADX INFO: renamed from: u */
        public abstract void mo4273u();

        /* JADX INFO: renamed from: v */
        public void m4274v(b bVar) {
            this.f3355a = bVar;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$o */
    public class C0768o implements AbstractC0767n.b {
        public C0768o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n.b
        /* JADX INFO: renamed from: a */
        public void mo4276a(AbstractC0760g0 abstractC0760g0) {
            abstractC0760g0.m4178H(true);
            if (abstractC0760g0.f3336h != null && abstractC0760g0.f3337i == null) {
                abstractC0760g0.f3336h = null;
            }
            abstractC0760g0.f3337i = null;
            if (abstractC0760g0.m4180J() || RecyclerView.this.m4056h1(abstractC0760g0.f3329a) || !abstractC0760g0.m4208y()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC0760g0.f3329a, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p */
    public static abstract class AbstractC0769p {
        @Deprecated
        /* JADX INFO: renamed from: d */
        public void m4279d(@NonNull Rect rect, int i10, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: e */
        public void mo4280e(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull C0752c0 c0752c0) {
            m4279d(rect, ((C0771r) view.getLayoutParams()).m4392b(), recyclerView);
        }

        @Deprecated
        /* JADX INFO: renamed from: f */
        public void m4281f(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: g */
        public void mo4282g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0752c0 c0752c0) {
            m4281f(canvas, recyclerView);
        }

        @Deprecated
        /* JADX INFO: renamed from: h */
        public void m4283h(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: i */
        public void mo4284i(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0752c0 c0752c0) {
            m4283h(canvas, recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q */
    public static abstract class AbstractC0770q {

        /* JADX INFO: renamed from: a */
        public C0790e f3366a;

        /* JADX INFO: renamed from: b */
        public RecyclerView f3367b;

        /* JADX INFO: renamed from: c */
        public final C0805t.b f3368c;

        /* JADX INFO: renamed from: d */
        public final C0805t.b f3369d;

        /* JADX INFO: renamed from: e */
        public C0805t f3370e;

        /* JADX INFO: renamed from: f */
        public C0805t f3371f;

        /* JADX INFO: renamed from: g */
        public AbstractC0750b0 f3372g;

        /* JADX INFO: renamed from: h */
        public boolean f3373h;

        /* JADX INFO: renamed from: i */
        public boolean f3374i;

        /* JADX INFO: renamed from: j */
        public boolean f3375j;

        /* JADX INFO: renamed from: k */
        public boolean f3376k;

        /* JADX INFO: renamed from: l */
        public boolean f3377l;

        /* JADX INFO: renamed from: m */
        public int f3378m;

        /* JADX INFO: renamed from: n */
        public boolean f3379n;

        /* JADX INFO: renamed from: o */
        public int f3380o;

        /* JADX INFO: renamed from: p */
        public int f3381p;

        /* JADX INFO: renamed from: q */
        public int f3382q;

        /* JADX INFO: renamed from: r */
        public int f3383r;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$a */
        public class a implements C0805t.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: a */
            public View mo4385a(int i10) {
                return AbstractC0770q.this.m4316N(i10);
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: b */
            public int mo4386b(View view) {
                return AbstractC0770q.this.m4327V(view) - ((ViewGroup.MarginLayoutParams) ((C0771r) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: c */
            public int mo4387c() {
                return AbstractC0770q.this.m4349i0();
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: d */
            public int mo4388d() {
                return AbstractC0770q.this.m4370s0() - AbstractC0770q.this.m4351j0();
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: e */
            public int mo4389e(View view) {
                return AbstractC0770q.this.m4331Y(view) + ((ViewGroup.MarginLayoutParams) ((C0771r) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$b */
        public class b implements C0805t.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: a */
            public View mo4385a(int i10) {
                return AbstractC0770q.this.m4316N(i10);
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: b */
            public int mo4386b(View view) {
                return AbstractC0770q.this.m4332Z(view) - ((ViewGroup.MarginLayoutParams) ((C0771r) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: c */
            public int mo4387c() {
                return AbstractC0770q.this.m4354k0();
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: d */
            public int mo4388d() {
                return AbstractC0770q.this.m4335b0() - AbstractC0770q.this.m4347h0();
            }

            @Override // androidx.recyclerview.widget.C0805t.b
            /* JADX INFO: renamed from: e */
            public int mo4389e(View view) {
                return AbstractC0770q.this.m4324T(view) + ((ViewGroup.MarginLayoutParams) ((C0771r) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$c */
        public interface c {
            /* JADX INFO: renamed from: a */
            void mo4390a(int i10, int i11);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$d */
        public static class d {

            /* JADX INFO: renamed from: a */
            public int f3386a;

            /* JADX INFO: renamed from: b */
            public int f3387b;

            /* JADX INFO: renamed from: c */
            public boolean f3388c;

            /* JADX INFO: renamed from: d */
            public boolean f3389d;
        }

        public AbstractC0770q() {
            a aVar = new a();
            this.f3368c = aVar;
            b bVar = new b();
            this.f3369d = bVar;
            this.f3370e = new C0805t(aVar);
            this.f3371f = new C0805t(bVar);
            this.f3373h = false;
            this.f3374i = false;
            this.f3375j = false;
            this.f3376k = true;
            this.f3377l = true;
        }

        /* JADX INFO: renamed from: B0 */
        public static boolean m4285B0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        /* JADX INFO: renamed from: P */
        public static int m4286P(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        /* JADX INFO: renamed from: m0 */
        public static d m4287m0(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C12421c.f45690a, i10, i11);
            dVar.f3386a = typedArrayObtainStyledAttributes.getInt(C12421c.f45691b, 1);
            dVar.f3387b = typedArrayObtainStyledAttributes.getInt(C12421c.f45701l, 1);
            dVar.f3388c = typedArrayObtainStyledAttributes.getBoolean(C12421c.f45700k, false);
            dVar.f3389d = typedArrayObtainStyledAttributes.getBoolean(C12421c.f45702m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        /* JADX INFO: renamed from: s */
        public static int m4288s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        /* JADX INFO: renamed from: A */
        public int mo3815A(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: A0 */
        public boolean mo3889A0() {
            return false;
        }

        /* JADX INFO: renamed from: A1 */
        public final void m4289A1(C0777x c0777x, int i10, View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0.m4181K()) {
                if (RecyclerView.f3193G0) {
                    Log.d("RecyclerView", "ignoring view " + abstractC0760g0M3975n0);
                    return;
                }
                return;
            }
            if (abstractC0760g0M3975n0.m4204u() && !abstractC0760g0M3975n0.m4206w() && !this.f3367b.f3254m.m4220i()) {
                m4377v1(i10);
                c0777x.m4425H(abstractC0760g0M3975n0);
            } else {
                m4291C(i10);
                c0777x.m4426I(view);
                this.f3367b.f3242g.m4822k(abstractC0760g0M3975n0);
            }
        }

        /* JADX INFO: renamed from: B */
        public void m4290B(@NonNull C0777x c0777x) {
            for (int iM4317O = m4317O() - 1; iM4317O >= 0; iM4317O--) {
                m4289A1(c0777x, iM4317O, m4316N(iM4317O));
            }
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: B1 */
        public int mo3816B1(int i10, C0777x c0777x, C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: C */
        public void m4291C(int i10) {
            m4293D(i10, m4316N(i10));
        }

        /* JADX INFO: renamed from: C0 */
        public boolean m4292C0() {
            AbstractC0750b0 abstractC0750b0 = this.f3372g;
            return abstractC0750b0 != null && abstractC0750b0.m4118h();
        }

        /* JADX INFO: renamed from: C1 */
        public void mo3892C1(int i10) {
            if (RecyclerView.f3193G0) {
                Log.e("RecyclerView", "You MUST implement scrollToPosition. It will soon become abstract");
            }
        }

        /* JADX INFO: renamed from: D */
        public final void m4293D(int i10, @NonNull View view) {
            this.f3366a.m4621d(i10);
        }

        /* JADX INFO: renamed from: D0 */
        public boolean m4294D0(@NonNull View view, boolean z10, boolean z11) {
            boolean z12 = this.f3370e.m4806b(view, 24579) && this.f3371f.m4806b(view, 24579);
            return z10 ? z12 : !z12;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: D1 */
        public int mo3817D1(int i10, C0777x c0777x, C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: E */
        public void m4295E(RecyclerView recyclerView) {
            this.f3374i = true;
            mo4312L0(recyclerView);
        }

        /* JADX INFO: renamed from: E0 */
        public void m4296E0(@NonNull View view, int i10, int i11, int i12, int i13) {
            C0771r c0771r = (C0771r) view.getLayoutParams();
            Rect rect = c0771r.f3391b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) c0771r).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) c0771r).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin);
        }

        /* JADX INFO: renamed from: E1 */
        public void m4297E1(RecyclerView recyclerView) {
            m4300F1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: F */
        public void m4298F(RecyclerView recyclerView, C0777x c0777x) {
            this.f3374i = false;
            mo3905N0(recyclerView, c0777x);
        }

        /* JADX INFO: renamed from: F0 */
        public void mo4299F0(@NonNull View view, int i10, int i11) {
            C0771r c0771r = (C0771r) view.getLayoutParams();
            Rect rectM4086s0 = this.f3367b.m4086s0(view);
            int i12 = i10 + rectM4086s0.left + rectM4086s0.right;
            int i13 = i11 + rectM4086s0.top + rectM4086s0.bottom;
            int iM4286P = m4286P(m4370s0(), m4372t0(), m4349i0() + m4351j0() + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin + i12, ((ViewGroup.MarginLayoutParams) c0771r).width, mo3934p());
            int iM4286P2 = m4286P(m4335b0(), m4336c0(), m4354k0() + m4347h0() + ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) c0771r).height, mo3936q());
            if (m4310K1(view, iM4286P, iM4286P2, c0771r)) {
                view.measure(iM4286P, iM4286P2);
            }
        }

        /* JADX INFO: renamed from: F1 */
        public void m4300F1(int i10, int i11) {
            this.f3382q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f3380o = mode;
            if (mode == 0 && !RecyclerView.f3197K0) {
                this.f3382q = 0;
            }
            this.f3383r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f3381p = mode2;
            if (mode2 != 0 || RecyclerView.f3197K0) {
                return;
            }
            this.f3383r = 0;
        }

        /* JADX INFO: renamed from: G */
        public View m4301G(@NonNull View view) {
            View viewM4036X;
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null || (viewM4036X = recyclerView.m4036X(view)) == null || this.f3366a.m4631n(viewM4036X)) {
                return null;
            }
            return viewM4036X;
        }

        /* JADX INFO: renamed from: G0 */
        public void m4302G0(int i10, int i11) {
            View viewM4316N = m4316N(i10);
            if (viewM4316N != null) {
                m4291C(i10);
                m4357m(viewM4316N, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f3367b.toString());
            }
        }

        /* JADX INFO: renamed from: G1 */
        public void m4303G1(int i10, int i11) {
            this.f3367b.setMeasuredDimension(i10, i11);
        }

        /* JADX INFO: renamed from: H */
        public View mo3897H(int i10) {
            int iM4317O = m4317O();
            for (int i11 = 0; i11 < iM4317O; i11++) {
                View viewM4316N = m4316N(i11);
                AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(viewM4316N);
                if (abstractC0760g0M3975n0 != null && abstractC0760g0M3975n0.m4197n() == i10 && !abstractC0760g0M3975n0.m4181K() && (this.f3367b.f3249j0.m4138e() || !abstractC0760g0M3975n0.m4206w())) {
                    return viewM4316N;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: H0 */
        public void mo4304H0(int i10) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                recyclerView.m4006J0(i10);
            }
        }

        /* JADX INFO: renamed from: H1 */
        public void mo3819H1(Rect rect, int i10, int i11) {
            m4303G1(m4288s(i10, rect.width() + m4349i0() + m4351j0(), m4344g0()), m4288s(i11, rect.height() + m4354k0() + m4347h0(), m4341f0()));
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: I */
        public abstract C0771r mo3820I();

        /* JADX INFO: renamed from: I0 */
        public void mo4305I0(int i10) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                recyclerView.m4009K0(i10);
            }
        }

        /* JADX INFO: renamed from: I1 */
        public void m4306I1(int i10, int i11) {
            int iM4317O = m4317O();
            if (iM4317O == 0) {
                this.f3367b.m3985C(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iM4317O; i16++) {
                View viewM4316N = m4316N(i16);
                Rect rect = this.f3367b.f3248j;
                mo4326U(viewM4316N, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f3367b.f3248j.set(i15, i13, i12, i14);
            mo3819H1(this.f3367b.f3248j, i10, i11);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: J */
        public C0771r mo3821J(Context context, AttributeSet attributeSet) {
            return new C0771r(context, attributeSet);
        }

        /* JADX INFO: renamed from: J0 */
        public void mo4307J0(AbstractC0761h abstractC0761h, AbstractC0761h abstractC0761h2) {
        }

        /* JADX INFO: renamed from: J1 */
        public void m4308J1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f3367b = null;
                this.f3366a = null;
                this.f3382q = 0;
                this.f3383r = 0;
            } else {
                this.f3367b = recyclerView;
                this.f3366a = recyclerView.f3240f;
                this.f3382q = recyclerView.getWidth();
                this.f3383r = recyclerView.getHeight();
            }
            this.f3380o = 1073741824;
            this.f3381p = 1073741824;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: K */
        public C0771r mo3822K(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C0771r) {
                return new C0771r((C0771r) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0771r((ViewGroup.MarginLayoutParams) layoutParams) : new C0771r(layoutParams);
        }

        /* JADX INFO: renamed from: K0 */
        public boolean m4309K0(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        /* JADX INFO: renamed from: K1 */
        public boolean m4310K1(View view, int i10, int i11, C0771r c0771r) {
            return (!view.isLayoutRequested() && this.f3376k && m4285B0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c0771r).width) && m4285B0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c0771r).height)) ? false : true;
        }

        /* JADX INFO: renamed from: L */
        public int m4311L() {
            return -1;
        }

        /* JADX INFO: renamed from: L0 */
        public void mo4312L0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: L1 */
        public boolean mo3902L1() {
            return false;
        }

        /* JADX INFO: renamed from: M */
        public int m4313M(@NonNull View view) {
            return ((C0771r) view.getLayoutParams()).f3391b.bottom;
        }

        @Deprecated
        /* JADX INFO: renamed from: M0 */
        public void m4314M0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: M1 */
        public boolean m4315M1(View view, int i10, int i11, C0771r c0771r) {
            return (this.f3376k && m4285B0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) c0771r).width) && m4285B0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) c0771r).height)) ? false : true;
        }

        /* JADX INFO: renamed from: N */
        public View m4316N(int i10) {
            C0790e c0790e = this.f3366a;
            if (c0790e != null) {
                return c0790e.m4623f(i10);
            }
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: N0 */
        public void mo3905N0(RecyclerView recyclerView, C0777x c0777x) {
            m4314M0(recyclerView);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: N1 */
        public void mo3906N1(RecyclerView recyclerView, C0752c0 c0752c0, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* JADX INFO: renamed from: O */
        public int m4317O() {
            C0790e c0790e = this.f3366a;
            if (c0790e != null) {
                return c0790e.m4624g();
            }
            return 0;
        }

        /* JADX INFO: renamed from: O0 */
        public View mo3823O0(@NonNull View view, int i10, @NonNull C0777x c0777x, @NonNull C0752c0 c0752c0) {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: O1 */
        public void m4318O1(AbstractC0750b0 abstractC0750b0) {
            AbstractC0750b0 abstractC0750b1 = this.f3372g;
            if (abstractC0750b1 != null && abstractC0750b0 != abstractC0750b1 && abstractC0750b1.m4118h()) {
                this.f3372g.m4128r();
            }
            this.f3372g = abstractC0750b0;
            abstractC0750b0.m4127q(this.f3367b, this);
        }

        /* JADX INFO: renamed from: P0 */
        public void mo3909P0(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3367b;
            m4321Q0(recyclerView.f3234c, recyclerView.f3249j0, accessibilityEvent);
        }

        /* JADX INFO: renamed from: P1 */
        public void m4319P1() {
            AbstractC0750b0 abstractC0750b0 = this.f3372g;
            if (abstractC0750b0 != null) {
                abstractC0750b0.m4128r();
            }
        }

        /* JADX INFO: renamed from: Q */
        public final int[] m4320Q(View view, Rect rect) {
            int iM4349i0 = m4349i0();
            int iM4354k0 = m4354k0();
            int iM4370s0 = m4370s0() - m4351j0();
            int iM4335b0 = m4335b0() - m4347h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iM4349i0;
            int iMin = Math.min(0, i10);
            int i11 = top - iM4354k0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iM4370s0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iM4335b0);
            if (m4337d0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* JADX INFO: renamed from: Q0 */
        public void m4321Q0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f3367b.canScrollVertically(-1) && !this.f3367b.canScrollHorizontally(-1) && !this.f3367b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            AbstractC0761h abstractC0761h = this.f3367b.f3254m;
            if (abstractC0761h != null) {
                accessibilityEvent.setItemCount(abstractC0761h.mo4216e());
            }
        }

        /* JADX INFO: renamed from: Q1 */
        public boolean mo3825Q1() {
            return false;
        }

        /* JADX INFO: renamed from: R */
        public boolean m4322R() {
            RecyclerView recyclerView = this.f3367b;
            return recyclerView != null && recyclerView.f3244h;
        }

        /* JADX INFO: renamed from: R0 */
        public void mo3827R0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, @NonNull C13038p c13038p) {
            if (this.f3367b.canScrollVertically(-1) || this.f3367b.canScrollHorizontally(-1)) {
                c13038p.m49753a(8192);
                c13038p.m49728G0(true);
                c13038p.m49792v0(true);
            }
            if (this.f3367b.canScrollVertically(1) || this.f3367b.canScrollHorizontally(1)) {
                c13038p.m49753a(Barcode.FORMAT_AZTEC);
                c13038p.m49728G0(true);
                c13038p.m49792v0(true);
            }
            c13038p.m49778n0(C13038p.f.m49819b(mo3862o0(c0777x, c0752c0), mo3829S(c0777x, c0752c0), m4383z0(c0777x, c0752c0), m4364p0(c0777x, c0752c0)));
        }

        /* JADX INFO: renamed from: S */
        public int mo3829S(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null || recyclerView.f3254m == null || !mo3934p()) {
                return 1;
            }
            return this.f3367b.f3254m.mo4216e();
        }

        /* JADX INFO: renamed from: S0 */
        public void m4323S0(C13038p c13038p) {
            RecyclerView recyclerView = this.f3367b;
            mo3827R0(recyclerView.f3234c, recyclerView.f3249j0, c13038p);
        }

        /* JADX INFO: renamed from: T */
        public int m4324T(@NonNull View view) {
            return view.getBottom() + m4313M(view);
        }

        /* JADX INFO: renamed from: T0 */
        public void m4325T0(View view, C13038p c13038p) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0 == null || abstractC0760g0M3975n0.m4206w() || this.f3366a.m4631n(abstractC0760g0M3975n0.f3329a)) {
                return;
            }
            RecyclerView recyclerView = this.f3367b;
            mo3832U0(recyclerView.f3234c, recyclerView.f3249j0, view, c13038p);
        }

        /* JADX INFO: renamed from: U */
        public void mo4326U(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.m3976p0(view, rect);
        }

        /* JADX INFO: renamed from: U0 */
        public void mo3832U0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, @NonNull View view, @NonNull C13038p c13038p) {
            c13038p.m49780o0(C13038p.g.m49821b(mo3936q() ? m4356l0(view) : 0, 1, mo3934p() ? m4356l0(view) : 0, 1, false, false));
        }

        /* JADX INFO: renamed from: V */
        public int m4327V(@NonNull View view) {
            return view.getLeft() - m4339e0(view);
        }

        /* JADX INFO: renamed from: V0 */
        public View m4328V0(@NonNull View view, int i10) {
            return null;
        }

        /* JADX INFO: renamed from: W */
        public int m4329W(@NonNull View view) {
            Rect rect = ((C0771r) view.getLayoutParams()).f3391b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: W0 */
        public void mo3835W0(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }

        /* JADX INFO: renamed from: X */
        public int m4330X(@NonNull View view) {
            Rect rect = ((C0771r) view.getLayoutParams()).f3391b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: X0 */
        public void mo3837X0(@NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: Y */
        public int m4331Y(@NonNull View view) {
            return view.getRight() + m4360n0(view);
        }

        /* JADX INFO: renamed from: Y0 */
        public void mo3839Y0(@NonNull RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        /* JADX INFO: renamed from: Z */
        public int m4332Z(@NonNull View view) {
            return view.getTop() - m4366q0(view);
        }

        /* JADX INFO: renamed from: Z0 */
        public void mo3841Z0(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }

        /* JADX INFO: renamed from: a0 */
        public View m4333a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f3366a.m4631n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: a1 */
        public void m4334a1(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }

        /* JADX INFO: renamed from: b0 */
        public int m4335b0() {
            return this.f3383r;
        }

        /* JADX INFO: renamed from: b1 */
        public void mo3844b1(@NonNull RecyclerView recyclerView, int i10, int i11, Object obj) {
            m4334a1(recyclerView, i10, i11);
        }

        /* JADX INFO: renamed from: c0 */
        public int m4336c0() {
            return this.f3381p;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: c1 */
        public void mo3846c1(C0777x c0777x, C0752c0 c0752c0) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* JADX INFO: renamed from: d0 */
        public int m4337d0() {
            return this.f3367b.getLayoutDirection();
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: d1 */
        public void mo3848d1(C0752c0 c0752c0) {
        }

        /* JADX INFO: renamed from: e */
        public int m4338e() {
            RecyclerView recyclerView = this.f3367b;
            AbstractC0761h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo4216e();
            }
            return 0;
        }

        /* JADX INFO: renamed from: e0 */
        public int m4339e0(@NonNull View view) {
            return ((C0771r) view.getLayoutParams()).f3391b.left;
        }

        /* JADX INFO: renamed from: e1 */
        public void m4340e1(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, int i10, int i11) {
            this.f3367b.m3985C(i10, i11);
        }

        /* JADX INFO: renamed from: f0 */
        public int m4341f0() {
            return C0400o0.m2221A(this.f3367b);
        }

        @Deprecated
        /* JADX INFO: renamed from: f1 */
        public boolean m4342f1(@NonNull RecyclerView recyclerView, @NonNull View view, View view2) {
            return m4292C0() || recyclerView.m3989D0();
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: g */
        public void m4343g(View view) {
            m4346h(view, -1);
        }

        /* JADX INFO: renamed from: g0 */
        public int m4344g0() {
            return C0400o0.m2223B(this.f3367b);
        }

        /* JADX INFO: renamed from: g1 */
        public boolean m4345g1(@NonNull RecyclerView recyclerView, @NonNull C0752c0 c0752c0, @NonNull View view, View view2) {
            return m4342f1(recyclerView, view, view2);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: h */
        public void m4346h(View view, int i10) {
            m4353k(view, i10, true);
        }

        /* JADX INFO: renamed from: h0 */
        public int m4347h0() {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: h1 */
        public void mo3926h1(Parcelable parcelable) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: i */
        public void m4348i(View view) {
            m4350j(view, -1);
        }

        /* JADX INFO: renamed from: i0 */
        public int m4349i0() {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: i1 */
        public Parcelable mo3928i1() {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: j */
        public void m4350j(View view, int i10) {
            m4353k(view, i10, false);
        }

        /* JADX INFO: renamed from: j0 */
        public int m4351j0() {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: j1 */
        public void mo4352j1(int i10) {
        }

        /* JADX INFO: renamed from: k */
        public final void m4353k(View view, int i10, boolean z10) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (z10 || abstractC0760g0M3975n0.m4206w()) {
                this.f3367b.f3242g.m4813b(abstractC0760g0M3975n0);
            } else {
                this.f3367b.f3242g.m4827p(abstractC0760g0M3975n0);
            }
            C0771r c0771r = (C0771r) view.getLayoutParams();
            if (abstractC0760g0M3975n0.m4183M() || abstractC0760g0M3975n0.m4207x()) {
                if (abstractC0760g0M3975n0.m4207x()) {
                    abstractC0760g0M3975n0.m4182L();
                } else {
                    abstractC0760g0M3975n0.m4188e();
                }
                this.f3366a.m4620c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f3367b) {
                int iM4630m = this.f3366a.m4630m(view);
                if (i10 == -1) {
                    i10 = this.f3366a.m4624g();
                }
                if (iM4630m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f3367b.indexOfChild(view) + this.f3367b.m4032V());
                }
                if (iM4630m != i10) {
                    this.f3367b.f3256n.m4302G0(iM4630m, i10);
                }
            } else {
                this.f3366a.m4618a(view, i10, false);
                c0771r.f3392c = true;
                AbstractC0750b0 abstractC0750b0 = this.f3372g;
                if (abstractC0750b0 != null && abstractC0750b0.m4118h()) {
                    this.f3372g.m4121k(view);
                }
            }
            if (c0771r.f3393d) {
                if (RecyclerView.f3193G0) {
                    Log.d("RecyclerView", "consuming pending invalidate on child " + c0771r.f3390a);
                }
                abstractC0760g0M3975n0.f3329a.invalidate();
                c0771r.f3393d = false;
            }
        }

        /* JADX INFO: renamed from: k0 */
        public int m4354k0() {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: k1 */
        public void m4355k1(AbstractC0750b0 abstractC0750b0) {
            if (this.f3372g == abstractC0750b0) {
                this.f3372g = null;
            }
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: l */
        public void mo3931l(String str) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                recyclerView.m4082r(str);
            }
        }

        /* JADX INFO: renamed from: l0 */
        public int m4356l0(@NonNull View view) {
            return ((C0771r) view.getLayoutParams()).m4392b();
        }

        /* JADX INFO: renamed from: l1 */
        public boolean mo3858l1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f3367b;
            return mo4358m1(recyclerView.f3234c, recyclerView.f3249j0, i10, bundle);
        }

        /* JADX INFO: renamed from: m */
        public void m4357m(@NonNull View view, int i10) {
            m4359n(view, i10, (C0771r) view.getLayoutParams());
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0065 A[PHI: r11
          0x0065: PHI (r11v8 int) = (r11v5 int), (r11v18 int) binds: [B:27:0x0081, B:19:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: m1 */
        public boolean mo4358m1(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, int i10, Bundle bundle) {
            int iM4354k0;
            int iM4349i0;
            float f10;
            if (this.f3367b == null) {
                return false;
            }
            int iM4335b0 = m4335b0();
            int iM4370s0 = m4370s0();
            Rect rect = new Rect();
            if (this.f3367b.getMatrix().isIdentity() && this.f3367b.getGlobalVisibleRect(rect)) {
                iM4335b0 = rect.height();
                iM4370s0 = rect.width();
            }
            if (i10 == 4096) {
                iM4354k0 = this.f3367b.canScrollVertically(1) ? (iM4335b0 - m4354k0()) - m4347h0() : 0;
                if (this.f3367b.canScrollHorizontally(1)) {
                    iM4349i0 = (iM4370s0 - m4349i0()) - m4351j0();
                } else {
                    iM4349i0 = 0;
                }
            } else if (i10 != 8192) {
                iM4354k0 = 0;
                iM4349i0 = 0;
            } else {
                iM4354k0 = this.f3367b.canScrollVertically(-1) ? -((iM4335b0 - m4354k0()) - m4347h0()) : 0;
                if (this.f3367b.canScrollHorizontally(-1)) {
                    iM4349i0 = -((iM4370s0 - m4349i0()) - m4351j0());
                } else {
                    iM4349i0 = 0;
                }
            }
            if (iM4354k0 == 0 && iM4349i0 == 0) {
                return false;
            }
            if (bundle != null) {
                f10 = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                if (f10 < 0.0f) {
                    if (!RecyclerView.f3192F0) {
                        return false;
                    }
                    throw new IllegalArgumentException("attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value (" + f10 + ")");
                }
            } else {
                f10 = 1.0f;
            }
            if (Float.compare(f10, Float.POSITIVE_INFINITY) != 0) {
                if (Float.compare(1.0f, f10) != 0 && Float.compare(0.0f, f10) != 0) {
                    iM4349i0 = (int) (iM4349i0 * f10);
                    iM4354k0 = (int) (iM4354k0 * f10);
                }
                this.f3367b.m3984B1(iM4349i0, iM4354k0, null, Integer.MIN_VALUE, true);
                return true;
            }
            RecyclerView recyclerView = this.f3367b;
            AbstractC0761h abstractC0761h = recyclerView.f3254m;
            if (abstractC0761h == null) {
                return false;
            }
            if (i10 == 4096) {
                recyclerView.m3987C1(abstractC0761h.mo4216e() - 1);
            } else if (i10 == 8192) {
                recyclerView.m3987C1(0);
            }
            return true;
        }

        /* JADX INFO: renamed from: n */
        public void m4359n(@NonNull View view, int i10, C0771r c0771r) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0.m4206w()) {
                this.f3367b.f3242g.m4813b(abstractC0760g0M3975n0);
            } else {
                this.f3367b.f3242g.m4827p(abstractC0760g0M3975n0);
            }
            this.f3366a.m4620c(view, i10, c0771r, abstractC0760g0M3975n0.m4206w());
        }

        /* JADX INFO: renamed from: n0 */
        public int m4360n0(@NonNull View view) {
            return ((C0771r) view.getLayoutParams()).f3391b.right;
        }

        /* JADX INFO: renamed from: n1 */
        public boolean m4361n1(@NonNull View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f3367b;
            return m4363o1(recyclerView.f3234c, recyclerView.f3249j0, view, i10, bundle);
        }

        /* JADX INFO: renamed from: o */
        public void m4362o(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m4086s0(view));
            }
        }

        /* JADX INFO: renamed from: o0 */
        public int mo3862o0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView == null || recyclerView.f3254m == null || !mo3936q()) {
                return 1;
            }
            return this.f3367b.f3254m.mo4216e();
        }

        /* JADX INFO: renamed from: o1 */
        public boolean m4363o1(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0, @NonNull View view, int i10, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: p */
        public boolean mo3934p() {
            return false;
        }

        /* JADX INFO: renamed from: p0 */
        public int m4364p0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: p1 */
        public void m4365p1(@NonNull C0777x c0777x) {
            for (int iM4317O = m4317O() - 1; iM4317O >= 0; iM4317O--) {
                if (!RecyclerView.m3975n0(m4316N(iM4317O)).m4181K()) {
                    m4371s1(iM4317O, c0777x);
                }
            }
        }

        /* JADX INFO: renamed from: q */
        public boolean mo3936q() {
            return false;
        }

        /* JADX INFO: renamed from: q0 */
        public int m4366q0(@NonNull View view) {
            return ((C0771r) view.getLayoutParams()).f3391b.top;
        }

        /* JADX INFO: renamed from: q1 */
        public void m4367q1(C0777x c0777x) {
            int iM4445j = c0777x.m4445j();
            for (int i10 = iM4445j - 1; i10 >= 0; i10--) {
                View viewM4449n = c0777x.m4449n(i10);
                AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(viewM4449n);
                if (!abstractC0760g0M3975n0.m4181K()) {
                    abstractC0760g0M3975n0.m4178H(false);
                    if (abstractC0760g0M3975n0.m4208y()) {
                        this.f3367b.removeDetachedView(viewM4449n, false);
                    }
                    AbstractC0767n abstractC0767n = this.f3367b.f3221O;
                    if (abstractC0767n != null) {
                        abstractC0767n.mo4262j(abstractC0760g0M3975n0);
                    }
                    abstractC0760g0M3975n0.m4178H(true);
                    c0777x.m4421D(viewM4449n);
                }
            }
            c0777x.m4440e();
            if (iM4445j > 0) {
                this.f3367b.invalidate();
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo3866r(C0771r c0771r) {
            return c0771r != null;
        }

        /* JADX INFO: renamed from: r0 */
        public void m4368r0(@NonNull View view, boolean z10, @NonNull Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((C0771r) view.getLayoutParams()).f3391b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f3367b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f3367b.f3252l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: r1 */
        public void m4369r1(@NonNull View view, @NonNull C0777x c0777x) {
            m4375u1(view);
            c0777x.m4424G(view);
        }

        /* JADX INFO: renamed from: s0 */
        public int m4370s0() {
            return this.f3382q;
        }

        /* JADX INFO: renamed from: s1 */
        public void m4371s1(int i10, @NonNull C0777x c0777x) {
            View viewM4316N = m4316N(i10);
            m4377v1(i10);
            c0777x.m4424G(viewM4316N);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: t */
        public void mo3940t(int i10, int i11, C0752c0 c0752c0, c cVar) {
        }

        /* JADX INFO: renamed from: t0 */
        public int m4372t0() {
            return this.f3380o;
        }

        /* JADX INFO: renamed from: t1 */
        public boolean m4373t1(Runnable runnable) {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: u */
        public void mo3941u(int i10, c cVar) {
        }

        /* JADX INFO: renamed from: u0 */
        public boolean m4374u0() {
            int iM4317O = m4317O();
            for (int i10 = 0; i10 < iM4317O; i10++) {
                ViewGroup.LayoutParams layoutParams = m4316N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: u1 */
        public void m4375u1(View view) {
            this.f3366a.m4633p(view);
        }

        /* JADX INFO: renamed from: v */
        public int mo3943v(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: v0 */
        public boolean m4376v0() {
            return this.f3374i;
        }

        /* JADX INFO: renamed from: v1 */
        public void m4377v1(int i10) {
            if (m4316N(i10) != null) {
                this.f3366a.m4634q(i10);
            }
        }

        /* JADX INFO: renamed from: w */
        public int mo3873w(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: w0 */
        public boolean mo3944w0() {
            return this.f3375j;
        }

        /* JADX INFO: renamed from: w1 */
        public boolean m4378w1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10) {
            return mo4380x1(recyclerView, view, rect, z10, false);
        }

        /* JADX INFO: renamed from: x */
        public int mo3874x(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: x0 */
        public final boolean m4379x0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM4349i0 = m4349i0();
            int iM4354k0 = m4354k0();
            int iM4370s0 = m4370s0() - m4351j0();
            int iM4335b0 = m4335b0() - m4347h0();
            Rect rect = this.f3367b.f3248j;
            mo4326U(focusedChild, rect);
            return rect.left - i10 < iM4370s0 && rect.right - i10 > iM4349i0 && rect.top - i11 < iM4335b0 && rect.bottom - i11 > iM4354k0;
        }

        /* JADX INFO: renamed from: x1 */
        public boolean mo4380x1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            int[] iArrM4320Q = m4320Q(view, rect);
            int i10 = iArrM4320Q[0];
            int i11 = iArrM4320Q[1];
            if ((z11 && !m4379x0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.m4103y1(i10, i11);
            }
            return true;
        }

        /* JADX INFO: renamed from: y */
        public int mo3947y(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: y0 */
        public final boolean m4381y0() {
            return this.f3377l;
        }

        /* JADX INFO: renamed from: y1 */
        public void m4382y1() {
            RecyclerView recyclerView = this.f3367b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: z */
        public int mo3875z(@NonNull C0752c0 c0752c0) {
            return 0;
        }

        /* JADX INFO: renamed from: z0 */
        public boolean m4383z0(@NonNull C0777x c0777x, @NonNull C0752c0 c0752c0) {
            return false;
        }

        /* JADX INFO: renamed from: z1 */
        public void m4384z1() {
            this.f3373h = true;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$s */
    public interface InterfaceC0772s {
        /* JADX INFO: renamed from: a */
        void mo4396a(@NonNull View view);

        /* JADX INFO: renamed from: b */
        void mo4397b(@NonNull View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t */
    public static abstract class AbstractC0773t {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo4398a(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u */
    public interface InterfaceC0774u {
        /* JADX INFO: renamed from: a */
        void mo4399a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        /* JADX INFO: renamed from: b */
        boolean mo4400b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        void mo4401c(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v */
    public static abstract class AbstractC0775v {
        /* JADX INFO: renamed from: a */
        public void mo4402a(@NonNull RecyclerView recyclerView, int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo4403b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w */
    public static class C0776w {

        /* JADX INFO: renamed from: a */
        public SparseArray<a> f3394a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public int f3395b = 0;

        /* JADX INFO: renamed from: c */
        public Set<AbstractC0761h<?>> f3396c = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC0760g0> f3397a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public int f3398b = 5;

            /* JADX INFO: renamed from: c */
            public long f3399c = 0;

            /* JADX INFO: renamed from: d */
            public long f3400d = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m4404a() {
            this.f3395b++;
        }

        /* JADX INFO: renamed from: b */
        public void m4405b(@NonNull AbstractC0761h<?> abstractC0761h) {
            this.f3396c.add(abstractC0761h);
        }

        /* JADX INFO: renamed from: c */
        public void m4406c() {
            for (int i10 = 0; i10 < this.f3394a.size(); i10++) {
                a aVarValueAt = this.f3394a.valueAt(i10);
                ArrayList<AbstractC0760g0> arrayList = aVarValueAt.f3397a;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    AbstractC0760g0 abstractC0760g0 = arrayList.get(i11);
                    i11++;
                    C10222a.m40969a(abstractC0760g0.f3329a);
                }
                aVarValueAt.f3397a.clear();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m4407d() {
            this.f3395b--;
        }

        /* JADX INFO: renamed from: e */
        public void m4408e(@NonNull AbstractC0761h<?> abstractC0761h, boolean z10) {
            this.f3396c.remove(abstractC0761h);
            if (this.f3396c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f3394a.size(); i10++) {
                SparseArray<a> sparseArray = this.f3394a;
                ArrayList<AbstractC0760g0> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f3397a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    C10222a.m40969a(arrayList.get(i11).f3329a);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m4409f(int i10, long j10) {
            a aVarM4412i = m4412i(i10);
            aVarM4412i.f3400d = m4415l(aVarM4412i.f3400d, j10);
        }

        /* JADX INFO: renamed from: g */
        public void m4410g(int i10, long j10) {
            a aVarM4412i = m4412i(i10);
            aVarM4412i.f3399c = m4415l(aVarM4412i.f3399c, j10);
        }

        /* JADX INFO: renamed from: h */
        public AbstractC0760g0 m4411h(int i10) {
            a aVar = this.f3394a.get(i10);
            if (aVar == null || aVar.f3397a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0760g0> arrayList = aVar.f3397a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).m4202s()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        public final a m4412i(int i10) {
            a aVar = this.f3394a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f3394a.put(i10, aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: j */
        public void m4413j(AbstractC0761h<?> abstractC0761h, AbstractC0761h<?> abstractC0761h2, boolean z10) {
            if (abstractC0761h != null) {
                m4407d();
            }
            if (!z10 && this.f3395b == 0) {
                m4406c();
            }
            if (abstractC0761h2 != null) {
                m4404a();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m4414k(AbstractC0760g0 abstractC0760g0) {
            int iM4196m = abstractC0760g0.m4196m();
            ArrayList<AbstractC0760g0> arrayList = m4412i(iM4196m).f3397a;
            if (this.f3394a.get(iM4196m).f3398b <= arrayList.size()) {
                C10222a.m40969a(abstractC0760g0.f3329a);
            } else {
                if (RecyclerView.f3192F0 && arrayList.contains(abstractC0760g0)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                abstractC0760g0.m4175E();
                arrayList.add(abstractC0760g0);
            }
        }

        /* JADX INFO: renamed from: l */
        public long m4415l(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        /* JADX INFO: renamed from: m */
        public boolean m4416m(int i10, long j10, long j11) {
            long j12 = m4412i(i10).f3400d;
            return j12 == 0 || j10 + j12 < j11;
        }

        /* JADX INFO: renamed from: n */
        public boolean m4417n(int i10, long j10, long j11) {
            long j12 = m4412i(i10).f3399c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x */
    public final class C0777x {

        /* JADX INFO: renamed from: a */
        public final ArrayList<AbstractC0760g0> f3401a;

        /* JADX INFO: renamed from: b */
        public ArrayList<AbstractC0760g0> f3402b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<AbstractC0760g0> f3403c;

        /* JADX INFO: renamed from: d */
        public final List<AbstractC0760g0> f3404d;

        /* JADX INFO: renamed from: e */
        public int f3405e;

        /* JADX INFO: renamed from: f */
        public int f3406f;

        /* JADX INFO: renamed from: g */
        public C0776w f3407g;

        public C0777x() {
            ArrayList<AbstractC0760g0> arrayList = new ArrayList<>();
            this.f3401a = arrayList;
            this.f3402b = null;
            this.f3403c = new ArrayList<>();
            this.f3404d = Collections.unmodifiableList(arrayList);
            this.f3405e = 2;
            this.f3406f = 2;
        }

        /* JADX INFO: renamed from: A */
        public void m4418A() {
            for (int i10 = 0; i10 < this.f3403c.size(); i10++) {
                C10222a.m40969a(this.f3403c.get(i10).f3329a);
            }
            m4419B(RecyclerView.this.f3254m);
        }

        /* JADX INFO: renamed from: B */
        public final void m4419B(AbstractC0761h<?> abstractC0761h) {
            m4420C(abstractC0761h, false);
        }

        /* JADX INFO: renamed from: C */
        public final void m4420C(AbstractC0761h<?> abstractC0761h, boolean z10) {
            C0776w c0776w = this.f3407g;
            if (c0776w != null) {
                c0776w.m4408e(abstractC0761h, z10);
            }
        }

        /* JADX INFO: renamed from: D */
        public void m4421D(View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            abstractC0760g0M3975n0.f3342n = null;
            abstractC0760g0M3975n0.f3343o = false;
            abstractC0760g0M3975n0.m4188e();
            m4425H(abstractC0760g0M3975n0);
        }

        /* JADX INFO: renamed from: E */
        public void m4422E() {
            for (int size = this.f3403c.size() - 1; size >= 0; size--) {
                m4423F(size);
            }
            this.f3403c.clear();
            if (RecyclerView.f3198L0) {
                RecyclerView.this.f3247i0.m4723b();
            }
        }

        /* JADX INFO: renamed from: F */
        public void m4423F(int i10) {
            if (RecyclerView.f3193G0) {
                Log.d("RecyclerView", "Recycling cached view at index " + i10);
            }
            AbstractC0760g0 abstractC0760g0 = this.f3403c.get(i10);
            if (RecyclerView.f3193G0) {
                Log.d("RecyclerView", "CachedViewHolder to be recycled: " + abstractC0760g0);
            }
            m4436a(abstractC0760g0, true);
            this.f3403c.remove(i10);
        }

        /* JADX INFO: renamed from: G */
        public void m4424G(@NonNull View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (abstractC0760g0M3975n0.m4208y()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC0760g0M3975n0.m4207x()) {
                abstractC0760g0M3975n0.m4182L();
            } else if (abstractC0760g0M3975n0.m4183M()) {
                abstractC0760g0M3975n0.m4188e();
            }
            m4425H(abstractC0760g0M3975n0);
            if (RecyclerView.this.f3221O == null || abstractC0760g0M3975n0.m4205v()) {
                return;
            }
            RecyclerView.this.f3221O.mo4262j(abstractC0760g0M3975n0);
        }

        /* JADX INFO: renamed from: H */
        public void m4425H(AbstractC0760g0 abstractC0760g0) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (abstractC0760g0.m4207x() || abstractC0760g0.f3329a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(abstractC0760g0.m4207x());
                sb2.append(" isAttached:");
                sb2.append(abstractC0760g0.f3329a.getParent() != null);
                sb2.append(RecyclerView.this.m4032V());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (abstractC0760g0.m4208y()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0760g0 + RecyclerView.this.m4032V());
            }
            if (abstractC0760g0.m4181K()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m4032V());
            }
            boolean zM4191h = abstractC0760g0.m4191h();
            AbstractC0761h abstractC0761h = RecyclerView.this.f3254m;
            boolean z13 = abstractC0761h != null && zM4191h && abstractC0761h.m4233v(abstractC0760g0);
            if (RecyclerView.f3192F0 && this.f3403c.contains(abstractC0760g0)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + abstractC0760g0 + RecyclerView.this.m4032V());
            }
            if (z13 || abstractC0760g0.m4205v()) {
                if (this.f3406f <= 0 || abstractC0760g0.m4200q(526)) {
                    z10 = false;
                } else {
                    int size = this.f3403c.size();
                    if (size >= this.f3406f && size > 0) {
                        m4423F(0);
                        size--;
                    }
                    if (RecyclerView.f3198L0 && size > 0 && !RecyclerView.this.f3247i0.m4725d(abstractC0760g0.f3331c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f3247i0.m4725d(this.f3403c.get(i10).f3331c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f3403c.add(size, abstractC0760g0);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    m4436a(abstractC0760g0, true);
                }
                z11 = z10;
            } else {
                if (RecyclerView.f3193G0) {
                    Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + RecyclerView.this.m4032V());
                }
                z12 = false;
            }
            RecyclerView.this.f3242g.m4828q(abstractC0760g0);
            if (z11 || z12 || !zM4191h) {
                return;
            }
            C10222a.m40969a(abstractC0760g0.f3329a);
            abstractC0760g0.f3347s = null;
            abstractC0760g0.f3346r = null;
        }

        /* JADX INFO: renamed from: I */
        public void m4426I(View view) {
            AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(view);
            if (!abstractC0760g0M3975n0.m4200q(12) && abstractC0760g0M3975n0.m4209z() && !RecyclerView.this.m4085s(abstractC0760g0M3975n0)) {
                if (this.f3402b == null) {
                    this.f3402b = new ArrayList<>();
                }
                abstractC0760g0M3975n0.m4179I(this, true);
                this.f3402b.add(abstractC0760g0M3975n0);
                return;
            }
            if (!abstractC0760g0M3975n0.m4204u() || abstractC0760g0M3975n0.m4206w() || RecyclerView.this.f3254m.m4220i()) {
                abstractC0760g0M3975n0.m4179I(this, false);
                this.f3401a.add(abstractC0760g0M3975n0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m4032V());
            }
        }

        /* JADX INFO: renamed from: J */
        public void m4427J(C0776w c0776w) {
            m4419B(RecyclerView.this.f3254m);
            C0776w c0776w2 = this.f3407g;
            if (c0776w2 != null) {
                c0776w2.m4407d();
            }
            this.f3407g = c0776w;
            if (c0776w != null && RecyclerView.this.getAdapter() != null) {
                this.f3407g.m4404a();
            }
            m4456u();
        }

        /* JADX INFO: renamed from: K */
        public void m4428K(AbstractC0756e0 abstractC0756e0) {
        }

        /* JADX INFO: renamed from: L */
        public void m4429L(int i10) {
            this.f3405e = i10;
            m4433P();
        }

        /* JADX INFO: renamed from: M */
        public final boolean m4430M(@NonNull AbstractC0760g0 abstractC0760g0, int i10, int i11, long j10) {
            abstractC0760g0.f3347s = null;
            abstractC0760g0.f3346r = RecyclerView.this;
            int iM4196m = abstractC0760g0.m4196m();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z10 = false;
            if (j10 != Long.MAX_VALUE && !this.f3407g.m4416m(iM4196m, nanoTime, j10)) {
                return false;
            }
            if (abstractC0760g0.m4208y()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(abstractC0760g0.f3329a, recyclerView.getChildCount(), abstractC0760g0.f3329a.getLayoutParams());
                z10 = true;
            }
            RecyclerView.this.f3254m.m4212a(abstractC0760g0, i10);
            if (z10) {
                RecyclerView.this.detachViewFromParent(abstractC0760g0.f3329a);
            }
            this.f3407g.m4409f(abstractC0760g0.m4196m(), RecyclerView.this.getNanoTime() - nanoTime);
            m4437b(abstractC0760g0);
            if (RecyclerView.this.f3249j0.m4138e()) {
                abstractC0760g0.f3335g = i11;
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0217  */
        /* JADX WARN: Code duplicated, block: B:103:0x021d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:105:0x0220  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:72:0x0171  */
        /* JADX WARN: Code duplicated, block: B:78:0x019d  */
        /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:96:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:97:0x0201  */
        /* JADX WARN: Code duplicated, block: B:99:0x0209  */
        /* JADX INFO: renamed from: N */
        public AbstractC0760g0 m4431N(int i10, boolean z10, long j10) {
            AbstractC0760g0 abstractC0760g0M4214c;
            boolean z11;
            AbstractC0760g0 abstractC0760g0;
            boolean z12;
            boolean zM4430M;
            ViewGroup.LayoutParams layoutParams;
            C0771r c0771r;
            int iM4584m;
            RecyclerView recyclerViewM3967b0;
            if (i10 < 0 || i10 >= RecyclerView.this.f3249j0.m4135b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f3249j0.m4135b() + RecyclerView.this.m4032V());
            }
            if (RecyclerView.this.f3249j0.m4138e()) {
                abstractC0760g0M4214c = m4443h(i10);
                if (abstractC0760g0M4214c != null) {
                    z11 = true;
                }
                if (abstractC0760g0M4214c == null && (abstractC0760g0M4214c = m4448m(i10, z10)) != null) {
                    if (m4434Q(abstractC0760g0M4214c)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            abstractC0760g0M4214c.m4185b(4);
                            if (abstractC0760g0M4214c.m4207x()) {
                                RecyclerView.this.removeDetachedView(abstractC0760g0M4214c.f3329a, false);
                                abstractC0760g0M4214c.m4182L();
                            } else if (abstractC0760g0M4214c.m4183M()) {
                                abstractC0760g0M4214c.m4188e();
                            }
                            m4425H(abstractC0760g0M4214c);
                        }
                        abstractC0760g0M4214c = null;
                    }
                }
                if (abstractC0760g0M4214c == null) {
                    iM4584m = RecyclerView.this.f3238e.m4584m(i10);
                    if (iM4584m >= 0 || iM4584m >= RecyclerView.this.f3254m.mo4216e()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM4584m + ").state:" + RecyclerView.this.f3249j0.m4135b() + RecyclerView.this.m4032V());
                    }
                    int iMo4218g = RecyclerView.this.f3254m.mo4218g(iM4584m);
                    if (RecyclerView.this.f3254m.m4220i() && (abstractC0760g0M4214c = m4447l(RecyclerView.this.f3254m.mo4217f(iM4584m), iMo4218g, z10)) != null) {
                        abstractC0760g0M4214c.f3331c = iM4584m;
                        z11 = true;
                    }
                    if (abstractC0760g0M4214c == null) {
                        if (RecyclerView.f3193G0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i10 + ") fetching from shared pool");
                        }
                        abstractC0760g0M4214c = m4444i().m4411h(iMo4218g);
                        if (abstractC0760g0M4214c != null) {
                            abstractC0760g0M4214c.m4175E();
                            if (RecyclerView.f3196J0) {
                                m4453r(abstractC0760g0M4214c);
                            }
                        }
                    }
                    if (abstractC0760g0M4214c == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f3407g.m4417n(iMo4218g, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        abstractC0760g0M4214c = recyclerView.f3254m.m4214c(recyclerView, iMo4218g);
                        if (RecyclerView.f3198L0 && (recyclerViewM3967b0 = RecyclerView.m3967b0(abstractC0760g0M4214c.f3329a)) != null) {
                            abstractC0760g0M4214c.f3330b = new WeakReference<>(recyclerViewM3967b0);
                        }
                        this.f3407g.m4410g(iMo4218g, RecyclerView.this.getNanoTime() - nanoTime);
                        if (RecyclerView.f3193G0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                    }
                }
                abstractC0760g0 = abstractC0760g0M4214c;
                z12 = z11;
                if (z12 && !RecyclerView.this.f3249j0.m4138e() && abstractC0760g0.m4200q(8192)) {
                    abstractC0760g0.m4177G(0, 8192);
                    if (RecyclerView.this.f3249j0.f3310k) {
                        int iM4253e = AbstractC0767n.m4253e(abstractC0760g0) | Barcode.FORMAT_AZTEC;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.m4045b1(abstractC0760g0, recyclerView2.f3221O.m4272t(recyclerView2.f3249j0, abstractC0760g0, iM4253e, abstractC0760g0.m4199p()));
                    }
                }
                if (RecyclerView.this.f3249j0.m4138e() || !abstractC0760g0.m4203t()) {
                    if (abstractC0760g0.m4203t() || abstractC0760g0.m4171A() || abstractC0760g0.m4204u()) {
                        if (!RecyclerView.f3192F0 && abstractC0760g0.m4206w()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + abstractC0760g0 + RecyclerView.this.m4032V());
                        }
                        zM4430M = m4430M(abstractC0760g0, RecyclerView.this.f3238e.m4584m(i10), i10, j10);
                    }
                    layoutParams = abstractC0760g0.f3329a.getLayoutParams();
                    if (layoutParams == null) {
                        c0771r = (C0771r) RecyclerView.this.generateDefaultLayoutParams();
                        abstractC0760g0.f3329a.setLayoutParams(c0771r);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        c0771r = (C0771r) layoutParams;
                    } else {
                        c0771r = (C0771r) RecyclerView.this.generateLayoutParams(layoutParams);
                        abstractC0760g0.f3329a.setLayoutParams(c0771r);
                    }
                    c0771r.f3390a = abstractC0760g0;
                    c0771r.f3393d = !z12 && zM4430M;
                    return abstractC0760g0;
                }
                abstractC0760g0.f3335g = i10;
                zM4430M = false;
                layoutParams = abstractC0760g0.f3329a.getLayoutParams();
                if (layoutParams == null) {
                    c0771r = (C0771r) RecyclerView.this.generateDefaultLayoutParams();
                    abstractC0760g0.f3329a.setLayoutParams(c0771r);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    c0771r = (C0771r) RecyclerView.this.generateLayoutParams(layoutParams);
                    abstractC0760g0.f3329a.setLayoutParams(c0771r);
                } else {
                    c0771r = (C0771r) layoutParams;
                }
                c0771r.f3390a = abstractC0760g0;
                c0771r.f3393d = !z12 && zM4430M;
                return abstractC0760g0;
            }
            abstractC0760g0M4214c = null;
            z11 = false;
            if (abstractC0760g0M4214c == null) {
                if (m4434Q(abstractC0760g0M4214c)) {
                    if (!z10) {
                        abstractC0760g0M4214c.m4185b(4);
                        if (abstractC0760g0M4214c.m4207x()) {
                            RecyclerView.this.removeDetachedView(abstractC0760g0M4214c.f3329a, false);
                            abstractC0760g0M4214c.m4182L();
                        } else if (abstractC0760g0M4214c.m4183M()) {
                            abstractC0760g0M4214c.m4188e();
                        }
                        m4425H(abstractC0760g0M4214c);
                    }
                    abstractC0760g0M4214c = null;
                } else {
                    z11 = true;
                }
            }
            if (abstractC0760g0M4214c == null) {
                iM4584m = RecyclerView.this.f3238e.m4584m(i10);
                if (iM4584m >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM4584m + ").state:" + RecyclerView.this.f3249j0.m4135b() + RecyclerView.this.m4032V());
            }
            abstractC0760g0 = abstractC0760g0M4214c;
            z12 = z11;
            if (z12) {
                abstractC0760g0.m4177G(0, 8192);
                if (RecyclerView.this.f3249j0.f3310k) {
                    int iM4253e2 = AbstractC0767n.m4253e(abstractC0760g0) | Barcode.FORMAT_AZTEC;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.m4045b1(abstractC0760g0, recyclerView3.f3221O.m4272t(recyclerView3.f3249j0, abstractC0760g0, iM4253e2, abstractC0760g0.m4199p()));
                }
            }
            if (RecyclerView.this.f3249j0.m4138e()) {
                if (abstractC0760g0.m4203t()) {
                }
                if (!RecyclerView.f3192F0) {
                }
                zM4430M = m4430M(abstractC0760g0, RecyclerView.this.f3238e.m4584m(i10), i10, j10);
            } else {
                if (abstractC0760g0.m4203t()) {
                }
                if (!RecyclerView.f3192F0) {
                }
                zM4430M = m4430M(abstractC0760g0, RecyclerView.this.f3238e.m4584m(i10), i10, j10);
            }
            layoutParams = abstractC0760g0.f3329a.getLayoutParams();
            if (layoutParams == null) {
                c0771r = (C0771r) RecyclerView.this.generateDefaultLayoutParams();
                abstractC0760g0.f3329a.setLayoutParams(c0771r);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                c0771r = (C0771r) RecyclerView.this.generateLayoutParams(layoutParams);
                abstractC0760g0.f3329a.setLayoutParams(c0771r);
            } else {
                c0771r = (C0771r) layoutParams;
            }
            c0771r.f3390a = abstractC0760g0;
            c0771r.f3393d = !z12 && zM4430M;
            return abstractC0760g0;
        }

        /* JADX INFO: renamed from: O */
        public void m4432O(AbstractC0760g0 abstractC0760g0) {
            if (abstractC0760g0.f3343o) {
                this.f3402b.remove(abstractC0760g0);
            } else {
                this.f3401a.remove(abstractC0760g0);
            }
            abstractC0760g0.f3342n = null;
            abstractC0760g0.f3343o = false;
            abstractC0760g0.m4188e();
        }

        /* JADX INFO: renamed from: P */
        public void m4433P() {
            AbstractC0770q abstractC0770q = RecyclerView.this.f3256n;
            this.f3406f = this.f3405e + (abstractC0770q != null ? abstractC0770q.f3378m : 0);
            for (int size = this.f3403c.size() - 1; size >= 0 && this.f3403c.size() > this.f3406f; size--) {
                m4423F(size);
            }
        }

        /* JADX INFO: renamed from: Q */
        public boolean m4434Q(AbstractC0760g0 abstractC0760g0) {
            if (abstractC0760g0.m4206w()) {
                if (!RecyclerView.f3192F0 || RecyclerView.this.f3249j0.m4138e()) {
                    return RecyclerView.this.f3249j0.m4138e();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.m4032V());
            }
            int i10 = abstractC0760g0.f3331c;
            if (i10 >= 0 && i10 < RecyclerView.this.f3254m.mo4216e()) {
                if (RecyclerView.this.f3249j0.m4138e() || RecyclerView.this.f3254m.mo4218g(abstractC0760g0.f3331c) == abstractC0760g0.m4196m()) {
                    return !RecyclerView.this.f3254m.m4220i() || abstractC0760g0.m4195l() == RecyclerView.this.f3254m.mo4217f(abstractC0760g0.f3331c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0760g0 + RecyclerView.this.m4032V());
        }

        /* JADX INFO: renamed from: R */
        public void m4435R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f3403c.size() - 1; size >= 0; size--) {
                AbstractC0760g0 abstractC0760g0 = this.f3403c.get(size);
                if (abstractC0760g0 != null && (i12 = abstractC0760g0.f3331c) >= i10 && i12 < i13) {
                    abstractC0760g0.m4185b(2);
                    m4423F(size);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4436a(@NonNull AbstractC0760g0 abstractC0760g0, boolean z10) {
            RecyclerView.m3978u(abstractC0760g0);
            View view = abstractC0760g0.f3329a;
            C0801p c0801p = RecyclerView.this.f3263q0;
            if (c0801p != null) {
                C0359a c0359aM4777n = c0801p.m4777n();
                C0400o0.m2283m0(view, c0359aM4777n instanceof C0801p.a ? ((C0801p.a) c0359aM4777n).m4779n(view) : null);
            }
            if (z10) {
                m4442g(abstractC0760g0);
            }
            abstractC0760g0.f3347s = null;
            abstractC0760g0.f3346r = null;
            m4444i().m4414k(abstractC0760g0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4437b(AbstractC0760g0 abstractC0760g0) {
            if (RecyclerView.this.m3986C0()) {
                View view = abstractC0760g0.f3329a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                C0801p c0801p = RecyclerView.this.f3263q0;
                if (c0801p == null) {
                    return;
                }
                C0359a c0359aM4777n = c0801p.m4777n();
                if (c0359aM4777n instanceof C0801p.a) {
                    ((C0801p.a) c0359aM4777n).m4780o(view);
                }
                C0400o0.m2283m0(view, c0359aM4777n);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m4438c() {
            this.f3401a.clear();
            m4422E();
        }

        /* JADX INFO: renamed from: d */
        public void m4439d() {
            int size = this.f3403c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3403c.get(i10).m4186c();
            }
            int size2 = this.f3401a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f3401a.get(i11).m4186c();
            }
            ArrayList<AbstractC0760g0> arrayList = this.f3402b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f3402b.get(i12).m4186c();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public void m4440e() {
            this.f3401a.clear();
            ArrayList<AbstractC0760g0> arrayList = this.f3402b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public int m4441f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f3249j0.m4135b()) {
                return !RecyclerView.this.f3249j0.m4138e() ? i10 : RecyclerView.this.f3238e.m4584m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f3249j0.m4135b() + RecyclerView.this.m4032V());
        }

        /* JADX INFO: renamed from: g */
        public void m4442g(@NonNull AbstractC0760g0 abstractC0760g0) {
            InterfaceC0778y interfaceC0778y = RecyclerView.this.f3258o;
            if (interfaceC0778y != null) {
                interfaceC0778y.m4462a(abstractC0760g0);
            }
            int size = RecyclerView.this.f3260p.size();
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.this.f3260p.get(i10).m4462a(abstractC0760g0);
            }
            AbstractC0761h abstractC0761h = RecyclerView.this.f3254m;
            if (abstractC0761h != null) {
                abstractC0761h.m4236y(abstractC0760g0);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3249j0 != null) {
                recyclerView.f3242g.m4828q(abstractC0760g0);
            }
            if (RecyclerView.f3193G0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + abstractC0760g0);
            }
        }

        /* JADX INFO: renamed from: h */
        public AbstractC0760g0 m4443h(int i10) {
            int size;
            int iM4584m;
            ArrayList<AbstractC0760g0> arrayList = this.f3402b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC0760g0 abstractC0760g0 = this.f3402b.get(i11);
                    if (!abstractC0760g0.m4183M() && abstractC0760g0.m4197n() == i10) {
                        abstractC0760g0.m4185b(32);
                        return abstractC0760g0;
                    }
                }
                if (RecyclerView.this.f3254m.m4220i() && (iM4584m = RecyclerView.this.f3238e.m4584m(i10)) > 0 && iM4584m < RecyclerView.this.f3254m.mo4216e()) {
                    long jMo4217f = RecyclerView.this.f3254m.mo4217f(iM4584m);
                    for (int i12 = 0; i12 < size; i12++) {
                        AbstractC0760g0 abstractC0760g1 = this.f3402b.get(i12);
                        if (!abstractC0760g1.m4183M() && abstractC0760g1.m4195l() == jMo4217f) {
                            abstractC0760g1.m4185b(32);
                            return abstractC0760g1;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        public C0776w m4444i() {
            if (this.f3407g == null) {
                this.f3407g = new C0776w();
                m4456u();
            }
            return this.f3407g;
        }

        /* JADX INFO: renamed from: j */
        public int m4445j() {
            return this.f3401a.size();
        }

        @NonNull
        /* JADX INFO: renamed from: k */
        public List<AbstractC0760g0> m4446k() {
            return this.f3404d;
        }

        /* JADX INFO: renamed from: l */
        public AbstractC0760g0 m4447l(long j10, int i10, boolean z10) {
            for (int size = this.f3401a.size() - 1; size >= 0; size--) {
                AbstractC0760g0 abstractC0760g0 = this.f3401a.get(size);
                if (abstractC0760g0.m4195l() == j10 && !abstractC0760g0.m4183M()) {
                    if (i10 == abstractC0760g0.m4196m()) {
                        abstractC0760g0.m4185b(32);
                        if (abstractC0760g0.m4206w() && !RecyclerView.this.f3249j0.m4138e()) {
                            abstractC0760g0.m4177G(2, 14);
                        }
                        return abstractC0760g0;
                    }
                    if (!z10) {
                        this.f3401a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC0760g0.f3329a, false);
                        m4421D(abstractC0760g0.f3329a);
                    }
                }
            }
            int size2 = this.f3403c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0760g0 abstractC0760g1 = this.f3403c.get(size2);
                if (abstractC0760g1.m4195l() == j10 && !abstractC0760g1.m4202s()) {
                    if (i10 == abstractC0760g1.m4196m()) {
                        if (!z10) {
                            this.f3403c.remove(size2);
                        }
                        return abstractC0760g1;
                    }
                    if (!z10) {
                        m4423F(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public AbstractC0760g0 m4448m(int i10, boolean z10) {
            View viewM4622e;
            int size = this.f3401a.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC0760g0 abstractC0760g0 = this.f3401a.get(i11);
                if (!abstractC0760g0.m4183M() && abstractC0760g0.m4197n() == i10 && !abstractC0760g0.m4204u() && (RecyclerView.this.f3249j0.f3307h || !abstractC0760g0.m4206w())) {
                    abstractC0760g0.m4185b(32);
                    return abstractC0760g0;
                }
            }
            if (!z10 && (viewM4622e = RecyclerView.this.f3240f.m4622e(i10)) != null) {
                AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(viewM4622e);
                RecyclerView.this.f3240f.m4636s(viewM4622e);
                int iM4630m = RecyclerView.this.f3240f.m4630m(viewM4622e);
                if (iM4630m != -1) {
                    RecyclerView.this.f3240f.m4621d(iM4630m);
                    m4426I(viewM4622e);
                    abstractC0760g0M3975n0.m4185b(8224);
                    return abstractC0760g0M3975n0;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC0760g0M3975n0 + RecyclerView.this.m4032V());
            }
            int size2 = this.f3403c.size();
            for (int i12 = 0; i12 < size2; i12++) {
                AbstractC0760g0 abstractC0760g1 = this.f3403c.get(i12);
                if (!abstractC0760g1.m4204u() && abstractC0760g1.m4197n() == i10 && !abstractC0760g1.m4202s()) {
                    if (!z10) {
                        this.f3403c.remove(i12);
                    }
                    if (RecyclerView.f3193G0) {
                        Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i10 + ") found match in cache: " + abstractC0760g1);
                    }
                    return abstractC0760g1;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: n */
        public View m4449n(int i10) {
            return this.f3401a.get(i10).f3329a;
        }

        @NonNull
        /* JADX INFO: renamed from: o */
        public View m4450o(int i10) {
            return m4451p(i10, false);
        }

        /* JADX INFO: renamed from: p */
        public View m4451p(int i10, boolean z10) {
            return m4431N(i10, z10, Long.MAX_VALUE).f3329a;
        }

        /* JADX INFO: renamed from: q */
        public final void m4452q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m4452q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m4453r(AbstractC0760g0 abstractC0760g0) {
            View view = abstractC0760g0.f3329a;
            if (view instanceof ViewGroup) {
                m4452q((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: s */
        public void m4454s() {
            int size = this.f3403c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C0771r c0771r = (C0771r) this.f3403c.get(i10).f3329a.getLayoutParams();
                if (c0771r != null) {
                    c0771r.f3392c = true;
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public void m4455t() {
            int size = this.f3403c.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC0760g0 abstractC0760g0 = this.f3403c.get(i10);
                if (abstractC0760g0 != null) {
                    abstractC0760g0.m4185b(6);
                    abstractC0760g0.m4184a(null);
                }
            }
            AbstractC0761h abstractC0761h = RecyclerView.this.f3254m;
            if (abstractC0761h == null || !abstractC0761h.m4220i()) {
                m4422E();
            }
        }

        /* JADX INFO: renamed from: u */
        public final void m4456u() {
            if (this.f3407g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f3254m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f3407g.m4405b(RecyclerView.this.f3254m);
            }
        }

        /* JADX INFO: renamed from: v */
        public void m4457v(int i10, int i11) {
            int size = this.f3403c.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC0760g0 abstractC0760g0 = this.f3403c.get(i12);
                if (abstractC0760g0 != null && abstractC0760g0.f3331c >= i10) {
                    if (RecyclerView.f3193G0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i12 + " holder " + abstractC0760g0 + " now at position " + (abstractC0760g0.f3331c + i11));
                    }
                    abstractC0760g0.m4172B(i11, false);
                }
            }
        }

        /* JADX INFO: renamed from: w */
        public void m4458w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f3403c.size();
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC0760g0 abstractC0760g0 = this.f3403c.get(i16);
                if (abstractC0760g0 != null && (i15 = abstractC0760g0.f3331c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        abstractC0760g0.m4172B(i11 - i10, false);
                    } else {
                        abstractC0760g0.m4172B(i12, false);
                    }
                    if (RecyclerView.f3193G0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i16 + " holder " + abstractC0760g0);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: x */
        public void m4459x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f3403c.size() - 1; size >= 0; size--) {
                AbstractC0760g0 abstractC0760g0 = this.f3403c.get(size);
                if (abstractC0760g0 != null) {
                    int i13 = abstractC0760g0.f3331c;
                    if (i13 >= i12) {
                        if (RecyclerView.f3193G0) {
                            Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + abstractC0760g0 + " now at position " + (abstractC0760g0.f3331c - i11));
                        }
                        abstractC0760g0.m4172B(-i11, z10);
                    } else if (i13 >= i10) {
                        abstractC0760g0.m4185b(8);
                        m4423F(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public void m4460y(AbstractC0761h<?> abstractC0761h, AbstractC0761h<?> abstractC0761h2, boolean z10) {
            m4438c();
            m4420C(abstractC0761h, true);
            m4444i().m4413j(abstractC0761h, abstractC0761h2, z10);
            m4456u();
        }

        /* JADX INFO: renamed from: z */
        public void m4461z() {
            m4456u();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y */
    public interface InterfaceC0778y {
        /* JADX INFO: renamed from: a */
        void m4462a(@NonNull AbstractC0760g0 abstractC0760g0);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z */
    public class C0779z extends AbstractC0763j {
        public C0779z() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: a */
        public void mo4246a() {
            RecyclerView.this.m4082r(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3249j0.f3306g = true;
            recyclerView.m4041Z0(true);
            if (RecyclerView.this.f3238e.m4587p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: c */
        public void mo4248c(int i10, int i11, Object obj) {
            RecyclerView.this.m4082r(null);
            if (RecyclerView.this.f3238e.m4589r(i10, i11, obj)) {
                m4463g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: d */
        public void mo4249d(int i10, int i11) {
            RecyclerView.this.m4082r(null);
            if (RecyclerView.this.f3238e.m4590s(i10, i11)) {
                m4463g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: e */
        public void mo4250e(int i10, int i11, int i12) {
            RecyclerView.this.m4082r(null);
            if (RecyclerView.this.f3238e.m4591t(i10, i11, i12)) {
                m4463g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: f */
        public void mo4251f(int i10, int i11) {
            RecyclerView.this.m4082r(null);
            if (RecyclerView.this.f3238e.m4592u(i10, i11)) {
                m4463g();
            }
        }

        /* JADX INFO: renamed from: g */
        public void m4463g() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3270u && recyclerView.f3268t) {
                C0400o0.m2267e0(recyclerView, recyclerView.f3246i);
            } else {
                recyclerView.f3206C = true;
                recyclerView.requestLayout();
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f3199M0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f3200N0 = new InterpolatorC0751c();
        f3201O0 = new C0754d0();
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: G1 */
    private boolean m3966G1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f3217K;
        if (edgeEffect == null || C3548e.m18811b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            C3548e.m18813d(this.f3217K, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f3219M;
        if (edgeEffect2 != null && C3548e.m18811b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            C3548e.m18813d(this.f3219M, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.f3218L;
        if (edgeEffect3 != null && C3548e.m18811b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            C3548e.m18813d(this.f3218L, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f3220N;
        if (edgeEffect4 == null || C3548e.m18811b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        C3548e.m18813d(this.f3220N, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public static RecyclerView m3967b0(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewM3967b0 = m3967b0(viewGroup.getChildAt(i10));
            if (recyclerViewM3967b0 != null) {
                return recyclerViewM3967b0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    private int m3972f1(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f3218L;
        float f11 = 0.0f;
        if (edgeEffect == null || C3548e.m18811b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f3220N;
            if (edgeEffect2 != null && C3548e.m18811b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f3220N.onRelease();
                } else {
                    float fM18813d = C3548e.m18813d(this.f3220N, height, 1.0f - width);
                    if (C3548e.m18811b(this.f3220N) == 0.0f) {
                        this.f3220N.onRelease();
                    }
                    f11 = fM18813d;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f3218L.onRelease();
            } else {
                float f12 = -C3548e.m18813d(this.f3218L, -height, width);
                if (C3548e.m18811b(this.f3218L) == 0.0f) {
                    this.f3218L.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private C0411u getScrollingChildHelper() {
        if (this.f3267s0 == null) {
            this.f3267s0 = new C0411u(this);
        }
        return this.f3267s0;
    }

    /* JADX INFO: renamed from: n0 */
    public static AbstractC0760g0 m3975n0(View view) {
        if (view == null) {
            return null;
        }
        return ((C0771r) view.getLayoutParams()).f3390a;
    }

    /* JADX INFO: renamed from: p0 */
    public static void m3976p0(View view, Rect rect) {
        C0771r c0771r = (C0771r) view.getLayoutParams();
        Rect rect2 = c0771r.f3391b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0771r).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0771r).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin);
    }

    public static void setDebugAssertionsEnabled(boolean z10) {
        f3192F0 = z10;
    }

    public static void setVerboseLoggingEnabled(boolean z10) {
        f3193G0 = z10;
    }

    /* JADX INFO: renamed from: t0 */
    private float m3977t0(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f3230a * 0.015f));
        float f10 = f3195I0;
        return (float) (((double) (this.f3230a * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: u */
    public static void m3978u(@NonNull AbstractC0760g0 abstractC0760g0) {
        WeakReference<RecyclerView> weakReference = abstractC0760g0.f3330b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC0760g0.f3329a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC0760g0.f3330b = null;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m3979A() {
        if (!this.f3274w || this.f3212F) {
            Trace.beginSection("RV FullInvalidate");
            m3999H();
            Trace.endSection();
            return;
        }
        if (this.f3238e.m4587p()) {
            if (!this.f3238e.m4586o(4) || this.f3238e.m4586o(11)) {
                if (this.f3238e.m4587p()) {
                    Trace.beginSection("RV FullInvalidate");
                    m3999H();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            m3990D1();
            m4023Q0();
            this.f3238e.m4594w();
            if (!this.f3278y) {
                if (m4096w0()) {
                    m3999H();
                } else {
                    this.f3238e.m4580i();
                }
            }
            m4001H1(true);
            m4025R0();
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void m3980A0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C0794i(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C12420b.f45687a), resources.getDimensionPixelSize(C12420b.f45689c), resources.getDimensionPixelOffset(C12420b.f45688b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m4032V());
        }
    }

    /* JADX INFO: renamed from: A1 */
    public void m3981A1(int i10, int i11, Interpolator interpolator, int i12) {
        m3984B1(i10, i11, interpolator, i12, false);
    }

    /* JADX INFO: renamed from: B */
    public final void m3982B(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM4083r0 = m4083r0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM4083r0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC0770q.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f3199M0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM4083r0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC0770q) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM4083r0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM4083r0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM4083r0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM4083r0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM4083r0, e16);
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m3983B0() {
        this.f3220N = null;
        this.f3218L = null;
        this.f3219M = null;
        this.f3217K = null;
    }

    /* JADX INFO: renamed from: B1 */
    public void m3984B1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3280z) {
            return;
        }
        if (!abstractC0770q.mo3934p()) {
            i10 = 0;
        }
        if (!this.f3256n.mo3936q()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            m3993E1(i13, 1);
        }
        this.f3243g0.m4160e(i10, i11, i12, interpolator);
    }

    /* JADX INFO: renamed from: C */
    public void m3985C(int i10, int i11) {
        setMeasuredDimension(AbstractC0770q.m4288s(i10, getPaddingLeft() + getPaddingRight(), C0400o0.m2223B(this)), AbstractC0770q.m4288s(i11, getPaddingTop() + getPaddingBottom(), C0400o0.m2221A(this)));
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m3986C0() {
        AccessibilityManager accessibilityManager = this.f3208D;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: C1 */
    public void m3987C1(int i10) {
        if (this.f3280z) {
            return;
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0770q.mo3906N1(this, this.f3249j0, i10);
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m3988D(int i10, int i11) {
        m4042a0(this.f3265r0);
        int[] iArr = this.f3265r0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m3989D0() {
        return this.f3214H > 0;
    }

    /* JADX INFO: renamed from: D1 */
    public void m3990D1() {
        int i10 = this.f3276x + 1;
        this.f3276x = i10;
        if (i10 != 1 || this.f3280z) {
            return;
        }
        this.f3278y = false;
    }

    /* JADX INFO: renamed from: E */
    public void m3991E(View view) {
        AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(view);
        m4019O0(view);
        AbstractC0761h abstractC0761h = this.f3254m;
        if (abstractC0761h != null && abstractC0760g0M3975n0 != null) {
            abstractC0761h.m4234w(abstractC0760g0M3975n0);
        }
        List<InterfaceC0772s> list = this.f3210E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3210E.get(size).mo4397b(view);
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m3992E0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || m4036X(view2) == null) {
            return false;
        }
        if (view == null || m4036X(view) == null) {
            return true;
        }
        this.f3248j.set(0, 0, view.getWidth(), view.getHeight());
        this.f3250k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f3248j);
        offsetDescendantRectToMyCoords(view2, this.f3250k);
        byte b = -1;
        int i12 = this.f3256n.m4337d0() == 1 ? -1 : 1;
        Rect rect = this.f3248j;
        int i13 = rect.left;
        Rect rect2 = this.f3250k;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b = 0;
            }
        }
        if (i10 == 1) {
            return b < 0 || (b == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b > 0 || (b == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + m4032V());
    }

    /* JADX INFO: renamed from: E1 */
    public boolean m3993E1(int i10, int i11) {
        return getScrollingChildHelper().m2438p(i10, i11);
    }

    /* JADX INFO: renamed from: F */
    public void m3994F(View view) {
        AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(view);
        m4021P0(view);
        AbstractC0761h abstractC0761h = this.f3254m;
        if (abstractC0761h != null && abstractC0760g0M3975n0 != null) {
            abstractC0761h.m4235x(abstractC0760g0M3975n0);
        }
        List<InterfaceC0772s> list = this.f3210E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3210E.get(size).mo4396a(view);
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public void m3995F0(int i10) {
        if (this.f3256n == null) {
            return;
        }
        setScrollState(2);
        this.f3256n.mo3892C1(i10);
        awakenScrollBars();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F1 */
    public final void m3996F1(int i10) {
        boolean zMo3934p = this.f3256n.mo3934p();
        int i11 = zMo3934p;
        if (this.f3256n.mo3936q()) {
            i11 = (zMo3934p ? 1 : 0) | 2;
        }
        m3993E1(i11, i10);
    }

    /* JADX INFO: renamed from: G */
    public final void m3997G() {
        int i10 = this.f3204B;
        this.f3204B = 0;
        if (i10 == 0 || !m3986C0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(Barcode.FORMAT_PDF417);
        C13024b.m49693b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: G0 */
    public void m3998G0() {
        int iM4627j = this.f3240f.m4627j();
        for (int i10 = 0; i10 < iM4627j; i10++) {
            ((C0771r) this.f3240f.m4626i(i10).getLayoutParams()).f3392c = true;
        }
        this.f3234c.m4454s();
    }

    /* JADX INFO: renamed from: H */
    public void m3999H() {
        if (this.f3254m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f3256n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f3249j0.f3309j = false;
        boolean z10 = this.f3279y0 && !(this.f3281z0 == getWidth() && this.f3203A0 == getHeight());
        this.f3281z0 = 0;
        this.f3203A0 = 0;
        this.f3279y0 = false;
        if (this.f3249j0.f3304e == 1) {
            m4002I();
            this.f3256n.m4297E1(this);
            m4005J();
        } else if (this.f3238e.m4588q() || z10 || this.f3256n.m4370s0() != getWidth() || this.f3256n.m4335b0() != getHeight()) {
            this.f3256n.m4297E1(this);
            m4005J();
        } else {
            this.f3256n.m4297E1(this);
        }
        m4008K();
    }

    /* JADX INFO: renamed from: H0 */
    public void m4000H0() {
        int iM4627j = this.f3240f.m4627j();
        for (int i10 = 0; i10 < iM4627j; i10++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i10));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4181K()) {
                abstractC0760g0M3975n0.m4185b(6);
            }
        }
        m3998G0();
        this.f3234c.m4455t();
    }

    /* JADX INFO: renamed from: H1 */
    public void m4001H1(boolean z10) {
        if (this.f3276x < 1) {
            if (f3192F0) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + m4032V());
            }
            this.f3276x = 1;
        }
        if (!z10 && !this.f3280z) {
            this.f3278y = false;
        }
        if (this.f3276x == 1) {
            if (z10 && this.f3278y && !this.f3280z && this.f3256n != null && this.f3254m != null) {
                m3999H();
            }
            if (!this.f3280z) {
                this.f3278y = false;
            }
        }
        this.f3276x--;
    }

    /* JADX INFO: renamed from: I */
    public final void m4002I() {
        this.f3249j0.m4134a(1);
        m4034W(this.f3249j0);
        this.f3249j0.f3309j = false;
        m3990D1();
        this.f3242g.m4817f();
        m4023Q0();
        m4039Y0();
        m4078p1();
        C0752c0 c0752c0 = this.f3249j0;
        c0752c0.f3308i = c0752c0.f3310k && this.f3257n0;
        this.f3257n0 = false;
        this.f3255m0 = false;
        c0752c0.f3307h = c0752c0.f3311l;
        c0752c0.f3305f = this.f3254m.mo4216e();
        m4042a0(this.f3265r0);
        if (this.f3249j0.f3310k) {
            int iM4624g = this.f3240f.m4624g();
            for (int i10 = 0; i10 < iM4624g; i10++) {
                AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4623f(i10));
                if (!abstractC0760g0M3975n0.m4181K() && (!abstractC0760g0M3975n0.m4204u() || this.f3254m.m4220i())) {
                    this.f3242g.m4816e(abstractC0760g0M3975n0, this.f3221O.m4272t(this.f3249j0, abstractC0760g0M3975n0, AbstractC0767n.m4253e(abstractC0760g0M3975n0), abstractC0760g0M3975n0.m4199p()));
                    if (this.f3249j0.f3308i && abstractC0760g0M3975n0.m4209z() && !abstractC0760g0M3975n0.m4206w() && !abstractC0760g0M3975n0.m4181K() && !abstractC0760g0M3975n0.m4204u()) {
                        this.f3242g.m4814c(m4064k0(abstractC0760g0M3975n0), abstractC0760g0M3975n0);
                    }
                }
            }
        }
        if (this.f3249j0.f3311l) {
            m4081q1();
            C0752c0 c0752c1 = this.f3249j0;
            boolean z10 = c0752c1.f3306g;
            c0752c1.f3306g = false;
            this.f3256n.mo3846c1(this.f3234c, c0752c1);
            this.f3249j0.f3306g = z10;
            for (int i11 = 0; i11 < this.f3240f.m4624g(); i11++) {
                AbstractC0760g0 abstractC0760g0M3975n1 = m3975n0(this.f3240f.m4623f(i11));
                if (!abstractC0760g0M3975n1.m4181K() && !this.f3242g.m4820i(abstractC0760g0M3975n1)) {
                    int iM4253e = AbstractC0767n.m4253e(abstractC0760g0M3975n1);
                    boolean zM4200q = abstractC0760g0M3975n1.m4200q(8192);
                    if (!zM4200q) {
                        iM4253e |= Barcode.FORMAT_AZTEC;
                    }
                    AbstractC0767n.c cVarM4272t = this.f3221O.m4272t(this.f3249j0, abstractC0760g0M3975n1, iM4253e, abstractC0760g0M3975n1.m4199p());
                    if (zM4200q) {
                        m4045b1(abstractC0760g0M3975n1, cVarM4272t);
                    } else {
                        this.f3242g.m4812a(abstractC0760g0M3975n1, cVarM4272t);
                    }
                }
            }
            m4092v();
        } else {
            m4092v();
        }
        m4025R0();
        m4001H1(false);
        this.f3249j0.f3304e = 2;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m4003I0(int i10, int i11, MotionEvent motionEvent, int i12) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3280z) {
            return;
        }
        int[] iArr = this.f3273v0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zMo3934p = abstractC0770q.mo3934p();
        boolean zMo3936q = this.f3256n.mo3936q();
        int i13 = zMo3936q ? (zMo3934p ? 1 : 0) | 2 : zMo3934p ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iM4051e1 = i10 - m4051e1(i10, height);
        int iM3972f1 = i11 - m3972f1(i11, width);
        m3993E1(i13, i12);
        if (m4011L(zMo3934p ? iM4051e1 : 0, zMo3936q ? iM3972f1 : 0, this.f3273v0, this.f3269t0, i12)) {
            int[] iArr2 = this.f3273v0;
            iM4051e1 -= iArr2[0];
            iM3972f1 -= iArr2[1];
        }
        m4084r1(zMo3934p ? iM4051e1 : 0, zMo3936q ? iM3972f1 : 0, motionEvent, i12);
        RunnableC0795j runnableC0795j = this.f3245h0;
        if (runnableC0795j != null && (iM4051e1 != 0 || iM3972f1 != 0)) {
            runnableC0795j.m4717f(this, iM4051e1, iM3972f1);
        }
        m4004I1(i12);
    }

    /* JADX INFO: renamed from: I1 */
    public void m4004I1(int i10) {
        getScrollingChildHelper().m2440r(i10);
    }

    /* JADX INFO: renamed from: J */
    public final void m4005J() {
        m3990D1();
        m4023Q0();
        this.f3249j0.m4134a(6);
        this.f3238e.m4581j();
        this.f3249j0.f3305f = this.f3254m.mo4216e();
        this.f3249j0.f3303d = 0;
        if (this.f3236d != null && this.f3254m.m4213b()) {
            Parcelable parcelable = this.f3236d.f3283c;
            if (parcelable != null) {
                this.f3256n.mo3926h1(parcelable);
            }
            this.f3236d = null;
        }
        C0752c0 c0752c0 = this.f3249j0;
        c0752c0.f3307h = false;
        this.f3256n.mo3846c1(this.f3234c, c0752c0);
        C0752c0 c0752c1 = this.f3249j0;
        c0752c1.f3306g = false;
        c0752c1.f3310k = c0752c1.f3310k && this.f3221O != null;
        c0752c1.f3304e = 4;
        m4025R0();
        m4001H1(false);
    }

    /* JADX INFO: renamed from: J0 */
    public void m4006J0(int i10) {
        int iM4624g = this.f3240f.m4624g();
        for (int i11 = 0; i11 < iM4624g; i11++) {
            this.f3240f.m4623f(i11).offsetLeftAndRight(i10);
        }
    }

    /* JADX INFO: renamed from: J1 */
    public void m4007J1() {
        setScrollState(0);
        m4010K1();
    }

    /* JADX INFO: renamed from: K */
    public final void m4008K() {
        RecyclerView recyclerView;
        this.f3249j0.m4134a(4);
        m3990D1();
        m4023Q0();
        C0752c0 c0752c0 = this.f3249j0;
        c0752c0.f3304e = 1;
        if (c0752c0.f3310k) {
            for (int iM4624g = this.f3240f.m4624g() - 1; iM4624g >= 0; iM4624g--) {
                AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4623f(iM4624g));
                if (!abstractC0760g0M3975n0.m4181K()) {
                    long jM4064k0 = m4064k0(abstractC0760g0M3975n0);
                    AbstractC0767n.c cVarM4271s = this.f3221O.m4271s(this.f3249j0, abstractC0760g0M3975n0);
                    AbstractC0760g0 abstractC0760g0M4818g = this.f3242g.m4818g(jM4064k0);
                    if (abstractC0760g0M4818g == null || abstractC0760g0M4818g.m4181K()) {
                        this.f3242g.m4815d(abstractC0760g0M3975n0, cVarM4271s);
                    } else {
                        boolean zM4819h = this.f3242g.m4819h(abstractC0760g0M4818g);
                        boolean zM4819h2 = this.f3242g.m4819h(abstractC0760g0M3975n0);
                        if (zM4819h && abstractC0760g0M4818g == abstractC0760g0M3975n0) {
                            this.f3242g.m4815d(abstractC0760g0M3975n0, cVarM4271s);
                        } else {
                            AbstractC0767n.c cVarM4825n = this.f3242g.m4825n(abstractC0760g0M4818g);
                            this.f3242g.m4815d(abstractC0760g0M3975n0, cVarM4271s);
                            AbstractC0767n.c cVarM4824m = this.f3242g.m4824m(abstractC0760g0M3975n0);
                            if (cVarM4825n == null) {
                                m4090u0(jM4064k0, abstractC0760g0M3975n0, abstractC0760g0M4818g);
                            } else {
                                m4077p(abstractC0760g0M4818g, abstractC0760g0M3975n0, cVarM4825n, cVarM4824m, zM4819h, zM4819h2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f3242g.m4826o(recyclerView.f3207C0);
        } else {
            recyclerView = this;
        }
        recyclerView.f3256n.m4367q1(recyclerView.f3234c);
        C0752c0 c0752c1 = recyclerView.f3249j0;
        c0752c1.f3302c = c0752c1.f3305f;
        recyclerView.f3212F = false;
        recyclerView.f3213G = false;
        c0752c1.f3310k = false;
        c0752c1.f3311l = false;
        recyclerView.f3256n.f3373h = false;
        ArrayList<AbstractC0760g0> arrayList = recyclerView.f3234c.f3402b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC0770q abstractC0770q = recyclerView.f3256n;
        if (abstractC0770q.f3379n) {
            abstractC0770q.f3378m = 0;
            abstractC0770q.f3379n = false;
            recyclerView.f3234c.m4433P();
        }
        recyclerView.f3256n.mo3848d1(recyclerView.f3249j0);
        m4025R0();
        m4001H1(false);
        recyclerView.f3242g.m4817f();
        int[] iArr = recyclerView.f3265r0;
        if (m3988D(iArr[0], iArr[1])) {
            m4018O(0, 0);
        }
        m4047c1();
        m4073n1();
    }

    /* JADX INFO: renamed from: K0 */
    public void m4009K0(int i10) {
        int iM4624g = this.f3240f.m4624g();
        for (int i11 = 0; i11 < iM4624g; i11++) {
            this.f3240f.m4623f(i11).offsetTopAndBottom(i10);
        }
    }

    /* JADX INFO: renamed from: K1 */
    public final void m4010K1() {
        this.f3243g0.m4161f();
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.m4319P1();
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean m4011L(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().m2426d(i10, i11, iArr, iArr2, i12);
    }

    /* JADX INFO: renamed from: L0 */
    public void m4012L0(int i10, int i11) {
        int iM4627j = this.f3240f.m4627j();
        for (int i12 = 0; i12 < iM4627j; i12++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i12));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4181K() && abstractC0760g0M3975n0.f3331c >= i10) {
                if (f3193G0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i12 + " holder " + abstractC0760g0M3975n0 + " now at position " + (abstractC0760g0M3975n0.f3331c + i11));
                }
                abstractC0760g0M3975n0.m4172B(i11, false);
                this.f3249j0.f3306g = true;
            }
        }
        this.f3234c.m4457v(i10, i11);
        requestLayout();
    }

    /* JADX INFO: renamed from: L1 */
    public void m4013L1(int i10, int i11, Object obj) {
        int i12;
        int iM4627j = this.f3240f.m4627j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iM4627j; i14++) {
            View viewM4626i = this.f3240f.m4626i(i14);
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(viewM4626i);
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4181K() && (i12 = abstractC0760g0M3975n0.f3331c) >= i10 && i12 < i13) {
                abstractC0760g0M3975n0.m4185b(2);
                abstractC0760g0M3975n0.m4184a(obj);
                ((C0771r) viewM4626i.getLayoutParams()).f3392c = true;
            }
        }
        this.f3234c.m4435R(i10, i11);
    }

    /* JADX INFO: renamed from: M */
    public final void m4014M(int i10, int i11, int i12, int i13, int[] iArr, int i14, @NonNull int[] iArr2) {
        getScrollingChildHelper().m2427e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: M0 */
    public void m4015M0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iM4627j = this.f3240f.m4627j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iM4627j; i16++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i16));
            if (abstractC0760g0M3975n0 != null && (i15 = abstractC0760g0M3975n0.f3331c) >= i13 && i15 <= i12) {
                if (f3193G0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i16 + " holder " + abstractC0760g0M3975n0);
                }
                if (abstractC0760g0M3975n0.f3331c == i10) {
                    abstractC0760g0M3975n0.m4172B(i11 - i10, false);
                } else {
                    abstractC0760g0M3975n0.m4172B(i14, false);
                }
                this.f3249j0.f3306g = true;
            }
        }
        this.f3234c.m4458w(i10, i11);
        requestLayout();
    }

    /* JADX INFO: renamed from: N */
    public void m4016N(int i10) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.mo4352j1(i10);
        }
        m4031U0(i10);
        AbstractC0775v abstractC0775v = this.f3251k0;
        if (abstractC0775v != null) {
            abstractC0775v.mo4402a(this, i10);
        }
        List<AbstractC0775v> list = this.f3253l0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3253l0.get(size).mo4402a(this, i10);
            }
        }
    }

    /* JADX INFO: renamed from: N0 */
    public void m4017N0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iM4627j = this.f3240f.m4627j();
        for (int i13 = 0; i13 < iM4627j; i13++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i13));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4181K()) {
                int i14 = abstractC0760g0M3975n0.f3331c;
                if (i14 >= i12) {
                    if (f3193G0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i13 + " holder " + abstractC0760g0M3975n0 + " now at position " + (abstractC0760g0M3975n0.f3331c - i11));
                    }
                    abstractC0760g0M3975n0.m4172B(-i11, z10);
                    this.f3249j0.f3306g = true;
                } else if (i14 >= i10) {
                    if (f3193G0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i13 + " holder " + abstractC0760g0M3975n0 + " now REMOVED");
                    }
                    abstractC0760g0M3975n0.m4192i(i10 - 1, -i11, z10);
                    this.f3249j0.f3306g = true;
                }
            }
        }
        this.f3234c.m4459x(i10, i11, z10);
        requestLayout();
    }

    /* JADX INFO: renamed from: O */
    public void m4018O(int i10, int i11) {
        this.f3215I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        m4033V0(i10, i11);
        AbstractC0775v abstractC0775v = this.f3251k0;
        if (abstractC0775v != null) {
            abstractC0775v.mo4403b(this, i10, i11);
        }
        List<AbstractC0775v> list = this.f3253l0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3253l0.get(size).mo4403b(this, i10, i11);
            }
        }
        this.f3215I--;
    }

    /* JADX INFO: renamed from: O0 */
    public void m4019O0(@NonNull View view) {
    }

    /* JADX INFO: renamed from: P */
    public void m4020P() {
        int i10;
        for (int size = this.f3275w0.size() - 1; size >= 0; size--) {
            AbstractC0760g0 abstractC0760g0 = this.f3275w0.get(size);
            if (abstractC0760g0.f3329a.getParent() == this && !abstractC0760g0.m4181K() && (i10 = abstractC0760g0.f3345q) != -1) {
                abstractC0760g0.f3329a.setImportantForAccessibility(i10);
                abstractC0760g0.f3345q = -1;
            }
        }
        this.f3275w0.clear();
    }

    /* JADX INFO: renamed from: P0 */
    public void m4021P0(@NonNull View view) {
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4022Q(MotionEvent motionEvent) {
        InterfaceC0774u interfaceC0774u = this.f3266s;
        if (interfaceC0774u == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m4040Z(motionEvent);
        }
        interfaceC0774u.mo4399a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f3266s = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m4023Q0() {
        this.f3214H++;
    }

    /* JADX INFO: renamed from: R */
    public void m4024R() {
        if (this.f3220N != null) {
            return;
        }
        EdgeEffect edgeEffectMo4145a = this.f3216J.mo4145a(this, 3);
        this.f3220N = edgeEffectMo4145a;
        if (this.f3244h) {
            edgeEffectMo4145a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo4145a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: R0 */
    public void m4025R0() {
        m4027S0(true);
    }

    /* JADX INFO: renamed from: S */
    public void m4026S() {
        if (this.f3217K != null) {
            return;
        }
        EdgeEffect edgeEffectMo4145a = this.f3216J.mo4145a(this, 0);
        this.f3217K = edgeEffectMo4145a;
        if (this.f3244h) {
            edgeEffectMo4145a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo4145a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m4027S0(boolean z10) {
        int i10 = this.f3214H - 1;
        this.f3214H = i10;
        if (i10 < 1) {
            if (f3192F0 && i10 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + m4032V());
            }
            this.f3214H = 0;
            if (z10) {
                m3997G();
                m4020P();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m4028T() {
        if (this.f3219M != null) {
            return;
        }
        EdgeEffect edgeEffectMo4145a = this.f3216J.mo4145a(this, 2);
        this.f3219M = edgeEffectMo4145a;
        if (this.f3244h) {
            edgeEffectMo4145a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo4145a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m4029T0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3223Q) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f3223Q = motionEvent.getPointerId(i10);
            int x5 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f3227U = x5;
            this.f3225S = x5;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f3228V = y10;
            this.f3226T = y10;
        }
    }

    /* JADX INFO: renamed from: U */
    public void m4030U() {
        if (this.f3218L != null) {
            return;
        }
        EdgeEffect edgeEffectMo4145a = this.f3216J.mo4145a(this, 1);
        this.f3218L = edgeEffectMo4145a;
        if (this.f3244h) {
            edgeEffectMo4145a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo4145a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: U0 */
    public void m4031U0(int i10) {
    }

    /* JADX INFO: renamed from: V */
    public String m4032V() {
        return " " + super.toString() + ", adapter:" + this.f3254m + ", layout:" + this.f3256n + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: V0 */
    public void m4033V0(int i10, int i11) {
    }

    /* JADX INFO: renamed from: W */
    public final void m4034W(C0752c0 c0752c0) {
        if (getScrollState() != 2) {
            c0752c0.f3315p = 0;
            c0752c0.f3316q = 0;
        } else {
            OverScroller overScroller = this.f3243g0.f3322c;
            c0752c0.f3315p = overScroller.getFinalX() - overScroller.getCurrX();
            c0752c0.f3316q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public void m4035W0() {
        if (this.f3261p0 || !this.f3268t) {
            return;
        }
        C0400o0.m2267e0(this, this.f3277x0);
        this.f3261p0 = true;
    }

    /* JADX INFO: renamed from: X */
    public View m4036X(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m4037X0() {
        return this.f3221O != null && this.f3256n.mo3825Q1();
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC0760g0 m4038Y(@NonNull View view) {
        View viewM4036X = m4036X(view);
        if (viewM4036X == null) {
            return null;
        }
        return m4070m0(viewM4036X);
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m4039Y0() {
        boolean z10;
        if (this.f3212F) {
            this.f3238e.m4596y();
            if (this.f3213G) {
                this.f3256n.mo3837X0(this);
            }
        }
        if (m4037X0()) {
            this.f3238e.m4594w();
        } else {
            this.f3238e.m4581j();
        }
        boolean z11 = this.f3255m0 || this.f3257n0;
        this.f3249j0.f3310k = this.f3274w && this.f3221O != null && ((z10 = this.f3212F) || z11 || this.f3256n.f3373h) && (!z10 || this.f3254m.m4220i());
        C0752c0 c0752c0 = this.f3249j0;
        c0752c0.f3311l = c0752c0.f3310k && z11 && !this.f3212F && m4037X0();
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m4040Z(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f3264r.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC0774u interfaceC0774u = this.f3264r.get(i10);
            if (interfaceC0774u.mo4400b(this, motionEvent) && action != 3) {
                this.f3266s = interfaceC0774u;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m4041Z0(boolean z10) {
        this.f3213G = z10 | this.f3213G;
        this.f3212F = true;
        m4000H0();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m4042a0(int[] iArr) {
        int iM4624g = this.f3240f.m4624g();
        if (iM4624g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iM4624g; i12++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4623f(i12));
            if (!abstractC0760g0M3975n0.m4181K()) {
                int iM4197n = abstractC0760g0M3975n0.m4197n();
                if (iM4197n < i10) {
                    i10 = iM4197n;
                }
                if (iM4197n > i11) {
                    i11 = iM4197n;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX INFO: renamed from: a1 */
    public final void m4043a1(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                m4028T();
                C3548e.m18813d(this.f3219M, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                m4030U();
                C3548e.m18813d(this.f3218L, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                m4024R();
                C3548e.m18813d(this.f3220N, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            postInvalidateOnAnimation();
        }
        m4026S();
        C3548e.m18813d(this.f3217K, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            m4030U();
            C3548e.m18813d(this.f3218L, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            m4024R();
            C3548e.m18813d(this.f3220N, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null || !abstractC0770q.m4309K0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4044b(int i10, int i11) {
        if (i10 < 0) {
            m4026S();
            if (this.f3217K.isFinished()) {
                this.f3217K.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            m4028T();
            if (this.f3219M.isFinished()) {
                this.f3219M.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            m4030U();
            if (this.f3218L.isFinished()) {
                this.f3218L.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            m4024R();
            if (this.f3220N.isFinished()) {
                this.f3220N.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: b1 */
    public void m4045b1(AbstractC0760g0 abstractC0760g0, AbstractC0767n.c cVar) {
        abstractC0760g0.m4177G(0, 8192);
        if (this.f3249j0.f3308i && abstractC0760g0.m4209z() && !abstractC0760g0.m4206w() && !abstractC0760g0.m4181K()) {
            this.f3242g.m4814c(m4064k0(abstractC0760g0), abstractC0760g0);
        }
        this.f3242g.m4816e(abstractC0760g0, cVar);
    }

    /* JADX INFO: renamed from: c0 */
    public final View m4046c0() {
        AbstractC0760g0 abstractC0760g0M4048d0;
        C0752c0 c0752c0 = this.f3249j0;
        int i10 = c0752c0.f3312m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iM4135b = c0752c0.m4135b();
        for (int i11 = i10; i11 < iM4135b; i11++) {
            AbstractC0760g0 abstractC0760g0M4048d1 = m4048d0(i11);
            if (abstractC0760g0M4048d1 == null) {
                break;
            }
            if (abstractC0760g0M4048d1.f3329a.hasFocusable()) {
                return abstractC0760g0M4048d1.f3329a;
            }
        }
        int iMin = Math.min(iM4135b, i10);
        do {
            iMin--;
            if (iMin < 0 || (abstractC0760g0M4048d0 = m4048d0(iMin)) == null) {
                return null;
            }
        } while (!abstractC0760g0M4048d0.f3329a.hasFocusable());
        return abstractC0760g0M4048d0.f3329a;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m4047c1() {
        View viewFindViewById;
        if (!this.f3241f0 || this.f3254m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            if (!this.f3240f.m4631n(getFocusedChild())) {
                return;
            }
        }
        View viewM4046c0 = null;
        AbstractC0760g0 abstractC0760g0M4050e0 = (this.f3249j0.f3313n == -1 || !this.f3254m.m4220i()) ? null : m4050e0(this.f3249j0.f3313n);
        if (abstractC0760g0M4050e0 != null && !this.f3240f.m4631n(abstractC0760g0M4050e0.f3329a) && abstractC0760g0M4050e0.f3329a.hasFocusable()) {
            viewM4046c0 = abstractC0760g0M4050e0.f3329a;
        } else if (this.f3240f.m4624g() > 0) {
            viewM4046c0 = m4046c0();
        }
        if (viewM4046c0 != null) {
            int i10 = this.f3249j0.f3314o;
            if (i10 != -1 && (viewFindViewById = viewM4046c0.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewM4046c0 = viewFindViewById;
            }
            viewM4046c0.requestFocus();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0771r) && this.f3256n.mo3866r((C0771r) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3934p()) {
            return this.f3256n.mo3943v(this.f3249j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3934p()) {
            return this.f3256n.mo3873w(this.f3249j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3934p()) {
            return this.f3256n.mo3874x(this.f3249j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3936q()) {
            return this.f3256n.mo3947y(this.f3249j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3936q()) {
            return this.f3256n.mo3875z(this.f3249j0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null && abstractC0770q.mo3936q()) {
            return this.f3256n.mo3815A(this.f3249j0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public AbstractC0760g0 m4048d0(int i10) {
        AbstractC0760g0 abstractC0760g0 = null;
        if (this.f3212F) {
            return null;
        }
        int iM4627j = this.f3240f.m4627j();
        for (int i11 = 0; i11 < iM4627j; i11++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i11));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4206w() && m4061j0(abstractC0760g0M3975n0) == i10) {
                if (!this.f3240f.m4631n(abstractC0760g0M3975n0.f3329a)) {
                    return abstractC0760g0M3975n0;
                }
                abstractC0760g0 = abstractC0760g0M3975n0;
            }
        }
        return abstractC0760g0;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m4049d1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f3217K;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f3217K.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f3218L;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f3218L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3219M;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f3219M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3220N;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f3220N.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        AbstractC0770q layoutManager = getLayoutManager();
        int iMo4216e = 0;
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager.mo3936q()) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 92 || keyCode == 93) {
                int measuredHeight = getMeasuredHeight();
                if (keyCode == 93) {
                    m3981A1(0, measuredHeight, null, Integer.MIN_VALUE);
                } else {
                    m3981A1(0, -measuredHeight, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode == 122 || keyCode == 123) {
                boolean zMo3889A0 = layoutManager.mo3889A0();
                if (keyCode == 122) {
                    if (zMo3889A0) {
                        iMo4216e = getAdapter().mo4216e();
                    }
                } else if (!zMo3889A0) {
                    iMo4216e = getAdapter().mo4216e();
                }
                m3987C1(iMo4216e);
                return true;
            }
        } else if (layoutManager.mo3934p()) {
            int keyCode2 = keyEvent.getKeyCode();
            if (keyCode2 == 92 || keyCode2 == 93) {
                int measuredWidth = getMeasuredWidth();
                if (keyCode2 == 93) {
                    m3981A1(measuredWidth, 0, null, Integer.MIN_VALUE);
                } else {
                    m3981A1(-measuredWidth, 0, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode2 == 122 || keyCode2 == 123) {
                boolean zMo3889A1 = layoutManager.mo3889A0();
                if (keyCode2 == 122) {
                    if (zMo3889A1) {
                        iMo4216e = getAdapter().mo4216e();
                    }
                } else if (!zMo3889A1) {
                    iMo4216e = getAdapter().mo4216e();
                }
                m3987C1(iMo4216e);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().m2423a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().m2424b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m2425c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().m2428f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f3262q.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.f3262q.get(i10).mo4284i(canvas, this, this.f3249j0);
        }
        EdgeEffect edgeEffect = this.f3217K;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f3244h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f3217K;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f3218L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f3244h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3218L;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f3219M;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f3244h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f3219M;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f3220N;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3244h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f3220N;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f3221O == null || this.f3262q.size() <= 0 || !this.f3221O.mo4268p()) ? z10 : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@NonNull Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    /* JADX INFO: renamed from: e0 */
    public AbstractC0760g0 m4050e0(long j10) {
        AbstractC0761h abstractC0761h = this.f3254m;
        AbstractC0760g0 abstractC0760g0 = null;
        if (abstractC0761h != null && abstractC0761h.m4220i()) {
            int iM4627j = this.f3240f.m4627j();
            for (int i10 = 0; i10 < iM4627j; i10++) {
                AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i10));
                if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4206w() && abstractC0760g0M3975n0.m4195l() == j10) {
                    if (!this.f3240f.m4631n(abstractC0760g0M3975n0.f3329a)) {
                        return abstractC0760g0M3975n0;
                    }
                    abstractC0760g0 = abstractC0760g0M3975n0;
                }
            }
        }
        return abstractC0760g0;
    }

    /* JADX INFO: renamed from: e1 */
    public final int m4051e1(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f3217K;
        float f11 = 0.0f;
        if (edgeEffect == null || C3548e.m18811b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f3219M;
            if (edgeEffect2 != null && C3548e.m18811b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f3219M.onRelease();
                } else {
                    float fM18813d = C3548e.m18813d(this.f3219M, width, height);
                    if (C3548e.m18811b(this.f3219M) == 0.0f) {
                        this.f3219M.onRelease();
                    }
                    f11 = fM18813d;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f3217K.onRelease();
            } else {
                float f12 = -C3548e.m18813d(this.f3217K, -width, 1.0f - height);
                if (C3548e.m18811b(this.f3217K) == 0.0f) {
                    this.f3217K.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f0 */
    public AbstractC0760g0 m4052f0(int i10, boolean z10) {
        int iM4627j = this.f3240f.m4627j();
        AbstractC0760g0 abstractC0760g0 = null;
        for (int i11 = 0; i11 < iM4627j; i11++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i11));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4206w()) {
                if (z10) {
                    if (abstractC0760g0M3975n0.f3331c != i10) {
                        continue;
                    } else {
                        if (this.f3240f.m4631n(abstractC0760g0M3975n0.f3329a)) {
                            return abstractC0760g0M3975n0;
                        }
                        abstractC0760g0 = abstractC0760g0M3975n0;
                    }
                } else if (abstractC0760g0M3975n0.m4197n() != i10) {
                    continue;
                } else {
                    if (this.f3240f.m4631n(abstractC0760g0M3975n0.f3329a)) {
                        return abstractC0760g0M3975n0;
                    }
                    abstractC0760g0 = abstractC0760g0M3975n0;
                }
            }
        }
        return abstractC0760g0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0043  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewMo3823O0;
        boolean z10;
        View viewM4328V0 = this.f3256n.m4328V0(view, i10);
        if (viewM4328V0 != null) {
            return viewM4328V0;
        }
        boolean z11 = (this.f3254m == null || this.f3256n == null || m3989D0() || this.f3280z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f3256n.mo3936q()) {
                if (focusFinder.findNextFocus(this, view, i10 == 2 ? 130 : 33) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f3256n.mo3934p()) {
                z10 = focusFinder.findNextFocus(this, view, (this.f3256n.m4337d0() == 1) ^ (i10 == 2) ? 66 : 17) == null;
            }
            if (z10) {
                m3979A();
                if (m4036X(view) == null) {
                    return null;
                }
                m3990D1();
                this.f3256n.mo3823O0(view, i10, this.f3234c, this.f3249j0);
                m4001H1(false);
            }
            viewMo3823O0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                m3979A();
                if (m4036X(view) == null) {
                    return null;
                }
                m3990D1();
                viewMo3823O0 = this.f3256n.mo3823O0(view, i10, this.f3234c, this.f3249j0);
                m4001H1(false);
            } else {
                viewMo3823O0 = viewFindNextFocus;
            }
        }
        if (viewMo3823O0 == null || viewMo3823O0.hasFocusable()) {
            return m3992E0(view, viewMo3823O0, i10) ? viewMo3823O0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        m4071m1(viewMo3823O0, null);
        return view;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m4053g0(int i10, int i11) {
        return m4055h0(i10, i11, this.f3233b0, this.f3235c0);
    }

    /* JADX INFO: renamed from: g1 */
    public void m4054g1() {
        AbstractC0767n abstractC0767n = this.f3221O;
        if (abstractC0767n != null) {
            abstractC0767n.mo4263k();
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.m4365p1(this.f3234c);
            this.f3256n.m4367q1(this.f3234c);
        }
        this.f3234c.m4438c();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            return abstractC0770q.mo3820I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m4032V());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            return abstractC0770q.mo3821J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m4032V());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0761h getAdapter() {
        return this.f3254m;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0770q abstractC0770q = this.f3256n;
        return abstractC0770q != null ? abstractC0770q.m4311L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f3244h;
    }

    public C0801p getCompatAccessibilityDelegate() {
        return this.f3263q0;
    }

    @NonNull
    public C0766m getEdgeEffectFactory() {
        return this.f3216J;
    }

    public AbstractC0767n getItemAnimator() {
        return this.f3221O;
    }

    public int getItemDecorationCount() {
        return this.f3262q.size();
    }

    public AbstractC0770q getLayoutManager() {
        return this.f3256n;
    }

    public int getMaxFlingVelocity() {
        return this.f3235c0;
    }

    public int getMinFlingVelocity() {
        return this.f3233b0;
    }

    public long getNanoTime() {
        if (f3198L0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC0773t getOnFlingListener() {
        return this.f3231a0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3241f0;
    }

    @NonNull
    public C0776w getRecycledViewPool() {
        return this.f3234c.m4444i();
    }

    public int getScrollState() {
        return this.f3222P;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX INFO: renamed from: h0 */
    public final boolean m4055h0(int i10, int i11, int i12, int i13) {
        int iMax;
        int i14;
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f3280z) {
            return false;
        }
        boolean zMo3934p = abstractC0770q.mo3934p();
        boolean zMo3936q = this.f3256n.mo3936q();
        if (!zMo3934p || Math.abs(i10) < i12) {
            i10 = 0;
        }
        if (!zMo3936q || Math.abs(i11) < i12) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f3217K;
            if (edgeEffect == null || C3548e.m18811b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f3219M;
                if (edgeEffect2 == null || C3548e.m18811b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (m4097w1(this.f3219M, i10, getWidth())) {
                    this.f3219M.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i15 = -i10;
                if (m4097w1(this.f3217K, i15, getWidth())) {
                    this.f3217K.onAbsorb(i15);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i14 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f3218L;
            if (edgeEffect3 == null || C3548e.m18811b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f3220N;
                if (edgeEffect4 == null || C3548e.m18811b(edgeEffect4) == 0.0f) {
                    i14 = i11;
                    i11 = 0;
                } else if (m4097w1(this.f3220N, i11, getHeight())) {
                    this.f3220N.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i16 = -i11;
                if (m4097w1(this.f3218L, i16, getHeight())) {
                    this.f3218L.onAbsorb(i16);
                    i11 = 0;
                }
            }
            i14 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i17 = -i13;
            iMax = Math.max(i17, Math.min(iMax, i13));
            i11 = Math.max(i17, Math.min(i11, i13));
            m3996F1(1);
            this.f3243g0.m4157b(iMax, i11);
        }
        if (i10 == 0 && i14 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i14;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = zMo3934p || zMo3936q;
            dispatchNestedFling(f10, f11, z10);
            AbstractC0773t abstractC0773t = this.f3231a0;
            if (abstractC0773t != null && abstractC0773t.mo4398a(i10, i14)) {
                return true;
            }
            if (z10) {
                m3996F1(1);
                int i18 = -i13;
                this.f3243g0.m4157b(Math.max(i18, Math.min(i10, i13)), Math.max(i18, Math.min(i14, i13)));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h1 */
    public boolean m4056h1(View view) {
        m3990D1();
        boolean zM4635r = this.f3240f.m4635r(view);
        if (zM4635r) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(view);
            this.f3234c.m4432O(abstractC0760g0M3975n0);
            this.f3234c.m4425H(abstractC0760g0M3975n0);
            if (f3193G0) {
                Log.d("RecyclerView", "after removing animated view: " + view + ", " + this);
            }
        }
        m4001H1(!zM4635r);
        return zM4635r;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m2432j();
    }

    /* JADX INFO: renamed from: i */
    public final void m4057i(AbstractC0760g0 abstractC0760g0) {
        View view = abstractC0760g0.f3329a;
        boolean z10 = view.getParent() == this;
        this.f3234c.m4432O(m4070m0(view));
        if (abstractC0760g0.m4208y()) {
            this.f3240f.m4620c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f3240f.m4628k(view);
        } else {
            this.f3240f.m4619b(view, true);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m4058i0(int i10, int i11) {
        return m4055h0(i10, i11, 0, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: i1 */
    public void m4059i1(@NonNull AbstractC0769p abstractC0769p) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.mo3931l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f3262q.remove(abstractC0769p);
        if (this.f3262q.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m3998G0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f3268t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f3280z;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m2434l();
    }

    /* JADX INFO: renamed from: j */
    public void m4060j(@NonNull AbstractC0769p abstractC0769p) {
        m4063k(abstractC0769p, -1);
    }

    /* JADX INFO: renamed from: j0 */
    public int m4061j0(AbstractC0760g0 abstractC0760g0) {
        if (abstractC0760g0.m4200q(524) || !abstractC0760g0.m4203t()) {
            return -1;
        }
        return this.f3238e.m4576e(abstractC0760g0.f3331c);
    }

    /* JADX INFO: renamed from: j1 */
    public void m4062j1(@NonNull InterfaceC0774u interfaceC0774u) {
        this.f3264r.remove(interfaceC0774u);
        if (this.f3266s == interfaceC0774u) {
            this.f3266s = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m4063k(@NonNull AbstractC0769p abstractC0769p, int i10) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.mo3931l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f3262q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f3262q.add(abstractC0769p);
        } else {
            this.f3262q.add(i10, abstractC0769p);
        }
        m3998G0();
        requestLayout();
    }

    /* JADX INFO: renamed from: k0 */
    public long m4064k0(AbstractC0760g0 abstractC0760g0) {
        return this.f3254m.m4220i() ? abstractC0760g0.m4195l() : abstractC0760g0.f3331c;
    }

    /* JADX INFO: renamed from: k1 */
    public void m4065k1(@NonNull AbstractC0775v abstractC0775v) {
        List<AbstractC0775v> list = this.f3253l0;
        if (list != null) {
            list.remove(abstractC0775v);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m4066l(@NonNull InterfaceC0772s interfaceC0772s) {
        if (this.f3210E == null) {
            this.f3210E = new ArrayList();
        }
        this.f3210E.add(interfaceC0772s);
    }

    /* JADX INFO: renamed from: l0 */
    public int m4067l0(@NonNull View view) {
        AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(view);
        if (abstractC0760g0M3975n0 != null) {
            return abstractC0760g0M3975n0.m4197n();
        }
        return -1;
    }

    /* JADX INFO: renamed from: l1 */
    public void m4068l1() {
        AbstractC0760g0 abstractC0760g0;
        int iM4624g = this.f3240f.m4624g();
        for (int i10 = 0; i10 < iM4624g; i10++) {
            View viewM4623f = this.f3240f.m4623f(i10);
            AbstractC0760g0 abstractC0760g0M4070m0 = m4070m0(viewM4623f);
            if (abstractC0760g0M4070m0 != null && (abstractC0760g0 = abstractC0760g0M4070m0.f3337i) != null) {
                View view = abstractC0760g0.f3329a;
                int left = viewM4623f.getLeft();
                int top = viewM4623f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m4069m(@NonNull InterfaceC0774u interfaceC0774u) {
        this.f3264r.add(interfaceC0774u);
    }

    /* JADX INFO: renamed from: m0 */
    public AbstractC0760g0 m4070m0(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m3975n0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m4071m1(@NonNull View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f3248j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0771r) {
            C0771r c0771r = (C0771r) layoutParams;
            if (!c0771r.f3392c) {
                Rect rect = c0771r.f3391b;
                Rect rect2 = this.f3248j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f3248j);
            offsetRectIntoDescendantCoords(view, this.f3248j);
        }
        this.f3256n.mo4380x1(this, view, this.f3248j, !this.f3274w, view2 == null);
    }

    /* JADX INFO: renamed from: n */
    public void m4072n(@NonNull AbstractC0775v abstractC0775v) {
        if (this.f3253l0 == null) {
            this.f3253l0 = new ArrayList();
        }
        this.f3253l0.add(abstractC0775v);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m4073n1() {
        C0752c0 c0752c0 = this.f3249j0;
        c0752c0.f3313n = -1L;
        c0752c0.f3312m = -1;
        c0752c0.f3314o = -1;
    }

    /* JADX INFO: renamed from: o */
    public void m4074o(@NonNull AbstractC0760g0 abstractC0760g0, AbstractC0767n.c cVar, @NonNull AbstractC0767n.c cVar2) {
        abstractC0760g0.m4178H(false);
        if (this.f3221O.mo4254a(abstractC0760g0, cVar, cVar2)) {
            m4035W0();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m4075o0(@NonNull View view, @NonNull Rect rect) {
        m3976p0(view, rect);
    }

    /* JADX INFO: renamed from: o1 */
    public final void m4076o1() {
        VelocityTracker velocityTracker = this.f3224R;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m4004I1(0);
        m4049d1();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f3214H = 0;
        this.f3268t = true;
        this.f3274w = this.f3274w && !isLayoutRequested();
        this.f3234c.m4461z();
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.m4295E(this);
        }
        this.f3261p0 = false;
        if (f3198L0) {
            ThreadLocal<RunnableC0795j> threadLocal = RunnableC0795j.f3627e;
            RunnableC0795j runnableC0795j = threadLocal.get();
            this.f3245h0 = runnableC0795j;
            if (runnableC0795j == null) {
                this.f3245h0 = new RunnableC0795j();
                Display displayM2296t = C0400o0.m2296t(this);
                if (isInEditMode() || displayM2296t == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayM2296t.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC0795j runnableC0795j2 = this.f3245h0;
                runnableC0795j2.f3631c = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC0795j2);
            }
            this.f3245h0.m4713a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC0795j runnableC0795j;
        super.onDetachedFromWindow();
        AbstractC0767n abstractC0767n = this.f3221O;
        if (abstractC0767n != null) {
            abstractC0767n.mo4263k();
        }
        m4007J1();
        this.f3268t = false;
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.m4298F(this, this.f3234c);
        }
        this.f3275w0.clear();
        removeCallbacks(this.f3277x0);
        this.f3242g.m4821j();
        this.f3234c.m4418A();
        C10222a.m40970b(this);
        if (!f3198L0 || (runnableC0795j = this.f3245h0) == null) {
            return;
        }
        runnableC0795j.m4721j(this);
        this.f3245h0 = null;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f3262q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3262q.get(i10).mo4282g(canvas, this, this.f3249j0);
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i10;
        boolean z10;
        float axisValue;
        RecyclerView recyclerView;
        if (this.f3256n != null && !this.f3280z && motionEvent.getAction() == 8) {
            float f10 = 0.0f;
            if ((motionEvent.getSource() & 2) != 0) {
                float f11 = this.f3256n.mo3936q() ? -motionEvent.getAxisValue(9) : 0.0f;
                z10 = false;
                axisValue = this.f3256n.mo3934p() ? motionEvent.getAxisValue(10) : 0.0f;
                f10 = f11;
                i10 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i10 = 26;
                axisValue = motionEvent.getAxisValue(26);
                if (this.f3256n.mo3936q()) {
                    float f12 = -axisValue;
                    axisValue = 0.0f;
                    f10 = f12;
                } else if (!this.f3256n.mo3934p()) {
                    axisValue = 0.0f;
                }
                z10 = this.f3205B0;
            } else {
                i10 = 0;
                z10 = false;
                axisValue = 0.0f;
            }
            int i11 = (int) (f10 * this.f3239e0);
            int i12 = (int) (axisValue * this.f3237d0);
            if (z10) {
                OverScroller overScroller = this.f3243g0.f3322c;
                recyclerView = this;
                recyclerView.m3984B1(i12 + (overScroller.getFinalX() - overScroller.getCurrX()), i11 + (overScroller.getFinalY() - overScroller.getCurrY()), null, Integer.MIN_VALUE, true);
            } else {
                recyclerView = this;
                m4003I0(i12, i11, motionEvent, 1);
            }
            if (i10 != 0 && !z10) {
                recyclerView.f3211E0.m2147g(motionEvent, i10);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f3280z) {
            return false;
        }
        this.f3266s = null;
        if (m4040Z(motionEvent)) {
            m4088t();
            return true;
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            return false;
        }
        boolean zMo3934p = abstractC0770q.mo3934p();
        boolean zMo3936q = this.f3256n.mo3936q();
        if (this.f3224R == null) {
            this.f3224R = VelocityTracker.obtain();
        }
        this.f3224R.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f3202A) {
                this.f3202A = false;
            }
            this.f3223Q = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.f3227U = x5;
            this.f3225S = x5;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f3228V = y10;
            this.f3226T = y10;
            if (m3966G1(motionEvent) || this.f3222P == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m4004I1(1);
            }
            int[] iArr = this.f3271u0;
            iArr[1] = 0;
            iArr[0] = 0;
            m3996F1(0);
        } else if (actionMasked == 1) {
            this.f3224R.clear();
            m4004I1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f3223Q);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3223Q + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f3222P != 1) {
                int i10 = x10 - this.f3225S;
                int i11 = y11 - this.f3226T;
                if (!zMo3934p || Math.abs(i10) <= this.f3229W) {
                    z10 = false;
                } else {
                    this.f3227U = x10;
                    z10 = true;
                }
                if (zMo3936q && Math.abs(i11) > this.f3229W) {
                    this.f3228V = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m4088t();
        } else if (actionMasked == 5) {
            this.f3223Q = motionEvent.getPointerId(actionIndex);
            int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3227U = x11;
            this.f3225S = x11;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3228V = y12;
            this.f3226T = y12;
        } else if (actionMasked == 6) {
            m4029T0(motionEvent);
        }
        return this.f3222P == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Trace.beginSection("RV OnLayout");
        m3999H();
        Trace.endSection();
        this.f3274w = true;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            m3985C(i10, i11);
            return;
        }
        boolean z10 = false;
        if (abstractC0770q.mo3944w0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f3256n.m4340e1(this.f3234c, this.f3249j0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f3279y0 = z10;
            if (z10 || this.f3254m == null) {
                return;
            }
            if (this.f3249j0.f3304e == 1) {
                m4002I();
            }
            this.f3256n.m4300F1(i10, i11);
            this.f3249j0.f3309j = true;
            m4005J();
            this.f3256n.m4306I1(i10, i11);
            if (this.f3256n.mo3902L1()) {
                this.f3256n.m4300F1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f3249j0.f3309j = true;
                m4005J();
                this.f3256n.m4306I1(i10, i11);
            }
            this.f3281z0 = getMeasuredWidth();
            this.f3203A0 = getMeasuredHeight();
            return;
        }
        if (this.f3270u) {
            this.f3256n.m4340e1(this.f3234c, this.f3249j0, i10, i11);
            return;
        }
        if (this.f3206C) {
            m3990D1();
            m4023Q0();
            m4039Y0();
            m4025R0();
            C0752c0 c0752c0 = this.f3249j0;
            if (c0752c0.f3311l) {
                c0752c0.f3307h = true;
            } else {
                this.f3238e.m4581j();
                this.f3249j0.f3307h = false;
            }
            this.f3206C = false;
            m4001H1(false);
        } else if (this.f3249j0.f3311l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC0761h abstractC0761h = this.f3254m;
        if (abstractC0761h != null) {
            this.f3249j0.f3305f = abstractC0761h.mo4216e();
        } else {
            this.f3249j0.f3305f = 0;
        }
        m3990D1();
        this.f3256n.m4340e1(this.f3234c, this.f3249j0, i10, i11);
        m4001H1(false);
        this.f3249j0.f3307h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (m3989D0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0748a0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0748a0 c0748a0 = (C0748a0) parcelable;
        this.f3236d = c0748a0;
        super.onRestoreInstanceState(c0748a0.m41866a());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0748a0 c0748a0 = new C0748a0(super.onSaveInstanceState());
        C0748a0 c0748a1 = this.f3236d;
        if (c0748a1 != null) {
            c0748a0.m4107f(c0748a1);
            return c0748a0;
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            c0748a0.f3283c = abstractC0770q.mo3928i1();
            return c0748a0;
        }
        c0748a0.f3283c = null;
        return c0748a0;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        m3983B0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
      0x00df: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f3280z || this.f3202A) {
            return false;
        }
        if (m4022Q(motionEvent)) {
            m4088t();
            return true;
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            return false;
        }
        boolean zMo3934p = abstractC0770q.mo3934p();
        boolean zMo3936q = this.f3256n.mo3936q();
        if (this.f3224R == null) {
            this.f3224R = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f3271u0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f3271u0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f3224R.addMovement(motionEventObtain);
                this.f3224R.computeCurrentVelocity(1000, this.f3235c0);
                float f10 = zMo3934p ? -this.f3224R.getXVelocity(this.f3223Q) : 0.0f;
                float f11 = zMo3936q ? -this.f3224R.getYVelocity(this.f3223Q) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !m4053g0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                m4076o1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3223Q);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3223Q + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f3227U - x5;
                int iMax2 = this.f3228V - y10;
                if (this.f3222P != 1) {
                    if (zMo3934p) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f3229W) : Math.min(0, iMax + this.f3229W);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zMo3936q) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f3229W) : Math.min(0, iMax2 + this.f3229W);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.f3222P == 1) {
                    int[] iArr3 = this.f3273v0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iM4051e1 = iMax - m4051e1(iMax, motionEvent.getY());
                    int iM3972f1 = iMax2 - m3972f1(iMax2, motionEvent.getX());
                    if (m4011L(zMo3934p ? iM4051e1 : 0, zMo3936q ? iM3972f1 : 0, this.f3273v0, this.f3269t0, 0)) {
                        int[] iArr4 = this.f3273v0;
                        iM4051e1 -= iArr4[0];
                        iM3972f1 -= iArr4[1];
                        int[] iArr5 = this.f3271u0;
                        int i10 = iArr5[0];
                        int[] iArr6 = this.f3269t0;
                        iArr5[0] = i10 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f3269t0;
                    this.f3227U = x5 - iArr7[0];
                    this.f3228V = y10 - iArr7[1];
                    if (m4084r1(zMo3934p ? iM4051e1 : 0, zMo3936q ? iM3972f1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC0795j runnableC0795j = this.f3245h0;
                    if (runnableC0795j != null && (iM4051e1 != 0 || iM3972f1 != 0)) {
                        runnableC0795j.m4717f(this, iM4051e1, iM3972f1);
                    }
                }
            } else if (actionMasked == 3) {
                m4088t();
            } else if (actionMasked == 5) {
                this.f3223Q = motionEvent.getPointerId(actionIndex);
                int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f3227U = x10;
                this.f3225S = x10;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f3228V = y11;
                this.f3226T = y11;
            } else if (actionMasked == 6) {
                m4029T0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f3223Q = motionEvent.getPointerId(0);
        int x11 = (int) (motionEvent.getX() + 0.5f);
        this.f3227U = x11;
        this.f3225S = x11;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f3228V = y12;
        this.f3226T = y12;
        m3996F1(0);
        this.f3224R.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m4077p(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull AbstractC0760g0 abstractC0760g1, @NonNull AbstractC0767n.c cVar, @NonNull AbstractC0767n.c cVar2, boolean z10, boolean z11) {
        abstractC0760g0.m4178H(false);
        if (z10) {
            m4057i(abstractC0760g0);
        }
        if (abstractC0760g0 != abstractC0760g1) {
            if (z11) {
                m4057i(abstractC0760g1);
            }
            abstractC0760g0.f3336h = abstractC0760g1;
            m4057i(abstractC0760g0);
            this.f3234c.m4432O(abstractC0760g0);
            abstractC0760g1.m4178H(false);
            abstractC0760g1.f3337i = abstractC0760g0;
        }
        if (this.f3221O.mo4255b(abstractC0760g0, abstractC0760g1, cVar, cVar2)) {
            m4035W0();
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m4078p1() {
        int iM4193j;
        View focusedChild = (this.f3241f0 && hasFocus() && this.f3254m != null) ? getFocusedChild() : null;
        AbstractC0760g0 abstractC0760g0M4038Y = focusedChild != null ? m4038Y(focusedChild) : null;
        if (abstractC0760g0M4038Y == null) {
            m4073n1();
            return;
        }
        this.f3249j0.f3313n = this.f3254m.m4220i() ? abstractC0760g0M4038Y.m4195l() : -1L;
        C0752c0 c0752c0 = this.f3249j0;
        if (this.f3212F) {
            iM4193j = -1;
        } else {
            iM4193j = abstractC0760g0M4038Y.m4206w() ? abstractC0760g0M4038Y.f3332d : abstractC0760g0M4038Y.m4193j();
        }
        c0752c0.f3312m = iM4193j;
        this.f3249j0.f3314o = m4080q0(abstractC0760g0M4038Y.f3329a);
    }

    /* JADX INFO: renamed from: q */
    public void m4079q(@NonNull AbstractC0760g0 abstractC0760g0, @NonNull AbstractC0767n.c cVar, AbstractC0767n.c cVar2) {
        m4057i(abstractC0760g0);
        abstractC0760g0.m4178H(false);
        if (this.f3221O.mo4256c(abstractC0760g0, cVar, cVar2)) {
            m4035W0();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final int m4080q0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    /* JADX INFO: renamed from: q1 */
    public void m4081q1() {
        int iM4627j = this.f3240f.m4627j();
        for (int i10 = 0; i10 < iM4627j; i10++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i10));
            if (f3192F0 && abstractC0760g0M3975n0.f3331c == -1 && !abstractC0760g0M3975n0.m4206w()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + m4032V());
            }
            if (!abstractC0760g0M3975n0.m4181K()) {
                abstractC0760g0M3975n0.m4176F();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m4082r(String str) {
        if (m3989D0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m4032V());
        }
        if (this.f3215I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(BuildConfig.FLAVOR + m4032V()));
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final String m4083r0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m4084r1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        m3979A();
        if (this.f3254m != null) {
            int[] iArr = this.f3273v0;
            iArr[0] = 0;
            iArr[1] = 0;
            m4087s1(i10, i11, iArr);
            int[] iArr2 = this.f3273v0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f3262q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f3273v0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m4014M(i13, i14, i15, i16, this.f3269t0, i12, iArr3);
        int[] iArr4 = this.f3273v0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f3227U;
        int[] iArr5 = this.f3269t0;
        int i24 = iArr5[0];
        this.f3227U = i23 - i24;
        int i25 = this.f3228V;
        int i26 = iArr5[1];
        this.f3228V = i25 - i26;
        int[] iArr6 = this.f3271u0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C0407s.m2418a(motionEvent, 8194)) {
                m4043a1(motionEvent.getX(), i20, motionEvent.getY(), i22);
                if (Build.VERSION.SDK_INT >= 31 && C0407s.m2418a(motionEvent, 4194304)) {
                    m4049d1();
                }
            }
            m4095w(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            m4018O(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(view);
        if (abstractC0760g0M3975n0 != null) {
            if (abstractC0760g0M3975n0.m4208y()) {
                abstractC0760g0M3975n0.m4189f();
            } else if (!abstractC0760g0M3975n0.m4181K()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC0760g0M3975n0 + m4032V());
            }
        } else if (f3192F0) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + m4032V());
        }
        view.clearAnimation();
        m3994F(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f3256n.m4345g1(this, this.f3249j0, view, view2) && view2 != null) {
            m4071m1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f3256n.m4378w1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f3264r.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3264r.get(i10).mo4401c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3276x != 0 || this.f3280z) {
            this.f3278y = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m4085s(AbstractC0760g0 abstractC0760g0) {
        AbstractC0767n abstractC0767n = this.f3221O;
        return abstractC0767n == null || abstractC0767n.mo4259g(abstractC0760g0, abstractC0760g0.m4199p());
    }

    /* JADX INFO: renamed from: s0 */
    public Rect m4086s0(View view) {
        C0771r c0771r = (C0771r) view.getLayoutParams();
        if (!c0771r.f3392c) {
            return c0771r.f3391b;
        }
        if (this.f3249j0.m4138e() && (c0771r.m4393c() || c0771r.m4395e())) {
            return c0771r.f3391b;
        }
        Rect rect = c0771r.f3391b;
        rect.set(0, 0, 0, 0);
        int size = this.f3262q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3248j.set(0, 0, 0, 0);
            this.f3262q.get(i10).mo4280e(this.f3248j, view, this, this.f3249j0);
            int i11 = rect.left;
            Rect rect2 = this.f3248j;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0771r.f3392c = false;
        return rect;
    }

    /* JADX INFO: renamed from: s1 */
    public void m4087s1(int i10, int i11, int[] iArr) {
        m3990D1();
        m4023Q0();
        Trace.beginSection("RV Scroll");
        m4034W(this.f3249j0);
        int iMo3816B1 = i10 != 0 ? this.f3256n.mo3816B1(i10, this.f3234c, this.f3249j0) : 0;
        int iMo3817D1 = i11 != 0 ? this.f3256n.mo3817D1(i11, this.f3234c, this.f3249j0) : 0;
        Trace.endSection();
        m4068l1();
        m4025R0();
        m4001H1(false);
        if (iArr != null) {
            iArr[0] = iMo3816B1;
            iArr[1] = iMo3817D1;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3280z) {
            return;
        }
        boolean zMo3934p = abstractC0770q.mo3934p();
        boolean zMo3936q = this.f3256n.mo3936q();
        if (zMo3934p || zMo3936q) {
            if (!zMo3934p) {
                i10 = 0;
            }
            if (!zMo3936q) {
                i11 = 0;
            }
            m4084r1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m4100x1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C0801p c0801p) {
        this.f3263q0 = c0801p;
        C0400o0.m2283m0(this, c0801p);
    }

    public void setAdapter(AbstractC0761h abstractC0761h) {
        setLayoutFrozen(false);
        m4091u1(abstractC0761h, false, true);
        m4041Z0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0765l interfaceC0765l) {
        if (interfaceC0765l == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f3244h) {
            m3983B0();
        }
        this.f3244h = z10;
        super.setClipToPadding(z10);
        if (this.f3274w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull C0766m c0766m) {
        C12778g.m48587g(c0766m);
        this.f3216J = c0766m;
        m3983B0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f3270u = z10;
    }

    public void setItemAnimator(AbstractC0767n abstractC0767n) {
        AbstractC0767n abstractC0767n2 = this.f3221O;
        if (abstractC0767n2 != null) {
            abstractC0767n2.mo4263k();
            this.f3221O.m4274v(null);
        }
        this.f3221O = abstractC0767n;
        if (abstractC0767n != null) {
            abstractC0767n.m4274v(this.f3259o0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f3234c.m4429L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(AbstractC0770q abstractC0770q) {
        if (abstractC0770q == this.f3256n) {
            return;
        }
        m4007J1();
        if (this.f3256n != null) {
            AbstractC0767n abstractC0767n = this.f3221O;
            if (abstractC0767n != null) {
                abstractC0767n.mo4263k();
            }
            this.f3256n.m4365p1(this.f3234c);
            this.f3256n.m4367q1(this.f3234c);
            this.f3234c.m4438c();
            if (this.f3268t) {
                this.f3256n.m4298F(this, this.f3234c);
            }
            this.f3256n.m4308J1(null);
            this.f3256n = null;
        } else {
            this.f3234c.m4438c();
        }
        this.f3240f.m4632o();
        this.f3256n = abstractC0770q;
        if (abstractC0770q != null) {
            if (abstractC0770q.f3367b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0770q + " is already attached to a RecyclerView:" + abstractC0770q.f3367b.m4032V());
            }
            abstractC0770q.m4308J1(this);
            if (this.f3268t) {
                this.f3256n.m4295E(this);
            }
        }
        this.f3234c.m4433P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m2435m(z10);
    }

    public void setOnFlingListener(AbstractC0773t abstractC0773t) {
        this.f3231a0 = abstractC0773t;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0775v abstractC0775v) {
        this.f3251k0 = abstractC0775v;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f3241f0 = z10;
    }

    public void setRecycledViewPool(C0776w c0776w) {
        this.f3234c.m4427J(c0776w);
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC0778y interfaceC0778y) {
        this.f3258o = interfaceC0778y;
    }

    public void setScrollState(int i10) {
        if (i10 == this.f3222P) {
            return;
        }
        if (f3193G0) {
            Log.d("RecyclerView", "setting scroll state to " + i10 + " from " + this.f3222P, new Exception());
        }
        this.f3222P = i10;
        if (i10 != 2) {
            m4010K1();
        }
        m4016N(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f3229W = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f3229W = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC0756e0 abstractC0756e0) {
        this.f3234c.m4428K(abstractC0756e0);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().m2437o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m2439q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f3280z) {
            m4082r("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f3280z = true;
                this.f3202A = true;
                m4007J1();
                return;
            }
            this.f3280z = false;
            if (this.f3278y && this.f3256n != null && this.f3254m != null) {
                requestLayout();
            }
            this.f3278y = false;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m4088t() {
        m4076o1();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: t1 */
    public void m4089t1(int i10) {
        if (this.f3280z) {
            return;
        }
        m4007J1();
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0770q.mo3892C1(i10);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m4090u0(long j10, AbstractC0760g0 abstractC0760g0, AbstractC0760g0 abstractC0760g1) {
        int iM4624g = this.f3240f.m4624g();
        for (int i10 = 0; i10 < iM4624g; i10++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4623f(i10));
            if (abstractC0760g0M3975n0 != abstractC0760g0 && m4064k0(abstractC0760g0M3975n0) == j10) {
                AbstractC0761h abstractC0761h = this.f3254m;
                if (abstractC0761h == null || !abstractC0761h.m4220i()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC0760g0M3975n0 + " \n View Holder 2:" + abstractC0760g0 + m4032V());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC0760g0M3975n0 + " \n View Holder 2:" + abstractC0760g0 + m4032V());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC0760g1 + " cannot be found but it is necessary for " + abstractC0760g0 + m4032V());
    }

    /* JADX INFO: renamed from: u1 */
    public final void m4091u1(AbstractC0761h<?> abstractC0761h, boolean z10, boolean z11) {
        AbstractC0761h abstractC0761h2 = this.f3254m;
        if (abstractC0761h2 != null) {
            abstractC0761h2.m4211B(this.f3232b);
            this.f3254m.m4232u(this);
        }
        if (!z10 || z11) {
            m4054g1();
        }
        this.f3238e.m4596y();
        AbstractC0761h<?> abstractC0761h3 = this.f3254m;
        this.f3254m = abstractC0761h;
        if (abstractC0761h != null) {
            abstractC0761h.m4237z(this.f3232b);
            abstractC0761h.m4228q(this);
        }
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            abstractC0770q.mo4307J0(abstractC0761h3, this.f3254m);
        }
        this.f3234c.m4460y(abstractC0761h3, this.f3254m, z10);
        this.f3249j0.f3306g = true;
    }

    /* JADX INFO: renamed from: v */
    public void m4092v() {
        int iM4627j = this.f3240f.m4627j();
        for (int i10 = 0; i10 < iM4627j; i10++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4626i(i10));
            if (!abstractC0760g0M3975n0.m4181K()) {
                abstractC0760g0M3975n0.m4186c();
            }
        }
        this.f3234c.m4439d();
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m4093v0() {
        return !this.f3274w || this.f3212F || this.f3238e.m4587p();
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m4094v1(AbstractC0760g0 abstractC0760g0, int i10) {
        if (!m3989D0()) {
            abstractC0760g0.f3329a.setImportantForAccessibility(i10);
            return true;
        }
        abstractC0760g0.f3345q = i10;
        this.f3275w0.add(abstractC0760g0);
        return false;
    }

    /* JADX INFO: renamed from: w */
    public void m4095w(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f3217K;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f3217K.onRelease();
            zIsFinished = this.f3217K.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3219M;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f3219M.onRelease();
            zIsFinished |= this.f3219M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3218L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f3218L.onRelease();
            zIsFinished |= this.f3218L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3220N;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f3220N.onRelease();
            zIsFinished |= this.f3220N.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m4096w0() {
        int iM4624g = this.f3240f.m4624g();
        for (int i10 = 0; i10 < iM4624g; i10++) {
            AbstractC0760g0 abstractC0760g0M3975n0 = m3975n0(this.f3240f.m4623f(i10));
            if (abstractC0760g0M3975n0 != null && !abstractC0760g0M3975n0.m4181K() && abstractC0760g0M3975n0.m4209z()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w1 */
    public final boolean m4097w1(@NonNull EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return m3977t0(-i10) < C3548e.m18811b(edgeEffect) * ((float) i11);
    }

    /* JADX INFO: renamed from: x */
    public int m4098x(int i10) {
        return m4101y(i10, this.f3217K, this.f3219M, getWidth());
    }

    /* JADX INFO: renamed from: x0 */
    public void m4099x0() {
        this.f3238e = new C0786a(new C0759g());
    }

    /* JADX INFO: renamed from: x1 */
    public boolean m4100x1(AccessibilityEvent accessibilityEvent) {
        if (!m3989D0()) {
            return false;
        }
        int iM49692a = accessibilityEvent != null ? C13024b.m49692a(accessibilityEvent) : 0;
        this.f3204B |= iM49692a != 0 ? iM49692a : 0;
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final int m4101y(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && C3548e.m18811b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / 4.0f) * C3548e.m18813d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || C3548e.m18811b(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / 4.0f) * C3548e.m18813d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: y0 */
    public final void m4102y0() {
        if (C0400o0.m2306y(this) == 0) {
            C0400o0.m2307y0(this, 8);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public void m4103y1(int i10, int i11) {
        m4106z1(i10, i11, null);
    }

    /* JADX INFO: renamed from: z */
    public int m4104z(int i10) {
        return m4101y(i10, this.f3218L, this.f3220N, getHeight());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m4105z0() {
        this.f3240f = new C0790e(new C0757f());
    }

    /* JADX INFO: renamed from: z1 */
    public void m4106z1(int i10, int i11, Interpolator interpolator) {
        m3981A1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C12419a.f45686a);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    public static class C0748a0 extends AbstractC10584a {
        public static final Parcelable.Creator<C0748a0> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public Parcelable f3283c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a0$a */
        public class a implements Parcelable.ClassLoaderCreator<C0748a0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0748a0 createFromParcel(Parcel parcel) {
                return new C0748a0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0748a0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0748a0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0748a0[] newArray(int i10) {
                return new C0748a0[i10];
            }
        }

        public C0748a0(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3283c = parcel.readParcelable(classLoader == null ? AbstractC0770q.class.getClassLoader() : classLoader);
        }

        /* JADX INFO: renamed from: f */
        public void m4107f(C0748a0 c0748a0) {
            this.f3283c = c0748a0.f3283c;
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f3283c, 0);
        }

        public C0748a0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3232b = new C0779z();
        this.f3234c = new C0777x();
        this.f3242g = new C0806u();
        this.f3246i = new RunnableC0747a();
        this.f3248j = new Rect();
        this.f3250k = new Rect();
        this.f3252l = new RectF();
        this.f3260p = new ArrayList();
        this.f3262q = new ArrayList<>();
        this.f3264r = new ArrayList<>();
        this.f3276x = 0;
        this.f3212F = false;
        this.f3213G = false;
        this.f3214H = 0;
        this.f3215I = 0;
        this.f3216J = f3201O0;
        this.f3221O = new C0791f();
        this.f3222P = 0;
        this.f3223Q = -1;
        this.f3237d0 = Float.MIN_VALUE;
        this.f3239e0 = Float.MIN_VALUE;
        this.f3241f0 = true;
        this.f3243g0 = new RunnableC0758f0();
        this.f3247i0 = f3198L0 ? new RunnableC0795j.b() : null;
        this.f3249j0 = new C0752c0();
        this.f3255m0 = false;
        this.f3257n0 = false;
        this.f3259o0 = new C0768o();
        this.f3261p0 = false;
        this.f3265r0 = new int[2];
        this.f3269t0 = new int[2];
        this.f3271u0 = new int[2];
        this.f3273v0 = new int[2];
        this.f3275w0 = new ArrayList();
        this.f3277x0 = new RunnableC0749b();
        this.f3281z0 = 0;
        this.f3203A0 = 0;
        this.f3207C0 = new C0753d();
        C0755e c0755e = new C0755e();
        this.f3209D0 = c0755e;
        this.f3211E0 = new C0380h(getContext(), c0755e);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3229W = viewConfiguration.getScaledTouchSlop();
        this.f3237d0 = C0406r0.m2407e(viewConfiguration, context);
        this.f3239e0 = C0406r0.m2410h(viewConfiguration, context);
        this.f3233b0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3235c0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3230a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f3221O.m4274v(this.f3259o0);
        m4099x0();
        m4105z0();
        m4102y0();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f3208D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0801p(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C12421c.f45690a, i10, 0);
        C0400o0.m2279k0(this, context, C12421c.f45690a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(C12421c.f45699j);
        if (typedArrayObtainStyledAttributes.getInt(C12421c.f45693d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f3244h = typedArrayObtainStyledAttributes.getBoolean(C12421c.f45692c, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C12421c.f45694e, false);
        this.f3272v = z10;
        if (z10) {
            m3980A0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C12421c.f45697h), typedArrayObtainStyledAttributes.getDrawable(C12421c.f45698i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C12421c.f45695f), typedArrayObtainStyledAttributes.getDrawable(C12421c.f45696g));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f3205B0 = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        m3982B(context, string, attributeSet, i10, 0);
        int[] iArr = f3194H0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        C0400o0.m2279k0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        C10222a.m40972d(this, true);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$r */
    public static class C0771r extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC0760g0 f3390a;

        /* JADX INFO: renamed from: b */
        public final Rect f3391b;

        /* JADX INFO: renamed from: c */
        public boolean f3392c;

        /* JADX INFO: renamed from: d */
        public boolean f3393d;

        public C0771r(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3391b = new Rect();
            this.f3392c = true;
            this.f3393d = false;
        }

        /* JADX INFO: renamed from: a */
        public int m4391a() {
            return this.f3390a.m4194k();
        }

        /* JADX INFO: renamed from: b */
        public int m4392b() {
            return this.f3390a.m4197n();
        }

        /* JADX INFO: renamed from: c */
        public boolean m4393c() {
            return this.f3390a.m4209z();
        }

        /* JADX INFO: renamed from: d */
        public boolean m4394d() {
            return this.f3390a.m4206w();
        }

        /* JADX INFO: renamed from: e */
        public boolean m4395e() {
            return this.f3390a.m4204u();
        }

        public C0771r(int i10, int i11) {
            super(i10, i11);
            this.f3391b = new Rect();
            this.f3392c = true;
            this.f3393d = false;
        }

        public C0771r(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3391b = new Rect();
            this.f3392c = true;
            this.f3393d = false;
        }

        public C0771r(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3391b = new Rect();
            this.f3392c = true;
            this.f3393d = false;
        }

        public C0771r(C0771r c0771r) {
            super((ViewGroup.LayoutParams) c0771r);
            this.f3391b = new Rect();
            this.f3392c = true;
            this.f3393d = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0770q abstractC0770q = this.f3256n;
        if (abstractC0770q != null) {
            return abstractC0770q.mo3822K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m4032V());
    }
}

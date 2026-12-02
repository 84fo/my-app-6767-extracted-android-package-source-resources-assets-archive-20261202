package p436s3;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import java.util.Arrays;

/* JADX INFO: renamed from: s3.c */
/* JADX INFO: loaded from: classes.dex */
public class C10878c {

    /* JADX INFO: renamed from: x */
    public static final Interpolator f40301x = new a();

    /* JADX INFO: renamed from: a */
    public int f40302a;

    /* JADX INFO: renamed from: b */
    public int f40303b;

    /* JADX INFO: renamed from: d */
    public float[] f40305d;

    /* JADX INFO: renamed from: e */
    public float[] f40306e;

    /* JADX INFO: renamed from: f */
    public float[] f40307f;

    /* JADX INFO: renamed from: g */
    public float[] f40308g;

    /* JADX INFO: renamed from: h */
    public int[] f40309h;

    /* JADX INFO: renamed from: i */
    public int[] f40310i;

    /* JADX INFO: renamed from: j */
    public int[] f40311j;

    /* JADX INFO: renamed from: k */
    public int f40312k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f40313l;

    /* JADX INFO: renamed from: m */
    public float f40314m;

    /* JADX INFO: renamed from: n */
    public float f40315n;

    /* JADX INFO: renamed from: o */
    public int f40316o;

    /* JADX INFO: renamed from: p */
    public final int f40317p;

    /* JADX INFO: renamed from: q */
    public int f40318q;

    /* JADX INFO: renamed from: r */
    public OverScroller f40319r;

    /* JADX INFO: renamed from: s */
    public final c f40320s;

    /* JADX INFO: renamed from: t */
    public View f40321t;

    /* JADX INFO: renamed from: u */
    public boolean f40322u;

    /* JADX INFO: renamed from: v */
    public final ViewGroup f40323v;

    /* JADX INFO: renamed from: c */
    public int f40304c = -1;

    /* JADX INFO: renamed from: w */
    public final Runnable f40324w = new b();

    /* JADX INFO: renamed from: s3.c$a */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: s3.c$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C10878c.this.m42957E(0);
        }
    }

    /* JADX INFO: renamed from: s3.c$c */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract int mo12385a(@NonNull View view, int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract int mo12386b(@NonNull View view, int i10, int i11);

        /* JADX INFO: renamed from: c */
        public int m42986c(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: d */
        public int mo12387d(@NonNull View view) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int mo12538e(@NonNull View view) {
            return 0;
        }

        /* JADX INFO: renamed from: f */
        public void m42987f(int i10, int i11) {
        }

        /* JADX INFO: renamed from: g */
        public boolean m42988g(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: h */
        public void m42989h(int i10, int i11) {
        }

        /* JADX INFO: renamed from: i */
        public void mo12388i(@NonNull View view, int i10) {
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo12389j(int i10);

        /* JADX INFO: renamed from: k */
        public abstract void mo12390k(@NonNull View view, int i10, int i11, int i12, int i13);

        /* JADX INFO: renamed from: l */
        public abstract void mo12391l(@NonNull View view, float f10, float f11);

        /* JADX INFO: renamed from: m */
        public abstract boolean mo12392m(@NonNull View view, int i10);
    }

    public C10878c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f40323v = viewGroup;
        this.f40320s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f40317p = i10;
        this.f40316o = i10;
        this.f40303b = viewConfiguration.getScaledTouchSlop();
        this.f40314m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f40315n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f40319r = new OverScroller(context, f40301x);
    }

    /* JADX INFO: renamed from: l */
    public static C10878c m42951l(@NonNull ViewGroup viewGroup, float f10, @NonNull c cVar) {
        C10878c c10878cM42952m = m42952m(viewGroup, cVar);
        c10878cM42952m.f40303b = (int) (c10878cM42952m.f40303b * (1.0f / f10));
        return c10878cM42952m;
    }

    /* JADX INFO: renamed from: m */
    public static C10878c m42952m(@NonNull ViewGroup viewGroup, @NonNull c cVar) {
        return new C10878c(viewGroup.getContext(), viewGroup, cVar);
    }

    /* JADX INFO: renamed from: A */
    public final void m42953A() {
        this.f40313l.computeCurrentVelocity(1000, this.f40314m);
        m42973n(m42966e(this.f40313l.getXVelocity(this.f40304c), this.f40315n, this.f40314m), m42966e(this.f40313l.getYVelocity(this.f40304c), this.f40315n, this.f40314m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [s3.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: B */
    public final void m42954B(float f10, float f11, int i10) {
        boolean zM42964c = m42964c(f10, f11, i10, 1);
        ?? r10 = zM42964c;
        if (m42964c(f11, f10, i10, 4)) {
            r10 = (zM42964c ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (m42964c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (m42964c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f40310i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f40320s.m42987f(r12, i10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m42955C(float f10, float f11, int i10) {
        m42976q(i10);
        float[] fArr = this.f40305d;
        this.f40307f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f40306e;
        this.f40308g[i10] = f11;
        fArr2[i10] = f11;
        this.f40309h[i10] = m42979t((int) f10, (int) f11);
        this.f40312k |= 1 << i10;
    }

    /* JADX INFO: renamed from: D */
    public final void m42956D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (m42983x(pointerId)) {
                float x5 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f40307f[pointerId] = x5;
                this.f40308g[pointerId] = y10;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m42957E(int i10) {
        this.f40323v.removeCallbacks(this.f40324w);
        if (this.f40302a != i10) {
            this.f40302a = i10;
            this.f40320s.mo12389j(i10);
            if (this.f40302a == 0) {
                this.f40321t = null;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m42958F(int i10, int i11) {
        if (this.f40322u) {
            return m42978s(i10, i11, (int) this.f40313l.getXVelocity(this.f40304c), (int) this.f40313l.getYVelocity(this.f40304c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX INFO: renamed from: G */
    public boolean m42959G(@NonNull MotionEvent motionEvent) {
        View viewM42977r;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m42962a();
        }
        if (this.f40313l == null) {
            this.f40313l = VelocityTracker.obtain();
        }
        this.f40313l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m42955C(x5, y10, pointerId);
            View viewM42977r2 = m42977r((int) x5, (int) y10);
            if (viewM42977r2 == this.f40321t && this.f40302a == 2) {
                m42961I(viewM42977r2, pointerId);
            }
            int i10 = this.f40309h[pointerId];
            int i11 = this.f40318q;
            if ((i10 & i11) != 0) {
                this.f40320s.m42989h(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            m42962a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m42962a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x10 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m42955C(x10, y11, pointerId2);
                int i12 = this.f40302a;
                if (i12 == 0) {
                    int i13 = this.f40309h[pointerId2];
                    int i14 = this.f40318q;
                    if ((i13 & i14) != 0) {
                        this.f40320s.m42989h(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewM42977r = m42977r((int) x10, (int) y11)) == this.f40321t) {
                    m42961I(viewM42977r, pointerId2);
                }
            } else if (actionMasked == 6) {
                m42969h(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f40305d != null && this.f40306e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (m42983x(pointerId3)) {
                    float x11 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x11 - this.f40305d[pointerId3];
                    float f11 = y12 - this.f40306e[pointerId3];
                    View viewM42977r3 = m42977r((int) x11, (int) y12);
                    boolean z10 = viewM42977r3 != null && m42965d(viewM42977r3, f10, f11);
                    if (!z10) {
                        m42954B(f10, f11, pointerId3);
                        if (this.f40302a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM42977r3.getLeft();
                        int i16 = (int) f10;
                        int iMo12385a = this.f40320s.mo12385a(viewM42977r3, left + i16, i16);
                        int top = viewM42977r3.getTop();
                        int i17 = (int) f11;
                        int iMo12386b = this.f40320s.mo12386b(viewM42977r3, top + i17, i17);
                        int iMo12387d = this.f40320s.mo12387d(viewM42977r3);
                        int iMo12538e = this.f40320s.mo12538e(viewM42977r3);
                        if ((iMo12387d == 0 || (iMo12387d > 0 && iMo12385a == left)) && (iMo12538e == 0 || (iMo12538e > 0 && iMo12386b == top))) {
                            break;
                        }
                        m42954B(f10, f11, pointerId3);
                        if (this.f40302a != 1 || (z10 && m42961I(viewM42977r3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m42956D(motionEvent);
        }
        return this.f40302a == 1;
    }

    /* JADX INFO: renamed from: H */
    public boolean m42960H(@NonNull View view, int i10, int i11) {
        this.f40321t = view;
        this.f40304c = -1;
        boolean zM42978s = m42978s(i10, i11, 0, 0);
        if (!zM42978s && this.f40302a == 0 && this.f40321t != null) {
            this.f40321t = null;
        }
        return zM42978s;
    }

    /* JADX INFO: renamed from: I */
    public boolean m42961I(View view, int i10) {
        if (view == this.f40321t && this.f40304c == i10) {
            return true;
        }
        if (view == null || !this.f40320s.mo12392m(view, i10)) {
            return false;
        }
        this.f40304c = i10;
        m42963b(view, i10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m42962a() {
        this.f40304c = -1;
        m42968g();
        VelocityTracker velocityTracker = this.f40313l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f40313l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42963b(@NonNull View view, int i10) {
        if (view.getParent() == this.f40323v) {
            this.f40321t = view;
            this.f40304c = i10;
            this.f40320s.mo12388i(view, i10);
            m42957E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f40323v + ")");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m42964c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f40309h[i10] & i11) == i11 && (this.f40318q & i11) != 0 && (this.f40311j[i10] & i11) != i11 && (this.f40310i[i10] & i11) != i11) {
            int i12 = this.f40303b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f40320s.m42988g(i11)) {
                    int[] iArr = this.f40311j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f40310i[i10] & i11) == 0 && fAbs > this.f40303b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m42965d(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f40320s.mo12387d(view) > 0;
        boolean z11 = this.f40320s.mo12538e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f40303b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f40303b);
        }
        return z11 && Math.abs(f11) > ((float) this.f40303b);
    }

    /* JADX INFO: renamed from: e */
    public final float m42966e(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    /* JADX INFO: renamed from: f */
    public final int m42967f(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m42968g() {
        float[] fArr = this.f40305d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f40306e, 0.0f);
        Arrays.fill(this.f40307f, 0.0f);
        Arrays.fill(this.f40308g, 0.0f);
        Arrays.fill(this.f40309h, 0);
        Arrays.fill(this.f40310i, 0);
        Arrays.fill(this.f40311j, 0);
        this.f40312k = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m42969h(int i10) {
        if (this.f40305d == null || !m42982w(i10)) {
            return;
        }
        this.f40305d[i10] = 0.0f;
        this.f40306e[i10] = 0.0f;
        this.f40307f[i10] = 0.0f;
        this.f40308g[i10] = 0.0f;
        this.f40309h[i10] = 0;
        this.f40310i[i10] = 0;
        this.f40311j[i10] = 0;
        this.f40312k = (~(1 << i10)) & this.f40312k;
    }

    /* JADX INFO: renamed from: i */
    public final int m42970i(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f40323v.getWidth();
        float f10 = width / 2;
        float fM42974o = f10 + (m42974o(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM42974o / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: j */
    public final int m42971j(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iM42967f = m42967f(i12, (int) this.f40315n, (int) this.f40314m);
        int iM42967f2 = m42967f(i13, (int) this.f40315n, (int) this.f40314m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iM42967f);
        int iAbs4 = Math.abs(iM42967f2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iM42967f != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iM42967f2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((m42970i(i10, iM42967f, this.f40320s.mo12387d(view)) * f14) + (m42970i(i11, iM42967f2, this.f40320s.mo12538e(view)) * (f12 / f13)));
    }

    /* JADX INFO: renamed from: k */
    public boolean m42972k(boolean z10) {
        if (this.f40302a == 2) {
            boolean zComputeScrollOffset = this.f40319r.computeScrollOffset();
            int currX = this.f40319r.getCurrX();
            int currY = this.f40319r.getCurrY();
            int left = currX - this.f40321t.getLeft();
            int top = currY - this.f40321t.getTop();
            if (left != 0) {
                C0400o0.m2254W(this.f40321t, left);
            }
            if (top != 0) {
                C0400o0.m2255X(this.f40321t, top);
            }
            if (left != 0 || top != 0) {
                this.f40320s.mo12390k(this.f40321t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f40319r.getFinalX() && currY == this.f40319r.getFinalY()) {
                this.f40319r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f40323v.post(this.f40324w);
                } else {
                    m42957E(0);
                }
            }
        }
        return this.f40302a == 2;
    }

    /* JADX INFO: renamed from: n */
    public final void m42973n(float f10, float f11) {
        this.f40322u = true;
        this.f40320s.mo12391l(this.f40321t, f10, f11);
        this.f40322u = false;
        if (this.f40302a == 1) {
            m42957E(0);
        }
    }

    /* JADX INFO: renamed from: o */
    public final float m42974o(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: p */
    public final void m42975p(int i10, int i11, int i12, int i13) {
        int left = this.f40321t.getLeft();
        int top = this.f40321t.getTop();
        if (i12 != 0) {
            i10 = this.f40320s.mo12385a(this.f40321t, i10, i12);
            C0400o0.m2254W(this.f40321t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f40320s.mo12386b(this.f40321t, i11, i13);
            C0400o0.m2255X(this.f40321t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f40320s.mo12390k(this.f40321t, i14, i15, i14 - left, i15 - top);
    }

    /* JADX INFO: renamed from: q */
    public final void m42976q(int i10) {
        float[] fArr = this.f40305d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f40306e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f40307f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f40308g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f40309h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f40310i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f40311j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f40305d = fArr2;
            this.f40306e = fArr3;
            this.f40307f = fArr4;
            this.f40308g = fArr5;
            this.f40309h = iArr;
            this.f40310i = iArr2;
            this.f40311j = iArr3;
        }
    }

    /* JADX INFO: renamed from: r */
    public View m42977r(int i10, int i11) {
        for (int childCount = this.f40323v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f40323v.getChildAt(this.f40320s.m42986c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m42978s(int i10, int i11, int i12, int i13) {
        int left = this.f40321t.getLeft();
        int top = this.f40321t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f40319r.abortAnimation();
            m42957E(0);
            return false;
        }
        this.f40319r.startScroll(left, top, i14, i15, m42971j(this.f40321t, i14, i15, i12, i13));
        m42957E(2);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final int m42979t(int i10, int i11) {
        int i12 = i10 < this.f40323v.getLeft() + this.f40316o ? 1 : 0;
        if (i11 < this.f40323v.getTop() + this.f40316o) {
            i12 |= 4;
        }
        if (i10 > this.f40323v.getRight() - this.f40316o) {
            i12 |= 2;
        }
        return i11 > this.f40323v.getBottom() - this.f40316o ? i12 | 8 : i12;
    }

    /* JADX INFO: renamed from: u */
    public int m42980u() {
        return this.f40303b;
    }

    /* JADX INFO: renamed from: v */
    public boolean m42981v(int i10, int i11) {
        return m42984y(this.f40321t, i10, i11);
    }

    /* JADX INFO: renamed from: w */
    public boolean m42982w(int i10) {
        return ((1 << i10) & this.f40312k) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m42983x(int i10) {
        if (m42982w(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m42984y(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    /* JADX INFO: renamed from: z */
    public void m42985z(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m42962a();
        }
        if (this.f40313l == null) {
            this.f40313l = VelocityTracker.obtain();
        }
        this.f40313l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM42977r = m42977r((int) x5, (int) y10);
            m42955C(x5, y10, pointerId);
            m42961I(viewM42977r, pointerId);
            int i12 = this.f40309h[pointerId];
            int i13 = this.f40318q;
            if ((i12 & i13) != 0) {
                this.f40320s.m42989h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f40302a == 1) {
                m42953A();
            }
            m42962a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f40302a == 1) {
                if (m42983x(this.f40304c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f40304c);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f40307f;
                    int i14 = this.f40304c;
                    int i15 = (int) (x10 - fArr[i14]);
                    int i16 = (int) (y11 - this.f40308g[i14]);
                    m42975p(this.f40321t.getLeft() + i15, this.f40321t.getTop() + i16, i15, i16);
                    m42956D(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (m42983x(pointerId2)) {
                    float x11 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x11 - this.f40305d[pointerId2];
                    float f11 = y12 - this.f40306e[pointerId2];
                    m42954B(f10, f11, pointerId2);
                    if (this.f40302a != 1) {
                        View viewM42977r2 = m42977r((int) x11, (int) y12);
                        if (m42965d(viewM42977r2, f10, f11) && m42961I(viewM42977r2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            m42956D(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f40302a == 1) {
                m42973n(0.0f, 0.0f);
            }
            m42962a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x12 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            m42955C(x12, y13, pointerId3);
            if (this.f40302a != 0) {
                if (m42981v((int) x12, (int) y13)) {
                    m42961I(this.f40321t, pointerId3);
                    return;
                }
                return;
            } else {
                m42961I(m42977r((int) x12, (int) y13), pointerId3);
                int i17 = this.f40309h[pointerId3];
                int i18 = this.f40318q;
                if ((i17 & i18) != 0) {
                    this.f40320s.m42989h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f40302a == 1 && pointerId4 == this.f40304c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f40304c) {
                    View viewM42977r3 = m42977r((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f40321t;
                    if (viewM42977r3 == view && m42961I(view, pointerId5)) {
                        i10 = this.f40304c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                m42953A();
            }
        }
        m42969h(pointerId4);
    }
}

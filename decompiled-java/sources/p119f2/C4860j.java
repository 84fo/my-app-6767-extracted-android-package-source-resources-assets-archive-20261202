package p119f2;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.InterfaceC0415w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p146g2.C5590a;

/* JADX INFO: renamed from: f2.j */
/* JADX INFO: loaded from: classes.dex */
public class C4860j extends ConstraintLayout implements InterfaceC0415w {

    /* JADX INFO: renamed from: v0 */
    public static boolean f19540v0;

    /* JADX INFO: renamed from: A */
    public Interpolator f19541A;

    /* JADX INFO: renamed from: B */
    public float f19542B;

    /* JADX INFO: renamed from: C */
    public int f19543C;

    /* JADX INFO: renamed from: D */
    public int f19544D;

    /* JADX INFO: renamed from: E */
    public int f19545E;

    /* JADX INFO: renamed from: F */
    public boolean f19546F;

    /* JADX INFO: renamed from: G */
    public HashMap<View, C4857g> f19547G;

    /* JADX INFO: renamed from: H */
    public long f19548H;

    /* JADX INFO: renamed from: I */
    public float f19549I;

    /* JADX INFO: renamed from: J */
    public float f19550J;

    /* JADX INFO: renamed from: K */
    public float f19551K;

    /* JADX INFO: renamed from: L */
    public long f19552L;

    /* JADX INFO: renamed from: M */
    public float f19553M;

    /* JADX INFO: renamed from: N */
    public boolean f19554N;

    /* JADX INFO: renamed from: O */
    public boolean f19555O;

    /* JADX INFO: renamed from: P */
    public c f19556P;

    /* JADX INFO: renamed from: Q */
    public int f19557Q;

    /* JADX INFO: renamed from: R */
    public boolean f19558R;

    /* JADX INFO: renamed from: S */
    public C4852b f19559S;

    /* JADX INFO: renamed from: T */
    public boolean f19560T;

    /* JADX INFO: renamed from: U */
    public float f19561U;

    /* JADX INFO: renamed from: V */
    public float f19562V;

    /* JADX INFO: renamed from: W */
    public long f19563W;

    /* JADX INFO: renamed from: a0 */
    public float f19564a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f19565b0;

    /* JADX INFO: renamed from: c0 */
    public ArrayList<C4858h> f19566c0;

    /* JADX INFO: renamed from: d0 */
    public ArrayList<C4858h> f19567d0;

    /* JADX INFO: renamed from: e0 */
    public ArrayList<C4858h> f19568e0;

    /* JADX INFO: renamed from: f0 */
    public CopyOnWriteArrayList<c> f19569f0;

    /* JADX INFO: renamed from: g0 */
    public int f19570g0;

    /* JADX INFO: renamed from: h0 */
    public float f19571h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f19572i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f19573j0;

    /* JADX INFO: renamed from: k0 */
    public float f19574k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f19575l0;

    /* JADX INFO: renamed from: m0 */
    public b f19576m0;

    /* JADX INFO: renamed from: n0 */
    public Runnable f19577n0;

    /* JADX INFO: renamed from: o0 */
    public int[] f19578o0;

    /* JADX INFO: renamed from: p0 */
    public int f19579p0;

    /* JADX INFO: renamed from: q0 */
    public int f19580q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f19581r0;

    /* JADX INFO: renamed from: s0 */
    public d f19582s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f19583t0;

    /* JADX INFO: renamed from: u0 */
    public ArrayList<Integer> f19584u0;

    /* JADX INFO: renamed from: z */
    public Interpolator f19585z;

    /* JADX INFO: renamed from: f2.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4860j.this.f19576m0.m23057a();
        }
    }

    /* JADX INFO: renamed from: f2.j$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public float f19587a = Float.NaN;

        /* JADX INFO: renamed from: b */
        public float f19588b = Float.NaN;

        /* JADX INFO: renamed from: c */
        public int f19589c = -1;

        /* JADX INFO: renamed from: d */
        public int f19590d = -1;

        /* JADX INFO: renamed from: e */
        public final String f19591e = "motion.progress";

        /* JADX INFO: renamed from: f */
        public final String f19592f = "motion.velocity";

        /* JADX INFO: renamed from: g */
        public final String f19593g = "motion.StartState";

        /* JADX INFO: renamed from: h */
        public final String f19594h = "motion.EndState";

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public void m23057a() {
            int i10 = this.f19589c;
            if (i10 != -1 || this.f19590d != -1) {
                if (i10 == -1) {
                    C4860j.this.m23054R(this.f19590d);
                } else {
                    int i11 = this.f19590d;
                    if (i11 == -1) {
                        C4860j.this.m23051O(i10, -1, -1);
                    } else {
                        C4860j.this.m23052P(i10, i11);
                    }
                }
                C4860j.this.setState(d.SETUP);
            }
            if (Float.isNaN(this.f19588b)) {
                if (Float.isNaN(this.f19587a)) {
                    return;
                }
                C4860j.this.setProgress(this.f19587a);
            } else {
                C4860j.this.m23050N(this.f19587a, this.f19588b);
                this.f19587a = Float.NaN;
                this.f19588b = Float.NaN;
                this.f19589c = -1;
                this.f19590d = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        public Bundle m23058b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f19587a);
            bundle.putFloat("motion.velocity", this.f19588b);
            bundle.putInt("motion.StartState", this.f19589c);
            bundle.putInt("motion.EndState", this.f19590d);
            return bundle;
        }

        /* JADX INFO: renamed from: c */
        public void m23059c() {
            this.f19590d = C4860j.this.f19545E;
            this.f19589c = C4860j.this.f19543C;
            this.f19588b = C4860j.this.getVelocity();
            this.f19587a = C4860j.this.getProgress();
        }

        /* JADX INFO: renamed from: d */
        public void m23060d(int i10) {
            this.f19590d = i10;
        }

        /* JADX INFO: renamed from: e */
        public void m23061e(float f10) {
            this.f19587a = f10;
        }

        /* JADX INFO: renamed from: f */
        public void m23062f(int i10) {
            this.f19589c = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m23063g(Bundle bundle) {
            this.f19587a = bundle.getFloat("motion.progress");
            this.f19588b = bundle.getFloat("motion.velocity");
            this.f19589c = bundle.getInt("motion.StartState");
            this.f19590d = bundle.getInt("motion.EndState");
        }

        /* JADX INFO: renamed from: h */
        public void m23064h(float f10) {
            this.f19588b = f10;
        }
    }

    /* JADX INFO: renamed from: f2.j$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo23031a(C4860j c4860j, int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo23032b(C4860j c4860j, int i10);

        /* JADX INFO: renamed from: c */
        void mo23033c(C4860j c4860j, int i10, int i11, float f10);
    }

    /* JADX INFO: renamed from: f2.j$d */
    public enum d {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* JADX INFO: renamed from: G */
    public void m23043G(float f10) {
    }

    /* JADX INFO: renamed from: H */
    public void m23044H(boolean z10) {
        boolean z11;
        int i10;
        float interpolation;
        boolean z12;
        if (this.f19552L == -1) {
            this.f19552L = getNanoTime();
        }
        float f10 = this.f19551K;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f19544D = -1;
        }
        boolean z13 = false;
        if (this.f19565b0 || (this.f19555O && (z10 || this.f19553M != f10))) {
            float fSignum = Math.signum(this.f19553M - f10);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f19585z;
            float f11 = !(interpolator instanceof AbstractInterpolatorC4859i) ? (((nanoTime - this.f19552L) * fSignum) * 1.0E-9f) / this.f19549I : 0.0f;
            float f12 = this.f19551K + f11;
            if (this.f19554N) {
                f12 = this.f19553M;
            }
            if ((fSignum <= 0.0f || f12 < this.f19553M) && (fSignum > 0.0f || f12 > this.f19553M)) {
                z11 = false;
            } else {
                f12 = this.f19553M;
                this.f19555O = false;
                z11 = true;
            }
            this.f19551K = f12;
            this.f19550J = f12;
            this.f19552L = nanoTime;
            if (interpolator == null || z11) {
                this.f19542B = f11;
            } else {
                if (this.f19558R) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f19548H) * 1.0E-9f);
                    Interpolator interpolator2 = this.f19585z;
                    if (interpolator2 == null) {
                        throw null;
                    }
                    this.f19551K = interpolation;
                    this.f19552L = nanoTime;
                    if (interpolator2 instanceof AbstractInterpolatorC4859i) {
                        float fM23039a = ((AbstractInterpolatorC4859i) interpolator2).m23039a();
                        this.f19542B = fM23039a;
                        Math.abs(fM23039a);
                        if (fM23039a > 0.0f && interpolation >= 1.0f) {
                            this.f19551K = 1.0f;
                            this.f19555O = false;
                            interpolation = 1.0f;
                        }
                        if (fM23039a < 0.0f && interpolation <= 0.0f) {
                            this.f19551K = 0.0f;
                            this.f19555O = false;
                            f12 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                    Interpolator interpolator3 = this.f19585z;
                    if (interpolator3 instanceof AbstractInterpolatorC4859i) {
                        this.f19542B = ((AbstractInterpolatorC4859i) interpolator3).m23039a();
                    } else {
                        this.f19542B = ((interpolator3.getInterpolation(f12 + f11) - interpolation) * fSignum) / f11;
                    }
                }
                f12 = interpolation;
            }
            if (Math.abs(this.f19542B) > 1.0E-5f) {
                setState(d.MOVING);
            }
            if ((fSignum > 0.0f && f12 >= this.f19553M) || (fSignum <= 0.0f && f12 <= this.f19553M)) {
                f12 = this.f19553M;
                this.f19555O = false;
            }
            if (f12 >= 1.0f || f12 <= 0.0f) {
                this.f19555O = false;
                setState(d.FINISHED);
            }
            int childCount = getChildCount();
            this.f19565b0 = false;
            long nanoTime2 = getNanoTime();
            this.f19574k0 = f12;
            Interpolator interpolator4 = this.f19541A;
            float interpolation2 = interpolator4 == null ? f12 : interpolator4.getInterpolation(f12);
            Interpolator interpolator5 = this.f19541A;
            if (interpolator5 != null) {
                float interpolation3 = interpolator5.getInterpolation((fSignum / this.f19549I) + f12);
                this.f19542B = interpolation3;
                this.f19542B = interpolation3 - this.f19541A.getInterpolation(f12);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C4857g c4857g = this.f19547G.get(childAt);
                if (c4857g != null) {
                    this.f19565b0 = c4857g.m23030c(childAt, interpolation2, nanoTime2, null) | this.f19565b0;
                }
            }
            boolean z14 = (fSignum > 0.0f && f12 >= this.f19553M) || (fSignum <= 0.0f && f12 <= this.f19553M);
            if (!this.f19565b0 && !this.f19555O && z14) {
                setState(d.FINISHED);
            }
            if (this.f19573j0) {
                requestLayout();
            }
            boolean z15 = (!z14) | this.f19565b0;
            this.f19565b0 = z15;
            if (f12 <= 0.0f && (i10 = this.f19543C) != -1 && this.f19544D != i10) {
                this.f19544D = i10;
                throw null;
            }
            if (f12 >= 1.0d) {
                int i12 = this.f19544D;
                int i13 = this.f19545E;
                if (i12 != i13) {
                    this.f19544D = i13;
                    throw null;
                }
            }
            if (z15 || this.f19555O) {
                invalidate();
            } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                setState(d.FINISHED);
            }
            if (!this.f19565b0 && !this.f19555O && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                m23048L();
            }
        }
        float f13 = this.f19551K;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.f19544D;
                int i15 = this.f19543C;
                z12 = i14 != i15;
                this.f19544D = i15;
            }
            this.f19583t0 |= z13;
            if (z13 && !this.f19575l0) {
                requestLayout();
            }
            this.f19550J = this.f19551K;
        }
        int i16 = this.f19544D;
        int i17 = this.f19545E;
        z12 = i16 != i17;
        this.f19544D = i17;
        z13 = z12;
        this.f19583t0 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f19550J = this.f19551K;
    }

    /* JADX INFO: renamed from: I */
    public final void m23045I() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if ((this.f19556P == null && ((copyOnWriteArrayList = this.f19569f0) == null || copyOnWriteArrayList.isEmpty())) || this.f19571h0 == this.f19550J) {
            return;
        }
        if (this.f19570g0 != -1) {
            m23047K();
            this.f19572i0 = true;
        }
        this.f19570g0 = -1;
        float f10 = this.f19550J;
        this.f19571h0 = f10;
        c cVar = this.f19556P;
        if (cVar != null) {
            cVar.mo23033c(this, this.f19543C, this.f19545E, f10);
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.f19569f0;
        if (copyOnWriteArrayList2 != null) {
            Iterator<c> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().mo23033c(this, this.f19543C, this.f19545E, this.f19550J);
            }
        }
        this.f19572i0 = true;
    }

    /* JADX INFO: renamed from: J */
    public void m23046J() {
        int iIntValue;
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if ((this.f19556P != null || ((copyOnWriteArrayList = this.f19569f0) != null && !copyOnWriteArrayList.isEmpty())) && this.f19570g0 == -1) {
            this.f19570g0 = this.f19544D;
            if (this.f19584u0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.f19584u0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i10 = this.f19544D;
            if (iIntValue != i10 && i10 != -1) {
                this.f19584u0.add(Integer.valueOf(i10));
            }
        }
        m23049M();
        Runnable runnable = this.f19577n0;
        if (runnable != null) {
            runnable.run();
            this.f19577n0 = null;
        }
        int[] iArr = this.f19578o0;
        if (iArr == null || this.f19579p0 <= 0) {
            return;
        }
        m23054R(iArr[0]);
        int[] iArr2 = this.f19578o0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f19579p0--;
    }

    /* JADX INFO: renamed from: K */
    public final void m23047K() {
        c cVar = this.f19556P;
        if (cVar != null) {
            cVar.mo23031a(this, this.f19543C, this.f19545E);
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f19569f0;
        if (copyOnWriteArrayList != null) {
            Iterator<c> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo23031a(this, this.f19543C, this.f19545E);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public void m23048L() {
    }

    /* JADX INFO: renamed from: M */
    public final void m23049M() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if (this.f19556P == null && ((copyOnWriteArrayList = this.f19569f0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i10 = 0;
        this.f19572i0 = false;
        ArrayList<Integer> arrayList = this.f19584u0;
        int size = arrayList.size();
        while (i10 < size) {
            Integer num = arrayList.get(i10);
            i10++;
            Integer num2 = num;
            c cVar = this.f19556P;
            if (cVar != null) {
                cVar.mo23032b(this, num2.intValue());
            }
            CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.f19569f0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<c> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().mo23032b(this, num2.intValue());
                }
            }
        }
        this.f19584u0.clear();
    }

    /* JADX INFO: renamed from: N */
    public void m23050N(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f19576m0 == null) {
                this.f19576m0 = new b();
            }
            this.f19576m0.m23061e(f10);
            this.f19576m0.m23064h(f11);
            return;
        }
        setProgress(f10);
        setState(d.MOVING);
        this.f19542B = f11;
        if (f11 != 0.0f) {
            m23043G(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            m23043G(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m23051O(int i10, int i11, int i12) {
        setState(d.SETUP);
        this.f19544D = i10;
        this.f19543C = -1;
        this.f19545E = -1;
        C5590a c5590a = this.f1637k;
        if (c5590a != null) {
            c5590a.m25499d(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m23052P(int i10, int i11) {
        if (isAttachedToWindow()) {
            return;
        }
        if (this.f19576m0 == null) {
            this.f19576m0 = new b();
        }
        this.f19576m0.m23062f(i10);
        this.f19576m0.m23060d(i11);
    }

    /* JADX INFO: renamed from: Q */
    public void m23053Q() {
        m23043G(1.0f);
        this.f19577n0 = null;
    }

    /* JADX INFO: renamed from: R */
    public void m23054R(int i10) {
        if (isAttachedToWindow()) {
            m23055S(i10, -1, -1);
            return;
        }
        if (this.f19576m0 == null) {
            this.f19576m0 = new b();
        }
        this.f19576m0.m23060d(i10);
    }

    /* JADX INFO: renamed from: S */
    public void m23055S(int i10, int i11, int i12) {
        m23056T(i10, i11, i12, -1);
    }

    /* JADX INFO: renamed from: T */
    public void m23056T(int i10, int i11, int i12, int i13) {
        int i14 = this.f19544D;
        if (i14 == i10) {
            return;
        }
        if (this.f19543C == i10) {
            m23043G(0.0f);
            if (i13 > 0) {
                this.f19549I = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f19545E == i10) {
            m23043G(1.0f);
            if (i13 > 0) {
                this.f19549I = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f19545E = i10;
        if (i14 != -1) {
            m23052P(i14, i10);
            m23043G(1.0f);
            this.f19551K = 0.0f;
            m23053Q();
            if (i13 > 0) {
                this.f19549I = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f19558R = false;
        this.f19553M = 1.0f;
        this.f19550J = 0.0f;
        this.f19551K = 0.0f;
        this.f19552L = getNanoTime();
        this.f19548H = getNanoTime();
        this.f19554N = false;
        this.f19585z = null;
        if (i13 == -1) {
            throw null;
        }
        this.f19543C = -1;
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ArrayList<C4858h> arrayList = this.f19568e0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C4858h c4858h = arrayList.get(i10);
                i10++;
                c4858h.m23037w(canvas);
            }
        }
        m23044H(false);
        super.dispatchDraw(canvas);
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.f19544D;
    }

    public ArrayList<C4862l.a> getDefinedTransitions() {
        return null;
    }

    public C4852b getDesignTool() {
        if (this.f19559S == null) {
            this.f19559S = new C4852b(this);
        }
        return this.f19559S;
    }

    public int getEndState() {
        return this.f19545E;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f19551K;
    }

    public C4862l getScene() {
        return null;
    }

    public int getStartState() {
        return this.f19543C;
    }

    public float getTargetPosition() {
        return this.f19553M;
    }

    public Bundle getTransitionState() {
        if (this.f19576m0 == null) {
            this.f19576m0 = new b();
        }
        this.f19576m0.m23059c();
        return this.f19576m0.m23058b();
    }

    public long getTransitionTimeMs() {
        return (long) (this.f19549I * 1000.0f);
    }

    public float getVelocity() {
        return this.f19542B;
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: i */
    public void mo994i(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f19563W = getNanoTime();
        this.f19564a0 = 0.0f;
        this.f19561U = 0.0f;
        this.f19562V = 0.0f;
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: j */
    public void mo995j(@NonNull View view, int i10) {
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: k */
    public void mo996k(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
    }

    @Override // androidx.core.view.InterfaceC0415w
    /* JADX INFO: renamed from: m */
    public void mo998m(@NonNull View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f19560T || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f19560T = false;
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: n */
    public void mo999n(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: o */
    public boolean mo1000o(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f19580q0 = display.getRotation();
        }
        m23048L();
        b bVar = this.f19576m0;
        if (bVar != null) {
            if (this.f19581r0) {
                post(new a());
            } else {
                bVar.m23057a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f19575l0 = true;
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } finally {
            this.f19575l0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C4858h) {
            C4858h c4858h = (C4858h) view;
            if (this.f19569f0 == null) {
                this.f19569f0 = new CopyOnWriteArrayList<>();
            }
            this.f19569f0.add(c4858h);
            if (c4858h.m23036v()) {
                if (this.f19566c0 == null) {
                    this.f19566c0 = new ArrayList<>();
                }
                this.f19566c0.add(c4858h);
            }
            if (c4858h.m23035u()) {
                if (this.f19567d0 == null) {
                    this.f19567d0 = new ArrayList<>();
                }
                this.f19567d0.add(c4858h);
            }
            if (c4858h.m23034t()) {
                if (this.f19568e0 == null) {
                    this.f19568e0 = new ArrayList<>();
                }
                this.f19568e0.add(c4858h);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<C4858h> arrayList = this.f19566c0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<C4858h> arrayList2 = this.f19567d0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public void setDebugMode(int i10) {
        this.f19557Q = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f19581r0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f19546F = z10;
    }

    public void setInterpolatedProgress(float f10) {
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<C4858h> arrayList = this.f19567d0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f19567d0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<C4858h> arrayList = this.f19566c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f19566c0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f19576m0 == null) {
                this.f19576m0 = new b();
            }
            this.f19576m0.m23061e(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.f19551K == 1.0f && this.f19544D == this.f19545E) {
                setState(d.MOVING);
            }
            this.f19544D = this.f19543C;
            if (this.f19551K == 0.0f) {
                setState(d.FINISHED);
                return;
            }
            return;
        }
        if (f10 < 1.0f) {
            this.f19544D = -1;
            setState(d.MOVING);
            return;
        }
        if (this.f19551K == 0.0f && this.f19544D == this.f19543C) {
            setState(d.MOVING);
        }
        this.f19544D = this.f19545E;
        if (this.f19551K == 1.0f) {
            setState(d.FINISHED);
        }
    }

    public void setScene(C4862l c4862l) {
        m1702t();
        throw null;
    }

    public void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.f19544D = i10;
            return;
        }
        if (this.f19576m0 == null) {
            this.f19576m0 = new b();
        }
        this.f19576m0.m23062f(i10);
        this.f19576m0.m23060d(i10);
    }

    public void setState(d dVar) {
        d dVar2 = d.FINISHED;
        if (dVar == dVar2 && this.f19544D == -1) {
            return;
        }
        d dVar3 = this.f19582s0;
        this.f19582s0 = dVar;
        d dVar4 = d.MOVING;
        if (dVar3 == dVar4 && dVar == dVar4) {
            m23045I();
        }
        int iOrdinal = dVar3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && dVar == dVar2) {
                m23046J();
                return;
            }
            return;
        }
        if (dVar == dVar4) {
            m23045I();
        }
        if (dVar == dVar2) {
            m23046J();
        }
    }

    public void setTransition(int i10) {
    }

    public void setTransitionDuration(int i10) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(c cVar) {
        this.f19556P = cVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f19576m0 == null) {
            this.f19576m0 = new b();
        }
        this.f19576m0.m23063g(bundle);
        if (isAttachedToWindow()) {
            this.f19576m0.m23057a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C4851a.m23024a(context, this.f19543C) + "->" + C4851a.m23024a(context, this.f19545E) + " (pos:" + this.f19551K + " Dpos/Dt:" + this.f19542B;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* JADX INFO: renamed from: v */
    public void mo1704v(int i10) {
        this.f1637k = null;
    }

    public void setTransition(C4862l.a aVar) {
        throw null;
    }
}

package lc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import p435s2.C10875a;

/* JADX INFO: renamed from: lc.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7532a<V extends View> extends C7534c<V> {

    /* JADX INFO: renamed from: d */
    public Runnable f28755d;

    /* JADX INFO: renamed from: e */
    public OverScroller f28756e;

    /* JADX INFO: renamed from: f */
    public boolean f28757f;

    /* JADX INFO: renamed from: g */
    public int f28758g;

    /* JADX INFO: renamed from: h */
    public int f28759h;

    /* JADX INFO: renamed from: i */
    public int f28760i;

    /* JADX INFO: renamed from: j */
    public VelocityTracker f28761j;

    /* JADX INFO: renamed from: lc.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final CoordinatorLayout f28762a;

        /* JADX INFO: renamed from: b */
        public final V f28763b;

        public a(CoordinatorLayout coordinatorLayout, V v8) {
            this.f28762a = coordinatorLayout;
            this.f28763b = v8;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f28763b == null || (overScroller = AbstractC7532a.this.f28756e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC7532a.this.mo12307R(this.f28762a, this.f28763b);
                return;
            }
            AbstractC7532a abstractC7532a = AbstractC7532a.this;
            abstractC7532a.m31255T(this.f28762a, this.f28763b, abstractC7532a.f28756e.getCurrY());
            C0400o0.m2267e0(this.f28763b, this);
        }
    }

    public AbstractC7532a() {
        this.f28758g = -1;
        this.f28760i = -1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: H */
    public boolean mo1846H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f28761j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f28761j.computeCurrentVelocity(1000);
                m31253N(coordinatorLayout, v8, -mo12305P(v8), 0, this.f28761j.getYVelocity(this.f28758g));
                z10 = true;
            }
            this.f28757f = false;
            this.f28758g = -1;
            velocityTracker = this.f28761j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f28761j = null;
            }
            velocityTracker2 = this.f28761j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f28757f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f28758g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f28759h - y10;
            this.f28759h = y10;
            m31254S(coordinatorLayout, v8, i10, mo12304O(v8), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f28758g = motionEvent.getPointerId(i11);
                this.f28759h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f28761j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f28757f || z10;
        z10 = false;
        this.f28757f = false;
        this.f28758g = -1;
        velocityTracker = this.f28761j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f28761j = null;
        }
        velocityTracker2 = this.f28761j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f28757f) {
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean mo12303L(V v8) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final void m31252M() {
        if (this.f28761j == null) {
            this.f28761j = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m31253N(CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10, int i11, float f10) {
        Runnable runnable = this.f28755d;
        if (runnable != null) {
            v8.removeCallbacks(runnable);
            this.f28755d = null;
        }
        if (this.f28756e == null) {
            this.f28756e = new OverScroller(v8.getContext());
        }
        this.f28756e.fling(0, mo12338I(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f28756e.computeScrollOffset()) {
            mo12307R(coordinatorLayout, v8);
            return false;
        }
        a aVar = new a(coordinatorLayout, v8);
        this.f28755d = aVar;
        C0400o0.m2267e0(v8, aVar);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public int mo12304O(@NonNull V v8) {
        return -v8.getHeight();
    }

    /* JADX INFO: renamed from: P */
    public int mo12305P(@NonNull V v8) {
        return v8.getHeight();
    }

    /* JADX INFO: renamed from: Q */
    public int mo12306Q() {
        return mo12338I();
    }

    /* JADX INFO: renamed from: R */
    public void mo12307R(CoordinatorLayout coordinatorLayout, V v8) {
    }

    /* JADX INFO: renamed from: S */
    public final int m31254S(CoordinatorLayout coordinatorLayout, V v8, int i10, int i11, int i12) {
        return mo12308U(coordinatorLayout, v8, mo12306Q() - i10, i11, i12);
    }

    /* JADX INFO: renamed from: T */
    public int m31255T(CoordinatorLayout coordinatorLayout, V v8, int i10) {
        return mo12308U(coordinatorLayout, v8, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: U */
    public int mo12308U(CoordinatorLayout coordinatorLayout, V v8, int i10, int i11, int i12) {
        int iM42897c;
        int iMo12338I = mo12338I();
        if (i11 == 0 || iMo12338I < i11 || iMo12338I > i12 || iMo12338I == (iM42897c = C10875a.m42897c(i10, i11, i12))) {
            return 0;
        }
        mo12339K(iM42897c);
        return iMo12338I - iM42897c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: o */
    public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f28760i < 0) {
            this.f28760i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f28757f) {
            int i10 = this.f28758g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f28759h) > this.f28760i) {
                this.f28759h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f28758g = -1;
            int x5 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = mo12303L(v8) && coordinatorLayout.m1802B(v8, x5, y11);
            this.f28757f = z10;
            if (z10) {
                this.f28759h = y11;
                this.f28758g = motionEvent.getPointerId(0);
                m31252M();
                OverScroller overScroller = this.f28756e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f28756e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f28761j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public AbstractC7532a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28758g = -1;
        this.f28760i = -1;
    }
}

package p371q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p352p.InterfaceC9816f;

/* JADX INFO: renamed from: q.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC10187o0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f38305a;

    /* JADX INFO: renamed from: b */
    public final int f38306b;

    /* JADX INFO: renamed from: c */
    public final int f38307c;

    /* JADX INFO: renamed from: d */
    public final View f38308d;

    /* JADX INFO: renamed from: e */
    public Runnable f38309e;

    /* JADX INFO: renamed from: f */
    public Runnable f38310f;

    /* JADX INFO: renamed from: g */
    public boolean f38311g;

    /* JADX INFO: renamed from: h */
    public int f38312h;

    /* JADX INFO: renamed from: i */
    public final int[] f38313i = new int[2];

    /* JADX INFO: renamed from: q.o0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC10187o0.this.f38308d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: q.o0$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC10187o0.this.m40749e();
        }
    }

    public AbstractViewOnTouchListenerC10187o0(View view) {
        this.f38308d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f38305a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f38306b = tapTimeout;
        this.f38307c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m40747h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    /* JADX INFO: renamed from: a */
    public final void m40748a() {
        Runnable runnable = this.f38310f;
        if (runnable != null) {
            this.f38308d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f38309e;
        if (runnable2 != null) {
            this.f38308d.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC9816f mo809b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo810c();

    /* JADX INFO: renamed from: d */
    public boolean mo1040d() {
        InterfaceC9816f interfaceC9816fMo809b = mo809b();
        if (interfaceC9816fMo809b == null || !interfaceC9816fMo809b.mo841a()) {
            return true;
        }
        interfaceC9816fMo809b.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m40749e() {
        m40748a();
        View view = this.f38308d;
        if (view.isEnabled() && !view.isLongClickable() && mo810c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f38311g = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m40750f(MotionEvent motionEvent) {
        C10183m0 c10183m0;
        View view = this.f38308d;
        InterfaceC9816f interfaceC9816fMo809b = mo809b();
        if (interfaceC9816fMo809b != null && interfaceC9816fMo809b.mo841a() && (c10183m0 = (C10183m0) interfaceC9816fMo809b.mo846o()) != null && c10183m0.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m40752i(view, motionEventObtainNoHistory);
            m40753j(c10183m0, motionEventObtainNoHistory);
            boolean zMo40720e = c10183m0.mo40720e(motionEventObtainNoHistory, this.f38312h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo40720e && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: g */
    public final boolean m40751g(MotionEvent motionEvent) {
        View view = this.f38308d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f38312h = motionEvent.getPointerId(0);
            if (this.f38309e == null) {
                this.f38309e = new a();
            }
            view.postDelayed(this.f38309e, this.f38306b);
            if (this.f38310f == null) {
                this.f38310f = new b();
            }
            view.postDelayed(this.f38310f, this.f38307c);
        } else if (actionMasked == 1) {
            m40748a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f38312h);
            if (iFindPointerIndex >= 0 && !m40747h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f38305a)) {
                m40748a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m40748a();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m40752i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f38313i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m40753j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f38313i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f38311g;
        if (z11) {
            z10 = m40750f(motionEvent) || !mo1040d();
        } else {
            z10 = m40751g(motionEvent) && mo810c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f38308d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f38311g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f38311g = false;
        this.f38312h = -1;
        Runnable runnable = this.f38309e;
        if (runnable != null) {
            this.f38308d.removeCallbacks(runnable);
        }
    }
}

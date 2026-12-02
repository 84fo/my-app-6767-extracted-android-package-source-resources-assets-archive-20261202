package p309nh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import bh.C1309t0;
import com.google.mlkit.common.MlKitException;
import p163h4.C6093a;
import p163h4.C6095c;

/* JADX INFO: renamed from: nh.f */
/* JADX INFO: loaded from: classes2.dex */
public class C8721f {

    /* JADX INFO: renamed from: a */
    public View f33218a;

    /* JADX INFO: renamed from: b */
    public float f33219b;

    /* JADX INFO: renamed from: c */
    public float f33220c;

    /* JADX INFO: renamed from: d */
    public float f33221d;

    /* JADX INFO: renamed from: e */
    public float f33222e;

    /* JADX INFO: renamed from: f */
    public int f33223f;

    /* JADX INFO: renamed from: g */
    public int f33224g;

    /* JADX INFO: renamed from: h */
    public int f33225h;

    /* JADX INFO: renamed from: i */
    public int f33226i;

    /* JADX INFO: renamed from: j */
    public int f33227j;

    /* JADX INFO: renamed from: k */
    public int f33228k;

    /* JADX INFO: renamed from: l */
    public int f33229l;

    /* JADX INFO: renamed from: m */
    public int f33230m;

    /* JADX INFO: renamed from: n */
    public boolean f33231n = false;

    /* JADX INFO: renamed from: o */
    public ValueAnimator f33232o = null;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f33233p = null;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f33234q = null;

    /* JADX INFO: renamed from: r */
    public Rect f33235r = null;

    /* JADX INFO: renamed from: s */
    public final int f33236s = 60;

    /* JADX INFO: renamed from: t */
    public final int f33237t = 10;

    /* JADX INFO: renamed from: u */
    public final int f33238u = 12105912;

    /* JADX INFO: renamed from: v */
    public final int f33239v = 3500;

    /* JADX INFO: renamed from: w */
    public final int f33240w = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;

    /* JADX INFO: renamed from: x */
    public final float f33241x = 50.0f;

    /* JADX INFO: renamed from: nh.f$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C8721f.this.f33221d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C8721f.this.f33218a.invalidate();
        }
    }

    /* JADX INFO: renamed from: nh.f$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C8721f.this.f33225h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
    }

    /* JADX INFO: renamed from: nh.f$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C8721f.this.f33225h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C8721f.this.f33218a.invalidate();
        }
    }

    /* JADX INFO: renamed from: nh.f$d */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C8721f.this.f33231n = false;
            C8721f.this.m35742h();
        }
    }

    public C8721f(View view, AttributeSet attributeSet) {
        this.f33218a = null;
        if (view != null) {
            this.f33218a = view;
            if (attributeSet == null) {
                this.f33221d = 50.0f;
                this.f33222e = 50.0f;
                this.f33226i = 3500;
                this.f33227j = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
                this.f33223f = 60;
                this.f33224g = 10;
                this.f33228k = 12105912;
                this.f33230m = 12105912;
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C1309t0.f5528B0);
            float f10 = typedArrayObtainStyledAttributes.getFloat(C1309t0.f5542I0, 50.0f);
            this.f33221d = f10;
            this.f33222e = f10;
            this.f33226i = typedArrayObtainStyledAttributes.getInt(C1309t0.f5534E0, 3500);
            this.f33227j = typedArrayObtainStyledAttributes.getInt(C1309t0.f5536F0, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            this.f33223f = typedArrayObtainStyledAttributes.getInt(C1309t0.f5538G0, 60);
            this.f33224g = typedArrayObtainStyledAttributes.getInt(C1309t0.f5530C0, 10);
            this.f33228k = typedArrayObtainStyledAttributes.getColor(C1309t0.f5540H0, 12105912);
            this.f33230m = typedArrayObtainStyledAttributes.getColor(C1309t0.f5532D0, 12105912);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m35740f() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3 = this.f33232o;
        return valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator = this.f33233p) != null && valueAnimator.isRunning() && (valueAnimator2 = this.f33234q) != null && valueAnimator2.isRunning();
    }

    /* JADX INFO: renamed from: g */
    public final float m35741g(int i10, int i11) {
        int i12;
        int i13;
        Rect rect = this.f33235r;
        if (rect != null) {
            int i14 = rect.left;
            int i15 = i10 - i14;
            int i16 = rect.right;
            i12 = i15 > i16 - i10 ? i10 - i14 : i16 - i10;
            int i17 = rect.top;
            int i18 = i11 - i17;
            int i19 = rect.bottom;
            i13 = i18 > i19 - i11 ? i11 - i17 : i19 - i11;
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (i13 > i12) {
            i12 = i13;
        }
        return i12 + 300.0f;
    }

    /* JADX INFO: renamed from: h */
    public final void m35742h() {
        ValueAnimator valueAnimator = this.f33232o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f33232o.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.f33233p;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f33233p.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f33234q;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.f33234q.removeAllListeners();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m35743i(Canvas canvas) {
        if (this.f33231n) {
            Paint paint = new Paint(1);
            paint.setColor(this.f33229l);
            paint.setAlpha(this.f33225h);
            canvas.drawCircle(this.f33219b, this.f33220c, this.f33221d, paint);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m35744j() {
        if (m35740f()) {
            m35742h();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f33225h, 0);
        this.f33233p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new c());
        this.f33233p.addListener(new d());
        this.f33233p.setDuration(this.f33227j);
        this.f33233p.setInterpolator(new DecelerateInterpolator());
        this.f33233p.start();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m35745k(int i10, int i11) {
        int[] iArr = new int[2];
        this.f33218a.getLocationInWindow(iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        return i10 >= i12 && i10 <= i12 + this.f33218a.getWidth() && i11 >= i13 && i11 <= i13 + this.f33218a.getHeight();
    }

    /* JADX INFO: renamed from: l */
    public void m35746l(MotionEvent motionEvent) {
        if (this.f33235r == null) {
            Rect rect = new Rect();
            this.f33235r = rect;
            this.f33218a.getDrawingRect(rect);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33231n = true;
            this.f33219b = motionEvent.getX();
            this.f33220c = motionEvent.getY();
            m35747m();
            return;
        }
        if (action == 1) {
            m35744j();
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            m35744j();
        } else {
            if (m35745k((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                return;
            }
            m35744j();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m35747m() {
        if (m35740f()) {
            m35742h();
        }
        float f10 = this.f33222e;
        this.f33221d = f10;
        this.f33225h = this.f33223f;
        this.f33229l = this.f33228k;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, m35741g((int) this.f33219b, (int) this.f33220c));
        this.f33232o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new a());
        this.f33232o.setDuration(this.f33226i);
        this.f33232o.setInterpolator(new C6095c());
        this.f33232o.start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f33225h, this.f33224g);
        this.f33233p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new b());
        this.f33233p.setDuration(this.f33226i);
        this.f33233p.setInterpolator(new C6093a());
        this.f33233p.start();
    }
}

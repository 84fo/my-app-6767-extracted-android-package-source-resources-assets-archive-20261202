package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i */
/* JADX INFO: loaded from: classes.dex */
public class C0794i extends RecyclerView.AbstractC0769p implements RecyclerView.InterfaceC0774u {

    /* JADX INFO: renamed from: D */
    public static final int[] f3591D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E */
    public static final int[] f3592E = new int[0];

    /* JADX INFO: renamed from: A */
    public int f3593A;

    /* JADX INFO: renamed from: B */
    public final Runnable f3594B;

    /* JADX INFO: renamed from: C */
    public final RecyclerView.AbstractC0775v f3595C;

    /* JADX INFO: renamed from: a */
    public final int f3596a;

    /* JADX INFO: renamed from: b */
    public final int f3597b;

    /* JADX INFO: renamed from: c */
    public final StateListDrawable f3598c;

    /* JADX INFO: renamed from: d */
    public final Drawable f3599d;

    /* JADX INFO: renamed from: e */
    public final int f3600e;

    /* JADX INFO: renamed from: f */
    public final int f3601f;

    /* JADX INFO: renamed from: g */
    public final StateListDrawable f3602g;

    /* JADX INFO: renamed from: h */
    public final Drawable f3603h;

    /* JADX INFO: renamed from: i */
    public final int f3604i;

    /* JADX INFO: renamed from: j */
    public final int f3605j;

    /* JADX INFO: renamed from: k */
    public int f3606k;

    /* JADX INFO: renamed from: l */
    public int f3607l;

    /* JADX INFO: renamed from: m */
    public float f3608m;

    /* JADX INFO: renamed from: n */
    public int f3609n;

    /* JADX INFO: renamed from: o */
    public int f3610o;

    /* JADX INFO: renamed from: p */
    public float f3611p;

    /* JADX INFO: renamed from: s */
    public RecyclerView f3614s;

    /* JADX INFO: renamed from: z */
    public final ValueAnimator f3621z;

    /* JADX INFO: renamed from: q */
    public int f3612q = 0;

    /* JADX INFO: renamed from: r */
    public int f3613r = 0;

    /* JADX INFO: renamed from: t */
    public boolean f3615t = false;

    /* JADX INFO: renamed from: u */
    public boolean f3616u = false;

    /* JADX INFO: renamed from: v */
    public int f3617v = 0;

    /* JADX INFO: renamed from: w */
    public int f3618w = 0;

    /* JADX INFO: renamed from: x */
    public final int[] f3619x = new int[2];

    /* JADX INFO: renamed from: y */
    public final int[] f3620y = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0794i.this.m4702q(500);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$b */
    public class b extends RecyclerView.AbstractC0775v {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
        /* JADX INFO: renamed from: b */
        public void mo4403b(RecyclerView recyclerView, int i10, int i11) {
            C0794i.this.m4693B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$c */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f3624a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3624a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3624a) {
                this.f3624a = false;
                return;
            }
            if (((Float) C0794i.this.f3621z.getAnimatedValue()).floatValue() == 0.0f) {
                C0794i c0794i = C0794i.this;
                c0794i.f3593A = 0;
                c0794i.m4710y(0);
            } else {
                C0794i c0794i2 = C0794i.this;
                c0794i2.f3593A = 2;
                c0794i2.m4707v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C0794i.this.f3598c.setAlpha(iFloatValue);
            C0794i.this.f3599d.setAlpha(iFloatValue);
            C0794i.this.m4707v();
        }
    }

    public C0794i(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3621z = valueAnimatorOfFloat;
        this.f3593A = 0;
        this.f3594B = new a();
        this.f3595C = new b();
        this.f3598c = stateListDrawable;
        this.f3599d = drawable;
        this.f3602g = stateListDrawable2;
        this.f3603h = drawable2;
        this.f3600e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f3601f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f3604i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f3605j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f3596a = i11;
        this.f3597b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m4695j(recyclerView);
    }

    /* JADX INFO: renamed from: A */
    public void m4692A() {
        int i10 = this.f3593A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f3621z.cancel();
            }
        }
        this.f3593A = 1;
        ValueAnimator valueAnimator = this.f3621z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3621z.setDuration(500L);
        this.f3621z.setStartDelay(0L);
        this.f3621z.start();
    }

    /* JADX INFO: renamed from: B */
    public void m4693B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f3614s.computeVerticalScrollRange();
        int i12 = this.f3613r;
        this.f3615t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f3596a;
        int iComputeHorizontalScrollRange = this.f3614s.computeHorizontalScrollRange();
        int i13 = this.f3612q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f3596a;
        this.f3616u = z10;
        boolean z11 = this.f3615t;
        if (!z11 && !z10) {
            if (this.f3617v != 0) {
                m4710y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f3607l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f3606k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f3616u) {
            float f11 = i13;
            this.f3610o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f3609n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f3617v;
        if (i14 == 0 || i14 == 1) {
            m4710y(1);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m4694C(float f10) {
        int[] iArrM4701p = m4701p();
        float fMax = Math.max(iArrM4701p[0], Math.min(iArrM4701p[1], f10));
        if (Math.abs(this.f3607l - fMax) < 2.0f) {
            return;
        }
        int iM4709x = m4709x(this.f3608m, fMax, iArrM4701p, this.f3614s.computeVerticalScrollRange(), this.f3614s.computeVerticalScrollOffset(), this.f3613r);
        if (iM4709x != 0) {
            this.f3614s.scrollBy(0, iM4709x);
        }
        this.f3608m = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0774u
    /* JADX INFO: renamed from: a */
    public void mo4399a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f3617v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM4706u = m4706u(motionEvent.getX(), motionEvent.getY());
            boolean zM4705t = m4705t(motionEvent.getX(), motionEvent.getY());
            if (zM4706u || zM4705t) {
                if (zM4705t) {
                    this.f3618w = 1;
                    this.f3611p = (int) motionEvent.getX();
                } else if (zM4706u) {
                    this.f3618w = 2;
                    this.f3608m = (int) motionEvent.getY();
                }
                m4710y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f3617v == 2) {
            this.f3608m = 0.0f;
            this.f3611p = 0.0f;
            m4710y(1);
            this.f3618w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f3617v == 2) {
            m4692A();
            if (this.f3618w == 1) {
                m4703r(motionEvent.getX());
            }
            if (this.f3618w == 2) {
                m4694C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0774u
    /* JADX INFO: renamed from: b */
    public boolean mo4400b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i10 = this.f3617v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zM4706u = m4706u(motionEvent.getX(), motionEvent.getY());
        boolean zM4705t = m4705t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM4706u && !zM4705t)) {
            return false;
        }
        if (zM4705t) {
            this.f3618w = 1;
            this.f3611p = (int) motionEvent.getX();
        } else if (zM4706u) {
            this.f3618w = 2;
            this.f3608m = (int) motionEvent.getY();
        }
        m4710y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0774u
    /* JADX INFO: renamed from: c */
    public void mo4401c(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
    /* JADX INFO: renamed from: i */
    public void mo4284i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0) {
        if (this.f3612q != this.f3614s.getWidth() || this.f3613r != this.f3614s.getHeight()) {
            this.f3612q = this.f3614s.getWidth();
            this.f3613r = this.f3614s.getHeight();
            m4710y(0);
        } else if (this.f3593A != 0) {
            if (this.f3615t) {
                m4699n(canvas);
            }
            if (this.f3616u) {
                m4698m(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m4695j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3614s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m4697l();
        }
        this.f3614s = recyclerView;
        if (recyclerView != null) {
            m4711z();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4696k() {
        this.f3614s.removeCallbacks(this.f3594B);
    }

    /* JADX INFO: renamed from: l */
    public final void m4697l() {
        this.f3614s.m4059i1(this);
        this.f3614s.m4062j1(this);
        this.f3614s.m4065k1(this.f3595C);
        m4696k();
    }

    /* JADX INFO: renamed from: m */
    public final void m4698m(Canvas canvas) {
        int i10 = this.f3613r;
        int i11 = this.f3604i;
        int i12 = i10 - i11;
        int i13 = this.f3610o;
        int i14 = this.f3609n;
        int i15 = i13 - (i14 / 2);
        this.f3602g.setBounds(0, 0, i14, i11);
        this.f3603h.setBounds(0, 0, this.f3612q, this.f3605j);
        canvas.translate(0.0f, i12);
        this.f3603h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f3602g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    /* JADX INFO: renamed from: n */
    public final void m4699n(Canvas canvas) {
        int i10 = this.f3612q;
        int i11 = this.f3600e;
        int i12 = i10 - i11;
        int i13 = this.f3607l;
        int i14 = this.f3606k;
        int i15 = i13 - (i14 / 2);
        this.f3598c.setBounds(0, 0, i11, i14);
        this.f3599d.setBounds(0, 0, this.f3601f, this.f3613r);
        if (!m4704s()) {
            canvas.translate(i12, 0.0f);
            this.f3599d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f3598c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f3599d.draw(canvas);
        canvas.translate(this.f3600e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f3598c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f3600e, -i15);
    }

    /* JADX INFO: renamed from: o */
    public final int[] m4700o() {
        int[] iArr = this.f3620y;
        int i10 = this.f3597b;
        iArr[0] = i10;
        iArr[1] = this.f3612q - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    public final int[] m4701p() {
        int[] iArr = this.f3619x;
        int i10 = this.f3597b;
        iArr[0] = i10;
        iArr[1] = this.f3613r - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: q */
    public void m4702q(int i10) {
        int i11 = this.f3593A;
        if (i11 == 1) {
            this.f3621z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f3593A = 3;
        ValueAnimator valueAnimator = this.f3621z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3621z.setDuration(i10);
        this.f3621z.start();
    }

    /* JADX INFO: renamed from: r */
    public final void m4703r(float f10) {
        int[] iArrM4700o = m4700o();
        float fMax = Math.max(iArrM4700o[0], Math.min(iArrM4700o[1], f10));
        if (Math.abs(this.f3610o - fMax) < 2.0f) {
            return;
        }
        int iM4709x = m4709x(this.f3611p, fMax, iArrM4700o, this.f3614s.computeHorizontalScrollRange(), this.f3614s.computeHorizontalScrollOffset(), this.f3612q);
        if (iM4709x != 0) {
            this.f3614s.scrollBy(iM4709x, 0);
        }
        this.f3611p = fMax;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4704s() {
        return this.f3614s.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m4705t(float f10, float f11) {
        if (f11 < this.f3613r - this.f3604i) {
            return false;
        }
        int i10 = this.f3610o;
        int i11 = this.f3609n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: u */
    public boolean m4706u(float f10, float f11) {
        if (m4704s()) {
            if (f10 > this.f3600e) {
                return false;
            }
        } else if (f10 < this.f3612q - this.f3600e) {
            return false;
        }
        int i10 = this.f3607l;
        int i11 = this.f3606k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: v */
    public void m4707v() {
        this.f3614s.invalidate();
    }

    /* JADX INFO: renamed from: w */
    public final void m4708w(int i10) {
        m4696k();
        this.f3614s.postDelayed(this.f3594B, i10);
    }

    /* JADX INFO: renamed from: x */
    public final int m4709x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    /* JADX INFO: renamed from: y */
    public void m4710y(int i10) {
        if (i10 == 2 && this.f3617v != 2) {
            this.f3598c.setState(f3591D);
            m4696k();
        }
        if (i10 == 0) {
            m4707v();
        } else {
            m4692A();
        }
        if (this.f3617v == 2 && i10 != 2) {
            this.f3598c.setState(f3592E);
            m4708w(1200);
        } else if (i10 == 1) {
            m4708w(1500);
        }
        this.f3617v = i10;
    }

    /* JADX INFO: renamed from: z */
    public final void m4711z() {
        this.f3614s.m4060j(this);
        this.f3614s.m4069m(this);
        this.f3614s.m4072n(this.f3595C);
    }
}

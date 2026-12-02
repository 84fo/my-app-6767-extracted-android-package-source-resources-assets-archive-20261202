package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.C0400o0;
import bd.C1203r;
import cd.C1532a;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p074dd.C3707h;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6841j;
import p217jc.C6842k;
import p245kc.C7098a;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a */
    public final int f10764a;

    /* JADX INFO: renamed from: b */
    public final TimeInterpolator f10765b;

    /* JADX INFO: renamed from: c */
    public final ValueAnimator f10766c;

    /* JADX INFO: renamed from: d */
    public boolean f10767d;

    /* JADX INFO: renamed from: e */
    public float f10768e;

    /* JADX INFO: renamed from: f */
    public float f10769f;

    /* JADX INFO: renamed from: g */
    public boolean f10770g;

    /* JADX INFO: renamed from: h */
    public final int f10771h;

    /* JADX INFO: renamed from: i */
    public boolean f10772i;

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC2736b> f10773j;

    /* JADX INFO: renamed from: k */
    public final int f10774k;

    /* JADX INFO: renamed from: l */
    public final float f10775l;

    /* JADX INFO: renamed from: m */
    public final Paint f10776m;

    /* JADX INFO: renamed from: n */
    public final RectF f10777n;

    /* JADX INFO: renamed from: o */
    public final int f10778o;

    /* JADX INFO: renamed from: p */
    public float f10779p;

    /* JADX INFO: renamed from: q */
    public boolean f10780q;

    /* JADX INFO: renamed from: r */
    public double f10781r;

    /* JADX INFO: renamed from: s */
    public int f10782s;

    /* JADX INFO: renamed from: t */
    public int f10783t;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$a */
    public class C2735a extends AnimatorListenerAdapter {
        public C2735a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$b */
    public interface InterfaceC2736b {
        /* JADX INFO: renamed from: a */
        void mo13643a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26276B);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13644a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m13658o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* JADX INFO: renamed from: b */
    public void m13645b(InterfaceC2736b interfaceC2736b) {
        this.f10773j.add(interfaceC2736b);
    }

    /* JADX INFO: renamed from: c */
    public final void m13646c(float f10, float f11) {
        this.f10783t = C1532a.m8249a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) m13651h(2)) + C1203r.m6597d(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    public final void m13647d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM13651h = m13651h(this.f10783t);
        float f10 = width;
        float f11 = iM13651h;
        float fCos = (((float) Math.cos(this.f10781r)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f10781r))) + f12;
        this.f10776m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f10774k, this.f10776m);
        double dSin = Math.sin(this.f10781r);
        double dCos = Math.cos(this.f10781r);
        double d10 = iM13651h - this.f10774k;
        this.f10776m.setStrokeWidth(this.f10778o);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f10776m);
        canvas.drawCircle(f10, f12, this.f10775l, this.f10776m);
    }

    /* JADX INFO: renamed from: e */
    public RectF m13648e() {
        return this.f10777n;
    }

    /* JADX INFO: renamed from: f */
    public final int m13649f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    /* JADX INFO: renamed from: g */
    public float m13650g() {
        return this.f10779p;
    }

    /* JADX INFO: renamed from: h */
    public final int m13651h(int i10) {
        return i10 == 2 ? Math.round(this.f10782s * 0.66f) : this.f10782s;
    }

    /* JADX INFO: renamed from: i */
    public int m13652i() {
        return this.f10774k;
    }

    /* JADX INFO: renamed from: j */
    public final Pair<Float, Float> m13653j(float f10) {
        float fM13650g = m13650g();
        if (Math.abs(fM13650g - f10) > 180.0f) {
            if (fM13650g > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fM13650g < 180.0f && f10 > 180.0f) {
                fM13650g += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fM13650g), Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13654k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fM13649f = m13649f(f10, f11);
        boolean z13 = false;
        boolean z14 = m13650g() != fM13649f;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f10767d) {
            z13 = true;
        }
        m13657n(fM13649f, z13);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m13655l(int i10) {
        this.f10782s = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: m */
    public void m13656m(float f10) {
        m13657n(f10, false);
    }

    /* JADX INFO: renamed from: n */
    public void m13657n(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f10766c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            m13658o(f10, false);
            return;
        }
        Pair<Float, Float> pairM13653j = m13653j(f10);
        this.f10766c.setFloatValues(((Float) pairM13653j.first).floatValue(), ((Float) pairM13653j.second).floatValue());
        this.f10766c.setDuration(this.f10764a);
        this.f10766c.setInterpolator(this.f10765b);
        this.f10766c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.m13644a(this.f10795a, valueAnimator2);
            }
        });
        this.f10766c.addListener(new C2735a());
        this.f10766c.start();
    }

    /* JADX INFO: renamed from: o */
    public final void m13658o(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f10779p = f11;
        this.f10781r = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM13651h = m13651h(this.f10783t);
        float fCos = width + (((float) Math.cos(this.f10781r)) * fM13651h);
        float fSin = height + (fM13651h * ((float) Math.sin(this.f10781r)));
        RectF rectF = this.f10777n;
        int i10 = this.f10774k;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator<InterfaceC2736b> it = this.f10773j.iterator();
        while (it.hasNext()) {
            it.next().mo13643a(f11, z10);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m13647d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f10766c.isRunning()) {
            return;
        }
        m13656m(m13650g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f10768e = x5;
            this.f10769f = y10;
            this.f10770g = true;
            this.f10780q = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x5 - this.f10768e);
            int i11 = (int) (y10 - this.f10769f);
            this.f10770g = (i10 * i10) + (i11 * i11) > this.f10771h;
            z11 = this.f10780q;
            boolean z13 = actionMasked == 1;
            if (this.f10772i) {
                m13646c(x5, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f10780q |= m13654k(x5, y10, z11, z10, z12);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m13659p(boolean z10) {
        if (this.f10772i && !z10) {
            this.f10783t = 1;
        }
        this.f10772i = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10766c = new ValueAnimator();
        this.f10773j = new ArrayList();
        Paint paint = new Paint();
        this.f10776m = paint;
        this.f10777n = new RectF();
        this.f10783t = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26889l1, i10, C6841j.f26523C);
        this.f10764a = C3707h.m19257f(context, C6833b.f26280F, MlKitException.CODE_SCANNER_UNAVAILABLE);
        this.f10765b = C3707h.m19258g(context, C6833b.f26290P, C7098a.f27838b);
        this.f10782s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26907n1, 0);
        this.f10774k = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26916o1, 0);
        Resources resources = getResources();
        this.f10778o = resources.getDimensionPixelSize(C6835d.f26407x);
        this.f10775l = resources.getDimensionPixelSize(C6835d.f26405v);
        int color = typedArrayObtainStyledAttributes.getColor(C6842k.f26898m1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m13656m(0.0f);
        this.f10771h = ViewConfiguration.get(context).getScaledTouchSlop();
        C0400o0.m2303w0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}

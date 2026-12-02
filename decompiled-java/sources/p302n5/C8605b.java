package p302n5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p163h4.C6094b;
import p549x2.C12778g;

/* JADX INFO: renamed from: n5.b */
/* JADX INFO: loaded from: classes.dex */
public class C8605b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g */
    public static final Interpolator f32901g = new LinearInterpolator();

    /* JADX INFO: renamed from: h */
    public static final Interpolator f32902h = new C6094b();

    /* JADX INFO: renamed from: i */
    public static final int[] f32903i = {-16777216};

    /* JADX INFO: renamed from: a */
    public final c f32904a;

    /* JADX INFO: renamed from: b */
    public float f32905b;

    /* JADX INFO: renamed from: c */
    public Resources f32906c;

    /* JADX INFO: renamed from: d */
    public Animator f32907d;

    /* JADX INFO: renamed from: e */
    public float f32908e;

    /* JADX INFO: renamed from: f */
    public boolean f32909f;

    /* JADX INFO: renamed from: n5.b$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f32910a;

        public a(c cVar) {
            this.f32910a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C8605b.this.m35457n(fFloatValue, this.f32910a);
            C8605b.this.m35445b(fFloatValue, this.f32910a, false);
            C8605b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: n5.b$b */
    public class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f32912a;

        public b(c cVar) {
            this.f32912a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C8605b.this.m35445b(1.0f, this.f32912a, true);
            this.f32912a.m35458A();
            this.f32912a.m35470l();
            C8605b c8605b = C8605b.this;
            if (!c8605b.f32909f) {
                c8605b.f32908e += 1.0f;
                return;
            }
            c8605b.f32909f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f32912a.m35482x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C8605b.this.f32908e = 0.0f;
        }
    }

    /* JADX INFO: renamed from: n5.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final RectF f32914a = new RectF();

        /* JADX INFO: renamed from: b */
        public final Paint f32915b;

        /* JADX INFO: renamed from: c */
        public final Paint f32916c;

        /* JADX INFO: renamed from: d */
        public final Paint f32917d;

        /* JADX INFO: renamed from: e */
        public float f32918e;

        /* JADX INFO: renamed from: f */
        public float f32919f;

        /* JADX INFO: renamed from: g */
        public float f32920g;

        /* JADX INFO: renamed from: h */
        public float f32921h;

        /* JADX INFO: renamed from: i */
        public int[] f32922i;

        /* JADX INFO: renamed from: j */
        public int f32923j;

        /* JADX INFO: renamed from: k */
        public float f32924k;

        /* JADX INFO: renamed from: l */
        public float f32925l;

        /* JADX INFO: renamed from: m */
        public float f32926m;

        /* JADX INFO: renamed from: n */
        public boolean f32927n;

        /* JADX INFO: renamed from: o */
        public Path f32928o;

        /* JADX INFO: renamed from: p */
        public float f32929p;

        /* JADX INFO: renamed from: q */
        public float f32930q;

        /* JADX INFO: renamed from: r */
        public int f32931r;

        /* JADX INFO: renamed from: s */
        public int f32932s;

        /* JADX INFO: renamed from: t */
        public int f32933t;

        /* JADX INFO: renamed from: u */
        public int f32934u;

        public c() {
            Paint paint = new Paint();
            this.f32915b = paint;
            Paint paint2 = new Paint();
            this.f32916c = paint2;
            Paint paint3 = new Paint();
            this.f32917d = paint3;
            this.f32918e = 0.0f;
            this.f32919f = 0.0f;
            this.f32920g = 0.0f;
            this.f32921h = 5.0f;
            this.f32929p = 1.0f;
            this.f32933t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* JADX INFO: renamed from: A */
        public void m35458A() {
            this.f32924k = this.f32918e;
            this.f32925l = this.f32919f;
            this.f32926m = this.f32920g;
        }

        /* JADX INFO: renamed from: a */
        public void m35459a(Canvas canvas, Rect rect) {
            RectF rectF = this.f32914a;
            float f10 = this.f32930q;
            float fMin = (this.f32921h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f32931r * this.f32929p) / 2.0f, this.f32921h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f32918e;
            float f12 = this.f32920g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f32919f + f12) * 360.0f) - f13;
            this.f32915b.setColor(this.f32934u);
            this.f32915b.setAlpha(this.f32933t);
            float f15 = this.f32921h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f32917d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f32915b);
            m35460b(canvas, f13, f14, rectF);
        }

        /* JADX INFO: renamed from: b */
        public void m35460b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f32927n) {
                Path path = this.f32928o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f32928o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f32931r * this.f32929p) / 2.0f;
                this.f32928o.moveTo(0.0f, 0.0f);
                this.f32928o.lineTo(this.f32931r * this.f32929p, 0.0f);
                Path path3 = this.f32928o;
                float f13 = this.f32931r;
                float f14 = this.f32929p;
                path3.lineTo((f13 * f14) / 2.0f, this.f32932s * f14);
                this.f32928o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f32921h / 2.0f));
                this.f32928o.close();
                this.f32916c.setColor(this.f32934u);
                this.f32916c.setAlpha(this.f32933t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f32928o, this.f32916c);
                canvas.restore();
            }
        }

        /* JADX INFO: renamed from: c */
        public int m35461c() {
            return this.f32933t;
        }

        /* JADX INFO: renamed from: d */
        public float m35462d() {
            return this.f32919f;
        }

        /* JADX INFO: renamed from: e */
        public int m35463e() {
            return this.f32922i[m35464f()];
        }

        /* JADX INFO: renamed from: f */
        public int m35464f() {
            return (this.f32923j + 1) % this.f32922i.length;
        }

        /* JADX INFO: renamed from: g */
        public float m35465g() {
            return this.f32918e;
        }

        /* JADX INFO: renamed from: h */
        public int m35466h() {
            return this.f32922i[this.f32923j];
        }

        /* JADX INFO: renamed from: i */
        public float m35467i() {
            return this.f32925l;
        }

        /* JADX INFO: renamed from: j */
        public float m35468j() {
            return this.f32926m;
        }

        /* JADX INFO: renamed from: k */
        public float m35469k() {
            return this.f32924k;
        }

        /* JADX INFO: renamed from: l */
        public void m35470l() {
            m35478t(m35464f());
        }

        /* JADX INFO: renamed from: m */
        public void m35471m() {
            this.f32924k = 0.0f;
            this.f32925l = 0.0f;
            this.f32926m = 0.0f;
            m35483y(0.0f);
            m35480v(0.0f);
            m35481w(0.0f);
        }

        /* JADX INFO: renamed from: n */
        public void m35472n(int i10) {
            this.f32933t = i10;
        }

        /* JADX INFO: renamed from: o */
        public void m35473o(float f10, float f11) {
            this.f32931r = (int) f10;
            this.f32932s = (int) f11;
        }

        /* JADX INFO: renamed from: p */
        public void m35474p(float f10) {
            if (f10 != this.f32929p) {
                this.f32929p = f10;
            }
        }

        /* JADX INFO: renamed from: q */
        public void m35475q(float f10) {
            this.f32930q = f10;
        }

        /* JADX INFO: renamed from: r */
        public void m35476r(int i10) {
            this.f32934u = i10;
        }

        /* JADX INFO: renamed from: s */
        public void m35477s(ColorFilter colorFilter) {
            this.f32915b.setColorFilter(colorFilter);
        }

        /* JADX INFO: renamed from: t */
        public void m35478t(int i10) {
            this.f32923j = i10;
            this.f32934u = this.f32922i[i10];
        }

        /* JADX INFO: renamed from: u */
        public void m35479u(int[] iArr) {
            this.f32922i = iArr;
            m35478t(0);
        }

        /* JADX INFO: renamed from: v */
        public void m35480v(float f10) {
            this.f32919f = f10;
        }

        /* JADX INFO: renamed from: w */
        public void m35481w(float f10) {
            this.f32920g = f10;
        }

        /* JADX INFO: renamed from: x */
        public void m35482x(boolean z10) {
            if (this.f32927n != z10) {
                this.f32927n = z10;
            }
        }

        /* JADX INFO: renamed from: y */
        public void m35483y(float f10) {
            this.f32918e = f10;
        }

        /* JADX INFO: renamed from: z */
        public void m35484z(float f10) {
            this.f32921h = f10;
            this.f32915b.setStrokeWidth(f10);
        }
    }

    public C8605b(Context context) {
        this.f32906c = ((Context) C12778g.m48587g(context)).getResources();
        c cVar = new c();
        this.f32904a = cVar;
        cVar.m35479u(f32903i);
        m35454k(2.5f);
        m35456m();
    }

    /* JADX INFO: renamed from: a */
    public final void m35444a(float f10, c cVar) {
        m35457n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.m35468j() / 0.8f) + 1.0d);
        cVar.m35483y(cVar.m35469k() + (((cVar.m35467i() - 0.01f) - cVar.m35469k()) * f10));
        cVar.m35480v(cVar.m35467i());
        cVar.m35481w(cVar.m35468j() + ((fFloor - cVar.m35468j()) * f10));
    }

    /* JADX INFO: renamed from: b */
    public void m35445b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f32909f) {
            m35444a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fM35468j = cVar.m35468j();
            if (f10 < 0.5f) {
                interpolation = cVar.m35469k();
                interpolation2 = (f32902h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fM35469k = cVar.m35469k() + 0.79f;
                interpolation = fM35469k - (((1.0f - f32902h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fM35469k;
            }
            float f11 = fM35468j + (0.20999998f * f10);
            float f12 = (f10 + this.f32908e) * 216.0f;
            cVar.m35483y(interpolation);
            cVar.m35480v(interpolation2);
            cVar.m35481w(f11);
            m35451h(f12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m35446c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    /* JADX INFO: renamed from: d */
    public void m35447d(boolean z10) {
        this.f32904a.m35482x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f32905b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f32904a.m35459a(canvas, bounds);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m35448e(float f10) {
        this.f32904a.m35474p(f10);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public void m35449f(int... iArr) {
        this.f32904a.m35479u(iArr);
        this.f32904a.m35478t(0);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public void m35450g(float f10) {
        this.f32904a.m35481w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f32904a.m35461c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public final void m35451h(float f10) {
        this.f32905b = f10;
    }

    /* JADX INFO: renamed from: i */
    public final void m35452i(float f10, float f11, float f12, float f13) {
        c cVar = this.f32904a;
        float f14 = this.f32906c.getDisplayMetrics().density;
        cVar.m35484z(f11 * f14);
        cVar.m35475q(f10 * f14);
        cVar.m35478t(0);
        cVar.m35473o(f12 * f14, f13 * f14);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f32907d.isRunning();
    }

    /* JADX INFO: renamed from: j */
    public void m35453j(float f10, float f11) {
        this.f32904a.m35483y(f10);
        this.f32904a.m35480v(f11);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: k */
    public void m35454k(float f10) {
        this.f32904a.m35484z(f10);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    public void m35455l(int i10) {
        if (i10 == 0) {
            m35452i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m35452i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* JADX INFO: renamed from: m */
    public final void m35456m() {
        c cVar = this.f32904a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f32901g);
        valueAnimatorOfFloat.addListener(new b(cVar));
        this.f32907d = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: n */
    public void m35457n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.m35476r(m35446c((f10 - 0.75f) / 0.25f, cVar.m35466h(), cVar.m35463e()));
        } else {
            cVar.m35476r(cVar.m35466h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f32904a.m35472n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f32904a.m35477s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f32907d.cancel();
        this.f32904a.m35458A();
        if (this.f32904a.m35462d() != this.f32904a.m35465g()) {
            this.f32909f = true;
            this.f32907d.setDuration(666L);
            this.f32907d.start();
        } else {
            this.f32904a.m35478t(0);
            this.f32904a.m35471m();
            this.f32907d.setDuration(1332L);
            this.f32907d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f32907d.cancel();
        m35451h(0.0f);
        this.f32904a.m35482x(false);
        this.f32904a.m35478t(0);
        this.f32904a.m35471m();
        invalidateSelf();
    }
}

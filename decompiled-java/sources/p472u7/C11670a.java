package p472u7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p151g7.C5732i;

/* JADX INFO: renamed from: u7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11670a<T> {

    /* JADX INFO: renamed from: a */
    public final C5732i f42775a;

    /* JADX INFO: renamed from: b */
    public final T f42776b;

    /* JADX INFO: renamed from: c */
    public T f42777c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f42778d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f42779e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f42780f;

    /* JADX INFO: renamed from: g */
    public final float f42781g;

    /* JADX INFO: renamed from: h */
    public Float f42782h;

    /* JADX INFO: renamed from: i */
    public float f42783i;

    /* JADX INFO: renamed from: j */
    public float f42784j;

    /* JADX INFO: renamed from: k */
    public int f42785k;

    /* JADX INFO: renamed from: l */
    public int f42786l;

    /* JADX INFO: renamed from: m */
    public float f42787m;

    /* JADX INFO: renamed from: n */
    public float f42788n;

    /* JADX INFO: renamed from: o */
    public PointF f42789o;

    /* JADX INFO: renamed from: p */
    public PointF f42790p;

    public C11670a(C5732i c5732i, T t8, T t10, Interpolator interpolator, float f10, Float f11) {
        this.f42783i = -3987645.8f;
        this.f42784j = -3987645.8f;
        this.f42785k = 784923401;
        this.f42786l = 784923401;
        this.f42787m = Float.MIN_VALUE;
        this.f42788n = Float.MIN_VALUE;
        this.f42789o = null;
        this.f42790p = null;
        this.f42775a = c5732i;
        this.f42776b = t8;
        this.f42777c = t10;
        this.f42778d = interpolator;
        this.f42779e = null;
        this.f42780f = null;
        this.f42781g = f10;
        this.f42782h = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45231a(float f10) {
        return f10 >= m45236f() && f10 < m45233c();
    }

    /* JADX INFO: renamed from: b */
    public C11670a<T> m45232b(T t8, T t10) {
        return new C11670a<>(t8, t10);
    }

    /* JADX INFO: renamed from: c */
    public float m45233c() {
        if (this.f42775a == null) {
            return 1.0f;
        }
        if (this.f42788n == Float.MIN_VALUE) {
            if (this.f42782h == null) {
                this.f42788n = 1.0f;
            } else {
                float fM45236f = m45236f();
                this.f42788n = (float) (((double) fM45236f) + (((double) (this.f42782h.floatValue() - this.f42781g)) / ((double) this.f42775a.m25859e())));
            }
        }
        return this.f42788n;
    }

    /* JADX INFO: renamed from: d */
    public float m45234d() {
        if (this.f42784j == -3987645.8f) {
            this.f42784j = ((Float) this.f42777c).floatValue();
        }
        return this.f42784j;
    }

    /* JADX INFO: renamed from: e */
    public int m45235e() {
        if (this.f42786l == 784923401) {
            this.f42786l = ((Integer) this.f42777c).intValue();
        }
        return this.f42786l;
    }

    /* JADX INFO: renamed from: f */
    public float m45236f() {
        C5732i c5732i = this.f42775a;
        if (c5732i == null) {
            return 0.0f;
        }
        if (this.f42787m == Float.MIN_VALUE) {
            this.f42787m = (this.f42781g - c5732i.m25870p()) / this.f42775a.m25859e();
        }
        return this.f42787m;
    }

    /* JADX INFO: renamed from: g */
    public float m45237g() {
        if (this.f42783i == -3987645.8f) {
            this.f42783i = ((Float) this.f42776b).floatValue();
        }
        return this.f42783i;
    }

    /* JADX INFO: renamed from: h */
    public int m45238h() {
        if (this.f42785k == 784923401) {
            this.f42785k = ((Integer) this.f42776b).intValue();
        }
        return this.f42785k;
    }

    /* JADX INFO: renamed from: i */
    public boolean m45239i() {
        return this.f42778d == null && this.f42779e == null && this.f42780f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f42776b + ", endValue=" + this.f42777c + ", startFrame=" + this.f42781g + ", endFrame=" + this.f42782h + ", interpolator=" + this.f42778d + '}';
    }

    public C11670a(C5732i c5732i, T t8, T t10, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f42783i = -3987645.8f;
        this.f42784j = -3987645.8f;
        this.f42785k = 784923401;
        this.f42786l = 784923401;
        this.f42787m = Float.MIN_VALUE;
        this.f42788n = Float.MIN_VALUE;
        this.f42789o = null;
        this.f42790p = null;
        this.f42775a = c5732i;
        this.f42776b = t8;
        this.f42777c = t10;
        this.f42778d = null;
        this.f42779e = interpolator;
        this.f42780f = interpolator2;
        this.f42781g = f10;
        this.f42782h = f11;
    }

    public C11670a(C5732i c5732i, T t8, T t10, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f42783i = -3987645.8f;
        this.f42784j = -3987645.8f;
        this.f42785k = 784923401;
        this.f42786l = 784923401;
        this.f42787m = Float.MIN_VALUE;
        this.f42788n = Float.MIN_VALUE;
        this.f42789o = null;
        this.f42790p = null;
        this.f42775a = c5732i;
        this.f42776b = t8;
        this.f42777c = t10;
        this.f42778d = interpolator;
        this.f42779e = interpolator2;
        this.f42780f = interpolator3;
        this.f42781g = f10;
        this.f42782h = f11;
    }

    public C11670a(T t8) {
        this.f42783i = -3987645.8f;
        this.f42784j = -3987645.8f;
        this.f42785k = 784923401;
        this.f42786l = 784923401;
        this.f42787m = Float.MIN_VALUE;
        this.f42788n = Float.MIN_VALUE;
        this.f42789o = null;
        this.f42790p = null;
        this.f42775a = null;
        this.f42776b = t8;
        this.f42777c = t8;
        this.f42778d = null;
        this.f42779e = null;
        this.f42780f = null;
        this.f42781g = Float.MIN_VALUE;
        this.f42782h = Float.valueOf(Float.MAX_VALUE);
    }

    public C11670a(T t8, T t10) {
        this.f42783i = -3987645.8f;
        this.f42784j = -3987645.8f;
        this.f42785k = 784923401;
        this.f42786l = 784923401;
        this.f42787m = Float.MIN_VALUE;
        this.f42788n = Float.MIN_VALUE;
        this.f42789o = null;
        this.f42790p = null;
        this.f42775a = null;
        this.f42776b = t8;
        this.f42777c = t10;
        this.f42778d = null;
        this.f42779e = null;
        this.f42780f = null;
        this.f42781g = Float.MIN_VALUE;
        this.f42782h = Float.valueOf(Float.MAX_VALUE);
    }
}

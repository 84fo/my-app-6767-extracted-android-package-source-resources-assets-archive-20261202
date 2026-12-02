package p144g0;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: renamed from: g0.v1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5571v1 {

    /* JADX INFO: renamed from: a */
    public Rational f21769a;

    public AbstractC5571v1() {
        this(null);
    }

    /* JADX INFO: renamed from: d */
    public static float m25363d() {
        return 0.15f;
    }

    /* JADX INFO: renamed from: a */
    public abstract PointF mo25229a(float f10, float f11);

    /* JADX INFO: renamed from: b */
    public final C5567u1 m25364b(float f10, float f11) {
        return m25365c(f10, f11, m25363d());
    }

    /* JADX INFO: renamed from: c */
    public final C5567u1 m25365c(float f10, float f11, float f12) {
        PointF pointFMo25229a = mo25229a(f10, f11);
        return new C5567u1(pointFMo25229a.x, pointFMo25229a.y, f12, this.f21769a);
    }

    /* JADX INFO: renamed from: e */
    public void m25366e(Rational rational) {
        this.f21769a = rational;
    }

    public AbstractC5571v1(Rational rational) {
        this.f21769a = rational;
    }
}

package p354p1;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import androidx.camera.view.C0309b;
import p144g0.AbstractC5571v1;
import p353p0.C9844z;

/* JADX INFO: renamed from: p1.x */
/* JADX INFO: loaded from: classes.dex */
public class C9884x extends AbstractC5571v1 {

    /* JADX INFO: renamed from: e */
    public static final PointF f37159e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b */
    public final C0309b f37160b;

    /* JADX INFO: renamed from: c */
    public Rect f37161c = null;

    /* JADX INFO: renamed from: d */
    public Matrix f37162d;

    public C9884x(C0309b c0309b) {
        this.f37160b = c0309b;
    }

    @Override // p144g0.AbstractC5571v1
    /* JADX INFO: renamed from: a */
    public PointF mo25229a(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            try {
                Matrix matrix = this.f37162d;
                if (matrix == null) {
                    return f37159e;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m39451f(Size size, int i10) {
        Rect rect;
        C9844z.m39373b();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f37161c) != null) {
                    this.f37162d = this.f37160b.m1624c(size, i10, rect);
                    return;
                }
                this.f37162d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m39452g(Rect rect) {
        m25366e(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f37161c = rect;
        }
    }
}

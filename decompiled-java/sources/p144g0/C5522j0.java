package p144g0;

import android.graphics.PointF;
import android.view.Display;

/* JADX INFO: renamed from: g0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5522j0 extends AbstractC5571v1 {

    /* JADX INFO: renamed from: b */
    public final float f21656b;

    /* JADX INFO: renamed from: c */
    public final float f21657c;

    /* JADX INFO: renamed from: d */
    public final Display f21658d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5561t f21659e;

    public C5522j0(Display display, InterfaceC5561t interfaceC5561t, float f10, float f11) {
        this.f21656b = f10;
        this.f21657c = f11;
        this.f21658d = display;
        this.f21659e = interfaceC5561t;
    }

    @Override // p144g0.AbstractC5571v1
    /* JADX INFO: renamed from: a */
    public PointF mo25229a(float f10, float f11) {
        float f12 = this.f21656b;
        float f13 = this.f21657c;
        boolean z10 = this.f21659e.mo25311i() == 0;
        int iM25230f = m25230f(z10);
        if (iM25230f != 90 && iM25230f != 270) {
            f11 = f10;
            f10 = f11;
            f13 = f12;
            f12 = f13;
        }
        if (iM25230f == 90) {
            f10 = f12 - f10;
        } else if (iM25230f == 180) {
            f11 = f13 - f11;
            f10 = f12 - f10;
        } else if (iM25230f == 270) {
            f11 = f13 - f11;
        }
        if (z10) {
            f11 = f13 - f11;
        }
        return new PointF(f11 / f13, f10 / f12);
    }

    /* JADX INFO: renamed from: f */
    public final int m25230f(boolean z10) {
        try {
            int iMo6203w = this.f21659e.mo6203w(this.f21658d.getRotation());
            return z10 ? (360 - iMo6203w) % 360 : iMo6203w;
        } catch (Exception unused) {
            return 0;
        }
    }
}

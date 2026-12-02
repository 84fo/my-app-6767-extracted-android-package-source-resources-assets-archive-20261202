package p212j7;

import android.graphics.Path;
import android.graphics.PointF;
import p151g7.C5732i;
import p454t7.C11204m;
import p472u7.C11670a;

/* JADX INFO: renamed from: j7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6743i extends C11670a<PointF> {

    /* JADX INFO: renamed from: q */
    public Path f26065q;

    /* JADX INFO: renamed from: r */
    public final C11670a<PointF> f26066r;

    public C6743i(C5732i c5732i, C11670a<PointF> c11670a) {
        super(c5732i, c11670a.f42776b, c11670a.f42777c, c11670a.f42778d, c11670a.f42779e, c11670a.f42780f, c11670a.f42781g, c11670a.f42782h);
        this.f26066r = c11670a;
        m28644j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public void m28644j() {
        T t8;
        T t10;
        T t11 = this.f42777c;
        boolean z10 = (t11 == 0 || (t10 = this.f42776b) == 0 || !((PointF) t10).equals(((PointF) t11).x, ((PointF) t11).y)) ? false : true;
        T t12 = this.f42776b;
        if (t12 == 0 || (t8 = this.f42777c) == 0 || z10) {
            return;
        }
        C11670a<PointF> c11670a = this.f26066r;
        this.f26065q = C11204m.m44118d((PointF) t12, (PointF) t8, c11670a.f42789o, c11670a.f42790p);
    }

    /* JADX INFO: renamed from: k */
    public Path m28645k() {
        return this.f26065q;
    }
}

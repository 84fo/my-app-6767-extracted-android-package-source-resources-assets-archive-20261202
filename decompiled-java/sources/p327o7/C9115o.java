package p327o7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p289m7.C7890a;
import p454t7.C11196e;
import p454t7.C11201j;

/* JADX INFO: renamed from: o7.o */
/* JADX INFO: loaded from: classes3.dex */
public class C9115o {

    /* JADX INFO: renamed from: a */
    public final List<C7890a> f34773a;

    /* JADX INFO: renamed from: b */
    public PointF f34774b;

    /* JADX INFO: renamed from: c */
    public boolean f34775c;

    public C9115o(PointF pointF, boolean z10, List<C7890a> list) {
        this.f34774b = pointF;
        this.f34775c = z10;
        this.f34773a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List<C7890a> m37353a() {
        return this.f34773a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m37354b() {
        return this.f34774b;
    }

    /* JADX INFO: renamed from: c */
    public void m37355c(C9115o c9115o, C9115o c9115o2, float f10) {
        if (this.f34774b == null) {
            this.f34774b = new PointF();
        }
        this.f34775c = c9115o.m37356d() || c9115o2.m37356d();
        if (c9115o.m37353a().size() != c9115o2.m37353a().size()) {
            C11196e.m44056c("Curves must have the same number of control points. Shape 1: " + c9115o.m37353a().size() + "\tShape 2: " + c9115o2.m37353a().size());
        }
        int iMin = Math.min(c9115o.m37353a().size(), c9115o2.m37353a().size());
        if (this.f34773a.size() < iMin) {
            for (int size = this.f34773a.size(); size < iMin; size++) {
                this.f34773a.add(new C7890a());
            }
        } else if (this.f34773a.size() > iMin) {
            for (int size2 = this.f34773a.size() - 1; size2 >= iMin; size2--) {
                List<C7890a> list = this.f34773a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM37354b = c9115o.m37354b();
        PointF pointFM37354b2 = c9115o2.m37354b();
        m37358f(C11201j.m44094i(pointFM37354b.x, pointFM37354b2.x, f10), C11201j.m44094i(pointFM37354b.y, pointFM37354b2.y, f10));
        for (int size3 = this.f34773a.size() - 1; size3 >= 0; size3--) {
            C7890a c7890a = c9115o.m37353a().get(size3);
            C7890a c7890a2 = c9115o2.m37353a().get(size3);
            PointF pointFM32372a = c7890a.m32372a();
            PointF pointFM32373b = c7890a.m32373b();
            PointF pointFM32374c = c7890a.m32374c();
            PointF pointFM32372a2 = c7890a2.m32372a();
            PointF pointFM32373b2 = c7890a2.m32373b();
            PointF pointFM32374c2 = c7890a2.m32374c();
            this.f34773a.get(size3).m32375d(C11201j.m44094i(pointFM32372a.x, pointFM32372a2.x, f10), C11201j.m44094i(pointFM32372a.y, pointFM32372a2.y, f10));
            this.f34773a.get(size3).m32376e(C11201j.m44094i(pointFM32373b.x, pointFM32373b2.x, f10), C11201j.m44094i(pointFM32373b.y, pointFM32373b2.y, f10));
            this.f34773a.get(size3).m32377f(C11201j.m44094i(pointFM32374c.x, pointFM32374c2.x, f10), C11201j.m44094i(pointFM32374c.y, pointFM32374c2.y, f10));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m37356d() {
        return this.f34775c;
    }

    /* JADX INFO: renamed from: e */
    public void m37357e(boolean z10) {
        this.f34775c = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m37358f(float f10, float f11) {
        if (this.f34774b == null) {
            this.f34774b = new PointF();
        }
        this.f34774b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f34773a.size() + "closed=" + this.f34775c + '}';
    }

    public C9115o() {
        this.f34773a = new ArrayList();
    }
}

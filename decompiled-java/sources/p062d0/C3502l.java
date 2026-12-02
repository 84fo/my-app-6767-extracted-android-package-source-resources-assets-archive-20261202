package p062d0;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import p144g0.C5567u1;
import p297n0.C8503k3;

/* JADX INFO: renamed from: d0.l */
/* JADX INFO: loaded from: classes.dex */
public class C3502l {

    /* JADX INFO: renamed from: a */
    public final C8503k3 f15146a;

    public C3502l(C8503k3 c8503k3) {
        this.f15146a = c8503k3;
    }

    /* JADX INFO: renamed from: a */
    public PointF m18579a(C5567u1 c5567u1, int i10) {
        return (i10 == 1 && this.f15146a.m34947a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - c5567u1.m25352c(), c5567u1.m25353d()) : new PointF(c5567u1.m25352c(), c5567u1.m25353d());
    }
}

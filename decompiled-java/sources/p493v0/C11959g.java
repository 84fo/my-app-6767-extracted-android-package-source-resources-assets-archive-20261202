package p493v0;

import android.media.MediaCodec;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p021b1.C1090g;
import p144g0.C5488a2;
import p297n0.AbstractC8551u1;
import p297n0.C8523o3;
import p465u0.C11572b;

/* JADX INFO: renamed from: v0.g */
/* JADX INFO: loaded from: classes.dex */
public class C11959g {

    /* JADX INFO: renamed from: a */
    public final boolean f43882a;

    public C11959g() {
        this.f43882a = C11572b.m44967b(SurfaceOrderQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m46362a(C11959g c11959g, C8523o3.f fVar, C8523o3.f fVar2) {
        c11959g.getClass();
        return c11959g.m46363b(fVar.mo35062f()) - c11959g.m46363b(fVar2.mo35062f());
    }

    /* JADX INFO: renamed from: b */
    public final int m46363b(AbstractC8551u1 abstractC8551u1) {
        if (abstractC8551u1.m35147g() == MediaCodec.class) {
            return 2;
        }
        return (abstractC8551u1.m35147g() == C5488a2.class || abstractC8551u1.m35147g() == C1090g.class) ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public void m46364c(List<C8523o3.f> list) {
        if (this.f43882a) {
            Collections.sort(list, new Comparator() { // from class: v0.f
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C11959g.m46362a(this.f43881a, (C8523o3.f) obj, (C8523o3.f) obj2);
                }
            });
        }
    }
}

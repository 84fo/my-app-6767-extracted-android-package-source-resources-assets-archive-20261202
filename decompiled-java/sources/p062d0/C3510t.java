package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import java.util.ArrayList;
import java.util.List;
import p036c0.C1434e;
import p297n0.SurfaceConfig;

/* JADX INFO: renamed from: d0.t */
/* JADX INFO: loaded from: classes.dex */
public class C3510t {

    /* JADX INFO: renamed from: a */
    public final ExtraCroppingQuirk f15161a;

    public C3510t() {
        this((ExtraCroppingQuirk) C1434e.m7711b(ExtraCroppingQuirk.class));
    }

    /* JADX INFO: renamed from: a */
    public List<Size> m18598a(SurfaceConfig.d dVar, List<Size> list) {
        Size sizeM1321g;
        ExtraCroppingQuirk extraCroppingQuirk = this.f15161a;
        if (extraCroppingQuirk == null || (sizeM1321g = extraCroppingQuirk.m1321g(dVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeM1321g);
        for (Size size : list) {
            if (!size.equals(sizeM1321g)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public C3510t(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f15161a = extraCroppingQuirk;
    }
}

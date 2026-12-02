package p062d0;

import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import java.util.ArrayList;
import java.util.List;
import p036c0.C1434e;
import p297n0.C8558v3;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: loaded from: classes.dex */
public class C3496f {

    /* JADX INFO: renamed from: a */
    public final ExtraSupportedSurfaceCombinationsQuirk f15140a = (ExtraSupportedSurfaceCombinationsQuirk) C1434e.m7711b(ExtraSupportedSurfaceCombinationsQuirk.class);

    /* JADX INFO: renamed from: a */
    public List<C8558v3> m18567a(String str) {
        ExtraSupportedSurfaceCombinationsQuirk extraSupportedSurfaceCombinationsQuirk = this.f15140a;
        return extraSupportedSurfaceCombinationsQuirk == null ? new ArrayList() : extraSupportedSurfaceCombinationsQuirk.m1332i(str);
    }
}

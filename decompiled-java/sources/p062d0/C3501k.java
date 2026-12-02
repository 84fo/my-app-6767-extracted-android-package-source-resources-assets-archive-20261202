package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import p036c0.C1434e;
import p297n0.SurfaceConfig;

/* JADX INFO: renamed from: d0.k */
/* JADX INFO: loaded from: classes.dex */
public class C3501k {

    /* JADX INFO: renamed from: a */
    public final ExtraCroppingQuirk f15145a;

    public C3501k() {
        this((ExtraCroppingQuirk) C1434e.m7711b(ExtraCroppingQuirk.class));
    }

    /* JADX INFO: renamed from: a */
    public Size m18578a(Size size) {
        Size sizeM1321g;
        ExtraCroppingQuirk extraCroppingQuirk = this.f15145a;
        return (extraCroppingQuirk == null || (sizeM1321g = extraCroppingQuirk.m1321g(SurfaceConfig.d.PRIV)) == null || sizeM1321g.getWidth() * sizeM1321g.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeM1321g;
    }

    public C3501k(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f15145a = extraCroppingQuirk;
    }
}

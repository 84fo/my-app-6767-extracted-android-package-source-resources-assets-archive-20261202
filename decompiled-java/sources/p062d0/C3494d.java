package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import p036c0.C1434e;

/* JADX INFO: renamed from: d0.d */
/* JADX INFO: loaded from: classes.dex */
public class C3494d {

    /* JADX INFO: renamed from: a */
    public final SmallDisplaySizeQuirk f15138a = (SmallDisplaySizeQuirk) C1434e.m7711b(SmallDisplaySizeQuirk.class);

    /* JADX INFO: renamed from: a */
    public Size m18565a() {
        SmallDisplaySizeQuirk smallDisplaySizeQuirk = this.f15138a;
        if (smallDisplaySizeQuirk != null) {
            return smallDisplaySizeQuirk.m1392g();
        }
        return null;
    }
}

package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import java.util.ArrayList;
import java.util.List;
import p036c0.C1434e;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: loaded from: classes.dex */
public class C3495e {

    /* JADX INFO: renamed from: a */
    public final String f15139a;

    public C3495e(String str) {
        this.f15139a = str;
    }

    /* JADX INFO: renamed from: a */
    public List<Size> m18566a(int i10) {
        ExcludedSupportedSizesQuirk excludedSupportedSizesQuirk = (ExcludedSupportedSizesQuirk) C1434e.m7711b(ExcludedSupportedSizesQuirk.class);
        return excludedSupportedSizesQuirk == null ? new ArrayList() : excludedSupportedSizesQuirk.m1310g(this.f15139a, i10);
    }
}

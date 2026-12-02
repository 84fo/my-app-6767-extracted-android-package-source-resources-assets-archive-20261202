package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p036c0.C1434e;
import p144g0.C5555r1;

/* JADX INFO: renamed from: d0.m */
/* JADX INFO: loaded from: classes.dex */
public class C3503m {

    /* JADX INFO: renamed from: a */
    public final String f15147a;

    /* JADX INFO: renamed from: b */
    public final ExtraSupportedOutputSizeQuirk f15148b = (ExtraSupportedOutputSizeQuirk) C1434e.m7711b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c */
    public final C3495e f15149c;

    public C3503m(String str) {
        this.f15147a = str;
        this.f15149c = new C3495e(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m18580a(List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f15148b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrM1324g = extraSupportedOutputSizeQuirk.m1324g(i10);
        if (sizeArrM1324g.length > 0) {
            list.addAll(Arrays.asList(sizeArrM1324g));
        }
    }

    /* JADX INFO: renamed from: b */
    public Size[] m18581b(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        m18580a(arrayList, i10);
        m18582c(arrayList, i10);
        if (arrayList.isEmpty()) {
            C5555r1.m25300l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    /* JADX INFO: renamed from: c */
    public final void m18582c(List<Size> list, int i10) {
        List<Size> listM18566a = this.f15149c.m18566a(i10);
        if (listM18566a.isEmpty()) {
            return;
        }
        list.removeAll(listM18566a);
    }
}

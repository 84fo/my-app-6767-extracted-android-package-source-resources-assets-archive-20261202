package p128fb;

import java.util.Comparator;

/* JADX INFO: renamed from: fb.e3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5027e3 implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC5075m3 abstractC5075m3 = (AbstractC5075m3) obj;
        AbstractC5075m3 abstractC5075m4 = (AbstractC5075m3) obj2;
        C5021d3 c5021d3 = new C5021d3(abstractC5075m3);
        C5021d3 c5021d4 = new C5021d3(abstractC5075m4);
        while (c5021d3.hasNext() && c5021d4.hasNext()) {
            int iCompareTo = Integer.valueOf(c5021d3.zza() & 255).compareTo(Integer.valueOf(c5021d4.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC5075m3.mo23919d()).compareTo(Integer.valueOf(abstractC5075m4.mo23919d()));
    }
}

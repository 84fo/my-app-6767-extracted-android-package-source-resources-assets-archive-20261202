package p021b1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p144g0.C5526k0;
import p297n0.InterfaceC8492i4;

/* JADX INFO: renamed from: b1.a */
/* JADX INFO: loaded from: classes.dex */
public class C1084a {
    /* JADX INFO: renamed from: a */
    public static C5526k0 m6046a(List<C5526k0> list) {
        if (list.isEmpty()) {
            return null;
        }
        C5526k0 c5526k0 = list.get(0);
        Integer numValueOf = Integer.valueOf(c5526k0.m25245b());
        Integer numValueOf2 = Integer.valueOf(c5526k0.m25244a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            C5526k0 c5526k1 = list.get(i10);
            numValueOf = m6048c(numValueOf, Integer.valueOf(c5526k1.m25245b()));
            numValueOf2 = m6047b(numValueOf2, Integer.valueOf(c5526k1.m25244a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new C5526k0(numValueOf.intValue(), numValueOf2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public static Integer m6047b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Integer m6048c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: d */
    public static C5526k0 m6049d(Set<InterfaceC8492i4<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC8492i4<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m34857M());
        }
        return m6046a(arrayList);
    }
}

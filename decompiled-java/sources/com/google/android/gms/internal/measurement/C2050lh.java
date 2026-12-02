package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.lh */
/* JADX INFO: loaded from: classes.dex */
public final class C2050lh {

    /* JADX INFO: renamed from: a */
    public final TreeMap f8572a = new TreeMap();

    /* JADX INFO: renamed from: b */
    public final TreeMap f8573b = new TreeMap();

    /* JADX INFO: renamed from: c */
    public static final int m10987c(C2272y4 c2272y4, C2105p c2105p, InterfaceC2123q interfaceC2123q) {
        InterfaceC2123q interfaceC2123qMo10119h = c2105p.mo10119h(c2272y4, Collections.singletonList(interfaceC2123q));
        if (interfaceC2123qMo10119h instanceof C1994j) {
            return C2291z5.m11503g(interfaceC2123qMo10119h.zzd().doubleValue());
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m10988a(String str, int i10, C2105p c2105p, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f8573b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f8572a;
        }
        if (treeMap.containsKey(Integer.valueOf(i10))) {
            i10 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i10), c2105p);
    }

    /* JADX INFO: renamed from: b */
    public final void m10989b(C2272y4 c2272y4, C1862c c1862c) {
        C1892da c1892da = new C1892da(c1862c);
        TreeMap treeMap = this.f8572a;
        for (Integer num : treeMap.keySet()) {
            C1843b c1843bClone = c1862c.m10084c().clone();
            int iM10987c = m10987c(c2272y4, (C2105p) treeMap.get(num), c1892da);
            if (iM10987c == 2 || iM10987c == -1) {
                c1862c.m10085d(c1843bClone);
            }
        }
        TreeMap treeMap2 = this.f8573b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            m10987c(c2272y4, (C2105p) treeMap2.get((Integer) it.next()), c1892da);
        }
    }
}

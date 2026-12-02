package p020b0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144g0.C5526k0;

/* JADX INFO: renamed from: b0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1071c {

    /* JADX INFO: renamed from: a */
    public static final Map<Long, C5526k0> f4466a;

    /* JADX INFO: renamed from: b */
    public static final Map<C5526k0, List<Long>> f4467b;

    static {
        HashMap map = new HashMap();
        f4466a = map;
        HashMap map2 = new HashMap();
        f4467b = map2;
        C5526k0 c5526k0 = C5526k0.f21669d;
        map.put(1L, c5526k0);
        map2.put(c5526k0, Collections.singletonList(1L));
        map.put(2L, C5526k0.f21671f);
        map2.put((C5526k0) map.get(2L), Collections.singletonList(2L));
        C5526k0 c5526k1 = C5526k0.f21672g;
        map.put(4L, c5526k1);
        map2.put(c5526k1, Collections.singletonList(4L));
        C5526k0 c5526k2 = C5526k0.f21673h;
        map.put(8L, c5526k2);
        map2.put(c5526k2, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f4466a.put(it.next(), C5526k0.f21674i);
        }
        f4467b.put(C5526k0.f21674i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f4466a.put(it2.next(), C5526k0.f21675j);
        }
        f4467b.put(C5526k0.f21675j, listAsList2);
    }

    /* JADX INFO: renamed from: a */
    public static Long m5991a(C5526k0 c5526k0, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f4467b.get(c5526k0);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C5526k0 m5992b(long j10) {
        return f4466a.get(Long.valueOf(j10));
    }
}

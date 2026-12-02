package p020b0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p549x2.C12778g;

/* JADX INFO: renamed from: b0.f */
/* JADX INFO: loaded from: classes.dex */
public class C1074f implements C1073e.a {

    /* JADX INFO: renamed from: a */
    public final DynamicRangeProfiles f4469a;

    public C1074f(Object obj) {
        this.f4469a = (DynamicRangeProfiles) obj;
    }

    /* JADX INFO: renamed from: e */
    public static Set<C5526k0> m6002e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            C5526k0 c5526k0M6003f = m6003f(it.next().longValue());
            if (c5526k0M6003f != null) {
                hashSet.add(c5526k0M6003f);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: f */
    public static C5526k0 m6003f(long j10) {
        C5526k0 c5526k0M5992b = C1071c.m5992b(j10);
        if (c5526k0M5992b == null) {
            C5555r1.m25300l("DynamicRangesCompatApi33Impl", "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
        }
        return c5526k0M5992b;
    }

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: a */
    public DynamicRangeProfiles mo5999a() {
        return this.f4469a;
    }

    /* JADX INFO: renamed from: b */
    public final Long m6004b(C5526k0 c5526k0) {
        return C1071c.m5991a(c5526k0, this.f4469a);
    }

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: c */
    public Set<C5526k0> mo6000c() {
        return m6002e(this.f4469a.getSupportedProfiles());
    }

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: d */
    public Set<C5526k0> mo6001d(C5526k0 c5526k0) {
        Long lM6004b = m6004b(c5526k0);
        C12778g.m48582b(lM6004b != null, "DynamicRange is not supported: " + c5526k0);
        return m6002e(this.f4469a.getProfileCaptureRequestConstraints(lM6004b.longValue()));
    }
}

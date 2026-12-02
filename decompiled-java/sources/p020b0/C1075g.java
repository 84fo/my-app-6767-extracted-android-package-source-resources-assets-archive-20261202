package p020b0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import p144g0.C5526k0;
import p549x2.C12778g;

/* JADX INFO: renamed from: b0.g */
/* JADX INFO: loaded from: classes.dex */
public class C1075g implements C1073e.a {

    /* JADX INFO: renamed from: a */
    public static final C1073e f4470a = new C1073e(new C1075g());

    /* JADX INFO: renamed from: b */
    public static final Set<C5526k0> f4471b = Collections.singleton(C5526k0.f21669d);

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: a */
    public DynamicRangeProfiles mo5999a() {
        return null;
    }

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: c */
    public Set<C5526k0> mo6000c() {
        return f4471b;
    }

    @Override // p020b0.C1073e.a
    /* JADX INFO: renamed from: d */
    public Set<C5526k0> mo6001d(C5526k0 c5526k0) {
        C12778g.m48582b(C5526k0.f21669d.equals(c5526k0), "DynamicRange is not supported: " + c5526k0);
        return f4471b;
    }
}

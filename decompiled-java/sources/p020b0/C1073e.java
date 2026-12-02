package p020b0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
import p001a0.C0008c0;
import p144g0.C5526k0;
import p549x2.C12778g;
import p577y.C12990f;

/* JADX INFO: renamed from: b0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1073e {

    /* JADX INFO: renamed from: a */
    public final a f4468a;

    /* JADX INFO: renamed from: b0.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        DynamicRangeProfiles mo5999a();

        /* JADX INFO: renamed from: c */
        Set<C5526k0> mo6000c();

        /* JADX INFO: renamed from: d */
        Set<C5526k0> mo6001d(C5526k0 c5526k0);
    }

    public C1073e(a aVar) {
        this.f4468a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C1073e m5994a(C0008c0 c0008c0) {
        C1073e c1073eM5995e = Build.VERSION.SDK_INT >= 33 ? m5995e(C12990f.m49593a(c0008c0.m9a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return c1073eM5995e == null ? C1075g.f4470a : c1073eM5995e;
    }

    /* JADX INFO: renamed from: e */
    public static C1073e m5995e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        C12778g.m48590j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new C1073e(new C1074f(dynamicRangeProfiles));
    }

    /* JADX INFO: renamed from: b */
    public Set<C5526k0> m5996b(C5526k0 c5526k0) {
        return this.f4468a.mo6001d(c5526k0);
    }

    /* JADX INFO: renamed from: c */
    public Set<C5526k0> m5997c() {
        return this.f4468a.mo6000c();
    }

    /* JADX INFO: renamed from: d */
    public DynamicRangeProfiles m5998d() {
        C12778g.m48590j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f4468a.mo5999a();
    }
}

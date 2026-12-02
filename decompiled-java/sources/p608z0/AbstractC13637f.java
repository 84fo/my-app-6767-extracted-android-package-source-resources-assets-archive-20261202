package p608z0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;
import p353p0.C9819a0;
import p547x0.C12743n0;

/* JADX INFO: renamed from: z0.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13637f {
    /* JADX INFO: renamed from: h */
    public static AbstractC13637f m51908h(int i10, int i11, Rect rect, Size size, int i12, boolean z10) {
        return m51909i(i10, i11, rect, size, i12, z10, false);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC13637f m51909i(int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        return new C13633b(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC13637f m51910j(C12743n0 c12743n0) {
        return m51908h(c12743n0.m48474t(), c12743n0.m48470p(), c12743n0.m48468n(), C9819a0.m39243f(c12743n0.m48468n(), c12743n0.m48471q()), c12743n0.m48471q(), c12743n0.m48477w());
    }

    /* JADX INFO: renamed from: a */
    public abstract Rect mo51860a();

    /* JADX INFO: renamed from: b */
    public abstract int mo51861b();

    /* JADX INFO: renamed from: c */
    public abstract int mo51862c();

    /* JADX INFO: renamed from: d */
    public abstract Size mo51863d();

    /* JADX INFO: renamed from: e */
    public abstract int mo51864e();

    /* JADX INFO: renamed from: f */
    public abstract UUID mo51865f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo51866g();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo51867k();
}

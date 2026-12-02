package p020b0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import p549x2.C12778g;

/* JADX INFO: renamed from: b0.m */
/* JADX INFO: loaded from: classes.dex */
public class C1081m extends C1080l {
    public C1081m(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    /* JADX INFO: renamed from: k */
    public static C1081m m6028k(OutputConfiguration outputConfiguration) {
        return new C1081m(outputConfiguration);
    }

    @Override // p020b0.C1082n, p020b0.C1077i.a
    /* JADX INFO: renamed from: a */
    public void mo6018a(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) mo6025h()).setStreamUseCase(j10);
    }

    @Override // p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo6019b(Surface surface) {
        super.mo6019b(surface);
    }

    @Override // p020b0.C1080l, p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: c */
    public void mo6020c(long j10) {
        ((OutputConfiguration) mo6025h()).setDynamicRangeProfile(j10);
    }

    @Override // p020b0.C1080l, p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo6021d(String str) {
        super.mo6021d(str);
    }

    @Override // p020b0.C1080l, p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ String mo6022e() {
        return super.mo6022e();
    }

    @Override // p020b0.C1082n
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ void mo6023f() {
        super.mo6023f();
    }

    @Override // p020b0.C1082n, p020b0.C1077i.a
    /* JADX INFO: renamed from: g */
    public void mo6024g(int i10) {
        ((OutputConfiguration) mo6025h()).setMirrorMode(i10);
    }

    @Override // p020b0.C1078j, p020b0.C1077i.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // p020b0.C1080l, p020b0.C1079k, p020b0.C1078j, p020b0.C1077i.a
    /* JADX INFO: renamed from: h */
    public Object mo6025h() {
        C12778g.m48581a(this.f4480a instanceof OutputConfiguration);
        return this.f4480a;
    }

    @Override // p020b0.C1082n
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public C1081m(Object obj) {
        super(obj);
    }
}

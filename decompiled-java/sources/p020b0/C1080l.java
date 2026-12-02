package p020b0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p549x2.C12778g;

/* JADX INFO: renamed from: b0.l */
/* JADX INFO: loaded from: classes.dex */
public class C1080l extends C1079k {

    /* JADX INFO: renamed from: b0.l$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final OutputConfiguration f4478a;

        /* JADX INFO: renamed from: b */
        public long f4479b = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f4478a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f4478a, aVar.f4478a) && this.f4479b == aVar.f4479b;
        }

        public int hashCode() {
            int iHashCode = this.f4478a.hashCode() ^ 31;
            return Long.hashCode(this.f4479b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    public C1080l(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: renamed from: j */
    public static C1080l m6027j(OutputConfiguration outputConfiguration) {
        return new C1080l(new a(outputConfiguration));
    }

    @Override // p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: c */
    public void mo6020c(long j10) {
        ((a) this.f4480a).f4479b = j10;
    }

    @Override // p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: d */
    public void mo6021d(String str) {
        ((OutputConfiguration) mo6025h()).setPhysicalCameraId(str);
    }

    @Override // p020b0.C1079k, p020b0.C1077i.a
    /* JADX INFO: renamed from: e */
    public String mo6022e() {
        return null;
    }

    @Override // p020b0.C1079k, p020b0.C1078j, p020b0.C1077i.a
    /* JADX INFO: renamed from: h */
    public Object mo6025h() {
        C12778g.m48581a(this.f4480a instanceof a);
        return ((a) this.f4480a).f4478a;
    }

    public C1080l(Object obj) {
        super(obj);
    }
}

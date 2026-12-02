package p020b0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p549x2.C12778g;

/* JADX INFO: renamed from: b0.k */
/* JADX INFO: loaded from: classes.dex */
public class C1079k extends C1078j {

    /* JADX INFO: renamed from: b0.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final OutputConfiguration f4475a;

        /* JADX INFO: renamed from: b */
        public String f4476b;

        /* JADX INFO: renamed from: c */
        public long f4477c = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f4475a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f4475a, aVar.f4475a) && this.f4477c == aVar.f4477c && Objects.equals(this.f4476b, aVar.f4476b);
        }

        public int hashCode() {
            int iHashCode = this.f4475a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.f4476b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return Long.hashCode(this.f4477c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public C1079k(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: renamed from: i */
    public static C1079k m6026i(OutputConfiguration outputConfiguration) {
        return new C1079k(new a(outputConfiguration));
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: b */
    public void mo6019b(Surface surface) {
        ((OutputConfiguration) mo6025h()).addSurface(surface);
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: c */
    public void mo6020c(long j10) {
        ((a) this.f4480a).f4477c = j10;
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: d */
    public void mo6021d(String str) {
        ((a) this.f4480a).f4476b = str;
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: e */
    public String mo6022e() {
        return ((a) this.f4480a).f4476b;
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: f */
    public void mo6023f() {
        ((OutputConfiguration) mo6025h()).enableSurfaceSharing();
    }

    @Override // p020b0.C1078j, p020b0.C1077i.a
    /* JADX INFO: renamed from: h */
    public Object mo6025h() {
        C12778g.m48581a(this.f4480a instanceof a);
        return ((a) this.f4480a).f4475a;
    }

    public C1079k(Object obj) {
        super(obj);
    }
}

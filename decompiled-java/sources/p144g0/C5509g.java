package p144g0;

import android.graphics.Matrix;
import p297n0.C8578z3;

/* JADX INFO: renamed from: g0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5509g extends AbstractC5543o1 {

    /* JADX INFO: renamed from: a */
    public final C8578z3 f21603a;

    /* JADX INFO: renamed from: b */
    public final long f21604b;

    /* JADX INFO: renamed from: c */
    public final int f21605c;

    /* JADX INFO: renamed from: d */
    public final Matrix f21606d;

    /* JADX INFO: renamed from: e */
    public final int f21607e;

    public C5509g(C8578z3 c8578z3, long j10, int i10, Matrix matrix, int i11) {
        if (c8578z3 == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f21603a = c8578z3;
        this.f21604b = j10;
        this.f21605c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f21606d = matrix;
        this.f21607e = i11;
    }

    @Override // p144g0.AbstractC5543o1, p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: b */
    public int mo25168b() {
        return this.f21607e;
    }

    @Override // p144g0.AbstractC5543o1, p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: c */
    public C8578z3 mo25169c() {
        return this.f21603a;
    }

    @Override // p144g0.AbstractC5543o1, p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: d */
    public int mo25170d() {
        return this.f21605c;
    }

    @Override // p144g0.AbstractC5543o1, p144g0.InterfaceC5519i1
    /* JADX INFO: renamed from: e */
    public Matrix mo25171e() {
        return this.f21606d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5543o1) {
            AbstractC5543o1 abstractC5543o1 = (AbstractC5543o1) obj;
            if (this.f21603a.equals(abstractC5543o1.mo25169c()) && this.f21604b == abstractC5543o1.getTimestamp() && this.f21605c == abstractC5543o1.mo25170d() && this.f21606d.equals(abstractC5543o1.mo25171e()) && this.f21607e == abstractC5543o1.mo25168b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p144g0.AbstractC5543o1, p144g0.InterfaceC5519i1
    public long getTimestamp() {
        return this.f21604b;
    }

    public int hashCode() {
        int iHashCode = (this.f21603a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f21604b;
        return ((((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f21605c) * 1000003) ^ this.f21606d.hashCode()) * 1000003) ^ this.f21607e;
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f21603a + ", timestamp=" + this.f21604b + ", rotationDegrees=" + this.f21605c + ", sensorToBufferTransformMatrix=" + this.f21606d + ", flashState=" + this.f21607e + "}";
    }
}

package ge;

/* JADX INFO: renamed from: ge.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5890h0 extends AbstractC5892i0 {

    /* JADX INFO: renamed from: a */
    public final int f22981a;

    /* JADX INFO: renamed from: b */
    public final long f22982b;

    public C5890h0(int i10, long j10) {
        this.f22981a = i10;
        this.f22982b = j10;
    }

    @Override // ge.AbstractC5892i0
    /* JADX INFO: renamed from: a */
    public final int mo26109a() {
        return this.f22981a;
    }

    @Override // ge.AbstractC5892i0
    /* JADX INFO: renamed from: b */
    public final long mo26110b() {
        return this.f22982b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5892i0) {
            AbstractC5892i0 abstractC5892i0 = (AbstractC5892i0) obj;
            if (this.f22981a == abstractC5892i0.mo26109a() && this.f22982b == abstractC5892i0.mo26110b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f22982b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ ((this.f22981a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f22981a + ", eventTimestamp=" + this.f22982b + "}";
    }
}

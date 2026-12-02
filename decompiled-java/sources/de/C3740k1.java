package de;

/* JADX INFO: renamed from: de.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3740k1 extends AbstractC3743l1 {

    /* JADX INFO: renamed from: a */
    public final int f15851a;

    /* JADX INFO: renamed from: b */
    public final long f15852b;

    public C3740k1(int i10, long j10) {
        this.f15851a = i10;
        this.f15852b = j10;
    }

    @Override // de.AbstractC3743l1
    /* JADX INFO: renamed from: a */
    public final int mo19337a() {
        return this.f15851a;
    }

    @Override // de.AbstractC3743l1
    /* JADX INFO: renamed from: b */
    public final long mo19338b() {
        return this.f15852b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3743l1) {
            AbstractC3743l1 abstractC3743l1 = (AbstractC3743l1) obj;
            if (this.f15851a == abstractC3743l1.mo19337a() && this.f15852b == abstractC3743l1.mo19338b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f15851a ^ 1000003;
        long j10 = this.f15852b;
        return (i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f15851a + ", eventTimestamp=" + this.f15852b + "}";
    }
}

package p128fb;

import java.util.Arrays;

/* JADX INFO: renamed from: fb.z3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5152z3 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final long f20449a;

    public C5152z3(long j10) {
        this.f20449a = j10;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (zza() != abstractC5028e4.zza()) {
            return zza() - abstractC5028e4.zza();
        }
        long jAbs = Math.abs(this.f20449a);
        long jAbs2 = Math.abs(((C5152z3) abstractC5028e4).f20449a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5152z3.class == obj.getClass() && this.f20449a == ((C5152z3) obj).f20449a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.f20449a)});
    }

    /* JADX INFO: renamed from: q */
    public final long m24046q() {
        return this.f20449a;
    }

    public final String toString() {
        return Long.toString(this.f20449a);
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c(this.f20449a >= 0 ? (byte) 0 : (byte) 32);
    }
}

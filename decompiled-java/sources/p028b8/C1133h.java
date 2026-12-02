package p028b8;

/* JADX INFO: renamed from: b8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1133h extends AbstractC1139n {

    /* JADX INFO: renamed from: a */
    public final long f4746a;

    public C1133h(long j10) {
        this.f4746a = j10;
    }

    @Override // p028b8.AbstractC1139n
    /* JADX INFO: renamed from: c */
    public long mo6398c() {
        return this.f4746a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC1139n) && this.f4746a == ((AbstractC1139n) obj).mo6398c();
    }

    public int hashCode() {
        long j10 = this.f4746a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f4746a + "}";
    }
}

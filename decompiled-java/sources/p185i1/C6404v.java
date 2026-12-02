package p185i1;

/* JADX INFO: renamed from: i1.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6404v extends InterfaceC6398p.c {

    /* JADX INFO: renamed from: a */
    public final int f24810a;

    /* JADX INFO: renamed from: b */
    public final long f24811b;

    public C6404v(int i10, long j10) {
        this.f24810a = i10;
        this.f24811b = j10;
    }

    @Override // p185i1.InterfaceC6398p.c
    /* JADX INFO: renamed from: a */
    public int mo27472a() {
        return this.f24810a;
    }

    @Override // p185i1.InterfaceC6398p.c
    /* JADX INFO: renamed from: b */
    public long mo27473b() {
        return this.f24811b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC6398p.c) {
            InterfaceC6398p.c cVar = (InterfaceC6398p.c) obj;
            if (this.f24810a == cVar.mo27472a() && this.f24811b == cVar.mo27473b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f24810a ^ 1000003) * 1000003;
        long j10 = this.f24811b;
        return i10 ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "PacketInfo{sizeInBytes=" + this.f24810a + ", timestampNs=" + this.f24811b + "}";
    }
}

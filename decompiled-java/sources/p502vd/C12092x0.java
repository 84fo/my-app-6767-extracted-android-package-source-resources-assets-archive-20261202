package p502vd;

/* JADX INFO: renamed from: vd.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12092x0 extends InterfaceC12032c.a {

    /* JADX INFO: renamed from: a */
    public final long f44137a;

    public /* synthetic */ C12092x0(long j10, int i10, C12090w0 c12090w0) {
        this.f44137a = j10;
    }

    @Override // p502vd.InterfaceC12032c.a
    /* JADX INFO: renamed from: a */
    public final int mo46605a() {
        return 0;
    }

    @Override // p502vd.InterfaceC12032c.a
    /* JADX INFO: renamed from: b */
    public final long mo46606b() {
        return this.f44137a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC12032c.a) {
            InterfaceC12032c.a aVar = (InterfaceC12032c.a) obj;
            if (this.f44137a == aVar.mo46606b()) {
                aVar.mo46605a();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f44137a;
        return (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return "PrepareIntegrityTokenRequest{cloudProjectNumber=" + this.f44137a + ", webViewRequestMode=0}";
    }
}

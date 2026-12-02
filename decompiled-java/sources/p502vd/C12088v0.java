package p502vd;

/* JADX INFO: renamed from: vd.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12088v0 extends InterfaceC12032c.a.AbstractC14247a {

    /* JADX INFO: renamed from: a */
    public long f44134a;

    /* JADX INFO: renamed from: b */
    public byte f44135b;

    @Override // p502vd.InterfaceC12032c.a.AbstractC14247a
    /* JADX INFO: renamed from: a */
    public final InterfaceC12032c.a mo46607a() {
        if (this.f44135b == 3) {
            return new C12092x0(this.f44134a, 0, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f44135b & 1) == 0) {
            sb2.append(" cloudProjectNumber");
        }
        if ((this.f44135b & 2) == 0) {
            sb2.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // p502vd.InterfaceC12032c.a.AbstractC14247a
    /* JADX INFO: renamed from: b */
    public final InterfaceC12032c.a.AbstractC14247a mo46608b(long j10) {
        this.f44134a = j10;
        this.f44135b = (byte) (this.f44135b | 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC12032c.a.AbstractC14247a m46646c(int i10) {
        this.f44135b = (byte) (this.f44135b | 2);
        return this;
    }
}

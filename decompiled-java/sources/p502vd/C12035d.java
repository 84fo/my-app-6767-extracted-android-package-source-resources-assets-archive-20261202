package p502vd;

/* JADX INFO: renamed from: vd.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12035d extends AbstractC12077r {

    /* JADX INFO: renamed from: a */
    public String f44044a;

    /* JADX INFO: renamed from: b */
    public AbstractC12079r1 f44045b;

    @Override // p502vd.AbstractC12077r
    /* JADX INFO: renamed from: a */
    public final AbstractC12077r mo46615a(AbstractC12079r1 abstractC12079r1) {
        this.f44045b = abstractC12079r1;
        return this;
    }

    @Override // p502vd.AbstractC12077r
    /* JADX INFO: renamed from: b */
    public final AbstractC12077r mo46616b(String str) {
        this.f44044a = str;
        return this;
    }

    @Override // p502vd.AbstractC12077r
    /* JADX INFO: renamed from: c */
    public final C12080s mo46617c() {
        AbstractC12079r1 abstractC12079r1;
        String str = this.f44044a;
        if (str != null && (abstractC12079r1 = this.f44045b) != null) {
            return new C12080s(str, abstractC12079r1);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f44044a == null) {
            sb2.append(" token");
        }
        if (this.f44045b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}

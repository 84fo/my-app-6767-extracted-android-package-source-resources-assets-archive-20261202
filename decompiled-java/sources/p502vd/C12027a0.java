package p502vd;

/* JADX INFO: renamed from: vd.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12027a0 extends AbstractC12075q0 {

    /* JADX INFO: renamed from: a */
    public String f44036a;

    /* JADX INFO: renamed from: b */
    public AbstractC12079r1 f44037b;

    @Override // p502vd.AbstractC12075q0
    /* JADX INFO: renamed from: a */
    public final AbstractC12075q0 mo46597a(AbstractC12079r1 abstractC12079r1) {
        this.f44037b = abstractC12079r1;
        return this;
    }

    @Override // p502vd.AbstractC12075q0
    /* JADX INFO: renamed from: b */
    public final AbstractC12075q0 mo46598b(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f44036a = str;
        return this;
    }

    @Override // p502vd.AbstractC12075q0
    /* JADX INFO: renamed from: c */
    public final C12078r0 mo46599c() {
        AbstractC12079r1 abstractC12079r1;
        String str = this.f44036a;
        if (str != null && (abstractC12079r1 = this.f44037b) != null) {
            return new C12078r0(str, abstractC12079r1);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f44036a == null) {
            sb2.append(" token");
        }
        if (this.f44037b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}

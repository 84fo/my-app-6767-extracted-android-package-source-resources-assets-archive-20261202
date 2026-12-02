package ge;

/* JADX INFO: renamed from: ge.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5907q extends AbstractC5903o {

    /* JADX INFO: renamed from: c */
    public final AbstractC5911s f22987c;

    public C5907q(AbstractC5911s abstractC5911s, int i10) {
        super(abstractC5911s.size(), i10);
        this.f22987c = abstractC5911s;
    }

    @Override // ge.AbstractC5903o
    /* JADX INFO: renamed from: a */
    public final Object mo26129a(int i10) {
        return this.f22987c.get(i10);
    }
}

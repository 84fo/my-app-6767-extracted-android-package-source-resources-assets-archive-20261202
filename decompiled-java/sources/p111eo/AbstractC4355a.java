package p111eo;

/* JADX INFO: renamed from: eo.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4355a extends AbstractC4377s {
    @Override // p111eo.AbstractC4377s
    /* JADX INFO: renamed from: k */
    public void mo21284k(AbstractC4377s abstractC4377s) {
        if (!(abstractC4377s instanceof AbstractC4355a)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        super.mo21284k(abstractC4377s);
    }

    @Override // p111eo.AbstractC4377s
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC4355a mo21283g() {
        return (AbstractC4355a) super.mo21283g();
    }
}

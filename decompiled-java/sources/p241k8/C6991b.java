package p241k8;

import p044c8.AbstractC1503i;
import p044c8.AbstractC1509o;

/* JADX INFO: renamed from: k8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6991b extends AbstractC7009k {

    /* JADX INFO: renamed from: a */
    public final long f27630a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1509o f27631b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1503i f27632c;

    public C6991b(long j10, AbstractC1509o abstractC1509o, AbstractC1503i abstractC1503i) {
        this.f27630a = j10;
        if (abstractC1509o == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f27631b = abstractC1509o;
        if (abstractC1503i == null) {
            throw new NullPointerException("Null event");
        }
        this.f27632c = abstractC1503i;
    }

    @Override // p241k8.AbstractC7009k
    /* JADX INFO: renamed from: b */
    public AbstractC1503i mo29423b() {
        return this.f27632c;
    }

    @Override // p241k8.AbstractC7009k
    /* JADX INFO: renamed from: c */
    public long mo29424c() {
        return this.f27630a;
    }

    @Override // p241k8.AbstractC7009k
    /* JADX INFO: renamed from: d */
    public AbstractC1509o mo29425d() {
        return this.f27631b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7009k) {
            AbstractC7009k abstractC7009k = (AbstractC7009k) obj;
            if (this.f27630a == abstractC7009k.mo29424c() && this.f27631b.equals(abstractC7009k.mo29425d()) && this.f27632c.equals(abstractC7009k.mo29423b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f27630a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f27631b.hashCode()) * 1000003) ^ this.f27632c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f27630a + ", transportContext=" + this.f27631b + ", event=" + this.f27632c + "}";
    }
}

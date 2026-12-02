package p101eb;

import java.util.List;

/* JADX INFO: renamed from: eb.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4164g extends AbstractC4166i {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC4166i f17188c;

    public C4164g(AbstractC4166i abstractC4166i) {
        this.f17188c = abstractC4166i;
    }

    @Override // p101eb.AbstractC4166i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f17188c.contains(obj);
    }

    @Override // p101eb.AbstractC4166i
    /* JADX INFO: renamed from: e */
    public final AbstractC4166i mo20552e() {
        return this.f17188c;
    }

    @Override // p101eb.AbstractC4166i
    /* JADX INFO: renamed from: f */
    public final AbstractC4166i subList(int i10, int i11) {
        AbstractC4166i abstractC4166i = this.f17188c;
        C4176s.m20573d(i10, i11, abstractC4166i.size());
        return abstractC4166i.subList(abstractC4166i.size() - i11, abstractC4166i.size() - i10).mo20552e();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        AbstractC4166i abstractC4166i = this.f17188c;
        C4176s.m20571b(i10, abstractC4166i.size(), "index");
        return abstractC4166i.get(m20554n(i10));
    }

    @Override // p101eb.AbstractC4166i, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f17188c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return m20554n(iLastIndexOf);
        }
        return -1;
    }

    @Override // p101eb.AbstractC4166i, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f17188c.indexOf(obj);
        if (iIndexOf >= 0) {
            return m20554n(iIndexOf);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public final int m20554n(int i10) {
        return (this.f17188c.size() - 1) - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17188c.size();
    }

    @Override // p101eb.AbstractC4166i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

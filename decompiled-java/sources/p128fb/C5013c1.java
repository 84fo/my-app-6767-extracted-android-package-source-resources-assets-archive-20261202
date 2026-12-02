package p128fb;

import java.util.List;

/* JADX INFO: renamed from: fb.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5013c1 extends AbstractC5025e1 {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC5025e1 f20234c;

    public C5013c1(AbstractC5025e1 abstractC5025e1) {
        this.f20234c = abstractC5025e1;
    }

    @Override // p128fb.AbstractC5025e1, p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f20234c.contains(obj);
    }

    @Override // p128fb.AbstractC5025e1
    /* JADX INFO: renamed from: f */
    public final AbstractC5025e1 mo23879f() {
        return this.f20234c;
    }

    @Override // p128fb.AbstractC5025e1
    /* JADX INFO: renamed from: g */
    public final AbstractC5025e1 subList(int i10, int i11) {
        C5078n0.m24000e(i10, i11, this.f20234c.size());
        AbstractC5025e1 abstractC5025e1 = this.f20234c;
        return abstractC5025e1.subList(abstractC5025e1.size() - i11, this.f20234c.size() - i10).mo23879f();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5078n0.m23996a(i10, this.f20234c.size(), "index");
        return this.f20234c.get(m23881m(i10));
    }

    @Override // p128fb.AbstractC5025e1, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f20234c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return m23881m(iLastIndexOf);
        }
        return -1;
    }

    @Override // p128fb.AbstractC5025e1, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f20234c.indexOf(obj);
        if (iIndexOf >= 0) {
            return m23881m(iIndexOf);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final int m23881m(int i10) {
        return (this.f20234c.size() - 1) - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20234c.size();
    }

    @Override // p128fb.AbstractC5025e1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

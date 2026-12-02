package p128fb;

import java.util.Iterator;

/* JADX INFO: renamed from: fb.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5150z1 extends AbstractC5043h1 {

    /* JADX INFO: renamed from: c */
    public final transient Object f20446c;

    public C5150z1(Object obj) {
        obj.getClass();
        this.f20446c = obj;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: a */
    public final int mo23893a(Object[] objArr, int i10) {
        objArr[0] = this.f20446c;
        return 1;
    }

    @Override // p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f20446c.equals(obj);
    }

    @Override // p128fb.AbstractC5043h1, p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public final AbstractC5014c2 mo23894d() {
        return new C5079n1(this.f20446c);
    }

    @Override // p128fb.AbstractC5043h1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20446c.hashCode();
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: i */
    public final AbstractC5025e1 mo23930i() {
        return AbstractC5025e1.m23892j(this.f20446c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C5079n1(this.f20446c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f20446c.toString() + "]";
    }
}

package p272lg;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: lg.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7551i extends AbstractC7554l implements Iterable<AbstractC7554l> {

    /* JADX INFO: renamed from: a */
    public final ArrayList<AbstractC7554l> f28859a;

    public C7551i() {
        this.f28859a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    public AbstractC7554l m31333A(int i10) {
        return this.f28859a.get(i10);
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC7554l m31334B() {
        int size = this.f28859a.size();
        if (size == 1) {
            return this.f28859a.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: b */
    public boolean mo31336b() {
        return m31334B().mo31336b();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: c */
    public double mo31337c() {
        return m31334B().mo31337c();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: d */
    public float mo31338d() {
        return m31334B().mo31338d();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: e */
    public int mo31339e() {
        return m31334B().mo31339e();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C7551i) && ((C7551i) obj).f28859a.equals(this.f28859a);
        }
        return true;
    }

    public int hashCode() {
        return this.f28859a.hashCode();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: i */
    public long mo31340i() {
        return m31334B().mo31340i();
    }

    public boolean isEmpty() {
        return this.f28859a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC7554l> iterator() {
        return this.f28859a.iterator();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: j */
    public Number mo31341j() {
        return m31334B().mo31341j();
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: l */
    public String mo31342l() {
        return m31334B().mo31342l();
    }

    public int size() {
        return this.f28859a.size();
    }

    /* JADX INFO: renamed from: v */
    public void m31343v(String str) {
        this.f28859a.add(str == null ? C7556n.f28860a : new C7560r(str));
    }

    /* JADX INFO: renamed from: w */
    public void m31344w(AbstractC7554l abstractC7554l) {
        if (abstractC7554l == null) {
            abstractC7554l = C7556n.f28860a;
        }
        this.f28859a.add(abstractC7554l);
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public C7551i mo31335a() {
        if (this.f28859a.isEmpty()) {
            return new C7551i();
        }
        C7551i c7551i = new C7551i(this.f28859a.size());
        ArrayList<AbstractC7554l> arrayList = this.f28859a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC7554l abstractC7554l = arrayList.get(i10);
            i10++;
            c7551i.m31344w(abstractC7554l.mo31335a());
        }
        return c7551i;
    }

    public C7551i(int i10) {
        this.f28859a = new ArrayList<>(i10);
    }
}

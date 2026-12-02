package p128fb;

import java.util.Objects;

/* JADX INFO: renamed from: fb.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5115t1 extends AbstractC5025e1 {

    /* JADX INFO: renamed from: e */
    public static final AbstractC5025e1 f20410e = new C5115t1(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f20411c;

    /* JADX INFO: renamed from: d */
    public final transient int f20412d;

    public C5115t1(Object[] objArr, int i10) {
        this.f20411c = objArr;
        this.f20412d = i10;
    }

    @Override // p128fb.AbstractC5025e1, p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: a */
    public final int mo23893a(Object[] objArr, int i10) {
        System.arraycopy(this.f20411c, 0, objArr, 0, this.f20412d);
        return this.f20412d;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: b */
    public final int mo23883b() {
        return this.f20412d;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: c */
    public final int mo23884c() {
        return 0;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: e */
    public final Object[] mo23885e() {
        return this.f20411c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5078n0.m23996a(i10, this.f20412d, "index");
        Object obj = this.f20411c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20412d;
    }
}

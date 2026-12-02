package gb;

import java.util.Objects;

/* JADX INFO: renamed from: gb.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5841p1 extends AbstractC5838o1 {

    /* JADX INFO: renamed from: e */
    public static final AbstractC5838o1 f22908e = new C5841p1(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f22909c;

    /* JADX INFO: renamed from: d */
    public final transient int f22910d;

    public C5841p1(Object[] objArr, int i10) {
        this.f22909c = objArr;
        this.f22910d = i10;
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: a */
    public final Object[] mo26024a() {
        return this.f22909c;
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: b */
    public final int mo26025b() {
        return 0;
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: c */
    public final int mo26026c() {
        return this.f22910d;
    }

    @Override // gb.AbstractC5838o1, gb.AbstractC5819j1
    /* JADX INFO: renamed from: d */
    public final int mo26027d(Object[] objArr, int i10) {
        Object[] objArr2 = this.f22909c;
        int i11 = this.f22910d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5783a1.m25976a(i10, this.f22910d, "index");
        Object obj = this.f22909c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22910d;
    }
}

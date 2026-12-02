package p128fb;

import java.util.Iterator;

/* JADX INFO: renamed from: fb.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5121u1 extends AbstractC5043h1 {

    /* JADX INFO: renamed from: h */
    public static final Object[] f20416h;

    /* JADX INFO: renamed from: i */
    public static final C5121u1 f20417i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f20418c;

    /* JADX INFO: renamed from: d */
    public final transient int f20419d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f20420e;

    /* JADX INFO: renamed from: f */
    public final transient int f20421f;

    /* JADX INFO: renamed from: g */
    public final transient int f20422g;

    static {
        Object[] objArr = new Object[0];
        f20416h = objArr;
        f20417i = new C5121u1(objArr, 0, objArr, 0, 0);
    }

    public C5121u1(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f20418c = objArr;
        this.f20419d = i10;
        this.f20420e = objArr2;
        this.f20421f = i11;
        this.f20422g = i12;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: a */
    public final int mo23893a(Object[] objArr, int i10) {
        System.arraycopy(this.f20418c, 0, objArr, 0, this.f20422g);
        return this.f20422g;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: b */
    public final int mo23883b() {
        return this.f20422g;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: c */
    public final int mo23884c() {
        return 0;
    }

    @Override // p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f20420e;
            if (objArr.length != 0) {
                int iM24043a = C5144y0.m24043a(obj.hashCode());
                while (true) {
                    int i10 = iM24043a & this.f20421f;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM24043a = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // p128fb.AbstractC5043h1, p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public final AbstractC5014c2 mo23894d() {
        return mo23930i().listIterator(0);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: e */
    public final Object[] mo23885e() {
        return this.f20418c;
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: g */
    public final boolean mo23915g() {
        return true;
    }

    @Override // p128fb.AbstractC5043h1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20419d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo23930i().listIterator(0);
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: j */
    public final AbstractC5025e1 mo23931j() {
        return AbstractC5025e1.m23890h(this.f20418c, this.f20422g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20422g;
    }
}

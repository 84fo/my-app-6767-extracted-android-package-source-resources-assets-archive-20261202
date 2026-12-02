package ke;

/* JADX INFO: renamed from: ke.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7145r0<E> extends AbstractC7154w<E> {

    /* JADX INFO: renamed from: h */
    public static final Object[] f27943h;

    /* JADX INFO: renamed from: i */
    public static final C7145r0<Object> f27944i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f27945c;

    /* JADX INFO: renamed from: d */
    public final transient int f27946d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f27947e;

    /* JADX INFO: renamed from: f */
    public final transient int f27948f;

    /* JADX INFO: renamed from: g */
    public final transient int f27949g;

    static {
        Object[] objArr = new Object[0];
        f27943h = objArr;
        f27944i = new C7145r0<>(objArr, 0, objArr, 0, 0);
    }

    public C7145r0(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f27945c = objArr;
        this.f27946d = i10;
        this.f27947e = objArr2;
        this.f27948f = i11;
        this.f27949g = i12;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        System.arraycopy(this.f27945c, 0, objArr, i10, this.f27949g);
        return i10 + this.f27949g;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: c */
    public Object[] mo29793c() {
        return this.f27945c;
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f27947e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM29791c = C7140p.m29791c(obj);
        while (true) {
            int i10 = iM29791c & this.f27948f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM29791c = i10 + 1;
        }
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: d */
    public int mo29794d() {
        return this.f27949g;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: e */
    public int mo29795e() {
        return 0;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: f */
    public boolean mo29796f() {
        return false;
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g */
    public AbstractC7159y0<E> iterator() {
        return mo29825a().iterator();
    }

    @Override // ke.AbstractC7154w, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f27946d;
    }

    @Override // ke.AbstractC7154w
    /* JADX INFO: renamed from: m */
    public AbstractC7148t<E> mo29823m() {
        return AbstractC7148t.m29851i(this.f27945c, this.f27949g);
    }

    @Override // ke.AbstractC7154w
    /* JADX INFO: renamed from: n */
    public boolean mo29833n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27949g;
    }
}

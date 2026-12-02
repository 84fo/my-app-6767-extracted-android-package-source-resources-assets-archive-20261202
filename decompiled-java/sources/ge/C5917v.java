package ge;

import java.util.Iterator;

/* JADX INFO: renamed from: ge.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5917v extends AbstractC5913t {

    /* JADX INFO: renamed from: e */
    public static final Object[] f22997e;

    /* JADX INFO: renamed from: f */
    public static final C5917v f22998f;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f22999c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f23000d;

    static {
        Object[] objArr = new Object[0];
        f22997e = objArr;
        f22998f = new C5917v(objArr, 0, objArr, 0, 0);
    }

    public C5917v(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f22999c = objArr;
        this.f23000d = objArr2;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: a */
    public final int mo26131a(Object[] objArr, int i10) {
        System.arraycopy(this.f22999c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: b */
    public final int mo26132b() {
        return 0;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: c */
    public final int mo26133c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f23000d.length;
        return false;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: d */
    public final Object[] mo26134d() {
        return this.f22999c;
    }

    @Override // ge.AbstractC5913t
    /* JADX INFO: renamed from: f */
    public final AbstractC5911s mo26141f() {
        AbstractC5921x abstractC5921x = AbstractC5911s.f22991b;
        return C5915u.f22994d;
    }

    @Override // ge.AbstractC5913t
    /* JADX INFO: renamed from: h */
    public final boolean mo26142h() {
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return m26140e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}

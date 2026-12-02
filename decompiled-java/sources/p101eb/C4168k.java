package p101eb;

import java.util.Objects;

/* JADX INFO: renamed from: eb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4168k extends AbstractC4166i {

    /* JADX INFO: renamed from: e */
    public static final AbstractC4166i f17193e = new C4168k(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f17194c;

    /* JADX INFO: renamed from: d */
    public final transient int f17195d;

    public C4168k(Object[] objArr, int i10) {
        this.f17194c = objArr;
        this.f17195d = i10;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: a */
    public final Object[] mo20545a() {
        return this.f17194c;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: b */
    public final int mo20546b() {
        return 0;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: c */
    public final int mo20547c() {
        return this.f17195d;
    }

    @Override // p101eb.AbstractC4166i, p101eb.AbstractC4161d
    /* JADX INFO: renamed from: d */
    public final int mo20548d(Object[] objArr, int i10) {
        Object[] objArr2 = this.f17194c;
        int i11 = this.f17195d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C4176s.m20571b(i10, this.f17195d, "index");
        Object obj = this.f17194c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17195d;
    }
}

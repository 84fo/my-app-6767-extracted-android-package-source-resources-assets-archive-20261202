package ge;

import java.util.Objects;

/* JADX INFO: renamed from: ge.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5915u extends AbstractC5911s {

    /* JADX INFO: renamed from: d */
    public static final AbstractC5911s f22994d = new C5915u(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f22995c;

    public C5915u(Object[] objArr, int i10) {
        this.f22995c = objArr;
    }

    @Override // ge.AbstractC5911s, ge.AbstractC5905p
    /* JADX INFO: renamed from: a */
    public final int mo26131a(Object[] objArr, int i10) {
        System.arraycopy(this.f22995c, 0, objArr, 0, 0);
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

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: d */
    public final Object[] mo26134d() {
        return this.f22995c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5899m.m26120a(i10, 0, "index");
        Object obj = this.f22995c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}

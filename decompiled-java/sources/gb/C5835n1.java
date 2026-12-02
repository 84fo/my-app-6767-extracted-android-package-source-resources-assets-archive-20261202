package gb;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: gb.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5835n1 extends AbstractC5838o1 {

    /* JADX INFO: renamed from: c */
    public final transient int f22898c;

    /* JADX INFO: renamed from: d */
    public final transient int f22899d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC5838o1 f22900e;

    public C5835n1(AbstractC5838o1 abstractC5838o1, int i10, int i11) {
        Objects.requireNonNull(abstractC5838o1);
        this.f22900e = abstractC5838o1;
        this.f22898c = i10;
        this.f22899d = i11;
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: a */
    public final Object[] mo26024a() {
        return this.f22900e.mo26024a();
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: b */
    public final int mo26025b() {
        return this.f22900e.mo26025b() + this.f22898c;
    }

    @Override // gb.AbstractC5819j1
    /* JADX INFO: renamed from: c */
    public final int mo26026c() {
        return this.f22900e.mo26025b() + this.f22898c + this.f22899d;
    }

    @Override // gb.AbstractC5838o1
    /* JADX INFO: renamed from: e */
    public final AbstractC5838o1 subList(int i10, int i11) {
        C5783a1.m25978c(i10, i11, this.f22899d);
        int i12 = this.f22898c;
        return this.f22900e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5783a1.m25976a(i10, this.f22899d, "index");
        return this.f22900e.get(i10 + this.f22898c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22899d;
    }

    @Override // gb.AbstractC5838o1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

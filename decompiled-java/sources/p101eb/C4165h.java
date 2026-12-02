package p101eb;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: eb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4165h extends AbstractC4166i {

    /* JADX INFO: renamed from: c */
    public final transient int f17189c;

    /* JADX INFO: renamed from: d */
    public final transient int f17190d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC4166i f17191e;

    public C4165h(AbstractC4166i abstractC4166i, int i10, int i11) {
        Objects.requireNonNull(abstractC4166i);
        this.f17191e = abstractC4166i;
        this.f17189c = i10;
        this.f17190d = i11;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: a */
    public final Object[] mo20545a() {
        return this.f17191e.mo20545a();
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: b */
    public final int mo20546b() {
        return this.f17191e.mo20546b() + this.f17189c;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: c */
    public final int mo20547c() {
        return this.f17191e.mo20546b() + this.f17189c + this.f17190d;
    }

    @Override // p101eb.AbstractC4166i
    /* JADX INFO: renamed from: f */
    public final AbstractC4166i subList(int i10, int i11) {
        C4176s.m20573d(i10, i11, this.f17190d);
        int i12 = this.f17189c;
        return this.f17191e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C4176s.m20571b(i10, this.f17190d, "index");
        return this.f17191e.get(i10 + this.f17189c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17190d;
    }

    @Override // p101eb.AbstractC4166i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

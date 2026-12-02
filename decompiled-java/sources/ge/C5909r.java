package ge;

import java.util.List;

/* JADX INFO: renamed from: ge.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5909r extends AbstractC5911s {

    /* JADX INFO: renamed from: c */
    public final transient int f22988c;

    /* JADX INFO: renamed from: d */
    public final transient int f22989d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC5911s f22990e;

    public C5909r(AbstractC5911s abstractC5911s, int i10, int i11) {
        this.f22990e = abstractC5911s;
        this.f22988c = i10;
        this.f22989d = i11;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: b */
    public final int mo26132b() {
        return this.f22990e.mo26133c() + this.f22988c + this.f22989d;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: c */
    public final int mo26133c() {
        return this.f22990e.mo26133c() + this.f22988c;
    }

    @Override // ge.AbstractC5905p
    /* JADX INFO: renamed from: d */
    public final Object[] mo26134d() {
        return this.f22990e.mo26134d();
    }

    @Override // ge.AbstractC5911s
    /* JADX INFO: renamed from: e */
    public final AbstractC5911s subList(int i10, int i11) {
        C5899m.m26122c(i10, i11, this.f22989d);
        int i12 = this.f22988c;
        return this.f22990e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5899m.m26120a(i10, this.f22989d, "index");
        return this.f22990e.get(i10 + this.f22988c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22989d;
    }

    @Override // ge.AbstractC5911s, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

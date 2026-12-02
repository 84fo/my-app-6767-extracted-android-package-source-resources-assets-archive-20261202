package p128fb;

import java.util.List;

/* JADX INFO: renamed from: fb.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5019d1 extends AbstractC5025e1 {

    /* JADX INFO: renamed from: c */
    public final transient int f20237c;

    /* JADX INFO: renamed from: d */
    public final transient int f20238d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC5025e1 f20239e;

    public C5019d1(AbstractC5025e1 abstractC5025e1, int i10, int i11) {
        this.f20239e = abstractC5025e1;
        this.f20237c = i10;
        this.f20238d = i11;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: b */
    public final int mo23883b() {
        return this.f20239e.mo23884c() + this.f20237c + this.f20238d;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: c */
    public final int mo23884c() {
        return this.f20239e.mo23884c() + this.f20237c;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: e */
    public final Object[] mo23885e() {
        return this.f20239e.mo23885e();
    }

    @Override // p128fb.AbstractC5025e1
    /* JADX INFO: renamed from: g */
    public final AbstractC5025e1 subList(int i10, int i11) {
        C5078n0.m24000e(i10, i11, this.f20238d);
        int i12 = this.f20237c;
        return this.f20239e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5078n0.m23996a(i10, this.f20238d, "index");
        return this.f20239e.get(i10 + this.f20237c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20238d;
    }

    @Override // p128fb.AbstractC5025e1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}

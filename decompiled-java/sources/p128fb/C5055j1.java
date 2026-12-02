package p128fb;

import java.util.AbstractMap;

/* JADX INFO: renamed from: fb.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5055j1 extends AbstractC5025e1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5061k1 f20275c;

    public C5055j1(C5061k1 c5061k1) {
        this.f20275c = c5061k1;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return new AbstractMap.SimpleImmutableEntry(this.f20275c.f20279c.f20285c.f20432e.get(i10), this.f20275c.f20279c.f20286d.get(i10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20275c.f20279c.size();
    }
}

package p128fb;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: fb.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5021d3 extends AbstractC5033f3 {

    /* JADX INFO: renamed from: a */
    public int f20240a = 0;

    /* JADX INFO: renamed from: b */
    public final int f20241b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC5075m3 f20242c;

    public C5021d3(AbstractC5075m3 abstractC5075m3) {
        this.f20242c = abstractC5075m3;
        this.f20241b = abstractC5075m3.mo23919d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20240a < this.f20241b;
    }

    @Override // p128fb.InterfaceC5045h3
    public final byte zza() {
        int i10 = this.f20240a;
        if (i10 >= this.f20241b) {
            throw new NoSuchElementException();
        }
        this.f20240a = i10 + 1;
        return this.f20242c.mo23918c(i10);
    }
}

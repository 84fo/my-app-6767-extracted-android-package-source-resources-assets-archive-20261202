package p561xg;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: xg.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C12845c {

    /* JADX INFO: renamed from: a */
    public final C12843a f47108a;

    /* JADX INFO: renamed from: b */
    public final List<C12844b> f47109b;

    public C12845c(C12843a c12843a) {
        this.f47108a = c12843a;
        ArrayList arrayList = new ArrayList();
        this.f47109b = arrayList;
        arrayList.add(new C12844b(c12843a, new int[]{1}));
    }

    /* JADX INFO: renamed from: a */
    public final C12844b m49176a(int i10) {
        if (i10 >= this.f47109b.size()) {
            List<C12844b> list = this.f47109b;
            C12844b c12844bM49174g = list.get(list.size() - 1);
            for (int size = this.f47109b.size(); size <= i10; size++) {
                C12843a c12843a = this.f47108a;
                c12844bM49174g = c12844bM49174g.m49174g(new C12844b(c12843a, new int[]{1, c12843a.m49162c((size - 1) + c12843a.m49163d())}));
                this.f47109b.add(c12844bM49174g);
            }
        }
        return this.f47109b.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m49177b(int[] iArr, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i10;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C12844b c12844bM49176a = m49176a(i10);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM49171d = new C12844b(this.f47108a, iArr2).m49175h(i10, 1).m49169b(c12844bM49176a)[1].m49171d();
        int length2 = i10 - iArrM49171d.length;
        for (int i11 = 0; i11 < length2; i11++) {
            iArr[length + i11] = 0;
        }
        System.arraycopy(iArrM49171d, 0, iArr, length + length2, iArrM49171d.length);
    }
}

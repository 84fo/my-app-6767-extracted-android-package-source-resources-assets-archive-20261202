package p038c2;

import java.util.ArrayList;
import java.util.Arrays;
import p064d2.C3536i;
import p064d2.C3542o;

/* JADX INFO: renamed from: c2.j */
/* JADX INFO: loaded from: classes.dex */
public class C1451j extends C1446e implements InterfaceC1450i {

    /* JADX INFO: renamed from: L0 */
    public C1446e[] f6168L0 = new C1446e[4];

    /* JADX INFO: renamed from: M0 */
    public int f6169M0 = 0;

    @Override // p038c2.InterfaceC1450i
    /* JADX INFO: renamed from: a */
    public void mo7978a(C1446e c1446e) {
        if (c1446e == this || c1446e == null) {
            return;
        }
        int i10 = this.f6169M0 + 1;
        C1446e[] c1446eArr = this.f6168L0;
        if (i10 > c1446eArr.length) {
            this.f6168L0 = (C1446e[]) Arrays.copyOf(c1446eArr, c1446eArr.length * 2);
        }
        C1446e[] c1446eArr2 = this.f6168L0;
        int i11 = this.f6169M0;
        c1446eArr2[i11] = c1446e;
        this.f6169M0 = i11 + 1;
    }

    @Override // p038c2.InterfaceC1450i
    /* JADX INFO: renamed from: b */
    public void mo7979b(C1447f c1447f) {
    }

    @Override // p038c2.InterfaceC1450i
    /* JADX INFO: renamed from: c */
    public void mo7980c() {
        this.f6169M0 = 0;
        Arrays.fill(this.f6168L0, (Object) null);
    }

    /* JADX INFO: renamed from: s1 */
    public void m7981s1(ArrayList<C3542o> arrayList, int i10, C3542o c3542o) {
        for (int i11 = 0; i11 < this.f6169M0; i11++) {
            c3542o.m18739a(this.f6168L0[i11]);
        }
        for (int i12 = 0; i12 < this.f6169M0; i12++) {
            C3536i.m18726a(this.f6168L0[i12], i10, arrayList, c3542o);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public int m7982t1(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.f6169M0; i13++) {
            C1446e c1446e = this.f6168L0[i13];
            if (i10 == 0 && (i12 = c1446e.f6009I0) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = c1446e.f6011J0) != -1) {
                return i11;
            }
        }
        return -1;
    }
}

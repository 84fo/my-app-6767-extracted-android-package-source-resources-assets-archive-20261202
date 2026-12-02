package p038c2;

import java.util.ArrayList;
import p609z1.C13641c;

/* JADX INFO: renamed from: c2.m */
/* JADX INFO: loaded from: classes.dex */
public class C1454m extends C1446e {

    /* JADX INFO: renamed from: L0 */
    public ArrayList<C1446e> f6184L0 = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public void m8006a(C1446e c1446e) {
        this.f6184L0.add(c1446e);
        if (c1446e.m7781K() != null) {
            ((C1454m) c1446e.m7781K()).m8008u1(c1446e);
        }
        c1446e.m7821d1(this);
    }

    /* JADX INFO: renamed from: s1 */
    public ArrayList<C1446e> m8007s1() {
        return this.f6184L0;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: t0 */
    public void mo7863t0() {
        this.f6184L0.clear();
        super.mo7863t0();
    }

    /* JADX INFO: renamed from: t1 */
    public void mo7906t1() {
        ArrayList<C1446e> arrayList = this.f6184L0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1446e c1446e = this.f6184L0.get(i10);
            if (c1446e instanceof C1454m) {
                ((C1454m) c1446e).mo7906t1();
            }
        }
    }

    /* JADX INFO: renamed from: u1 */
    public void m8008u1(C1446e c1446e) {
        this.f6184L0.remove(c1446e);
        c1446e.mo7863t0();
    }

    /* JADX INFO: renamed from: v1 */
    public void m8009v1() {
        this.f6184L0.clear();
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: w0 */
    public void mo7869w0(C13641c c13641c) {
        super.mo7869w0(c13641c);
        int size = this.f6184L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6184L0.get(i10).mo7869w0(c13641c);
        }
    }
}

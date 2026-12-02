package p128fb;

import java.util.Arrays;

/* JADX INFO: renamed from: fb.x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5141x3 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final AbstractC5075m3 f20440a;

    public C5141x3(AbstractC5075m3 abstractC5075m3) {
        this.f20440a = abstractC5075m3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (AbstractC5028e4.m23898c((byte) 64) != abstractC5028e4.zza()) {
            return AbstractC5028e4.m23898c((byte) 64) - abstractC5028e4.zza();
        }
        C5141x3 c5141x3 = (C5141x3) abstractC5028e4;
        AbstractC5075m3 abstractC5075m3 = this.f20440a;
        int iMo23919d = abstractC5075m3.mo23919d();
        AbstractC5075m3 abstractC5075m4 = c5141x3.f20440a;
        if (iMo23919d != abstractC5075m4.mo23919d()) {
            return abstractC5075m3.mo23919d() - abstractC5075m4.mo23919d();
        }
        return C5009b3.m23875a().compare(abstractC5075m3.m23994n(), c5141x3.f20440a.m23994n());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5141x3.class == obj.getClass()) {
            return this.f20440a.equals(((C5141x3) obj).f20440a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC5028e4.m23898c((byte) 64)), this.f20440a});
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC5075m3 m24037q() {
        return this.f20440a;
    }

    public final String toString() {
        AbstractC5122u2 abstractC5122u2Mo24021c = AbstractC5122u2.m24026d().mo24021c();
        byte[] bArrM23994n = this.f20440a.m23994n();
        return "h'" + abstractC5122u2Mo24021c.m24027e(bArrM23994n, 0, bArrM23994n.length) + "'";
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c((byte) 64);
    }
}

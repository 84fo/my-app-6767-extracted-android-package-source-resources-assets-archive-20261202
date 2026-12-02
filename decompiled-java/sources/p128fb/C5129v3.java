package p128fb;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.v3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5129v3 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final AbstractC5025e1 f20434a;

    /* JADX INFO: renamed from: b */
    public final int f20435b;

    public C5129v3(AbstractC5025e1 abstractC5025e1) throws C5123u3 {
        abstractC5025e1.getClass();
        this.f20434a = abstractC5025e1;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            AbstractC5025e1 abstractC5025e2 = this.f20434a;
            if (i10 >= abstractC5025e2.size()) {
                break;
            }
            int iMo23876a = ((AbstractC5028e4) abstractC5025e2.get(i10)).mo23876a();
            if (i11 < iMo23876a) {
                i11 = iMo23876a;
            }
            i10++;
        }
        int i12 = i11 + 1;
        this.f20435b = i12;
        if (i12 > 8) {
            throw new C5123u3("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p128fb.AbstractC5028e4
    /* JADX INFO: renamed from: a */
    public final int mo23876a() {
        return this.f20435b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (AbstractC5028e4.m23898c((byte) -128) != abstractC5028e4.zza()) {
            return AbstractC5028e4.m23898c((byte) -128) - abstractC5028e4.zza();
        }
        C5129v3 c5129v3 = (C5129v3) abstractC5028e4;
        AbstractC5025e1 abstractC5025e1 = this.f20434a;
        int size = abstractC5025e1.size();
        AbstractC5025e1 abstractC5025e2 = c5129v3.f20434a;
        if (size != abstractC5025e2.size()) {
            return abstractC5025e1.size() - abstractC5025e2.size();
        }
        int i10 = 0;
        while (true) {
            AbstractC5025e1 abstractC5025e3 = this.f20434a;
            if (i10 >= abstractC5025e3.size()) {
                return 0;
            }
            int iCompareTo = ((AbstractC5028e4) abstractC5025e3.get(i10)).compareTo((AbstractC5028e4) c5129v3.f20434a.get(i10));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5129v3.class == obj.getClass()) {
            return this.f20434a.equals(((C5129v3) obj).f20434a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC5028e4.m23898c((byte) -128)), this.f20434a});
    }

    public final String toString() {
        if (this.f20434a.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        AbstractC5025e1 abstractC5025e1 = this.f20434a;
        int size = abstractC5025e1.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((AbstractC5028e4) abstractC5025e1.get(i10)).toString().replace("\n", "\n  "));
        }
        C5024e0 c5024e0M23886a = C5024e0.m23886a(",\n  ");
        StringBuilder sb2 = new StringBuilder("[\n  ");
        c5024e0M23886a.m23889c(sb2, arrayList.iterator());
        sb2.append("\n]");
        return sb2.toString();
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c((byte) -128);
    }
}

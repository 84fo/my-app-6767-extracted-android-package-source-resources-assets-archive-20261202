package p128fb;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: fb.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5010b4 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final int f20232a;

    /* JADX INFO: renamed from: b */
    public final C5067l1 f20233b;

    public C5010b4(C5067l1 c5067l1) throws C5123u3 {
        c5067l1.getClass();
        this.f20233b = c5067l1;
        AbstractC5014c2 abstractC5014c2Mo23894d = c5067l1.m23911c().mo23894d();
        int i10 = 0;
        while (abstractC5014c2Mo23894d.hasNext()) {
            Map.Entry entry = (Map.Entry) abstractC5014c2Mo23894d.next();
            int iMo23876a = ((AbstractC5028e4) entry.getKey()).mo23876a();
            i10 = i10 < iMo23876a ? iMo23876a : i10;
            int iMo23876a2 = ((AbstractC5028e4) entry.getValue()).mo23876a();
            if (i10 < iMo23876a2) {
                i10 = iMo23876a2;
            }
        }
        int i11 = i10 + 1;
        this.f20232a = i11;
        if (i11 > 8) {
            throw new C5123u3("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p128fb.AbstractC5028e4
    /* JADX INFO: renamed from: a */
    public final int mo23876a() {
        return this.f20232a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        int size;
        int size2;
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (AbstractC5028e4.m23898c((byte) -96) != abstractC5028e4.zza()) {
            size2 = abstractC5028e4.zza();
            size = AbstractC5028e4.m23898c((byte) -96);
        } else {
            C5010b4 c5010b4 = (C5010b4) abstractC5028e4;
            if (this.f20233b.size() == c5010b4.f20233b.size()) {
                AbstractC5014c2 abstractC5014c2Mo23894d = this.f20233b.m23911c().mo23894d();
                AbstractC5014c2 abstractC5014c2Mo23894d2 = c5010b4.f20233b.m23911c().mo23894d();
                do {
                    if (!abstractC5014c2Mo23894d.hasNext() && !abstractC5014c2Mo23894d2.hasNext()) {
                        return 0;
                    }
                    Map.Entry entry = (Map.Entry) abstractC5014c2Mo23894d.next();
                    Map.Entry entry2 = (Map.Entry) abstractC5014c2Mo23894d2.next();
                    int iCompareTo2 = ((AbstractC5028e4) entry.getKey()).compareTo((AbstractC5028e4) entry2.getKey());
                    if (iCompareTo2 != 0) {
                        return iCompareTo2;
                    }
                    iCompareTo = ((AbstractC5028e4) entry.getValue()).compareTo((AbstractC5028e4) entry2.getValue());
                } while (iCompareTo == 0);
                return iCompareTo;
            }
            size = this.f20233b.size();
            size2 = c5010b4.f20233b.size();
        }
        return size - size2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5010b4.class == obj.getClass()) {
            return this.f20233b.equals(((C5010b4) obj).f20233b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC5028e4.m23898c((byte) -96)), this.f20233b});
    }

    /* JADX INFO: renamed from: q */
    public final C5067l1 m23877q() {
        return this.f20233b;
    }

    public final String toString() {
        if (this.f20233b.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC5014c2 abstractC5014c2Mo23894d = this.f20233b.m23911c().mo23894d();
        while (abstractC5014c2Mo23894d.hasNext()) {
            Map.Entry entry = (Map.Entry) abstractC5014c2Mo23894d.next();
            linkedHashMap.put(((AbstractC5028e4) entry.getKey()).toString().replace("\n", "\n  "), ((AbstractC5028e4) entry.getValue()).toString().replace("\n", "\n  "));
        }
        C5024e0 c5024e0M23886a = C5024e0.m23886a(",\n  ");
        StringBuilder sb2 = new StringBuilder("{\n  ");
        try {
            C5018d0.m23882a(sb2, linkedHashMap.entrySet().iterator(), c5024e0M23886a, " : ");
            sb2.append("\n}");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c((byte) -96);
    }
}

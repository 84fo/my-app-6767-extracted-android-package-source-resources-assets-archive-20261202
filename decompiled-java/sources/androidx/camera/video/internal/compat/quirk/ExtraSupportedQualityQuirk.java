package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p118f1.AbstractC4781c2;
import p283m1.InterfaceC7845r1;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8479g3;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;
import p298n1.C8581c;
import p518w0.C12393d;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedQualityQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: i */
    public static Range<Integer> m1535i(InterfaceC8442a2.c cVar, InterfaceC7845r1.a aVar) {
        InterfaceC7845r1 interfaceC7845r1Mo32300a = aVar.mo32300a(cVar.mo34709i());
        return interfaceC7845r1Mo32300a != null ? interfaceC7845r1Mo32300a.mo32293g() : AbstractC4781c2.f19152a;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m1536j() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1537k() {
        return m1536j();
    }

    /* JADX INFO: renamed from: g */
    public Map<Integer, InterfaceC8442a2> m1538g(InterfaceC8520o0 interfaceC8520o0, InterfaceC8576z1 interfaceC8576z1, InterfaceC7845r1.a aVar) {
        return m1536j() ? m1539h(interfaceC8520o0, interfaceC8576z1, aVar) : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: h */
    public final Map<Integer, InterfaceC8442a2> m1539h(InterfaceC8520o0 interfaceC8520o0, InterfaceC8576z1 interfaceC8576z1, InterfaceC7845r1.a aVar) {
        InterfaceC8442a2 interfaceC8442a2Mo26584b;
        InterfaceC8442a2.c cVarM35292b;
        if (!"1".equals(interfaceC8520o0.mo6202e()) || interfaceC8576z1.mo26583a(4) || (cVarM35292b = C8581c.m35292b((interfaceC8442a2Mo26584b = interfaceC8576z1.mo26584b(1)))) == null) {
            return null;
        }
        Range<Integer> rangeM1535i = m1535i(cVarM35292b, aVar);
        Size size = C12393d.f45579d;
        InterfaceC8442a2.b bVarM34700h = InterfaceC8442a2.b.m34700h(interfaceC8442a2Mo26584b.mo26569a(), interfaceC8442a2Mo26584b.mo26571e(), interfaceC8442a2Mo26584b.mo26572f(), Collections.singletonList(C8581c.m35291a(cVarM35292b, size, rangeM1535i)));
        HashMap map = new HashMap();
        map.put(4, bVarM34700h);
        if (C12393d.m47851c(size) > C12393d.m47851c(cVarM35292b.m34711k())) {
            map.put(1, bVarM34700h);
        }
        return map;
    }
}

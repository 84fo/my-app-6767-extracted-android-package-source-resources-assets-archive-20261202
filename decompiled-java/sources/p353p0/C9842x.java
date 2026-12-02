package p353p0;

import java.util.ArrayList;
import p144g0.C5534m0;
import p297n0.InterfaceC8533q3;

/* JADX INFO: renamed from: p0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C9842x {
    /* JADX INFO: renamed from: a */
    public static C5534m0 m39370a(InterfaceC8533q3 interfaceC8533q3, C5534m0 c5534m0) {
        boolean z10;
        if (interfaceC8533q3 == null) {
            return c5534m0;
        }
        C5534m0.a aVar = new C5534m0.a(c5534m0);
        boolean z11 = true;
        if (c5534m0.m25258c().isEmpty() || m39371b(interfaceC8533q3, 1, 2)) {
            z10 = false;
        } else {
            aVar.m25264d(1);
            z10 = true;
        }
        if (!c5534m0.m25257b().isEmpty() && !m39371b(interfaceC8533q3, 3)) {
            aVar.m25264d(2);
            z10 = true;
        }
        if (c5534m0.m25259d().isEmpty() || m39371b(interfaceC8533q3, 4)) {
            z11 = z10;
        } else {
            aVar.m25264d(4);
        }
        if (!z11) {
            return c5534m0;
        }
        C5534m0 c5534m0M25262b = aVar.m25262b();
        if (c5534m0M25262b.m25258c().isEmpty() && c5534m0M25262b.m25257b().isEmpty() && c5534m0M25262b.m25259d().isEmpty()) {
            return null;
        }
        return aVar.m25262b();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m39371b(InterfaceC8533q3 interfaceC8533q3, int... iArr) {
        if (interfaceC8533q3 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return interfaceC8533q3.m35093e().containsAll(arrayList);
    }
}

package p160h1;

import android.util.Rational;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p144g0.C5555r1;
import p283m1.InterfaceC7845r1;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: loaded from: classes.dex */
public class C6075b implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f23357c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7845r1.a f23358d;

    /* JADX INFO: renamed from: e */
    public final Map<Integer, InterfaceC8442a2> f23359e = new HashMap();

    public C6075b(InterfaceC8576z1 interfaceC8576z1, InterfaceC7845r1.a aVar) {
        this.f23357c = interfaceC8576z1;
        this.f23358d = aVar;
    }

    /* JADX INFO: renamed from: d */
    public static int m26575d(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m26576e(int i10) {
        return InterfaceC8442a2.m34691d(i10);
    }

    /* JADX INFO: renamed from: f */
    public static int m26577f(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return Barcode.FORMAT_AZTEC;
        }
        if (i10 == 3) {
            return 8192;
        }
        if (i10 == 4) {
            return -1;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC8442a2.c m26578g(InterfaceC8442a2.c cVar, int i10, int i11) {
        if (cVar == null) {
            return null;
        }
        int iMo34705e = cVar.mo34705e();
        String strMo34709i = cVar.mo34709i();
        int iMo34710j = cVar.mo34710j();
        if (i10 != cVar.mo34707g()) {
            iMo34705e = m26575d(i10);
            strMo34709i = m26576e(iMo34705e);
            iMo34710j = m26577f(i10);
        }
        return InterfaceC8442a2.c.m34701a(iMo34705e, strMo34709i, m26581j(cVar.mo34703c(), i11, cVar.mo34702b()), cVar.mo34706f(), cVar.mo34712l(), cVar.mo34708h(), iMo34710j, i11, cVar.mo34704d(), i10);
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC8442a2 m26579h(int i10) {
        if (this.f23359e.containsKey(Integer.valueOf(i10))) {
            return this.f23359e.get(Integer.valueOf(i10));
        }
        if (!this.f23357c.mo26583a(i10)) {
            return null;
        }
        InterfaceC8442a2 interfaceC8442a2M26585c = m26585c(this.f23357c.mo26584b(i10), 1, 10);
        this.f23359e.put(Integer.valueOf(i10), interfaceC8442a2M26585c);
        return interfaceC8442a2M26585c;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC8442a2.c m26580i(InterfaceC8442a2.c cVar, int i10) {
        return InterfaceC8442a2.c.m34701a(cVar.mo34705e(), cVar.mo34709i(), i10, cVar.mo34706f(), cVar.mo34712l(), cVar.mo34708h(), cVar.mo34710j(), cVar.mo34702b(), cVar.mo34704d(), cVar.mo34707g());
    }

    /* JADX INFO: renamed from: j */
    public static int m26581j(int i10, int i11, int i12) {
        if (i11 == i12) {
            return i10;
        }
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue());
        if (C5555r1.m25294f("BackupHdrProfileEncoderProfilesProvider")) {
            C5555r1.m25289a("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(iDoubleValue)));
        }
        return iDoubleValue;
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC8442a2.c m26582k(InterfaceC8442a2.c cVar, InterfaceC7845r1.a aVar) {
        InterfaceC7845r1 interfaceC7845r1Mo32300a;
        if (cVar == null || (interfaceC7845r1Mo32300a = aVar.mo32300a(cVar.mo34709i())) == null || !interfaceC7845r1Mo32300a.m32299e(cVar.mo34712l(), cVar.mo34708h())) {
            return null;
        }
        int iMo34703c = cVar.mo34703c();
        int iIntValue = ((Integer) interfaceC7845r1Mo32300a.mo32293g().clamp(Integer.valueOf(iMo34703c))).intValue();
        return iIntValue == iMo34703c ? cVar : m26580i(cVar, iIntValue);
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return this.f23357c.mo26583a(i10) && m26579h(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        return m26579h(i10);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8442a2 m26585c(InterfaceC8442a2 interfaceC8442a2, int i10, int i11) {
        InterfaceC8442a2.c next;
        if (interfaceC8442a2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(interfaceC8442a2.mo26570b());
        Iterator<InterfaceC8442a2.c> it = interfaceC8442a2.mo26570b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.mo34707g() != 0);
        InterfaceC8442a2.c cVarM26582k = m26582k(m26578g(next, i10, i11), this.f23358d);
        if (cVarM26582k != null) {
            arrayList.add(cVarM26582k);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC8442a2.b.m34700h(interfaceC8442a2.mo26569a(), interfaceC8442a2.mo26571e(), interfaceC8442a2.mo26572f(), arrayList);
    }
}

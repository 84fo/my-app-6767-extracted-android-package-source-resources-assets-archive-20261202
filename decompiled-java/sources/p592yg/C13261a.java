package p592yg;

import java.util.Map;
import p013ah.C0179b;
import p013ah.C0180c;
import p013ah.C0184g;
import p531wg.C12583b;
import p622zg.EnumC13851a;
import vg.EnumC12103a;
import vg.EnumC12104b;

/* JADX INFO: renamed from: yg.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13261a {
    /* JADX INFO: renamed from: b */
    public static C12583b m50690b(C0184g c0184g, int i10, int i11, int i12) {
        C0179b c0179bM599a = c0184g.m599a();
        if (c0179bM599a == null) {
            throw new IllegalStateException();
        }
        int iM512e = c0179bM599a.m512e();
        int iM511d = c0179bM599a.m511d();
        int i13 = i12 * 2;
        int i14 = iM512e + i13;
        int i15 = i13 + iM511d;
        int iMax = Math.max(i10, i14);
        int iMax2 = Math.max(i11, i15);
        int iMin = Math.min(iMax / i14, iMax2 / i15);
        int i16 = (iMax - (iM512e * iMin)) / 2;
        int i17 = (iMax2 - (iM511d * iMin)) / 2;
        C12583b c12583b = new C12583b(iMax, iMax2);
        int i18 = 0;
        while (i18 < iM511d) {
            int i19 = 0;
            int i20 = i16;
            while (i19 < iM512e) {
                if (c0179bM599a.m509b(i19, i18) == 1) {
                    c12583b.m48172e(i20, i17, iMin, iMin);
                }
                i19++;
                i20 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return c12583b;
    }

    /* JADX INFO: renamed from: a */
    public C12583b m50691a(String str, EnumC12103a enumC12103a, int i10, int i11, Map<EnumC12104b, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC12103a != EnumC12103a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + enumC12103a);
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        EnumC13851a enumC13851aValueOf = EnumC13851a.L;
        int i12 = 4;
        if (map != null) {
            EnumC12104b enumC12104b = EnumC12104b.ERROR_CORRECTION;
            if (map.containsKey(enumC12104b)) {
                enumC13851aValueOf = EnumC13851a.valueOf(map.get(enumC12104b).toString());
            }
            EnumC12104b enumC12104b2 = EnumC12104b.MARGIN;
            if (map.containsKey(enumC12104b2)) {
                i12 = Integer.parseInt(map.get(enumC12104b2).toString());
            }
        }
        return m50690b(C0180c.m528n(str, enumC13851aValueOf, map), i10, i11, i12);
    }
}

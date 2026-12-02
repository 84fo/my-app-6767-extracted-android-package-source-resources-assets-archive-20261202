package p433s0;

import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8520o0;
import p353p0.C9818a;
import p353p0.C9821c;
import p353p0.C9823e;
import p518w0.C12393d;

/* JADX INFO: renamed from: s0.p */
/* JADX INFO: loaded from: classes.dex */
public class C10868p {

    /* JADX INFO: renamed from: a */
    public final int f40275a;

    /* JADX INFO: renamed from: b */
    public final int f40276b;

    /* JADX INFO: renamed from: c */
    public final Rational f40277c;

    /* JADX INFO: renamed from: d */
    public final boolean f40278d;

    public C10868p(InterfaceC8520o0 interfaceC8520o0, Rational rational) {
        this.f40275a = interfaceC8520o0.mo6201d();
        this.f40276b = interfaceC8520o0.mo25311i();
        this.f40277c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f40278d = z10;
    }

    /* JADX INFO: renamed from: a */
    public static Size m42875a(Size size, int i10, int i11, int i12) {
        return (size == null || !m42877e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    /* JADX INFO: renamed from: b */
    public static Rational m42876b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : C10867o.m42862k(list)) {
            if (C9818a.m39229a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m42877e(int i10, int i11, int i12) {
        int iM39267a = C9821c.m39267a(C9821c.m39268b(i10), i12, 1 == i11);
        return iM39267a == 90 || iM39267a == 270;
    }

    /* JADX INFO: renamed from: c */
    public final Rational m42878c(InterfaceC8490i2 interfaceC8490i2, List<Size> list) {
        if (interfaceC8490i2.m34897A()) {
            return C10867o.m42863n(interfaceC8490i2.m34898C(), this.f40278d);
        }
        Size sizeM42879d = m42879d(interfaceC8490i2);
        if (sizeM42879d != null) {
            return m42876b(sizeM42879d, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Size m42879d(InterfaceC8490i2 interfaceC8490i2) {
        return m42875a(interfaceC8490i2.m34902V(null), interfaceC8490i2.m34899J(0), this.f40276b, this.f40275a);
    }

    /* JADX INFO: renamed from: f */
    public List<Size> m42880f(List<Size> list, InterfaceC8492i4<?> interfaceC8492i4) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new C9823e(true));
        ArrayList arrayList2 = new ArrayList();
        InterfaceC8490i2 interfaceC8490i2 = (InterfaceC8490i2) interfaceC8492i4;
        Size sizeM34904i = interfaceC8490i2.m34904i(null);
        int i10 = 0;
        Size size = (Size) arrayList.get(0);
        if (sizeM34904i == null || C12393d.m47851c(size) < C12393d.m47851c(sizeM34904i)) {
            sizeM34904i = size;
        }
        Size sizeM42879d = m42879d(interfaceC8490i2);
        Size size2 = C12393d.f45578c;
        int iM47851c = C12393d.m47851c(size2);
        if (C12393d.m47851c(sizeM34904i) < iM47851c) {
            size2 = C12393d.f45576a;
        } else if (sizeM42879d != null && C12393d.m47851c(sizeM42879d) < iM47851c) {
            size2 = sizeM42879d;
        }
        int size3 = arrayList.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj = arrayList.get(i11);
            i11++;
            Size size4 = (Size) obj;
            if (C12393d.m47851c(size4) <= C12393d.m47851c(sizeM34904i) && C12393d.m47851c(size4) >= C12393d.m47851c(size2) && !arrayList2.contains(size4)) {
                arrayList2.add(size4);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeM34904i + "\ninitial size list: " + arrayList);
        }
        Rational rationalM42878c = m42878c(interfaceC8490i2, arrayList2);
        if (sizeM42879d == null) {
            sizeM42879d = interfaceC8490i2.m34901R(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalM42878c == null) {
            arrayList3.addAll(arrayList2);
            if (sizeM42879d != null) {
                C10867o.m42866q(arrayList3, sizeM42879d, true);
                return arrayList3;
            }
        } else {
            Map<Rational, List<Size>> mapM42864o = C10867o.m42864o(arrayList2);
            if (sizeM42879d != null) {
                Iterator<Rational> it = mapM42864o.keySet().iterator();
                while (it.hasNext()) {
                    C10867o.m42866q(mapM42864o.get(it.next()), sizeM42879d, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapM42864o.keySet());
            Collections.sort(arrayList4, new C9818a.a(rationalM42878c, this.f40277c));
            int size5 = arrayList4.size();
            while (i10 < size5) {
                Object obj2 = arrayList4.get(i10);
                i10++;
                for (Size size6 : mapM42864o.get((Rational) obj2)) {
                    if (!arrayList3.contains(size6)) {
                        arrayList3.add(size6);
                    }
                }
            }
        }
        return arrayList3;
    }
}

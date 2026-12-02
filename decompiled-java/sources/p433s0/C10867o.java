package p433s0;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p002a1.C0052a;
import p002a1.C0054c;
import p002a1.C0055d;
import p002a1.InterfaceC0053b;
import p144g0.C5555r1;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8520o0;
import p353p0.C9818a;
import p353p0.C9821c;
import p353p0.C9823e;
import p518w0.C12393d;

/* JADX INFO: renamed from: s0.o */
/* JADX INFO: loaded from: classes.dex */
public class C10867o {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8520o0 f40270a;

    /* JADX INFO: renamed from: b */
    public final int f40271b;

    /* JADX INFO: renamed from: c */
    public final int f40272c;

    /* JADX INFO: renamed from: d */
    public final Rational f40273d;

    /* JADX INFO: renamed from: e */
    public final C10868p f40274e;

    public C10867o(InterfaceC8520o0 interfaceC8520o0, Size size) {
        this.f40270a = interfaceC8520o0;
        this.f40271b = interfaceC8520o0.mo6201d();
        this.f40272c = interfaceC8520o0.mo25311i();
        Rational rationalM42870h = size != null ? m42870h(size) : m42871i(interfaceC8520o0);
        this.f40273d = rationalM42870h;
        this.f40274e = new C10868p(interfaceC8520o0, rationalM42870h);
    }

    /* JADX INFO: renamed from: a */
    public static LinkedHashMap<Rational, List<Size>> m42856a(List<Size> list, C0052a c0052a, Rational rational) {
        return m42857b(m42864o(list), c0052a, rational);
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashMap<Rational, List<Size>> m42857b(Map<Rational, List<Size>> map, C0052a c0052a, Rational rational) {
        int i10 = 0;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational rationalM42863n = m42863n(c0052a.m109b(), z10);
        if (c0052a.m108a() == 0) {
            Rational rationalM42863n2 = m42863n(c0052a.m109b(), z10);
            ArrayList arrayList = new ArrayList(map.keySet());
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                Rational rational2 = (Rational) obj;
                if (!rational2.equals(rationalM42863n2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(map.keySet());
        Collections.sort(arrayList2, new C9818a.a(rationalM42863n, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            Rational rational3 = (Rational) obj2;
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public static void m42858d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int iM47851c = C12393d.m47851c(size);
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = linkedHashMap.get(it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (C12393d.m47851c(size2) <= iM47851c) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<Size> m42859e(List<Size> list, InterfaceC0053b interfaceC0053b, int i10, int i11, int i12) {
        if (interfaceC0053b == null) {
            return list;
        }
        List<Size> listMo110a = interfaceC0053b.mo110a(new ArrayList(list), C9821c.m39267a(C9821c.m39268b(i10), i11, i12 == 1));
        if (list.containsAll(listMo110a)) {
            return listMo110a;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    /* JADX INFO: renamed from: f */
    public static void m42860f(LinkedHashMap<Rational, List<Size>> linkedHashMap, C0055d c0055d) {
        if (c0055d == null) {
            return;
        }
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            m42861g(linkedHashMap.get(it.next()), c0055d);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m42861g(List<Size> list, C0055d c0055d) {
        if (list.isEmpty()) {
            return;
        }
        int iM122b = c0055d.m122b();
        if (c0055d.equals(C0055d.f110c)) {
            return;
        }
        Size sizeM121a = c0055d.m121a();
        if (iM122b == 0) {
            m42868s(list, sizeM121a);
            return;
        }
        if (iM122b == 1) {
            m42866q(list, sizeM121a, true);
            return;
        }
        if (iM122b == 2) {
            m42866q(list, sizeM121a, false);
        } else if (iM122b == 3) {
            m42867r(list, sizeM121a, true);
        } else {
            if (iM122b != 4) {
                return;
            }
            m42867r(list, sizeM121a, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static List<Rational> m42862k(List<Size> list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C9818a.f36961a);
        arrayList.add(C9818a.f36963c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                int size2 = arrayList.size();
                int i10 = 0;
                do {
                    if (i10 >= size2) {
                        arrayList.add(rational);
                        break;
                    }
                    obj = arrayList.get(i10);
                    i10++;
                } while (!C9818a.m39229a(size, (Rational) obj));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static Rational m42863n(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        if (i10 == 0) {
            return z10 ? C9818a.f36961a : C9818a.f36962b;
        }
        if (i10 == 1) {
            return z10 ? C9818a.f36963c : C9818a.f36964d;
        }
        C5555r1.m25291c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Map<Rational, List<Size>> m42864o(List<Size> list) {
        HashMap map = new HashMap();
        Iterator<Rational> it = m42862k(list).iterator();
        while (it.hasNext()) {
            map.put(it.next(), new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational : map.keySet()) {
                if (C9818a.m39229a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p */
    public static List<Size> m42865p(C0054c c0054c, List<Size> list, Size size, int i10, Rational rational, int i11, int i12) {
        LinkedHashMap<Rational, List<Size>> linkedHashMapM42856a = m42856a(list, c0054c.m112b(), rational);
        if (size != null) {
            m42858d(linkedHashMapM42856a, size);
        }
        m42860f(linkedHashMapM42856a, c0054c.m114d());
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMapM42856a.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return m42859e(arrayList, c0054c.m113c(), i10, i11, i12);
    }

    /* JADX INFO: renamed from: q */
    public static void m42866q(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m42867r(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m42868s(List<Size> list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<Size> m42869c(List<Size> list, C0054c c0054c, int i10) {
        if (c0054c.m111a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f40270a.mo34761j(i10));
        Collections.sort(arrayList, new C9823e(true));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final Rational m42870h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: i */
    public final Rational m42871i(InterfaceC8520o0 interfaceC8520o0) {
        List<Size> listMo34764m = interfaceC8520o0.mo34764m(Barcode.FORMAT_QR_CODE);
        if (listMo34764m.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listMo34764m, new C9823e());
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: j */
    public final List<Size> m42872j(List<Pair<Integer, Size[]>> list, int i10) {
        List<Size> listM42873l = m42873l(list, i10);
        if (listM42873l == null) {
            listM42873l = this.f40270a.mo34764m(i10);
        }
        ArrayList arrayList = new ArrayList(listM42873l);
        Collections.sort(arrayList, new C9823e(true));
        if (arrayList.isEmpty()) {
            C5555r1.m25300l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + ".");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final List<Size> m42873l(List<Pair<Integer, Size[]>> list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    /* JADX INFO: renamed from: m */
    public List<Size> m42874m(InterfaceC8492i4<?> interfaceC8492i4) {
        InterfaceC8490i2 interfaceC8490i2 = (InterfaceC8490i2) interfaceC8492i4;
        List<Size> listM34900N = interfaceC8490i2.m34900N(null);
        if (listM34900N != null) {
            return listM34900N;
        }
        C0054c c0054cM34907q = interfaceC8490i2.m34907q(null);
        List<Size> listM42872j = m42872j(interfaceC8490i2.m34905l(null), interfaceC8492i4.mo25495p());
        if (c0054cM34907q == null) {
            return this.f40274e.m42880f(listM42872j, interfaceC8492i4);
        }
        Size sizeM34904i = ((InterfaceC8490i2) interfaceC8492i4).m34904i(null);
        int iM34899J = interfaceC8490i2.m34899J(0);
        if (!interfaceC8492i4.m34922d0(false)) {
            listM42872j = m42869c(listM42872j, c0054cM34907q, interfaceC8492i4.mo25495p());
        }
        List<Size> list = listM42872j;
        C5555r1.m25289a("SupportedOutputSizesCollector", "useCaseConfig = " + interfaceC8492i4 + ", candidateSizes = " + list);
        return m42865p(interfaceC8490i2.m34906m(), list, sizeM34904i, iM34899J, this.f40273d, this.f40271b, this.f40272c);
    }
}

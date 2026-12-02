package p021b1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p002a1.C0054c;
import p144g0.C5555r1;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8562w2;
import p353p0.C9818a;
import p353p0.C9819a0;
import p353p0.C9823e;
import p433s0.C10867o;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: loaded from: classes.dex */
public class C1086c {

    /* JADX INFO: renamed from: h */
    public static final double f4493h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a */
    public final Size f4494a;

    /* JADX INFO: renamed from: b */
    public final Rational f4495b;

    /* JADX INFO: renamed from: c */
    public final Rational f4496c;

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC8492i4<?>> f4497d;

    /* JADX INFO: renamed from: e */
    public final C10867o f4498e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8520o0 f4499f;

    /* JADX INFO: renamed from: g */
    public final Map<InterfaceC8492i4<?>, List<Size>> f4500g;

    /* JADX INFO: renamed from: b1.c$a */
    public static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a */
        public final Rational f4501a;

        /* JADX INFO: renamed from: b */
        public final boolean f4502b;

        public a(Rational rational, boolean z10) {
            this.f4501a = rational;
            this.f4502b = z10;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fM6060c = C1086c.m6060c(rational, this.f4501a);
            float fM6060c2 = C1086c.m6060c(rational2, this.f4501a);
            return this.f4502b ? Float.compare(fM6060c2, fM6060c) : Float.compare(fM6060c, fM6060c2);
        }
    }

    public C1086c(InterfaceC8525p0 interfaceC8525p0, Set<InterfaceC8492i4<?>> set) {
        this(C9819a0.m39250m(interfaceC8525p0.mo6150k().mo34760h()), interfaceC8525p0.mo6150k(), set);
    }

    /* JADX INFO: renamed from: A */
    public static boolean m6053A(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (!m6071y(it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static List<Size> m6054E(List<Size> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    /* JADX INFO: renamed from: F */
    public static Rect m6055F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    /* JADX INFO: renamed from: M */
    public static void m6056M(List<Size> list) {
        Collections.sort(list, new C9823e(true));
    }

    /* JADX INFO: renamed from: N */
    public static Rational m6057N(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: O */
    public static Rational m6058O(Size size) {
        Rational rational = C9818a.f36961a;
        if (C9818a.m39229a(size, rational)) {
            return rational;
        }
        Rational rational2 = C9818a.f36963c;
        return C9818a.m39229a(size, rational2) ? rational2 : m6057N(size);
    }

    /* JADX INFO: renamed from: c */
    public static float m6060c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    /* JADX INFO: renamed from: e */
    public static List<Size> m6061e(List<Size> list) {
        Rational rationalM6057N;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it = map.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    rationalM6057N = null;
                    break;
                }
                rationalM6057N = (Rational) it.next();
            } while (!C9818a.m39229a(size, rationalM6057N));
            if (rationalM6057N != null) {
                Size size2 = (Size) map.get(rationalM6057N);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM6057N = m6057N(size);
            }
            arrayList.add(size);
            map.put(rationalM6057N, size);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static List<Size> m6062f(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (m6053A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<Size> m6063g(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (C9818a.m39229a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static Rational m6064h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f4493h ? C9818a.f36963c : C9818a.f36961a;
    }

    /* JADX INFO: renamed from: k */
    public static Rect m6065k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM6057N = m6057N(size);
        if (rational.floatValue() == rationalM6057N.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalM6057N.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rational.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rational.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    /* JADX INFO: renamed from: m */
    public static Rect m6066m(Size size, Size size2) {
        return m6065k(m6057N(size2), size);
    }

    /* JADX INFO: renamed from: n */
    public static Rational m6067n(Rational rational) {
        Rational rational2 = C9818a.f36961a;
        if (rational.equals(rational2)) {
            return C9818a.f36963c;
        }
        if (rational.equals(C9818a.f36963c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    /* JADX INFO: renamed from: p */
    public static List<Size> m6068p(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listM6054E = m6054E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listM6054E) {
            if (m6072z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static Rational m6069u(Size size) {
        Rational rationalM6064h = m6064h(size);
        C5555r1.m25289a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalM6064h + ".");
        return rationalM6064h;
    }

    /* JADX INFO: renamed from: w */
    public static List<Size> m6070w(List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m6071y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    /* JADX INFO: renamed from: z */
    public static boolean m6072z(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (m6071y(it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6073B(Rational rational, Size size) {
        if (this.f4495b.equals(rational) || C9818a.m39229a(size, rational)) {
            return false;
        }
        return m6082b(this.f4495b.floatValue(), rational.floatValue(), m6058O(size).floatValue());
    }

    /* JADX INFO: renamed from: C */
    public final boolean m6074C(Size size, Size size2) {
        return m6073B(m6058O(size), size2);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6075D() {
        Iterator<Size> it = m6086l().iterator();
        while (it.hasNext()) {
            if (!C9818a.m39229a(it.next(), this.f4496c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final List<Size> m6076G(List<Size> list, boolean z10) {
        Map<Rational, List<Size>> mapM6093x = m6093x(list);
        ArrayList arrayList = new ArrayList(mapM6093x.keySet());
        m6081L(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Rational rational = (Rational) obj;
            if (!rational.equals(C9818a.f36963c) && !rational.equals(C9818a.f36961a)) {
                List<Size> list2 = mapM6093x.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(m6078I(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: H */
    public final List<Size> m6077H(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (m6075D()) {
            arrayList.addAll(m6078I(this.f4495b, list, false));
        }
        int size = arrayList.size();
        if (m6080K()) {
            size = 0;
        }
        arrayList.addAll(size, m6078I(this.f4496c, list, false));
        arrayList.addAll(m6076G(list, false));
        if (arrayList.isEmpty()) {
            C5555r1.m25300l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(m6076G(list, true));
        }
        C5555r1.m25289a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public final List<Size> m6078I(Rational rational, List<Size> list, boolean z10) {
        List<Size> listM6063g = m6063g(rational, list);
        m6056M(listM6063g);
        HashSet hashSet = new HashSet(listM6063g);
        Iterator<InterfaceC8492i4<?>> it = this.f4497d.iterator();
        while (it.hasNext()) {
            List<Size> listM6092v = m6092v(it.next());
            if (!z10) {
                listM6092v = m6083d(rational, listM6092v);
            }
            if (listM6092v.isEmpty()) {
                return new ArrayList();
            }
            listM6063g = m6062f(listM6092v, listM6063g);
            hashSet.retainAll(m6068p(listM6092v, listM6063g));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listM6063g) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m6079J() {
        boolean z10;
        C0054c c0054cM34907q;
        Iterator<InterfaceC8492i4<?>> it = this.f4497d.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC8492i4<?> next = it.next();
            if (!next.m34922d0(false) && (next instanceof InterfaceC8490i2) && (c0054cM34907q = ((InterfaceC8490i2) next).m34907q(null)) != null) {
                z10 = true;
                if (c0054cM34907q.m111a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m6080K() {
        if (this.f4497d.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC8492i4<?>> it = this.f4497d.iterator();
        while (it.hasNext()) {
            Iterator<Size> it2 = m6092v(it.next()).iterator();
            boolean z10 = false;
            boolean z11 = false;
            while (it2.hasNext()) {
                boolean zM39229a = C9818a.m39229a(it2.next(), this.f4496c);
                if (zM39229a) {
                    z10 = true;
                }
                if (z11 && zM39229a) {
                    return false;
                }
                if (!zM39229a) {
                    z11 = true;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final void m6081L(List<Rational> list) {
        Collections.sort(list, new a(m6057N(this.f4494a), true));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6082b(float f10, float f11, float f12) {
        if (f10 != f11 && f11 != f12) {
            if (f10 > f11) {
                return f11 < f12;
            }
            if (f11 > f12) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final List<Size> m6083d(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!m6073B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final List<Size> m6084i() {
        return this.f4499f.mo34761j(34);
    }

    /* JADX INFO: renamed from: j */
    public final List<Size> m6085j() {
        return this.f4499f.mo34764m(34);
    }

    /* JADX INFO: renamed from: l */
    public final Set<Size> m6086l() {
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC8492i4<?>> it = this.f4497d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m6092v(it.next()));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: o */
    public List<Size> m6087o(InterfaceC8562w2 interfaceC8562w2) {
        List<Size> listM6085j = m6085j();
        if (m6079J()) {
            ArrayList arrayList = new ArrayList(listM6085j);
            arrayList.addAll(m6084i());
            listM6085j = arrayList;
        }
        List list = (List) interfaceC8562w2.mo34744h(InterfaceC8490i2.f32451t, null);
        if (list != null) {
            listM6085j = m6070w(list);
        }
        return m6077H(listM6085j);
    }

    /* JADX INFO: renamed from: q */
    public Size m6088q(Size size, InterfaceC8492i4<?> interfaceC8492i4) {
        List<Size> listM6092v = m6092v(interfaceC8492i4);
        for (Size size2 : listM6092v) {
            if (!m6074C(size, size2) && !m6071y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listM6092v) {
            if (!m6071y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: r */
    public PreferredChildSize m6089r(InterfaceC8492i4<?> interfaceC8492i4, Rect rect, int i10, boolean z10) {
        boolean z11;
        if (C9819a0.m39246i(i10)) {
            rect = m6055F(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        PreferredChildSize preferredChildSizeM6091t = m6091t(rect, interfaceC8492i4, z10);
        return z11 ? new PreferredChildSize(m6055F(preferredChildSizeM6091t.getCropRectBeforeScaling()), C9819a0.m39252o(preferredChildSizeM6091t.getChildSizeToScale()), preferredChildSizeM6091t.getOriginalSelectedChildSize()) : preferredChildSizeM6091t;
    }

    /* JADX INFO: renamed from: s */
    public Pair<Size, Size> m6090s(Size size, InterfaceC8492i4<?> interfaceC8492i4) {
        for (Size size2 : m6092v(interfaceC8492i4)) {
            Size sizeM39250m = C9819a0.m39250m(m6066m(size2, size));
            if (!m6071y(sizeM39250m, size)) {
                return Pair.create(size2, sizeM39250m);
            }
        }
        return Pair.create(size, size);
    }

    /* JADX INFO: renamed from: t */
    public final PreferredChildSize m6091t(Rect rect, InterfaceC8492i4<?> interfaceC8492i4, boolean z10) {
        Size sizeM6088q;
        Size size;
        if (z10) {
            Pair<Size, Size> pairM6090s = m6090s(C9819a0.m39250m(rect), interfaceC8492i4);
            sizeM6088q = (Size) pairM6090s.first;
            size = (Size) pairM6090s.second;
        } else {
            Size sizeM39250m = C9819a0.m39250m(rect);
            sizeM6088q = m6088q(sizeM39250m, interfaceC8492i4);
            rect = m6066m(sizeM39250m, sizeM6088q);
            size = sizeM6088q;
        }
        return new PreferredChildSize(rect, size, sizeM6088q);
    }

    /* JADX INFO: renamed from: v */
    public final List<Size> m6092v(InterfaceC8492i4<?> interfaceC8492i4) {
        if (!this.f4497d.contains(interfaceC8492i4)) {
            throw new IllegalArgumentException("Invalid child config: " + interfaceC8492i4);
        }
        if (this.f4500g.containsKey(interfaceC8492i4)) {
            List<Size> list = this.f4500g.get(interfaceC8492i4);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listM6061e = m6061e(this.f4498e.m42874m(interfaceC8492i4));
        this.f4500g.put(interfaceC8492i4, listM6061e);
        return listM6061e;
    }

    /* JADX INFO: renamed from: x */
    public final Map<Rational, List<Size>> m6093x(List<Size> list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = C9818a.f36961a;
        map.put(rational, new ArrayList());
        Rational rational2 = C9818a.f36963c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                int size2 = arrayList2.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size2) {
                        arrayList = null;
                        break;
                    }
                    Object obj = arrayList2.get(i10);
                    i10++;
                    Rational rational3 = (Rational) obj;
                    if (C9818a.m39229a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM6057N = m6057N(size);
                    arrayList2.add(rationalM6057N);
                    map.put(rationalM6057N, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    public C1086c(Size size, InterfaceC8520o0 interfaceC8520o0, Set<InterfaceC8492i4<?>> set) {
        this(size, interfaceC8520o0, set, new C10867o(interfaceC8520o0, size));
    }

    public C1086c(Size size, InterfaceC8520o0 interfaceC8520o0, Set<InterfaceC8492i4<?>> set, C10867o c10867o) {
        this.f4500g = new HashMap();
        this.f4494a = size;
        Rational rationalM6069u = m6069u(size);
        this.f4495b = rationalM6069u;
        this.f4496c = m6067n(rationalM6069u);
        this.f4499f = interfaceC8520o0;
        this.f4497d = set;
        this.f4498e = c10867o;
    }
}

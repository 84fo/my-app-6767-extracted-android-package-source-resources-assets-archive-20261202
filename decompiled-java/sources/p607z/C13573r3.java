package p607z;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p001a0.C0008c0;
import p020b0.C1071c;
import p020b0.C1073e;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p297n0.AbstractC8475g;
import p297n0.InterfaceC8492i4;
import p549x2.C12778g;

/* JADX INFO: renamed from: z.r3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13573r3 {

    /* JADX INFO: renamed from: a */
    public final C0008c0 f49460a;

    /* JADX INFO: renamed from: b */
    public final C1073e f49461b;

    /* JADX INFO: renamed from: c */
    public final boolean f49462c;

    /* JADX INFO: renamed from: z.r3$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C5526k0 m51604a(C0008c0 c0008c0) {
            Long l10 = (Long) c0008c0.m9a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return C1071c.m5992b(l10.longValue());
            }
            return null;
        }
    }

    public C13573r3(C0008c0 c0008c0) {
        this.f49460a = c0008c0;
        this.f49461b = C1073e.m5994a(c0008c0);
        int[] iArr = (int[]) c0008c0.m9a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 18) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f49462c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51594a(C5526k0 c5526k0, C5526k0 c5526k1) {
        C12778g.m48590j(c5526k1.m25247e(), "Fully specified range is not actually fully specified.");
        if (c5526k0.m25245b() == 2 && c5526k1.m25245b() == 1) {
            return false;
        }
        if (c5526k0.m25245b() == 2 || c5526k0.m25245b() == 0 || c5526k0.m25245b() == c5526k1.m25245b()) {
            return c5526k0.m25244a() == 0 || c5526k0.m25244a() == c5526k1.m25244a();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m51595b(C5526k0 c5526k0, C5526k0 c5526k1, Set<C5526k0> set) {
        if (set.contains(c5526k1)) {
            return m51594a(c5526k0, c5526k1);
        }
        C5555r1.m25289a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", c5526k0, c5526k1));
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static C5526k0 m51596c(C5526k0 c5526k0, Collection<C5526k0> collection, Set<C5526k0> set) {
        if (c5526k0.m25245b() == 1) {
            return null;
        }
        for (C5526k0 c5526k1 : collection) {
            C12778g.m48588h(c5526k1, "Fully specified DynamicRange cannot be null.");
            int iM25245b = c5526k1.m25245b();
            C12778g.m48590j(c5526k1.m25247e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iM25245b != 1 && m51595b(c5526k0, c5526k1, set)) {
                return c5526k1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m51597e(C5526k0 c5526k0) {
        return Objects.equals(c5526k0, C5526k0.f21668c);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m51598f(C5526k0 c5526k0) {
        if (c5526k0.m25245b() == 2) {
            return true;
        }
        if (c5526k0.m25245b() == 0 || c5526k0.m25244a() != 0) {
            return c5526k0.m25245b() == 0 && c5526k0.m25244a() != 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static void m51599j(Set<C5526k0> set, C5526k0 c5526k0, C1073e c1073e) {
        C12778g.m48590j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<C5526k0> setM5996b = c1073e.m5996b(c5526k0);
        if (setM5996b.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setM5996b);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", c5526k0, TextUtils.join("\n  ", setM5996b), TextUtils.join("\n  ", hashSet)));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m51600d() {
        return this.f49462c;
    }

    /* JADX INFO: renamed from: g */
    public Map<InterfaceC8492i4<?>, C5526k0> m51601g(List<AbstractC8475g> list, List<InterfaceC8492i4<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<AbstractC8475g> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().mo34810c());
        }
        Set<C5526k0> setM5997c = this.f49461b.m5997c();
        HashSet hashSet = new HashSet(setM5997c);
        Iterator<C5526k0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            m51599j(hashSet, it2.next(), this.f49461b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            InterfaceC8492i4<?> interfaceC8492i4 = list2.get(it3.next().intValue());
            C5526k0 c5526k0M34857M = interfaceC8492i4.m34857M();
            if (m51597e(c5526k0M34857M)) {
                arrayList3.add(interfaceC8492i4);
            } else if (m51598f(c5526k0M34857M)) {
                arrayList2.add(interfaceC8492i4);
            } else {
                arrayList.add(interfaceC8492i4);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        int size = arrayList4.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList4.get(i10);
            i10++;
            InterfaceC8492i4<?> interfaceC8492i5 = (InterfaceC8492i4) obj;
            C5526k0 c5526k0M51603i = m51603i(setM5997c, linkedHashSet, linkedHashSet2, interfaceC8492i5, hashSet);
            map.put(interfaceC8492i5, c5526k0M51603i);
            if (!linkedHashSet.contains(c5526k0M51603i)) {
                linkedHashSet2.add(c5526k0M51603i);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: h */
    public final C5526k0 m51602h(C5526k0 c5526k0, Set<C5526k0> set, Set<C5526k0> set2, Set<C5526k0> set3, String str) {
        C5526k0 c5526k0M51604a;
        if (c5526k0.m25247e()) {
            if (set.contains(c5526k0)) {
                return c5526k0;
            }
            return null;
        }
        int iM25245b = c5526k0.m25245b();
        int iM25244a = c5526k0.m25244a();
        if (iM25245b == 1 && iM25244a == 0) {
            C5526k0 c5526k1 = C5526k0.f21669d;
            if (set.contains(c5526k1)) {
                return c5526k1;
            }
            return null;
        }
        C5526k0 c5526k0M51596c = m51596c(c5526k0, set2, set);
        if (c5526k0M51596c != null) {
            C5555r1.m25289a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, c5526k0, c5526k0M51596c));
            return c5526k0M51596c;
        }
        C5526k0 c5526k0M51596c2 = m51596c(c5526k0, set3, set);
        if (c5526k0M51596c2 != null) {
            C5555r1.m25289a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, c5526k0, c5526k0M51596c2));
            return c5526k0M51596c2;
        }
        C5526k0 c5526k2 = C5526k0.f21669d;
        if (m51595b(c5526k0, c5526k2, set)) {
            C5555r1.m25289a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, c5526k0, c5526k2));
            return c5526k2;
        }
        if (iM25245b == 2 && (iM25244a == 10 || iM25244a == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                c5526k0M51604a = a.m51604a(this.f49460a);
                if (c5526k0M51604a != null) {
                    linkedHashSet.add(c5526k0M51604a);
                }
            } else {
                c5526k0M51604a = null;
            }
            linkedHashSet.add(C5526k0.f21671f);
            C5526k0 c5526k0M51596c3 = m51596c(c5526k0, linkedHashSet, set);
            if (c5526k0M51596c3 != null) {
                C5555r1.m25289a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, c5526k0M51596c3.equals(c5526k0M51604a) ? "recommended" : "required", c5526k0, c5526k0M51596c3));
                return c5526k0M51596c3;
            }
        }
        for (C5526k0 c5526k3 : set) {
            C12778g.m48590j(c5526k3.m25247e(), "Candidate dynamic range must be fully specified.");
            if (!c5526k3.equals(C5526k0.f21669d) && m51594a(c5526k0, c5526k3)) {
                C5555r1.m25289a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, c5526k0, c5526k3));
                return c5526k3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final C5526k0 m51603i(Set<C5526k0> set, Set<C5526k0> set2, Set<C5526k0> set3, InterfaceC8492i4<?> interfaceC8492i4, Set<C5526k0> set4) {
        C5526k0 c5526k0M34857M = interfaceC8492i4.m34857M();
        C5526k0 c5526k0M51602h = m51602h(c5526k0M34857M, set4, set2, set3, interfaceC8492i4.m42881a0());
        if (c5526k0M51602h == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", interfaceC8492i4.m42881a0(), c5526k0M34857M, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        m51599j(set4, c5526k0M51602h, this.f49461b);
        return c5526k0M51602h;
    }
}

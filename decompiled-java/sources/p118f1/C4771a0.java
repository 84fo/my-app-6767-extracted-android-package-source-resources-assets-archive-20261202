package p118f1;

import android.annotation.SuppressLint;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p160h1.AbstractC6082i;
import p549x2.C12778g;

/* JADX INFO: renamed from: f1.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4771a0 {

    /* JADX INFO: renamed from: a */
    public final List<C4842x> f19120a;

    /* JADX INFO: renamed from: b */
    public final C4818p f19121b;

    public C4771a0(List<C4842x> list, C4818p c4818p) {
        C12778g.m48582b((list.isEmpty() && c4818p == C4818p.f19253a) ? false : true, "No preferred quality and fallback strategy.");
        this.f19120a = Collections.unmodifiableList(new ArrayList(list));
        this.f19121b = c4818p;
    }

    /* JADX INFO: renamed from: b */
    public static void m22628b(C4842x c4842x) {
        C12778g.m48582b(C4842x.m22991a(c4842x), "Invalid quality: " + c4842x);
    }

    /* JADX INFO: renamed from: c */
    public static void m22629c(List<C4842x> list) {
        for (C4842x c4842x : list) {
            C12778g.m48582b(C4842x.m22991a(c4842x), "qualities contain invalid quality: " + c4842x);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C4771a0 m22630d(C4842x c4842x, C4818p c4818p) {
        C12778g.m48588h(c4842x, "quality cannot be null");
        C12778g.m48588h(c4818p, "fallbackStrategy cannot be null");
        m22628b(c4842x);
        return new C4771a0(Collections.singletonList(c4842x), c4818p);
    }

    /* JADX INFO: renamed from: e */
    public static C4771a0 m22631e(List<C4842x> list, C4818p c4818p) {
        C12778g.m48588h(list, "qualities cannot be null");
        C12778g.m48588h(c4818p, "fallbackStrategy cannot be null");
        C12778g.m48582b(!list.isEmpty(), "qualities cannot be empty");
        m22629c(list);
        return new C4771a0(list, c4818p);
    }

    /* JADX INFO: renamed from: g */
    public static Size m22632g(AbstractC6082i abstractC6082i) {
        return abstractC6082i.mo26574k().m34711k();
    }

    /* JADX INFO: renamed from: h */
    public static Map<C4842x, Size> m22633h(InterfaceC4796h1 interfaceC4796h1, C5526k0 c5526k0) {
        HashMap map = new HashMap();
        for (C4842x c4842x : interfaceC4796h1.mo22678e(c5526k0)) {
            AbstractC6082i abstractC6082iMo22677d = interfaceC4796h1.mo22677d(c4842x, c5526k0);
            Objects.requireNonNull(abstractC6082iMo22677d);
            map.put(c4842x, m22632g(abstractC6082iMo22677d));
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m22634a(List<C4842x> list, Set<C4842x> set) {
        if (list.isEmpty() || set.containsAll(list)) {
            return;
        }
        C5555r1.m25289a("QualitySelector", "Select quality by fallbackStrategy = " + this.f19121b);
        C4818p c4818p = this.f19121b;
        if (c4818p == C4818p.f19253a) {
            return;
        }
        C12778g.m48590j(c4818p instanceof C4818p.b, "Currently only support type RuleStrategy");
        C4818p.b bVar = (C4818p.b) this.f19121b;
        List<C4842x> listM22992b = C4842x.m22992b();
        C4842x c4842xMo22681c = bVar.mo22681c() == C4842x.f19464f ? listM22992b.get(0) : bVar.mo22681c() == C4842x.f19463e ? listM22992b.get(listM22992b.size() - 1) : bVar.mo22681c();
        C12778g.m48589i(listM22992b.indexOf(c4842xMo22681c) != -1);
        ArrayList arrayList = new ArrayList();
        for (int i10 = r4 - 1; i10 >= 0; i10--) {
            C4842x c4842x = listM22992b.get(i10);
            if (list.contains(c4842x)) {
                arrayList.add(c4842x);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = r4 + 1; i11 < listM22992b.size(); i11++) {
            C4842x c4842x2 = listM22992b.get(i11);
            if (list.contains(c4842x2)) {
                arrayList2.add(c4842x2);
            }
        }
        C5555r1.m25289a("QualitySelector", "sizeSortedQualities = " + listM22992b + ", fallback quality = " + c4842xMo22681c + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
        int iMo22682d = bVar.mo22682d();
        if (iMo22682d != 0) {
            if (iMo22682d == 1) {
                set.addAll(arrayList);
                set.addAll(arrayList2);
                return;
            }
            if (iMo22682d == 2) {
                set.addAll(arrayList);
                return;
            }
            if (iMo22682d != 3) {
                if (iMo22682d == 4) {
                    set.addAll(arrayList2);
                    return;
                }
                throw new AssertionError("Unhandled fallback strategy: " + this.f19121b);
            }
            set.addAll(arrayList2);
            set.addAll(arrayList);
        }
    }

    @SuppressLint({"UsesNonDefaultVisibleForTesting"})
    /* JADX INFO: renamed from: f */
    public List<C4842x> m22635f(List<C4842x> list) {
        if (list.isEmpty()) {
            C5555r1.m25300l("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        C5555r1.m25289a("QualitySelector", "supportedQualities = " + list);
        Set<C4842x> linkedHashSet = new LinkedHashSet<>();
        for (C4842x c4842x : this.f19120a) {
            if (c4842x == C4842x.f19464f) {
                linkedHashSet.addAll(list);
                break;
            }
            if (c4842x == C4842x.f19463e) {
                ArrayList arrayList = new ArrayList(list);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (list.contains(c4842x)) {
                linkedHashSet.add(c4842x);
            } else {
                C5555r1.m25300l("QualitySelector", "quality is not supported and will be ignored: " + c4842x);
            }
        }
        m22634a(list, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    public String toString() {
        return "QualitySelector{preferredQualities=" + this.f19120a + ", fallbackStrategy=" + this.f19121b + "}";
    }
}

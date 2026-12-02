package p144g0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p297n0.C8512m2;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C5569v {

    /* JADX INFO: renamed from: c */
    public static final C5569v f21756c = new a().m25362b(0).m25361a();

    /* JADX INFO: renamed from: d */
    public static final C5569v f21757d = new a().m25362b(1).m25361a();

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet<InterfaceC5553r> f21758a;

    /* JADX INFO: renamed from: b */
    public final String f21759b;

    /* JADX INFO: renamed from: g0.v$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final LinkedHashSet<InterfaceC5553r> f21760a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b */
        public String f21761b;

        /* JADX INFO: renamed from: a */
        public C5569v m25361a() {
            return new C5569v(this.f21760a, this.f21761b);
        }

        /* JADX INFO: renamed from: b */
        public a m25362b(int i10) {
            C12778g.m48590j(i10 != -1, "The specified lens facing is invalid.");
            this.f21760a.add(new C8512m2(i10));
            return this;
        }
    }

    public C5569v(LinkedHashSet<InterfaceC5553r> linkedHashSet, String str) {
        this.f21758a = linkedHashSet;
        this.f21759b = str;
    }

    /* JADX INFO: renamed from: a */
    public LinkedHashSet<InterfaceC8525p0> m25354a(LinkedHashSet<InterfaceC8525p0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC8525p0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo18611d());
        }
        List<InterfaceC5561t> listM25355b = m25355b(arrayList);
        LinkedHashSet<InterfaceC8525p0> linkedHashSet2 = new LinkedHashSet<>();
        for (InterfaceC8525p0 interfaceC8525p0 : linkedHashSet) {
            if (listM25355b.contains(interfaceC8525p0.mo18611d())) {
                linkedHashSet2.add(interfaceC8525p0);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC5561t> m25355b(List<InterfaceC5561t> list) {
        List<InterfaceC5561t> arrayList = new ArrayList<>(list);
        Iterator<InterfaceC5553r> it = this.f21758a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().mo25288b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public LinkedHashSet<InterfaceC5553r> m25356c() {
        return this.f21758a;
    }

    /* JADX INFO: renamed from: d */
    public Integer m25357d() {
        Integer num = null;
        for (InterfaceC5553r interfaceC5553r : this.f21758a) {
            if (interfaceC5553r instanceof C8512m2) {
                Integer numValueOf = Integer.valueOf(((C8512m2) interfaceC5553r).m34995c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: e */
    public final String m25358e(Set<InterfaceC8525p0> set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cams:");
        sb2.append(set.size());
        Iterator<InterfaceC8525p0> it = set.iterator();
        while (it.hasNext()) {
            InterfaceC8520o0 interfaceC8520o0Mo6150k = it.next().mo6150k();
            sb2.append(String.format(" Id:%s  Lens:%s", interfaceC8520o0Mo6150k.mo6202e(), Integer.valueOf(interfaceC8520o0Mo6150k.mo25311i())));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m25359f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("PhyId:%s  Filters:%s", this.f21759b, Integer.valueOf(this.f21758a.size())));
        for (InterfaceC5553r interfaceC5553r : this.f21758a) {
            sb2.append(" Id:");
            sb2.append(interfaceC5553r.m25287a());
            if (interfaceC5553r instanceof C8512m2) {
                sb2.append(" LensFilter:");
                sb2.append(((C8512m2) interfaceC5553r).m34995c());
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC8525p0 m25360g(LinkedHashSet<InterfaceC8525p0> linkedHashSet) {
        Iterator<InterfaceC8525p0> it = m25354a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException(String.format("No available camera can be found. %s %s", m25358e(linkedHashSet), m25359f()));
    }
}

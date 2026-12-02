package p331ob;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1878cf;
import com.google.android.gms.internal.measurement.C1926f6;
import com.google.android.gms.internal.measurement.C1945g6;
import com.google.android.gms.internal.measurement.C1984i7;
import com.google.android.gms.internal.measurement.C2002j7;
import com.google.android.gms.internal.measurement.C2021k7;
import com.google.android.gms.internal.measurement.C2040l7;
import com.google.android.gms.internal.measurement.C2112p6;
import com.google.android.gms.internal.measurement.C2130q6;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p519w1.C12396a;

/* JADX INFO: renamed from: ob.pf */
/* JADX INFO: loaded from: classes.dex */
public final class C9473pf {

    /* JADX INFO: renamed from: a */
    public String f35835a;

    /* JADX INFO: renamed from: b */
    public boolean f35836b;

    /* JADX INFO: renamed from: c */
    public C2002j7 f35837c;

    /* JADX INFO: renamed from: d */
    public BitSet f35838d;

    /* JADX INFO: renamed from: e */
    public BitSet f35839e;

    /* JADX INFO: renamed from: f */
    public Map f35840f;

    /* JADX INFO: renamed from: g */
    public Map f35841g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9271e f35842h;

    public /* synthetic */ C9473pf(C9271e c9271e, String str, C2002j7 c2002j7, BitSet bitSet, BitSet bitSet2, Map map, Map map2, byte[] bArr) {
        Objects.requireNonNull(c9271e);
        this.f35842h = c9271e;
        this.f35835a = str;
        this.f35838d = bitSet;
        this.f35839e = bitSet2;
        this.f35840f = map;
        this.f35841g = new C12396a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f35841g.put(num, arrayList);
        }
        this.f35836b = false;
        this.f35837c = c2002j7;
    }

    /* JADX INFO: renamed from: a */
    public final void m38149a(@NonNull AbstractC9237c abstractC9237c) {
        int iMo37609a = abstractC9237c.mo37609a();
        if (abstractC9237c.f35060c != null) {
            this.f35839e.set(iMo37609a, true);
        }
        Boolean bool = abstractC9237c.f35061d;
        if (bool != null) {
            this.f35838d.set(iMo37609a, bool.booleanValue());
        }
        if (abstractC9237c.f35062e != null) {
            Map map = this.f35840f;
            Integer numValueOf = Integer.valueOf(iMo37609a);
            Long l10 = (Long) map.get(numValueOf);
            long jLongValue = abstractC9237c.f35062e.longValue() / 1000;
            if (l10 == null || jLongValue > l10.longValue()) {
                this.f35840f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (abstractC9237c.f35063f != null) {
            Map map2 = this.f35841g;
            Integer numValueOf2 = Integer.valueOf(iMo37609a);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f35841g.put(numValueOf2, arrayList);
            }
            if (abstractC9237c.mo37610b()) {
                arrayList.clear();
            }
            C1878cf.m10167a();
            C9397l7 c9397l7 = this.f35842h.f35744a;
            C9406m c9406mM38018w = c9397l7.m38018w();
            String str = this.f35835a;
            C9260d5 c9260d5 = C9277e5.f35178G0;
            if (c9406mM38018w.m38036H(str, c9260d5) && abstractC9237c.mo37611c()) {
                arrayList.clear();
            }
            C1878cf.m10167a();
            if (!c9397l7.m38018w().m38036H(this.f35835a, c9260d5)) {
                arrayList.add(Long.valueOf(abstractC9237c.f35063f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(abstractC9237c.f35063f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C1945g6 m38150b(int i10) {
        ArrayList arrayList;
        List list;
        C1926f6 c1926f6M10584M = C1945g6.m10584M();
        c1926f6M10584M.m10538z(i10);
        c1926f6M10584M.m10537D(this.f35836b);
        C2002j7 c2002j7 = this.f35837c;
        if (c2002j7 != null) {
            c1926f6M10584M.m10536C(c2002j7);
        }
        C1984i7 c1984i7M10703N = C2002j7.m10703N();
        c1984i7M10703N.m10665C(C9219af.m37577Q(this.f35838d));
        c1984i7M10703N.m10671z(C9219af.m37577Q(this.f35839e));
        Map map = this.f35840f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f35840f.keySet()) {
                int iIntValue = num.intValue();
                Long l10 = (Long) this.f35840f.get(num);
                if (l10 != null) {
                    C2112p6 c2112p6M11089J = C2130q6.m11089J();
                    c2112p6M11089J.m11074z(iIntValue);
                    c2112p6M11089J.m11073B(l10.longValue());
                    arrayList2.add((C2130q6) c2112p6M11089J.m10620v());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            c1984i7M10703N.m10667F(arrayList);
        }
        Map map2 = this.f35841g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f35841g.keySet()) {
                C2021k7 c2021k7M10887K = C2040l7.m10887K();
                c2021k7M10887K.m10757z(num2.intValue());
                List list2 = (List) this.f35841g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    c2021k7M10887K.m10756B(list2);
                }
                arrayList3.add((C2040l7) c2021k7M10887K.m10620v());
            }
            list = arrayList3;
        }
        c1984i7M10703N.m10669H(list);
        c1926f6M10584M.m10535B(c1984i7M10703N);
        return (C1945g6) c1926f6M10584M.m10620v();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BitSet m38151c() {
        return this.f35838d;
    }

    public /* synthetic */ C9473pf(C9271e c9271e, String str, byte[] bArr) {
        Objects.requireNonNull(c9271e);
        this.f35842h = c9271e;
        this.f35835a = str;
        this.f35836b = true;
        this.f35838d = new BitSet();
        this.f35839e = new BitSet();
        this.f35840f = new C12396a();
        this.f35841g = new C12396a();
    }
}

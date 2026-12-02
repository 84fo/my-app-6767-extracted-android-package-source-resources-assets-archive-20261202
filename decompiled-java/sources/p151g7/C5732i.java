package p151g7;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p289m7.C7892c;
import p289m7.C7893d;
import p289m7.C7897h;
import p360p7.C9970e;
import p454t7.C11196e;
import p454t7.C11201j;
import p454t7.C11204m;
import p519w1.C12402g;
import p519w1.C12406k;

/* JADX INFO: renamed from: g7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C5732i {

    /* JADX INFO: renamed from: c */
    public Map<String, List<C9970e>> f22662c;

    /* JADX INFO: renamed from: d */
    public Map<String, C5737k0> f22663d;

    /* JADX INFO: renamed from: e */
    public float f22664e;

    /* JADX INFO: renamed from: f */
    public Map<String, C7892c> f22665f;

    /* JADX INFO: renamed from: g */
    public List<C7897h> f22666g;

    /* JADX INFO: renamed from: h */
    public C12406k<C7893d> f22667h;

    /* JADX INFO: renamed from: i */
    public C12402g<C9970e> f22668i;

    /* JADX INFO: renamed from: j */
    public List<C9970e> f22669j;

    /* JADX INFO: renamed from: k */
    public Rect f22670k;

    /* JADX INFO: renamed from: l */
    public float f22671l;

    /* JADX INFO: renamed from: m */
    public float f22672m;

    /* JADX INFO: renamed from: n */
    public float f22673n;

    /* JADX INFO: renamed from: o */
    public boolean f22674o;

    /* JADX INFO: renamed from: q */
    public int f22676q;

    /* JADX INFO: renamed from: r */
    public int f22677r;

    /* JADX INFO: renamed from: a */
    public final C5757u0 f22660a = new C5757u0();

    /* JADX INFO: renamed from: b */
    public final HashSet<String> f22661b = new HashSet<>();

    /* JADX INFO: renamed from: p */
    public int f22675p = 0;

    /* JADX INFO: renamed from: a */
    public void m25855a(String str) {
        C11196e.m44056c(str);
        this.f22661b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m25856b() {
        return this.f22670k;
    }

    /* JADX INFO: renamed from: c */
    public C12406k<C7893d> m25857c() {
        return this.f22667h;
    }

    /* JADX INFO: renamed from: d */
    public float m25858d() {
        return (long) ((m25859e() / this.f22673n) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m25859e() {
        return this.f22672m - this.f22671l;
    }

    /* JADX INFO: renamed from: f */
    public float m25860f() {
        return this.f22672m;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, C7892c> m25861g() {
        return this.f22665f;
    }

    /* JADX INFO: renamed from: h */
    public float m25862h(float f10) {
        return C11201j.m44094i(this.f22671l, this.f22672m, f10);
    }

    /* JADX INFO: renamed from: i */
    public float m25863i() {
        return this.f22673n;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, C5737k0> m25864j() {
        float fM44119e = C11204m.m44119e();
        if (fM44119e != this.f22664e) {
            for (Map.Entry<String, C5737k0> entry : this.f22663d.entrySet()) {
                this.f22663d.put(entry.getKey(), entry.getValue().m25880a(this.f22664e / fM44119e));
            }
        }
        this.f22664e = fM44119e;
        return this.f22663d;
    }

    /* JADX INFO: renamed from: k */
    public List<C9970e> m25865k() {
        return this.f22669j;
    }

    /* JADX INFO: renamed from: l */
    public C7897h m25866l(String str) {
        int size = this.f22666g.size();
        for (int i10 = 0; i10 < size; i10++) {
            C7897h c7897h = this.f22666g.get(i10);
            if (c7897h.m32400a(str)) {
                return c7897h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m25867m() {
        return this.f22675p;
    }

    /* JADX INFO: renamed from: n */
    public C5757u0 m25868n() {
        return this.f22660a;
    }

    /* JADX INFO: renamed from: o */
    public List<C9970e> m25869o(String str) {
        return this.f22662c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m25870p() {
        return this.f22671l;
    }

    /* JADX INFO: renamed from: q */
    public boolean m25871q() {
        return this.f22674o;
    }

    /* JADX INFO: renamed from: r */
    public void m25872r(int i10) {
        this.f22675p += i10;
    }

    /* JADX INFO: renamed from: s */
    public void m25873s(Rect rect, float f10, float f11, float f12, List<C9970e> list, C12402g<C9970e> c12402g, Map<String, List<C9970e>> map, Map<String, C5737k0> map2, float f13, C12406k<C7893d> c12406k, Map<String, C7892c> map3, List<C7897h> list2, int i10, int i11) {
        this.f22670k = rect;
        this.f22671l = f10;
        this.f22672m = f11;
        this.f22673n = f12;
        this.f22669j = list;
        this.f22668i = c12402g;
        this.f22662c = map;
        this.f22663d = map2;
        this.f22664e = f13;
        this.f22667h = c12406k;
        this.f22665f = map3;
        this.f22666g = list2;
        this.f22676q = i10;
        this.f22677r = i11;
    }

    /* JADX INFO: renamed from: t */
    public C9970e m25874t(long j10) {
        return this.f22668i.m47881e(j10);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<C9970e> it = this.f22669j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().m39852z("\t"));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m25875u(boolean z10) {
        this.f22674o = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m25876v(boolean z10) {
        this.f22660a.m25944b(z10);
    }
}

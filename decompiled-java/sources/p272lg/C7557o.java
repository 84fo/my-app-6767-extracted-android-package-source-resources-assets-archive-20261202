package p272lg;

import java.util.Map;
import java.util.Set;
import ng.C8683b0;

/* JADX INFO: renamed from: lg.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7557o extends AbstractC7554l {

    /* JADX INFO: renamed from: a */
    public final C8683b0<String, AbstractC7554l> f28861a = new C8683b0<>(false);

    /* JADX INFO: renamed from: A */
    public void m31355A(String str, String str2) {
        m31365v(str, str2 == null ? C7556n.f28860a : new C7560r(str2));
    }

    /* JADX INFO: renamed from: B */
    public Map<String, AbstractC7554l> m31356B() {
        return this.f28861a;
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C7557o mo31335a() {
        C7557o c7557o = new C7557o();
        for (Map.Entry<String, AbstractC7554l> entry : this.f28861a.entrySet()) {
            c7557o.m31365v(entry.getKey(), entry.getValue().mo31335a());
        }
        return c7557o;
    }

    /* JADX INFO: renamed from: D */
    public Set<Map.Entry<String, AbstractC7554l>> m31358D() {
        return this.f28861a.entrySet();
    }

    /* JADX INFO: renamed from: E */
    public AbstractC7554l m31359E(String str) {
        return this.f28861a.get(str);
    }

    /* JADX INFO: renamed from: F */
    public C7551i m31360F(String str) {
        return (C7551i) this.f28861a.get(str);
    }

    /* JADX INFO: renamed from: G */
    public C7557o m31361G(String str) {
        return (C7557o) this.f28861a.get(str);
    }

    /* JADX INFO: renamed from: H */
    public boolean m31362H(String str) {
        return this.f28861a.containsKey(str);
    }

    /* JADX INFO: renamed from: I */
    public Set<String> m31363I() {
        return this.f28861a.keySet();
    }

    /* JADX INFO: renamed from: J */
    public AbstractC7554l m31364J(String str) {
        return this.f28861a.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C7557o) && ((C7557o) obj).f28861a.equals(this.f28861a);
        }
        return true;
    }

    public int hashCode() {
        return this.f28861a.hashCode();
    }

    public boolean isEmpty() {
        return this.f28861a.isEmpty();
    }

    /* JADX INFO: renamed from: v */
    public void m31365v(String str, AbstractC7554l abstractC7554l) {
        C8683b0<String, AbstractC7554l> c8683b0 = this.f28861a;
        if (abstractC7554l == null) {
            abstractC7554l = C7556n.f28860a;
        }
        c8683b0.put(str, abstractC7554l);
    }

    /* JADX INFO: renamed from: w */
    public void m31366w(String str, Boolean bool) {
        m31365v(str, bool == null ? C7556n.f28860a : new C7560r(bool));
    }

    /* JADX INFO: renamed from: x */
    public void m31367x(String str, Number number) {
        m31365v(str, number == null ? C7556n.f28860a : new C7560r(number));
    }
}

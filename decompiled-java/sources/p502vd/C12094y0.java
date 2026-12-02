package p502vd;

import java.util.Set;

/* JADX INFO: renamed from: vd.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12094y0 extends InterfaceC12032c.d.a {

    /* JADX INFO: renamed from: a */
    public String f44140a;

    /* JADX INFO: renamed from: b */
    public Set f44141b;

    @Override // p502vd.InterfaceC12032c.d.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC12032c.d mo46612a() {
        Set set = this.f44141b;
        if (set != null) {
            return new C12028a1(this.f44140a, set, null);
        }
        throw new IllegalStateException("Missing required properties: verdictOptOut");
    }

    @Override // p502vd.InterfaceC12032c.d.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC12032c.d.a mo46613b(String str) {
        this.f44140a = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC12032c.d.a m46648c(Set<Integer> set) {
        if (set == null) {
            throw new NullPointerException("Null verdictOptOut");
        }
        this.f44141b = set;
        return this;
    }
}

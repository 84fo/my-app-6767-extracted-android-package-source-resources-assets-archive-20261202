package p502vd;

import java.util.Set;

/* JADX INFO: renamed from: vd.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12028a1 extends InterfaceC12032c.d {

    /* JADX INFO: renamed from: a */
    public final String f44038a;

    /* JADX INFO: renamed from: b */
    public final Set f44039b;

    public /* synthetic */ C12028a1(String str, Set set, C12096z0 c12096z0) {
        this.f44038a = str;
        this.f44039b = set;
    }

    @Override // p502vd.InterfaceC12032c.d
    /* JADX INFO: renamed from: b */
    public final String mo46600b() {
        return this.f44038a;
    }

    @Override // p502vd.InterfaceC12032c.d
    /* JADX INFO: renamed from: c */
    public final Set<Integer> mo46601c() {
        return this.f44039b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC12032c.d) {
            InterfaceC12032c.d dVar = (InterfaceC12032c.d) obj;
            String str = this.f44038a;
            if (str != null ? str.equals(dVar.mo46600b()) : dVar.mo46600b() == null) {
                if (this.f44039b.equals(dVar.mo46601c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f44038a;
        return (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f44039b.hashCode();
    }

    public final String toString() {
        return "StandardIntegrityTokenRequest{requestHash=" + this.f44038a + ", verdictOptOut=" + this.f44039b.toString() + "}";
    }
}

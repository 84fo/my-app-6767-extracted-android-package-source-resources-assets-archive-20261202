package p128fb;

/* JADX INFO: renamed from: fb.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5084o0 extends AbstractC5072m0 {

    /* JADX INFO: renamed from: a */
    public final Object f20309a;

    public C5084o0(Object obj) {
        this.f20309a = obj;
    }

    @Override // p128fb.AbstractC5072m0
    /* JADX INFO: renamed from: a */
    public final Object mo23981a() {
        return this.f20309a;
    }

    @Override // p128fb.AbstractC5072m0
    /* JADX INFO: renamed from: b */
    public final boolean mo23982b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5084o0) {
            return this.f20309a.equals(((C5084o0) obj).f20309a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20309a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f20309a.toString() + ")";
    }
}

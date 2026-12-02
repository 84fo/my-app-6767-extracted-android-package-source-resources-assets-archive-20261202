package p047ce;

/* JADX INFO: renamed from: ce.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1546f0 {

    /* JADX INFO: renamed from: a */
    public C1553j f6437a;

    public /* synthetic */ C1546f0(C1581x c1581x) {
    }

    /* JADX INFO: renamed from: a */
    public final C1546f0 m8306a(C1553j c1553j) {
        this.f6437a = c1553j;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1572s0 m8307b() {
        C1553j c1553j = this.f6437a;
        if (c1553j != null) {
            return new C1550h0(c1553j, null);
        }
        throw new IllegalStateException(String.valueOf(C1553j.class.getCanonicalName()).concat(" must be set"));
    }
}

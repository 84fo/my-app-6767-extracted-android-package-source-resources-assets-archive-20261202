package p144g0;

/* JADX INFO: renamed from: g0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5517i extends InterfaceC5524j2.b {

    /* JADX INFO: renamed from: a */
    public final int f21644a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5524j2 f21645b;

    public C5517i(int i10, InterfaceC5524j2 interfaceC5524j2) {
        this.f21644a = i10;
        if (interfaceC5524j2 == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f21645b = interfaceC5524j2;
    }

    @Override // p144g0.InterfaceC5524j2.b
    /* JADX INFO: renamed from: a */
    public int mo25217a() {
        return this.f21644a;
    }

    @Override // p144g0.InterfaceC5524j2.b
    /* JADX INFO: renamed from: b */
    public InterfaceC5524j2 mo25218b() {
        return this.f21645b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC5524j2.b) {
            InterfaceC5524j2.b bVar = (InterfaceC5524j2.b) obj;
            if (this.f21644a == bVar.mo25217a() && this.f21645b.equals(bVar.mo25218b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f21644a ^ 1000003) * 1000003) ^ this.f21645b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f21644a + ", surfaceOutput=" + this.f21645b + "}";
    }
}

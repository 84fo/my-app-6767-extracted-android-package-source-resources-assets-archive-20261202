package p527wa;

/* JADX INFO: renamed from: wa.s */
/* JADX INFO: loaded from: classes.dex */
public final class C12557s implements InterfaceC12555r {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC12555r f45904a;

    public C12557s(InterfaceC12555r interfaceC12555r) {
        this.f45904a = interfaceC12555r;
    }

    public final String toString() {
        Object obj = this.f45904a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + ((Object) null) + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}

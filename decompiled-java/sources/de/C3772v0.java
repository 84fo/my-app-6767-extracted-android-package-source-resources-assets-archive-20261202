package de;

/* JADX INFO: renamed from: de.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3772v0 implements InterfaceC3779y0, InterfaceC3769u0 {

    /* JADX INFO: renamed from: c */
    public static final Object f15883c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC3779y0 f15884a;

    /* JADX INFO: renamed from: b */
    public volatile Object f15885b = f15883c;

    public C3772v0(InterfaceC3779y0 interfaceC3779y0) {
        this.f15884a = interfaceC3779y0;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC3769u0 m19383a(InterfaceC3779y0 interfaceC3779y0) {
        return interfaceC3779y0 instanceof InterfaceC3769u0 ? (InterfaceC3769u0) interfaceC3779y0 : new C3772v0(interfaceC3779y0);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC3779y0 m19384b(InterfaceC3779y0 interfaceC3779y0) {
        interfaceC3779y0.getClass();
        return interfaceC3779y0 instanceof C3772v0 ? interfaceC3779y0 : new C3772v0(interfaceC3779y0);
    }

    @Override // de.InterfaceC3779y0
    public final Object zza() {
        Object objZza;
        Object obj = this.f15885b;
        Object obj2 = f15883c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f15885b;
                if (objZza == obj2) {
                    objZza = this.f15884a.zza();
                    Object obj3 = this.f15885b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f15885b = objZza;
                    this.f15884a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}

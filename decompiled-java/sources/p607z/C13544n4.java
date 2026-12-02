package p607z;

import p062d0.C3500j;
import p297n0.C8478g2;
import p297n0.C8506l1;
import p297n0.InterfaceC8492i4;
import p577y.C12985a;

/* JADX INFO: renamed from: z.n4 */
/* JADX INFO: loaded from: classes.dex */
public final class C13544n4 extends C13445b1 {

    /* JADX INFO: renamed from: c */
    public static final C13544n4 f49369c = new C13544n4(new C3500j());

    /* JADX INFO: renamed from: b */
    public final C3500j f49370b;

    public C13544n4(C3500j c3500j) {
        this.f49370b = c3500j;
    }

    @Override // p607z.C13445b1, p297n0.C8506l1.b
    /* JADX INFO: renamed from: a */
    public void mo34990a(InterfaceC8492i4<?> interfaceC8492i4, C8506l1.a aVar) {
        super.mo34990a(interfaceC8492i4, aVar);
        if (!(interfaceC8492i4 instanceof C8478g2)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C8478g2 c8478g2 = (C8478g2) interfaceC8492i4;
        C12985a.a aVar2 = new C12985a.a();
        if (c8478g2.m34845p0()) {
            this.f49370b.m18577a(c8478g2.m34838i0(), aVar2);
        }
        aVar.m34972e(aVar2.m49584b());
    }
}

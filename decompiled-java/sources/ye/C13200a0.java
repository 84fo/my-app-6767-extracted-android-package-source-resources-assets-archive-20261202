package ye;

import java.util.concurrent.atomic.AtomicReference;
import re.AbstractC10697l;

/* JADX INFO: renamed from: ye.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13200a0 {

    /* JADX INFO: renamed from: b */
    public static C13200a0 f48365b = new C13200a0();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<C13216i0> f48366a = new AtomicReference<>(C13216i0.m50519c().m50526c());

    /* JADX INFO: renamed from: c */
    public static C13200a0 m50400c() {
        return f48365b;
    }

    /* JADX INFO: renamed from: a */
    public <WrapperPrimitiveT> Class<?> m50401a(Class<WrapperPrimitiveT> cls) {
        return this.f48366a.get().m50521e(cls);
    }

    /* JADX INFO: renamed from: b */
    public <KeyT extends AbstractC10697l, PrimitiveT> PrimitiveT m50402b(KeyT keyt, Class<PrimitiveT> cls) {
        return (PrimitiveT) this.f48366a.get().m50522f(keyt, cls);
    }

    /* JADX INFO: renamed from: d */
    public synchronized <KeyT extends AbstractC10697l, PrimitiveT> void m50403d(AbstractC13214h0<KeyT, PrimitiveT> abstractC13214h0) {
        this.f48366a.set(C13216i0.m50520d(this.f48366a.get()).m50527d(abstractC13214h0).m50526c());
    }

    /* JADX INFO: renamed from: e */
    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void m50404e(InterfaceC13220k0<InputPrimitiveT, WrapperPrimitiveT> interfaceC13220k0) {
        this.f48366a.set(C13216i0.m50520d(this.f48366a.get()).m50528e(interfaceC13220k0).m50526c());
    }

    /* JADX INFO: renamed from: f */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m50405f(C13218j0<InputPrimitiveT> c13218j0, Class<WrapperPrimitiveT> cls) {
        return (WrapperPrimitiveT) this.f48366a.get().m50523g(c13218j0, cls);
    }
}

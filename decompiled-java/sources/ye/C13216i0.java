package ye;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import re.AbstractC10697l;

/* JADX INFO: renamed from: ye.i0 */
/* JADX INFO: loaded from: classes2.dex */
public class C13216i0 {

    /* JADX INFO: renamed from: a */
    public final Map<c, AbstractC13214h0<?, ?>> f48425a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, InterfaceC13220k0<?, ?>> f48426b;

    /* JADX INFO: renamed from: ye.i0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Class<?> f48429a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f48430b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f48429a.equals(this.f48429a) && cVar.f48430b.equals(this.f48430b);
        }

        public int hashCode() {
            return Objects.hash(this.f48429a, this.f48430b);
        }

        public String toString() {
            return this.f48429a.getSimpleName() + " with primitive type: " + this.f48430b.getSimpleName();
        }

        public c(Class<?> cls, Class<?> cls2) {
            this.f48429a = cls;
            this.f48430b = cls2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m50519c() {
        return new b();
    }

    /* JADX INFO: renamed from: d */
    public static b m50520d(C13216i0 c13216i0) {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public Class<?> m50521e(Class<?> cls) throws GeneralSecurityException {
        if (this.f48426b.containsKey(cls)) {
            return this.f48426b.get(cls).mo19443b();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    /* JADX INFO: renamed from: f */
    public <KeyT extends AbstractC10697l, PrimitiveT> PrimitiveT m50522f(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.f48425a.containsKey(cVar)) {
            return (PrimitiveT) this.f48425a.get(cVar).mo50499a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    /* JADX INFO: renamed from: g */
    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT m50523g(C13218j0<InputPrimitiveT> c13218j0, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        if (!this.f48426b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        InterfaceC13220k0<?, ?> interfaceC13220k0 = this.f48426b.get(cls);
        if (c13218j0.m50539f().equals(interfaceC13220k0.mo19443b()) && interfaceC13220k0.mo19443b().equals(c13218j0.m50539f())) {
            return (WrapperPrimitiveT) interfaceC13220k0.mo19444c(c13218j0);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    /* JADX INFO: renamed from: ye.i0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<c, AbstractC13214h0<?, ?>> f48427a;

        /* JADX INFO: renamed from: b */
        public final Map<Class<?>, InterfaceC13220k0<?, ?>> f48428b;

        /* JADX INFO: renamed from: c */
        public C13216i0 m50526c() {
            return new C13216i0(this);
        }

        /* JADX INFO: renamed from: d */
        public <KeyT extends AbstractC10697l, PrimitiveT> b m50527d(AbstractC13214h0<KeyT, PrimitiveT> abstractC13214h0) throws GeneralSecurityException {
            if (abstractC13214h0 == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(abstractC13214h0.m50500c(), abstractC13214h0.m50501d());
            if (!this.f48427a.containsKey(cVar)) {
                this.f48427a.put(cVar, abstractC13214h0);
                return this;
            }
            AbstractC13214h0<?, ?> abstractC13214h1 = this.f48427a.get(cVar);
            if (abstractC13214h1.equals(abstractC13214h0) && abstractC13214h0.equals(abstractC13214h1)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        /* JADX INFO: renamed from: e */
        public <InputPrimitiveT, WrapperPrimitiveT> b m50528e(InterfaceC13220k0<InputPrimitiveT, WrapperPrimitiveT> interfaceC13220k0) throws GeneralSecurityException {
            if (interfaceC13220k0 == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsMo19442a = interfaceC13220k0.mo19442a();
            if (!this.f48428b.containsKey(clsMo19442a)) {
                this.f48428b.put(clsMo19442a, interfaceC13220k0);
                return this;
            }
            InterfaceC13220k0<?, ?> interfaceC13220k1 = this.f48428b.get(clsMo19442a);
            if (interfaceC13220k1.equals(interfaceC13220k0) && interfaceC13220k0.equals(interfaceC13220k1)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsMo19442a);
        }

        public b() {
            this.f48427a = new HashMap();
            this.f48428b = new HashMap();
        }

        public b(C13216i0 c13216i0) {
            this.f48427a = new HashMap(c13216i0.f48425a);
            this.f48428b = new HashMap(c13216i0.f48426b);
        }
    }

    public C13216i0(b bVar) {
        this.f48425a = new HashMap(bVar.f48427a);
        this.f48426b = new HashMap(bVar.f48428b);
    }
}

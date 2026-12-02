package ye;

import gf.C5927a;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;

/* JADX INFO: renamed from: ye.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13232q0 {

    /* JADX INFO: renamed from: a */
    public final Map<d, AbstractC13225n<?, ?>> f48480a;

    /* JADX INFO: renamed from: b */
    public final Map<c, AbstractC13223m<?>> f48481b;

    /* JADX INFO: renamed from: c */
    public final Map<d, AbstractC13212g0<?, ?>> f48482c;

    /* JADX INFO: renamed from: d */
    public final Map<c, AbstractC13210f0<?>> f48483d;

    /* JADX INFO: renamed from: ye.q0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final Class<? extends InterfaceC13230p0> f48488a;

        /* JADX INFO: renamed from: b */
        public final C5927a f48489b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f48488a.equals(this.f48488a) && cVar.f48489b.equals(this.f48489b);
        }

        public int hashCode() {
            return Objects.hash(this.f48488a, this.f48489b);
        }

        public String toString() {
            return this.f48488a.getSimpleName() + ", object identifier: " + this.f48489b;
        }

        public c(Class<? extends InterfaceC13230p0> cls, C5927a c5927a) {
            this.f48488a = cls;
            this.f48489b = c5927a;
        }
    }

    /* JADX INFO: renamed from: ye.q0$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final Class<?> f48490a;

        /* JADX INFO: renamed from: b */
        public final Class<? extends InterfaceC13230p0> f48491b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f48490a.equals(this.f48490a) && dVar.f48491b.equals(this.f48491b);
        }

        public int hashCode() {
            return Objects.hash(this.f48490a, this.f48491b);
        }

        public String toString() {
            return this.f48490a.getSimpleName() + " with serialization type: " + this.f48491b.getSimpleName();
        }

        public d(Class<?> cls, Class<? extends InterfaceC13230p0> cls2) {
            this.f48490a = cls;
            this.f48491b = cls2;
        }
    }

    /* JADX INFO: renamed from: e */
    public <SerializationT extends InterfaceC13230p0> boolean m50604e(SerializationT serializationt) {
        return this.f48481b.containsKey(new c(serializationt.getClass(), serializationt.mo50570a()));
    }

    /* JADX INFO: renamed from: f */
    public <SerializationT extends InterfaceC13230p0> boolean m50605f(SerializationT serializationt) {
        return this.f48483d.containsKey(new c(serializationt.getClass(), serializationt.mo50570a()));
    }

    /* JADX INFO: renamed from: g */
    public <SerializationT extends InterfaceC13230p0> AbstractC10697l m50606g(SerializationT serializationt, C10684d0 c10684d0) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.mo50570a());
        if (this.f48481b.containsKey(cVar)) {
            return this.f48481b.get(cVar).mo50579d(serializationt, c10684d0);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    /* JADX INFO: renamed from: h */
    public <SerializationT extends InterfaceC13230p0> AbstractC10709x m50607h(SerializationT serializationt) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.mo50570a());
        if (this.f48483d.containsKey(cVar)) {
            return this.f48483d.get(cVar).mo50474d(serializationt);
        }
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + cVar + " available");
    }

    /* JADX INFO: renamed from: i */
    public <KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> SerializationT m50608i(KeyT keyt, Class<SerializationT> cls, C10684d0 c10684d0) throws GeneralSecurityException {
        d dVar = new d(keyt.getClass(), cls);
        if (this.f48480a.containsKey(dVar)) {
            return (SerializationT) this.f48480a.get(dVar).mo50586d(keyt, c10684d0);
        }
        throw new GeneralSecurityException("No Key serializer for " + dVar + " available");
    }

    /* JADX INFO: renamed from: j */
    public <ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> SerializationT m50609j(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        d dVar = new d(parameterst.getClass(), cls);
        if (this.f48482c.containsKey(dVar)) {
            return (SerializationT) this.f48482c.get(dVar).mo50492d(parameterst);
        }
        throw new GeneralSecurityException("No Key Format serializer for " + dVar + " available");
    }

    public C13232q0(b bVar) {
        this.f48480a = new HashMap(bVar.f48484a);
        this.f48481b = new HashMap(bVar.f48485b);
        this.f48482c = new HashMap(bVar.f48486c);
        this.f48483d = new HashMap(bVar.f48487d);
    }

    /* JADX INFO: renamed from: ye.q0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<d, AbstractC13225n<?, ?>> f48484a;

        /* JADX INFO: renamed from: b */
        public final Map<c, AbstractC13223m<?>> f48485b;

        /* JADX INFO: renamed from: c */
        public final Map<d, AbstractC13212g0<?, ?>> f48486c;

        /* JADX INFO: renamed from: d */
        public final Map<c, AbstractC13210f0<?>> f48487d;

        public b() {
            this.f48484a = new HashMap();
            this.f48485b = new HashMap();
            this.f48486c = new HashMap();
            this.f48487d = new HashMap();
        }

        /* JADX INFO: renamed from: e */
        public C13232q0 m50614e() {
            return new C13232q0(this);
        }

        /* JADX INFO: renamed from: f */
        public <SerializationT extends InterfaceC13230p0> b m50615f(AbstractC13223m<SerializationT> abstractC13223m) throws GeneralSecurityException {
            c cVar = new c(abstractC13223m.m50578c(), abstractC13223m.m50577b());
            if (!this.f48485b.containsKey(cVar)) {
                this.f48485b.put(cVar, abstractC13223m);
                return this;
            }
            AbstractC13223m<?> abstractC13223m2 = this.f48485b.get(cVar);
            if (abstractC13223m2.equals(abstractC13223m) && abstractC13223m.equals(abstractC13223m2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        /* JADX INFO: renamed from: g */
        public <KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> b m50616g(AbstractC13225n<KeyT, SerializationT> abstractC13225n) throws GeneralSecurityException {
            d dVar = new d(abstractC13225n.m50584b(), abstractC13225n.m50585c());
            if (!this.f48484a.containsKey(dVar)) {
                this.f48484a.put(dVar, abstractC13225n);
                return this;
            }
            AbstractC13225n<?, ?> abstractC13225n2 = this.f48484a.get(dVar);
            if (abstractC13225n2.equals(abstractC13225n) && abstractC13225n.equals(abstractC13225n2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        /* JADX INFO: renamed from: h */
        public <SerializationT extends InterfaceC13230p0> b m50617h(AbstractC13210f0<SerializationT> abstractC13210f0) throws GeneralSecurityException {
            c cVar = new c(abstractC13210f0.m50473c(), abstractC13210f0.m50472b());
            if (!this.f48487d.containsKey(cVar)) {
                this.f48487d.put(cVar, abstractC13210f0);
                return this;
            }
            AbstractC13210f0<?> abstractC13210f1 = this.f48487d.get(cVar);
            if (abstractC13210f1.equals(abstractC13210f0) && abstractC13210f0.equals(abstractC13210f1)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        /* JADX INFO: renamed from: i */
        public <ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> b m50618i(AbstractC13212g0<ParametersT, SerializationT> abstractC13212g0) throws GeneralSecurityException {
            d dVar = new d(abstractC13212g0.m50490b(), abstractC13212g0.m50491c());
            if (!this.f48486c.containsKey(dVar)) {
                this.f48486c.put(dVar, abstractC13212g0);
                return this;
            }
            AbstractC13212g0<?, ?> abstractC13212g1 = this.f48486c.get(dVar);
            if (abstractC13212g1.equals(abstractC13212g0) && abstractC13212g0.equals(abstractC13212g1)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(C13232q0 c13232q0) {
            this.f48484a = new HashMap(c13232q0.f48480a);
            this.f48485b = new HashMap(c13232q0.f48481b);
            this.f48486c = new HashMap(c13232q0.f48482c);
            this.f48487d = new HashMap(c13232q0.f48483d);
        }
    }
}

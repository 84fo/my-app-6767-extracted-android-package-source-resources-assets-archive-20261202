package ye;

import java.util.concurrent.atomic.AtomicReference;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;

/* JADX INFO: renamed from: ye.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13206d0 {

    /* JADX INFO: renamed from: b */
    public static final C13206d0 f48369b = (C13206d0) C13234r0.m50622a(new C13234r0.a() { // from class: ye.b0
        @Override // ye.C13234r0.a
        public final Object get() {
            return C13206d0.m50411b();
        }
    });

    /* JADX INFO: renamed from: a */
    public final AtomicReference<C13232q0> f48370a = new AtomicReference<>(new C13232q0.b().m50614e());

    /* JADX INFO: renamed from: b */
    public static C13206d0 m50411b() {
        C13206d0 c13206d0 = new C13206d0();
        c13206d0.m50420k(AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ye.c0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return ((C13229p) abstractC10697l).m50597b(c10684d0);
            }
        }, C13229p.class, C13222l0.class));
        return c13206d0;
    }

    /* JADX INFO: renamed from: c */
    public static C13206d0 m50412c() {
        return f48369b;
    }

    /* JADX INFO: renamed from: d */
    public <SerializationT extends InterfaceC13230p0> boolean m50413d(SerializationT serializationt) {
        return this.f48370a.get().m50604e(serializationt);
    }

    /* JADX INFO: renamed from: e */
    public <SerializationT extends InterfaceC13230p0> boolean m50414e(SerializationT serializationt) {
        return this.f48370a.get().m50605f(serializationt);
    }

    /* JADX INFO: renamed from: f */
    public <SerializationT extends InterfaceC13230p0> AbstractC10697l m50415f(SerializationT serializationt, C10684d0 c10684d0) {
        return this.f48370a.get().m50606g(serializationt, c10684d0);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC10697l m50416g(C13222l0 c13222l0, C10684d0 c10684d0) {
        return !m50413d(c13222l0) ? new C13229p(c13222l0, c10684d0) : m50415f(c13222l0, c10684d0);
    }

    /* JADX INFO: renamed from: h */
    public <SerializationT extends InterfaceC13230p0> AbstractC10709x m50417h(SerializationT serializationt) {
        return this.f48370a.get().m50607h(serializationt);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC10709x m50418i(C13224m0 c13224m0) {
        return !m50414e(c13224m0) ? new C13231q(c13224m0) : m50417h(c13224m0);
    }

    /* JADX INFO: renamed from: j */
    public synchronized <SerializationT extends InterfaceC13230p0> void m50419j(AbstractC13223m<SerializationT> abstractC13223m) {
        this.f48370a.set(new C13232q0.b(this.f48370a.get()).m50615f(abstractC13223m).m50614e());
    }

    /* JADX INFO: renamed from: k */
    public synchronized <KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> void m50420k(AbstractC13225n<KeyT, SerializationT> abstractC13225n) {
        this.f48370a.set(new C13232q0.b(this.f48370a.get()).m50616g(abstractC13225n).m50614e());
    }

    /* JADX INFO: renamed from: l */
    public synchronized <SerializationT extends InterfaceC13230p0> void m50421l(AbstractC13210f0<SerializationT> abstractC13210f0) {
        this.f48370a.set(new C13232q0.b(this.f48370a.get()).m50617h(abstractC13210f0).m50614e());
    }

    /* JADX INFO: renamed from: m */
    public synchronized <ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> void m50422m(AbstractC13212g0<ParametersT, SerializationT> abstractC13212g0) {
        this.f48370a.set(new C13232q0.b(this.f48370a.get()).m50618i(abstractC13212g0).m50614e());
    }

    /* JADX INFO: renamed from: n */
    public <KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> SerializationT m50423n(KeyT keyt, Class<SerializationT> cls, C10684d0 c10684d0) {
        return (SerializationT) this.f48370a.get().m50608i(keyt, cls, c10684d0);
    }

    /* JADX INFO: renamed from: o */
    public <ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> SerializationT m50424o(ParametersT parameterst, Class<SerializationT> cls) {
        return (SerializationT) this.f48370a.get().m50609j(parameterst, cls);
    }
}

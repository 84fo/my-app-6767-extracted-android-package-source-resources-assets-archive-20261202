package ye;

import gf.C5927a;
import re.AbstractC10697l;
import re.C10684d0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ye.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13223m<SerializationT extends InterfaceC13230p0> {

    /* JADX INFO: renamed from: a */
    public final C5927a f48461a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f48462b;

    /* JADX INFO: renamed from: ye.m$a */
    public class a extends AbstractC13223m<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f48463c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5927a c5927a, Class cls, b bVar) {
            super(c5927a, cls, null);
            this.f48463c = bVar;
        }

        @Override // ye.AbstractC13223m
        /* JADX INFO: renamed from: d */
        public AbstractC10697l mo50579d(SerializationT serializationt, C10684d0 c10684d0) {
            return this.f48463c.mo475a(serializationt, c10684d0);
        }
    }

    /* JADX INFO: renamed from: ye.m$b */
    public interface b<SerializationT extends InterfaceC13230p0> {
        /* JADX INFO: renamed from: a */
        AbstractC10697l mo475a(SerializationT serializationt, C10684d0 c10684d0);
    }

    public /* synthetic */ AbstractC13223m(C5927a c5927a, Class cls, a aVar) {
        this(c5927a, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends InterfaceC13230p0> AbstractC13223m<SerializationT> m50576a(b<SerializationT> bVar, C5927a c5927a, Class<SerializationT> cls) {
        return new a(c5927a, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final C5927a m50577b() {
        return this.f48461a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m50578c() {
        return this.f48462b;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC10697l mo50579d(SerializationT serializationt, C10684d0 c10684d0);

    public AbstractC13223m(C5927a c5927a, Class<SerializationT> cls) {
        this.f48461a = c5927a;
        this.f48462b = cls;
    }
}

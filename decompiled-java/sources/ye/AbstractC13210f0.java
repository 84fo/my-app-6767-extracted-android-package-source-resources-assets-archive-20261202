package ye;

import gf.C5927a;
import re.AbstractC10709x;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ye.f0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13210f0<SerializationT extends InterfaceC13230p0> {

    /* JADX INFO: renamed from: a */
    public final C5927a f48397a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f48398b;

    /* JADX INFO: renamed from: ye.f0$a */
    public class a extends AbstractC13210f0<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f48399c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5927a c5927a, Class cls, b bVar) {
            super(c5927a, cls, null);
            this.f48399c = bVar;
        }

        @Override // ye.AbstractC13210f0
        /* JADX INFO: renamed from: d */
        public AbstractC10709x mo50474d(SerializationT serializationt) {
            return this.f48399c.mo473a(serializationt);
        }
    }

    /* JADX INFO: renamed from: ye.f0$b */
    public interface b<SerializationT extends InterfaceC13230p0> {
        /* JADX INFO: renamed from: a */
        AbstractC10709x mo473a(SerializationT serializationt);
    }

    public /* synthetic */ AbstractC13210f0(C5927a c5927a, Class cls, a aVar) {
        this(c5927a, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends InterfaceC13230p0> AbstractC13210f0<SerializationT> m50471a(b<SerializationT> bVar, C5927a c5927a, Class<SerializationT> cls) {
        return new a(c5927a, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final C5927a m50472b() {
        return this.f48397a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m50473c() {
        return this.f48398b;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC10709x mo50474d(SerializationT serializationt);

    public AbstractC13210f0(C5927a c5927a, Class<SerializationT> cls) {
        this.f48397a = c5927a;
        this.f48398b = cls;
    }
}

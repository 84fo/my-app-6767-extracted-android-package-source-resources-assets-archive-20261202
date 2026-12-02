package ye;

import re.AbstractC10709x;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ye.g0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13212g0<ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> {

    /* JADX INFO: renamed from: a */
    public final Class<ParametersT> f48411a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f48412b;

    /* JADX INFO: renamed from: ye.g0$a */
    public class a extends AbstractC13212g0<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f48413c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f48413c = bVar;
        }

        @Override // ye.AbstractC13212g0
        /* JADX INFO: renamed from: d */
        public SerializationT mo50492d(ParametersT parameterst) {
            return (SerializationT) this.f48413c.mo472a(parameterst);
        }
    }

    /* JADX INFO: renamed from: ye.g0$b */
    public interface b<ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> {
        /* JADX INFO: renamed from: a */
        SerializationT mo472a(ParametersT parameterst);
    }

    public /* synthetic */ AbstractC13212g0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <ParametersT extends AbstractC10709x, SerializationT extends InterfaceC13230p0> AbstractC13212g0<ParametersT, SerializationT> m50489a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<ParametersT> m50490b() {
        return this.f48411a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m50491c() {
        return this.f48412b;
    }

    /* JADX INFO: renamed from: d */
    public abstract SerializationT mo50492d(ParametersT parameterst);

    public AbstractC13212g0(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.f48411a = cls;
        this.f48412b = cls2;
    }
}

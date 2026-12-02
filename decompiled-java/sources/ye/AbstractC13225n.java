package ye;

import re.AbstractC10697l;
import re.C10684d0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ye.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13225n<KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f48466a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f48467b;

    /* JADX INFO: renamed from: ye.n$a */
    public class a extends AbstractC13225n<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f48468c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f48468c = bVar;
        }

        @Override // ye.AbstractC13225n
        /* JADX INFO: renamed from: d */
        public SerializationT mo50586d(KeyT keyt, C10684d0 c10684d0) {
            return (SerializationT) this.f48468c.mo474a(keyt, c10684d0);
        }
    }

    /* JADX INFO: renamed from: ye.n$b */
    public interface b<KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> {
        /* JADX INFO: renamed from: a */
        SerializationT mo474a(KeyT keyt, C10684d0 c10684d0);
    }

    public /* synthetic */ AbstractC13225n(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <KeyT extends AbstractC10697l, SerializationT extends InterfaceC13230p0> AbstractC13225n<KeyT, SerializationT> m50583a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<KeyT> m50584b() {
        return this.f48466a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m50585c() {
        return this.f48467b;
    }

    /* JADX INFO: renamed from: d */
    public abstract SerializationT mo50586d(KeyT keyt, C10684d0 c10684d0);

    public AbstractC13225n(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.f48466a = cls;
        this.f48467b = cls2;
    }
}

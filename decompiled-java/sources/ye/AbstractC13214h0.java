package ye;

import re.AbstractC10697l;

/* JADX INFO: renamed from: ye.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13214h0<KeyT extends AbstractC10697l, PrimitiveT> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f48418a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f48419b;

    /* JADX INFO: renamed from: ye.h0$a */
    public class a extends AbstractC13214h0<KeyT, PrimitiveT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f48420c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f48420c = bVar;
        }

        @Override // ye.AbstractC13214h0
        /* JADX INFO: renamed from: a */
        public PrimitiveT mo50499a(KeyT keyt) {
            return (PrimitiveT) this.f48420c.mo19420a(keyt);
        }
    }

    /* JADX INFO: renamed from: ye.h0$b */
    public interface b<KeyT extends AbstractC10697l, PrimitiveT> {
        /* JADX INFO: renamed from: a */
        PrimitiveT mo19420a(KeyT keyt);
    }

    public /* synthetic */ AbstractC13214h0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: b */
    public static <KeyT extends AbstractC10697l, PrimitiveT> AbstractC13214h0<KeyT, PrimitiveT> m50498b(b<KeyT, PrimitiveT> bVar, Class<KeyT> cls, Class<PrimitiveT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: a */
    public abstract PrimitiveT mo50499a(KeyT keyt);

    /* JADX INFO: renamed from: c */
    public Class<KeyT> m50500c() {
        return this.f48418a;
    }

    /* JADX INFO: renamed from: d */
    public Class<PrimitiveT> m50501d() {
        return this.f48419b;
    }

    public AbstractC13214h0(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.f48418a = cls;
        this.f48419b = cls2;
    }
}

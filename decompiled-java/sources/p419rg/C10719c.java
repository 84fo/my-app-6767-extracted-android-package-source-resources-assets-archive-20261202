package p419rg;

import java.sql.Timestamp;
import java.util.Date;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;

/* JADX INFO: renamed from: rg.c */
/* JADX INFO: loaded from: classes2.dex */
public class C10719c extends AbstractC7542a0<Timestamp> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7544b0 f39739b = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC7542a0<Date> f39740a;

    /* JADX INFO: renamed from: rg.c$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            a aVar = null;
            if (c10991a.m43302c() == Timestamp.class) {
                return new C10719c(c7548f.m31297l(Date.class), aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C10719c(AbstractC7542a0 abstractC7542a0, a aVar) {
        this(abstractC7542a0);
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Timestamp read(C11375a c11375a) {
        Date date = this.f39740a.read(c11375a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, Timestamp timestamp) {
        this.f39740a.write(c11377c, timestamp);
    }

    public C10719c(AbstractC7542a0<Date> abstractC7542a0) {
        this.f39740a = abstractC7542a0;
    }
}

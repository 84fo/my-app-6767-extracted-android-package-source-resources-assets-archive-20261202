package re;

import cf.C1606h0;
import java.security.GeneralSecurityException;
import ye.C13206d0;
import ye.C13224m0;
import ye.C13231q;
import ye.C13234r0;

/* JADX INFO: renamed from: re.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10700o {

    /* JADX INFO: renamed from: a */
    public final C1606h0 f39711a = null;

    /* JADX INFO: renamed from: b */
    public final AbstractC10709x f39712b;

    public C10700o(AbstractC10709x abstractC10709x) {
        this.f39712b = abstractC10709x;
    }

    /* JADX INFO: renamed from: a */
    public static C10700o m42131a(AbstractC10709x abstractC10709x) {
        return new C10700o(abstractC10709x);
    }

    /* JADX INFO: renamed from: b */
    public C1606h0 m42132b() {
        try {
            return m42133c();
        } catch (GeneralSecurityException e10) {
            throw new C13234r0("Parsing parameters failed in getProto(). You probably want to call some Tink register function for " + this.f39712b, e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public C1606h0 m42133c() {
        C1606h0 c1606h0 = this.f39711a;
        if (c1606h0 != null) {
            return c1606h0;
        }
        AbstractC10709x abstractC10709x = this.f39712b;
        return abstractC10709x instanceof C13231q ? ((C13231q) abstractC10709x).m50599b().m50582d() : ((C13224m0) C13206d0.m50412c().m50424o(this.f39712b, C13224m0.class)).m50582d();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC10709x m42134d() {
        AbstractC10709x abstractC10709x = this.f39712b;
        return abstractC10709x != null ? abstractC10709x : C10692h0.m42107a(m42132b().m13732n());
    }
}

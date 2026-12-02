package p620ze;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import ye.C13200a0;
import ye.C13218j0;
import ye.InterfaceC13220k0;

/* JADX INFO: renamed from: ze.h */
/* JADX INFO: loaded from: classes2.dex */
public class C13831h implements InterfaceC13220k0<InterfaceC13830g, InterfaceC13830g> {

    /* JADX INFO: renamed from: a */
    public static final C13831h f50269a = new C13831h();

    /* JADX INFO: renamed from: ze.h$b */
    public static class b implements InterfaceC13830g {

        /* JADX INFO: renamed from: a */
        public final C13218j0<InterfaceC13830g> f50270a;

        public b(C13218j0<InterfaceC13830g> c13218j0) {
            this.f50270a = c13218j0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m52385d() {
        C13200a0.m50400c().m50404e(f50269a);
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: a */
    public Class<InterfaceC13830g> mo19442a() {
        return InterfaceC13830g.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: b */
    public Class<InterfaceC13830g> mo19443b() {
        return InterfaceC13830g.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC13830g mo19444c(C13218j0<InterfaceC13830g> c13218j0) throws GeneralSecurityException {
        if (c13218j0 == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (c13218j0.m50537d() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator<List<C13218j0.c<InterfaceC13830g>>> it = c13218j0.m50535b().iterator();
        while (it.hasNext()) {
            Iterator<C13218j0.c<InterfaceC13830g>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().m50548b();
            }
        }
        return new b(c13218j0);
    }
}

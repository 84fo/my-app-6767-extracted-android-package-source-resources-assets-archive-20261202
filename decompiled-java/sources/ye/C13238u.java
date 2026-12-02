package ye;

import cf.EnumC1604g0;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import re.C10699n;

/* JADX INFO: renamed from: ye.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C13238u {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC13235s.a f48506a = new b(null);

    /* JADX INFO: renamed from: ye.u$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48507a;

        static {
            int[] iArr = new int[EnumC1604g0.values().length];
            f48507a = iArr;
            try {
                iArr[EnumC1604g0.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48507a[EnumC1604g0.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48507a[EnumC1604g0.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: ye.u$b */
    public static class b implements InterfaceC13235s.a {
        public b() {
        }

        @Override // ye.InterfaceC13235s.a
        /* JADX INFO: renamed from: a */
        public void mo50624a(int i10, long j10) {
        }

        @Override // ye.InterfaceC13235s.a
        /* JADX INFO: renamed from: b */
        public void mo50625b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <P> C13237t m50641a(C13218j0<P> c13218j0) {
        C13237t.b bVarM50634a = C13237t.m50634a();
        bVarM50634a.m50638d(c13218j0.m50536c());
        Iterator<List<C13218j0.c<P>>> it = c13218j0.m50535b().iterator();
        while (it.hasNext()) {
            for (C13218j0.c<P> cVar : it.next()) {
                bVarM50634a.m50635a(m50643c(cVar.m50553g()), cVar.m50549c(), m50642b(cVar.m50550d()), cVar.m50552f().name());
            }
        }
        if (c13218j0.m50537d() != null) {
            bVarM50634a.m50639e(c13218j0.m50537d().m50549c());
        }
        try {
            return bVarM50634a.m50636b();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m50642b(String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    /* JADX INFO: renamed from: c */
    public static C10699n m50643c(EnumC1604g0 enumC1604g0) {
        int i10 = a.f48507a[enumC1604g0.ordinal()];
        if (i10 == 1) {
            return C10699n.f39707b;
        }
        if (i10 == 2) {
            return C10699n.f39708c;
        }
        if (i10 == 3) {
            return C10699n.f39709d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}

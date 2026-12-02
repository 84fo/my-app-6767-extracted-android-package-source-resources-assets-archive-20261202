package p075df;

import java.security.GeneralSecurityException;
import p103ef.C4212o;
import re.AbstractC10697l;
import re.InterfaceC10711z;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13218j0;
import ye.C13229p;
import ye.C13238u;
import ye.C13242y;
import ye.InterfaceC13220k0;
import ye.InterfaceC13235s;

/* JADX INFO: renamed from: df.g0 */
/* JADX INFO: loaded from: classes2.dex */
public class C3798g0 implements InterfaceC13220k0<InterfaceC10711z, InterfaceC10711z> {

    /* JADX INFO: renamed from: a */
    public static final C3798g0 f15946a = new C3798g0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13229p, InterfaceC10711z> f15947b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.f0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C4212o.m20729b((C13229p) abstractC10697l);
        }
    }, C13229p.class, InterfaceC10711z.class);

    /* JADX INFO: renamed from: df.g0$a */
    public static class a implements InterfaceC10711z {

        /* JADX INFO: renamed from: a */
        public final C13218j0<InterfaceC10711z> f15948a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13235s.a f15949b;

        public a(C13218j0<InterfaceC10711z> c13218j0) {
            this.f15948a = c13218j0;
            if (c13218j0.m50541h()) {
                this.f15949b = C13242y.m50653b().m50654a().mo50623a(C13238u.m50641a(c13218j0), "public_key_sign", "sign");
            } else {
                this.f15949b = C13238u.f48506a;
            }
        }

        @Override // re.InterfaceC10711z
        /* JADX INFO: renamed from: a */
        public byte[] mo19446a(byte[] bArr) throws GeneralSecurityException {
            try {
                byte[] bArrMo19446a = this.f15948a.m50537d().m50548b().mo19446a(bArr);
                this.f15949b.mo50624a(this.f15948a.m50537d().m50549c(), bArr.length);
                return bArrMo19446a;
            } catch (GeneralSecurityException e10) {
                this.f15949b.mo50625b();
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19441d() {
        C13200a0.m50400c().m50404e(f15946a);
        C13200a0.m50400c().m50403d(f15947b);
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: a */
    public Class<InterfaceC10711z> mo19442a() {
        return InterfaceC10711z.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: b */
    public Class<InterfaceC10711z> mo19443b() {
        return InterfaceC10711z.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC10711z mo19444c(C13218j0<InterfaceC10711z> c13218j0) {
        return new a(c13218j0);
    }
}

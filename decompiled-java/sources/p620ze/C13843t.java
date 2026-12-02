package p620ze;

import af.C0175n;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import re.AbstractC10697l;
import re.InterfaceC10708w;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13218j0;
import ye.C13229p;
import ye.C13237t;
import ye.C13238u;
import ye.C13242y;
import ye.InterfaceC13220k0;
import ye.InterfaceC13235s;

/* JADX INFO: renamed from: ze.t */
/* JADX INFO: loaded from: classes2.dex */
public class C13843t implements InterfaceC13220k0<InterfaceC10708w, InterfaceC10708w> {

    /* JADX INFO: renamed from: a */
    public static final C13843t f50307a = new C13843t();

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13229p, InterfaceC10708w> f50308b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: ze.s
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C0175n.m502c((C13229p) abstractC10697l);
        }
    }, C13229p.class, InterfaceC10708w.class);

    /* JADX INFO: renamed from: ze.t$b */
    public static class b implements InterfaceC10708w {

        /* JADX INFO: renamed from: a */
        public final C13218j0<InterfaceC10708w> f50309a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13235s.a f50310b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC13235s.a f50311c;

        @Override // re.InterfaceC10708w
        /* JADX INFO: renamed from: a */
        public void mo503a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f50311c.mo50625b();
                throw new GeneralSecurityException("tag too short");
            }
            for (C13218j0.c<InterfaceC10708w> cVar : this.f50309a.m50538e(Arrays.copyOf(bArr, 5))) {
                try {
                    cVar.m50548b().mo503a(bArr, bArr2);
                    this.f50311c.mo50624a(cVar.m50549c(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            for (C13218j0.c<InterfaceC10708w> cVar2 : this.f50309a.m50540g()) {
                try {
                    cVar2.m50548b().mo503a(bArr, bArr2);
                    this.f50311c.mo50624a(cVar2.m50549c(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused2) {
                }
            }
            this.f50311c.mo50625b();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // re.InterfaceC10708w
        /* JADX INFO: renamed from: b */
        public byte[] mo504b(byte[] bArr) throws GeneralSecurityException {
            try {
                byte[] bArrMo504b = this.f50309a.m50537d().m50548b().mo504b(bArr);
                this.f50310b.mo50624a(this.f50309a.m50537d().m50549c(), bArr.length);
                return bArrMo504b;
            } catch (GeneralSecurityException e10) {
                this.f50310b.mo50625b();
                throw e10;
            }
        }

        public b(C13218j0<InterfaceC10708w> c13218j0) {
            this.f50309a = c13218j0;
            if (!c13218j0.m50541h()) {
                InterfaceC13235s.a aVar = C13238u.f48506a;
                this.f50310b = aVar;
                this.f50311c = aVar;
            } else {
                InterfaceC13235s interfaceC13235sM50654a = C13242y.m50653b().m50654a();
                C13237t c13237tM50641a = C13238u.m50641a(c13218j0);
                this.f50310b = interfaceC13235sM50654a.mo50623a(c13237tM50641a, "mac", "compute");
                this.f50311c = interfaceC13235sM50654a.mo50623a(c13237tM50641a, "mac", "verify");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m52416d() {
        C13200a0.m50400c().m50404e(f50307a);
        C13200a0.m50400c().m50403d(f50308b);
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: a */
    public Class<InterfaceC10708w> mo19442a() {
        return InterfaceC10708w.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: b */
    public Class<InterfaceC10708w> mo19443b() {
        return InterfaceC10708w.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC10708w mo19444c(C13218j0<InterfaceC10708w> c13218j0) {
        return new b(c13218j0);
    }
}

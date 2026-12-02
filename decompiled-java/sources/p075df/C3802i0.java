package p075df;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p103ef.C4213p;
import re.AbstractC10697l;
import re.InterfaceC10678a0;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13218j0;
import ye.C13229p;
import ye.C13238u;
import ye.C13242y;
import ye.InterfaceC13220k0;
import ye.InterfaceC13235s;

/* JADX INFO: renamed from: df.i0 */
/* JADX INFO: loaded from: classes2.dex */
public class C3802i0 implements InterfaceC13220k0<InterfaceC10678a0, InterfaceC10678a0> {

    /* JADX INFO: renamed from: a */
    public static final C3802i0 f15956a = new C3802i0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13229p, InterfaceC10678a0> f15957b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.h0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C4213p.m20730b((C13229p) abstractC10697l);
        }
    }, C13229p.class, InterfaceC10678a0.class);

    /* JADX INFO: renamed from: df.i0$a */
    public static class a implements InterfaceC10678a0 {

        /* JADX INFO: renamed from: a */
        public final C13218j0<InterfaceC10678a0> f15958a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13235s.a f15959b;

        public a(C13218j0<InterfaceC10678a0> c13218j0) {
            this.f15958a = c13218j0;
            if (c13218j0.m50541h()) {
                this.f15959b = C13242y.m50653b().m50654a().mo50623a(C13238u.m50641a(c13218j0), "public_key_verify", "verify");
            } else {
                this.f15959b = C13238u.f48506a;
            }
        }

        @Override // re.InterfaceC10678a0
        /* JADX INFO: renamed from: a */
        public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f15959b.mo50625b();
                throw new GeneralSecurityException("signature too short");
            }
            for (C13218j0.c<InterfaceC10678a0> cVar : this.f15958a.m50538e(Arrays.copyOf(bArr, 5))) {
                try {
                    cVar.m50548b().mo19452a(bArr, bArr2);
                    this.f15959b.mo50624a(cVar.m50549c(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            for (C13218j0.c<InterfaceC10678a0> cVar2 : this.f15958a.m50540g()) {
                try {
                    cVar2.m50548b().mo19452a(bArr, bArr2);
                    this.f15959b.mo50624a(cVar2.m50549c(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused2) {
                }
            }
            this.f15959b.mo50625b();
            throw new GeneralSecurityException("invalid signature");
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19450d() {
        C13200a0.m50400c().m50404e(f15956a);
        C13200a0.m50400c().m50403d(f15957b);
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: a */
    public Class<InterfaceC10678a0> mo19442a() {
        return InterfaceC10678a0.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: b */
    public Class<InterfaceC10678a0> mo19443b() {
        return InterfaceC10678a0.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC10678a0 mo19444c(C13218j0<InterfaceC10678a0> c13218j0) {
        return new a(c13218j0);
    }
}

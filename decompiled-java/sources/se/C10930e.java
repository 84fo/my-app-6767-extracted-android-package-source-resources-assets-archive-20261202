package se;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p458te.C11337j0;
import re.AbstractC10697l;
import re.InterfaceC10677a;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13218j0;
import ye.C13229p;
import ye.C13237t;
import ye.C13238u;
import ye.C13242y;
import ye.InterfaceC13220k0;
import ye.InterfaceC13235s;

/* JADX INFO: renamed from: se.e */
/* JADX INFO: loaded from: classes2.dex */
public class C10930e implements InterfaceC13220k0<InterfaceC10677a, InterfaceC10677a> {

    /* JADX INFO: renamed from: a */
    public static final C10930e f40449a = new C10930e();

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13229p, InterfaceC10677a> f40450b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.d
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C11337j0.m44371d((C13229p) abstractC10697l);
        }
    }, C13229p.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: se.e$b */
    public static class b implements InterfaceC10677a {

        /* JADX INFO: renamed from: a */
        public final C13218j0<InterfaceC10677a> f40451a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13235s.a f40452b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC13235s.a f40453c;

        @Override // re.InterfaceC10677a
        /* JADX INFO: renamed from: a */
        public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrMo24131a = this.f40451a.m50537d().m50548b().mo24131a(bArr, bArr2);
                this.f40452b.mo50624a(this.f40451a.m50537d().m50549c(), bArr.length);
                return bArrMo24131a;
            } catch (GeneralSecurityException e10) {
                this.f40452b.mo50625b();
                throw e10;
            }
        }

        @Override // re.InterfaceC10677a
        /* JADX INFO: renamed from: b */
        public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                for (C13218j0.c<InterfaceC10677a> cVar : this.f40451a.m50538e(Arrays.copyOf(bArr, 5))) {
                    try {
                        byte[] bArrMo24132b = cVar.m50548b().mo24132b(bArr, bArr2);
                        this.f40453c.mo50624a(cVar.m50549c(), bArr.length);
                        return bArrMo24132b;
                    } catch (GeneralSecurityException unused) {
                    }
                }
            }
            for (C13218j0.c<InterfaceC10677a> cVar2 : this.f40451a.m50540g()) {
                try {
                    byte[] bArrMo24132b2 = cVar2.m50548b().mo24132b(bArr, bArr2);
                    this.f40453c.mo50624a(cVar2.m50549c(), bArr.length);
                    return bArrMo24132b2;
                } catch (GeneralSecurityException unused2) {
                }
            }
            this.f40453c.mo50625b();
            throw new GeneralSecurityException("decryption failed");
        }

        public b(C13218j0<InterfaceC10677a> c13218j0) {
            this.f40451a = c13218j0;
            if (!c13218j0.m50541h()) {
                InterfaceC13235s.a aVar = C13238u.f48506a;
                this.f40452b = aVar;
                this.f40453c = aVar;
            } else {
                InterfaceC13235s interfaceC13235sM50654a = C13242y.m50653b().m50654a();
                C13237t c13237tM50641a = C13238u.m50641a(c13218j0);
                this.f40452b = interfaceC13235sM50654a.mo50623a(c13237tM50641a, "aead", "encrypt");
                this.f40453c = interfaceC13235sM50654a.mo50623a(c13237tM50641a, "aead", "decrypt");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m43097d() {
        C13200a0.m50400c().m50404e(f40449a);
        C13200a0.m50400c().m50403d(f40450b);
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: a */
    public Class<InterfaceC10677a> mo19442a() {
        return InterfaceC10677a.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: b */
    public Class<InterfaceC10677a> mo19443b() {
        return InterfaceC10677a.class;
    }

    @Override // ye.InterfaceC13220k0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC10677a mo19444c(C13218j0<InterfaceC10677a> c13218j0) {
        return new b(c13218j0);
    }
}

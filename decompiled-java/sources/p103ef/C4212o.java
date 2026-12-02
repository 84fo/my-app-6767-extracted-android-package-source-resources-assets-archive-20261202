package p103ef;

import cf.C1602f0;
import java.security.GeneralSecurityException;
import p131ff.C5193e;
import re.C10680b0;
import re.C10695j;
import re.InterfaceC10711z;
import ye.C13222l0;
import ye.C13229p;

/* JADX INFO: renamed from: ef.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4212o implements InterfaceC10711z {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10711z f17315a;

    /* JADX INFO: renamed from: b */
    public final byte[] f17316b;

    /* JADX INFO: renamed from: c */
    public final byte[] f17317c;

    public C4212o(InterfaceC10711z interfaceC10711z, byte[] bArr, byte[] bArr2) {
        this.f17315a = interfaceC10711z;
        this.f17316b = bArr;
        this.f17317c = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m20729b(C13229p c13229p) throws GeneralSecurityException {
        C13222l0 c13222l0M50597b = c13229p.m50597b(C10695j.m42114a());
        return new C4212o((InterfaceC10711z) C10680b0.m42092c(C1602f0.m8507h0().m8515F(c13222l0M50597b.m50574f()).m8516G(c13222l0M50597b.m50575g()).m8514D(c13222l0M50597b.m50572d()).build(), InterfaceC10711z.class), C4213p.m20732d(c13222l0M50597b), C4213p.m20731c(c13222l0M50597b));
    }

    @Override // re.InterfaceC10711z
    /* JADX INFO: renamed from: a */
    public byte[] mo19446a(byte[] bArr) {
        byte[] bArr2 = this.f17317c;
        byte[] bArrMo19446a = bArr2.length == 0 ? this.f17315a.mo19446a(bArr) : this.f17315a.mo19446a(C5193e.m24147a(bArr, bArr2));
        byte[] bArr3 = this.f17316b;
        return bArr3.length == 0 ? bArrMo19446a : C5193e.m24147a(bArr3, bArrMo19446a);
    }
}

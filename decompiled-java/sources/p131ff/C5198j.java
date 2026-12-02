package p131ff;

import gf.C5927a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p075df.C3801i;
import p075df.C3813o;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13207e;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5198j implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: d */
    public static final C12572b.b f20605d = C12572b.b.f45920a;

    /* JADX INFO: renamed from: a */
    public final C5927a f20606a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20607b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20608c;

    public C5198j(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!f20605d.mo48126a()) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException(String.format("Given public key's length is not %s.", 32));
        }
        this.f20606a = C5927a.m26152a(bArr);
        this.f20607b = bArr2;
        this.f20608c = bArr3;
        C13207e.m50437l();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10678a0 m24166b(C3813o c3813o) throws GeneralSecurityException {
        if (f20605d.mo48126a()) {
            return new C5198j(c3813o.m19498f().m26155d(), c3813o.mo19412b().m26155d(), c3813o.m19497e().m19449c().equals(C3801i.a.f15953d) ? new byte[]{0} : new byte[0]);
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    /* JADX INFO: renamed from: c */
    private void m24167c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length != 64) {
            throw new GeneralSecurityException(String.format("The length of the signature is not %s.", 64));
        }
        if (!C13207e.m50425A(bArr2, bArr, this.f20606a.m26155d())) {
            throw new GeneralSecurityException("Signature check failed.");
        }
    }

    @Override // re.InterfaceC10678a0
    /* JADX INFO: renamed from: a */
    public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f20607b;
        if (bArr3.length == 0 && this.f20608c.length == 0) {
            m24167c(bArr, bArr2);
        } else {
            if (!C13236s0.m50630e(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            byte[] bArr4 = this.f20608c;
            if (bArr4.length != 0) {
                bArr2 = C5193e.m24147a(bArr2, bArr4);
            }
            m24167c(Arrays.copyOfRange(bArr, this.f20607b.length, bArr.length), bArr2);
        }
    }
}

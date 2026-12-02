package p131ff;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;
import p075df.C3782a;
import p075df.C3788c;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13203c;
import ye.C13213h;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5196h implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: g */
    public static final C12572b.b f20586g = C12572b.b.f45921b;

    /* JADX INFO: renamed from: h */
    public static final byte[] f20587h = new byte[0];

    /* JADX INFO: renamed from: i */
    public static final byte[] f20588i = {0};

    /* JADX INFO: renamed from: j */
    public static final C13213h<EnumC5203o, C3782a.d> f20589j = C13213h.m50493a().m50496a(EnumC5203o.SHA256, C3782a.d.f15903b).m50496a(EnumC5203o.SHA384, C3782a.d.f15904c).m50496a(EnumC5203o.SHA512, C3782a.d.f15905d).m50497b();

    /* JADX INFO: renamed from: k */
    public static final C13213h<C5199k.c, C3782a.e> f20590k = C13213h.m50493a().m50496a(C5199k.c.IEEE_P1363, C3782a.e.f15907b).m50496a(C5199k.c.DER, C3782a.e.f15908c).m50497b();

    /* JADX INFO: renamed from: l */
    public static final C13213h<C5199k.b, C3782a.c> f20591l = C13213h.m50493a().m50496a(C5199k.b.NIST_P256, C3782a.c.f15898c).m50496a(C5199k.b.NIST_P384, C3782a.c.f15899d).m50496a(C5199k.b.NIST_P521, C3782a.c.f15900e).m50497b();

    /* JADX INFO: renamed from: a */
    public final ECPublicKey f20592a;

    /* JADX INFO: renamed from: b */
    public final String f20593b;

    /* JADX INFO: renamed from: c */
    public final C5199k.c f20594c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20595d;

    /* JADX INFO: renamed from: e */
    public final byte[] f20596e;

    /* JADX INFO: renamed from: f */
    public final Provider f20597f;

    public C5196h(ECPublicKey eCPublicKey, EnumC5203o enumC5203o, C5199k.c cVar, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f20586g.mo48126a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        C5199k.m24168a(eCPublicKey);
        this.f20593b = C5214z.m24226f(enumC5203o);
        this.f20592a = eCPublicKey;
        this.f20594c = cVar;
        this.f20595d = bArr;
        this.f20596e = bArr2;
        this.f20597f = C13203c.m50407a();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10678a0 m24157b(C3788c c3788c) {
        return new C5196h(C5199k.m24176i((C5199k.b) f20591l.m50495c(c3788c.m19413d().m19390c()), c3788c.m19414e().getAffineX().toByteArray(), c3788c.m19414e().getAffineY().toByteArray()), (EnumC5203o) f20589j.m50495c(c3788c.m19413d().m19391d()), (C5199k.c) f20590k.m50495c(c3788c.m19413d().m19392e()), c3788c.mo19412b().m26155d(), c3788c.m19413d().m19393f().equals(C3782a.f.f15912d) ? f20588i : f20587h);
    }

    @Override // re.InterfaceC10678a0
    /* JADX INFO: renamed from: a */
    public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f20595d;
        if (bArr3.length == 0) {
            m24159d(bArr, bArr2);
        } else {
            if (!C13236s0.m50630e(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            m24159d(Arrays.copyOfRange(bArr, this.f20595d.length, bArr.length), bArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Signature m24158c(String str) {
        Provider provider = this.f20597f;
        return provider != null ? Signature.getInstance(str, provider) : C5201m.f20628d.m24185a(str);
    }

    /* JADX INFO: renamed from: d */
    public final void m24159d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        if (this.f20594c == C5199k.c.IEEE_P1363) {
            if (bArr.length != C5199k.m24172e(this.f20592a.getParams().getCurve()) * 2) {
                throw new GeneralSecurityException("Invalid signature");
            }
            bArr = C5199k.m24170c(bArr);
        }
        if (!C5199k.m24181n(bArr)) {
            throw new GeneralSecurityException("Invalid signature");
        }
        Signature signatureM24158c = m24158c(this.f20593b);
        signatureM24158c.initVerify(this.f20592a);
        signatureM24158c.update(bArr2);
        byte[] bArr3 = this.f20596e;
        if (bArr3.length > 0) {
            signatureM24158c.update(bArr3);
        }
        try {
            zVerify = signatureM24158c.verify(bArr);
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (!zVerify) {
            throw new GeneralSecurityException("Invalid signature");
        }
    }
}

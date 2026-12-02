package p131ff;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import p075df.C3782a;
import p075df.C3785b;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10678a0;
import re.InterfaceC10711z;
import ye.C13203c;

/* JADX INFO: renamed from: ff.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5195g implements InterfaceC10711z {

    /* JADX INFO: renamed from: g */
    public static final C12572b.b f20576g = C12572b.b.f45921b;

    /* JADX INFO: renamed from: h */
    public static final byte[] f20577h = new byte[0];

    /* JADX INFO: renamed from: i */
    public static final byte[] f20578i = {0};

    /* JADX INFO: renamed from: j */
    public static final byte[] f20579j = {1, 2, 3};

    /* JADX INFO: renamed from: a */
    public final ECPrivateKey f20580a;

    /* JADX INFO: renamed from: b */
    public final String f20581b;

    /* JADX INFO: renamed from: c */
    public final C5199k.c f20582c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20583d;

    /* JADX INFO: renamed from: e */
    public final byte[] f20584e;

    /* JADX INFO: renamed from: f */
    public final Provider f20585f;

    public C5195g(ECPrivateKey eCPrivateKey, EnumC5203o enumC5203o, C5199k.c cVar, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f20576g.mo48126a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.f20580a = eCPrivateKey;
        this.f20581b = C5214z.m24226f(enumC5203o);
        this.f20582c = cVar;
        this.f20583d = bArr;
        this.f20584e = bArr2;
        this.f20585f = C13203c.m50407a();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m24155b(C3785b c3785b) throws GeneralSecurityException {
        C5195g c5195g = new C5195g(C5199k.m24175h((C5199k.b) C5196h.f20591l.m50495c(c3785b.m19402e().m19390c()), c3785b.m19403f().m26157b(C10695j.m42114a()).toByteArray()), (EnumC5203o) C5196h.f20589j.m50495c(c3785b.m19402e().m19391d()), (C5199k.c) C5196h.f20590k.m50495c(c3785b.m19402e().m19392e()), c3785b.m19410b().m26155d(), c3785b.m19402e().m19393f().equals(C3782a.f.f15912d) ? f20578i : f20577h);
        InterfaceC10678a0 interfaceC10678a0M24157b = C5196h.m24157b(c3785b.mo19401c());
        try {
            byte[] bArr = f20579j;
            interfaceC10678a0M24157b.mo19452a(c5195g.mo19446a(bArr), bArr);
            return c5195g;
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("ECDSA signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    @Override // re.InterfaceC10711z
    /* JADX INFO: renamed from: a */
    public byte[] mo19446a(byte[] bArr) throws GeneralSecurityException {
        Signature signatureM24156c = m24156c(this.f20581b);
        signatureM24156c.initSign(this.f20580a);
        signatureM24156c.update(bArr);
        byte[] bArr2 = this.f20584e;
        if (bArr2.length > 0) {
            signatureM24156c.update(bArr2);
        }
        byte[] bArrSign = signatureM24156c.sign();
        if (this.f20582c == C5199k.c.IEEE_P1363) {
            bArrSign = C5199k.m24169b(bArrSign, C5199k.m24172e(this.f20580a.getParams().getCurve()) * 2);
        }
        byte[] bArr3 = this.f20583d;
        return bArr3.length == 0 ? bArrSign : C5193e.m24147a(bArr3, bArrSign);
    }

    /* JADX INFO: renamed from: c */
    public final Signature m24156c(String str) {
        Provider provider = this.f20585f;
        return provider != null ? Signature.getInstance(str, provider) : C5201m.f20628d.m24185a(str);
    }
}

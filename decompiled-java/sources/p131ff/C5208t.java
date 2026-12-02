package p131ff;

import bf.InterfaceC1227a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import p620ze.C13824a;
import p620ze.C13829f;
import p620ze.C13832i;
import p620ze.C13838o;
import re.C10695j;
import re.InterfaceC10708w;

/* JADX INFO: renamed from: ff.t */
/* JADX INFO: loaded from: classes2.dex */
public class C5208t implements InterfaceC10708w {

    /* JADX INFO: renamed from: e */
    public static final byte[] f20654e = {0};

    /* JADX INFO: renamed from: a */
    public final InterfaceC1227a f20655a;

    /* JADX INFO: renamed from: b */
    public final int f20656b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20657c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20658d;

    public C5208t(InterfaceC1227a interfaceC1227a, int i10) throws InvalidAlgorithmParameterException {
        this.f20655a = interfaceC1227a;
        this.f20656b = i10;
        this.f20657c = new byte[0];
        this.f20658d = new byte[0];
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC1227a.mo6664a(new byte[0], i10);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10708w m24205c(C13824a c13824a) {
        return new C5208t(c13824a);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC10708w m24206d(C13832i c13832i) {
        return new C5208t(c13832i);
    }

    @Override // re.InterfaceC10708w
    /* JADX INFO: renamed from: a */
    public void mo503a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!C5193e.m24148b(mo504b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // re.InterfaceC10708w
    /* JADX INFO: renamed from: b */
    public byte[] mo504b(byte[] bArr) {
        byte[] bArr2 = this.f20658d;
        return bArr2.length > 0 ? C5193e.m24147a(this.f20657c, this.f20655a.mo6664a(C5193e.m24147a(bArr, bArr2), this.f20656b)) : C5193e.m24147a(this.f20657c, this.f20655a.mo6664a(bArr, this.f20656b));
    }

    public C5208t(C13824a c13824a) {
        this.f20655a = new C5206r(c13824a.m52359c().m26161d(C10695j.m42114a()));
        this.f20656b = c13824a.m52361e().m52377c();
        this.f20657c = c13824a.m52360d().m26155d();
        if (c13824a.m52361e().m52380f().equals(C13829f.c.f50266d)) {
            byte[] bArr = f20654e;
            this.f20658d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.f20658d = new byte[0];
        }
    }

    public C5208t(C13832i c13832i) {
        this.f20655a = new C5207s("HMAC" + c13832i.m52390e().m52403d(), new SecretKeySpec(c13832i.m52388c().m26161d(C10695j.m42114a()), "HMAC"));
        this.f20656b = c13832i.m52390e().m52402c();
        this.f20657c = c13832i.m52389d().m26155d();
        if (c13832i.m52390e().m52406g().equals(C13838o.d.f50300d)) {
            byte[] bArr = f20654e;
            this.f20658d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.f20658d = new byte[0];
        }
    }
}

package p131ff;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import re.C10695j;
import re.InterfaceC10677a;
import re.InterfaceC10708w;
import se.C10933f;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5200l implements InterfaceC10677a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5205q f20622a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10708w f20623b;

    /* JADX INFO: renamed from: c */
    public final int f20624c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20625d;

    public C5200l(InterfaceC5205q interfaceC5205q, InterfaceC10708w interfaceC10708w, int i10, byte[] bArr) {
        this.f20622a = interfaceC5205q;
        this.f20623b = interfaceC10708w;
        this.f20624c = i10;
        this.f20625d = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m24183c(C10933f c10933f) {
        return new C5200l(new C5187a(c10933f.m43102c().m26161d(C10695j.m42114a()), c10933f.m43105f().m43141f()), new C5208t(new C5207s("HMAC" + c10933f.m43105f().m43139d(), new SecretKeySpec(c10933f.m43103d().m26161d(C10695j.m42114a()), "HMAC")), c10933f.m43105f().m43142g()), c10933f.m43105f().m43142g(), c10933f.m43104e().m26155d());
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo24119a = this.f20622a.mo24119a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return C5193e.m24147a(this.f20625d, bArrMo24119a, this.f20623b.mo504b(C5193e.m24147a(bArr2, bArrMo24119a, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f20624c;
        byte[] bArr3 = this.f20625d;
        if (length < i10 + bArr3.length) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.f20625d.length, bArr.length - this.f20624c);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f20624c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f20623b.mo503a(bArrCopyOfRange2, C5193e.m24147a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f20622a.mo24120b(bArrCopyOfRange);
    }
}

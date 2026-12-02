package p131ff;

import bf.InterfaceC1227a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import p530we.C12572b;

/* JADX INFO: renamed from: ff.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5207s implements InterfaceC1227a {

    /* JADX INFO: renamed from: e */
    public static final C12572b.b f20648e = C12572b.b.f45921b;

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<Mac> f20649a;

    /* JADX INFO: renamed from: b */
    public final String f20650b;

    /* JADX INFO: renamed from: c */
    public final Key f20651c;

    /* JADX INFO: renamed from: d */
    public final int f20652d;

    /* JADX INFO: renamed from: ff.s$a */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac macM24185a = C5201m.f20627c.m24185a(C5207s.this.f20650b);
                macM24185a.init(C5207s.this.f20651c);
                return macM24185a;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C5207s(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f20649a = aVar;
        if (!f20648e.mo48126a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f20650b = str;
        this.f20651c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f20652d = 20;
                break;
            case "HMACSHA224":
                this.f20652d = 28;
                break;
            case "HMACSHA256":
                this.f20652d = 32;
                break;
            case "HMACSHA384":
                this.f20652d = 48;
                break;
            case "HMACSHA512":
                this.f20652d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // bf.InterfaceC1227a
    /* JADX INFO: renamed from: a */
    public byte[] mo6664a(byte[] bArr, int i10) throws InvalidAlgorithmParameterException {
        if (i10 > this.f20652d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f20649a.get().update(bArr);
        return Arrays.copyOf(this.f20649a.get().doFinal(), i10);
    }
}

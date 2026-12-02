package ye;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: renamed from: ye.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13226n0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<SecureRandom> f48469a = new a();

    /* JADX INFO: renamed from: ye.n0$a */
    public class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return C13226n0.m50589c();
        }
    }

    /* JADX INFO: renamed from: b */
    public static SecureRandom m50588b() {
        Provider providerM50407a = C13203c.m50407a();
        if (providerM50407a != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerM50407a);
            } catch (GeneralSecurityException unused) {
            }
        }
        Provider providerM50408b = C13203c.m50408b();
        if (providerM50408b != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerM50408b);
            } catch (GeneralSecurityException unused2) {
            }
        }
        return new SecureRandom();
    }

    /* JADX INFO: renamed from: c */
    public static SecureRandom m50589c() {
        SecureRandom secureRandomM50588b = m50588b();
        secureRandomM50588b.nextLong();
        return secureRandomM50588b;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m50590d(int i10) {
        byte[] bArr = new byte[i10];
        f48469a.get().nextBytes(bArr);
        return bArr;
    }
}

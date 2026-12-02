package p559xe;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import p131ff.C5188a0;
import p131ff.C5209u;
import re.InterfaceC10677a;
import re.InterfaceC10705t;

/* JADX INFO: renamed from: xe.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12837d implements InterfaceC10705t {

    /* JADX INFO: renamed from: b */
    public static final Object f47084b = new Object();

    /* JADX INFO: renamed from: a */
    public final String f47085a;

    /* JADX INFO: renamed from: xe.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f47086a = null;

        public a() {
            if (!C12837d.m49156e()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
        }
    }

    public C12837d() {
        this(new a());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m49155d(String str) {
        synchronized (f47084b) {
            try {
                String strM24124b = C5188a0.m24124b("android-keystore://", str);
                if (C12835b.m49151e(strM24124b)) {
                    return false;
                }
                C12835b.m49147a(strM24124b);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m49156e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC10677a m49157f(InterfaceC10677a interfaceC10677a) throws KeyStoreException {
        byte[] bArrM24207a = C5209u.m24207a(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrM24207a, interfaceC10677a.mo24132b(interfaceC10677a.mo24131a(bArrM24207a, bArr), bArr))) {
            return interfaceC10677a;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // re.InterfaceC10705t
    /* JADX INFO: renamed from: a */
    public boolean mo42189a(String str) {
        String str2 = this.f47085a;
        if (str2 == null || !str2.equals(str)) {
            return this.f47085a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // re.InterfaceC10705t
    /* JADX INFO: renamed from: b */
    public InterfaceC10677a mo42190b(String str) throws GeneralSecurityException {
        InterfaceC10677a interfaceC10677aM49157f;
        String str2 = this.f47085a;
        if (str2 != null && !str2.equals(str)) {
            throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f47085a, str));
        }
        try {
            synchronized (f47084b) {
                interfaceC10677aM49157f = m49157f(new C12836c(C5188a0.m24124b("android-keystore://", str)));
            }
            return interfaceC10677aM49157f;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    public C12837d(a aVar) {
        this.f47085a = aVar.f47086a;
    }
}

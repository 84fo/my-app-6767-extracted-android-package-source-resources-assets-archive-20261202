package p131ff;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import p131ff.InterfaceC5202n;
import p530we.C12572b;

/* JADX INFO: renamed from: ff.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5201m<T_WRAPPER extends InterfaceC5202n<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b */
    public static final C5201m<InterfaceC5202n.a, Cipher> f20626b = new C5201m<>(new InterfaceC5202n.a());

    /* JADX INFO: renamed from: c */
    public static final C5201m<InterfaceC5202n.e, Mac> f20627c = new C5201m<>(new InterfaceC5202n.e());

    /* JADX INFO: renamed from: d */
    public static final C5201m<InterfaceC5202n.g, Signature> f20628d = new C5201m<>(new InterfaceC5202n.g());

    /* JADX INFO: renamed from: e */
    public static final C5201m<InterfaceC5202n.f, MessageDigest> f20629e = new C5201m<>(new InterfaceC5202n.f());

    /* JADX INFO: renamed from: f */
    public static final C5201m<InterfaceC5202n.b, KeyAgreement> f20630f = new C5201m<>(new InterfaceC5202n.b());

    /* JADX INFO: renamed from: g */
    public static final C5201m<InterfaceC5202n.d, KeyPairGenerator> f20631g = new C5201m<>(new InterfaceC5202n.d());

    /* JADX INFO: renamed from: h */
    public static final C5201m<InterfaceC5202n.c, KeyFactory> f20632h = new C5201m<>(new InterfaceC5202n.c());

    /* JADX INFO: renamed from: a */
    public final e<JcePrimitiveT> f20633a;

    /* JADX INFO: renamed from: ff.m$b */
    public static class b<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC5202n<JcePrimitiveT> f20634a;

        @Override // p131ff.C5201m.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo24186a(String str) {
            Iterator<Provider> it = C5201m.m24184b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f20634a.mo24187a(str, it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f20634a.mo24187a(str, null);
        }

        public b(InterfaceC5202n<JcePrimitiveT> interfaceC5202n) {
            this.f20634a = interfaceC5202n;
        }
    }

    /* JADX INFO: renamed from: ff.m$c */
    public static class c<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC5202n<JcePrimitiveT> f20635a;

        @Override // p131ff.C5201m.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo24186a(String str) {
            return this.f20635a.mo24187a(str, null);
        }

        public c(InterfaceC5202n<JcePrimitiveT> interfaceC5202n) {
            this.f20635a = interfaceC5202n;
        }
    }

    /* JADX INFO: renamed from: ff.m$d */
    public static class d<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC5202n<JcePrimitiveT> f20636a;

        @Override // p131ff.C5201m.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo24186a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = C5201m.m24184b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f20636a.mo24187a(str, it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        public d(InterfaceC5202n<JcePrimitiveT> interfaceC5202n) {
            this.f20636a = interfaceC5202n;
        }
    }

    /* JADX INFO: renamed from: ff.m$e */
    public interface e<JcePrimitiveT> {
        /* JADX INFO: renamed from: a */
        JcePrimitiveT mo24186a(String str);
    }

    public C5201m(T_WRAPPER t_wrapper) {
        if (C12572b.m48125c()) {
            this.f20633a = new d(t_wrapper);
        } else if (C5214z.m24223c()) {
            this.f20633a = new b(t_wrapper);
        } else {
            this.f20633a = new c(t_wrapper);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<Provider> m24184b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public JcePrimitiveT m24185a(String str) {
        return this.f20633a.mo24186a(str);
    }
}

package p131ff;

import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: renamed from: ff.n */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5202n<T> {

    /* JADX INFO: renamed from: ff.n$a */
    public static class a implements InterfaceC5202n<Cipher> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cipher mo24187a(String str, Provider provider) {
            return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$b */
    public static class b implements InterfaceC5202n<KeyAgreement> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyAgreement mo24187a(String str, Provider provider) {
            return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$c */
    public static class c implements InterfaceC5202n<KeyFactory> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyFactory mo24187a(String str, Provider provider) {
            return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$d */
    public static class d implements InterfaceC5202n<KeyPairGenerator> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyPairGenerator mo24187a(String str, Provider provider) {
            return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$e */
    public static class e implements InterfaceC5202n<Mac> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mac mo24187a(String str, Provider provider) {
            return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$f */
    public static class f implements InterfaceC5202n<MessageDigest> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageDigest mo24187a(String str, Provider provider) {
            return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: ff.n$g */
    public static class g implements InterfaceC5202n<Signature> {
        @Override // p131ff.InterfaceC5202n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Signature mo24187a(String str, Provider provider) {
            return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: a */
    T mo24187a(String str, Provider provider);
}

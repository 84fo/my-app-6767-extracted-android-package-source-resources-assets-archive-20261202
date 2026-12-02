package com.withpersona.sdk2.inquiry.tracking;

import android.util.Base64;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0018\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0004\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {com.github.luben.zstd.BuildConfig.FLAVOR, "data", "publicKeyPem", "Lcom/withpersona/sdk2/inquiry/tracking/ObfuscationResult;", "obfuscatePayload", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "pem", "Ljava/security/PublicKey;", "parsePublicKeyPem", "(Ljava/lang/String;)Ljava/security/PublicKey;", com.github.luben.zstd.BuildConfig.FLAVOR, "GCM_TAG_LENGTH_BITS", "I", "GCM_IV_LENGTH_BYTES", "AES_KEY_LENGTH_BYTES", "TEST_OBFUSCATION_KEY", "Ljava/lang/String;", "tracking-events_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TrackingEventUtilsKt {
    private static final int AES_KEY_LENGTH_BYTES = 32;
    private static final int GCM_IV_LENGTH_BYTES = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;

    @NotNull
    private static final String TEST_OBFUSCATION_KEY = "4ERbfREmnh82jvK5QaXOv8jZ3OQq9hKg5o/Hbb3l9bk=";

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt$obfuscatePayload$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt", m26366f = "TrackingEventUtils.kt", m26367l = {42, 55}, m26368m = "obfuscatePayload")
    public static final class C33961 extends AbstractC6007d {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C33961(InterfaceC4681b<? super C33961> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventUtilsKt.obfuscatePayload(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt$obfuscatePayload$2 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt", m26366f = "TrackingEventUtils.kt", m26367l = {85}, m26368m = "obfuscatePayload")
    public static final class C33972 extends AbstractC6007d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C33972(InterfaceC4681b<? super C33972> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventUtilsKt.obfuscatePayload(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public static final Object obfuscatePayload(@NotNull String str, @NotNull String str2, @NotNull InterfaceC4681b<? super ObfuscationResult> interfaceC4681b) {
        C33961 c33961;
        String str3;
        byte[] bytes;
        byte[] bArr;
        SecretKeySpec secretKeySpec;
        byte[] bArr2;
        String str4;
        byte[] bArr3;
        String str5;
        if (interfaceC4681b instanceof C33961) {
            c33961 = (C33961) interfaceC4681b;
            int i10 = c33961.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33961.label = i10 - Integer.MIN_VALUE;
            } else {
                c33961 = new C33961(interfaceC4681b);
            }
        } else {
            c33961 = new C33961(interfaceC4681b);
        }
        Object objM5707g = c33961.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c33961.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    byte[] bArr4 = (byte[]) c33961.L$5;
                    secretKeySpec = (SecretKeySpec) c33961.L$4;
                    bArr = (byte[]) c33961.L$3;
                    bytes = (byte[]) c33961.L$2;
                    str4 = (String) c33961.L$1;
                    String str6 = (String) c33961.L$0;
                    C13947o.m52701b(objM5707g);
                    bArr2 = bArr4;
                    str3 = str6;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) c33961.L$9;
                    bArr3 = (byte[]) c33961.L$3;
                    C13947o.m52701b(objM5707g);
                }
                String strEncodeToString = Base64.encodeToString(((Cipher) objM5707g).doFinal(bArr3), 2);
                str5.getClass();
                strEncodeToString.getClass();
                return new ObfuscationResult(str5, strEncodeToString);
            }
            C13947o.m52701b(objM5707g);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            str3 = str;
            bytes = str3.getBytes(charset);
            bytes.getClass();
            byte[] bArr5 = new byte[32];
            new SecureRandom().nextBytes(bArr5);
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArr5, "AES");
            byte[] bArr6 = new byte[12];
            new SecureRandom().nextBytes(bArr6);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            TrackingEventUtilsKt$obfuscatePayload$aesCipher$1 trackingEventUtilsKt$obfuscatePayload$aesCipher$1 = new TrackingEventUtilsKt$obfuscatePayload$aesCipher$1(secretKeySpec2, bArr6, null);
            c33961.L$0 = C6015l.m26378a(str3);
            c33961.L$1 = str2;
            c33961.L$2 = bytes;
            c33961.L$3 = bArr5;
            c33961.L$4 = C6015l.m26378a(secretKeySpec2);
            c33961.L$5 = bArr6;
            c33961.label = 1;
            Object objM5707g2 = C0987i.m5707g(abstractC1003l0M5662b, trackingEventUtilsKt$obfuscatePayload$aesCipher$1, c33961);
            if (objM5707g2 != objM24843e) {
                bArr = bArr5;
                objM5707g = objM5707g2;
                secretKeySpec = secretKeySpec2;
                bArr2 = bArr6;
                str4 = str2;
            }
            return objM24843e;
            Cipher cipher = (Cipher) objM5707g;
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] bArr7 = new byte[bArrDoFinal.length + bArr2.length];
            C7212l.m30138j(bArrDoFinal, bArr7, 0, 0, 0, 12, null);
            C7212l.m30138j(bArr2, bArr7, bArrDoFinal.length, 0, 0, 12, null);
            String strEncodeToString2 = Base64.encodeToString(bArr7, 2);
            PublicKey publicKeyPem = parsePublicKeyPem(str4);
            AbstractC1003l0 abstractC1003l0M5662b2 = C0979g1.m5662b();
            TrackingEventUtilsKt$obfuscatePayload$rsaCipher$1 trackingEventUtilsKt$obfuscatePayload$rsaCipher$1 = new TrackingEventUtilsKt$obfuscatePayload$rsaCipher$1(publicKeyPem, null);
            c33961.L$0 = C6015l.m26378a(str3);
            c33961.L$1 = C6015l.m26378a(str4);
            c33961.L$2 = C6015l.m26378a(bytes);
            c33961.L$3 = bArr;
            c33961.L$4 = C6015l.m26378a(secretKeySpec);
            c33961.L$5 = C6015l.m26378a(bArr2);
            c33961.L$6 = C6015l.m26378a(cipher);
            c33961.L$7 = C6015l.m26378a(bArrDoFinal);
            c33961.L$8 = C6015l.m26378a(bArr7);
            c33961.L$9 = strEncodeToString2;
            c33961.L$10 = C6015l.m26378a(publicKeyPem);
            c33961.label = 2;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b2, trackingEventUtilsKt$obfuscatePayload$rsaCipher$1, c33961);
            if (objM5707g != objM24843e) {
                bArr3 = bArr;
                str5 = strEncodeToString2;
                String strEncodeToString3 = Base64.encodeToString(((Cipher) objM5707g).doFinal(bArr3), 2);
                str5.getClass();
                strEncodeToString3.getClass();
                return new ObfuscationResult(str5, strEncodeToString3);
            }
            return objM24843e;
        } catch (Exception e10) {
            throw new TrackingEventsObfuscationException("Failed to encrypt payload", e10);
        }
    }

    private static final PublicKey parsePublicKeyPem(String str) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(new Regex("\\s").replace(C7318x.m30631N(C7318x.m30631N(str, "-----BEGIN PUBLIC KEY-----", com.github.luben.zstd.BuildConfig.FLAVOR, false, 4, null), "-----END PUBLIC KEY-----", com.github.luben.zstd.BuildConfig.FLAVOR, false, 4, null), com.github.luben.zstd.BuildConfig.FLAVOR), 0)));
        publicKeyGeneratePublic.getClass();
        return publicKeyGeneratePublic;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object obfuscatePayload(@NotNull String str, @NotNull InterfaceC4681b<? super String> interfaceC4681b) {
        C33972 c33972;
        byte[] bArr;
        byte[] bArr2;
        if (interfaceC4681b instanceof C33972) {
            c33972 = (C33972) interfaceC4681b;
            int i10 = c33972.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33972.label = i10 - Integer.MIN_VALUE;
            } else {
                c33972 = new C33972(interfaceC4681b);
            }
        } else {
            c33972 = new C33972(interfaceC4681b);
        }
        Object obj = c33972.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c33972.label;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                Charset charset = StandardCharsets.UTF_8;
                charset.getClass();
                byte[] bytes = str.getBytes(charset);
                bytes.getClass();
                byte[] bArrDecode = Base64.decode(TEST_OBFUSCATION_KEY, 0);
                bArrDecode.getClass();
                if (bArrDecode.length != 0) {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                    byte[] bArr3 = new byte[12];
                    new SecureRandom().nextBytes(bArr3);
                    AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                    TrackingEventUtilsKt$obfuscatePayload$cipher$1 trackingEventUtilsKt$obfuscatePayload$cipher$1 = new TrackingEventUtilsKt$obfuscatePayload$cipher$1(secretKeySpec, bArr3, null);
                    c33972.L$0 = C6015l.m26378a(str);
                    c33972.L$1 = bytes;
                    c33972.L$2 = C6015l.m26378a(bArrDecode);
                    c33972.L$3 = C6015l.m26378a(secretKeySpec);
                    c33972.L$4 = bArr3;
                    c33972.label = 1;
                    Object objM5707g = C0987i.m5707g(abstractC1003l0M5662b, trackingEventUtilsKt$obfuscatePayload$cipher$1, c33972);
                    if (objM5707g == objM24843e) {
                        return objM24843e;
                    }
                    bArr = bytes;
                    obj = objM5707g;
                    bArr2 = bArr3;
                } else {
                    throw new TrackingEventsObfuscationException("Invalid obfuscation key (empty after Base64 decode)", null, 2, null);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                byte[] bArr4 = (byte[]) c33972.L$4;
                bArr = (byte[]) c33972.L$1;
                C13947o.m52701b(obj);
                bArr2 = bArr4;
            }
            byte[] bArrDoFinal = ((Cipher) obj).doFinal(bArr);
            byte[] bArr5 = new byte[bArrDoFinal.length + bArr2.length];
            C7212l.m30138j(bArrDoFinal, bArr5, 0, 0, 0, 12, null);
            C7212l.m30138j(bArr2, bArr5, bArrDoFinal.length, 0, 0, 12, null);
            String strEncodeToString = Base64.encodeToString(bArr5, 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (Exception e10) {
            throw new TrackingEventsObfuscationException("Failed to encrypt payload", e10);
        }
    }
}

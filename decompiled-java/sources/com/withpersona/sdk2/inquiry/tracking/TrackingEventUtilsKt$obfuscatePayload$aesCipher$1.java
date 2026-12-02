package com.withpersona.sdk2.inquiry.tracking;

import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Ljavax/crypto/Cipher;"}, m29993k = 3, m29994mv = {2, 2, 0})
@InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt$obfuscatePayload$aesCipher$1", m26366f = "TrackingEventUtils.kt", m26367l = {}, m26368m = "invokeSuspend")
public final class TrackingEventUtilsKt$obfuscatePayload$aesCipher$1 extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Cipher>, Object> {
    final /* synthetic */ SecretKeySpec $aesKey;
    final /* synthetic */ byte[] $iv;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingEventUtilsKt$obfuscatePayload$aesCipher$1(SecretKeySpec secretKeySpec, byte[] bArr, InterfaceC4681b<? super TrackingEventUtilsKt$obfuscatePayload$aesCipher$1> interfaceC4681b) {
        super(2, interfaceC4681b);
        this.$aesKey = secretKeySpec;
        this.$iv = bArr;
    }

    @Override // gu.AbstractC6004a
    public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
        return new TrackingEventUtilsKt$obfuscatePayload$aesCipher$1(this.$aesKey, this.$iv, interfaceC4681b);
    }

    @Override // gu.AbstractC6004a
    public final Object invokeSuspend(Object obj) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C5447c.m24843e();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C13947o.m52701b(obj);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.$aesKey, new GCMParameterSpec(Barcode.FORMAT_ITF, this.$iv));
        return cipher;
    }

    @Override // p638kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Cipher> interfaceC4681b) {
        return ((TrackingEventUtilsKt$obfuscatePayload$aesCipher$1) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
    }
}

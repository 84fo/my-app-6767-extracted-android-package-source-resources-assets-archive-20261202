package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2767b<MessageType extends InterfaceC2819s0> implements InterfaceC2766a1<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final C2809p f10872a = C2809p.m14392b();

    /* JADX INFO: renamed from: c */
    public final MessageType m13750c(MessageType messagetype) throws C2768b0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m13751d(messagetype).m14340a().m13766k(messagetype);
    }

    /* JADX INFO: renamed from: d */
    public final C2802m1 m13751d(MessageType messagetype) {
        return messagetype instanceof AbstractC2764a ? ((AbstractC2764a) messagetype).m13730l() : new C2802m1(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo13749b(AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (MessageType) m13750c(m13753f(abstractC2785h, c2809p));
    }

    /* JADX INFO: renamed from: f */
    public MessageType m13753f(AbstractC2785h abstractC2785h, C2809p c2809p) throws C2768b0 {
        AbstractC2788i abstractC2788iMo13922m = abstractC2785h.mo13922m();
        MessageType messagetypeMo13748a = mo13748a(abstractC2788iMo13922m, c2809p);
        try {
            abstractC2788iMo13922m.mo13952a(0);
            return messagetypeMo13748a;
        } catch (C2768b0 e10) {
            throw e10.m13766k(messagetypeMo13748a);
        }
    }
}

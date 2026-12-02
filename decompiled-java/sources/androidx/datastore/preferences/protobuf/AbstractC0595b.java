package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InterfaceC0644r0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0595b<MessageType extends InterfaceC0644r0> implements InterfaceC0663z0<MessageType> {

    /* JADX INFO: renamed from: a */
    public static final C0634o f2500a = C0634o.m3150b();

    /* JADX INFO: renamed from: c */
    public final MessageType m2592c(MessageType messagetype) throws C0593a0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m2593d(messagetype).m3124a().m2590k(messagetype);
    }

    /* JADX INFO: renamed from: d */
    public final C0630m1 m2593d(MessageType messagetype) {
        return messagetype instanceof AbstractC0592a ? ((AbstractC0592a) messagetype).m2569m() : new C0630m1(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0663z0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo2591a(AbstractC0610g abstractC0610g, C0634o c0634o) {
        return (MessageType) m2592c(m2595f(abstractC0610g, c0634o));
    }

    /* JADX INFO: renamed from: f */
    public MessageType m2595f(AbstractC0610g abstractC0610g, C0634o c0634o) throws C0593a0 {
        AbstractC0613h abstractC0613hMo2692m = abstractC0610g.mo2692m();
        MessageType messagetypeMo3451b = mo3451b(abstractC0613hMo2692m, c0634o);
        try {
            abstractC0613hMo2692m.mo2730a(0);
            return messagetypeMo3451b;
        } catch (C0593a0 e10) {
            throw e10.m2590k(messagetypeMo3451b);
        }
    }
}

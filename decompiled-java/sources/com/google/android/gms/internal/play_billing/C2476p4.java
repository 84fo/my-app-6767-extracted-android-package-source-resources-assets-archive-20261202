package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC2520t4;
import com.google.android.gms.internal.play_billing.C2476p4;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p4 */
/* JADX INFO: loaded from: classes.dex */
public class C2476p4<MessageType extends AbstractC2520t4<MessageType, BuilderType>, BuilderType extends C2476p4<MessageType, BuilderType>> extends AbstractC2321b3<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a */
    public final AbstractC2520t4 f9355a;

    /* JADX INFO: renamed from: b */
    public AbstractC2520t4 f9356b;

    public C2476p4(MessageType messagetype) {
        this.f9355a = messagetype;
        if (messagetype.m12132l()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f9356b = messagetype.m12137u();
    }

    /* JADX INFO: renamed from: b */
    public static void m12020b(Object obj, Object obj2) {
        C2357e6.m11756a().m11757b(obj.getClass()).mo11594c(obj, obj2);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C2476p4 clone() {
        C2476p4 c2476p4 = (C2476p4) this.f9355a.mo11648p(5, null, null);
        c2476p4.f9356b = mo12022g();
        return c2476p4;
    }

    /* JADX INFO: renamed from: i */
    public final C2476p4 m12023i(AbstractC2520t4 abstractC2520t4) {
        if (!this.f9355a.equals(abstractC2520t4)) {
            if (!this.f9356b.m12132l()) {
                m12027p();
            }
            m12020b(this.f9356b, abstractC2520t4);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final MessageType m12024k() {
        MessageType messagetype = (MessageType) mo12022g();
        if (messagetype.zzo()) {
            return messagetype;
        }
        throw new C2511s6(messagetype);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2554w5
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageType mo12022g() {
        if (!this.f9356b.m12132l()) {
            return (MessageType) this.f9356b;
        }
        this.f9356b.m12127A();
        return (MessageType) this.f9356b;
    }

    /* JADX INFO: renamed from: o */
    public final void m12026o() {
        if (this.f9356b.m12132l()) {
            return;
        }
        m12027p();
    }

    /* JADX INFO: renamed from: p */
    public void m12027p() {
        AbstractC2520t4 abstractC2520t4M12137u = this.f9355a.m12137u();
        m12020b(abstractC2520t4M12137u, this.f9356b);
        this.f9356b = abstractC2520t4M12137u;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2576y5
    public final boolean zzo() {
        return AbstractC2520t4.m12120o(this.f9356b, false);
    }
}

package p638kotlin.jvm.internal;

import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12977k;

/* JADX INFO: renamed from: kotlin.jvm.internal.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7276v extends AbstractC7278x implements InterfaceC12977k {
    public AbstractC7276v() {
    }

    @Override // p575xu.InterfaceC12977k
    /* JADX INFO: renamed from: c */
    public InterfaceC12977k.a mo30388c() {
        ((InterfaceC12977k) getReflected()).mo30388c();
        return null;
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12968b computeReflected() {
        return C7252d0.m30329h(this);
    }

    @Override // p638kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return mo30389o(obj, obj2);
    }

    public AbstractC7276v(Class cls, String str, String str2, int i10) {
        super(AbstractC7251d.NO_RECEIVER, cls, str, str2, i10);
    }
}

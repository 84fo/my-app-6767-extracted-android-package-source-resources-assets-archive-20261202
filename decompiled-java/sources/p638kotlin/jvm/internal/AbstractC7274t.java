package p638kotlin.jvm.internal;

import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12976j;

/* JADX INFO: renamed from: kotlin.jvm.internal.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7274t extends AbstractC7278x implements InterfaceC12976j {
    public AbstractC7274t() {
    }

    @Override // p575xu.InterfaceC12976j
    /* JADX INFO: renamed from: c */
    public InterfaceC12976j.a mo30387c() {
        ((InterfaceC12976j) getReflected()).mo30387c();
        return null;
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12968b computeReflected() {
        return C7252d0.m30328g(this);
    }

    @Override // p638kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public AbstractC7274t(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}

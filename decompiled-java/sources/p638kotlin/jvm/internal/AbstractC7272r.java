package p638kotlin.jvm.internal;

import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12975i;

/* JADX INFO: renamed from: kotlin.jvm.internal.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7272r extends AbstractC7278x implements InterfaceC12975i {
    public AbstractC7272r() {
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12968b computeReflected() {
        return C7252d0.m30327f(this);
    }

    @Override // p638kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public AbstractC7272r(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}

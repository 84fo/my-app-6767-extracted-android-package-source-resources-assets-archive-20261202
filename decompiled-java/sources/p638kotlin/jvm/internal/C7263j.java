package p638kotlin.jvm.internal;

import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12973g;

/* JADX INFO: renamed from: kotlin.jvm.internal.j */
/* JADX INFO: loaded from: classes2.dex */
public class C7263j extends AbstractC7251d implements InterfaceC7261i, InterfaceC12973g {
    private final int arity;
    private final int flags;

    public C7263j(int i10) {
        this(i10, AbstractC7251d.NO_RECEIVER, null, null, null, 0);
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12968b computeReflected() {
        return C7252d0.m30322a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7263j) {
            C7263j c7263j = (C7263j) obj;
            return getName().equals(c7263j.getName()) && getSignature().equals(c7263j.getSignature()) && this.flags == c7263j.flags && this.arity == c7263j.arity && Intrinsics.m30301c(getBoundReceiver(), c7263j.getBoundReceiver()) && Intrinsics.m30301c(getOwner(), c7263j.getOwner());
        }
        if (obj instanceof InterfaceC12973g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p638kotlin.jvm.internal.InterfaceC7261i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // p575xu.InterfaceC12973g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p575xu.InterfaceC12973g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p575xu.InterfaceC12973g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p575xu.InterfaceC12973g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d, p575xu.InterfaceC12968b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC12968b interfaceC12968bCompute = compute();
        if (interfaceC12968bCompute != this) {
            return interfaceC12968bCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C7263j(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12973g getReflected() {
        return (InterfaceC12973g) super.getReflected();
    }

    public C7263j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}

package p638kotlin.jvm.internal;

import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12978l;

/* JADX INFO: renamed from: kotlin.jvm.internal.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7278x extends AbstractC7251d implements InterfaceC12978l {

    /* JADX INFO: renamed from: a */
    public final boolean f28175a;

    public AbstractC7278x() {
        this.f28175a = false;
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    public InterfaceC12968b compute() {
        return this.f28175a ? this : super.compute();
    }

    @Override // p638kotlin.jvm.internal.AbstractC7251d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC12978l getReflected() {
        if (this.f28175a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (InterfaceC12978l) super.getReflected();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7278x) {
            AbstractC7278x abstractC7278x = (AbstractC7278x) obj;
            return getOwner().equals(abstractC7278x.getOwner()) && getName().equals(abstractC7278x.getName()) && getSignature().equals(abstractC7278x.getSignature()) && Intrinsics.m30301c(getBoundReceiver(), abstractC7278x.getBoundReceiver());
        }
        if (obj instanceof InterfaceC12978l) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        InterfaceC12968b interfaceC12968bCompute = compute();
        if (interfaceC12968bCompute != this) {
            return interfaceC12968bCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public AbstractC7278x(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f28175a = (i10 & 2) == 2;
    }
}

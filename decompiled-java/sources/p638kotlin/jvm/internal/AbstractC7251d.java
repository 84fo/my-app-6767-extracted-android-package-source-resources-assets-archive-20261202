package p638kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import p349ou.C9808b;
import p575xu.EnumC12981o;
import p575xu.InterfaceC12968b;
import p575xu.InterfaceC12972f;
import p575xu.InterfaceC12979m;

/* JADX INFO: renamed from: kotlin.jvm.internal.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7251d implements InterfaceC12968b, Serializable {
    public static final Object NO_RECEIVER = a.f28157a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC12968b reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.d$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        public static final a f28157a = new a();
    }

    public AbstractC7251d() {
        this(NO_RECEIVER);
    }

    @Override // p575xu.InterfaceC12968b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p575xu.InterfaceC12968b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC12968b compute() {
        InterfaceC12968b interfaceC12968b = this.reflected;
        if (interfaceC12968b != null) {
            return interfaceC12968b;
        }
        InterfaceC12968b interfaceC12968bComputeReflected = computeReflected();
        this.reflected = interfaceC12968bComputeReflected;
        return interfaceC12968bComputeReflected;
    }

    public abstract InterfaceC12968b computeReflected();

    @Override // p575xu.InterfaceC12967a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p575xu.InterfaceC12968b
    public String getName() {
        return this.name;
    }

    public InterfaceC12972f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C7252d0.m30324c(cls) : C7252d0.m30323b(cls);
    }

    @Override // p575xu.InterfaceC12968b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC12968b getReflected() {
        InterfaceC12968b interfaceC12968bCompute = compute();
        if (interfaceC12968bCompute != this) {
            return interfaceC12968bCompute;
        }
        throw new C9808b();
    }

    @Override // p575xu.InterfaceC12968b
    public InterfaceC12979m getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p575xu.InterfaceC12968b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p575xu.InterfaceC12968b
    public EnumC12981o getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p575xu.InterfaceC12968b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p575xu.InterfaceC12968b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p575xu.InterfaceC12968b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p575xu.InterfaceC12968b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public AbstractC7251d(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC7251d(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}

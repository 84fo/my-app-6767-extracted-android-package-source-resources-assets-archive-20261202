package gu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gu.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH$¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR!\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m29992d2 = {"Lgu/a;", "Leu/b;", BuildConfig.FLAVOR, "Lgu/e;", "Ljava/io/Serializable;", "completion", "<init>", "(Leu/b;)V", "Lzt/n;", "result", BuildConfig.FLAVOR, "resumeWith", "(Ljava/lang/Object;)V", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "create", "(Leu/b;)Leu/b;", "value", "(Ljava/lang/Object;Leu/b;)Leu/b;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Leu/b;", "getCompletion", "()Leu/b;", "getCallerFrame", "()Lgu/e;", "callerFrame", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC6004a implements InterfaceC4681b<Object>, InterfaceC6008e, Serializable {

    @Nullable
    private final InterfaceC4681b<Object> completion;

    public AbstractC6004a(@Nullable InterfaceC4681b<Object> interfaceC4681b) {
        this.completion = interfaceC4681b;
    }

    @NotNull
    public InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<Object> interfaceC4681b = this.completion;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Nullable
    public final InterfaceC4681b<Object> getCompletion() {
        return this.completion;
    }

    @Nullable
    public StackTraceElement getStackTraceElement() {
        return C6010g.m26372c(this);
    }

    @Nullable
    public abstract Object invokeSuspend(@NotNull Object result);

    public void releaseIntercepted() {
    }

    @Override // eu.InterfaceC4681b
    public final void resumeWith(@NotNull Object result) {
        InterfaceC4681b<Object> interfaceC4681b = this;
        while (true) {
            C6011h.m26374b(interfaceC4681b);
            AbstractC6004a abstractC6004a = (AbstractC6004a) interfaceC4681b;
            InterfaceC4681b<Object> interfaceC4681b2 = abstractC6004a.completion;
            Intrinsics.checkNotNull(interfaceC4681b2);
            try {
                Object objInvokeSuspend = abstractC6004a.invokeSuspend(result);
                if (objInvokeSuspend == C5447c.m24843e()) {
                    return;
                } else {
                    result = C13946n.m52691b(objInvokeSuspend);
                }
            } catch (Throwable th2) {
                C13946n.Companion companion = C13946n.INSTANCE;
                result = C13946n.m52691b(C13947o.m52700a(th2));
            }
            abstractC6004a.releaseIntercepted();
            if (!(interfaceC4681b2 instanceof AbstractC6004a)) {
                interfaceC4681b2.resumeWith(result);
                return;
            }
            interfaceC4681b = interfaceC4681b2;
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    @NotNull
    public InterfaceC4681b<Unit> create(@Nullable Object value, @NotNull InterfaceC4681b<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}

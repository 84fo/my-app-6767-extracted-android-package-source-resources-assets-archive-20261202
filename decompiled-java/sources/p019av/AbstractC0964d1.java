package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6033i;
import p157gv.C6040l0;
import p203iv.AbstractRunnableC6684h;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.d1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m29992d2 = {"Lav/d1;", "T", "Liv/h;", "Lkotlinx/coroutines/SchedulerTask;", BuildConfig.FLAVOR, "resumeMode", "<init>", "(I)V", BuildConfig.FLAVOR, "k", "()Ljava/lang/Object;", "takenState", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "h", "(Ljava/lang/Throwable;)V", "c", "I", "Leu/b;", "e", "()Leu/b;", "delegate", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC0964d1<T> extends AbstractRunnableC6684h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int resumeMode;

    public AbstractC0964d1(int i10) {
        this.resumeMode = i10;
    }

    /* JADX INFO: renamed from: a */
    public void mo5608a(@Nullable Object takenState, @NotNull Throwable cause) {
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract InterfaceC4681b<T> mo5609e();

    @Nullable
    /* JADX INFO: renamed from: f */
    public Throwable mo5610f(@Nullable Object state) {
        C0958c0 c0958c0 = state instanceof C0958c0 ? (C0958c0) state : null;
        if (c0958c0 != null) {
            return c0958c0.cause;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public <T> T mo5611g(@Nullable Object state) {
        return state;
    }

    /* JADX INFO: renamed from: h */
    public final void m5612h(@NotNull Throwable exception) {
        C1013n0.m5846a(mo5609e().getContext(), new C1033s0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public abstract Object mo5613k();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC4681b<T> interfaceC4681bMo5609e = mo5609e();
            Intrinsics.m30302d(interfaceC4681bMo5609e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C6033i c6033i = (C6033i) interfaceC4681bMo5609e;
            InterfaceC4681b<T> interfaceC4681b = c6033i.continuation;
            Object obj = c6033i.countOrElement;
            CoroutineContext context = interfaceC4681b.getContext();
            Object objM26458i = C6040l0.m26458i(context, obj);
            InterfaceC0965d2 interfaceC0965d2 = null;
            C0991i3<?> c0991i3M5730m = objM26458i != C6040l0.f23304a ? C0993j0.m5730m(interfaceC4681b, context, objM26458i) : null;
            try {
                CoroutineContext context2 = interfaceC4681b.getContext();
                Object objMo5613k = mo5613k();
                Throwable thMo5610f = mo5610f(objMo5613k);
                if (thMo5610f == null && C0969e1.m5645b(this.resumeMode)) {
                    interfaceC0965d2 = (InterfaceC0965d2) context2.get(InterfaceC0965d2.INSTANCE);
                }
                if (interfaceC0965d2 != null && !interfaceC0965d2.mo5574b()) {
                    CancellationException cancellationExceptionMo5618k = interfaceC0965d2.mo5618k();
                    mo5608a(objMo5613k, cancellationExceptionMo5618k);
                    C13946n.Companion companion = C13946n.INSTANCE;
                    interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(cancellationExceptionMo5618k)));
                } else if (thMo5610f != null) {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(thMo5610f)));
                } else {
                    C13946n.Companion companion3 = C13946n.INSTANCE;
                    interfaceC4681b.resumeWith(C13946n.m52691b(mo5611g(objMo5613k)));
                }
                Unit unit = Unit.f28062a;
            } finally {
                if (c0991i3M5730m == null || c0991i3M5730m.m5713Y0()) {
                    C6040l0.m26455f(context, objM26458i);
                }
            }
        } catch (C0954b1 e10) {
            C1013n0.m5846a(mo5609e().getContext(), e10.getCause());
        } catch (Throwable th2) {
            m5612h(th2);
        }
    }
}

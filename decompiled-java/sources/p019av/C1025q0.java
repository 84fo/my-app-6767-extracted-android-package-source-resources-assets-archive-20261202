package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p157gv.C6018a0;
import p157gv.CoroutineScope;
import p182hv.C6365b;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.q0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001b\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u001b\u0010!\u001a\u00020\u001d*\u00020\u00008F¢\u0006\f\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m29992d2 = {"Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", "j", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;)Lav/p0;", "b", "()Lav/p0;", "R", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "block", "g", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/CoroutineContext;)Lav/p0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", BuildConfig.FLAVOR, "d", "(Lav/p0;Ljava/util/concurrent/CancellationException;)V", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "c", "(Lav/p0;Ljava/lang/String;Ljava/lang/Throwable;)V", "h", "(Lav/p0;)V", BuildConfig.FLAVOR, "i", "(Lav/p0;)Z", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1025q0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1021p0 m5911a(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC0965d2.INSTANCE) == null) {
            coroutineContext = coroutineContext.plus(C0985h2.m5687b(null, 1, null));
        }
        return new CoroutineScope(coroutineContext);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC1021p0 m5912b() {
        return new CoroutineScope(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5663c()));
    }

    /* JADX INFO: renamed from: c */
    public static final void m5913c(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull String str, @Nullable Throwable th2) {
        m5914d(interfaceC1021p0, C1030r1.m5931a(str, th2));
    }

    /* JADX INFO: renamed from: d */
    public static final void m5914d(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable CancellationException cancellationException) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) interfaceC1021p0.getCoroutineContext().get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            interfaceC0965d2.mo5615c(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC1021p0).toString());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m5915e(InterfaceC1021p0 interfaceC1021p0, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        m5913c(interfaceC1021p0, str, th2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m5916f(InterfaceC1021p0 interfaceC1021p0, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        m5914d(interfaceC1021p0, cancellationException);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final <R> Object m5917g(@NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        C6018a0 c6018a0 = new C6018a0(interfaceC4681b.getContext(), interfaceC4681b);
        Object objM27386d = C6365b.m27386d(c6018a0, c6018a0, function2);
        if (objM27386d == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM27386d;
    }

    /* JADX INFO: renamed from: h */
    public static final void m5918h(@NotNull InterfaceC1021p0 interfaceC1021p0) {
        C0980g2.m5673i(interfaceC1021p0.getCoroutineContext());
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m5919i(@NotNull InterfaceC1021p0 interfaceC1021p0) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) interfaceC1021p0.getCoroutineContext().get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            return interfaceC0965d2.mo5574b();
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final InterfaceC1021p0 m5920j(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext) {
        return new CoroutineScope(interfaceC1021p0.getCoroutineContext().plus(coroutineContext));
    }
}

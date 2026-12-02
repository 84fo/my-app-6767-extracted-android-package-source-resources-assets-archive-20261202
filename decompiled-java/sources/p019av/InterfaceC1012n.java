package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: av.n */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002JO\u0010\f\u001a\u0004\u0018\u00010\u0005\"\b\b\u0001\u0010\u0003*\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H'¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\bH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\n2\u0018\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\n0\u0018j\u0002`\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0004\u001a\u00028\u0000H'¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\n*\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\bH'¢\u0006\u0004\b \u0010!JC\u0010\"\u001a\u00020\n\"\b\b\u0001\u0010\u0003*\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H&¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)"}, m29992d2 = {"Lav/n;", "T", "Leu/b;", "R", "value", BuildConfig.FLAVOR, "idempotent", "Lkotlin/Function3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "onCancellation", "J", "(Ljava/lang/Object;Ljava/lang/Object;Lpu/n;)Ljava/lang/Object;", "exception", "l", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "L", "(Ljava/lang/Object;)V", "cause", BuildConfig.FLAVOR, "t", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "j", "(Lkotlin/jvm/functions/Function1;)V", "Lav/l0;", "D", "(Lav/l0;Ljava/lang/Object;)V", "i", "(Lav/l0;Ljava/lang/Throwable;)V", "C", "(Ljava/lang/Object;Lpu/n;)V", "b", "()Z", "isActive", "d", "isCompleted", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC1012n<T> extends InterfaceC4681b<T> {

    /* JADX INFO: renamed from: av.n$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m5845a(InterfaceC1012n interfaceC1012n, Throwable th2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th2 = null;
            }
            return interfaceC1012n.mo5844t(th2);
        }
    }

    /* JADX INFO: renamed from: C */
    <R extends T> void mo5835C(R value, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation);

    /* JADX INFO: renamed from: D */
    void mo5836D(@NotNull AbstractC1003l0 abstractC1003l0, T t8);

    @Nullable
    /* JADX INFO: renamed from: J */
    <R extends T> Object mo5837J(R value, @Nullable Object idempotent, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation);

    /* JADX INFO: renamed from: L */
    void mo5838L(@NotNull Object token);

    /* JADX INFO: renamed from: b */
    boolean mo5839b();

    /* JADX INFO: renamed from: d */
    boolean mo5840d();

    /* JADX INFO: renamed from: i */
    void mo5841i(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull Throwable th2);

    /* JADX INFO: renamed from: j */
    void mo5842j(@NotNull Function1<? super Throwable, Unit> handler);

    @Nullable
    /* JADX INFO: renamed from: l */
    Object mo5843l(@NotNull Throwable exception);

    /* JADX INFO: renamed from: t */
    boolean mo5844t(@Nullable Throwable cause);
}

package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: av.d2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 (2\u00020\u0001:\u0001\u001fJ\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH¦@¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\bR\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\bR\u0014\u0010#\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, m29992d2 = {"Lav/d2;", "Lkotlin/coroutines/CoroutineContext$Element;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "k", "()Ljava/util/concurrent/CancellationException;", BuildConfig.FLAVOR, "start", "()Z", "cause", BuildConfig.FLAVOR, "c", "(Ljava/util/concurrent/CancellationException;)V", "Lav/w;", "child", "Lav/u;", "E", "(Lav/w;)Lav/u;", "z", "(Leu/b;)Ljava/lang/Object;", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lav/i1;", "o", "(Lkotlin/jvm/functions/Function1;)Lav/i1;", "onCancelling", "invokeImmediately", "h", "(ZZLkotlin/jvm/functions/Function1;)Lav/i1;", "b", "isActive", "d", "isCompleted", "isCancelled", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "Ao", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC0965d2 extends CoroutineContext.Element {

    /* JADX INFO: renamed from: Ao, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f4327a;

    /* JADX INFO: renamed from: av.d2$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m5621a(InterfaceC0965d2 interfaceC0965d2, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC0965d2.mo5615c(cancellationException);
        }

        /* JADX INFO: renamed from: b */
        public static <R> R m5622b(@NotNull InterfaceC0965d2 interfaceC0965d2, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.C7235a.m30270a(interfaceC0965d2, r10, function2);
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public static <E extends CoroutineContext.Element> E m5623c(@NotNull InterfaceC0965d2 interfaceC0965d2, @NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
            return (E) CoroutineContext.Element.C7235a.m30271b(interfaceC0965d2, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public static CoroutineContext m5624d(@NotNull InterfaceC0965d2 interfaceC0965d2, @NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
            return CoroutineContext.Element.C7235a.m30272c(interfaceC0965d2, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public static CoroutineContext m5625e(@NotNull InterfaceC0965d2 interfaceC0965d2, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.C7235a.m30273d(interfaceC0965d2, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: av.d2$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Lav/d2$b;", "Lkotlin/coroutines/CoroutineContext$b;", "Lav/d2;", "<init>", "()V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion implements CoroutineContext.InterfaceC7237b<InterfaceC0965d2> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f4327a = new Companion();
    }

    @NotNull
    /* JADX INFO: renamed from: E */
    InterfaceC1040u mo5614E(@NotNull InterfaceC1048w child);

    /* JADX INFO: renamed from: b */
    boolean mo5574b();

    /* JADX INFO: renamed from: c */
    void mo5615c(@Nullable CancellationException cause);

    /* JADX INFO: renamed from: d */
    boolean mo5616d();

    @NotNull
    Sequence<InterfaceC0965d2> getChildren();

    @NotNull
    /* JADX INFO: renamed from: h */
    InterfaceC0989i1 mo5617h(boolean onCancelling, boolean invokeImmediately, @NotNull Function1<? super Throwable, Unit> handler);

    boolean isCancelled();

    @NotNull
    /* JADX INFO: renamed from: k */
    CancellationException mo5618k();

    @NotNull
    /* JADX INFO: renamed from: o */
    InterfaceC0989i1 mo5619o(@NotNull Function1<? super Throwable, Unit> handler);

    boolean start();

    @Nullable
    /* JADX INFO: renamed from: z */
    Object mo5620z(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b);
}

package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.a3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lav/a3;", "S", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "context", "updateThreadContext", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "oldState", BuildConfig.FLAVOR, "restoreThreadContext", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC0951a3<S> extends CoroutineContext.Element {

    /* JADX INFO: renamed from: av.a3$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <S, R> R m5583a(@NotNull InterfaceC0951a3<S> interfaceC0951a3, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.C7235a.m30270a(interfaceC0951a3, r10, function2);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public static <S, E extends CoroutineContext.Element> E m5584b(@NotNull InterfaceC0951a3<S> interfaceC0951a3, @NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
            return (E) CoroutineContext.Element.C7235a.m30271b(interfaceC0951a3, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public static <S> CoroutineContext m5585c(@NotNull InterfaceC0951a3<S> interfaceC0951a3, @NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
            return CoroutineContext.Element.C7235a.m30272c(interfaceC0951a3, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public static <S> CoroutineContext m5586d(@NotNull InterfaceC0951a3<S> interfaceC0951a3, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.C7235a.m30273d(interfaceC0951a3, coroutineContext);
        }
    }

    void restoreThreadContext(@NotNull CoroutineContext context, S oldState);

    S updateThreadContext(@NotNull CoroutineContext context);
}

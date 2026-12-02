package p019av;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.f0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lav/f0;", "S", "Lav/a3;", "copyForChild", "()Lav/f0;", "Lkotlin/coroutines/CoroutineContext$Element;", "overwritingElement", "Lkotlin/coroutines/CoroutineContext;", "mergeForChild", "(Lkotlin/coroutines/CoroutineContext$Element;)Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC0973f0<S> extends InterfaceC0951a3<S> {

    /* JADX INFO: renamed from: av.f0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <S, R> R m5652a(@NotNull InterfaceC0973f0<S> interfaceC0973f0, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) InterfaceC0951a3.a.m5583a(interfaceC0973f0, r10, function2);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public static <S, E extends CoroutineContext.Element> E m5653b(@NotNull InterfaceC0973f0<S> interfaceC0973f0, @NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
            return (E) InterfaceC0951a3.a.m5584b(interfaceC0973f0, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public static <S> CoroutineContext m5654c(@NotNull InterfaceC0973f0<S> interfaceC0973f0, @NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
            return InterfaceC0951a3.a.m5585c(interfaceC0973f0, interfaceC7237b);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public static <S> CoroutineContext m5655d(@NotNull InterfaceC0973f0<S> interfaceC0973f0, @NotNull CoroutineContext coroutineContext) {
            return InterfaceC0951a3.a.m5586d(interfaceC0973f0, coroutineContext);
        }
    }

    @NotNull
    InterfaceC0973f0<S> copyForChild();

    @NotNull
    CoroutineContext mergeForChild(@NotNull CoroutineContext.Element overwritingElement);
}

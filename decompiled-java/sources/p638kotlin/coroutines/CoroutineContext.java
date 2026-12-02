package p638kotlin.coroutines;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext$Element;", "E", "Lkotlin/coroutines/CoroutineContext$b;", "key", "get", "(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "context", "plus", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "minusKey", "(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext;", "b", "Element", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface CoroutineContext {

    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "E", "Lkotlin/coroutines/CoroutineContext$b;", "key", "get", "(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface Element extends CoroutineContext {

        /* JADX INFO: renamed from: kotlin.coroutines.CoroutineContext$Element$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C7235a {
            /* JADX INFO: renamed from: a */
            public static <R> R m30270a(@NotNull Element element, R r10, @NotNull Function2<? super R, ? super Element, ? extends R> operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                return operation.invoke(r10, element);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Nullable
            /* JADX INFO: renamed from: b */
            public static <E extends Element> E m30271b(@NotNull Element element, @NotNull InterfaceC7237b<E> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.m30301c(element.getKey(), key)) {
                    return null;
                }
                Intrinsics.m30302d(element, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return element;
            }

            @NotNull
            /* JADX INFO: renamed from: c */
            public static CoroutineContext m30272c(@NotNull Element element, @NotNull InterfaceC7237b<?> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Intrinsics.m30301c(element.getKey(), key) ? C7242e.f28124a : element;
            }

            @NotNull
            /* JADX INFO: renamed from: d */
            public static CoroutineContext m30273d(@NotNull Element element, @NotNull CoroutineContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C7236a.m30275b(element, context);
            }
        }

        @Override // p638kotlin.coroutines.CoroutineContext
        @Nullable
        <E extends Element> E get(@NotNull InterfaceC7237b<E> key);

        @NotNull
        InterfaceC7237b<?> getKey();
    }

    /* JADX INFO: renamed from: kotlin.coroutines.CoroutineContext$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C7236a {
        @NotNull
        /* JADX INFO: renamed from: b */
        public static CoroutineContext m30275b(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context == C7242e.f28124a ? coroutineContext : (CoroutineContext) context.fold(coroutineContext, new Function2() { // from class: eu.d
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CoroutineContext.C7236a.m30276c((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static CoroutineContext m30276c(CoroutineContext acc, Element element) {
            Intrinsics.checkNotNullParameter(acc, "acc");
            Intrinsics.checkNotNullParameter(element, "element");
            CoroutineContext coroutineContextMinusKey = acc.minusKey(element.getKey());
            C7242e c7242e = C7242e.f28124a;
            if (coroutineContextMinusKey == c7242e) {
                return element;
            }
            InterfaceC7241d.Companion bVar = InterfaceC7241d.INSTANCE;
            InterfaceC7241d interfaceC7241d = (InterfaceC7241d) coroutineContextMinusKey.get(bVar);
            if (interfaceC7241d == null) {
                return new C7240c(coroutineContextMinusKey, element);
            }
            CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(bVar);
            return coroutineContextMinusKey2 == c7242e ? new C7240c(element, interfaceC7241d) : new C7240c(new C7240c(coroutineContextMinusKey2, element), interfaceC7241d);
        }
    }

    /* JADX INFO: renamed from: kotlin.coroutines.CoroutineContext$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext$b;", "Lkotlin/coroutines/CoroutineContext$Element;", "E", BuildConfig.FLAVOR, "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface InterfaceC7237b<E extends Element> {
    }

    <R> R fold(R initial, @NotNull Function2<? super R, ? super Element, ? extends R> operation);

    @Nullable
    <E extends Element> E get(@NotNull InterfaceC7237b<E> key);

    @NotNull
    CoroutineContext minusKey(@NotNull InterfaceC7237b<?> key);

    @NotNull
    CoroutineContext plus(@NotNull CoroutineContext context);
}

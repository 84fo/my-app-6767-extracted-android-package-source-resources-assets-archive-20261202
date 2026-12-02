package p638kotlin.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lkotlin/coroutines/a;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext$b;", "key", "<init>", "(Lkotlin/coroutines/CoroutineContext$b;)V", "Lkotlin/coroutines/CoroutineContext$b;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC7238a implements CoroutineContext.Element {

    @NotNull
    private final CoroutineContext.InterfaceC7237b<?> key;

    public AbstractC7238a(@NotNull CoroutineContext.InterfaceC7237b<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    public /* bridge */ <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.C7235a.m30270a(this, r10, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, p638kotlin.coroutines.CoroutineContext
    @Nullable
    public /* bridge */ <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
        return (E) CoroutineContext.Element.C7235a.m30271b(this, interfaceC7237b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.InterfaceC7237b<?> getKey() {
        return this.key;
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public /* bridge */ CoroutineContext minusKey(@NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
        return CoroutineContext.Element.C7235a.m30272c(this, interfaceC7237b);
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public /* bridge */ CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7235a.m30273d(this, coroutineContext);
    }
}

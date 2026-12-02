package p638kotlin.coroutines;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m29992d2 = {"Lkotlin/coroutines/d;", "Lkotlin/coroutines/CoroutineContext$Element;", "T", "Leu/b;", "continuation", "K", "(Leu/b;)Leu/b;", BuildConfig.FLAVOR, "n", "(Leu/b;)V", "No", "b", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC7241d extends CoroutineContext.Element {

    /* JADX INFO: renamed from: No, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f28123a;

    /* JADX INFO: renamed from: kotlin.coroutines.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {
        @Nullable
        /* JADX INFO: renamed from: a */
        public static <E extends CoroutineContext.Element> E m30284a(@NotNull InterfaceC7241d interfaceC7241d, @NotNull CoroutineContext.InterfaceC7237b<E> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof AbstractC7239b)) {
                if (InterfaceC7241d.INSTANCE != key) {
                    return null;
                }
                Intrinsics.m30302d(interfaceC7241d, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC7241d;
            }
            AbstractC7239b abstractC7239b = (AbstractC7239b) key;
            if (abstractC7239b.m30277a(interfaceC7241d.getKey())) {
                E e10 = (E) abstractC7239b.m30278b(interfaceC7241d);
                if (e10 instanceof CoroutineContext.Element) {
                    return e10;
                }
            }
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public static CoroutineContext m30285b(@NotNull InterfaceC7241d interfaceC7241d, @NotNull CoroutineContext.InterfaceC7237b<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof AbstractC7239b)) {
                return InterfaceC7241d.INSTANCE == key ? C7242e.f28124a : interfaceC7241d;
            }
            AbstractC7239b abstractC7239b = (AbstractC7239b) key;
            return (!abstractC7239b.m30277a(interfaceC7241d.getKey()) || abstractC7239b.m30278b(interfaceC7241d) == null) ? interfaceC7241d : C7242e.f28124a;
        }
    }

    /* JADX INFO: renamed from: kotlin.coroutines.d$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Lkotlin/coroutines/d$b;", "Lkotlin/coroutines/CoroutineContext$b;", "Lkotlin/coroutines/d;", "<init>", "()V", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements CoroutineContext.InterfaceC7237b<InterfaceC7241d> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f28123a = new Companion();
    }

    @NotNull
    /* JADX INFO: renamed from: K */
    <T> InterfaceC4681b<T> mo5816K(@NotNull InterfaceC4681b<? super T> continuation);

    /* JADX INFO: renamed from: n */
    void mo5819n(@NotNull InterfaceC4681b<?> continuation);
}

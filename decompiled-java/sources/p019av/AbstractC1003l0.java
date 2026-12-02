package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6033i;
import p157gv.C6035j;
import p157gv.C6039l;
import p157gv.C6041m;
import p638kotlin.Metadata;
import p638kotlin.coroutines.AbstractC7238a;
import p638kotlin.coroutines.AbstractC7239b;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.l0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00152\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, m29992d2 = {"Lav/l0;", "Lkotlin/coroutines/a;", "Lkotlin/coroutines/d;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "N", "(Lkotlin/coroutines/CoroutineContext;)Z", BuildConfig.FLAVOR, "parallelism", BuildConfig.FLAVOR, "name", "Q", "(ILjava/lang/String;)Lav/l0;", "O", "(I)Lav/l0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "L", "T", "Leu/b;", "continuation", "K", "(Leu/b;)Leu/b;", "n", "(Leu/b;)V", "toString", "()Ljava/lang/String;", "b", "a", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1003l0 extends AbstractC7238a implements InterfaceC7241d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: av.l0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lav/l0$a;", "Lkotlin/coroutines/b;", "Lkotlin/coroutines/d;", "Lav/l0;", "<init>", "()V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion extends AbstractC7239b<InterfaceC7241d, AbstractC1003l0> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static final AbstractC1003l0 m5821d(CoroutineContext.Element element) {
            if (element instanceof AbstractC1003l0) {
                return (AbstractC1003l0) element;
            }
            return null;
        }

        public Companion() {
            super(InterfaceC7241d.INSTANCE, new Function1() { // from class: av.k0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC1003l0.Companion.m5821d((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public AbstractC1003l0() {
        super(InterfaceC7241d.INSTANCE);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ AbstractC1003l0 m5815T(AbstractC1003l0 abstractC1003l0, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return abstractC1003l0.mo5700Q(i10, str);
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block);

    @Override // p638kotlin.coroutines.InterfaceC7241d
    @NotNull
    /* JADX INFO: renamed from: K */
    public final <T> InterfaceC4681b<T> mo5816K(@NotNull InterfaceC4681b<? super T> continuation) {
        return new C6033i(this, continuation);
    }

    /* JADX INFO: renamed from: L */
    public void mo5817L(@NotNull CoroutineContext context, @NotNull Runnable block) {
        C6035j.m26437c(this, context, block);
    }

    /* JADX INFO: renamed from: N */
    public boolean mo4964N(@NotNull CoroutineContext context) {
        return true;
    }

    /* JADX INFO: renamed from: O */
    public /* synthetic */ AbstractC1003l0 m5818O(int parallelism) {
        return mo5700Q(parallelism, null);
    }

    @NotNull
    /* JADX INFO: renamed from: Q */
    public AbstractC1003l0 mo5700Q(int parallelism, @Nullable String name) {
        C6041m.m26459a(parallelism);
        return new C6039l(this, parallelism, name);
    }

    @Override // p638kotlin.coroutines.AbstractC7238a, kotlin.coroutines.CoroutineContext.Element, p638kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
        return (E) InterfaceC7241d.a.m30284a(this, interfaceC7237b);
    }

    @Override // p638kotlin.coroutines.AbstractC7238a, p638kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
        return InterfaceC7241d.a.m30285b(this, interfaceC7237b);
    }

    @Override // p638kotlin.coroutines.InterfaceC7241d
    /* JADX INFO: renamed from: n */
    public final void mo5819n(@NotNull InterfaceC4681b<?> continuation) {
        Intrinsics.m30302d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C6033i) continuation).m26433u();
    }

    @NotNull
    public String toString() {
        return C1037t0.m5934a(this) + '@' + C1037t0.m5935b(this);
    }
}

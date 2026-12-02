package p006a5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5640c;
import p582y4.InterfaceC13065g0;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012B\b\u0002\u0010\u000b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006j\b\u0012\u0002\b\u0003\u0018\u0001`\n¢\u0006\u0004\b\f\u0010\rJB\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bRN\u0010\u000b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006j\b\u0012\u0002\b\u0003\u0018\u0001`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m29992d2 = {"La5/n;", "La5/c;", "Lg5/c;", "driver", BuildConfig.FLAVOR, "fileName", "Lkotlin/Function2;", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Lg5/c;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "R", BuildConfig.FLAVOR, "isReadOnly", "Ly4/g0;", "block", "r1", "(ZLkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "close", "()V", "a", "Lg5/c;", "b", "Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function2;", "Lzt/h;", "Lg5/b;", "d", "Lzt/h;", "connection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0090n implements InterfaceC0079c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5640c driver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String fileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Function2<Function1<? super InterfaceC4681b<Object>, ? extends Object>, InterfaceC4681b<Object>, Object> transactionWrapper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5639b> connection;

    /* JADX INFO: renamed from: a5.n$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m29992d2 = {"La5/n$a;", "Lkotlin/coroutines/CoroutineContext$Element;", "La5/l;", "connectionWrapper", "<init>", "(La5/l;)V", "a", "La5/l;", "()La5/l;", "Lkotlin/coroutines/CoroutineContext$b;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "key", "b", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements CoroutineContext.Element {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C0088l connectionWrapper;

        /* JADX INFO: renamed from: a5.n$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"La5/n$a$a;", "Lkotlin/coroutines/CoroutineContext$b;", "La5/n$a;", "<init>", "()V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class Companion implements CoroutineContext.InterfaceC7237b<a> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }
        }

        public a(@NotNull C0088l connectionWrapper) {
            Intrinsics.checkNotNullParameter(connectionWrapper, "connectionWrapper");
            this.connectionWrapper = connectionWrapper;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0088l getConnectionWrapper() {
            return this.connectionWrapper;
        }

        @Override // p638kotlin.coroutines.CoroutineContext
        public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.C7235a.m30270a(this, r10, function2);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, p638kotlin.coroutines.CoroutineContext
        @Nullable
        public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
            return (E) CoroutineContext.Element.C7235a.m30271b(this, interfaceC7237b);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        @NotNull
        public CoroutineContext.InterfaceC7237b<a> getKey() {
            return INSTANCE;
        }

        @Override // p638kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext minusKey(@NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
            return CoroutineContext.Element.C7235a.m30272c(this, interfaceC7237b);
        }

        @Override // p638kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.C7235a.m30273d(this, coroutineContext);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: a5.n$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PassthroughConnectionPool$useConnection$2", m26366f = "PassthroughConnectionPool.kt", m26367l = {59}, m26368m = "invokeSuspend")
    public static final class b<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f248t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> f249u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C0088l f250v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, C0088l c0088l, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f249u = function2;
            this.f250v = c0088l;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f249u, this.f250v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f248t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> function2 = this.f249u;
            C0088l c0088l = this.f250v;
            this.f248t = 1;
            Object objInvoke = function2.invoke(c0088l, this);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0090n(@NotNull InterfaceC5640c driver, @NotNull String fileName, @Nullable Function2<? super Function1<? super InterfaceC4681b<Object>, ? extends Object>, ? super InterfaceC4681b<Object>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.driver = driver;
        this.fileName = fileName;
        this.transactionWrapper = function2;
        this.connection = C13941i.m52686a(new Function0() { // from class: a5.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0090n.m249b(this.f241a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5639b m249b(C0090n c0090n) {
        return c0090n.driver.mo25525a(c0090n.fileName);
    }

    @Override // p006a5.InterfaceC0079c, java.lang.AutoCloseable
    public void close() {
        if (this.connection.isInitialized()) {
            this.connection.getValue().close();
        }
    }

    @Override // p006a5.InterfaceC0079c
    @Nullable
    /* JADX INFO: renamed from: r1 */
    public <R> Object mo203r1(boolean z10, @NotNull Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        a aVar = (a) interfaceC4681b.getContext().get(a.INSTANCE);
        C0088l connectionWrapper = aVar != null ? aVar.getConnectionWrapper() : null;
        if (connectionWrapper != null) {
            return function2.invoke(connectionWrapper, interfaceC4681b);
        }
        C0088l c0088l = new C0088l(this.transactionWrapper, this.connection.getValue());
        return C0987i.m5707g(new a(c0088l), new b(function2, c0088l, null), interfaceC4681b);
    }
}

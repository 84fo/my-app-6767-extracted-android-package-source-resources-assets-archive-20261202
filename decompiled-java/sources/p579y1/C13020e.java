package p579y1;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p140fu.C5446b;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y1.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m29992d2 = {"T", "Lpe/x;", "b", "(Lpe/x;Leu/b;)Ljava/lang/Object;", "Ljava/util/concurrent/ExecutionException;", BuildConfig.FLAVOR, "c", "(Ljava/util/concurrent/ExecutionException;)Ljava/lang/Throwable;", "concurrent-futures-ktx"}, m29993k = 2, m29994mv = {1, 4, 0})
public final class C13020e {

    /* JADX INFO: renamed from: y1.e$a */
    @Metadata(m29990bv = {1, 0, 3}, m29991d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "it", BuildConfig.FLAVOR, "invoke", "androidx/concurrent/futures/ListenableFutureKt$await$2$1"}, m29993k = 3, m29994mv = {1, 1, 16})
    public static final class a extends AbstractC7267m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceFutureC10017x f47722i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceFutureC10017x interfaceFutureC10017x) {
            super(1);
            this.f47722i = interfaceFutureC10017x;
        }

        /* JADX INFO: renamed from: a */
        public final void m49690a(@Nullable Throwable th2) {
            this.f47722i.cancel(false);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m49690a(th2);
            return Unit.f28062a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m49688b(@NotNull InterfaceFutureC10017x<T> interfaceFutureC10017x, @NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        try {
            if (interfaceFutureC10017x.isDone()) {
                return AbstractC13016a.m49659r(interfaceFutureC10017x);
            }
            C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
            interfaceFutureC10017x.mo39979a(new RunnableC13022g(interfaceFutureC10017x, c1020p), EnumC13019d.INSTANCE);
            c1020p.mo5842j(new a(interfaceFutureC10017x));
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM5908y;
        } catch (ExecutionException e10) {
            throw m49689c(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Throwable m49689c(@NotNull ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            Intrinsics.m30313o();
        }
        return cause;
    }
}

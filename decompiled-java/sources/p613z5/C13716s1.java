package p613z5;

import androidx.work.AbstractC0839c;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p140fu.C5446b;
import p140fu.C5447c;
import p583y5.AbstractC13134w;
import p583y5.EnumC13104h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z5.s1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"T", "Lpe/x;", "Landroidx/work/c;", "worker", "d", "(Lpe/x;Landroidx/work/c;Leu/b;)Ljava/lang/Object;", "V", "Ljava/util/concurrent/Future;", "future", "e", "(Ljava/util/concurrent/Future;)Ljava/lang/Object;", "Ljava/util/concurrent/ExecutionException;", BuildConfig.FLAVOR, "f", "(Ljava/util/concurrent/ExecutionException;)Ljava/lang/Throwable;", BuildConfig.FLAVOR, "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13716s1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f50092a;

    /* JADX INFO: renamed from: z5.s1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC0839c f50093a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceFutureC10017x<T> f50094b;

        public a(AbstractC0839c abstractC0839c, InterfaceFutureC10017x<T> interfaceFutureC10017x) {
            this.f50093a = abstractC0839c;
            this.f50094b = interfaceFutureC10017x;
        }

        /* JADX INFO: renamed from: a */
        public final void m52236a(Throwable th2) {
            if (th2 instanceof C13683h1) {
                this.f50093a.stop(((C13683h1) th2).getReason());
            }
            this.f50094b.cancel(false);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m52236a(th2);
            return Unit.f28062a;
        }
    }

    static {
        String strM50185i = AbstractC13134w.m50185i("WorkerWrapper");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f50092a = strM50185i;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <T> Object m52233d(@NotNull InterfaceFutureC10017x<T> interfaceFutureC10017x, @NotNull AbstractC0839c abstractC0839c, @NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        try {
            if (interfaceFutureC10017x.isDone()) {
                return m52234e(interfaceFutureC10017x);
            }
            C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
            c1020p.m5884G();
            interfaceFutureC10017x.mo39979a(new RunnableC13667c0(interfaceFutureC10017x, c1020p), EnumC13104h.INSTANCE);
            c1020p.mo5842j(new a(abstractC0839c, interfaceFutureC10017x));
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM5908y;
        } catch (ExecutionException e10) {
            throw m52235f(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final <V> V m52234e(Future<V> future) {
        V v8;
        boolean z10 = false;
        while (true) {
            try {
                v8 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v8;
    }

    /* JADX INFO: renamed from: f */
    public static final Throwable m52235f(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.checkNotNull(cause);
        return cause;
    }
}

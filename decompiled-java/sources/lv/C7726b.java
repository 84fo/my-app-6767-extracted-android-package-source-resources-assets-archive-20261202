package lv;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p457tb.C11274b;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: lv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a*\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"T", "Lcom/google/android/gms/tasks/Task;", "a", "(Lcom/google/android/gms/tasks/Task;Leu/b;)Ljava/lang/Object;", "Ltb/b;", "cancellationTokenSource", "b", "(Lcom/google/android/gms/tasks/Task;Ltb/b;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-play-services"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C7726b {

    /* JADX INFO: renamed from: lv.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<TResult> implements OnCompleteListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<T> f29378a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1012n<? super T> interfaceC1012n) {
            this.f29378a = interfaceC1012n;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<T> task) {
            Exception exception = task.getException();
            if (exception != null) {
                InterfaceC4681b interfaceC4681b = this.f29378a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(exception)));
            } else {
                if (task.mo12268l()) {
                    InterfaceC1012n.a.m5845a(this.f29378a, null, 1, null);
                    return;
                }
                InterfaceC4681b interfaceC4681b2 = this.f29378a;
                C13946n.Companion companion2 = C13946n.INSTANCE;
                interfaceC4681b2.resumeWith(C13946n.m52691b(task.getResult()));
            }
        }
    }

    /* JADX INFO: renamed from: lv.b$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11274b f29379a;

        public b(C11274b c11274b) {
            this.f29379a = c11274b;
        }

        /* JADX INFO: renamed from: a */
        public final void m31894a(Throwable th2) {
            this.f29379a.m44249a();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m31894a(th2);
            return Unit.f28062a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m31892a(@NotNull Task<T> task, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m31893b(task, null, interfaceC4681b);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m31893b(Task<T> task, C11274b c11274b, InterfaceC4681b<? super T> interfaceC4681b) throws Exception {
        if (!task.mo12269m()) {
            C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
            c1020p.m5884G();
            task.mo12259c(ExecutorC7725a.f29377a, new a(c1020p));
            if (c11274b != null) {
                c1020p.mo5842j(new b(c11274b));
            }
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM5908y;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.mo12268l()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}

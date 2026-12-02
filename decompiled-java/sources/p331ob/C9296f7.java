package p331ob;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.f7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9296f7 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a */
    public final long f35321a;

    /* JADX INFO: renamed from: b */
    public final boolean f35322b;

    /* JADX INFO: renamed from: c */
    public final String f35323c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9330h7 f35324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9296f7(C9330h7 c9330h7, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        Objects.requireNonNull(c9330h7);
        this.f35324d = c9330h7;
        C9177s.m37507l(str);
        long andIncrement = C9330h7.f35429k.getAndIncrement();
        this.f35321a = andIncrement;
        this.f35323c = str;
        this.f35322b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            c9330h7.f35744a.mo38001a().m37621o().m38561a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(@NonNull Object obj) {
        C9296f7 c9296f7 = (C9296f7) obj;
        boolean z10 = c9296f7.f35322b;
        boolean z11 = this.f35322b;
        if (z11 != z10) {
            return !z11 ? 1 : -1;
        }
        long j10 = this.f35321a;
        long j11 = c9296f7.f35321a;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        this.f35324d.f35744a.mo38001a().m37622p().m38562b("Two tasks share the same index. index", Long.valueOf(j10));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        this.f35324d.f35744a.mo38001a().m37621o().m38562b(this.f35323c, th2);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9296f7(C9330h7 c9330h7, Callable callable, boolean z10, String str) {
        super(callable);
        Objects.requireNonNull(c9330h7);
        this.f35324d = c9330h7;
        C9177s.m37507l("Task exception on worker thread");
        long andIncrement = C9330h7.f35429k.getAndIncrement();
        this.f35321a = andIncrement;
        this.f35323c = "Task exception on worker thread";
        this.f35322b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            c9330h7.f35744a.mo38001a().m37621o().m38561a("Tasks index overflow");
        }
    }
}

package androidx.work;

import android.content.Context;
import androidx.work.Worker;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p583y5.C13110k;
import p583y5.C13141z0;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Landroidx/work/Worker;", "Landroidx/work/c;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "d", "()Landroidx/work/c$a;", "Lpe/x;", "startWork", "()Lpe/x;", "Ly5/k;", "getForegroundInfoAsync", "e", "()Ly5/k;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class Worker extends AbstractC0839c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX INFO: renamed from: f */
    public static final C13110k m4969f(Worker worker) {
        return worker.m4972e();
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC0839c.a m4970g(Worker worker) {
        return worker.mo4971d();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public abstract AbstractC0839c.a mo4971d();

    @NotNull
    /* JADX INFO: renamed from: e */
    public C13110k m4972e() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }

    @Override // androidx.work.AbstractC0839c
    @NotNull
    public InterfaceFutureC10017x<C13110k> getForegroundInfoAsync() {
        Executor backgroundExecutor = getBackgroundExecutor();
        Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "getBackgroundExecutor(...)");
        return C13141z0.m50205e(backgroundExecutor, new Function0() { // from class: y5.s0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Worker.m4969f(this.f48149a);
            }
        });
    }

    @Override // androidx.work.AbstractC0839c
    @NotNull
    public final InterfaceFutureC10017x<AbstractC0839c.a> startWork() {
        Executor backgroundExecutor = getBackgroundExecutor();
        Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "getBackgroundExecutor(...)");
        return C13141z0.m50205e(backgroundExecutor, new Function0() { // from class: y5.r0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Worker.m4970g(this.f48147a);
            }
        });
    }
}

package p165h6;

import androidx.work.C0837a;
import androidx.work.C0838b;
import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p150g6.C5670j0;
import p583y5.AbstractC13123q0;
import p613z5.C13676f0;
import p613z5.InterfaceC13719u;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/a;", "configuration", "Lz5/f0;", "continuation", BuildConfig.FLAVOR, "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Lz5/f0;)V", "Lg6/j0;", "workSpec", "b", "(Lg6/j0;)Lg6/j0;", BuildConfig.FLAVOR, "Lz5/u;", "schedulers", "c", "(Ljava/util/List;Lg6/j0;)Lg6/j0;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6122k {
    /* JADX INFO: renamed from: a */
    public static final void m26672a(@NotNull WorkDatabase workDatabase, @NotNull C0837a configuration, @NotNull C13676f0 continuation) {
        int i10;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        List listM30220p = C7220p.m30220p(continuation);
        int i11 = 0;
        while (!listM30220p.isEmpty()) {
            C13676f0 c13676f0 = (C13676f0) C7229u.m30250H(listM30220p);
            List<? extends AbstractC13123q0> listM52125g = c13676f0.m52125g();
            Intrinsics.checkNotNullExpressionValue(listM52125g, "getWork(...)");
            List<? extends AbstractC13123q0> list = listM52125g;
            if ((list instanceof Collection) && list.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it = list.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((AbstractC13123q0) it.next()).getWorkSpec().constraints.m50082g() && (i10 = i10 + 1) < 0) {
                        C7220p.m30223s();
                    }
                }
            }
            i11 += i10;
            List<C13676f0> listM52124f = c13676f0.m52124f();
            if (listM52124f != null) {
                listM30220p.addAll(listM52124f);
            }
        }
        if (i11 == 0) {
            return;
        }
        int iMo25595A = workDatabase.mo5068c0().mo25595A();
        int contentUriTriggerWorkersLimit = configuration.getContentUriTriggerWorkersLimit();
        if (iMo25595A + i11 <= contentUriTriggerWorkersLimit) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + contentUriTriggerWorkersLimit + ";\nalready enqueued count: " + iMo25595A + ";\ncurrent enqueue operation count: " + i11 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C5670j0 m26673b(@NotNull C5670j0 workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        boolean zM5037h = workSpec.input.m5037h("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zM5037h2 = workSpec.input.m5037h("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zM5037h3 = workSpec.input.m5037h("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zM5037h || !zM5037h2 || !zM5037h3) {
            return workSpec;
        }
        return C5670j0.m25570e(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new C0838b.a().m5042c(workSpec.input).m5047h("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", workSpec.workerClassName).m5040a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C5670j0 m26674c(@NotNull List<? extends InterfaceC13719u> schedulers, @NotNull C5670j0 workSpec) {
        Intrinsics.checkNotNullParameter(schedulers, "schedulers");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return m26673b(workSpec);
    }
}

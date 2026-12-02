package p613z5;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.C0837a;
import androidx.work.C0838b;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0985h2;
import p019av.C0987i;
import p019av.C1046v1;
import p019av.InterfaceC0948a0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p123f6.InterfaceC4942a;
import p140fu.C5447c;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.InterfaceC5645b;
import p150g6.InterfaceC5673k0;
import p150g6.WorkGenerationalId;
import p165h6.C6109c0;
import p165h6.C6113e0;
import p165h6.C6117g0;
import p165h6.C6119h0;
import p190i6.InterfaceC6426b;
import p549x2.InterfaceC12772a;
import p583y5.AbstractC13114m;
import p583y5.AbstractC13134w;
import p583y5.C13119o0;
import p583y5.C13129t0;
import p583y5.C13130u;
import p583y5.InterfaceC13092b;
import p583y5.InterfaceC13112l;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z5.q1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002/)B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u001cJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0012J\u001d\u0010&\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002¢\u0006\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010UR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00103R\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010[R\u0011\u0010_\u001a\u00020]8F¢\u0006\u0006\u001a\u0004\bW\u0010^¨\u0006`"}, m29992d2 = {"Lz5/q1;", BuildConfig.FLAVOR, "Lz5/q1$a;", "builder", "<init>", "(Lz5/q1$a;)V", "Lpe/x;", BuildConfig.FLAVOR, "r", "()Lpe/x;", BuildConfig.FLAVOR, "stopReason", BuildConfig.FLAVOR, "p", "(I)V", "Landroidx/work/c$a;", "result", "A", "(Landroidx/work/c$a;)Z", "Lz5/q1$b;", "x", "(Leu/b;)Ljava/lang/Object;", "t", "s", "w", "(I)Z", "o", "C", "()Z", BuildConfig.FLAVOR, "workSpecId", "q", "(Ljava/lang/String;)V", "u", "v", "B", BuildConfig.FLAVOR, "tags", "l", "(Ljava/util/List;)Ljava/lang/String;", "Lg6/j0;", "a", "Lg6/j0;", "n", "()Lg6/j0;", "workSpec", "Landroid/content/Context;", "b", "Landroid/content/Context;", "appContext", "c", "Ljava/lang/String;", "Landroidx/work/WorkerParameters$a;", "d", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "Landroidx/work/c;", "e", "Landroidx/work/c;", "builderWorker", "Li6/b;", "f", "Li6/b;", "workTaskExecutor", "Landroidx/work/a;", "g", "Landroidx/work/a;", "configuration", "Ly5/b;", "h", "Ly5/b;", "clock", "Lf6/a;", "i", "Lf6/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "j", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lg6/k0;", "k", "Lg6/k0;", "workSpecDao", "Lg6/b;", "Lg6/b;", "dependencyDao", "m", "Ljava/util/List;", "workDescription", "Lav/a0;", "Lav/a0;", "workerJob", "Lg6/w;", "()Lg6/w;", "workGenerationalId", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13710q1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5670j0 workSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String workSpecId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WorkerParameters.C0836a runtimeExtras;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final AbstractC0839c builderWorker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6426b workTaskExecutor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0837a configuration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13092b clock;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4942a foregroundProcessor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final WorkDatabase workDatabase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5673k0 workSpecDao;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5645b dependencyDao;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<String> tags;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String workDescription;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0948a0 workerJob;

    /* JADX INFO: renamed from: z5.q1$a */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u00100\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b\u001d\u0010/R$\u00107\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\b'\u00109\"\u0004\b:\u0010;¨\u0006<"}, m29992d2 = {"Lz5/q1$a;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Landroidx/work/a;", "configuration", "Li6/b;", "workTaskExecutor", "Lf6/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lg6/j0;", "workSpec", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tags", "<init>", "(Landroid/content/Context;Landroidx/work/a;Li6/b;Lf6/a;Landroidx/work/impl/WorkDatabase;Lg6/j0;Ljava/util/List;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "k", "(Landroidx/work/WorkerParameters$a;)Lz5/q1$a;", "Lz5/q1;", "a", "()Lz5/q1;", "Landroidx/work/a;", "c", "()Landroidx/work/a;", "b", "Li6/b;", "i", "()Li6/b;", "Lf6/a;", "d", "()Lf6/a;", "Landroidx/work/impl/WorkDatabase;", "g", "()Landroidx/work/impl/WorkDatabase;", "e", "Lg6/j0;", "h", "()Lg6/j0;", "f", "Ljava/util/List;", "()Ljava/util/List;", "Landroid/content/Context;", "()Landroid/content/Context;", "appContext", "Landroidx/work/c;", "Landroidx/work/c;", "j", "()Landroidx/work/c;", "setWorker", "(Landroidx/work/c;)V", "worker", "Landroidx/work/WorkerParameters$a;", "()Landroidx/work/WorkerParameters$a;", "setRuntimeExtras", "(Landroidx/work/WorkerParameters$a;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C0837a configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC6426b workTaskExecutor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4942a foregroundProcessor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final WorkDatabase workDatabase;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final C5670j0 workSpec;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<String> tags;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final Context appContext;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public AbstractC0839c worker;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public WorkerParameters.C0836a runtimeExtras;

        @SuppressLint({"LambdaLast"})
        public a(@NotNull Context context, @NotNull C0837a configuration, @NotNull InterfaceC6426b workTaskExecutor, @NotNull InterfaceC4942a foregroundProcessor, @NotNull WorkDatabase workDatabase, @NotNull C5670j0 workSpec, @NotNull List<String> tags) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
            Intrinsics.checkNotNullParameter(foregroundProcessor, "foregroundProcessor");
            Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
            Intrinsics.checkNotNullParameter(workSpec, "workSpec");
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.configuration = configuration;
            this.workTaskExecutor = workTaskExecutor;
            this.foregroundProcessor = foregroundProcessor;
            this.workDatabase = workDatabase;
            this.workSpec = workSpec;
            this.tags = tags;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.appContext = applicationContext;
            this.runtimeExtras = new WorkerParameters.C0836a();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13710q1 m52196a() {
            return new C13710q1(this);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Context getAppContext() {
            return this.appContext;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final C0837a getConfiguration() {
            return this.configuration;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final InterfaceC4942a getForegroundProcessor() {
            return this.foregroundProcessor;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final WorkerParameters.C0836a getRuntimeExtras() {
            return this.runtimeExtras;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final List<String> m52201f() {
            return this.tags;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final WorkDatabase getWorkDatabase() {
            return this.workDatabase;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final C5670j0 getWorkSpec() {
            return this.workSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final InterfaceC6426b getWorkTaskExecutor() {
            return this.workTaskExecutor;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final AbstractC0839c getWorker() {
            return this.worker;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final a m52206k(@Nullable WorkerParameters.C0836a runtimeExtras) {
            if (runtimeExtras != null) {
                this.runtimeExtras = runtimeExtras;
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: z5.q1$b */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Lz5/q1$b;", BuildConfig.FLAVOR, "<init>", "()V", "c", "a", "b", "Lz5/q1$b$a;", "Lz5/q1$b$b;", "Lz5/q1$b$c;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: z5.q1$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/q1$b$a;", "Lz5/q1$b;", "Landroidx/work/c$a;", "result", "<init>", "(Landroidx/work/c$a;)V", "a", "Landroidx/work/c$a;", "()Landroidx/work/c$a;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final AbstractC0839c.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull AbstractC0839c.a result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC0839c.a getResult() {
                return this.result;
            }

            public /* synthetic */ a(AbstractC0839c.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? new AbstractC0839c.a.C13994a() : aVar);
            }
        }

        /* JADX INFO: renamed from: z5.q1$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/q1$b$b;", "Lz5/q1$b;", "Landroidx/work/c$a;", "result", "<init>", "(Landroidx/work/c$a;)V", "a", "Landroidx/work/c$a;", "()Landroidx/work/c$a;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14281b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final AbstractC0839c.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14281b(@NotNull AbstractC0839c.a result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC0839c.a getResult() {
                return this.result;
            }
        }

        /* JADX INFO: renamed from: z5.q1$b$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/q1$b$c;", "Lz5/q1$b;", BuildConfig.FLAVOR, "reason", "<init>", "(I)V", "a", "I", "()I", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int reason;

            public c(int i10) {
                super(null);
                this.reason = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getReason() {
                return this.reason;
            }

            public /* synthetic */ c(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? -256 : i10);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: z5.q1$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.WorkerWrapper$launch$1", m26366f = "WorkerWrapper.kt", m26367l = {98}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f50063t;

        /* JADX INFO: renamed from: z5.q1$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lz5/q1$b;", "<anonymous>", "(Lav/p0;)Lz5/q1$b;"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", m26366f = "WorkerWrapper.kt", m26367l = {98}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super b>, Object> {

            /* JADX INFO: renamed from: t */
            public int f50065t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C13710q1 f50066u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13710q1 c13710q1, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f50066u = c13710q1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f50066u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super b> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f50065t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                C13710q1 c13710q1 = this.f50066u;
                this.f50065t = 1;
                Object objM52195x = c13710q1.m52195x(this);
                return objM52195x == objM24843e ? objM24843e : objM52195x;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        /* JADX INFO: renamed from: p */
        public static final Boolean m52211p(b bVar, C13710q1 c13710q1) {
            boolean zM52194w;
            if (bVar instanceof b.C14281b) {
                zM52194w = c13710q1.m52191t(((b.C14281b) bVar).getResult());
            } else if (bVar instanceof b.a) {
                zM52194w = c13710q1.m52190s(((b.a) bVar).getResult());
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new C13944l();
                }
                zM52194w = c13710q1.m52194w(((b.c) bVar).getReason());
            }
            return Boolean.valueOf(zM52194w);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C13710q1.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            final b aVar;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f50063t;
            int i11 = 1;
            AbstractC0839c.a aVar2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC0948a0 interfaceC0948a0 = C13710q1.this.workerJob;
                    a aVar3 = new a(C13710q1.this, null);
                    this.f50063t = 1;
                    obj = C0987i.m5707g(interfaceC0948a0, aVar3, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                aVar = (b) obj;
            } catch (C13683h1 e10) {
                aVar = new b.c(e10.getReason());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i11, objArr3 == true ? 1 : 0);
            } catch (Throwable th2) {
                AbstractC13134w.m50183e().mo50189d(C13716s1.f50092a, "Unexpected error in WorkerWrapper", th2);
                aVar = new b.a(objArr2 == true ? 1 : 0, i11, objArr == true ? 1 : 0);
            }
            WorkDatabase workDatabase = C13710q1.this.workDatabase;
            final C13710q1 c13710q1 = C13710q1.this;
            Object objM50006P = workDatabase.m50006P(new Callable() { // from class: z5.r1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C13710q1.c.m52211p(aVar, c13710q1);
                }
            });
            Intrinsics.checkNotNullExpressionValue(objM50006P, "runInTransaction(...)");
            return objM50006P;
        }
    }

    /* JADX INFO: renamed from: z5.q1$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.work.impl.WorkerWrapper", m26366f = "WorkerWrapper.kt", m26367l = {296}, m26368m = "runWorker")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f50067t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f50068u;

        /* JADX INFO: renamed from: w */
        public int f50070w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f50068u = obj;
            this.f50070w |= Integer.MIN_VALUE;
            return C13710q1.this.m52195x(this);
        }
    }

    /* JADX INFO: renamed from: z5.q1$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", m26366f = "WorkerWrapper.kt", m26367l = {297, 308}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public int f50071t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC0839c f50073v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC13112l f50074w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC0839c abstractC0839c, InterfaceC13112l interfaceC13112l, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f50073v = abstractC0839c;
            this.f50074w = interfaceC13112l;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C13710q1.this.new e(this.f50073v, this.f50074w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            e eVar;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f50071t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Context context = C13710q1.this.appContext;
                C5670j0 workSpec = C13710q1.this.getWorkSpec();
                AbstractC0839c abstractC0839c = this.f50073v;
                InterfaceC13112l interfaceC13112l = this.f50074w;
                InterfaceC6426b interfaceC6426b = C13710q1.this.workTaskExecutor;
                this.f50071t = 1;
                eVar = this;
                if (C6109c0.m26640b(context, workSpec, abstractC0839c, interfaceC13112l, interfaceC6426b, eVar) != objM24843e) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            eVar = this;
            String str = C13716s1.f50092a;
            C13710q1 c13710q1 = C13710q1.this;
            AbstractC13134w.m50183e().mo50186a(str, "Starting work for " + c13710q1.getWorkSpec().workerClassName);
            InterfaceFutureC10017x<AbstractC0839c.a> interfaceFutureC10017xStartWork = eVar.f50073v.startWork();
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xStartWork, "startWork(...)");
            AbstractC0839c abstractC0839c2 = eVar.f50073v;
            eVar.f50071t = 2;
            Object objM52233d = C13716s1.m52233d(interfaceFutureC10017xStartWork, abstractC0839c2, this);
            return objM52233d == objM24843e ? objM24843e : objM52233d;
        }
    }

    public C13710q1(@NotNull a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C5670j0 workSpec = builder.getWorkSpec();
        this.workSpec = workSpec;
        this.appContext = builder.getAppContext();
        this.workSpecId = workSpec.id;
        this.runtimeExtras = builder.getRuntimeExtras();
        this.builderWorker = builder.getWorker();
        this.workTaskExecutor = builder.getWorkTaskExecutor();
        C0837a configuration = builder.getConfiguration();
        this.configuration = configuration;
        this.clock = configuration.getClock();
        this.foregroundProcessor = builder.getForegroundProcessor();
        WorkDatabase workDatabase = builder.getWorkDatabase();
        this.workDatabase = workDatabase;
        this.workSpecDao = workDatabase.mo5068c0();
        this.dependencyDao = workDatabase.mo5063X();
        List<String> listM52201f = builder.m52201f();
        this.tags = listM52201f;
        this.workDescription = m52183l(listM52201f);
        this.workerJob = C0985h2.m5687b(null, 1, null);
    }

    /* JADX INFO: renamed from: D */
    public static final Boolean m52166D(C13710q1 c13710q1) {
        boolean z10;
        if (c13710q1.workSpecDao.mo25603g(c13710q1.workSpecId) == C13119o0.c.ENQUEUED) {
            c13710q1.workSpecDao.mo25606j(C13119o0.c.RUNNING, c13710q1.workSpecId);
            c13710q1.workSpecDao.mo25622z(c13710q1.workSpecId);
            c13710q1.workSpecDao.mo25600d(c13710q1.workSpecId, -256);
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: y */
    public static final Boolean m52178y(C13710q1 c13710q1) {
        C5670j0 c5670j0 = c13710q1.workSpec;
        if (c5670j0.state != C13119o0.c.ENQUEUED) {
            String str = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50186a(str, c13710q1.workSpec.workerClassName + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!c5670j0.m25582o() && !c13710q1.workSpec.m25581n()) || c13710q1.clock.mo50065a() >= c13710q1.workSpec.m25571c()) {
            return Boolean.FALSE;
        }
        AbstractC13134w.m50183e().mo50186a(C13716s1.f50092a, "Delaying execution for " + c13710q1.workSpec.workerClassName + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m52179z(AbstractC0839c abstractC0839c, boolean z10, String str, C13710q1 c13710q1, Throwable th2) {
        if (th2 instanceof C13683h1) {
            abstractC0839c.stop(((C13683h1) th2).getReason());
        }
        if (z10 && str != null) {
            c13710q1.configuration.getTracer().mo50073b(str, c13710q1.workSpec.hashCode());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m52180A(@NotNull AbstractC0839c.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        m52188q(this.workSpecId);
        C0838b c0838bM5061e = ((AbstractC0839c.a.C13994a) result).m5061e();
        Intrinsics.checkNotNullExpressionValue(c0838bM5061e, "getOutputData(...)");
        this.workSpecDao.mo25596B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.mo25617u(this.workSpecId, c0838bM5061e);
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m52181B(AbstractC0839c.a result) {
        this.workSpecDao.mo25606j(C13119o0.c.SUCCEEDED, this.workSpecId);
        Intrinsics.m30302d(result, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        C0838b c0838bM5062e = ((AbstractC0839c.a.c) result).m5062e();
        Intrinsics.checkNotNullExpressionValue(c0838bM5062e, "getOutputData(...)");
        this.workSpecDao.mo25617u(this.workSpecId, c0838bM5062e);
        long jMo50065a = this.clock.mo50065a();
        for (String str : this.dependencyDao.mo25529a(this.workSpecId)) {
            if (this.workSpecDao.mo25603g(str) == C13119o0.c.BLOCKED && this.dependencyDao.mo25530b(str)) {
                String str2 = C13716s1.f50092a;
                AbstractC13134w.m50183e().mo50190f(str2, "Setting status to enqueued for " + str);
                this.workSpecDao.mo25606j(C13119o0.c.ENQUEUED, str);
                this.workSpecDao.mo25618v(str, jMo50065a);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m52182C() {
        Object objM50006P = this.workDatabase.m50006P(new Callable() { // from class: z5.p1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C13710q1.m52166D(this.f50032a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objM50006P, "runInTransaction(...)");
        return ((Boolean) objM50006P).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final String m52183l(List<String> tags) {
        return "Work [ id=" + this.workSpecId + ", tags={ " + CollectionsKt.m30042m0(tags, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final WorkGenerationalId m52184m() {
        return C5686o1.m25692a(this.workSpec);
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final C5670j0 getWorkSpec() {
        return this.workSpec;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m52186o(AbstractC0839c.a result) {
        if (result instanceof AbstractC0839c.a.c) {
            String str = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50190f(str, "Worker result SUCCESS for " + this.workDescription);
            return this.workSpec.m25582o() ? m52193v() : m52181B(result);
        }
        if (result instanceof AbstractC0839c.a.b) {
            String str2 = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50190f(str2, "Worker result RETRY for " + this.workDescription);
            return m52192u(-256);
        }
        String str3 = C13716s1.f50092a;
        AbstractC13134w.m50183e().mo50190f(str3, "Worker result FAILURE for " + this.workDescription);
        if (this.workSpec.m25582o()) {
            return m52193v();
        }
        if (result == null) {
            result = new AbstractC0839c.a.C13994a();
        }
        return m52180A(result);
    }

    /* JADX INFO: renamed from: p */
    public final void m52187p(int stopReason) {
        this.workerJob.mo5615c(new C13683h1(stopReason));
    }

    /* JADX INFO: renamed from: q */
    public final void m52188q(String workSpecId) {
        List listM30220p = C7220p.m30220p(workSpecId);
        while (!listM30220p.isEmpty()) {
            String str = (String) C7229u.m30250H(listM30220p);
            if (this.workSpecDao.mo25603g(str) != C13119o0.c.CANCELLED) {
                this.workSpecDao.mo25606j(C13119o0.c.FAILED, str);
            }
            listM30220p.addAll(this.dependencyDao.mo25529a(str));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final InterfaceFutureC10017x<Boolean> m52189r() {
        return C13130u.m50176k(this.workTaskExecutor.mo27542b().plus(C0985h2.m5687b(null, 1, null)), null, new c(null), 2, null);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m52190s(AbstractC0839c.a result) {
        String str = C13716s1.f50092a;
        AbstractC13134w.m50183e().mo50190f(str, "Worker result FAILURE for " + this.workDescription);
        if (this.workSpec.m25582o()) {
            m52193v();
            return false;
        }
        m52180A(result);
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m52191t(AbstractC0839c.a result) {
        C13119o0.c cVarMo25603g = this.workSpecDao.mo25603g(this.workSpecId);
        this.workDatabase.mo5067b0().mo25543a(this.workSpecId);
        if (cVarMo25603g == null) {
            return false;
        }
        if (cVarMo25603g == C13119o0.c.RUNNING) {
            return m52186o(result);
        }
        if (cVarMo25603g.m50133b()) {
            return false;
        }
        return m52192u(-512);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m52192u(int stopReason) {
        this.workSpecDao.mo25606j(C13119o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.mo25618v(this.workSpecId, this.clock.mo50065a());
        this.workSpecDao.mo25596B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.mo25613q(this.workSpecId, -1L);
        this.workSpecDao.mo25600d(this.workSpecId, stopReason);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m52193v() {
        this.workSpecDao.mo25618v(this.workSpecId, this.clock.mo50065a());
        this.workSpecDao.mo25606j(C13119o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.mo25621y(this.workSpecId);
        this.workSpecDao.mo25596B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.mo25598b(this.workSpecId);
        this.workSpecDao.mo25613q(this.workSpecId, -1L);
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m52194w(int stopReason) {
        if (Intrinsics.m30301c(this.workSpec.getBackOffOnSystemInterruptions(), Boolean.TRUE)) {
            String str = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50186a(str, "Worker " + this.workSpec.workerClassName + " was interrupted. Backing off.");
            m52192u(stopReason);
            return true;
        }
        C13119o0.c cVarMo25603g = this.workSpecDao.mo25603g(this.workSpecId);
        if (cVarMo25603g == null || cVarMo25603g.m50133b()) {
            String str2 = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50186a(str2, "Status for " + this.workSpecId + " is " + cVarMo25603g + " ; not doing any work");
            return false;
        }
        String str3 = C13716s1.f50092a;
        AbstractC13134w.m50183e().mo50186a(str3, "Status for " + this.workSpecId + " is " + cVarMo25603g + "; not doing any work and rescheduling for later execution");
        this.workSpecDao.mo25606j(C13119o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.mo25600d(this.workSpecId, stopReason);
        this.workSpecDao.mo25613q(this.workSpecId, -1L);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0216  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final Object m52195x(InterfaceC4681b<? super b> interfaceC4681b) {
        d dVar;
        C0838b c0838bMo4965a;
        WorkerParameters workerParameters;
        InterfaceC12772a<C13129t0> interfaceC12772aM5001p;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f50070w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f50070w = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objM5707g = dVar.f50068u;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f50070w;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM5707g);
                final boolean zIsEnabled = this.configuration.getTracer().isEnabled();
                final String traceTag = this.workSpec.getTraceTag();
                if (zIsEnabled && traceTag != null) {
                    this.configuration.getTracer().mo50074c(traceTag, this.workSpec.hashCode());
                }
                int i13 = 0;
                if (((Boolean) this.workDatabase.m50006P(new Callable() { // from class: z5.n1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C13710q1.m52178y(this.f50022a);
                    }
                })).booleanValue()) {
                    return new b.c(i13, i12, defaultConstructorMarker);
                }
                if (this.workSpec.m25582o()) {
                    c0838bMo4965a = this.workSpec.input;
                } else {
                    AbstractC13114m abstractC13114mM50130b = this.configuration.getInputMergerFactory().m50130b(this.workSpec.inputMergerClassName);
                    if (abstractC13114mM50130b == null) {
                        String str = C13716s1.f50092a;
                        AbstractC13134w.m50183e().mo50188c(str, "Could not create Input Merger " + this.workSpec.inputMergerClassName);
                        return new b.a(objArr2 == true ? 1 : 0, i12, objArr == true ? 1 : 0);
                    }
                    c0838bMo4965a = abstractC13114mM50130b.mo4965a(CollectionsKt.m30052w0(C7218o.m30201d(this.workSpec.input), this.workSpecDao.mo25608l(this.workSpecId)));
                }
                C0838b c0838b = c0838bMo4965a;
                UUID uuidFromString = UUID.fromString(this.workSpecId);
                List<String> list = this.tags;
                WorkerParameters.C0836a c0836a = this.runtimeExtras;
                C5670j0 c5670j0 = this.workSpec;
                WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, c0838b, list, c0836a, c5670j0.runAttemptCount, c5670j0.getGeneration(), this.configuration.getExecutor(), this.configuration.getWorkerCoroutineContext(), this.workTaskExecutor, this.configuration.getWorkerFactory(), new C6117g0(this.workDatabase, this.workTaskExecutor), new C6113e0(this.workDatabase, this.foregroundProcessor, this.workTaskExecutor));
                final AbstractC0839c abstractC0839cM50181b = this.builderWorker;
                if (abstractC0839cM50181b == null) {
                    try {
                        abstractC0839cM50181b = this.configuration.getWorkerFactory().m50181b(this.appContext, this.workSpec.workerClassName, workerParameters2);
                    } catch (Throwable th2) {
                        String str2 = C13716s1.f50092a;
                        AbstractC13134w.m50183e().mo50188c(str2, "Could not create Worker " + this.workSpec.workerClassName);
                        InterfaceC12772a<C13129t0> interfaceC12772aM5003r = this.configuration.m5003r();
                        if (interfaceC12772aM5003r != null) {
                            C6119h0.m26664a(interfaceC12772aM5003r, new C13129t0(this.workSpec.workerClassName, workerParameters2, th2), C13716s1.f50092a);
                        }
                        return new b.a(null, 1, 0 == true ? 1 : 0);
                    }
                }
                abstractC0839cM50181b.setUsed();
                CoroutineContext.Element element = dVar.getContext().get(InterfaceC0965d2.INSTANCE);
                Intrinsics.checkNotNull(element);
                InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) element;
                interfaceC0965d2.mo5619o(new Function1() { // from class: z5.o1
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13710q1.m52179z(abstractC0839cM50181b, zIsEnabled, traceTag, this, (Throwable) obj);
                    }
                });
                if (!m52182C()) {
                    return new b.c(0, 1, null);
                }
                int i14 = 0;
                int i15 = 1;
                DefaultConstructorMarker defaultConstructorMarker2 = null;
                if (interfaceC0965d2.isCancelled()) {
                    return new b.c(i14, i15, defaultConstructorMarker2);
                }
                InterfaceC13112l interfaceC13112lM4974b = workerParameters2.m4974b();
                Intrinsics.checkNotNullExpressionValue(interfaceC13112lM4974b, "getForegroundUpdater(...)");
                Executor executorMo27541a = this.workTaskExecutor.mo27541a();
                Intrinsics.checkNotNullExpressionValue(executorMo27541a, "getMainThreadExecutor(...)");
                AbstractC1003l0 abstractC1003l0M5951b = C1046v1.m5951b(executorMo27541a);
                try {
                    e eVar = new e(abstractC0839cM50181b, interfaceC13112lM4974b, null);
                    dVar.f50067t = workerParameters2;
                    dVar.f50070w = 1;
                    objM5707g = C0987i.m5707g(abstractC1003l0M5951b, eVar, dVar);
                    if (objM5707g == objM24843e) {
                        return objM24843e;
                    }
                    workerParameters = workerParameters2;
                } catch (Throwable th3) {
                    th = th3;
                    workerParameters = workerParameters2;
                    String str3 = C13716s1.f50092a;
                    AbstractC13134w.m50183e().mo50189d(str3, this.workDescription + " failed because it threw an exception/error", th);
                    interfaceC12772aM5001p = this.configuration.m5001p();
                    if (interfaceC12772aM5001p != null) {
                        C6119h0.m26664a(interfaceC12772aM5001p, new C13129t0(this.workSpec.workerClassName, workerParameters, th), C13716s1.f50092a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workerParameters = (WorkerParameters) dVar.f50067t;
                try {
                    C13947o.m52701b(objM5707g);
                } catch (Throwable th4) {
                    th = th4;
                    String str4 = C13716s1.f50092a;
                    AbstractC13134w.m50183e().mo50189d(str4, this.workDescription + " failed because it threw an exception/error", th);
                    interfaceC12772aM5001p = this.configuration.m5001p();
                    if (interfaceC12772aM5001p != null) {
                        C6119h0.m26664a(interfaceC12772aM5001p, new C13129t0(this.workSpec.workerClassName, workerParameters, th), C13716s1.f50092a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            }
            AbstractC0839c.a aVar = (AbstractC0839c.a) objM5707g;
            Intrinsics.checkNotNull(aVar);
            return new b.C14281b(aVar);
        } catch (CancellationException e10) {
            String str5 = C13716s1.f50092a;
            AbstractC13134w.m50183e().mo50191g(str5, this.workDescription + " was cancelled", e10);
            throw e10;
        }
    }
}

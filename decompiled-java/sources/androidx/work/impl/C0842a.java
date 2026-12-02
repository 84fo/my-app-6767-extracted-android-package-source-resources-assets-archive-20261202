package androidx.work.impl;

import android.content.Context;
import androidx.work.C0837a;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p007a6.C0096b;
import p019av.AbstractC1003l0;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p096e6.C4090n;
import p190i6.C6427c;
import p190i6.InterfaceC6426b;
import p190i6.InterfaceExecutorC6425a;
import p369pu.InterfaceC10128q;
import p583y5.C13107i0;
import p613z5.C13671d1;
import p613z5.C13677f1;
import p613z5.C13714s;
import p613z5.C13725x;
import p613z5.InterfaceC13719u;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2<\b\u0002\u0010\u0010\u001a6\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u0002`\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019*j\u0010\u001a\"2\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f22\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¨\u0006\u001b"}, m29992d2 = {"Landroid/content/Context;", "context", "Landroidx/work/a;", "configuration", "Li6/b;", "workTaskExecutor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Le6/n;", "trackers", "Lz5/s;", "processor", "Lkotlin/Function6;", BuildConfig.FLAVOR, "Lz5/u;", "Landroidx/work/impl/SchedulersCreator;", "schedulersCreator", "Lz5/f1;", "d", "(Landroid/content/Context;Landroidx/work/a;Li6/b;Landroidx/work/impl/WorkDatabase;Le6/n;Lz5/s;Lpu/q;)Lz5/f1;", "b", "(Landroid/content/Context;Landroidx/work/a;Li6/b;Landroidx/work/impl/WorkDatabase;Le6/n;Lz5/s;)Ljava/util/List;", "taskExecutor", "Lav/p0;", "f", "(Li6/b;)Lav/p0;", "SchedulersCreator", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0842a {

    /* JADX INFO: renamed from: androidx.work.impl.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10128q<Context, C0837a, InterfaceC6426b, WorkDatabase, C4090n, C13714s, List<? extends InterfaceC13719u>> {

        /* JADX INFO: renamed from: a */
        public static final a f3889a = new a();

        public a() {
            super(6, C0842a.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // p369pu.InterfaceC10128q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<InterfaceC13719u> mo5110g(Context p8, C0837a p10, InterfaceC6426b p11, WorkDatabase p12, C4090n p13, C13714s p14) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            Intrinsics.checkNotNullParameter(p12, "p3");
            Intrinsics.checkNotNullParameter(p13, "p4");
            Intrinsics.checkNotNullParameter(p14, "p5");
            return C0842a.m5104b(p8, p10, p11, p12, p13, p14);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List<InterfaceC13719u> m5104b(Context context, C0837a c0837a, InterfaceC6426b interfaceC6426b, WorkDatabase workDatabase, C4090n c4090n, C13714s c13714s) {
        InterfaceC13719u interfaceC13719uM52239c = C13725x.m52239c(context, workDatabase, c0837a);
        Intrinsics.checkNotNullExpressionValue(interfaceC13719uM52239c, "createBestAvailableBackgroundScheduler(...)");
        return C7220p.m30218n(interfaceC13719uM52239c, new C0096b(context, c0837a, c4090n, c13714s, new C13671d1(c13714s, interfaceC6426b), interfaceC6426b));
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C13677f1 m5105c(@NotNull Context context, @NotNull C0837a configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return m5107e(context, configuration, null, null, null, null, null, 124, null);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C13677f1 m5106d(@NotNull Context context, @NotNull C0837a configuration, @NotNull InterfaceC6426b workTaskExecutor, @NotNull WorkDatabase workDatabase, @NotNull C4090n trackers, @NotNull C13714s processor, @NotNull InterfaceC10128q<? super Context, ? super C0837a, ? super InterfaceC6426b, ? super WorkDatabase, ? super C4090n, ? super C13714s, ? extends List<? extends InterfaceC13719u>> schedulersCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(schedulersCreator, "schedulersCreator");
        return new C13677f1(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.mo5110g(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C13677f1 m5107e(Context context, C0837a c0837a, InterfaceC6426b interfaceC6426b, WorkDatabase workDatabase, C4090n c4090n, C13714s c13714s, InterfaceC10128q interfaceC10128q, int i10, Object obj) {
        C4090n c4090n2;
        if ((i10 & 4) != 0) {
            interfaceC6426b = new C6427c(c0837a.getTaskExecutor());
        }
        InterfaceC6426b interfaceC6426b2 = interfaceC6426b;
        if ((i10 & 8) != 0) {
            WorkDatabase.Companion companion = WorkDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            InterfaceExecutorC6425a interfaceExecutorC6425aMo27543c = interfaceC6426b2.mo27543c();
            Intrinsics.checkNotNullExpressionValue(interfaceExecutorC6425aMo27543c, "getSerialTaskExecutor(...)");
            workDatabase = companion.m5072b(applicationContext, interfaceExecutorC6425aMo27543c, c0837a.getClock(), context.getResources().getBoolean(C13107i0.f48091a));
        }
        if ((i10 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            c4090n2 = new C4090n(applicationContext2, interfaceC6426b2, null, null, null, null, 60, null);
        } else {
            c4090n2 = c4090n;
        }
        return m5106d(context, c0837a, interfaceC6426b2, workDatabase, c4090n2, (i10 & 32) != 0 ? new C13714s(context.getApplicationContext(), c0837a, interfaceC6426b2, workDatabase) : c13714s, (i10 & 64) != 0 ? a.f3889a : interfaceC10128q);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final InterfaceC1021p0 m5108f(@NotNull InterfaceC6426b taskExecutor) {
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        AbstractC1003l0 abstractC1003l0Mo27542b = taskExecutor.mo27542b();
        Intrinsics.checkNotNullExpressionValue(abstractC1003l0Mo27542b, "getTaskCoroutineDispatcher(...)");
        return C1025q0.m5911a(abstractC1003l0Mo27542b);
    }
}

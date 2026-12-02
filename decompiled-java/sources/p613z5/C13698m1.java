package p613z5;

import androidx.work.C0837a;
import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p150g6.C5670j0;
import p150g6.InterfaceC5673k0;
import p150g6.InterfaceC5692q1;
import p165h6.C6121j;
import p165h6.C6122k;
import p190i6.InterfaceExecutorC6425a;
import p583y5.AbstractC13121p0;
import p583y5.AbstractC13123q0;
import p583y5.C13099e0;
import p583y5.C13119o0;
import p583y5.EnumC13108j;
import p583y5.InterfaceC13091a0;
import p583y5.InterfaceC13113l0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.m1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lz5/s;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/a;", "configuration", BuildConfig.FLAVOR, "Lz5/u;", "schedulers", "Lg6/j0;", "newWorkSpec", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tags", "Ly5/p0$b;", "h", "(Lz5/s;Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Ljava/util/List;Lg6/j0;Ljava/util/Set;)Ly5/p0$b;", "Lz5/f1;", "name", "Ly5/q0;", "workRequest", "Ly5/a0;", "e", "(Lz5/f1;Ljava/lang/String;Ly5/q0;)Ly5/a0;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13698m1 {
    @NotNull
    /* JADX INFO: renamed from: e */
    public static final InterfaceC13091a0 m52160e(@NotNull final C13677f1 c13677f1, @NotNull final String name, @NotNull final AbstractC13123q0 workRequest) {
        Intrinsics.checkNotNullParameter(c13677f1, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        InterfaceC13113l0 tracer = c13677f1.m52137n().getTracer();
        String str = "enqueueUniquePeriodic_" + name;
        InterfaceExecutorC6425a interfaceExecutorC6425aMo27543c = c13677f1.m52143v().mo27543c();
        Intrinsics.checkNotNullExpressionValue(interfaceExecutorC6425aMo27543c, "getSerialTaskExecutor(...)");
        return C13099e0.m50097c(tracer, str, interfaceExecutorC6425aMo27543c, new Function0() { // from class: z5.i1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13698m1.m52161f(c13677f1, name, workRequest);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m52161f(final C13677f1 c13677f1, final String str, final AbstractC13123q0 abstractC13123q0) {
        Function0 function0 = new Function0() { // from class: z5.j1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13698m1.m52162g(abstractC13123q0, c13677f1, str);
            }
        };
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = c13677f1.m52142u().mo5068c0();
        List<C5670j0.IdAndState> listMo25614r = interfaceC5673k0Mo5068c0.mo25614r(str);
        if (listMo25614r.size() > 1) {
            throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
        }
        C5670j0.IdAndState idAndState = (C5670j0.IdAndState) CollectionsKt.firstOrNull(listMo25614r);
        if (idAndState == null) {
            function0.invoke();
            return Unit.f28062a;
        }
        C5670j0 c5670j0Mo25604h = interfaceC5673k0Mo5068c0.mo25604h(idAndState.id);
        if (c5670j0Mo25604h == null) {
            throw new IllegalStateException("WorkSpec with " + idAndState.id + ", that matches a name \"" + str + "\", wasn't found");
        }
        if (!c5670j0Mo25604h.m25582o()) {
            throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
        }
        if (idAndState.state == C13119o0.c.CANCELLED) {
            interfaceC5673k0Mo5068c0.mo25597a(idAndState.id);
            function0.invoke();
            return Unit.f28062a;
        }
        C5670j0 c5670j0M25570e = C5670j0.m25570e(abstractC13123q0.getWorkSpec(), idAndState.id, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554430, null);
        C13714s c13714sM52139r = c13677f1.m52139r();
        Intrinsics.checkNotNullExpressionValue(c13714sM52139r, "getProcessor(...)");
        WorkDatabase workDatabaseM52142u = c13677f1.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        C0837a c0837aM52137n = c13677f1.m52137n();
        Intrinsics.checkNotNullExpressionValue(c0837aM52137n, "<get-configuration>(...)");
        List<InterfaceC13719u> listM52140s = c13677f1.m52140s();
        Intrinsics.checkNotNullExpressionValue(listM52140s, "getSchedulers(...)");
        m52163h(c13714sM52139r, workDatabaseM52142u, c0837aM52137n, listM52140s, c5670j0M25570e, abstractC13123q0.m50148c());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m52162g(AbstractC13123q0 abstractC13123q0, C13677f1 c13677f1, String str) {
        C6121j.m26667b(new C13676f0(c13677f1, str, EnumC13108j.KEEP, C7218o.m30201d(abstractC13123q0)));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC13121p0.b m52163h(C13714s c13714s, final WorkDatabase workDatabase, C0837a c0837a, final List<? extends InterfaceC13719u> list, final C5670j0 c5670j0, final Set<String> set) {
        final String str = c5670j0.id;
        final C5670j0 c5670j0Mo25604h = workDatabase.mo5068c0().mo25604h(str);
        if (c5670j0Mo25604h == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (c5670j0Mo25604h.state.m50133b()) {
            return AbstractC13121p0.b.NOT_APPLIED;
        }
        if (c5670j0Mo25604h.m25582o() ^ c5670j0.m25582o()) {
            Function1 function1 = new Function1() { // from class: z5.k1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13698m1.m52164i((C5670j0) obj);
                }
            };
            throw new UnsupportedOperationException("Can't update " + ((String) function1.invoke(c5670j0Mo25604h)) + " Worker to " + ((String) function1.invoke(c5670j0)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zM52221k = c13714s.m52221k(str);
        if (!zM52221k) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC13719u) it.next()).mo274b(str);
            }
        }
        workDatabase.m50008R(new Runnable() { // from class: z5.l1
            @Override // java.lang.Runnable
            public final void run() {
                C13698m1.m52165j(workDatabase, c5670j0Mo25604h, c5670j0, list, str, set, zM52221k);
            }
        });
        if (!zM52221k) {
            C13725x.m52242f(c0837a, workDatabase, list);
        }
        return zM52221k ? AbstractC13121p0.b.APPLIED_FOR_NEXT_RUN : AbstractC13121p0.b.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: renamed from: i */
    public static final String m52164i(C5670j0 spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return spec.m25582o() ? "Periodic" : "OneTime";
    }

    /* JADX INFO: renamed from: j */
    public static final void m52165j(WorkDatabase workDatabase, C5670j0 c5670j0, C5670j0 c5670j1, List list, String str, Set set, boolean z10) {
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabase.mo5068c0();
        InterfaceC5692q1 interfaceC5692q1Mo5069d0 = workDatabase.mo5069d0();
        C5670j0 c5670j0M25570e = C5670j0.m25570e(c5670j1, null, c5670j0.state, null, null, null, null, 0L, 0L, 0L, null, c5670j0.runAttemptCount, null, 0L, c5670j0.lastEnqueueTime, 0L, 0L, false, null, c5670j0.getPeriodCount(), c5670j0.getGeneration() + 1, c5670j0.getNextScheduleTimeOverride(), c5670j0.getNextScheduleTimeOverrideGeneration(), 0, null, null, 29613053, null);
        if (c5670j1.getNextScheduleTimeOverrideGeneration() == 1) {
            c5670j0M25570e.m25584q(c5670j1.getNextScheduleTimeOverride());
            c5670j0M25570e.m25585r(c5670j0M25570e.getNextScheduleTimeOverrideGeneration() + 1);
        }
        interfaceC5673k0Mo5068c0.mo25612p(C6122k.m26674c(list, c5670j0M25570e));
        interfaceC5692q1Mo5069d0.mo25701b(str);
        interfaceC5692q1Mo5069d0.m25703d(str, set);
        if (z10) {
            return;
        }
        interfaceC5673k0Mo5068c0.mo25613q(str, -1L);
        workDatabase.mo5067b0().mo25543a(str);
    }
}

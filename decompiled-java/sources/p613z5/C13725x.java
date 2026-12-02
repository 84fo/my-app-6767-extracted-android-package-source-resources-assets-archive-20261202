package p613z5;

import android.content.Context;
import androidx.work.C0837a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p026b6.C1121f;
import p150g6.C5670j0;
import p150g6.InterfaceC5673k0;
import p150g6.WorkGenerationalId;
import p165h6.C6133v;
import p583y5.AbstractC13134w;
import p583y5.InterfaceC13092b;

/* JADX INFO: renamed from: z5.x */
/* JADX INFO: loaded from: classes.dex */
public class C13725x {

    /* JADX INFO: renamed from: a */
    public static final String f50108a = AbstractC13134w.m50185i("Schedulers");

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52238b(List list, WorkGenerationalId workGenerationalId, C0837a c0837a, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC13719u) it.next()).mo274b(workGenerationalId.getWorkSpecId());
        }
        m52242f(c0837a, workDatabase, list);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC13719u m52239c(Context context, WorkDatabase workDatabase, C0837a c0837a) {
        C1121f c1121f = new C1121f(context, workDatabase, c0837a);
        C6133v.m26700c(context, SystemJobService.class, true);
        AbstractC13134w.m50183e().mo50186a(f50108a, "Created SystemJobScheduler and enabled SystemJobService");
        return c1121f;
    }

    /* JADX INFO: renamed from: d */
    public static void m52240d(InterfaceC5673k0 interfaceC5673k0, InterfaceC13092b interfaceC13092b, List<C5670j0> list) {
        if (list.size() > 0) {
            long jMo50065a = interfaceC13092b.mo50065a();
            Iterator<C5670j0> it = list.iterator();
            while (it.hasNext()) {
                interfaceC5673k0.mo25613q(it.next().id, jMo50065a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m52241e(final List<InterfaceC13719u> list, C13714s c13714s, final Executor executor, final WorkDatabase workDatabase, final C0837a c0837a) {
        c13714s.m52216e(new InterfaceC13672e() { // from class: z5.v
            @Override // p613z5.InterfaceC13672e
            /* JADX INFO: renamed from: a */
            public final void mo273a(WorkGenerationalId workGenerationalId, boolean z10) {
                executor.execute(new Runnable() { // from class: z5.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13725x.m52238b(list, workGenerationalId, c0837a, workDatabase);
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m52242f(C0837a c0837a, WorkDatabase workDatabase, List<InterfaceC13719u> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabase.mo5068c0();
        workDatabase.m50014i();
        try {
            List<C5670j0> listMo25620x = interfaceC5673k0Mo5068c0.mo25620x();
            m52240d(interfaceC5673k0Mo5068c0, c0837a.getClock(), listMo25620x);
            List<C5670j0> listMo25616t = interfaceC5673k0Mo5068c0.mo25616t(c0837a.getMaxSchedulerLimit());
            m52240d(interfaceC5673k0Mo5068c0, c0837a.getClock(), listMo25616t);
            if (listMo25620x != null) {
                listMo25616t.addAll(listMo25620x);
            }
            List<C5670j0> listMo25609m = interfaceC5673k0Mo5068c0.mo25609m(MlKitException.CODE_SCANNER_UNAVAILABLE);
            workDatabase.m50009V();
            workDatabase.m50017p();
            if (listMo25616t.size() > 0) {
                C5670j0[] c5670j0Arr = (C5670j0[]) listMo25616t.toArray(new C5670j0[listMo25616t.size()]);
                for (InterfaceC13719u interfaceC13719u : list) {
                    if (interfaceC13719u.mo276d()) {
                        interfaceC13719u.mo277e(c5670j0Arr);
                    }
                }
            }
            if (listMo25609m.size() > 0) {
                C5670j0[] c5670j0Arr2 = (C5670j0[]) listMo25609m.toArray(new C5670j0[listMo25609m.size()]);
                for (InterfaceC13719u interfaceC13719u2 : list) {
                    if (!interfaceC13719u2.mo276d()) {
                        interfaceC13719u2.mo277e(c5670j0Arr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.m50017p();
            throw th2;
        }
    }
}

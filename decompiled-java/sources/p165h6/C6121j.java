package p165h6;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p150g6.C5642a;
import p150g6.C5670j0;
import p150g6.C5710x;
import p150g6.InterfaceC5645b;
import p150g6.InterfaceC5673k0;
import p583y5.AbstractC13123q0;
import p583y5.AbstractC13134w;
import p583y5.C13119o0;
import p583y5.EnumC13108j;
import p613z5.C13676f0;
import p613z5.C13677f1;
import p613z5.C13725x;

/* JADX INFO: renamed from: h6.j */
/* JADX INFO: loaded from: classes.dex */
public class C6121j {

    /* JADX INFO: renamed from: a */
    public static final String f23463a = AbstractC13134w.m50185i("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    public static boolean m26666a(C13676f0 c13676f0) {
        C13677f1 c13677f1M52126h = c13676f0.m52126h();
        WorkDatabase workDatabaseM52142u = c13677f1M52126h.m52142u();
        workDatabaseM52142u.m50014i();
        try {
            C6122k.m26672a(workDatabaseM52142u, c13677f1M52126h.m52137n(), c13676f0);
            boolean zM26670e = m26670e(c13676f0);
            workDatabaseM52142u.m50009V();
            return zM26670e;
        } finally {
            workDatabaseM52142u.m50017p();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26667b(C13676f0 c13676f0) {
        if (!c13676f0.m52127i()) {
            if (m26666a(c13676f0)) {
                m26671f(c13676f0);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + c13676f0 + ")");
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m26668c(C13676f0 c13676f0) {
        boolean zM26669d = m26669d(c13676f0.m52126h(), c13676f0.m52125g(), (String[]) C13676f0.m52119m(c13676f0).toArray(new String[0]), c13676f0.m52123e(), c13676f0.m52121c());
        c13676f0.m52129l();
        return zM26669d;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    /* JADX INFO: renamed from: d */
    public static boolean m26669d(C13677f1 c13677f1, List<? extends AbstractC13123q0> list, String[] strArr, String str, EnumC13108j enumC13108j) {
        boolean z10;
        boolean z11;
        boolean z12;
        C13677f1 c13677f2;
        WorkDatabase workDatabase;
        boolean z13;
        String[] strArr2 = strArr;
        long jMo50065a = c13677f1.m52137n().getClock().mo50065a();
        WorkDatabase workDatabaseM52142u = c13677f1.m52142u();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                C5670j0 c5670j0Mo25604h = workDatabaseM52142u.mo5068c0().mo25604h(str2);
                if (c5670j0Mo25604h == null) {
                    AbstractC13134w.m50183e().mo50188c(f23463a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                C13119o0.c cVar = c5670j0Mo25604h.state;
                z12 &= cVar == C13119o0.c.SUCCEEDED;
                if (cVar == C13119o0.c.FAILED) {
                    z11 = true;
                } else if (cVar == C13119o0.c.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            c13677f2 = c13677f1;
            workDatabase = workDatabaseM52142u;
            z13 = false;
        } else {
            List<C5670j0.IdAndState> listMo25614r = workDatabaseM52142u.mo5068c0().mo25614r(str);
            if (listMo25614r.isEmpty()) {
                c13677f2 = c13677f1;
                workDatabase = workDatabaseM52142u;
            } else if (enumC13108j == EnumC13108j.APPEND || enumC13108j == EnumC13108j.APPEND_OR_REPLACE) {
                c13677f2 = c13677f1;
                InterfaceC5645b interfaceC5645bMo5063X = workDatabaseM52142u.mo5063X();
                List arrayList = new ArrayList();
                for (C5670j0.IdAndState idAndState : listMo25614r) {
                    if (!interfaceC5645bMo5063X.mo25532d(idAndState.id)) {
                        C13119o0.c cVar2 = idAndState.state;
                        boolean z15 = (cVar2 == C13119o0.c.SUCCEEDED) & z12;
                        if (cVar2 == C13119o0.c.FAILED) {
                            z11 = true;
                        } else if (cVar2 == C13119o0.c.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(idAndState.id);
                        z12 = z15;
                    }
                    workDatabaseM52142u = workDatabaseM52142u;
                }
                workDatabase = workDatabaseM52142u;
                if (enumC13108j == EnumC13108j.APPEND_OR_REPLACE && (z10 || z11)) {
                    InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabase.mo5068c0();
                    Iterator<C5670j0.IdAndState> it = interfaceC5673k0Mo5068c0.mo25614r(str).iterator();
                    while (it.hasNext()) {
                        interfaceC5673k0Mo5068c0.mo25597a(it.next().id);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
            } else {
                if (enumC13108j == EnumC13108j.KEEP) {
                    Iterator<C5670j0.IdAndState> it2 = listMo25614r.iterator();
                    while (it2.hasNext()) {
                        C13119o0.c cVar3 = it2.next().state;
                        if (cVar3 == C13119o0.c.ENQUEUED || cVar3 == C13119o0.c.RUNNING) {
                            return false;
                        }
                    }
                }
                c13677f2 = c13677f1;
                C6118h.m26657m(str, c13677f2);
                InterfaceC5673k0 interfaceC5673k0Mo5068c1 = workDatabaseM52142u.mo5068c0();
                Iterator<C5670j0.IdAndState> it3 = listMo25614r.iterator();
                while (it3.hasNext()) {
                    interfaceC5673k0Mo5068c1.mo25597a(it3.next().id);
                }
                workDatabase = workDatabaseM52142u;
                z13 = true;
            }
            z13 = false;
        }
        Iterator<? extends AbstractC13123q0> it4 = list.iterator();
        while (it4.hasNext()) {
            AbstractC13123q0 next = it4.next();
            C5670j0 workSpec = next.getWorkSpec();
            if (!z14 || z12) {
                workSpec.lastEnqueueTime = jMo50065a;
            } else if (z11) {
                workSpec.state = C13119o0.c.FAILED;
            } else if (z10) {
                workSpec.state = C13119o0.c.CANCELLED;
            } else {
                workSpec.state = C13119o0.c.BLOCKED;
            }
            if (workSpec.state == C13119o0.c.ENQUEUED) {
                z13 = true;
            }
            workDatabase.mo5068c0().mo25611o(C6122k.m26674c(c13677f2.m52140s(), workSpec));
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabase.mo5063X().mo25531c(new C5642a(next.m50147b(), strArr2[i10]));
                    i10++;
                    it4 = it4;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator<? extends AbstractC13123q0> it5 = it4;
            workDatabase.mo5069d0().m25703d(next.m50147b(), next.m50148c());
            if (!zIsEmpty) {
                workDatabase.mo5066a0().mo25537a(new C5710x(str, next.m50147b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z13;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m26670e(C13676f0 c13676f0) {
        List<C13676f0> listM52124f = c13676f0.m52124f();
        boolean zM26670e = false;
        if (listM52124f != null) {
            for (C13676f0 c13676f1 : listM52124f) {
                if (c13676f1.m52128k()) {
                    AbstractC13134w.m50183e().mo50193k(f23463a, "Already enqueued work ids (" + TextUtils.join(", ", c13676f1.m52122d()) + ")");
                } else {
                    zM26670e |= m26670e(c13676f1);
                }
            }
        }
        return m26668c(c13676f0) | zM26670e;
    }

    /* JADX INFO: renamed from: f */
    public static void m26671f(C13676f0 c13676f0) {
        C13677f1 c13677f1M52126h = c13676f0.m52126h();
        C13725x.m52242f(c13677f1M52126h.m52137n(), c13677f1M52126h.m52142u(), c13677f1M52126h.m52140s());
    }
}

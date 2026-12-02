package p613z5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p165h6.C6121j;
import p583y5.AbstractC13117n0;
import p583y5.AbstractC13123q0;
import p583y5.AbstractC13134w;
import p583y5.C13099e0;
import p583y5.EnumC13108j;
import p583y5.InterfaceC13091a0;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: z5.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C13676f0 extends AbstractC13117n0 {

    /* JADX INFO: renamed from: j */
    public static final String f49968j = AbstractC13134w.m50185i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    public final C13677f1 f49969a;

    /* JADX INFO: renamed from: b */
    public final String f49970b;

    /* JADX INFO: renamed from: c */
    public final EnumC13108j f49971c;

    /* JADX INFO: renamed from: d */
    public final List<? extends AbstractC13123q0> f49972d;

    /* JADX INFO: renamed from: e */
    public final List<String> f49973e;

    /* JADX INFO: renamed from: f */
    public final List<String> f49974f;

    /* JADX INFO: renamed from: g */
    public final List<C13676f0> f49975g;

    /* JADX INFO: renamed from: h */
    public boolean f49976h;

    /* JADX INFO: renamed from: i */
    public InterfaceC13091a0 f49977i;

    public C13676f0(C13677f1 c13677f1, List<? extends AbstractC13123q0> list) {
        this(c13677f1, null, EnumC13108j.KEEP, list, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m52117a(C13676f0 c13676f0) {
        c13676f0.getClass();
        C6121j.m26667b(c13676f0);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m52118j(C13676f0 c13676f0, Set<String> set) {
        set.addAll(c13676f0.m52122d());
        Set<String> setM52119m = m52119m(c13676f0);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setM52119m.contains(it.next())) {
                return true;
            }
        }
        List<C13676f0> listM52124f = c13676f0.m52124f();
        if (listM52124f != null && !listM52124f.isEmpty()) {
            Iterator<C13676f0> it2 = listM52124f.iterator();
            while (it2.hasNext()) {
                if (m52118j(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c13676f0.m52122d());
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static Set<String> m52119m(C13676f0 c13676f0) {
        HashSet hashSet = new HashSet();
        List<C13676f0> listM52124f = c13676f0.m52124f();
        if (listM52124f != null && !listM52124f.isEmpty()) {
            Iterator<C13676f0> it = listM52124f.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().m52122d());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC13091a0 m52120b() {
        if (this.f49976h) {
            AbstractC13134w.m50183e().mo50193k(f49968j, "Already enqueued work ids (" + TextUtils.join(", ", this.f49973e) + ")");
        } else {
            this.f49977i = C13099e0.m50097c(this.f49969a.m52137n().getTracer(), "EnqueueRunnable_" + m52121c().name(), this.f49969a.m52143v().mo27543c(), new Function0() { // from class: z5.e0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13676f0.m52117a(this.f49965a);
                }
            });
        }
        return this.f49977i;
    }

    /* JADX INFO: renamed from: c */
    public EnumC13108j m52121c() {
        return this.f49971c;
    }

    /* JADX INFO: renamed from: d */
    public List<String> m52122d() {
        return this.f49973e;
    }

    /* JADX INFO: renamed from: e */
    public String m52123e() {
        return this.f49970b;
    }

    /* JADX INFO: renamed from: f */
    public List<C13676f0> m52124f() {
        return this.f49975g;
    }

    /* JADX INFO: renamed from: g */
    public List<? extends AbstractC13123q0> m52125g() {
        return this.f49972d;
    }

    /* JADX INFO: renamed from: h */
    public C13677f1 m52126h() {
        return this.f49969a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m52127i() {
        return m52118j(this, new HashSet());
    }

    /* JADX INFO: renamed from: k */
    public boolean m52128k() {
        return this.f49976h;
    }

    /* JADX INFO: renamed from: l */
    public void m52129l() {
        this.f49976h = true;
    }

    public C13676f0(C13677f1 c13677f1, String str, EnumC13108j enumC13108j, List<? extends AbstractC13123q0> list) {
        this(c13677f1, str, enumC13108j, list, null);
    }

    public C13676f0(C13677f1 c13677f1, String str, EnumC13108j enumC13108j, List<? extends AbstractC13123q0> list, List<C13676f0> list2) {
        this.f49969a = c13677f1;
        this.f49970b = str;
        this.f49971c = enumC13108j;
        this.f49972d = list;
        this.f49975g = list2;
        this.f49973e = new ArrayList(list.size());
        this.f49974f = new ArrayList();
        if (list2 != null) {
            Iterator<C13676f0> it = list2.iterator();
            while (it.hasNext()) {
                this.f49974f.addAll(it.next().f49974f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (enumC13108j == EnumC13108j.REPLACE && list.get(i10).getWorkSpec().getNextScheduleTimeOverride() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strM50147b = list.get(i10).m50147b();
            this.f49973e.add(strM50147b);
            this.f49974f.add(strM50147b);
        }
    }
}

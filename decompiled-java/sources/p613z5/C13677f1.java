package p613z5;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.C0837a;
import androidx.work.impl.C0842a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p019av.InterfaceC1021p0;
import p026b6.C1121f;
import p096e6.C4090n;
import p150g6.WorkGenerationalId;
import p165h6.C6118h;
import p165h6.C6134w;
import p165h6.RunnableC6137z;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13121p0;
import p583y5.AbstractC13123q0;
import p583y5.AbstractC13134w;
import p583y5.C13103g0;
import p583y5.C13115m0;
import p583y5.C13140z;
import p583y5.EnumC13106i;
import p583y5.EnumC13108j;
import p583y5.InterfaceC13091a0;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: z5.f1 */
/* JADX INFO: loaded from: classes.dex */
public class C13677f1 extends AbstractC13121p0 {

    /* JADX INFO: renamed from: m */
    public static final String f49978m = AbstractC13134w.m50185i("WorkManagerImpl");

    /* JADX INFO: renamed from: n */
    public static C13677f1 f49979n = null;

    /* JADX INFO: renamed from: o */
    public static C13677f1 f49980o = null;

    /* JADX INFO: renamed from: p */
    public static final Object f49981p = new Object();

    /* JADX INFO: renamed from: b */
    public Context f49982b;

    /* JADX INFO: renamed from: c */
    public C0837a f49983c;

    /* JADX INFO: renamed from: d */
    public WorkDatabase f49984d;

    /* JADX INFO: renamed from: e */
    public InterfaceC6426b f49985e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC13719u> f49986f;

    /* JADX INFO: renamed from: g */
    public C13714s f49987g;

    /* JADX INFO: renamed from: h */
    public C6134w f49988h;

    /* JADX INFO: renamed from: i */
    public boolean f49989i = false;

    /* JADX INFO: renamed from: j */
    public BroadcastReceiver.PendingResult f49990j;

    /* JADX INFO: renamed from: k */
    public final C4090n f49991k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC1021p0 f49992l;

    /* JADX INFO: renamed from: z5.f1$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m52148a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public C13677f1(Context context, C0837a c0837a, InterfaceC6426b interfaceC6426b, WorkDatabase workDatabase, List<InterfaceC13719u> list, C13714s c13714s, C4090n c4090n) {
        Context applicationContext = context.getApplicationContext();
        if (a.m52148a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        AbstractC13134w.m50184h(new AbstractC13134w.a(c0837a.getMinimumLoggingLevel()));
        this.f49982b = applicationContext;
        this.f49985e = interfaceC6426b;
        this.f49984d = workDatabase;
        this.f49987g = c13714s;
        this.f49991k = c4090n;
        this.f49983c = c0837a;
        this.f49986f = list;
        InterfaceC1021p0 interfaceC1021p0M5108f = C0842a.m5108f(interfaceC6426b);
        this.f49992l = interfaceC1021p0M5108f;
        this.f49988h = new C6134w(this.f49984d);
        C13725x.m52241e(list, this.f49987g, interfaceC6426b.mo27543c(), this.f49984d, c0837a);
        this.f49985e.m27544d(new ForceStopRunnable(applicationContext, this));
        C13670d0.m52112c(interfaceC1021p0M5108f, this.f49982b, c0837a, workDatabase);
    }

    /* JADX INFO: renamed from: i */
    public static void m52130i(Context context, C0837a c0837a) {
        synchronized (f49981p) {
            try {
                C13677f1 c13677f1 = f49979n;
                if (c13677f1 != null && f49980o != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c13677f1 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f49980o == null) {
                        f49980o = C0842a.m5105c(applicationContext, c0837a);
                    }
                    f49979n = f49980o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Unit m52131j(C13677f1 c13677f1) {
        C1121f.m6319a(c13677f1.m52136m());
        c13677f1.m52142u().mo5068c0().mo25610n();
        C13725x.m52242f(c13677f1.m52137n(), c13677f1.m52142u(), c13677f1.m52140s());
        return Unit.f28062a;
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public static C13677f1 m52132o() {
        synchronized (f49981p) {
            try {
                C13677f1 c13677f1 = f49979n;
                if (c13677f1 != null) {
                    return c13677f1;
                }
                return f49980o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static C13677f1 m52133p(Context context) {
        C13677f1 c13677f1M52132o;
        synchronized (f49981p) {
            try {
                c13677f1M52132o = m52132o();
                if (c13677f1M52132o == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof C0837a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m52130i(applicationContext, ((C0837a.c) applicationContext).mo5028b());
                    c13677f1M52132o = m52133p(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c13677f1M52132o;
    }

    @Override // p583y5.AbstractC13121p0
    /* JADX INFO: renamed from: a */
    public InterfaceC13091a0 mo50136a(String str) {
        return C6118h.m26659o(str, this);
    }

    @Override // p583y5.AbstractC13121p0
    /* JADX INFO: renamed from: b */
    public InterfaceC13091a0 mo50137b(String str) {
        return C6118h.m26655k(str, this);
    }

    @Override // p583y5.AbstractC13121p0
    /* JADX INFO: renamed from: c */
    public InterfaceC13091a0 mo50138c(List<? extends AbstractC13123q0> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new C13676f0(this, list).m52120b();
    }

    @Override // p583y5.AbstractC13121p0
    /* JADX INFO: renamed from: e */
    public InterfaceC13091a0 mo50140e(String str, EnumC13106i enumC13106i, C13103g0 c13103g0) {
        return enumC13106i == EnumC13106i.UPDATE ? C13698m1.m52160e(this, str, c13103g0) : m52135l(str, enumC13106i, c13103g0).m52120b();
    }

    @Override // p583y5.AbstractC13121p0
    /* JADX INFO: renamed from: f */
    public InterfaceC13091a0 mo50141f(String str, EnumC13108j enumC13108j, List<C13140z> list) {
        return new C13676f0(this, str, enumC13108j, list).m52120b();
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC13091a0 m52134k(UUID uuid) {
        return C6118h.m26652h(uuid, this);
    }

    /* JADX INFO: renamed from: l */
    public C13676f0 m52135l(String str, EnumC13106i enumC13106i, C13103g0 c13103g0) {
        return new C13676f0(this, str, enumC13106i == EnumC13106i.KEEP ? EnumC13108j.KEEP : EnumC13108j.REPLACE, Collections.singletonList(c13103g0));
    }

    /* JADX INFO: renamed from: m */
    public Context m52136m() {
        return this.f49982b;
    }

    /* JADX INFO: renamed from: n */
    public C0837a m52137n() {
        return this.f49983c;
    }

    /* JADX INFO: renamed from: q */
    public C6134w m52138q() {
        return this.f49988h;
    }

    /* JADX INFO: renamed from: r */
    public C13714s m52139r() {
        return this.f49987g;
    }

    /* JADX INFO: renamed from: s */
    public List<InterfaceC13719u> m52140s() {
        return this.f49986f;
    }

    /* JADX INFO: renamed from: t */
    public C4090n m52141t() {
        return this.f49991k;
    }

    /* JADX INFO: renamed from: u */
    public WorkDatabase m52142u() {
        return this.f49984d;
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC6426b m52143v() {
        return this.f49985e;
    }

    /* JADX INFO: renamed from: w */
    public void m52144w() {
        synchronized (f49981p) {
            try {
                this.f49989i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f49990j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f49990j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m52145x() {
        C13115m0.m50128a(m52137n().getTracer(), "ReschedulingWork", new Function0() { // from class: z5.e1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13677f1.m52131j(this.f49966a);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public void m52146y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f49981p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f49990j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f49990j = pendingResult;
                if (this.f49989i) {
                    pendingResult.finish();
                    this.f49990j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m52147z(WorkGenerationalId workGenerationalId, int i10) {
        this.f49985e.m27544d(new RunnableC6137z(this.f49987g, new C13727y(workGenerationalId), true, i10));
    }
}

package gb;

import android.app.Activity;
import android.app.Application;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p169ha.C6163o;
import p268l9.C7481b;
import p457tb.C11292k;
import p457tb.InterfaceC11276c;
import p555x9.C12809a;

/* JADX INFO: renamed from: gb.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5806g0 implements InterfaceC5794d0 {

    /* JADX INFO: renamed from: a */
    public final Application f22863a;

    /* JADX INFO: renamed from: b */
    public final C6163o f22864b;

    /* JADX INFO: renamed from: c */
    public final C5836o f22865c;

    public C5806g0(Application application, C6163o c6163o, C5836o c5836o) {
        this.f22863a = application;
        this.f22864b = c6163o;
        this.f22865c = c5836o;
    }

    @Override // gb.InterfaceC5794d0
    /* JADX INFO: renamed from: a */
    public final Task mo25999a(final C5796d2 c5796d2) {
        final boolean z10 = false;
        if (c5796d2.zzc() == 0 && !C12809a.m49083a(this.f22863a)) {
            z10 = true;
        }
        Task taskMo25983q = m26005c().mo25983q(c5796d2, z10);
        final C11292k c11292k = new C11292k();
        taskMo25983q.mo12265i(C5856u1.m26063a(), new InterfaceC11276c() { // from class: gb.f0
            @Override // p457tb.InterfaceC11276c
            public final /* synthetic */ Object then(Task task) {
                return this.f22858a.m26004b(c5796d2, z10, task);
            }
        }).mo12259c(C5856u1.m26063a(), new OnCompleteListener() { // from class: gb.e0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                C11292k c11292k2 = c11292k;
                if (task.isSuccessful()) {
                    c11292k2.m44266e(C5810h0.m26008a(((C5804f2) task.getResult()).zza()));
                    return;
                }
                Exception exception = task.getException();
                if (exception instanceof C7481b) {
                    c11292k2.m44266e(C5810h0.m26009b(((C7481b) exception).m31187a()));
                } else {
                    C5791c1.m25997a(exception);
                    c11292k2.m44265d(exception);
                }
            }
        });
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Task m26004b(C5796d2 c5796d2, boolean z10, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if ((exception instanceof C7481b) && ((C7481b) exception).m31188b() == 20) {
                C5852t0.m26052a("GamesAuthenticator", "Service connection suspended during the first sign-in attempt. Trying again.");
                return m26005c().mo25983q(c5796d2, z10);
            }
        }
        return task;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC5865x1 m26005c() {
        Activity activityM26768d = this.f22864b.m26768d();
        if (activityM26768d != null) {
            return C5862w1.m26065a(activityM26768d, this.f22865c.f22902b);
        }
        C5836o c5836o = this.f22865c;
        return C5862w1.m26065a(c5836o.f22901a, c5836o.f22902b);
    }
}

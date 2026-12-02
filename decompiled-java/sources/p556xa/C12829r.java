package p556xa;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p242k9.C7046f;
import p268l9.C7481b;
import p457tb.C11296m;
import p457tb.InterfaceC11276c;
import p586y8.C13171c;
import p586y8.InterfaceC13170b;

/* JADX INFO: renamed from: xa.r */
/* JADX INFO: loaded from: classes.dex */
public final class C12829r implements InterfaceC13170b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13170b f47065a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13170b f47066b;

    public C12829r(Context context) {
        this.f47065a = new C12827p(context, C7046f.m29562f());
        this.f47066b = C12823l.m49102c(context);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Task m49109a(C12829r c12829r, Task task) {
        if (!task.isSuccessful() && !task.mo12268l()) {
            Exception exception = task.getException();
            if (exception instanceof C7481b) {
                int iM31188b = ((C7481b) exception).m31188b();
                if (iM31188b == 43001 || iM31188b == 43002 || iM31188b == 43003 || iM31188b == 17) {
                    return c12829r.f47066b.mo49108j();
                }
                if (iM31188b == 43000) {
                    return C11296m.m44271e(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (iM31188b == 15) {
                    return C11296m.m44271e(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return task;
    }

    @Override // p586y8.InterfaceC13170b
    /* JADX INFO: renamed from: j */
    public final Task<C13171c> mo49108j() {
        return this.f47065a.mo49108j().mo12266j(new InterfaceC11276c() { // from class: xa.q
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task) {
                return C12829r.m49109a(this.f47064a, task);
            }
        });
    }
}

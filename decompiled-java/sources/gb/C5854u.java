package gb;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p268l9.AbstractC7486g;
import p457tb.C11292k;

/* JADX INFO: renamed from: gb.u */
/* JADX INFO: loaded from: classes.dex */
public final class C5854u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5829m f22929a;

    /* JADX INFO: renamed from: b */
    public final C11292k f22930b;

    public C5854u(InterfaceC5829m interfaceC5829m, C11292k c11292k) {
        this.f22929a = interfaceC5829m;
        this.f22930b = c11292k;
    }

    /* JADX INFO: renamed from: a */
    public final void m26060a(AbstractC7486g abstractC7486g) {
        this.f22929a.mo26003a(abstractC7486g).mo12259c(C5856u1.m26063a(), new OnCompleteListener() { // from class: gb.t
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                this.f22925a.m26062c(task);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m26061b(Exception exc) {
        this.f22930b.m44263b(exc);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m26062c(Task task) {
        if (task.isSuccessful()) {
            this.f22930b.m44264c(task.getResult());
            return;
        }
        C11292k c11292k = this.f22930b;
        Exception exception = task.getException();
        C5791c1.m25997a(exception);
        c11292k.m44263b(exception);
    }
}

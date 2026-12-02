package p190i6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p019av.AbstractC1003l0;
import p019av.C1046v1;
import p165h6.C6136y;

/* JADX INFO: renamed from: i6.c */
/* JADX INFO: loaded from: classes.dex */
public class C6427c implements InterfaceC6426b {

    /* JADX INFO: renamed from: a */
    public final C6136y f24870a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1003l0 f24871b;

    /* JADX INFO: renamed from: c */
    public final Handler f24872c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public final Executor f24873d = new a();

    /* JADX INFO: renamed from: i6.c$a */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C6427c.this.f24872c.post(runnable);
        }
    }

    public C6427c(Executor executor) {
        C6136y c6136y = new C6136y(executor);
        this.f24870a = c6136y;
        this.f24871b = C1046v1.m5951b(c6136y);
    }

    @Override // p190i6.InterfaceC6426b
    /* JADX INFO: renamed from: a */
    public Executor mo27541a() {
        return this.f24873d;
    }

    @Override // p190i6.InterfaceC6426b
    /* JADX INFO: renamed from: b */
    public AbstractC1003l0 mo27542b() {
        return this.f24871b;
    }

    @Override // p190i6.InterfaceC6426b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C6136y mo27543c() {
        return this.f24870a;
    }
}

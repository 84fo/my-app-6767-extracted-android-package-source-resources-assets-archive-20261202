package p214j9;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p073db.C3698e;
import p526w9.ThreadFactoryC12519b;

/* JADX INFO: renamed from: j9.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6783d0 {

    /* JADX INFO: renamed from: e */
    public static C6783d0 f26195e;

    /* JADX INFO: renamed from: a */
    public final Context f26196a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f26197b;

    /* JADX INFO: renamed from: c */
    public ServiceConnectionC6807x f26198c = new ServiceConnectionC6807x(this, null);

    /* JADX INFO: renamed from: d */
    public int f26199d = 1;

    public C6783d0(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f26197b = scheduledExecutorService;
        this.f26196a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C6783d0 m28740b(Context context) {
        try {
            if (f26195e == null) {
                C3698e.m19224a();
                f26195e = new C6783d0(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC12519b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f26195e;
    }

    /* JADX INFO: renamed from: c */
    public final Task m28742c(int i10, Bundle bundle) {
        return m28745g(new C6809z(m28744f(), i10, bundle));
    }

    /* JADX INFO: renamed from: d */
    public final Task m28743d(int i10, Bundle bundle) {
        return m28745g(new C6781c0(m28744f(), i10, bundle));
    }

    /* JADX INFO: renamed from: f */
    public final synchronized int m28744f() {
        int i10;
        i10 = this.f26199d;
        this.f26199d = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized Task m28745g(AbstractC6777a0 abstractC6777a0) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(abstractC6777a0.toString()));
            }
            if (!this.f26198c.m28756g(abstractC6777a0)) {
                ServiceConnectionC6807x serviceConnectionC6807x = new ServiceConnectionC6807x(this, null);
                this.f26198c = serviceConnectionC6807x;
                serviceConnectionC6807x.m28756g(abstractC6777a0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return abstractC6777a0.f26179b.m44262a();
    }
}

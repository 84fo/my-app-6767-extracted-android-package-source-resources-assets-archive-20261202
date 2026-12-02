package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.AbstractC0839c;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p190i6.InterfaceC6426b;
import p579y1.C13018c;
import p583y5.AbstractC13131u0;
import p583y5.C13110k;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.work.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0839c {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX INFO: renamed from: androidx.work.c$a */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        public static final class C13994a extends a {

            /* JADX INFO: renamed from: a */
            public final C0838b f3877a;

            public C13994a() {
                this(C0838b.f3874c);
            }

            /* JADX INFO: renamed from: e */
            public C0838b m5061e() {
                return this.f3877a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C13994a.class != obj.getClass()) {
                    return false;
                }
                return this.f3877a.equals(((C13994a) obj).f3877a);
            }

            public int hashCode() {
                return (C13994a.class.getName().hashCode() * 31) + this.f3877a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f3877a + '}';
            }

            public C13994a(C0838b c0838b) {
                this.f3877a = c0838b;
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$b */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public final C0838b f3878a;

            public c() {
                this(C0838b.f3874c);
            }

            /* JADX INFO: renamed from: e */
            public C0838b m5062e() {
                return this.f3878a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f3878a.equals(((c) obj).f3878a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f3878a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f3878a + '}';
            }

            public c(C0838b c0838b) {
                this.f3878a = c0838b;
            }
        }

        /* JADX INFO: renamed from: a */
        public static a m5057a() {
            return new C13994a();
        }

        /* JADX INFO: renamed from: b */
        public static a m5058b(C0838b c0838b) {
            return new C13994a(c0838b);
        }

        /* JADX INFO: renamed from: c */
        public static a m5059c() {
            return new b();
        }

        /* JADX INFO: renamed from: d */
        public static a m5060d() {
            return new c();
        }
    }

    public AbstractC0839c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m5056a(C13018c.a aVar) {
        aVar.m49683f(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.m4973a();
    }

    public InterfaceFutureC10017x<C13110k> getForegroundInfoAsync() {
        return C13018c.m49677a(new C13018c.c() { // from class: y5.v
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return AbstractC0839c.m5056a(aVar);
            }
        });
    }

    public final UUID getId() {
        return this.mWorkerParams.m4975c();
    }

    public final C0838b getInputData() {
        return this.mWorkerParams.m4976d();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.m4977e();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.m4979g();
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.m4980h();
    }

    public InterfaceC6426b getTaskExecutor() {
        return this.mWorkerParams.m4981i();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.m4982j();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.m4983k();
    }

    public AbstractC13131u0 getWorkerFactory() {
        return this.mWorkerParams.m4985m();
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final InterfaceFutureC10017x<Void> setForegroundAsync(C13110k c13110k) {
        return this.mWorkerParams.m4974b().mo26642a(getApplicationContext(), getId(), c13110k);
    }

    public InterfaceFutureC10017x<Void> setProgressAsync(C0838b c0838b) {
        return this.mWorkerParams.m4978f().mo26644a(getApplicationContext(), getId(), c0838b);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract InterfaceFutureC10017x<a> startWork();

    public final void stop(int i10) {
        if (this.mStopReason.compareAndSet(-256, i10)) {
            onStopped();
        }
    }
}

package p431rv;

import com.github.luben.zstd.BuildConfig;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import mv.C8386a;
import mv.C8405j0;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9059q;
import p401qv.AbstractC10554a;
import p401qv.C10556c;
import p401qv.C10557d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00015\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001bB1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b,\u0010-R\u001a\u00101\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001a088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00109¨\u0006;"}, m29992d2 = {"Lrv/o;", BuildConfig.FLAVOR, "Lqv/d;", "taskRunner", BuildConfig.FLAVOR, "maxIdleConnections", BuildConfig.FLAVOR, "keepAliveDuration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "Lrv/g;", "connectionListener", "<init>", "(Lqv/d;IJLjava/util/concurrent/TimeUnit;Lrv/g;)V", "d", "()I", BuildConfig.FLAVOR, "doExtensiveHealthChecks", "Lmv/a;", "address", "Lrv/m;", "call", BuildConfig.FLAVOR, "Lmv/j0;", "routes", "requireMultiplexed", "Lrv/n;", "a", "(ZLmv/a;Lrv/m;Ljava/util/List;Z)Lrv/n;", "connection", BuildConfig.FLAVOR, "g", "(Lrv/n;)V", "c", "(Lrv/n;)Z", "now", "b", "(J)J", "h", "()V", "f", "(Lrv/n;J)I", "I", "Lrv/g;", "e", "()Lrv/g;", "J", "getKeepAliveDurationNs$okhttp", "()J", "keepAliveDurationNs", "Lqv/c;", "Lqv/c;", "cleanupQueue", "rv/o$b", "Lrv/o$b;", "cleanupTask", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "connections", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10840o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int maxIdleConnections;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC10832g connectionListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long keepAliveDurationNs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C10556c cleanupQueue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final b cleanupTask;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<C10839n> connections;

    /* JADX INFO: renamed from: rv.o$b */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"rv/o$b", "Lqv/a;", BuildConfig.FLAVOR, "f", "()J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC10554a {
        public b(String str) {
            super(str, false, 2, null);
        }

        @Override // p401qv.AbstractC10554a
        /* JADX INFO: renamed from: f */
        public long mo40428f() {
            return C10840o.this.m42675b(System.nanoTime());
        }
    }

    public C10840o(@NotNull C10557d taskRunner, int i10, long j10, @NotNull TimeUnit timeUnit, @NotNull AbstractC10832g connectionListener) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        this.maxIdleConnections = i10;
        this.connectionListener = connectionListener;
        this.keepAliveDurationNs = timeUnit.toNanos(j10);
        this.cleanupQueue = taskRunner.m41783k();
        this.cleanupTask = new b(C9059q.f34476c + " ConnectionPool connection closer");
        this.connections = new ConcurrentLinkedQueue<>();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:9:0x0029, B:14:0x0032, B:17:0x0039), top: B:38:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:9:0x0029, B:14:0x0032, B:17:0x0039), top: B:38:0x0029 }] */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C10839n m42674a(boolean doExtensiveHealthChecks, @NotNull C8386a address, @NotNull C10838m call, @Nullable List<C8405j0> routes, boolean requireMultiplexed) {
        boolean z10;
        boolean noNewExchanges;
        Socket socketM42619D;
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Iterator<C10839n> it = this.connections.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C10839n next = it.next();
            Intrinsics.checkNotNull(next);
            synchronized (next) {
                z10 = false;
                if (requireMultiplexed) {
                    try {
                        if (next.m42665r()) {
                            if (!next.m42663p(address, routes)) {
                                call.m42625c(next);
                                z10 = true;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else if (!next.m42663p(address, routes)) {
                    call.m42625c(next);
                    z10 = true;
                }
            }
            if (z10) {
                if (next.m42664q(doExtensiveHealthChecks)) {
                    return next;
                }
                synchronized (next) {
                    noNewExchanges = next.getNoNewExchanges();
                    next.m42671x(true);
                    socketM42619D = call.m42619D();
                }
                if (socketM42619D != null) {
                    C9059q.m37026h(socketM42619D);
                    this.connectionListener.m42570f(next);
                } else if (!noNewExchanges) {
                    this.connectionListener.m42572h(next);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final long m42675b(long now) {
        long j10 = (now - this.keepAliveDurationNs) + 1;
        Iterator<C10839n> it = this.connections.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        C10839n c10839n = null;
        long j11 = Long.MAX_VALUE;
        int i10 = 0;
        C10839n c10839n2 = null;
        C10839n c10839n3 = null;
        int i11 = 0;
        while (it.hasNext()) {
            C10839n next = it.next();
            Intrinsics.checkNotNull(next);
            synchronized (next) {
                if (m42679f(next, now) > 0) {
                    i11++;
                } else {
                    long idleAtNs = next.getIdleAtNs();
                    if (idleAtNs < j10) {
                        c10839n2 = next;
                        j10 = idleAtNs;
                    }
                    i10++;
                    if (idleAtNs < j11) {
                        c10839n3 = next;
                        j11 = idleAtNs;
                    }
                }
                Unit unit = Unit.f28062a;
            }
        }
        if (c10839n2 != null) {
            c10839n = c10839n2;
        } else if (i10 > this.maxIdleConnections) {
            j10 = j11;
            c10839n = c10839n3;
        } else {
            j10 = -1;
        }
        if (c10839n == null) {
            if (c10839n3 != null) {
                return (j11 + this.keepAliveDurationNs) - now;
            }
            if (i11 > 0) {
                return this.keepAliveDurationNs;
            }
            return -1L;
        }
        synchronized (c10839n) {
            if (!c10839n.m42656i().isEmpty()) {
                return 0L;
            }
            if (c10839n.getIdleAtNs() != j10) {
                return 0L;
            }
            c10839n.m42671x(true);
            this.connections.remove(c10839n);
            C9059q.m37026h(c10839n.getJavaNetSocket());
            this.connectionListener.m42570f(c10839n);
            if (this.connections.isEmpty()) {
                this.cleanupQueue.m41758a();
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m42676c(@NotNull C10839n connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (C9059q.f34475b && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.getNoNewExchanges() && this.maxIdleConnections != 0) {
            m42681h();
            return false;
        }
        connection.m42671x(true);
        this.connections.remove(connection);
        if (this.connections.isEmpty()) {
            this.cleanupQueue.m41758a();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final int m42677d() {
        return this.connections.size();
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC10832g getConnectionListener() {
        return this.connectionListener;
    }

    /* JADX INFO: renamed from: f */
    public final int m42679f(C10839n connection, long now) {
        if (C9059q.f34475b && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        List<Reference<C10838m>> listM42656i = connection.m42656i();
        int i10 = 0;
        while (i10 < listM42656i.size()) {
            Reference<C10838m> reference = listM42656i.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                Intrinsics.m30302d(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                C9733c.INSTANCE.m39027e().mo39008n("A connection to " + connection.m42668u().getAddress().getUrl() + " was leaked. Did you forget to close a response body?", ((C10838m.b) reference).getCallStackTrace());
                listM42656i.remove(i10);
                if (listM42656i.isEmpty()) {
                    connection.m42670w(now - this.keepAliveDurationNs);
                    return 0;
                }
            }
        }
        return listM42656i.size();
    }

    /* JADX INFO: renamed from: g */
    public final void m42680g(@NotNull C10839n connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!C9059q.f34475b || Thread.holdsLock(connection)) {
            this.connections.add(connection);
            m42681h();
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    /* JADX INFO: renamed from: h */
    public final void m42681h() {
        C10556c.m41757m(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
    }
}

package p431rv;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p317nv.C9059q;
import p401qv.AbstractC10554a;
import p401qv.C10556c;
import p401qv.C10557d;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\"\u0010'\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u000b0\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006("}, m29992d2 = {"Lrv/k;", "Lrv/i;", "Lrv/t;", "routePlanner", "Lqv/d;", "taskRunner", "<init>", "(Lrv/t;Lqv/d;)V", "Lrv/n;", "a", "()Lrv/n;", "Lrv/t$a;", "g", "()Lrv/t$a;", BuildConfig.FLAVOR, "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "e", "(JLjava/util/concurrent/TimeUnit;)Lrv/t$a;", BuildConfig.FLAVOR, "f", "()V", "Lrv/t;", "b", "()Lrv/t;", "Lqv/d;", "c", "J", "connectDelayNanos", "d", "nextTcpConnectAtNanos", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lrv/t$b;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "tcpConnectsInFlight", "Ljava/util/concurrent/BlockingQueue;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/BlockingQueue;", "connectResults", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10836k implements InterfaceC10834i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10845t routePlanner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C10557d taskRunner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long connectDelayNanos;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long nextTcpConnectAtNanos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC10845t.b> tcpConnectsInFlight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final BlockingQueue<InterfaceC10845t.ConnectResult> connectResults;

    /* JADX INFO: renamed from: rv.k$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"rv/k$a", "Lqv/a;", BuildConfig.FLAVOR, "f", "()J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC10554a {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10845t.b f40100e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C10836k f40101f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC10845t.b bVar, C10836k c10836k) {
            super(str, false, 2, null);
            this.f40100e = bVar;
            this.f40101f = c10836k;
        }

        @Override // p401qv.AbstractC10554a
        /* JADX INFO: renamed from: f */
        public long mo40428f() throws InterruptedException {
            InterfaceC10845t.ConnectResult connectResult;
            try {
                connectResult = this.f40100e.mo42555h();
            } catch (Throwable th2) {
                connectResult = new InterfaceC10845t.ConnectResult(this.f40100e, null, th2, 2, null);
            }
            if (!this.f40101f.tcpConnectsInFlight.contains(this.f40100e)) {
                return -1L;
            }
            this.f40101f.connectResults.put(connectResult);
            return -1L;
        }
    }

    public C10836k(@NotNull InterfaceC10845t routePlanner, @NotNull C10557d taskRunner) {
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.routePlanner = routePlanner;
        this.taskRunner = taskRunner;
        this.connectDelayNanos = TimeUnit.MILLISECONDS.toNanos(250L);
        this.nextTcpConnectAtNanos = Long.MIN_VALUE;
        this.tcpConnectsInFlight = new CopyOnWriteArrayList<>();
        this.connectResults = taskRunner.getBackend().mo41787e(new LinkedBlockingDeque());
    }

    @Override // p431rv.InterfaceC10834i
    @NotNull
    /* JADX INFO: renamed from: a */
    public C10839n mo42602a() throws IOException {
        InterfaceC10845t.ConnectResult connectResultM42612g;
        long j10;
        IOException iOException = null;
        while (true) {
            try {
                if (this.tcpConnectsInFlight.isEmpty() && !InterfaceC10845t.m42705b(getRoutePlanner(), null, 1, null)) {
                    m42611f();
                    Intrinsics.checkNotNull(iOException);
                    throw iOException;
                }
                if (getRoutePlanner().mo42694m()) {
                    throw new IOException("Canceled");
                }
                long jMo41785c = this.taskRunner.getBackend().mo41785c();
                long j11 = this.nextTcpConnectAtNanos - jMo41785c;
                if (this.tcpConnectsInFlight.isEmpty() || j11 <= 0) {
                    connectResultM42612g = m42612g();
                    j10 = this.connectDelayNanos;
                    this.nextTcpConnectAtNanos = jMo41785c + j10;
                } else {
                    j10 = j11;
                    connectResultM42612g = null;
                }
                if (connectResultM42612g != null || (connectResultM42612g = m42610e(j10, TimeUnit.NANOSECONDS)) != null) {
                    if (connectResultM42612g.m42711f()) {
                        m42611f();
                        if (!connectResultM42612g.getPlan().getIsReady()) {
                            connectResultM42612g = connectResultM42612g.getPlan().getResult();
                        }
                        if (connectResultM42612g.m42711f()) {
                            C10839n connection = connectResultM42612g.getPlan().getConnection();
                            m42611f();
                            return connection;
                        }
                    }
                    Throwable thM42710e = connectResultM42612g.m42710e();
                    if (thM42710e != null) {
                        if (!(thM42710e instanceof IOException)) {
                            throw thM42710e;
                        }
                        if (iOException == null) {
                            iOException = (IOException) thM42710e;
                        } else {
                            C13927a.m52660a(iOException, thM42710e);
                        }
                    }
                    InterfaceC10845t.b bVarM42708c = connectResultM42612g.m42708c();
                    if (bVarM42708c != null) {
                        getRoutePlanner().mo42685c().addFirst(bVarM42708c);
                    }
                }
            } catch (Throwable th2) {
                m42611f();
                throw th2;
            }
        }
    }

    @Override // p431rv.InterfaceC10834i
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC10845t getRoutePlanner() {
        return this.routePlanner;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC10845t.ConnectResult m42610e(long timeout, TimeUnit unit) {
        InterfaceC10845t.ConnectResult connectResultPoll;
        if (this.tcpConnectsInFlight.isEmpty() || (connectResultPoll = this.connectResults.poll(timeout, unit)) == null) {
            return null;
        }
        this.tcpConnectsInFlight.remove(connectResultPoll.getPlan());
        return connectResultPoll;
    }

    /* JADX INFO: renamed from: f */
    public final void m42611f() {
        Iterator<InterfaceC10845t.b> it = this.tcpConnectsInFlight.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC10845t.b next = it.next();
            next.cancel();
            InterfaceC10845t.b bVarMo42549b = next.mo42549b();
            if (bVarMo42549b != null) {
                getRoutePlanner().mo42685c().addLast(bVarMo42549b);
            }
        }
        this.tcpConnectsInFlight.clear();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC10845t.ConnectResult m42612g() {
        InterfaceC10845t.b c10835j;
        if (InterfaceC10845t.m42705b(getRoutePlanner(), null, 1, null)) {
            try {
                c10835j = getRoutePlanner().mo42686d();
            } catch (Throwable th2) {
                c10835j = new C10835j(th2);
            }
            if (c10835j.getIsReady()) {
                return new InterfaceC10845t.ConnectResult(c10835j, null, null, 6, null);
            }
            if (c10835j instanceof C10835j) {
                return ((C10835j) c10835j).m42605f();
            }
            this.tcpConnectsInFlight.add(c10835j);
            C10556c.m41757m(this.taskRunner.m41783k(), new a(C9059q.f34476c + " connect " + getRoutePlanner().getAddress().getUrl().m34607r(), c10835j, this), 0L, 2, null);
        }
        return null;
    }
}

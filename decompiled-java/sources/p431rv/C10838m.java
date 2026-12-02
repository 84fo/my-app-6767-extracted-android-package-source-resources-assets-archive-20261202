package p431rv;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import mv.AbstractC8416s;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8394e;
import mv.InterfaceC8396f;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4718c;
import p317nv.AbstractC9049g;
import p317nv.C9056n;
import p317nv.C9059q;
import p370pv.C10132a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.internal.Intrinsics;
import sv.C11120a;
import sv.C11121b;
import sv.C11126g;
import sv.C11129j;

/* JADX INFO: renamed from: rv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001W\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002EIB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001eH\u0000¢\u0006\u0004\b%\u0010 J%\u0010*\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102JK\u00108\u001a\u0004\u0018\u00010\u000f2\u0006\u00103\u001a\u00020,2\b\b\u0002\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\b2\b\b\u0002\u00106\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b:\u0010\u0011J\u0011\u0010<\u001a\u0004\u0018\u00010;H\u0000¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010\u000eJ\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010\u000eJ\u0017\u0010A\u001a\u00020\f2\u0006\u0010@\u001a\u00020\bH\u0000¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\b¢\u0006\u0004\bC\u0010\u001dJ\u000f\u0010D\u001a\u00020\u0014H\u0000¢\u0006\u0004\bD\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010L\u001a\u0004\bM\u0010\u001dR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010V\u001a\u00020R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010aR(\u00100\u001a\u0004\u0018\u00010/2\b\u0010c\u001a\u0004\u0018\u00010/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010d\u001a\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010LR(\u0010k\u001a\u0004\u0018\u00010,2\b\u0010c\u001a\u0004\u0018\u00010,8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bA\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010LR\u0016\u0010n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010LR\u0016\u0010o\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010LR\u0016\u0010p\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010LR\u0016\u0010q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010LR\u0016\u0010r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010LR\u0018\u00103\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR \u0010x\u001a\b\u0012\u0004\u0012\u00020t0s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010u\u001a\u0004\bv\u0010wR\"\u0010}\u001a\u0010\u0012\f\u0012\n {*\u0004\u0018\u00010z0z0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010|¨\u0006~"}, m29992d2 = {"Lrv/m;", "Lmv/e;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lmv/d0;", "client", "Lmv/f0;", "originalRequest", BuildConfig.FLAVOR, "forWebSocket", "<init>", "(Lmv/d0;Lmv/f0;Z)V", BuildConfig.FLAVOR, "f", "()V", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)Ljava/io/IOException;", "cause", "H", BuildConfig.FLAVOR, "J", "()Ljava/lang/String;", "i", "()Lmv/e;", "h", "()Lmv/f0;", "cancel", "m", "()Z", "Lmv/h0;", "j", "()Lmv/h0;", "Lmv/f;", "responseCallback", "b0", "(Lmv/f;)V", "v", "request", "newRoutePlanner", "Lsv/g;", "chain", "k", "(Lmv/f0;ZLsv/g;)V", "Lrv/h;", "x", "(Lsv/g;)Lrv/h;", "Lrv/n;", "connection", "c", "(Lrv/n;)V", "exchange", "requestDone", "responseDone", "socketSourceDone", "socketSinkDone", "y", "(Lrv/h;ZZZZLjava/io/IOException;)Ljava/io/IOException;", "B", "Ljava/net/Socket;", "D", "()Ljava/net/Socket;", "G", "M", "closeExchange", "l", "(Z)V", "F", "C", "a", "Lmv/d0;", "o", "()Lmv/d0;", "b", "Lmv/f0;", "t", "Z", "r", "Lrv/o;", "d", "Lrv/o;", "connectionPool", "Lmv/s;", "Lmv/s;", "q", "()Lmv/s;", "eventListener", "rv/m$c", "Lrv/m$c;", "timeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executed", "Ljava/lang/Object;", "callStackTrace", "Lrv/i;", "Lrv/i;", "exchangeFinder", "value", "Lrv/n;", "p", "()Lrv/n;", "timeoutEarlyExit", "Lrv/h;", "s", "()Lrv/h;", "interceptorScopedExchange", "requestBodyOpen", "n", "responseBodyOpen", "socketSinkOpen", "socketSourceOpen", "expectMoreExchanges", "canceled", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lrv/t$b;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "u", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "plansToCancel", "Ljava/util/concurrent/atomic/AtomicReference;", "Lnv/g;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "tags", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10838m implements InterfaceC8394e, Cloneable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C8393d0 client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C8397f0 originalRequest;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean forWebSocket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C10840o connectionPool;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC8416s eventListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final c timeout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean executed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Object callStackTrace;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC10834i exchangeFinder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public C10839n connection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean timeoutEarlyExit;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public C10833h interceptorScopedExchange;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean requestBodyOpen;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean responseBodyOpen;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean socketSinkOpen;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean socketSourceOpen;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean expectMoreExchanges;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public volatile boolean canceled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public volatile C10833h exchange;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC10845t.b> plansToCancel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<AbstractC9049g> tags;

    /* JADX INFO: renamed from: rv.m$a */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R$\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m29992d2 = {"Lrv/m$a;", "Ljava/lang/Runnable;", "Lmv/f;", "responseCallback", "<init>", "(Lrv/m;Lmv/f;)V", "Lrv/m;", "other", BuildConfig.FLAVOR, "g", "(Lrv/m$a;)V", "Ljava/util/concurrent/ExecutorService;", "executorService", "a", "(Ljava/util/concurrent/ExecutorService;)V", "Ljava/util/concurrent/RejectedExecutionException;", "e", "b", "(Ljava/util/concurrent/RejectedExecutionException;)V", "run", "()V", "Lmv/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "value", "Ljava/util/concurrent/atomic/AtomicInteger;", "()Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", BuildConfig.FLAVOR, "f", "()Ljava/lang/String;", "host", "d", "()Lrv/m;", "call", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC8396f responseCallback;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public volatile AtomicInteger callsPerHost;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C10838m f40125c;

        public a(@NotNull C10838m c10838m, InterfaceC8396f responseCallback) {
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.f40125c = c10838m;
            this.responseCallback = responseCallback;
            this.callsPerHost = new AtomicInteger(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m42641c(a aVar, RejectedExecutionException rejectedExecutionException, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rejectedExecutionException = null;
            }
            aVar.m42643b(rejectedExecutionException);
        }

        /* JADX INFO: renamed from: a */
        public final void m42642a(@NotNull ExecutorService executorService) {
            Intrinsics.checkNotNullParameter(executorService, "executorService");
            C9059q.m37023e(this.f40125c.getClient().getDispatcher());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    m42643b(e10);
                    this.f40125c.getClient().getDispatcher().m34547e(this);
                }
            } catch (Throwable th2) {
                this.f40125c.getClient().getDispatcher().m34547e(this);
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m42643b(@Nullable RejectedExecutionException e10) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
            interruptedIOException.initCause(e10);
            this.f40125c.m42617B(interruptedIOException);
            this.responseCallback.onFailure(this.f40125c, interruptedIOException);
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final C10838m getF40125c() {
            return this.f40125c;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final String m42646f() {
            return this.f40125c.m42636t().getUrl().getHost();
        }

        /* JADX INFO: renamed from: g */
        public final void m42647g(@NotNull a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.callsPerHost = other.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th2;
            IOException e10;
            C8393d0 client;
            String str = "OkHttp " + this.f40125c.m42618C();
            C10838m c10838m = this.f40125c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                c10838m.timeout.m22336s();
                try {
                    try {
                        z10 = true;
                        try {
                            this.responseCallback.onResponse(c10838m, c10838m.m42638v());
                            client = c10838m.getClient();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                C9733c.INSTANCE.m39027e().mo39007m("Callback failure for " + c10838m.m42623J(), 4, e10);
                            } else {
                                this.responseCallback.onFailure(c10838m, e10);
                            }
                            client = c10838m.getClient();
                        } catch (Throwable th3) {
                            th2 = th3;
                            c10838m.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th2);
                                iOException.initCause(th2);
                                this.responseCallback.onFailure(c10838m, iOException);
                            }
                            if (!(th2 instanceof InterruptedException)) {
                                throw th2;
                            }
                            Thread.currentThread().interrupt();
                            client = c10838m.getClient();
                        }
                    } catch (Throwable th4) {
                        c10838m.getClient().getDispatcher().m34547e(this);
                        throw th4;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th5) {
                    z10 = false;
                    th2 = th5;
                }
                client.getDispatcher().m34547e(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th6) {
                threadCurrentThread.setName(name);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: rv.m$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lrv/m$b;", "Ljava/lang/ref/WeakReference;", "Lrv/m;", "referent", BuildConfig.FLAVOR, "callStackTrace", "<init>", "(Lrv/m;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends WeakReference<C10838m> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final Object callStackTrace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull C10838m referent, @Nullable Object obj) {
            super(referent);
            Intrinsics.checkNotNullParameter(referent, "referent");
            this.callStackTrace = obj;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX INFO: renamed from: rv.m$c */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"rv/m$c", "Lew/c;", BuildConfig.FLAVOR, "z", "()V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends C4718c {
        public c() {
        }

        @Override // p115ew.C4718c
        /* JADX INFO: renamed from: z */
        public void mo22342z() {
            C10838m.this.cancel();
        }
    }

    public C10838m(@NotNull C8393d0 client, @NotNull C8397f0 originalRequest, boolean z10) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.client = client;
        this.originalRequest = originalRequest;
        this.forWebSocket = z10;
        this.connectionPool = client.getConnectionPool().getDelegate();
        this.eventListener = client.getEventListenerFactory().mo34553a(this);
        c cVar = new c();
        cVar.mo22530g(client.getCallTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = cVar;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
        this.plansToCancel = new CopyOnWriteArrayList<>();
        this.tags = new AtomicReference<>(originalRequest.getTags());
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ IOException m42616z(C10838m c10838m, C10833h c10833h, boolean z10, boolean z11, boolean z12, boolean z13, IOException iOException, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            z12 = false;
        }
        if ((i10 & 16) != 0) {
            z13 = false;
        }
        return c10838m.m42640y(c10833h, z10, z11, z12, z13, iOException);
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public final IOException m42617B(@Nullable IOException e10) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.expectMoreExchanges) {
                    this.expectMoreExchanges = false;
                    if (!this.requestBodyOpen && !this.responseBodyOpen && !this.socketSinkOpen && !this.socketSourceOpen) {
                        z10 = true;
                    }
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10 ? m42626e(e10) : e10;
    }

    @NotNull
    /* JADX INFO: renamed from: C */
    public final String m42618C() {
        return this.originalRequest.getUrl().m34607r();
    }

    @Nullable
    /* JADX INFO: renamed from: D */
    public final Socket m42619D() {
        C10839n c10839n = this.connection;
        Intrinsics.checkNotNull(c10839n);
        if (C9059q.f34475b && !Thread.holdsLock(c10839n)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c10839n);
        }
        List<Reference<C10838m>> listM42656i = c10839n.m42656i();
        Iterator<Reference<C10838m>> it = listM42656i.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics.m30301c(it.next().get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listM42656i.remove(i10);
        this.connection = null;
        if (listM42656i.isEmpty()) {
            c10839n.m42670w(System.nanoTime());
            if (this.connectionPool.m42676c(c10839n)) {
                return c10839n.getJavaNetSocket();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m42620F() {
        C10833h c10833h = this.exchange;
        if (c10833h == null || !c10833h.m42586m()) {
            return false;
        }
        InterfaceC10834i interfaceC10834i = this.exchangeFinder;
        Intrinsics.checkNotNull(interfaceC10834i);
        InterfaceC10845t interfaceC10845tMo42603b = interfaceC10834i.getRoutePlanner();
        C10833h c10833h2 = this.exchange;
        return interfaceC10845tMo42603b.mo42687e(c10833h2 != null ? c10833h2.m42583j() : null);
    }

    /* JADX INFO: renamed from: G */
    public final void m42621G() {
        if (this.timeoutEarlyExit) {
            throw new IllegalStateException("Check failed.");
        }
        this.timeoutEarlyExit = true;
        this.timeout.m22337t();
    }

    /* JADX INFO: renamed from: H */
    public final IOException m42622H(IOException cause) {
        if (this.timeoutEarlyExit || !this.timeout.m22337t()) {
            return cause;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: J */
    public final String m42623J() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getCanceled() ? "canceled " : BuildConfig.FLAVOR);
        sb2.append(this.forWebSocket ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(m42618C());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: M */
    public final void m42624M() {
        m42621G();
        synchronized (this) {
            if (this.exchange == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.socketSinkOpen || this.socketSourceOpen) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            if (!this.responseBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            this.responseBodyOpen = false;
            this.socketSinkOpen = true;
            this.socketSourceOpen = true;
            Unit unit = Unit.f28062a;
        }
    }

    @Override // mv.InterfaceC8394e
    /* JADX INFO: renamed from: b0 */
    public void mo34363b0(@NotNull InterfaceC8396f responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        m42627f();
        this.client.getDispatcher().m34543a(new a(this, responseCallback));
    }

    /* JADX INFO: renamed from: c */
    public final void m42625c(@NotNull C10839n connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!C9059q.f34475b || Thread.holdsLock(connection)) {
            if (this.connection != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.connection = connection;
            connection.m42656i().add(new b(this, this.callStackTrace));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    @Override // mv.InterfaceC8394e
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        C10833h c10833h = this.exchange;
        if (c10833h != null) {
            c10833h.m42577d();
        }
        Iterator<InterfaceC10845t.b> it = this.plansToCancel.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.eventListener.canceled(this);
    }

    /* JADX INFO: renamed from: e */
    public final IOException m42626e(IOException e10) {
        Socket socketM42619D;
        boolean z10 = C9059q.f34475b;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        C10839n c10839n = this.connection;
        if (c10839n != null) {
            if (z10 && Thread.holdsLock(c10839n)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c10839n);
            }
            synchronized (c10839n) {
                socketM42619D = m42619D();
            }
            if (this.connection == null) {
                if (socketM42619D != null) {
                    C9059q.m37026h(socketM42619D);
                }
                this.eventListener.connectionReleased(this, c10839n);
                c10839n.getConnectionListener().m42571g(c10839n, this);
                if (socketM42619D != null) {
                    c10839n.getConnectionListener().m42570f(c10839n);
                }
            } else if (socketM42619D != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionM42622H = m42622H(e10);
        if (e10 == null) {
            this.eventListener.callEnd(this);
            return iOExceptionM42622H;
        }
        AbstractC8416s abstractC8416s = this.eventListener;
        Intrinsics.checkNotNull(iOExceptionM42622H);
        abstractC8416s.callFailed(this, iOExceptionM42622H);
        return iOExceptionM42622H;
    }

    /* JADX INFO: renamed from: f */
    public final void m42627f() {
        this.callStackTrace = C9733c.INSTANCE.m39027e().mo39005k("response.body().close()");
        this.eventListener.callStart(this);
    }

    @Override // mv.InterfaceC8394e
    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public C8397f0 getOriginalRequest() {
        return this.originalRequest;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public InterfaceC8394e clone() {
        return new C10838m(this.client, this.originalRequest, this.forWebSocket);
    }

    @Override // mv.InterfaceC8394e
    @NotNull
    /* JADX INFO: renamed from: j */
    public C8401h0 mo34365j() {
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.timeout.m22336s();
        m42627f();
        try {
            this.client.getDispatcher().m34544b(this);
            return m42638v();
        } finally {
            this.client.getDispatcher().m34548f(this);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m42629k(@NotNull C8397f0 request, boolean newRoutePlanner, @NotNull C11126g chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (this.interceptorScopedExchange != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.responseBodyOpen) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.requestBodyOpen || this.socketSourceOpen || this.socketSinkOpen) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f28062a;
        }
        if (newRoutePlanner) {
            C10841p c10841p = new C10841p(this.client.getTaskRunner(), this.connectionPool, this.client.getReadTimeoutMillis(), this.client.getWriteTimeoutMillis(), chain.getConnectTimeoutMillis(), chain.getReadTimeoutMillis(), this.client.getPingIntervalMillis(), this.client.getRetryOnConnectionFailure(), this.client.getFastFallback(), this.client.m34290e(request.getUrl()), this.client.getRouteDatabase(), this, request);
            this.exchangeFinder = this.client.getFastFallback() ? new C10836k(c10841p, this.client.getTaskRunner()) : new C10847v(c10841p);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m42630l(boolean closeExchange) {
        C10833h c10833h;
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.f28062a;
        }
        if (closeExchange && (c10833h = this.exchange) != null) {
            c10833h.m42579f();
        }
        this.interceptorScopedExchange = null;
    }

    @Override // mv.InterfaceC8394e
    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getCanceled() {
        return this.canceled;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final C8393d0 getClient() {
        return this.client;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final C10839n getConnection() {
        return this.connection;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final AbstractC8416s getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final C10833h getInterceptorScopedExchange() {
        return this.interceptorScopedExchange;
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public final C8397f0 m42636t() {
        return this.originalRequest;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList<InterfaceC10845t.b> m42637u() {
        return this.plansToCancel;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    @NotNull
    /* JADX INFO: renamed from: v */
    public final C8401h0 m42638v() {
        ArrayList arrayList = new ArrayList();
        C7229u.m30254z(arrayList, this.client.m34309x());
        arrayList.add(new C11129j(this.client));
        arrayList.add(new C11120a(this.client.getCookieJar()));
        arrayList.add(new C10132a(this.client.getCache()));
        arrayList.add(C10828c.f40037a);
        if (!this.forWebSocket) {
            C7229u.m30254z(arrayList, this.client.m34311z());
        }
        arrayList.add(C11121b.f41180a);
        boolean z10 = false;
        try {
            try {
                C8401h0 c8401h0Mo34176a = new C11126g(this, arrayList, 0, null, this.originalRequest, this.client.getConnectTimeoutMillis(), this.client.getReadTimeoutMillis(), this.client.getWriteTimeoutMillis()).mo34176a(this.originalRequest);
                if (getCanceled()) {
                    C9056n.m36998f(c8401h0Mo34176a);
                    throw new IOException("Canceled");
                }
                m42617B(null);
                return c8401h0Mo34176a;
            } catch (IOException e10) {
                z10 = true;
                IOException iOExceptionM42617B = m42617B(e10);
                Intrinsics.m30302d(iOExceptionM42617B, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionM42617B;
            }
        } catch (Throwable th2) {
            if (!z10) {
                m42617B(null);
            }
            throw th2;
        }
        if (!z10) {
            m42617B(null);
        }
        throw th2;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C10833h m42639x(@NotNull C11126g chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            if (this.responseBodyOpen || this.requestBodyOpen || this.socketSourceOpen || this.socketSinkOpen) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f28062a;
        }
        InterfaceC10834i interfaceC10834i = this.exchangeFinder;
        Intrinsics.checkNotNull(interfaceC10834i);
        C10833h c10833h = new C10833h(this, this.eventListener, interfaceC10834i, interfaceC10834i.mo42602a().m42666s(this.client, chain));
        this.interceptorScopedExchange = c10833h;
        this.exchange = c10833h;
        synchronized (this) {
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
        }
        if (this.canceled) {
            throw new IOException("Canceled");
        }
        return c10833h;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x002f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0033 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0037 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x003b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0050  */
    @Nullable
    /* JADX INFO: renamed from: y */
    public final IOException m42640y(@NotNull C10833h exchange, boolean requestDone, boolean responseDone, boolean socketSourceDone, boolean socketSinkDone, @Nullable IOException e10) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (Intrinsics.m30301c(exchange, this.exchange)) {
            synchronized (this) {
                z10 = false;
                if (requestDone) {
                    try {
                        if (this.requestBodyOpen) {
                            if (requestDone) {
                                this.requestBodyOpen = false;
                            }
                            if (responseDone) {
                                this.responseBodyOpen = false;
                            }
                            if (socketSinkDone) {
                                this.socketSinkOpen = false;
                            }
                            if (socketSourceDone) {
                                this.socketSourceOpen = false;
                            }
                            if (this.requestBodyOpen) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                z10 = true;
                            }
                            boolean z13 = z12;
                            z11 = z10;
                            z10 = z13;
                        } else if ((!responseDone && this.responseBodyOpen) || ((socketSinkDone && this.socketSinkOpen) || (socketSourceDone && this.socketSourceOpen))) {
                            if (requestDone) {
                                this.requestBodyOpen = false;
                            }
                            if (responseDone) {
                                this.responseBodyOpen = false;
                            }
                            if (socketSinkDone) {
                                this.socketSinkOpen = false;
                            }
                            if (socketSourceDone) {
                                this.socketSourceOpen = false;
                            }
                            if (this.requestBodyOpen || this.responseBodyOpen || this.socketSinkOpen || this.socketSourceOpen) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (z12 && !this.expectMoreExchanges) {
                                z10 = true;
                            }
                            boolean z14 = z12;
                            z11 = z10;
                            z10 = z14;
                        }
                        Unit unit = Unit.f28062a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    z11 = !responseDone ? false : false;
                    Unit unit2 = Unit.f28062a;
                }
            }
            if (z10) {
                this.exchange = null;
                C10839n c10839n = this.connection;
                if (c10839n != null) {
                    c10839n.m42662o();
                }
            }
            if (z11) {
                return m42626e(e10);
            }
        }
        return e10;
    }
}

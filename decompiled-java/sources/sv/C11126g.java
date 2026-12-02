package sv;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8387a0;
import mv.InterfaceC8394e;
import mv.InterfaceC8406k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p431rv.C10833h;
import p431rv.C10838m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sv.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0003\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0003\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010)\u001a\u0004\b*\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b+\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b-\u0010\u0018R\u0016\u0010.\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$¨\u0006/"}, m29992d2 = {"Lsv/g;", "Lmv/a0$a;", "Lrv/m;", "call", BuildConfig.FLAVOR, "Lmv/a0;", "interceptors", BuildConfig.FLAVOR, "index", "Lrv/h;", "exchange", "Lmv/f0;", "request", "connectTimeoutMillis", "readTimeoutMillis", "writeTimeoutMillis", "<init>", "(Lrv/m;Ljava/util/List;ILrv/h;Lmv/f0;III)V", "c", "(ILrv/h;Lmv/f0;III)Lsv/g;", "Lmv/k;", "b", "()Lmv/k;", "l", "()I", "Lmv/e;", "()Lmv/e;", "h", "()Lmv/f0;", "Lmv/h0;", "a", "(Lmv/f0;)Lmv/h0;", "Lrv/m;", "e", "()Lrv/m;", "Ljava/util/List;", "I", "d", "Lrv/h;", "g", "()Lrv/h;", "Lmv/f0;", "j", "f", "i", "k", "calls", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11126g implements InterfaceC8387a0.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10838m call;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC8387a0> interceptors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final C10833h exchange;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C8397f0 request;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int connectTimeoutMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int readTimeoutMillis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int writeTimeoutMillis;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int calls;

    /* JADX WARN: Multi-variable type inference failed */
    public C11126g(@NotNull C10838m call, @NotNull List<? extends InterfaceC8387a0> interceptors, int i10, @Nullable C10833h c10833h, @NotNull C8397f0 request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.call = call;
        this.interceptors = interceptors;
        this.index = i10;
        this.exchange = c10833h;
        this.request = request;
        this.connectTimeoutMillis = i11;
        this.readTimeoutMillis = i12;
        this.writeTimeoutMillis = i13;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C11126g m43793d(C11126g c11126g, int i10, C10833h c10833h, C8397f0 c8397f0, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = c11126g.index;
        }
        if ((i14 & 2) != 0) {
            c10833h = c11126g.exchange;
        }
        if ((i14 & 4) != 0) {
            c8397f0 = c11126g.request;
        }
        if ((i14 & 8) != 0) {
            i11 = c11126g.connectTimeoutMillis;
        }
        if ((i14 & 16) != 0) {
            i12 = c11126g.readTimeoutMillis;
        }
        if ((i14 & 32) != 0) {
            i13 = c11126g.writeTimeoutMillis;
        }
        int i15 = i12;
        int i16 = i13;
        return c11126g.m43794c(i10, c10833h, c8397f0, i11, i15, i16);
    }

    @Override // mv.InterfaceC8387a0.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public C8401h0 mo34176a(@NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.index >= this.interceptors.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.calls++;
        C10833h c10833h = this.exchange;
        if (c10833h != null) {
            if (!c10833h.getFinder().getRoutePlanner().mo42688f(request.getUrl())) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must retain the same host and port").toString());
            }
            if (this.calls != 1) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must call proceed() exactly once").toString());
            }
        }
        C11126g c11126gM43793d = m43793d(this, this.index + 1, null, request, 0, 0, 0, 58, null);
        InterfaceC8387a0 interfaceC8387a0 = this.interceptors.get(this.index);
        C8401h0 c8401h0Intercept = interfaceC8387a0.intercept(c11126gM43793d);
        if (c8401h0Intercept == null) {
            throw new NullPointerException("interceptor " + interfaceC8387a0 + " returned null");
        }
        if (this.exchange == null || this.index + 1 >= this.interceptors.size() || c11126gM43793d.calls == 1) {
            return c8401h0Intercept;
        }
        throw new IllegalStateException(("network interceptor " + interfaceC8387a0 + " must call proceed() exactly once").toString());
    }

    @Override // mv.InterfaceC8387a0.a
    @Nullable
    /* JADX INFO: renamed from: b */
    public InterfaceC8406k mo34177b() {
        C10833h c10833h = this.exchange;
        if (c10833h != null) {
            return c10833h.m42583j();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C11126g m43794c(int index, @Nullable C10833h exchange, @NotNull C8397f0 request, int connectTimeoutMillis, int readTimeoutMillis, int writeTimeoutMillis) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new C11126g(this.call, this.interceptors, index, exchange, request, connectTimeoutMillis, readTimeoutMillis, writeTimeoutMillis);
    }

    @Override // mv.InterfaceC8387a0.a
    @NotNull
    public InterfaceC8394e call() {
        return this.call;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C10838m getCall() {
        return this.call;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C10833h getExchange() {
        return this.exchange;
    }

    @Override // mv.InterfaceC8387a0.a
    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public C8397f0 getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C8397f0 m43799j() {
        return this.request;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    /* JADX INFO: renamed from: l */
    public int m43801l() {
        return this.readTimeoutMillis;
    }
}

package aw;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4728h;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aw.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u00020\u00128\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u000f\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010 ¨\u0006\""}, m29992d2 = {"Law/b;", "Law/d;", "<init>", "()V", "Lew/l0;", "e", "()Lew/l0;", BuildConfig.FLAVOR, "b", "f", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listRead", "Ljava/util/concurrent/CountDownLatch;", "c", "Ljava/util/concurrent/CountDownLatch;", "readCompleteLatch", "Lew/h;", "d", "Lew/h;", "a", "()Lew/h;", "h", "(Lew/h;)V", "bytes", "i", "exceptionBytes", "Ljava/io/IOException;", "Ljava/io/IOException;", "readFailure", BuildConfig.FLAVOR, "()Ljava/lang/Object;", "path", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC1065b implements InterfaceC1067d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean listRead = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C4728h bytes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C4728h exceptionBytes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public IOException readFailure;

    @Override // aw.InterfaceC1067d
    @NotNull
    /* JADX INFO: renamed from: a */
    public C4728h mo5974a() {
        C4728h c4728h = this.bytes;
        if (c4728h != null) {
            return c4728h;
        }
        Intrinsics.m30319u("bytes");
        return null;
    }

    @Override // aw.InterfaceC1067d
    /* JADX INFO: renamed from: b */
    public void mo5975b() {
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m5978g();
        }
        if (this.bytes != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Unable to load " + getPath() + " resource.");
        illegalStateException.initCause(this.readFailure);
        throw illegalStateException;
    }

    @Override // aw.InterfaceC1067d
    @NotNull
    /* JADX INFO: renamed from: c */
    public C4728h mo5976c() {
        C4728h c4728h = this.exceptionBytes;
        if (c4728h != null) {
            return c4728h;
        }
        Intrinsics.m30319u("exceptionBytes");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public abstract Object getPath();

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract InterfaceC4737l0 mo5972e();

    /* JADX INFO: renamed from: f */
    public final void m5977f() {
        try {
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(mo5972e());
            try {
                C4728h c4728hMo22376M1 = interfaceC4726gM22556c.mo22376M1(interfaceC4726gM22556c.readInt());
                C4728h c4728hMo22376M2 = interfaceC4726gM22556c.mo22376M1(interfaceC4726gM22556c.readInt());
                Unit unit = Unit.f28062a;
                C7713c.m31849a(interfaceC4726gM22556c, null);
                synchronized (this) {
                    Intrinsics.checkNotNull(c4728hMo22376M1);
                    m5979h(c4728hMo22376M1);
                    Intrinsics.checkNotNull(c4728hMo22376M2);
                    m5980i(c4728hMo22376M2);
                }
                this.readCompleteLatch.countDown();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(interfaceC4726gM22556c, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            this.readCompleteLatch.countDown();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5978g() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    m5977f();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    this.readFailure = e10;
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (!z10) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    /* JADX INFO: renamed from: h */
    public void m5979h(@NotNull C4728h c4728h) {
        Intrinsics.checkNotNullParameter(c4728h, "<set-?>");
        this.bytes = c4728h;
    }

    /* JADX INFO: renamed from: i */
    public void m5980i(@NotNull C4728h c4728h) {
        Intrinsics.checkNotNullParameter(c4728h, "<set-?>");
        this.exceptionBytes = c4728h;
    }
}

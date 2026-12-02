package p165h6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p583y5.AbstractC13134w;
import p613z5.C13714s;
import p613z5.C13727y;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lh6/z;", "Ljava/lang/Runnable;", "Lz5/s;", "processor", "Lz5/y;", "token", BuildConfig.FLAVOR, "stopInForeground", BuildConfig.FLAVOR, "reason", "<init>", "(Lz5/s;Lz5/y;ZI)V", BuildConfig.FLAVOR, "run", "()V", "a", "Lz5/s;", "b", "Lz5/y;", "c", "Z", "d", "I", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class RunnableC6137z implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C13714s processor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C13727y token;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean stopInForeground;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int reason;

    public RunnableC6137z(@NotNull C13714s processor, @NotNull C13727y token, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(token, "token");
        this.processor = processor;
        this.token = token;
        this.stopInForeground = z10;
        this.reason = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM52228r = this.stopInForeground ? this.processor.m52228r(this.token, this.reason) : this.processor.m52229s(this.token, this.reason);
        AbstractC13134w.m50183e().mo50186a(AbstractC13134w.m50185i("StopWorkRunnable"), "StopWorkRunnable for " + this.token.getId().getWorkSpecId() + "; Processor.stopWork = " + zM52228r);
    }
}

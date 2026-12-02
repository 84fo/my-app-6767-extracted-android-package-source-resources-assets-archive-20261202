package p142fw;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import p115ew.AbstractC4740n;
import p115ew.C4722e;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m29992d2 = {"Lfw/j;", "Lew/n;", "Lew/l0;", "delegate", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "truncate", "<init>", "(Lew/l0;JZ)V", "Lew/e;", "sink", "byteCount", "f3", "(Lew/e;J)J", "newSize", BuildConfig.FLAVOR, "b", "(Lew/e;J)V", "J", "c", "Z", "d", "bytesReceived", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5460j extends AbstractC4740n {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean truncate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long bytesReceived;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5460j(@NotNull InterfaceC4737l0 delegate, long j10, boolean z10) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.size = j10;
        this.truncate = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m24900b(C4722e c4722e, long j10) throws EOFException {
        C4722e c4722e2 = new C4722e();
        c4722e2.mo22398h3(c4722e);
        c4722e.mo22294R2(c4722e2, j10);
        c4722e2.m22384a();
    }

    @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = this.bytesReceived;
        long j11 = this.size;
        if (j10 > j11) {
            byteCount = 0;
        } else if (this.truncate) {
            long j12 = j11 - j10;
            if (j12 == 0) {
                return -1L;
            }
            byteCount = Math.min(byteCount, j12);
        }
        long jMo22351f3 = super.mo22351f3(sink, byteCount);
        if (jMo22351f3 != -1) {
            this.bytesReceived += jMo22351f3;
        }
        long j13 = this.bytesReceived;
        long j14 = this.size;
        if ((j13 >= j14 || jMo22351f3 != -1) && j13 <= j14) {
            return jMo22351f3;
        }
        if (jMo22351f3 > 0 && j13 > j14) {
            m24900b(sink, sink.getSize() - (this.bytesReceived - this.size));
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}

package p359p6;

import com.github.luben.zstd.BuildConfig;
import java.nio.ByteBuffer;
import org.jetbrains.annotations.NotNull;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: p6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Ljava/nio/ByteBuffer;", "Lew/l0;", "a", "(Ljava/nio/ByteBuffer;)Lew/l0;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9955e {

    /* JADX INFO: renamed from: p6.e$a */
    @Metadata(m29991d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"p6/e$a", "Lew/l0;", BuildConfig.FLAVOR, "close", "()V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "a", "Ljava/nio/ByteBuffer;", "buffer", BuildConfig.FLAVOR, "b", "I", "len", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ByteBuffer buffer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int len;

        public a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.buffer = byteBufferSlice;
            this.len = byteBufferSlice.capacity();
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(C4722e sink, long byteCount) {
            if (this.buffer.position() == this.len) {
                return -1L;
            }
            this.buffer.limit(C7285d.m30411f((int) (((long) this.buffer.position()) + byteCount), this.len));
            return sink.write(this.buffer);
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: t */
        public C4739m0 mo22352t() {
            return C4739m0.f19064e;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4737l0 m39771a(@NotNull ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }
}

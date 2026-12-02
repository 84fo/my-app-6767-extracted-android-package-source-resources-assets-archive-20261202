package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: ew.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0018\u0010&\u001a\u00060#j\u0002`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0018\u0010.\u001a\u00060*j\u0002`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m29992d2 = {"Lew/p;", "Lew/l0;", Payload.SOURCE, "<init>", "(Lew/l0;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", "b", "c", "buffer", "offset", "d", "(Lew/e;JJ)V", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "expected", "actual", "a", "(Ljava/lang/String;II)V", BuildConfig.FLAVOR, "B", "section", "Lew/f0;", "Lew/f0;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "Ljava/util/zip/Inflater;", "inflater", "Lew/q;", "Lew/q;", "inflaterSource", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4744p implements InterfaceC4737l0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public byte section;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final buffer source;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Inflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4746q inflaterSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CRC32 crc;

    public C4744p(@NotNull InterfaceC4737l0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        buffer bufferVar = new buffer(source);
        this.source = bufferVar;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new C4746q((InterfaceC4726g) bufferVar, inflater);
        this.crc = new CRC32();
    }

    /* JADX INFO: renamed from: a */
    public final void m22539a(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        throw new IOException(name + ": actual 0x" + StringsKt.m30523y0(C4716b.m22305j(actual), 8, '0') + " != expected 0x" + StringsKt.m30523y0(C4716b.m22305j(expected), 8, '0'));
    }

    /* JADX INFO: renamed from: b */
    public final void m22540b() throws IOException {
        this.source.mo22419w1(10L);
        byte bM22409o = this.source.bufferField.m22409o(3L);
        boolean z10 = ((bM22409o >> 1) & 1) == 1;
        if (z10) {
            m22542d(this.source.bufferField, 0L, 10L);
        }
        m22539a("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((bM22409o >> 2) & 1) == 1) {
            this.source.mo22419w1(2L);
            if (z10) {
                m22542d(this.source.bufferField, 0L, 2L);
            }
            long jMo22401j1 = this.source.bufferField.mo22401j1() & 65535;
            this.source.mo22419w1(jMo22401j1);
            if (z10) {
                m22542d(this.source.bufferField, 0L, jMo22401j1);
            }
            this.source.skip(jMo22401j1);
        }
        if (((bM22409o >> 3) & 1) == 1) {
            long jM22427a = this.source.m22427a((byte) 0);
            if (jM22427a == -1) {
                throw new EOFException();
            }
            if (z10) {
                m22542d(this.source.bufferField, 0L, jM22427a + 1);
            }
            this.source.skip(jM22427a + 1);
        }
        if (((bM22409o >> 4) & 1) == 1) {
            long jM22427a2 = this.source.m22427a((byte) 0);
            if (jM22427a2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                m22542d(this.source.bufferField, 0L, jM22427a2 + 1);
            }
            this.source.skip(jM22427a2 + 1);
        }
        if (z10) {
            m22539a("FHCRC", this.source.mo22401j1(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22541c() throws IOException {
        m22539a("CRC", this.source.mo22378P2(), (int) this.crc.getValue());
        m22539a("ISIZE", this.source.mo22378P2(), (int) this.inflater.getBytesWritten());
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.inflaterSource.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m22542d(C4722e buffer, long offset, long byteCount) {
        C4727g0 c4727g0 = buffer.head;
        Intrinsics.checkNotNull(c4727g0);
        while (true) {
            int i10 = c4727g0.limit;
            int i11 = c4727g0.pos;
            if (offset < i10 - i11) {
                break;
            }
            offset -= (long) (i10 - i11);
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
        }
        while (byteCount > 0) {
            int i12 = (int) (((long) c4727g0.pos) + offset);
            int iMin = (int) Math.min(c4727g0.limit - i12, byteCount);
            this.crc.update(c4727g0.data, i12, iMin);
            byteCount -= (long) iMin;
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            offset = 0;
        }
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
        C4744p c4744p;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            m22540b();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long jMo22351f3 = this.inflaterSource.mo22351f3(sink, byteCount);
            if (jMo22351f3 != -1) {
                m22542d(sink, size, jMo22351f3);
                return jMo22351f3;
            }
            c4744p = this;
            c4744p.section = (byte) 2;
        } else {
            c4744p = this;
        }
        if (c4744p.section == 2) {
            m22541c();
            c4744p.section = (byte) 3;
            if (!c4744p.source.mo22391c2()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 getTimeout() {
        return this.source.getTimeout();
    }
}

package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import p142fw.C5451a;
import p142fw.C5456f;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.CharsKt;

/* JADX INFO: renamed from: ew.f0, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020 2\u0006\u0010\t\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020,2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020,H\u0016¢\u0006\u0004\b5\u0010.J\u0017\u00107\u001a\u00020,2\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00100J\u000f\u00108\u001a\u00020 H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020:H\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020 H\u0016¢\u0006\u0004\b>\u00109J\u000f\u0010?\u001a\u00020 H\u0016¢\u0006\u0004\b?\u00109J\u000f\u0010@\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010AJ\u0017\u0010D\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010\u0013J\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0016H\u0016¢\u0006\u0004\bF\u0010GJ'\u0010E\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bE\u0010JJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0019H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0019H\u0016¢\u0006\u0004\bS\u0010MJ\u001f\u0010T\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010OJ\u001f\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0019H\u0016¢\u0006\u0004\bV\u0010WJ/\u0010Y\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010X\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0001H\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u000eH\u0016¢\u0006\u0004\b`\u0010\u0010J\u000f\u0010a\u001a\u00020\u0011H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020,H\u0016¢\u0006\u0004\bf\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010gR\u0014\u0010i\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010hR\u0016\u0010k\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bN\u0010jR\u001b\u0010n\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bm\u0010b\u001a\u0004\bl\u0010\b¨\u0006o"}, m29992d2 = {"Lew/f0;", "Lew/g;", "Lew/l0;", Payload.SOURCE, "<init>", "(Lew/l0;)V", "Lew/e;", "S", "()Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "c2", "()Z", BuildConfig.FLAVOR, "w1", "(J)V", "request", "(J)Z", BuildConfig.FLAVOR, "readByte", "()B", "Lew/h;", "J2", "()Lew/h;", "M1", "(J)Lew/h;", "Lew/z;", "options", BuildConfig.FLAVOR, "J1", "(Lew/z;)I", BuildConfig.FLAVOR, "a2", "()[B", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "Lew/j0;", "a0", "(Lew/j0;)J", BuildConfig.FLAVOR, "V2", "()Ljava/lang/String;", "G1", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "C2", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "b1", "limit", "p0", "E2", "()I", BuildConfig.FLAVOR, "readShort", "()S", "j1", "readInt", "P2", "m1", "()J", "l2", "t3", "skip", "b", "a", "(B)J", "fromIndex", "toIndex", "(BJJ)J", "bytes", "i1", "(Lew/h;)J", "c", "(Lew/h;J)J", "K1", "(Lew/h;JJ)J", "targetBytes", "B2", "d", "offset", "V1", "(JLew/h;)Z", "bytesOffset", "e", "(JLew/h;II)Z", "peek", "()Lew/g;", "Ljava/io/InputStream;", "x3", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "Lew/m0;", "t", "()Lew/m0;", "toString", "Lew/l0;", "Lew/e;", "bufferField", "Z", "closed", "l", "getBuffer$annotations", "buffer", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class buffer implements InterfaceC4726g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4737l0 source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4722e bufferField;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    public buffer(@NotNull InterfaceC4737l0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.bufferField = new C4722e();
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: B2 */
    public long mo22361B2(@NotNull C4728h targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m22430d(targetBytes, 0L);
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: C2 */
    public String mo22362C2(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.bufferField.mo22398h3(this.source);
        return this.bufferField.mo22362C2(charset);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: E2 */
    public int mo22365E2() throws EOFException {
        mo22419w1(1L);
        byte bM22409o = this.bufferField.m22409o(0L);
        if ((bM22409o & 224) == 192) {
            mo22419w1(2L);
        } else if ((bM22409o & 240) == 224) {
            mo22419w1(3L);
        } else if ((bM22409o & 248) == 240) {
            mo22419w1(4L);
        }
        return this.bufferField.mo22365E2();
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: G1 */
    public String mo22367G1(long byteCount) throws EOFException {
        mo22419w1(byteCount);
        return this.bufferField.mo22367G1(byteCount);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: J1 */
    public int mo22370J1(@NotNull C4755z options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM24858h = C5451a.m24858h(this.bufferField, options, true);
            if (iM24858h != -2) {
                if (iM24858h == -1) {
                    return -1;
                }
                this.bufferField.skip(options.getByteStrings()[iM24858h].m22450I());
                return iM24858h;
            }
        } while (this.source.mo22351f3(this.bufferField, 8192L) != -1);
        return -1;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: J2 */
    public C4728h mo22371J2() {
        this.bufferField.mo22398h3(this.source);
        return this.bufferField.mo22371J2();
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: K1 */
    public long mo22373K1(@NotNull C4728h bytes, long fromIndex, long toIndex) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return C5456f.m24889b(this, bytes, 0, 0, fromIndex, toIndex, 6, null);
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: M1 */
    public C4728h mo22376M1(long byteCount) throws EOFException {
        mo22419w1(byteCount);
        return this.bufferField.mo22376M1(byteCount);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: P2 */
    public int mo22378P2() throws EOFException {
        mo22419w1(4L);
        return this.bufferField.mo22378P2();
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: S, reason: from getter */
    public C4722e getBufferField() {
        return this.bufferField;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: V1 */
    public boolean mo22380V1(long offset, @NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m22431e(offset, bytes, 0, bytes.m22450I());
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: V2 */
    public String mo22381V2() {
        this.bufferField.mo22398h3(this.source);
        return this.bufferField.mo22381V2();
    }

    /* JADX INFO: renamed from: a */
    public long m22427a(byte b) {
        return m22428b(b, 0L, Long.MAX_VALUE);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: a0 */
    public long mo22385a0(@NotNull InterfaceC4733j0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.source.mo22351f3(this.bufferField, 8192L) != -1) {
            long jM22389c = this.bufferField.m22389c();
            if (jM22389c > 0) {
                j10 += jM22389c;
                sink.mo22294R2(this.bufferField, jM22389c);
            }
        }
        if (this.bufferField.getSize() <= 0) {
            return j10;
        }
        long size = j10 + this.bufferField.getSize();
        C4722e c4722e = this.bufferField;
        sink.mo22294R2(c4722e, c4722e.getSize());
        return size;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: a2 */
    public byte[] mo22386a2() {
        this.bufferField.mo22398h3(this.source);
        return this.bufferField.mo22386a2();
    }

    /* JADX INFO: renamed from: b */
    public long m22428b(byte b, long fromIndex, long toIndex) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        long jMax = fromIndex;
        while (jMax < toIndex) {
            byte b10 = b;
            long j10 = toIndex;
            long jM22410p = this.bufferField.m22410p(b10, jMax, j10);
            if (jM22410p != -1) {
                return jM22410p;
            }
            long size = this.bufferField.getSize();
            if (size >= j10 || this.source.mo22351f3(this.bufferField, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b = b10;
            toIndex = j10;
        }
        return -1L;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: b1 */
    public String mo22388b1() {
        return mo22411p0(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public long m22429c(@NotNull C4728h bytes, long fromIndex) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return mo22373K1(bytes, fromIndex, Long.MAX_VALUE);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: c2 */
    public boolean mo22391c2() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.mo22391c2() && this.source.mo22351f3(this.bufferField, 8192L) == -1;
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.m22384a();
    }

    /* JADX INFO: renamed from: d */
    public long m22430d(@NotNull C4728h targetBytes, long fromIndex) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM22414s = this.bufferField.m22414s(targetBytes, fromIndex);
            if (jM22414s != -1) {
                return jM22414s;
            }
            long size = this.bufferField.getSize();
            if (this.source.mo22351f3(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m22431e(long offset, @NotNull C4728h bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return byteCount >= 0 && offset >= 0 && bytesOffset >= 0 && bytesOffset + byteCount <= bytes.m22450I() && (byteCount == 0 || C5456f.m24888a(this, bytes, bytesOffset, byteCount, offset, offset + 1) != -1);
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.bufferField.getSize() == 0) {
            if (byteCount == 0) {
                return 0L;
            }
            if (this.source.mo22351f3(this.bufferField, 8192L) == -1) {
                return -1L;
            }
        }
        return this.bufferField.mo22351f3(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: i1 */
    public long mo22400i1(@NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m22429c(bytes, 0L);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: j1 */
    public short mo22401j1() throws EOFException {
        mo22419w1(2L);
        return this.bufferField.mo22401j1();
    }

    @Override // p115ew.InterfaceC4726g, p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: l */
    public C4722e getBufferField() {
        return this.bufferField;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: l2 */
    public long mo22406l2() throws EOFException {
        mo22419w1(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!request(j11)) {
                break;
            }
            byte bM22409o = this.bufferField.m22409o(j10);
            if ((bM22409o < 48 || bM22409o > 57) && !(j10 == 0 && bM22409o == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bM22409o, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.bufferField.mo22406l2();
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: m1 */
    public long mo22407m1() throws EOFException {
        mo22419w1(8L);
        return this.bufferField.mo22407m1();
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: p0 */
    public String mo22411p0(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j10 = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jM22428b = m22428b((byte) 10, 0L, j10);
        if (jM22428b != -1) {
            return C5451a.m24857g(this.bufferField, jM22428b);
        }
        if (j10 < Long.MAX_VALUE && request(j10) && this.bufferField.m22409o(j10 - 1) == 13 && request(j10 + 1) && this.bufferField.m22409o(j10) == 10) {
            return C5451a.m24857g(this.bufferField, j10);
        }
        C4722e c4722e = new C4722e();
        C4722e c4722e2 = this.bufferField;
        c4722e2.m22395f(c4722e, 0L, Math.min(32, c4722e2.getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.getSize(), limit) + " content=" + c4722e.mo22371J2().mo22467r() + (char) 8230);
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    public InterfaceC4726g peek() {
        return C4751v.m22556c(new C4719c0(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.mo22351f3(this.bufferField, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }

    @Override // p115ew.InterfaceC4726g
    public byte readByte() throws EOFException {
        mo22419w1(1L);
        return this.bufferField.readByte();
    }

    @Override // p115ew.InterfaceC4726g
    public int readInt() throws EOFException {
        mo22419w1(4L);
        return this.bufferField.readInt();
    }

    @Override // p115ew.InterfaceC4726g
    public short readShort() throws EOFException {
        mo22419w1(2L);
        return this.bufferField.readShort();
    }

    @Override // p115ew.InterfaceC4726g
    public boolean request(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.mo22351f3(this.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p115ew.InterfaceC4726g
    public void skip(long byteCount) throws EOFException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.mo22351f3(this.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 getTimeout() {
        return this.source.getTimeout();
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: t3 */
    public long mo22416t3() throws EOFException {
        mo22419w1(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request(i11)) {
                break;
            }
            byte bM22409o = this.bufferField.m22409o(i10);
            if ((bM22409o < 48 || bM22409o > 57) && ((bM22409o < 97 || bM22409o > 102) && (bM22409o < 65 || bM22409o > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bM22409o, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.bufferField.mo22416t3();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.source + ')';
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: w1 */
    public void mo22419w1(long byteCount) throws EOFException {
        if (!request(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: x3 */
    public InputStream mo22421x3() {
        return new a();
    }

    /* JADX INFO: renamed from: ew.f0$a */
    @Metadata(m29991d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"ew/f0$a", "Ljava/io/InputStream;", BuildConfig.FLAVOR, "read", "()I", BuildConfig.FLAVOR, "data", "offset", "byteCount", "([BII)I", "available", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/io/OutputStream;", "out", BuildConfig.FLAVOR, "transferTo", "(Ljava/io/OutputStream;)J", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.mo22351f3(bufferVar2.bufferField, 8192L) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream out) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            if (buffer.this.closed) {
                throw new IOException("closed");
            }
            long size = 0;
            while (true) {
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.mo22351f3(bufferVar.bufferField, 8192L) == -1) {
                        return size;
                    }
                }
                size += buffer.this.bufferField.getSize();
                C4722e.m22358G0(buffer.this.bufferField, out, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!buffer.this.closed) {
                C4716b.m22297b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.mo22351f3(bufferVar.bufferField, 8192L) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.read(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }
}

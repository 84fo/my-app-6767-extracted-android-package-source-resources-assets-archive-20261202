package p490uv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4739m0;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p317nv.C9056n;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7282a;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: uv.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0003\u000e\u000b'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J/\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J/\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u0017J/\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010\u0017J/\u0010#\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010\u0017J/\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010\u0017J/\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010\u0017J/\u0010&\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.¨\u00060"}, m29992d2 = {"Luv/u;", "Ljava/io/Closeable;", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "client", "<init>", "(Lew/g;Z)V", "Luv/u$c;", "handler", BuildConfig.FLAVOR, "c", "(Luv/u$c;)V", "requireSettings", "b", "(ZLuv/u$c;)Z", "close", "()V", BuildConfig.FLAVOR, "length", "flags", "streamId", "g", "(Luv/u$c;III)V", "padding", BuildConfig.FLAVOR, "Luv/d;", "f", "(IIII)Ljava/util/List;", "d", "m", "k", "(Luv/u$c;I)V", "o", "p", "n", "h", "e", "r", "a", "Lew/g;", "Z", "Luv/u$b;", "Luv/u$b;", "continuation", "Luv/e$a;", "Luv/e$a;", "hpackReader", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11940u implements Closeable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final Logger f43794f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4726g source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final b continuation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11924e.a hpackReader;

    /* JADX INFO: renamed from: uv.u$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Luv/u$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "length", "flags", "padding", "b", "(III)I", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Logger m46263a() {
            return C11940u.f43794f;
        }

        /* JADX INFO: renamed from: b */
        public final int m46264b(int length, int flags, int padding) throws IOException {
            if ((flags & 8) != 0) {
                length--;
            }
            if (padding <= length) {
                return length - padding;
            }
            throw new IOException("PROTOCOL_ERROR padding " + padding + " > remaining length " + length);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: uv.u$b */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\"\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\"\u0010#\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\"\u0010&\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b$\u0010\u001a¨\u0006'"}, m29992d2 = {"Luv/u$b;", "Lew/l0;", "Lew/g;", Payload.SOURCE, "<init>", "(Lew/g;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", "b", "a", "Lew/g;", BuildConfig.FLAVOR, "I", "getLength", "()I", "e", "(I)V", "length", "c", "getFlags", "flags", "d", "getStreamId", "g", "streamId", "left", "f", "getPadding", "padding", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4726g source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int length;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int flags;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int streamId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int left;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int padding;

        public b(@NotNull InterfaceC4726g source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: b */
        public final void m46266b() throws IOException {
            int i10 = this.streamId;
            int iM36985A = C9056n.m36985A(this.source);
            this.left = iM36985A;
            this.length = iM36985A;
            int iM36994b = C9056n.m36994b(this.source.readByte(), 255);
            this.flags = C9056n.m36994b(this.source.readByte(), 255);
            Companion companion = C11940u.INSTANCE;
            if (companion.m46263a().isLoggable(Level.FINE)) {
                companion.m46263a().fine(C11925f.f43703a.m46141c(true, this.streamId, this.length, iM36994b, this.flags));
            }
            int i11 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i11;
            if (iM36994b == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iM36994b + " != TYPE_CONTINUATION");
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m46267c(int i10) {
            this.flags = i10;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* JADX INFO: renamed from: d */
        public final void m46268d(int i10) {
            this.left = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m46269e(int i10) {
            this.length = i10;
        }

        /* JADX INFO: renamed from: f */
        public final void m46270f(int i10) {
            this.padding = i10;
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            while (true) {
                int i10 = this.left;
                if (i10 != 0) {
                    long jMo22351f3 = this.source.mo22351f3(sink, Math.min(byteCount, i10));
                    if (jMo22351f3 == -1) {
                        return -1L;
                    }
                    this.left -= (int) jMo22351f3;
                    return jMo22351f3;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                m46266b();
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m46271g(int i10) {
            this.streamId = i10;
        }

        @Override // p115ew.InterfaceC4737l0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return this.source.getTimeout();
        }
    }

    /* JADX INFO: renamed from: uv.u$c */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b2\u00103¨\u00064À\u0006\u0003"}, m29992d2 = {"Luv/u$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "inFinished", BuildConfig.FLAVOR, "streamId", "Lew/g;", Payload.SOURCE, "length", BuildConfig.FLAVOR, "k", "(ZILew/g;I)V", "associatedStreamId", BuildConfig.FLAVOR, "Luv/d;", "headerBlock", "a", "(ZIILjava/util/List;)V", "Luv/b;", "errorCode", "d", "(ILuv/b;)V", "clearPrevious", "Luv/z;", "settings", "i", "(ZLuv/z;)V", "h", "()V", "ack", "payload1", "payload2", "l", "(ZII)V", "lastGoodStreamId", "Lew/h;", "debugData", "j", "(ILuv/b;Lew/h;)V", BuildConfig.FLAVOR, "windowSizeIncrement", "b", "(IJ)V", "streamDependency", "weight", "exclusive", "m", "(IIIZ)V", "promisedStreamId", "requestHeaders", "f", "(IILjava/util/List;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo46233a(boolean inFinished, int streamId, int associatedStreamId, @NotNull List<C11923d> headerBlock);

        /* JADX INFO: renamed from: b */
        void mo46234b(int streamId, long windowSizeIncrement);

        /* JADX INFO: renamed from: d */
        void mo46235d(int streamId, @NotNull EnumC11921b errorCode);

        /* JADX INFO: renamed from: f */
        void mo46236f(int streamId, int promisedStreamId, @NotNull List<C11923d> requestHeaders);

        /* JADX INFO: renamed from: h */
        void mo46237h();

        /* JADX INFO: renamed from: i */
        void mo46238i(boolean clearPrevious, @NotNull C11945z settings);

        /* JADX INFO: renamed from: j */
        void mo46239j(int lastGoodStreamId, @NotNull EnumC11921b errorCode, @NotNull C4728h debugData);

        /* JADX INFO: renamed from: k */
        void mo46240k(boolean inFinished, int streamId, @NotNull InterfaceC4726g source, int length);

        /* JADX INFO: renamed from: l */
        void mo46241l(boolean ack, int payload1, int payload2);

        /* JADX INFO: renamed from: m */
        void mo46242m(int streamId, int streamDependency, int weight, boolean exclusive);
    }

    static {
        Logger logger = Logger.getLogger(C11925f.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        f43794f = logger;
    }

    public C11940u(@NotNull InterfaceC4726g source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.client = z10;
        b bVar = new b(source);
        this.continuation = bVar;
        this.hpackReader = new C11924e.a(bVar, Barcode.FORMAT_AZTEC, 0, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m46250b(boolean requireSettings, @NotNull c handler) throws Exception {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.source.mo22419w1(9L);
            int iM36985A = C9056n.m36985A(this.source);
            if (iM36985A > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iM36985A);
            }
            int iM36994b = C9056n.m36994b(this.source.readByte(), 255);
            int iM36994b2 = C9056n.m36994b(this.source.readByte(), 255);
            int i10 = this.source.readInt() & Integer.MAX_VALUE;
            if (iM36994b != 8) {
                Logger logger = f43794f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C11925f.f43703a.m46141c(true, i10, iM36985A, iM36994b, iM36994b2));
                }
            }
            if (requireSettings && iM36994b != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C11925f.f43703a.m46140b(iM36994b));
            }
            switch (iM36994b) {
                case 0:
                    m46252d(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 1:
                    m46255g(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 2:
                    m46258m(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 3:
                    m46260o(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 4:
                    m46261p(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 5:
                    m46259n(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 6:
                    m46256h(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 7:
                    m46253e(handler, iM36985A, iM36994b2, i10);
                    return true;
                case 8:
                    m46262r(handler, iM36985A, iM36994b2, i10);
                    return true;
                default:
                    this.source.skip(iM36985A);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m46251c(@NotNull c handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.client) {
            if (!m46250b(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC4726g interfaceC4726g = this.source;
        C4728h c4728h = C11925f.CONNECTION_PREFACE;
        C4728h c4728hMo22376M1 = interfaceC4726g.mo22376M1(c4728h.m22450I());
        Logger logger = f43794f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C9059q.m37028j("<< CONNECTION " + c4728hMo22376M1.mo22467r(), new Object[0]));
        }
        if (Intrinsics.m30301c(c4728h, c4728hMo22376M1)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + c4728hMo22376M1.m22456P());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m46252d(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (flags & 1) != 0;
        if ((flags & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iM36994b = (flags & 8) != 0 ? C9056n.m36994b(this.source.readByte(), 255) : 0;
        handler.mo46240k(z10, streamId, this.source, INSTANCE.m46264b(length, flags, iM36994b));
        this.source.skip(iM36994b);
    }

    /* JADX INFO: renamed from: e */
    public final void m46253e(c handler, int length, int flags, int streamId) throws IOException {
        if (length < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i10 = this.source.readInt();
        int i11 = this.source.readInt();
        int i12 = length - 8;
        EnumC11921b enumC11921bM46105a = EnumC11921b.INSTANCE.m46105a(i11);
        if (enumC11921bM46105a == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i11);
        }
        C4728h c4728hMo22376M1 = C4728h.f19031e;
        if (i12 > 0) {
            c4728hMo22376M1 = this.source.mo22376M1(i12);
        }
        handler.mo46239j(i10, enumC11921bM46105a, c4728hMo22376M1);
    }

    /* JADX INFO: renamed from: f */
    public final List<C11923d> m46254f(int length, int padding, int flags, int streamId) throws IOException {
        this.continuation.m46268d(length);
        b bVar = this.continuation;
        bVar.m46269e(bVar.getLeft());
        this.continuation.m46270f(padding);
        this.continuation.m46267c(flags);
        this.continuation.m46271g(streamId);
        this.hpackReader.m46124k();
        return this.hpackReader.m46118e();
    }

    /* JADX INFO: renamed from: g */
    public final void m46255g(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (flags & 1) != 0;
        int iM36994b = (flags & 8) != 0 ? C9056n.m36994b(this.source.readByte(), 255) : 0;
        if ((flags & 32) != 0) {
            m46257k(handler, streamId);
            length -= 5;
        }
        handler.mo46233a(z10, streamId, -1, m46254f(INSTANCE.m46264b(length, flags, iM36994b), iM36994b, flags, streamId));
    }

    /* JADX INFO: renamed from: h */
    public final void m46256h(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 8) {
            throw new IOException("TYPE_PING length != 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.mo46241l((flags & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    /* JADX INFO: renamed from: k */
    public final void m46257k(c handler, int streamId) {
        int i10 = this.source.readInt();
        handler.mo46242m(streamId, i10 & Integer.MAX_VALUE, C9056n.m36994b(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i10) != 0);
    }

    /* JADX INFO: renamed from: m */
    public final void m46258m(c handler, int length, int flags, int streamId) throws IOException {
        if (length == 5) {
            if (streamId == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m46257k(handler, streamId);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + length + " != 5");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m46259n(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iM36994b = (flags & 8) != 0 ? C9056n.m36994b(this.source.readByte(), 255) : 0;
        handler.mo46236f(streamId, this.source.readInt() & Integer.MAX_VALUE, m46254f(INSTANCE.m46264b(length - 4, flags, iM36994b), iM36994b, flags, streamId));
    }

    /* JADX INFO: renamed from: o */
    public final void m46260o(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + length + " != 4");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i10 = this.source.readInt();
        EnumC11921b enumC11921bM46105a = EnumC11921b.INSTANCE.m46105a(i10);
        if (enumC11921bM46105a != null) {
            handler.mo46235d(streamId, enumC11921bM46105a);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i10);
    }

    /* JADX INFO: renamed from: p */
    public final void m46261p(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((flags & 1) != 0) {
            if (length != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.mo46237h();
            return;
        }
        if (length % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + length);
        }
        C11945z c11945z = new C11945z();
        C7282a c7282aM30421p = C7285d.m30421p(C7285d.m30422q(0, length), 6);
        int first = c7282aM30421p.getFirst();
        int last = c7282aM30421p.getLast();
        int step = c7282aM30421p.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int iM36995c = C9056n.m36995c(this.source.readShort(), 65535);
                int i10 = this.source.readInt();
                if (iM36995c != 2) {
                    if (iM36995c != 4) {
                        if (iM36995c == 5 && (i10 < 16384 || i10 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i10);
                        }
                    } else if (i10 < 0) {
                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                    }
                } else if (i10 != 0 && i10 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                c11945z.m46345h(iM36995c, i10);
                if (first != last) {
                    first += step;
                }
            }
        }
        handler.mo46238i(false, c11945z);
    }

    /* JADX INFO: renamed from: r */
    public final void m46262r(c handler, int length, int flags, int streamId) throws Exception {
        int i10;
        try {
            if (length != 4) {
                throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + length);
            }
            try {
                long jM36996d = C9056n.m36996d(this.source.readInt(), 2147483647L);
                if (jM36996d == 0) {
                    throw new IOException("windowSizeIncrement was 0");
                }
                Logger logger = f43794f;
                if (logger.isLoggable(Level.FINE)) {
                    i10 = streamId;
                    logger.fine(C11925f.f43703a.m46142d(true, streamId, length, jM36996d));
                } else {
                    i10 = streamId;
                }
                handler.mo46234b(i10, jM36996d);
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                f43794f.fine(C11925f.f43703a.m46141c(true, streamId, length, 8, flags));
                throw exc;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}

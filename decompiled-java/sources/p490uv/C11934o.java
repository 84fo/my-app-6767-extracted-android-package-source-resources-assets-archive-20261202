package p490uv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import mv.C8422y;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p317nv.C9056n;
import p317nv.C9059q;
import p401qv.C10556c;
import p401qv.C10557d;
import p431rv.InterfaceC10826a;
import p515vv.WindowCounter;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uv.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 Ê\u00012\u00020\u00012\u00020\u0002:\u0004Uga[B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010.\u001a\u00020*H\u0000¢\u0006\u0004\b/\u0010-J\u001f\u00101\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001bH\u0000¢\u0006\u0004\b1\u00102J%\u00106\u001a\u00020\u00132\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0013¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00132\u0006\u0010.\u001a\u00020*¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u00109J)\u0010@\u001a\u00020\u00132\u0006\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020*2\b\u0010?\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\u00132\b\b\u0002\u0010B\u001a\u00020\fH\u0007¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u001b¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0013H\u0000¢\u0006\u0004\bH\u00109J\u0017\u0010I\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\bK\u0010LJ-\u0010N\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010M\u001a\u00020\fH\u0000¢\u0006\u0004\bN\u0010OJ/\u0010R\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020P2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\fH\u0000¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\bT\u0010-R\u001a\u0010Y\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010_\u001a\u00020Z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R&\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0`8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010k\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\"\u0010q\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010u\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010l\u001a\u0004\bs\u0010n\"\u0004\bt\u0010pR\u0016\u0010w\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010VR\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010~R\u0016\u0010\u0083\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010~R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0089\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0089\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0089\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0089\u0001R \u0010\u009a\u0001\u001a\u00030\u0095\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001d\u0010 \u0001\u001a\u00030\u009b\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¥\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u009d\u0001\u001a\u0006\b¢\u0001\u0010\u009f\u0001\"\u0006\b£\u0001\u0010¤\u0001R\u001d\u0010«\u0001\u001a\u00030¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R*\u0010°\u0001\u001a\u00020\u001b2\u0007\u0010¬\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u0089\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R*\u0010³\u0001\u001a\u00020\u001b2\u0007\u0010¬\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b±\u0001\u0010\u0089\u0001\u001a\u0006\b²\u0001\u0010¯\u0001R \u0010¹\u0001\u001a\u00030´\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001d\u0010¿\u0001\u001a\u00030º\u00018\u0006¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R!\u0010Å\u0001\u001a\u00070À\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u001e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ë\u0001"}, m29992d2 = {"Luv/o;", "Ljava/io/Closeable;", BuildConfig.FLAVOR, "Luv/o$a;", "builder", "<init>", "(Luv/o$a;)V", BuildConfig.FLAVOR, "associatedStreamId", BuildConfig.FLAVOR, "Luv/d;", "requestHeaders", BuildConfig.FLAVOR, "out", "Luv/v;", "s0", "(ILjava/util/List;Z)Luv/v;", "Ljava/io/IOException;", "e", BuildConfig.FLAVOR, "N", "(Ljava/io/IOException;)V", "id", "f0", "(I)Luv/v;", "streamId", "O0", BuildConfig.FLAVOR, "read", "W0", "(J)V", "w0", "(Ljava/util/List;Z)Luv/v;", "outFinished", "alternating", "Y0", "(IZLjava/util/List;)V", "Lew/e;", "buffer", "byteCount", "X0", "(IZLew/e;J)V", "Luv/b;", "errorCode", "e1", "(ILuv/b;)V", "statusCode", "a1", "unacknowledgedBytesRead", "g1", "(IJ)V", "reply", "payload1", "payload2", "Z0", "(ZII)V", "flush", "()V", "T0", "(Luv/b;)V", "close", "connectionCode", "streamCode", "cause", "L", "(Luv/b;Luv/b;Ljava/io/IOException;)V", "sendConnectionPreface", "U0", "(Z)V", "nowNs", "n0", "(J)Z", "Q0", "M0", "(I)Z", "G0", "(ILjava/util/List;)V", "inFinished", "E0", "(ILjava/util/List;Z)V", "Lew/g;", Payload.SOURCE, "z0", "(ILew/g;IZ)V", "K0", "a", "Z", "O", "()Z", "client", "Luv/o$c;", "b", "Luv/o$c;", "b0", "()Luv/o$c;", "listener", BuildConfig.FLAVOR, "c", "Ljava/util/Map;", "h0", "()Ljava/util/Map;", "streams", BuildConfig.FLAVOR, "d", "Ljava/lang/String;", "Q", "()Ljava/lang/String;", "connectionName", "I", "Y", "()I", "R0", "(I)V", "lastGoodStreamId", "f", "c0", "setNextStreamId$okhttp", "nextStreamId", "g", "isShutdown", "Lqv/d;", "h", "Lqv/d;", "taskRunner", "Lqv/c;", "i", "Lqv/c;", "writerQueue", "j", "pushQueue", "k", "settingsListenerQueue", "Luv/y;", "l", "Luv/y;", "pushObserver", "m", "J", "intervalPingsSent", "n", "intervalPongsReceived", "o", "degradedPingsSent", "p", "degradedPongsReceived", "q", "awaitPongsReceived", "r", "degradedPongDeadlineNs", "Luv/c;", "s", "Luv/c;", "T", "()Luv/c;", "flowControlListener", "Luv/z;", "t", "Luv/z;", "d0", "()Luv/z;", "okHttpSettings", "u", "e0", "S0", "(Luv/z;)V", "peerSettings", "Lvv/a;", "v", "Lvv/a;", "getReadBytes", "()Lvv/a;", "readBytes", "value", "w", "getWriteBytesTotal", "()J", "writeBytesTotal", "x", "i0", "writeBytesMaximum", "Lrv/a;", "y", "Lrv/a;", "getSocket$okhttp", "()Lrv/a;", "socket", "Luv/w;", "z", "Luv/w;", "k0", "()Luv/w;", "writer", "Luv/o$d;", "A", "Luv/o$d;", "getReaderRunnable", "()Luv/o$d;", "readerRunnable", BuildConfig.FLAVOR, "B", "Ljava/util/Set;", "currentPushRequests", "C", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11934o implements Closeable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: D */
    @NotNull
    public static final C11945z f43733D;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final d readerRunnable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> currentPushRequests;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final c listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, C11941v> streams;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String connectionName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int lastGoodStreamId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int nextStreamId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isShutdown;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C10557d taskRunner;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C10556c writerQueue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C10556c pushQueue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C10556c settingsListenerQueue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11944y pushObserver;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public long intervalPingsSent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public long intervalPongsReceived;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long degradedPingsSent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public long degradedPongsReceived;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long awaitPongsReceived;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public long degradedPongDeadlineNs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11922c flowControlListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C11945z okHttpSettings;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public C11945z peerSettings;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final WindowCounter readBytes;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public long writeBytesTotal;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public long writeBytesMaximum;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10826a socket;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final C11942w writer;

    /* JADX INFO: renamed from: uv.o$a */
    @Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010/\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010<\u001a\u0002068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?\"\u0004\b@\u0010AR\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010B\u001a\u0004\b0\u0010C\"\u0004\bD\u0010E¨\u0006F"}, m29992d2 = {"Luv/o$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "client", "Lqv/d;", "taskRunner", "<init>", "(ZLqv/d;)V", "Lrv/a;", "socket", BuildConfig.FLAVOR, "peerName", "o", "(Lrv/a;Ljava/lang/String;)Luv/o$a;", "Luv/o$c;", "listener", "k", "(Luv/o$c;)Luv/o$a;", BuildConfig.FLAVOR, "pingIntervalMillis", "l", "(I)Luv/o$a;", "Luv/c;", "flowControlListener", "b", "(Luv/c;)Luv/o$a;", "Luv/o;", "a", "()Luv/o;", "Z", "c", "()Z", "setClient$okhttp", "(Z)V", "Lqv/d;", "j", "()Lqv/d;", "Lrv/a;", "i", "()Lrv/a;", "n", "(Lrv/a;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "connectionName", "e", "Luv/o$c;", "f", "()Luv/o$c;", "setListener$okhttp", "(Luv/o$c;)V", "Luv/y;", "Luv/y;", "h", "()Luv/y;", "setPushObserver$okhttp", "(Luv/y;)V", "pushObserver", "g", "I", "()I", "setPingIntervalMillis$okhttp", "(I)V", "Luv/c;", "()Luv/c;", "setFlowControlListener$okhttp", "(Luv/c;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean client;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C10557d taskRunner;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public InterfaceC10826a socket;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String connectionName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public c listener;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public InterfaceC11944y pushObserver;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int pingIntervalMillis;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public InterfaceC11922c flowControlListener;

        public a(boolean z10, @NotNull C10557d taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.client = z10;
            this.taskRunner = taskRunner;
            this.listener = c.f43771b;
            this.pushObserver = InterfaceC11944y.f43848b;
            this.flowControlListener = InterfaceC11922c.a.f43671a;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C11934o m46209a() {
            return new C11934o(this);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m46210b(@NotNull InterfaceC11922c flowControlListener) {
            Intrinsics.checkNotNullParameter(flowControlListener, "flowControlListener");
            this.flowControlListener = flowControlListener;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getClient() {
            return this.client;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final String m46212d() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            Intrinsics.m30319u("connectionName");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC11922c getFlowControlListener() {
            return this.flowControlListener;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final c getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getPingIntervalMillis() {
            return this.pingIntervalMillis;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final InterfaceC11944y getPushObserver() {
            return this.pushObserver;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final InterfaceC10826a m46217i() {
            InterfaceC10826a interfaceC10826a = this.socket;
            if (interfaceC10826a != null) {
                return interfaceC10826a;
            }
            Intrinsics.m30319u("socket");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final C10557d getTaskRunner() {
            return this.taskRunner;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final a m46219k(@NotNull c listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: l */
        public final a m46220l(int pingIntervalMillis) {
            this.pingIntervalMillis = pingIntervalMillis;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final void m46221m(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.connectionName = str;
        }

        /* JADX INFO: renamed from: n */
        public final void m46222n(@NotNull InterfaceC10826a interfaceC10826a) {
            Intrinsics.checkNotNullParameter(interfaceC10826a, "<set-?>");
            this.socket = interfaceC10826a;
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final a m46223o(@NotNull InterfaceC10826a socket, @NotNull String peerName) {
            String str;
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            m46222n(socket);
            if (this.client) {
                str = C9059q.f34476c + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m46221m(str);
            return this;
        }
    }

    /* JADX INFO: renamed from: uv.o$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, m29992d2 = {"Luv/o$b;", BuildConfig.FLAVOR, "<init>", "()V", "Luv/z;", "DEFAULT_SETTINGS", "Luv/z;", "a", "()Luv/z;", BuildConfig.FLAVOR, "OKHTTP_CLIENT_WINDOW_SIZE", "I", "INTERVAL_PING", "DEGRADED_PING", "AWAIT_PING", "DEGRADED_PONG_TIMEOUT_NS", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C11945z m46224a() {
            return C11934o.f43733D;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: uv.o$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Luv/o$c;", BuildConfig.FLAVOR, "<init>", "()V", "Luv/v;", "stream", BuildConfig.FLAVOR, "c", "(Luv/v;)V", "Luv/o;", "connection", "Luv/z;", "settings", "b", "(Luv/o;Luv/z;)V", "a", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: b */
        @NotNull
        public static final c f43771b = new a();

        /* JADX INFO: renamed from: uv.o$c$a */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"uv/o$c$a", "Luv/o$c;", "Luv/v;", "stream", BuildConfig.FLAVOR, "c", "(Luv/v;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends c {
            @Override // p490uv.C11934o.c
            /* JADX INFO: renamed from: c */
            public void mo42653c(C11941v stream) {
                Intrinsics.checkNotNullParameter(stream, "stream");
                stream.m46282g(EnumC11921b.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo42652b(@NotNull C11934o connection, @NotNull C11945z settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo42653c(@NotNull C11941v stream);
    }

    /* JADX INFO: renamed from: uv.o$d */
    @Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, m29992d2 = {"Luv/o$d;", "Luv/u$c;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "Luv/u;", "reader", "<init>", "(Luv/o;Luv/u;)V", "w", "()V", BuildConfig.FLAVOR, "inFinished", BuildConfig.FLAVOR, "streamId", "Lew/g;", Payload.SOURCE, "length", "k", "(ZILew/g;I)V", "associatedStreamId", BuildConfig.FLAVOR, "Luv/d;", "headerBlock", "a", "(ZIILjava/util/List;)V", "Luv/b;", "errorCode", "d", "(ILuv/b;)V", "clearPrevious", "Luv/z;", "settings", "i", "(ZLuv/z;)V", "t", "h", "ack", "payload1", "payload2", "l", "(ZII)V", "lastGoodStreamId", "Lew/h;", "debugData", "j", "(ILuv/b;Lew/h;)V", BuildConfig.FLAVOR, "windowSizeIncrement", "b", "(IJ)V", "streamDependency", "weight", "exclusive", "m", "(IIIZ)V", "promisedStreamId", "requestHeaders", "f", "(IILjava/util/List;)V", "Luv/u;", "getReader$okhttp", "()Luv/u;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class d implements C11940u.c, Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C11940u reader;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11934o f43773b;

        public d(@NotNull C11934o c11934o, C11940u reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.f43773b = c11934o;
            this.reader = reader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: u */
        public static final Unit m46229u(C11934o c11934o, C7250c0 c7250c0) {
            c11934o.getListener().mo42652b(c11934o, (C11945z) c7250c0.f28156a);
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: v */
        public static final Unit m46230v(C11934o c11934o, C11941v c11941v) {
            try {
                c11934o.getListener().mo42653c(c11941v);
            } catch (IOException e10) {
                C9733c.INSTANCE.m39027e().mo39007m("Http2Connection.Listener failure for " + c11934o.getConnectionName(), 4, e10);
                try {
                    c11941v.m46282g(EnumC11921b.PROTOCOL_ERROR, e10);
                } catch (IOException unused) {
                }
            }
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: x */
        public static final Unit m46231x(C11934o c11934o, int i10, int i11) {
            c11934o.m46193Z0(true, i10, i11);
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: y */
        public static final Unit m46232y(d dVar, boolean z10, C11945z c11945z) {
            dVar.m46243t(z10, c11945z);
            return Unit.f28062a;
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: a */
        public void mo46233a(boolean inFinished, int streamId, int associatedStreamId, @NotNull List<C11923d> headerBlock) {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.f43773b.m46178M0(streamId)) {
                this.f43773b.m46174E0(streamId, headerBlock, inFinished);
                return;
            }
            final C11934o c11934o = this.f43773b;
            synchronized (c11934o) {
                C11941v c11941vM46200f0 = c11934o.m46200f0(streamId);
                if (c11941vM46200f0 != null) {
                    Unit unit = Unit.f28062a;
                    c11941vM46200f0.m46273A(C9059q.m37037s(headerBlock), inFinished);
                    return;
                }
                if (c11934o.isShutdown) {
                    return;
                }
                if (streamId <= c11934o.getLastGoodStreamId()) {
                    return;
                }
                if (streamId % 2 == c11934o.getNextStreamId() % 2) {
                    return;
                }
                final C11941v c11941v = new C11941v(streamId, c11934o, false, inFinished, C9059q.m37037s(headerBlock));
                c11934o.m46184R0(streamId);
                c11934o.m46202h0().put(Integer.valueOf(streamId), c11941v);
                C10556c.m41756d(c11934o.taskRunner.m41783k(), c11934o.getConnectionName() + '[' + streamId + "] onStream", 0L, false, new Function0() { // from class: uv.q
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11934o.d.m46230v(c11934o, c11941v);
                    }
                }, 6, null);
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: b */
        public void mo46234b(int streamId, long windowSizeIncrement) {
            if (streamId == 0) {
                C11934o c11934o = this.f43773b;
                synchronized (c11934o) {
                    c11934o.writeBytesMaximum = c11934o.getWriteBytesMaximum() + windowSizeIncrement;
                    Intrinsics.m30302d(c11934o, "null cannot be cast to non-null type java.lang.Object");
                    c11934o.notifyAll();
                    Unit unit = Unit.f28062a;
                }
                return;
            }
            C11941v c11941vM46200f0 = this.f43773b.m46200f0(streamId);
            if (c11941vM46200f0 != null) {
                synchronized (c11941vM46200f0) {
                    c11941vM46200f0.m46279d(windowSizeIncrement);
                    Unit unit2 = Unit.f28062a;
                }
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: d */
        public void mo46235d(int streamId, @NotNull EnumC11921b errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (this.f43773b.m46178M0(streamId)) {
                this.f43773b.m46176K0(streamId, errorCode);
                return;
            }
            C11941v c11941vM46181O0 = this.f43773b.m46181O0(streamId);
            if (c11941vM46181O0 != null) {
                c11941vM46181O0.m46274B(errorCode);
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: f */
        public void mo46236f(int streamId, int promisedStreamId, @NotNull List<C11923d> requestHeaders) {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            this.f43773b.m46175G0(promisedStreamId, requestHeaders);
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: h */
        public void mo46237h() {
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: i */
        public void mo46238i(final boolean clearPrevious, @NotNull final C11945z settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            C10556c.m41756d(this.f43773b.writerQueue, this.f43773b.getConnectionName() + " applyAndAckSettings", 0L, false, new Function0() { // from class: uv.r
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11934o.d.m46232y(this.f43779a, clearPrevious, settings);
                }
            }, 6, null);
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            m46244w();
            return Unit.f28062a;
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: j */
        public void mo46239j(int lastGoodStreamId, @NotNull EnumC11921b errorCode, @NotNull C4728h debugData) {
            int i10;
            Object[] array;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            debugData.m22450I();
            C11934o c11934o = this.f43773b;
            synchronized (c11934o) {
                array = c11934o.m46202h0().values().toArray(new C11941v[0]);
                c11934o.isShutdown = true;
                Unit unit = Unit.f28062a;
            }
            for (C11941v c11941v : (C11941v[]) array) {
                if (c11941v.getId() > lastGoodStreamId && c11941v.m46297v()) {
                    c11941v.m46274B(EnumC11921b.REFUSED_STREAM);
                    this.f43773b.m46181O0(c11941v.getId());
                }
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: k */
        public void mo46240k(boolean inFinished, int streamId, @NotNull InterfaceC4726g source, int length) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f43773b.m46178M0(streamId)) {
                this.f43773b.m46208z0(streamId, source, length, inFinished);
                return;
            }
            C11941v c11941vM46200f0 = this.f43773b.m46200f0(streamId);
            if (c11941vM46200f0 == null) {
                this.f43773b.m46199e1(streamId, EnumC11921b.PROTOCOL_ERROR);
                long j10 = length;
                this.f43773b.m46189W0(j10);
                source.skip(j10);
                return;
            }
            c11941vM46200f0.m46301z(source, length);
            if (inFinished) {
                c11941vM46200f0.m46273A(C8422y.f32191c, true);
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: l */
        public void mo46241l(boolean ack, final int payload1, final int payload2) {
            if (!ack) {
                C10556c c10556c = this.f43773b.writerQueue;
                String str = this.f43773b.getConnectionName() + " ping";
                final C11934o c11934o = this.f43773b;
                C10556c.m41756d(c10556c, str, 0L, false, new Function0() { // from class: uv.p
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11934o.d.m46231x(c11934o, payload1, payload2);
                    }
                }, 6, null);
                return;
            }
            C11934o c11934o2 = this.f43773b;
            synchronized (c11934o2) {
                try {
                    if (payload1 == 1) {
                        c11934o2.intervalPongsReceived++;
                    } else if (payload1 != 2) {
                        if (payload1 == 3) {
                            c11934o2.awaitPongsReceived++;
                            Intrinsics.m30302d(c11934o2, "null cannot be cast to non-null type java.lang.Object");
                            c11934o2.notifyAll();
                        }
                        Unit unit = Unit.f28062a;
                    } else {
                        c11934o2.degradedPongsReceived++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p490uv.C11940u.c
        /* JADX INFO: renamed from: m */
        public void mo46242m(int streamId, int streamDependency, int weight, boolean exclusive) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, uv.z] */
        /* JADX INFO: renamed from: t */
        public final void m46243t(boolean clearPrevious, @NotNull C11945z settings) {
            ?? r10;
            long jM46340c;
            int i10;
            C11941v[] c11941vArr;
            C11945z settings2 = settings;
            Intrinsics.checkNotNullParameter(settings2, "settings");
            final C7250c0 c7250c0 = new C7250c0();
            C11942w writer = this.f43773b.getWriter();
            final C11934o c11934o = this.f43773b;
            synchronized (writer) {
                synchronized (c11934o) {
                    try {
                        C11945z peerSettings = c11934o.getPeerSettings();
                        if (clearPrevious) {
                            r10 = settings2;
                        } else {
                            C11945z c11945z = new C11945z();
                            c11945z.m46344g(peerSettings);
                            c11945z.m46344g(settings2);
                            r10 = c11945z;
                        }
                        c7250c0.f28156a = r10;
                        jM46340c = ((long) r10.m46340c()) - ((long) peerSettings.m46340c());
                        c11941vArr = (jM46340c == 0 || c11934o.m46202h0().isEmpty()) ? null : (C11941v[]) c11934o.m46202h0().values().toArray(new C11941v[0]);
                        c11934o.m46185S0((C11945z) c7250c0.f28156a);
                        C10556c.m41756d(c11934o.settingsListenerQueue, c11934o.getConnectionName() + " onSettings", 0L, false, new Function0() { // from class: uv.s
                            @Override // p638kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C11934o.d.m46229u(c11934o, c7250c0);
                            }
                        }, 6, null);
                        Unit unit = Unit.f28062a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    c11934o.getWriter().m46313a((C11945z) c7250c0.f28156a);
                } catch (IOException e10) {
                    c11934o.m46179N(e10);
                }
                Unit unit2 = Unit.f28062a;
            }
            if (c11941vArr != null) {
                for (C11941v c11941v : c11941vArr) {
                    synchronized (c11941v) {
                        c11941v.m46279d(jM46340c);
                        Unit unit3 = Unit.f28062a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [uv.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, uv.u] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: w */
        public void m46244w() throws Throwable {
            EnumC11921b enumC11921b;
            EnumC11921b enumC11921b2 = EnumC11921b.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.reader.m46251c(this);
                    while (this.reader.m46250b(false, this)) {
                    }
                    EnumC11921b enumC11921b3 = EnumC11921b.NO_ERROR;
                    try {
                        this.f43773b.m46177L(enumC11921b3, EnumC11921b.CANCEL, null);
                        enumC11921b = enumC11921b3;
                    } catch (IOException e11) {
                        e10 = e11;
                        EnumC11921b enumC11921b4 = EnumC11921b.PROTOCOL_ERROR;
                        C11934o c11934o = this.f43773b;
                        c11934o.m46177L(enumC11921b4, enumC11921b4, e10);
                        enumC11921b = c11934o;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f43773b.m46177L(enumC11921b, enumC11921b2, e10);
                    C9056n.m36998f(this.reader);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th3) {
                th = th3;
                enumC11921b = enumC11921b2;
                this.f43773b.m46177L(enumC11921b, enumC11921b2, e10);
                C9056n.m36998f(this.reader);
                throw th;
            }
            enumC11921b2 = this.reader;
            C9056n.m36998f(enumC11921b2);
        }
    }

    static {
        C11945z c11945z = new C11945z();
        c11945z.m46345h(4, 65535);
        c11945z.m46345h(5, 16384);
        f43733D = c11945z;
    }

    public C11934o(@NotNull a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean client = builder.getClient();
        this.client = client;
        this.listener = builder.getListener();
        this.streams = new LinkedHashMap();
        String strM46212d = builder.m46212d();
        this.connectionName = strM46212d;
        this.nextStreamId = builder.getClient() ? 3 : 2;
        C10557d taskRunner = builder.getTaskRunner();
        this.taskRunner = taskRunner;
        C10556c c10556cM41783k = taskRunner.m41783k();
        this.writerQueue = c10556cM41783k;
        this.pushQueue = taskRunner.m41783k();
        this.settingsListenerQueue = taskRunner.m41783k();
        this.pushObserver = builder.getPushObserver();
        this.flowControlListener = builder.getFlowControlListener();
        C11945z c11945z = new C11945z();
        if (builder.getClient()) {
            c11945z.m46345h(4, 16777216);
        }
        this.okHttpSettings = c11945z;
        this.peerSettings = f43733D;
        this.readBytes = new WindowCounter(0);
        this.writeBytesMaximum = this.peerSettings.m46340c();
        InterfaceC10826a interfaceC10826aM46217i = builder.m46217i();
        this.socket = interfaceC10826aM46217i;
        this.writer = new C11942w(interfaceC10826aM46217i.getSink(), client);
        this.readerRunnable = new d(this, new C11940u(interfaceC10826aM46217i.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String(), client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis() != 0) {
            final long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis());
            c10556cM41783k.m41767k(strM46212d + " ping", nanos, new Function0() { // from class: uv.g
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(C11934o.m46162k(this.f43708a, nanos));
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 A[Catch: IOException -> 0x0024, TRY_LEAVE, TryCatch #1 {IOException -> 0x0024, blocks: (B:4:0x0008, B:7:0x0013, B:9:0x001f, B:12:0x0022, B:13:0x0023, B:8:0x0014), top: B:19:0x0008, inners: #0 }] */
    /* JADX INFO: renamed from: A0 */
    public static final Unit m46144A0(C11934o c11934o, int i10, List list, boolean z10) {
        boolean zMo46336c = c11934o.pushObserver.mo46336c(i10, list, z10);
        if (zMo46336c) {
            try {
                c11934o.writer.m46323n(i10, EnumC11921b.CANCEL);
                if (zMo46336c || z10) {
                    synchronized (c11934o) {
                        c11934o.currentPushRequests.remove(Integer.valueOf(i10));
                        Unit unit = Unit.f28062a;
                    }
                }
            } catch (IOException unused) {
            }
        } else if (zMo46336c) {
            synchronized (c11934o) {
                c11934o.currentPushRequests.remove(Integer.valueOf(i10));
                Unit unit2 = Unit.f28062a;
            }
        } else {
            synchronized (c11934o) {
                c11934o.currentPushRequests.remove(Integer.valueOf(i10));
                Unit unit3 = Unit.f28062a;
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m46146F0(C11934o c11934o, int i10, List list) {
        if (c11934o.pushObserver.mo46335b(i10, list)) {
            try {
                c11934o.writer.m46323n(i10, EnumC11921b.CANCEL);
                synchronized (c11934o) {
                    c11934o.currentPushRequests.remove(Integer.valueOf(i10));
                    Unit unit = Unit.f28062a;
                }
            } catch (IOException unused) {
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m46148I0(C11934o c11934o, int i10, EnumC11921b enumC11921b) {
        c11934o.pushObserver.mo46334a(i10, enumC11921b);
        synchronized (c11934o) {
            c11934o.currentPushRequests.remove(Integer.valueOf(i10));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m46150P0(C11934o c11934o) {
        c11934o.m46193Z0(false, 2, 0);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public static /* synthetic */ void m46151V0(C11934o c11934o, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        c11934o.m46188U0(z10);
    }

    /* JADX INFO: renamed from: c1 */
    public static final Unit m46155c1(C11934o c11934o, int i10, EnumC11921b enumC11921b) {
        try {
            c11934o.m46194a1(i10, enumC11921b);
        } catch (IOException e10) {
            c11934o.m46179N(e10);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f1 */
    public static final Unit m46159f1(C11934o c11934o, int i10, long j10) {
        try {
            c11934o.writer.m46325p(i10, j10);
        } catch (IOException e10) {
            c11934o.m46179N(e10);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final long m46162k(C11934o c11934o, long j10) {
        boolean z10;
        synchronized (c11934o) {
            long j11 = c11934o.intervalPongsReceived;
            long j12 = c11934o.intervalPingsSent;
            if (j11 < j12) {
                z10 = true;
            } else {
                c11934o.intervalPingsSent = j12 + 1;
                z10 = false;
            }
        }
        if (z10) {
            c11934o.m46179N(null);
            return -1L;
        }
        c11934o.m46193Z0(false, 1, 0);
        return j10;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m46171x0(C11934o c11934o, int i10, C4722e c4722e, int i11, boolean z10) {
        try {
            boolean zMo46337d = c11934o.pushObserver.mo46337d(i10, c4722e, i11, z10);
            if (zMo46337d) {
                c11934o.writer.m46323n(i10, EnumC11921b.CANCEL);
            }
            if (zMo46337d || z10) {
                synchronized (c11934o) {
                    c11934o.currentPushRequests.remove(Integer.valueOf(i10));
                    Unit unit = Unit.f28062a;
                }
            }
        } catch (IOException unused) {
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m46174E0(final int streamId, @NotNull final List<C11923d> requestHeaders, final boolean inFinished) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        C10556c.m41756d(this.pushQueue, this.connectionName + '[' + streamId + "] onHeaders", 0L, false, new Function0() { // from class: uv.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11934o.m46144A0(this.f43728a, streamId, requestHeaders, inFinished);
            }
        }, 6, null);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m46175G0(final int streamId, @NotNull final List<C11923d> requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.currentPushRequests.contains(Integer.valueOf(streamId))) {
                m46199e1(streamId, EnumC11921b.PROTOCOL_ERROR);
                return;
            }
            this.currentPushRequests.add(Integer.valueOf(streamId));
            C10556c.m41756d(this.pushQueue, this.connectionName + '[' + streamId + "] onRequest", 0L, false, new Function0() { // from class: uv.l
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11934o.m46146F0(this.f43722a, streamId, requestHeaders);
                }
            }, 6, null);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m46176K0(final int streamId, @NotNull final EnumC11921b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C10556c.m41756d(this.pushQueue, this.connectionName + '[' + streamId + "] onReset", 0L, false, new Function0() { // from class: uv.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11934o.m46148I0(this.f43725a, streamId, errorCode);
            }
        }, 6, null);
    }

    /* JADX INFO: renamed from: L */
    public final void m46177L(@NotNull EnumC11921b connectionCode, @NotNull EnumC11921b streamCode, @Nullable IOException cause) {
        int i10;
        Object[] array;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        if (C9059q.f34475b && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            m46187T0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.streams.isEmpty()) {
                    array = null;
                } else {
                    array = this.streams.values().toArray(new C11941v[0]);
                    this.streams.clear();
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C11941v[] c11941vArr = (C11941v[]) array;
        if (c11941vArr != null) {
            for (C11941v c11941v : c11941vArr) {
                try {
                    c11941v.m46282g(streamCode, cause);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.cancel();
        } catch (IOException unused4) {
        }
        this.writerQueue.m41772q();
        this.pushQueue.m41772q();
        this.settingsListenerQueue.m41772q();
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m46178M0(int streamId) {
        return streamId != 0 && (streamId & 1) == 0;
    }

    /* JADX INFO: renamed from: N */
    public final void m46179N(IOException e10) {
        EnumC11921b enumC11921b = EnumC11921b.PROTOCOL_ERROR;
        m46177L(enumC11921b, enumC11921b, e10);
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final boolean getClient() {
        return this.client;
    }

    @Nullable
    /* JADX INFO: renamed from: O0 */
    public final C11941v m46181O0(int streamId) {
        C11941v c11941vRemove;
        synchronized (this) {
            c11941vRemove = this.streams.remove(Integer.valueOf(streamId));
            Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
        return c11941vRemove;
    }

    @NotNull
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getConnectionName() {
        return this.connectionName;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m46183Q0() {
        synchronized (this) {
            long j10 = this.degradedPongsReceived;
            long j11 = this.degradedPingsSent;
            if (j10 < j11) {
                return;
            }
            this.degradedPingsSent = j11 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
            Unit unit = Unit.f28062a;
            C10556c.m41756d(this.writerQueue, this.connectionName + " ping", 0L, false, new Function0() { // from class: uv.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11934o.m46150P0(this.f43713a);
                }
            }, 6, null);
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m46184R0(int i10) {
        this.lastGoodStreamId = i10;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m46185S0(@NotNull C11945z c11945z) {
        Intrinsics.checkNotNullParameter(c11945z, "<set-?>");
        this.peerSettings = c11945z;
    }

    @NotNull
    /* JADX INFO: renamed from: T, reason: from getter */
    public final InterfaceC11922c getFlowControlListener() {
        return this.flowControlListener;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m46187T0(@NotNull EnumC11921b statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i10 = this.lastGoodStreamId;
                Unit unit = Unit.f28062a;
                this.writer.m46318f(i10, statusCode, C9056n.f34469a);
            }
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m46188U0(boolean sendConnectionPreface) {
        if (sendConnectionPreface) {
            this.writer.m46314b();
            this.writer.m46324o(this.okHttpSettings);
            int iM46340c = this.okHttpSettings.m46340c();
            if (iM46340c != 65535) {
                this.writer.m46325p(0, iM46340c - 65535);
            }
        }
        C10556c.m41756d(this.taskRunner.m41783k(), this.connectionName, 0L, false, this.readerRunnable, 6, null);
    }

    /* JADX INFO: renamed from: W0 */
    public final void m46189W0(long read) {
        synchronized (this) {
            try {
                WindowCounter.m47792c(this.readBytes, read, 0L, 2, null);
                long jM47793a = this.readBytes.m47793a();
                if (jM47793a >= this.okHttpSettings.m46340c() / 2) {
                    m46201g1(0, jM47793a);
                    WindowCounter.m47792c(this.readBytes, 0L, jM47793a, 1, null);
                }
                this.flowControlListener.mo46107b(this.readBytes);
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final void m46190X0(int streamId, boolean outFinished, @Nullable C4722e buffer, long byteCount) {
        long j10;
        long j11;
        int iMin;
        long j12;
        if (byteCount == 0) {
            this.writer.m46315c(outFinished, streamId, buffer, 0);
            return;
        }
        while (byteCount > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j10 = this.writeBytesTotal;
                            j11 = this.writeBytesMaximum;
                            if (j10 >= j11) {
                                if (!this.streams.containsKey(Integer.valueOf(streamId))) {
                                    throw new IOException("stream closed");
                                }
                                Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    throw th2;
                }
                iMin = Math.min((int) Math.min(byteCount, j11 - j10), this.writer.getMaxFrameSize());
                j12 = iMin;
                this.writeBytesTotal += j12;
                Unit unit = Unit.f28062a;
            }
            byteCount -= j12;
            this.writer.m46315c(outFinished && byteCount == 0, streamId, buffer, iMin);
        }
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final int getLastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m46192Y0(int streamId, boolean outFinished, @NotNull List<C11923d> alternating) {
        Intrinsics.checkNotNullParameter(alternating, "alternating");
        this.writer.m46319g(outFinished, streamId, alternating);
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m46193Z0(boolean reply, int payload1, int payload2) {
        try {
            this.writer.m46321k(reply, payload1, payload2);
        } catch (IOException e10) {
            m46179N(e10);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m46194a1(int streamId, @NotNull EnumC11921b statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        this.writer.m46323n(streamId, statusCode);
    }

    @NotNull
    /* JADX INFO: renamed from: b0, reason: from getter */
    public final c getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final int getNextStreamId() {
        return this.nextStreamId;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m46177L(EnumC11921b.NO_ERROR, EnumC11921b.CANCEL, null);
    }

    @NotNull
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final C11945z getOkHttpSettings() {
        return this.okHttpSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final C11945z getPeerSettings() {
        return this.peerSettings;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m46199e1(final int streamId, @NotNull final EnumC11921b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C10556c.m41756d(this.writerQueue, this.connectionName + '[' + streamId + "] writeSynReset", 0L, false, new Function0() { // from class: uv.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11934o.m46155c1(this.f43714a, streamId, errorCode);
            }
        }, 6, null);
    }

    @Nullable
    /* JADX INFO: renamed from: f0 */
    public final C11941v m46200f0(int id2) {
        C11941v c11941v;
        synchronized (this) {
            c11941v = this.streams.get(Integer.valueOf(id2));
        }
        return c11941v;
    }

    public final void flush() {
        this.writer.flush();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m46201g1(final int streamId, final long unacknowledgedBytesRead) {
        C10556c.m41756d(this.writerQueue, this.connectionName + '[' + streamId + "] windowUpdate", 0L, false, new Function0() { // from class: uv.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11934o.m46159f1(this.f43710a, streamId, unacknowledgedBytesRead);
            }
        }, 6, null);
    }

    @NotNull
    /* JADX INFO: renamed from: h0 */
    public final Map<Integer, C11941v> m46202h0() {
        return this.streams;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    @NotNull
    /* JADX INFO: renamed from: k0, reason: from getter */
    public final C11942w getWriter() {
        return this.writer;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m46205n0(long nowNs) {
        synchronized (this) {
            if (this.isShutdown) {
                return false;
            }
            return this.degradedPongsReceived >= this.degradedPingsSent || nowNs < this.degradedPongDeadlineNs;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final C11941v m46206s0(int associatedStreamId, List<C11923d> requestHeaders, boolean out) throws Throwable {
        Throwable th2;
        boolean z10 = !out;
        synchronized (this.writer) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.nextStreamId > 1073741823) {
                                try {
                                    m46187T0(EnumC11921b.REFUSED_STREAM);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                }
                            }
                            try {
                                if (this.isShutdown) {
                                    throw new C11919a();
                                }
                                int i10 = this.nextStreamId;
                                this.nextStreamId = i10 + 2;
                                C11941v c11941v = new C11941v(i10, this, z10, false, null);
                                boolean z11 = !out || this.writeBytesTotal >= this.writeBytesMaximum || c11941v.getWriteBytesTotal() >= c11941v.getWriteBytesMaximum();
                                if (c11941v.m46298w()) {
                                    this.streams.put(Integer.valueOf(i10), c11941v);
                                }
                                Unit unit = Unit.f28062a;
                                if (associatedStreamId == 0) {
                                    this.writer.m46319g(z10, i10, requestHeaders);
                                } else {
                                    if (this.client) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.writer.m46322m(associatedStreamId, i10, requestHeaders);
                                }
                                if (z11) {
                                    this.writer.flush();
                                }
                                return c11941v;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: w0 */
    public final C11941v m46207w0(@NotNull List<C11923d> requestHeaders, boolean out) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        return m46206s0(0, requestHeaders, out);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m46208z0(final int streamId, @NotNull InterfaceC4726g source, final int byteCount, final boolean inFinished) {
        Intrinsics.checkNotNullParameter(source, "source");
        final C4722e c4722e = new C4722e();
        long j10 = byteCount;
        source.mo22419w1(j10);
        source.mo22351f3(c4722e, j10);
        C10556c.m41756d(this.pushQueue, this.connectionName + '[' + streamId + "] onData", 0L, false, new Function0() { // from class: uv.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11934o.m46171x0(this.f43717a, streamId, c4722e, byteCount, inFinished);
            }
        }, 6, null);
    }
}

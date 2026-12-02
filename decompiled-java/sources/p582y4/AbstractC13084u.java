package p582y4;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Log;
import androidx.room.C0811c;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C1025q0;
import p019av.C1046v1;
import p019av.C1063z2;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p025b5.AbstractC1115b;
import p025b5.InterfaceC1114a;
import p041c5.C1466b;
import p041c5.C1471g;
import p041c5.C1475k;
import p041c5.C1476l;
import p041c5.C1477m;
import p067d5.C3557a;
import p067d5.C3562f;
import p067d5.C3564h;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5640c;
import p164h5.InterfaceC6099c;
import p164h5.InterfaceC6100d;
import p189i5.C6422i;
import p210j5.C6731a;
import p349ou.C9807a;
import p403r.C10561c;
import p575xu.InterfaceC12969c;
import p612z4.C13656a;
import p634zt.C13945m;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: y4.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0017\b&\u0018\u0000 '2\u00020\u0001:\u0006]T`V\u0010YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J#\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u001a\u0010\u001c\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0017¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u001a\u0010\u001c\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\r\u0012\u0004\u0012\u00020\u001b0\u0019H\u0017¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0012H\u0015¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0015¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H$¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020/H\u0000¢\u0006\u0004\b2\u00101J)\u00103\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u001d0\u0019H\u0015¢\u0006\u0004\b3\u00104J)\u00105\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001d0\u0019H\u0015¢\u0006\u0004\b5\u00104J\u001d\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a06H\u0017¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\r06H\u0017¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0004H\u0017¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0004H\u0017¢\u0006\u0004\b;\u0010\u0003JB\u0010C\u001a\u00028\u0000\"\u0004\b\u0000\u0010<2\u0006\u0010>\u001a\u00020=2\"\u0010B\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020@\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000A\u0012\u0006\u0012\u0004\u0018\u00010\u00010?H\u0087@¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020=H\u0007¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0004H\u0017¢\u0006\u0004\bG\u0010\u0003J\u000f\u0010H\u001a\u00020\u0004H\u0017¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0004H\u0017¢\u0006\u0004\bI\u0010\u0003J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020JH\u0016¢\u0006\u0004\b<\u0010KJ#\u0010M\u001a\u00028\u0000\"\u0004\b\u0000\u0010I2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u0010P\u001a\u00020OH\u0005¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020=H\u0016¢\u0006\u0004\bS\u0010FR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010c\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010bR\u0016\u0010e\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010dR\u001a\u0010j\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010g\u001a\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010nR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020/0p8G¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR$\u0010x\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00010v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010wR\"\u0010|\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010k\u001a\u0004\by\u0010F\"\u0004\bz\u0010{R\u0014\u0010~\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010FR\u0016\u0010\u0081\u0001\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0084\u0001\u001a\u00020#8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0086\u0001\u001a\u00020)8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010+R0\u0010\u0088\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001d0\u00198@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u00104R\u0016\u0010\u008a\u0001\u001a\u00020=8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010FR\u0016\u0010\u008c\u0001\u001a\u00020=8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010F¨\u0006\u008d\u0001"}, m29992d2 = {"Ly4/u;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "O", "I", "J", "T", "Lkotlin/Function0;", "body", "Q", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lxu/c;", "kclass", "converter", "f", "(Lxu/c;Ljava/lang/Object;)V", "Ly4/c;", "configuration", "H", "(Ly4/c;)V", "Ly4/p;", "l", "(Ly4/c;)Ly4/p;", BuildConfig.FLAVOR, "Ljava/lang/Class;", "Lb5/a;", "autoMigrationSpecs", BuildConfig.FLAVOR, "Lb5/b;", "q", "(Ljava/util/Map;)Ljava/util/List;", "j", "config", "Lh5/d;", "o", "(Ly4/c;)Lh5/d;", "Ly4/b0;", "n", "()Ly4/b0;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", "Lav/p0;", "s", "()Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "v", "()Lkotlin/coroutines/CoroutineContext;", "C", "A", "()Ljava/util/Map;", "y", BuildConfig.FLAVOR, "x", "()Ljava/util/Set;", "w", "g", "h", "R", BuildConfig.FLAVOR, "isReadOnly", "Lkotlin/Function2;", "Ly4/g0;", "Leu/b;", "block", "W", "(ZLkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "F", "()Z", "i", "p", "V", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/Callable;", "P", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lg5/b;", "connection", "K", "(Lg5/b;)V", "G", "a", "Ly4/c;", "b", "Lav/p0;", "coroutineScope", "c", "Lkotlin/coroutines/CoroutineContext;", "transactionContext", "Ljava/util/concurrent/Executor;", "d", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "e", "internalTransactionExecutor", "Ly4/p;", "connectionManager", "Landroidx/room/c;", "internalTracker", "Lz4/a;", "Lz4/a;", "r", "()Lz4/a;", "closeBarrier", "Z", "allowMainThreadQueries", "Lc5/b;", "Lc5/b;", "autoCloser", "Ljava/lang/ThreadLocal;", "k", "Ljava/lang/ThreadLocal;", "B", "()Ljava/lang/ThreadLocal;", "suspendingTransactionContext", BuildConfig.FLAVOR, "Ljava/util/Map;", "typeConverters", "E", "setUseTempTrackingTable$room_runtime", "(Z)V", "useTempTrackingTable", "N", "isThreadInSuspendingTransaction", "D", "()Ljava/util/concurrent/Executor;", "transactionExecutor", "u", "()Lh5/d;", "openHelper", "t", "invalidationTracker", "z", "requiredTypeConverterClassesMap", "M", "isOpenInternal", "L", "isMainThread", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13084u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public C13056c configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CoroutineContext transactionContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Executor internalQueryExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Executor internalTransactionExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public C13079p connectionManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public C0811c internalTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean allowMainThreadQueries;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public C1466b autoCloser;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C13656a closeBarrier = new C13656a(new g(this));

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<CoroutineContext> suspendingTransactionContext = new ThreadLocal<>();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC12969c<?>, Object> typeConverters = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean useTempTrackingTable = true;

    /* JADX INFO: renamed from: y4.u$a */
    @Metadata(m29991d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010PR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010,R\u0016\u0010X\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00107R\u0016\u0010Z\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00107R\u0016\u0010\\\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00107R\u0018\u0010^\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010(R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001e\u0010g\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u00107¨\u0006r"}, m29992d2 = {"Ly4/u$a;", "Ly4/u;", "T", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", BuildConfig.FLAVOR, "name", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "Lh5/d$c;", "factory", "f", "(Lh5/d$c;)Ly4/u$a;", BuildConfig.FLAVOR, "Lb5/b;", "migrations", "b", "([Lb5/b;)Ly4/u$a;", "c", "()Ly4/u$a;", "Ljava/util/concurrent/Executor;", "executor", "g", "(Ljava/util/concurrent/Executor;)Ly4/u$a;", BuildConfig.FLAVOR, "dropAllTables", "e", "(Z)Ly4/u$a;", "Ly4/u$b;", "callback", "a", "(Ly4/u$b;)Ly4/u$a;", "d", "()Ly4/u;", "Lxu/c;", "Lxu/c;", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", BuildConfig.FLAVOR, "Ljava/util/List;", "callbacks", "typeConverters", "Ljava/util/concurrent/Executor;", "queryExecutor", "h", "transactionExecutor", "i", "Lh5/d$c;", "supportOpenHelperFactory", "j", "Z", "allowMainThreadQueries", "Ly4/u$d;", "k", "Ly4/u$d;", "journalMode", "Landroid/content/Intent;", "l", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", BuildConfig.FLAVOR, "m", "J", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "n", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Ly4/u$e;", "o", "Ly4/u$e;", "migrationContainer", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "p", "Ljava/util/Set;", "migrationsNotRequiredFrom", "q", "migrationStartAndEndVersions", "Lb5/a;", "r", "autoMigrationSpecs", "s", "requireMigration", "t", "allowDestructiveMigrationOnDowngrade", "u", "allowDestructiveMigrationForAllTables", "v", "copyFromAssetPath", "Ljava/io/File;", "w", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "x", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "Lg5/c;", "y", "Lg5/c;", "driver", "Lkotlin/coroutines/CoroutineContext;", "z", "Lkotlin/coroutines/CoroutineContext;", "queryCoroutineContext", "A", "inMemoryTrackingTableMode", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static class a<T extends AbstractC13084u> {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        public boolean inMemoryTrackingTableMode;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC12969c<T> klass;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Function0<T> factory;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<b> callbacks;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<Object> typeConverters;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public Executor queryExecutor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public Executor transactionExecutor;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        public InterfaceC6100d.c supportOpenHelperFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public boolean allowMainThreadQueries;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public d journalMode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        public Intent multiInstanceInvalidationIntent;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public long autoCloseTimeout;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Nullable
        public TimeUnit autoCloseTimeUnit;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final e migrationContainer;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @NotNull
        public Set<Integer> migrationsNotRequiredFrom;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @NotNull
        public final Set<Integer> migrationStartAndEndVersions;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC1114a> autoMigrationSpecs;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public boolean requireMigration;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public boolean allowDestructiveMigrationOnDowngrade;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public boolean allowDestructiveMigrationForAllTables;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @Nullable
        public String copyFromAssetPath;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @Nullable
        public File copyFromFile;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @Nullable
        public Callable<InputStream> copyFromInputStream;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @Nullable
        public InterfaceC5640c driver;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @Nullable
        public CoroutineContext queryCoroutineContext;

        public a(@NotNull Context context, @NotNull Class<T> klass, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(klass, "klass");
            this.callbacks = new ArrayList();
            this.typeConverters = new ArrayList();
            this.journalMode = d.AUTOMATIC;
            this.autoCloseTimeout = -1L;
            this.migrationContainer = new e();
            this.migrationsNotRequiredFrom = new LinkedHashSet();
            this.migrationStartAndEndVersions = new LinkedHashSet();
            this.autoMigrationSpecs = new ArrayList();
            this.requireMigration = true;
            this.inMemoryTrackingTableMode = true;
            this.klass = C9807a.m39208c(klass);
            this.context = context;
            this.name = str;
            this.factory = null;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public a<T> m50026a(@NotNull b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callbacks.add(callback);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public a<T> m50027b(@NotNull AbstractC1115b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (AbstractC1115b abstractC1115b : migrations) {
                this.migrationStartAndEndVersions.add(Integer.valueOf(abstractC1115b.startVersion));
                this.migrationStartAndEndVersions.add(Integer.valueOf(abstractC1115b.endVersion));
            }
            this.migrationContainer.m50041b((AbstractC1115b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public a<T> m50028c() {
            this.allowMainThreadQueries = true;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public T m50029d() {
            InterfaceC6100d.c c1477m;
            InterfaceC6100d.c cVar;
            T tInvoke;
            Executor executor = this.queryExecutor;
            if (executor == null && this.transactionExecutor == null) {
                Executor executorM41815f = C10561c.m41815f();
                this.transactionExecutor = executorM41815f;
                this.queryExecutor = executorM41815f;
            } else if (executor != null && this.transactionExecutor == null) {
                this.transactionExecutor = executor;
            } else if (executor == null) {
                this.queryExecutor = this.transactionExecutor;
            }
            C13085v.m50052c(this.migrationStartAndEndVersions, this.migrationsNotRequiredFrom);
            InterfaceC5640c interfaceC5640c = this.driver;
            if (interfaceC5640c == null && this.supportOpenHelperFactory == null) {
                c1477m = new C6422i();
            } else if (interfaceC5640c == null) {
                c1477m = this.supportOpenHelperFactory;
            } else {
                if (this.supportOpenHelperFactory != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                c1477m = null;
            }
            boolean z10 = this.autoCloseTimeout > 0;
            boolean z11 = (this.copyFromAssetPath == null && this.copyFromFile == null && this.copyFromInputStream == null) ? false : true;
            if (c1477m != null) {
                if (z10) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.autoCloseTimeout;
                    TimeUnit timeUnit = this.autoCloseTimeUnit;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    c1477m = new C1475k(c1477m, new C1466b(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.copyFromAssetPath;
                    int i10 = str == null ? 0 : 1;
                    File file = this.copyFromFile;
                    int i11 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.copyFromInputStream;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    c1477m = new C1477m(str, file, callable, c1477m);
                }
                cVar = c1477m;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z10) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z11) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.context;
            String str2 = this.name;
            e eVar = this.migrationContainer;
            List<b> list = this.callbacks;
            boolean z12 = this.allowMainThreadQueries;
            d dVarM50039b = this.journalMode.m50039b(context);
            Executor executor2 = this.queryExecutor;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.transactionExecutor;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C13056c c13056c = new C13056c(context, str2, cVar, eVar, list, z12, dVarM50039b, executor2, executor3, this.multiInstanceInvalidationIntent, this.requireMigration, this.allowDestructiveMigrationOnDowngrade, this.migrationsNotRequiredFrom, this.copyFromAssetPath, this.copyFromFile, this.copyFromInputStream, null, this.typeConverters, this.autoMigrationSpecs, this.allowDestructiveMigrationForAllTables, this.driver, this.queryCoroutineContext);
            c13056c.m49908g(this.inMemoryTrackingTableMode);
            Function0<T> function0 = this.factory;
            if (function0 == null || (tInvoke = function0.invoke()) == null) {
                tInvoke = (T) C3562f.m19015b(C9807a.m39206a(this.klass), null, 2, null);
            }
            tInvoke.m49998H(c13056c);
            return tInvoke;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a<T> m50030e(boolean dropAllTables) {
            this.requireMigration = false;
            this.allowDestructiveMigrationOnDowngrade = true;
            this.allowDestructiveMigrationForAllTables = dropAllTables;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public a<T> m50031f(@Nullable InterfaceC6100d.c factory) {
            this.supportOpenHelperFactory = factory;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public a<T> m50032g(@NotNull Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (this.queryCoroutineContext != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.queryExecutor = executor;
            return this;
        }
    }

    /* JADX INFO: renamed from: y4.u$b */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, m29992d2 = {"Ly4/u$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lh5/c;", "db", BuildConfig.FLAVOR, "b", "(Lh5/c;)V", "Lg5/b;", "connection", "a", "(Lg5/b;)V", "d", "c", "f", "e", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void m50033a(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C6731a) {
                m50034b(((C6731a) connection).getDb());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50034b(@NotNull InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: c */
        public void m50035c(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C6731a) {
                m50036d(((C6731a) connection).getDb());
            }
        }

        /* JADX INFO: renamed from: d */
        public void m50036d(@NotNull InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: e */
        public void m50037e(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof C6731a) {
                mo49981f(((C6731a) connection).getDb());
            }
        }

        /* JADX INFO: renamed from: f */
        public void mo49981f(@NotNull InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    /* JADX INFO: renamed from: y4.u$d */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\u0006j\u0002\b\t¨\u0006\n"}, m29992d2 = {"Ly4/u$d;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Ly4/u$d;", "a", "c", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f48017e = C6362b.m27375a(m50038a());

        @NotNull
        /* JADX INFO: renamed from: b */
        public final d m50039b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: renamed from: y4.u$e */
    @Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001e\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b \u0010\u001fR,\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#¨\u0006$"}, m29992d2 = {"Ly4/u$e;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lb5/b;", "migrations", BuildConfig.FLAVOR, "b", "([Lb5/b;)V", "migration", "a", "(Lb5/b;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "e", "()Ljava/util/Map;", "start", "end", BuildConfig.FLAVOR, "d", "(II)Ljava/util/List;", "startVersion", "endVersion", BuildConfig.FLAVOR, "c", "(II)Z", "migrationStart", "Lkotlin/Pair;", BuildConfig.FLAVOR, "g", "(I)Lkotlin/Pair;", "f", BuildConfig.FLAVOR, "Ljava/util/TreeMap;", "Ljava/util/Map;", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<Integer, TreeMap<Integer, AbstractC1115b>> migrations = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m50040a(@NotNull AbstractC1115b migration) {
            Intrinsics.checkNotNullParameter(migration, "migration");
            int i10 = migration.startVersion;
            int i11 = migration.endVersion;
            Map<Integer, TreeMap<Integer, AbstractC1115b>> map = this.migrations;
            Integer numValueOf = Integer.valueOf(i10);
            TreeMap<Integer, AbstractC1115b> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, AbstractC1115b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + migration);
            }
            treeMap2.put(Integer.valueOf(i11), migration);
        }

        /* JADX INFO: renamed from: b */
        public void m50041b(@NotNull AbstractC1115b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (AbstractC1115b abstractC1115b : migrations) {
                m50040a(abstractC1115b);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m50042c(int startVersion, int endVersion) {
            return C3564h.m19016a(this, startVersion, endVersion);
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public List<AbstractC1115b> m50043d(int start, int end) {
            return C3564h.m19017b(this, start, end);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public Map<Integer, Map<Integer, AbstractC1115b>> m50044e() {
            return this.migrations;
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        public final Pair<Map<Integer, AbstractC1115b>, Iterable<Integer>> m50045f(int migrationStart) {
            TreeMap<Integer, AbstractC1115b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return C13951s.m52708a(treeMap, treeMap.descendingKeySet());
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public final Pair<Map<Integer, AbstractC1115b>, Iterable<Integer>> m50046g(int migrationStart) {
            TreeMap<Integer, AbstractC1115b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return C13951s.m52708a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: renamed from: y4.u$f */
    @Metadata(m29991d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m29992d2 = {"Ly4/u$f;", BuildConfig.FLAVOR, "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class f {
    }

    /* JADX INFO: renamed from: y4.u$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class g extends C7265k implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, AbstractC13084u.class, "onClosed", "onClosed()V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m50047d() {
            ((AbstractC13084u) this.receiver).m50005O();
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m50047d();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: y4.u$h */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class h extends C7265k implements Function2<Function1<? super InterfaceC4681b<? super Object>, ? extends Object>, InterfaceC4681b<? super Object>, Object> {
        public h(Object obj) {
            super(2, obj, C13087x.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super InterfaceC4681b<Object>, ? extends Object> function1, InterfaceC4681b<Object> interfaceC4681b) {
            return C13085v.m50050a((AbstractC13084u) this.receiver, function1, interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: y4.u$i */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class i extends C7265k implements Function2<Function1<? super InterfaceC4681b<? super Object>, ? extends Object>, InterfaceC4681b<? super Object>, Object> {
        public i(Object obj) {
            super(2, obj, C13087x.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super InterfaceC4681b<Object>, ? extends Object> function1, InterfaceC4681b<Object> interfaceC4681b) {
            return C13085v.m50050a((AbstractC13084u) this.receiver, function1, interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m49982S(Runnable runnable) {
        runnable.run();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Object m49983T(Callable callable) {
        return callable.call();
    }

    /* JADX INFO: renamed from: U */
    public static final Object m49984U(Function0 function0, InterfaceC5639b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return function0.invoke();
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC6100d m49990k(AbstractC13084u abstractC13084u, C13056c config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return abstractC13084u.m50016o(config);
    }

    @NotNull
    /* JADX INFO: renamed from: A */
    public Map<Class<?>, List<Class<?>>> m49991A() {
        return C7211k0.m30117j();
    }

    @NotNull
    /* JADX INFO: renamed from: B */
    public final ThreadLocal<CoroutineContext> m49992B() {
        return this.suspendingTransactionContext;
    }

    @NotNull
    /* JADX INFO: renamed from: C */
    public final CoroutineContext m49993C() {
        CoroutineContext coroutineContext = this.transactionContext;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.m30319u("transactionContext");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: D */
    public Executor m49994D() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.m30319u("internalTransactionExecutor");
        return null;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getUseTempTrackingTable() {
        return this.useTempTrackingTable;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m49996F() {
        C13079p c13079p = this.connectionManager;
        if (c13079p == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p = null;
        }
        return c13079p.getSupportOpenHelper() != null;
    }

    /* JADX INFO: renamed from: G */
    public boolean m49997G() {
        return m50003M() && m50022u().mo8065w2().mo8075G();
    }

    /* JADX INFO: renamed from: H */
    public void m49998H(@NotNull C13056c configuration) {
        CoroutineContext coroutineContext;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        this.useTempTrackingTable = configuration.getUseTempTrackingTable();
        this.connectionManager = m50015l(configuration);
        this.internalTracker = mo5091m();
        C13085v.m50051b(this, configuration);
        C13085v.m50053d(this, configuration);
        CoroutineContext coroutineContext2 = configuration.queryCoroutineContext;
        InterfaceC1021p0 interfaceC1021p0 = null;
        if (coroutineContext2 != null) {
            CoroutineContext.Element element = coroutineContext2.get(InterfaceC7241d.INSTANCE);
            Intrinsics.m30302d(element, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            AbstractC1003l0 abstractC1003l0 = (AbstractC1003l0) element;
            Executor executorM5950a = C1046v1.m5950a(abstractC1003l0);
            this.internalQueryExecutor = executorM5950a;
            if (executorM5950a == null) {
                Intrinsics.m30319u("internalQueryExecutor");
                executorM5950a = null;
            }
            this.internalTransactionExecutor = new ExecutorC13061e0(executorM5950a);
            this.coroutineScope = C1025q0.m5911a(configuration.queryCoroutineContext.plus(C1063z2.m5968a((InterfaceC0965d2) configuration.queryCoroutineContext.get(InterfaceC0965d2.INSTANCE))));
            if (m49996F()) {
                InterfaceC1021p0 interfaceC1021p1 = this.coroutineScope;
                if (interfaceC1021p1 == null) {
                    Intrinsics.m30319u("coroutineScope");
                    interfaceC1021p1 = null;
                }
                coroutineContext = interfaceC1021p1.getCoroutineContext().plus(abstractC1003l0.m5818O(1));
            } else {
                InterfaceC1021p0 interfaceC1021p2 = this.coroutineScope;
                if (interfaceC1021p2 == null) {
                    Intrinsics.m30319u("coroutineScope");
                    interfaceC1021p2 = null;
                }
                coroutineContext = interfaceC1021p2.getCoroutineContext();
            }
            this.transactionContext = coroutineContext;
        } else {
            this.internalQueryExecutor = configuration.queryExecutor;
            this.internalTransactionExecutor = new ExecutorC13061e0(configuration.transactionExecutor);
            Executor executor = this.internalQueryExecutor;
            if (executor == null) {
                Intrinsics.m30319u("internalQueryExecutor");
                executor = null;
            }
            InterfaceC1021p0 interfaceC1021p0M5911a = C1025q0.m5911a(C1046v1.m5951b(executor).plus(C1063z2.m5969b(null, 1, null)));
            this.coroutineScope = interfaceC1021p0M5911a;
            if (interfaceC1021p0M5911a == null) {
                Intrinsics.m30319u("coroutineScope");
                interfaceC1021p0M5911a = null;
            }
            CoroutineContext coroutineContext3 = interfaceC1021p0M5911a.getCoroutineContext();
            Executor executor2 = this.internalTransactionExecutor;
            if (executor2 == null) {
                Intrinsics.m30319u("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = coroutineContext3.plus(C1046v1.m5951b(executor2));
        }
        this.allowMainThreadQueries = configuration.allowMainThreadQueries;
        C13079p c13079p = this.connectionManager;
        if (c13079p == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p = null;
        }
        InterfaceC6100d interfaceC6100dM49976G = c13079p.getSupportOpenHelper();
        if (interfaceC6100dM49976G != null) {
            while (!(interfaceC6100dM49976G instanceof C1476l)) {
                if (!(interfaceC6100dM49976G instanceof InterfaceC13058d)) {
                    interfaceC6100dM49976G = null;
                    break;
                }
                interfaceC6100dM49976G = ((InterfaceC13058d) interfaceC6100dM49976G).getDelegate();
            }
        } else {
            interfaceC6100dM49976G = null;
            break;
        }
        C1476l c1476l = (C1476l) interfaceC6100dM49976G;
        if (c1476l != null) {
            c1476l.m8112d(configuration);
        }
        C13079p c13079p2 = this.connectionManager;
        if (c13079p2 == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p2 = null;
        }
        InterfaceC6100d interfaceC6100dM49976G2 = c13079p2.getSupportOpenHelper();
        if (interfaceC6100dM49976G2 != null) {
            while (!(interfaceC6100dM49976G2 instanceof C1471g)) {
                if (!(interfaceC6100dM49976G2 instanceof InterfaceC13058d)) {
                    interfaceC6100dM49976G2 = null;
                    break;
                }
                interfaceC6100dM49976G2 = ((InterfaceC13058d) interfaceC6100dM49976G2).getDelegate();
            }
        } else {
            interfaceC6100dM49976G2 = null;
            break;
        }
        C1471g c1471g = (C1471g) interfaceC6100dM49976G2;
        if (c1471g != null) {
            this.autoCloser = c1471g.getAutoCloser();
            C1466b c1466bM8064b = c1471g.getAutoCloser();
            InterfaceC1021p0 interfaceC1021p3 = this.coroutineScope;
            if (interfaceC1021p3 == null) {
                Intrinsics.m30319u("coroutineScope");
            } else {
                interfaceC1021p0 = interfaceC1021p3;
            }
            c1466bM8064b.m8059k(interfaceC1021p0);
            m50021t().m4869y(c1471g.getAutoCloser());
        }
        if (configuration.multiInstanceInvalidationServiceIntent != null) {
            if (configuration.name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            m50021t().m4860n(configuration.context, configuration.name, configuration.multiInstanceInvalidationServiceIntent);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m49999I() {
        m50012g();
        InterfaceC6099c interfaceC6099cMo8065w2 = m50022u().mo8065w2();
        if (!interfaceC6099cMo8065w2.mo8075G()) {
            m50021t().m4853B();
        }
        if (interfaceC6099cMo8065w2.mo8083g3()) {
            interfaceC6099cMo8065w2.mo8087u0();
        } else {
            interfaceC6099cMo8065w2.mo8077J();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m50000J() {
        m50022u().mo8065w2().mo8076H0();
        if (m49997G()) {
            return;
        }
        m50021t().m4866v();
    }

    /* JADX INFO: renamed from: K */
    public final void m50001K(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        m50021t().m4861o(connection);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m50002L() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m50003M() {
        C1466b c1466b = this.autoCloser;
        if (c1466b != null) {
            InterfaceC6099c interfaceC6099cM8057i = c1466b.getDelegateDatabase();
            if (interfaceC6099cM8057i != null) {
                return interfaceC6099cM8057i.isOpen();
            }
            return false;
        }
        C13079p c13079p = this.connectionManager;
        if (c13079p == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p = null;
        }
        return c13079p.m49979J();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m50004N() {
        CoroutineContext coroutineContext = this.suspendingTransactionContext.get();
        return (coroutineContext != null ? (C13057c0) coroutineContext.get(C13057c0.INSTANCE) : null) != null;
    }

    /* JADX INFO: renamed from: O */
    public final void m50005O() {
        InterfaceC1021p0 interfaceC1021p0 = this.coroutineScope;
        C13079p c13079p = null;
        if (interfaceC1021p0 == null) {
            Intrinsics.m30319u("coroutineScope");
            interfaceC1021p0 = null;
        }
        C1025q0.m5916f(interfaceC1021p0, null, 1, null);
        m50021t().m4870z();
        C13079p c13079p2 = this.connectionManager;
        if (c13079p2 == null) {
            Intrinsics.m30319u("connectionManager");
        } else {
            c13079p = c13079p2;
        }
        c13079p.m49975F();
    }

    /* JADX INFO: renamed from: P */
    public <V> V m50006P(@NotNull final Callable<V> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return (V) m50007Q(new Function0() { // from class: y4.r
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC13084u.m49983T(body);
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public final <T> T m50007Q(final Function0<? extends T> body) {
        if (!m49996F()) {
            return (T) C3557a.m18990c(this, false, true, new Function1() { // from class: y4.t
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC13084u.m49984U(body, (InterfaceC5639b) obj);
                }
            });
        }
        m50014i();
        try {
            T tInvoke = body.invoke();
            m50009V();
            return tInvoke;
        } finally {
            m50017p();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m50008R(@NotNull final Runnable body) {
        Intrinsics.checkNotNullParameter(body, "body");
        m50007Q(new Function0() { // from class: y4.s
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC13084u.m49982S(body);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public void m50009V() {
        m50022u().mo8065w2().mo8085r0();
    }

    @Nullable
    /* JADX INFO: renamed from: W */
    public final <R> Object m50010W(boolean z10, @NotNull Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        C13079p c13079p = this.connectionManager;
        if (c13079p == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p = null;
        }
        return c13079p.m49980K(z10, function2, interfaceC4681b);
    }

    /* JADX INFO: renamed from: f */
    public final void m50011f(@NotNull InterfaceC12969c<?> kclass, @NotNull Object converter) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    /* JADX INFO: renamed from: g */
    public void m50012g() {
        if (!this.allowMainThreadQueries && m50002L()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* JADX INFO: renamed from: h */
    public void m50013h() {
        if (m49996F() && !m49997G() && m50004N()) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    /* JADX INFO: renamed from: i */
    public void m50014i() {
        m50012g();
        m49999I();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public List<AbstractC1115b> mo5090j(@NotNull Map<InterfaceC12969c<? extends InterfaceC1114a>, ? extends InterfaceC1114a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7209j0.m30112f(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(C9807a.m39206a((InterfaceC12969c) entry.getKey()), entry.getValue());
        }
        return m50018q(linkedHashMap);
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final C13079p m50015l(@NotNull C13056c configuration) {
        AbstractC13053a0 abstractC13053a0;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        try {
            InterfaceC13055b0 interfaceC13055b0Mo5092n = mo5092n();
            Intrinsics.m30302d(interfaceC13055b0Mo5092n, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            abstractC13053a0 = (AbstractC13053a0) interfaceC13055b0Mo5092n;
        } catch (C13945m unused) {
            abstractC13053a0 = null;
        }
        return abstractC13053a0 == null ? new C13079p(configuration, (Function1<? super C13056c, ? extends InterfaceC6100d>) new Function1() { // from class: y4.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC13084u.m49990k(this.f47968a, (C13056c) obj);
            }
        }, new h(this)) : new C13079p(configuration, abstractC13053a0, new i(this));
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public abstract C0811c mo5091m();

    @NotNull
    /* JADX INFO: renamed from: n */
    public InterfaceC13055b0 mo5092n() {
        throw new C13945m(null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public InterfaceC6100d m50016o(@NotNull C13056c config) {
        Intrinsics.checkNotNullParameter(config, "config");
        throw new C13945m(null, 1, null);
    }

    /* JADX INFO: renamed from: p */
    public void m50017p() {
        m50000J();
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public List<AbstractC1115b> m50018q(@NotNull Map<Class<? extends InterfaceC1114a>, InterfaceC1114a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return C7220p.m30215k();
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final C13656a getCloseBarrier() {
        return this.closeBarrier;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final InterfaceC1021p0 m50020s() {
        InterfaceC1021p0 interfaceC1021p0 = this.coroutineScope;
        if (interfaceC1021p0 != null) {
            return interfaceC1021p0;
        }
        Intrinsics.m30319u("coroutineScope");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public C0811c m50021t() {
        C0811c c0811c = this.internalTracker;
        if (c0811c != null) {
            return c0811c;
        }
        Intrinsics.m30319u("internalTracker");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public InterfaceC6100d m50022u() {
        C13079p c13079p = this.connectionManager;
        if (c13079p == null) {
            Intrinsics.m30319u("connectionManager");
            c13079p = null;
        }
        InterfaceC6100d interfaceC6100dM49976G = c13079p.getSupportOpenHelper();
        if (interfaceC6100dM49976G != null) {
            return interfaceC6100dM49976G;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public final CoroutineContext m50023v() {
        InterfaceC1021p0 interfaceC1021p0 = this.coroutineScope;
        if (interfaceC1021p0 == null) {
            Intrinsics.m30319u("coroutineScope");
            interfaceC1021p0 = null;
        }
        return interfaceC1021p0.getCoroutineContext();
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public Set<InterfaceC12969c<? extends InterfaceC1114a>> mo5094w() {
        Set<Class<? extends InterfaceC1114a>> setM50024x = m50024x();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(setM50024x, 10));
        Iterator<T> it = setM50024x.iterator();
        while (it.hasNext()) {
            arrayList.add(C9807a.m39208c((Class) it.next()));
        }
        return CollectionsKt.m30018Q0(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public Set<Class<? extends InterfaceC1114a>> m50024x() {
        return C7223q0.m30231d();
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public Map<InterfaceC12969c<?>, List<InterfaceC12969c<?>>> mo5095y() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = m49991A().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            InterfaceC12969c interfaceC12969cM39208c = C9807a.m39208c(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(C9807a.m39208c((Class) it2.next()));
            }
            Pair pairM52708a = C13951s.m52708a(interfaceC12969cM39208c, arrayList);
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final Map<InterfaceC12969c<?>, List<InterfaceC12969c<?>>> m50025z() {
        return mo5095y();
    }
}

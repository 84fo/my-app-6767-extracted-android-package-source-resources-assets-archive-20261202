package p468u3;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1060z;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1052x;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p369pu.InterfaceC10125n;
import p634zt.C13927a;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7246a0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00136Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0013\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b \u0010!J\u001e\u0010$\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tH\u0082@¢\u0006\u0004\b&\u0010\u001cJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b(\u0010\u001cJ<\u0010+\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b+\u0010,J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010-\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b/\u0010!JI\u00103\u001a\u00028\u0001\"\u0004\b\u0001\u001002\u0006\u0010-\u001a\u00020\u00162\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n01H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\f0OR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R!\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000T8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010d¨\u0006g"}, m29992d2 = {"Lu3/k;", "T", "Lu3/i;", "Lu3/e0;", "storage", BuildConfig.FLAVOR, "Lkotlin/Function2;", "Lu3/s;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initTasksList", "Lu3/e;", "corruptionHandler", "Lav/p0;", "scope", "<init>", "(Lu3/e0;Ljava/util/List;Lu3/e;Lav/p0;)V", "transform", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "newData", BuildConfig.FLAVOR, "updateCache", BuildConfig.FLAVOR, "B", "(Ljava/lang/Object;ZLeu/b;)Ljava/lang/Object;", "u", "(Leu/b;)Ljava/lang/Object;", "p", "requireLock", "Lu3/d0;", "z", "(ZLeu/b;)Ljava/lang/Object;", "Lu3/w$a;", "update", "t", "(Lu3/w$a;Leu/b;)Ljava/lang/Object;", "v", "w", "x", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "A", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Leu/b;)Ljava/lang/Object;", "hasWriteFileLock", "Lu3/f;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lu3/e0;", "b", "Lu3/e;", "c", "Lav/p0;", "Ldv/h;", "d", "Ldv/h;", "getData", "()Ldv/h;", "data", "Lkv/a;", "e", "Lkv/a;", "collectorMutex", "f", "I", "collectorCounter", "Lav/d2;", "g", "Lav/d2;", "collectorJob", "Lu3/l;", "h", "Lu3/l;", "inMemoryCache", "Lu3/k$b;", "i", "Lu3/k$b;", "readAndInit", "Lzt/h;", "Lu3/f0;", "j", "Lzt/h;", "storageConnectionDelegate", "Lu3/t;", "k", "r", "()Lu3/t;", "coordinator", "Lu3/b0;", "l", "Lu3/b0;", "writeActor", "s", "()Lu3/f0;", "getStorageConnection$datastore_core_release$delegate", "(Lu3/k;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11614k<T> implements InterfaceC11610i<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11603e0<T> storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11602e<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<T> data;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a collectorMutex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int collectorCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 collectorJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C11616l<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C11614k<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC11605f0<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h coordinator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C11597b0<AbstractC11627w.a<T>> writeActor;

    /* JADX INFO: renamed from: u3.k$b */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\u000b\u0010\fR@\u0010\u000f\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lu3/k$b;", "Lu3/z;", BuildConfig.FLAVOR, "Lkotlin/Function2;", "Lu3/s;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initTasksList", "<init>", "(Lu3/k;Ljava/util/List;)V", "b", "(Leu/b;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public final class b extends AbstractC11630z {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public List<? extends Function2<? super InterfaceC11623s<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11614k<T> f42483d;

        /* JADX INFO: renamed from: u3.k$b$a */
        @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$InitDataStore", m26366f = "DataStoreImpl.kt", m26367l = {430, 434}, m26368m = "doRun")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f42484t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f42485u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C11614k<T>.b f42486v;

            /* JADX INFO: renamed from: w */
            public int f42487w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C11614k<T>.b bVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f42486v = bVar;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f42485u = obj;
                this.f42487w |= Integer.MIN_VALUE;
                return this.f42486v.mo45078b(this);
            }
        }

        /* JADX INFO: renamed from: u3.k$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"T", "Lu3/f;", "<anonymous>", "()Lu3/f;"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", m26366f = "DataStoreImpl.kt", m26367l = {437, 458, 546, 468}, m26368m = "invokeSuspend")
        public static final class C14230b extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11604f<T>>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ C11614k<T> f42488A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ C11614k<T>.b f42489B;

            /* JADX INFO: renamed from: t */
            public Object f42490t;

            /* JADX INFO: renamed from: u */
            public Object f42491u;

            /* JADX INFO: renamed from: v */
            public Object f42492v;

            /* JADX INFO: renamed from: w */
            public Object f42493w;

            /* JADX INFO: renamed from: x */
            public Object f42494x;

            /* JADX INFO: renamed from: y */
            public int f42495y;

            /* JADX INFO: renamed from: z */
            public int f42496z;

            /* JADX INFO: renamed from: u3.k$b$b$a */
            @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J4\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"u3/k$b$b$a", "Lu3/s;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "transform", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
            public static final class a implements InterfaceC11623s<T> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC7383a f42497a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C7279y f42498b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7250c0<T> f42499c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C11614k<T> f42500d;

                /* JADX INFO: renamed from: u3.k$b$b$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", m26366f = "DataStoreImpl.kt", m26367l = {544, 447, 449}, m26368m = "updateData")
                public static final class C14231a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f42501A;

                    /* JADX INFO: renamed from: t */
                    public Object f42502t;

                    /* JADX INFO: renamed from: u */
                    public Object f42503u;

                    /* JADX INFO: renamed from: v */
                    public Object f42504v;

                    /* JADX INFO: renamed from: w */
                    public Object f42505w;

                    /* JADX INFO: renamed from: x */
                    public Object f42506x;

                    /* JADX INFO: renamed from: y */
                    public /* synthetic */ Object f42507y;

                    public C14231a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f42507y = obj;
                        this.f42501A |= Integer.MIN_VALUE;
                        return a.this.mo45080a(null, this);
                    }
                }

                public a(InterfaceC7383a interfaceC7383a, C7279y c7279y, C7250c0<T> c7250c0, C11614k<T> c11614k) {
                    this.f42497a = interfaceC7383a;
                    this.f42498b = c7279y;
                    this.f42499c = c7250c0;
                    this.f42500d = c11614k;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p468u3.InterfaceC11623s
                @Nullable
                /* JADX INFO: renamed from: a */
                public Object mo45080a(@NotNull Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
                    C14231a c14231a;
                    InterfaceC7383a interfaceC7383a;
                    C11614k c11614k;
                    C7279y c7279y;
                    C7250c0<T> c7250c0;
                    InterfaceC7383a interfaceC7383a2;
                    InterfaceC7383a interfaceC7383a3;
                    C11614k c11614k2;
                    T t8;
                    C7250c0<T> c7250c1;
                    if (interfaceC4681b instanceof C14231a) {
                        c14231a = (C14231a) interfaceC4681b;
                        int i10 = c14231a.f42501A;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14231a.f42501A = i10 - Integer.MIN_VALUE;
                        } else {
                            c14231a = new C14231a(interfaceC4681b);
                        }
                    } else {
                        c14231a = new C14231a(interfaceC4681b);
                    }
                    Object obj = c14231a.f42507y;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14231a.f42501A;
                    try {
                        if (i11 == 0) {
                            C13947o.m52701b(obj);
                            interfaceC7383a = this.f42497a;
                            C7279y c7279y2 = this.f42498b;
                            C7250c0<T> c7250c2 = this.f42499c;
                            c11614k = this.f42500d;
                            c14231a.f42502t = function2;
                            c14231a.f42503u = interfaceC7383a;
                            c14231a.f42504v = c7279y2;
                            c14231a.f42505w = c7250c2;
                            c14231a.f42506x = c11614k;
                            c14231a.f42501A = 1;
                            if (interfaceC7383a.mo221d(null, c14231a) != objM24843e) {
                                c7279y = c7279y2;
                                c7250c0 = c7250c2;
                            }
                            return objM24843e;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                t8 = (T) c14231a.f42504v;
                                c7250c1 = (C7250c0) c14231a.f42503u;
                                interfaceC7383a2 = (InterfaceC7383a) c14231a.f42502t;
                                try {
                                    C13947o.m52701b(obj);
                                    c7250c1.f28156a = t8;
                                    c7250c0 = c7250c1;
                                    T t10 = c7250c0.f28156a;
                                    interfaceC7383a2.mo223f(null);
                                    return t10;
                                } catch (Throwable th2) {
                                    th = th2;
                                    interfaceC7383a2.mo223f(null);
                                    throw th;
                                }
                            }
                            C11614k c11614k3 = (C11614k) c14231a.f42504v;
                            c7250c0 = (C7250c0) c14231a.f42503u;
                            interfaceC7383a3 = (InterfaceC7383a) c14231a.f42502t;
                            try {
                                C13947o.m52701b(obj);
                                c11614k2 = c11614k3;
                                if (!Intrinsics.m30301c(obj, c7250c0.f28156a)) {
                                    c14231a.f42502t = interfaceC7383a3;
                                    c14231a.f42503u = c7250c0;
                                    c14231a.f42504v = obj;
                                    c14231a.f42501A = 3;
                                    if (c11614k2.m45064B(obj, false, c14231a) != objM24843e) {
                                        t8 = (T) obj;
                                        c7250c1 = c7250c0;
                                        interfaceC7383a2 = interfaceC7383a3;
                                        c7250c1.f28156a = t8;
                                        c7250c0 = c7250c1;
                                    }
                                    return objM24843e;
                                }
                                interfaceC7383a2 = interfaceC7383a3;
                                T t11 = c7250c0.f28156a;
                                interfaceC7383a2.mo223f(null);
                                return t11;
                            } catch (Throwable th3) {
                                th = th3;
                                interfaceC7383a2 = interfaceC7383a3;
                                interfaceC7383a2.mo223f(null);
                                throw th;
                            }
                        }
                        C11614k c11614k4 = (C11614k) c14231a.f42506x;
                        c7250c0 = (C7250c0) c14231a.f42505w;
                        c7279y = (C7279y) c14231a.f42504v;
                        InterfaceC7383a interfaceC7383a4 = (InterfaceC7383a) c14231a.f42503u;
                        Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function3 = (Function2) c14231a.f42502t;
                        C13947o.m52701b(obj);
                        c11614k = c11614k4;
                        function2 = function3;
                        interfaceC7383a = interfaceC7383a4;
                        if (c7279y.f28176a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        T t12 = c7250c0.f28156a;
                        c14231a.f42502t = interfaceC7383a;
                        c14231a.f42503u = c7250c0;
                        c14231a.f42504v = c11614k;
                        c14231a.f42505w = null;
                        c14231a.f42506x = null;
                        c14231a.f42501A = 2;
                        Object objInvoke = function2.invoke(t12, c14231a);
                        if (objInvoke != objM24843e) {
                            interfaceC7383a3 = interfaceC7383a;
                            obj = objInvoke;
                            c11614k2 = c11614k;
                            if (!Intrinsics.m30301c(obj, c7250c0.f28156a)) {
                                c14231a.f42502t = interfaceC7383a3;
                                c14231a.f42503u = c7250c0;
                                c14231a.f42504v = obj;
                                c14231a.f42501A = 3;
                                if (c11614k2.m45064B(obj, false, c14231a) != objM24843e) {
                                    t8 = (T) obj;
                                    c7250c1 = c7250c0;
                                    interfaceC7383a2 = interfaceC7383a3;
                                    c7250c1.f28156a = t8;
                                    c7250c0 = c7250c1;
                                }
                            } else {
                                interfaceC7383a2 = interfaceC7383a3;
                            }
                            T t13 = c7250c0.f28156a;
                            interfaceC7383a2.mo223f(null);
                            return t13;
                        }
                        return objM24843e;
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC7383a2 = interfaceC7383a;
                        interfaceC7383a2.mo223f(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14230b(C11614k<T> c11614k, C11614k<T>.b bVar, InterfaceC4681b<? super C14230b> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f42488A = c11614k;
                this.f42489B = bVar;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
                return new C14230b(this.f42488A, this.f42489B, interfaceC4681b);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws C11600d, IllegalAccessException, InvocationTargetException {
                InterfaceC7383a interfaceC7383aM30891b;
                C7279y c7279y;
                C7250c0 c7250c0;
                C7250c0 c7250c1;
                C7279y c7279y2;
                InterfaceC7383a interfaceC7383a;
                Iterator<T> it;
                InterfaceC7383a interfaceC7383a2;
                C7279y c7279y3;
                C7250c0 c7250c2;
                a aVar;
                C7250c0 c7250c3;
                Function2 function2;
                Object obj2;
                int iHashCode;
                int i10;
                Object objM24843e = C5447c.m24843e();
                int i11 = this.f42496z;
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    interfaceC7383aM30891b = C7389g.m30891b(false, 1, null);
                    c7279y = new C7279y();
                    c7250c0 = new C7250c0();
                    C11614k<T> c11614k = this.f42488A;
                    this.f42490t = interfaceC7383aM30891b;
                    this.f42491u = c7279y;
                    this.f42492v = c7250c0;
                    this.f42493w = c7250c0;
                    this.f42496z = 1;
                    obj = c11614k.m45074y(true, this);
                    if (obj != objM24843e) {
                        c7250c1 = c7250c0;
                    }
                    return objM24843e;
                }
                if (i11 == 1) {
                    c7250c0 = (C7250c0) this.f42493w;
                    c7250c1 = (C7250c0) this.f42492v;
                    c7279y = (C7279y) this.f42491u;
                    interfaceC7383aM30891b = (InterfaceC7383a) this.f42490t;
                    C13947o.m52701b(obj);
                } else {
                    if (i11 == 2) {
                        it = (Iterator) this.f42494x;
                        aVar = (a) this.f42493w;
                        c7250c2 = (C7250c0) this.f42492v;
                        c7279y3 = (C7279y) this.f42491u;
                        interfaceC7383a2 = (InterfaceC7383a) this.f42490t;
                        C13947o.m52701b(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f42490t = interfaceC7383a2;
                            this.f42491u = c7279y3;
                            this.f42492v = c7250c2;
                            this.f42493w = aVar;
                            this.f42494x = it;
                            this.f42496z = 2;
                            if (function2.invoke(aVar, this) == objM24843e) {
                                return objM24843e;
                            }
                        }
                        c7250c1 = c7250c2;
                        c7279y2 = c7279y3;
                        interfaceC7383a = interfaceC7383a2;
                        this.f42489B.initTasks = null;
                        this.f42490t = c7279y2;
                        this.f42491u = c7250c1;
                        this.f42492v = interfaceC7383a;
                        this.f42493w = null;
                        this.f42494x = null;
                        this.f42496z = 3;
                        if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                            c7250c3 = c7250c1;
                            c7279y2.f28176a = true;
                            Unit unit = Unit.f28062a;
                            interfaceC7383a.mo223f(null);
                            obj2 = c7250c3.f28156a;
                            if (obj2 != null) {
                            }
                            InterfaceC11624t interfaceC11624tM45067r = this.f42488A.m45067r();
                            this.f42490t = obj2;
                            this.f42491u = null;
                            this.f42492v = null;
                            this.f42495y = iHashCode;
                            this.f42496z = 4;
                            obj = interfaceC11624tM45067r.mo45019a(this);
                            if (obj != objM24843e) {
                                i10 = iHashCode;
                            }
                        }
                        return objM24843e;
                    }
                    if (i11 == 3) {
                        interfaceC7383a = (InterfaceC7383a) this.f42492v;
                        c7250c3 = (C7250c0) this.f42491u;
                        c7279y2 = (C7279y) this.f42490t;
                        C13947o.m52701b(obj);
                        try {
                            c7279y2.f28176a = true;
                            Unit unit2 = Unit.f28062a;
                            interfaceC7383a.mo223f(null);
                            obj2 = c7250c3.f28156a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            InterfaceC11624t interfaceC11624tM45067r2 = this.f42488A.m45067r();
                            this.f42490t = obj2;
                            this.f42491u = null;
                            this.f42492v = null;
                            this.f42495y = iHashCode;
                            this.f42496z = 4;
                            obj = interfaceC11624tM45067r2.mo45019a(this);
                            if (obj != objM24843e) {
                                i10 = iHashCode;
                            }
                            return objM24843e;
                        } catch (Throwable th2) {
                            interfaceC7383a.mo223f(null);
                            throw th2;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f42495y;
                    obj2 = this.f42490t;
                    C13947o.m52701b(obj);
                }
                return new C11604f(obj2, i10, ((Number) obj).intValue());
                c7250c0.f28156a = (T) ((C11604f) obj).m45029c();
                a aVar2 = new a(interfaceC7383aM30891b, c7279y, c7250c1, this.f42488A);
                List list = this.f42489B.initTasks;
                if (list != null) {
                    it = list.iterator();
                    interfaceC7383a2 = interfaceC7383aM30891b;
                    c7279y3 = c7279y;
                    c7250c2 = c7250c1;
                    aVar = aVar2;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f42490t = interfaceC7383a2;
                        this.f42491u = c7279y3;
                        this.f42492v = c7250c2;
                        this.f42493w = aVar;
                        this.f42494x = it;
                        this.f42496z = 2;
                        if (function2.invoke(aVar, this) == objM24843e) {
                            return objM24843e;
                        }
                    }
                    c7250c1 = c7250c2;
                    c7279y2 = c7279y3;
                    interfaceC7383a = interfaceC7383a2;
                } else {
                    c7279y2 = c7279y;
                    interfaceC7383a = interfaceC7383aM30891b;
                }
                this.f42489B.initTasks = null;
                this.f42490t = c7279y2;
                this.f42491u = c7250c1;
                this.f42492v = interfaceC7383a;
                this.f42493w = null;
                this.f42494x = null;
                this.f42496z = 3;
                if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                    c7250c3 = c7250c1;
                    c7279y2.f28176a = true;
                    Unit unit3 = Unit.f28062a;
                    interfaceC7383a.mo223f(null);
                    obj2 = c7250c3.f28156a;
                    if (obj2 != null) {
                    }
                    InterfaceC11624t interfaceC11624tM45067r3 = this.f42488A.m45067r();
                    this.f42490t = obj2;
                    this.f42491u = null;
                    this.f42492v = null;
                    this.f42495y = iHashCode;
                    this.f42496z = 4;
                    obj = interfaceC11624tM45067r3.mo45019a(this);
                    if (obj != objM24843e) {
                        i10 = iHashCode;
                        return new C11604f(obj2, i10, ((Number) obj).intValue());
                    }
                }
                return objM24843e;
            }

            @Override // p638kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@Nullable InterfaceC4681b<? super C11604f<T>> interfaceC4681b) {
                return ((C14230b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public b(@NotNull C11614k c11614k, List<? extends Function2<? super InterfaceC11623s<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object>> initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.f42483d = c11614k;
            this.initTasks = CollectionsKt.m30014M0(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p468u3.AbstractC11630z
        @Nullable
        /* JADX INFO: renamed from: b */
        public Object mo45078b(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws C11600d, IllegalAccessException, InvocationTargetException {
            a aVar;
            b bVar;
            C11604f c11604f;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f42487w;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f42487w = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object objM45074y = aVar.f42485u;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f42487w;
            if (i11 == 0) {
                C13947o.m52701b(objM45074y);
                List<? extends Function2<? super InterfaceC11623s<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.isEmpty()) {
                        C11614k<T> c11614k = this.f42483d;
                        aVar.f42484t = this;
                        aVar.f42487w = 1;
                        objM45074y = c11614k.m45074y(false, aVar);
                        if (objM45074y != objM24843e) {
                            bVar = this;
                            c11604f = (C11604f) objM45074y;
                        }
                    } else {
                        InterfaceC11624t interfaceC11624tM45067r = this.f42483d.m45067r();
                        C14230b c14230b = new C14230b(this.f42483d, this, null);
                        aVar.f42484t = this;
                        aVar.f42487w = 2;
                        objM45074y = interfaceC11624tM45067r.mo45023e(c14230b, aVar);
                        if (objM45074y != objM24843e) {
                            bVar = this;
                            c11604f = (C11604f) objM45074y;
                        }
                    }
                } else {
                    C11614k<T> c11614k2 = this.f42483d;
                    aVar.f42484t = this;
                    aVar.f42487w = 1;
                    objM45074y = c11614k2.m45074y(false, aVar);
                    if (objM45074y != objM24843e) {
                        bVar = this;
                        c11604f = (C11604f) objM45074y;
                    }
                }
                return objM24843e;
            }
            if (i11 == 1) {
                bVar = (b) aVar.f42484t;
                C13947o.m52701b(objM45074y);
                c11604f = (C11604f) objM45074y;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.f42484t;
                C13947o.m52701b(objM45074y);
                c11604f = (C11604f) objM45074y;
            }
            bVar.f42483d.inMemoryCache.m45102c(c11604f);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: u3.k$c */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"T", "Lu3/t;", "b", "()Lu3/t;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class c extends AbstractC7267m implements Function0<InterfaceC11624t> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C11614k<T> f42509i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C11614k<T> c11614k) {
            super(0);
            this.f42509i = c11614k;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC11624t invoke() {
            return this.f42509i.m45068s().getCoordinator();
        }
    }

    /* JADX INFO: renamed from: u3.k$d */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", "Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1", m26366f = "DataStoreImpl.kt", m26367l = {72, 74, MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super T>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42510t;

        /* JADX INFO: renamed from: u */
        public int f42511u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42512v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42513w;

        /* JADX INFO: renamed from: u3.k$d$a */
        @Metadata(m29991d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Ldv/i;", "Lu3/d0;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1$1", m26366f = "DataStoreImpl.kt", m26367l = {MlKitException.MODEL_HASH_MISMATCH}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC3922i<? super AbstractC11601d0<T>>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42514t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C11614k<T> f42515u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C11614k<T> c11614k, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42515u = c11614k;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f42515u, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f42514t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11614k<T> c11614k = this.f42515u;
                    this.f42514t = 1;
                    if (c11614k.m45070u(this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC3922i<? super AbstractC11601d0<T>> interfaceC3922i, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: u3.k$d$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lu3/d0;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/d0;)Z"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1$2", m26366f = "DataStoreImpl.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<AbstractC11601d0<T>, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42516t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f42517u;

            public b(InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                b bVar = new b(interfaceC4681b);
                bVar.f42517u = obj;
                return bVar;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                C5447c.m24843e();
                if (this.f42516t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(!(((AbstractC11601d0) this.f42517u) instanceof C11622r));
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull AbstractC11601d0<T> abstractC11601d0, @Nullable InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((b) create(abstractC11601d0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: u3.k$d$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lu3/d0;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/d0;)Z"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1$3", m26366f = "DataStoreImpl.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<AbstractC11601d0<T>, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42518t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f42519u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ AbstractC11601d0<T> f42520v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC11601d0<T> abstractC11601d0, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42520v = abstractC11601d0;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                c cVar = new c(this.f42520v, interfaceC4681b);
                cVar.f42519u = obj;
                return cVar;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                C5447c.m24843e();
                if (this.f42518t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                AbstractC11601d0 abstractC11601d0 = (AbstractC11601d0) this.f42519u;
                return C6005b.m26361a((abstractC11601d0 instanceof C11604f) && abstractC11601d0.getVersion() <= this.f42520v.getVersion());
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull AbstractC11601d0<T> abstractC11601d0, @Nullable InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((c) create(abstractC11601d0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: u3.k$d$d, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"T", "Ldv/i;", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1$5", m26366f = "DataStoreImpl.kt", m26367l = {116}, m26368m = "invokeSuspend")
        public static final class C14232d extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super T>, Throwable, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42521t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C11614k<T> f42522u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14232d(C11614k<T> c11614k, InterfaceC4681b<? super C14232d> interfaceC4681b) {
                super(3, interfaceC4681b);
                this.f42522u = c11614k;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f42521t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11614k<T> c11614k = this.f42522u;
                    this.f42521t = 1;
                    if (c11614k.m45065p(this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }

            @Override // p369pu.InterfaceC10125n
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @Nullable Throwable th2, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                return new C14232d(this.f42522u, interfaceC4681b).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: u3.k$d$e */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
        public static final class e implements InterfaceC3920h<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f42523a;

            /* JADX INFO: renamed from: u3.k$d$e$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "R", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "<anonymous>"}, m29993k = 3, m29994mv = {1, 8, 0})
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f42524a;

                /* JADX INFO: renamed from: u3.k$d$e$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", m26366f = "DataStoreImpl.kt", m26367l = {223}, m26368m = "emit")
                public static final class C14233a extends AbstractC6007d {

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f42525t;

                    /* JADX INFO: renamed from: u */
                    public int f42526u;

                    public C14233a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f42525t = obj;
                        this.f42526u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i) {
                    this.f42524a = interfaceC3922i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p087dv.InterfaceC3922i
                @Nullable
                public final Object emit(Object obj, @NotNull InterfaceC4681b interfaceC4681b) throws Throwable {
                    C14233a c14233a;
                    if (interfaceC4681b instanceof C14233a) {
                        c14233a = (C14233a) interfaceC4681b;
                        int i10 = c14233a.f42526u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14233a.f42526u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14233a = new C14233a(interfaceC4681b);
                        }
                    } else {
                        c14233a = new C14233a(interfaceC4681b);
                    }
                    Object obj2 = c14233a.f42525t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14233a.f42526u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f42524a;
                        AbstractC11601d0 abstractC11601d0 = (AbstractC11601d0) obj;
                        if (abstractC11601d0 instanceof C11628x) {
                            throw ((C11628x) abstractC11601d0).getReadException();
                        }
                        if (!(abstractC11601d0 instanceof C11604f)) {
                            if (abstractC11601d0 instanceof C11622r ? true : abstractC11601d0 instanceof C11609h0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new C13944l();
                        }
                        Object objM45029c = ((C11604f) abstractC11601d0).m45029c();
                        c14233a.f42526u = 1;
                        if (interfaceC3922i.emit(objM45029c, c14233a) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public e(InterfaceC3920h interfaceC3920h) {
                this.f42523a = interfaceC3920h;
            }

            @Override // p087dv.InterfaceC3920h
            @Nullable
            public Object collect(@NotNull InterfaceC3922i interfaceC3922i, @NotNull InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f42523a.collect(new a(interfaceC3922i), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C11614k<T> c11614k, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42513w = c11614k;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f42513w, interfaceC4681b);
            dVar.f42512v = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (p087dv.C3924j.m20016q(r1, r9, r8) == r0) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [dv.i, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [dv.i] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v5 */
        @Override // gu.AbstractC6004a
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            ?? r10;
            AbstractC11601d0 abstractC11601d0;
            ?? r11;
            AbstractC11601d0 abstractC11601d1;
            ?? r12;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42511u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f42512v;
                C11614k<T> c11614k = this.f42513w;
                this.f42512v = interfaceC3922i;
                this.f42511u = 1;
                Object objM45075z = c11614k.m45075z(false, this);
                if (objM45075z != objM24843e) {
                    r10 = interfaceC3922i;
                    obj = objM45075z;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                InterfaceC3922i interfaceC3922i2 = (InterfaceC3922i) this.f42512v;
                C13947o.m52701b(obj);
                r10 = interfaceC3922i2;
            } else if (i10 == 2) {
                abstractC11601d1 = (AbstractC11601d0) this.f42510t;
                InterfaceC3922i interfaceC3922i3 = (InterfaceC3922i) this.f42512v;
                C13947o.m52701b(obj);
                r11 = interfaceC3922i3;
                abstractC11601d0 = abstractC11601d1;
                r12 = r11;
                InterfaceC3920h interfaceC3920hM19982D = C3924j.m19982D(new e(C3924j.m20014o(C3924j.m19993O(C3924j.m19984F(this.f42513w.inMemoryCache.m45101b(), new a(this.f42513w, null)), new b(null)), new c(abstractC11601d0, null))), new C14232d(this.f42513w, null));
                this.f42512v = null;
                this.f42510t = null;
                this.f42511u = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            abstractC11601d0 = (AbstractC11601d0) obj;
            if (abstractC11601d0 instanceof C11604f) {
                Object objM45029c = ((C11604f) abstractC11601d0).m45029c();
                this.f42512v = r10;
                this.f42510t = abstractC11601d0;
                this.f42511u = 2;
                if (r10.emit(objM45029c, this) != objM24843e) {
                    r11 = r10;
                    abstractC11601d1 = abstractC11601d0;
                    abstractC11601d0 = abstractC11601d1;
                    r12 = r11;
                    InterfaceC3920h interfaceC3920hM19982D2 = C3924j.m19982D(new e(C3924j.m20014o(C3924j.m19993O(C3924j.m19984F(this.f42513w.inMemoryCache.m45101b(), new a(this.f42513w, null)), new b(null)), new c(abstractC11601d0, null))), new C14232d(this.f42513w, null));
                    this.f42512v = null;
                    this.f42510t = null;
                    this.f42511u = 3;
                }
            } else {
                if (abstractC11601d0 instanceof C11609h0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (abstractC11601d0 instanceof C11628x) {
                    throw ((C11628x) abstractC11601d0).getReadException();
                }
                r12 = r10;
                if (abstractC11601d0 instanceof C11622r) {
                    return Unit.f28062a;
                }
                InterfaceC3920h interfaceC3920hM19982D3 = C3924j.m19982D(new e(C3924j.m20014o(C3924j.m19993O(C3924j.m19984F(this.f42513w.inMemoryCache.m45101b(), new a(this.f42513w, null)), new b(null)), new c(abstractC11601d0, null))), new C14232d(this.f42513w, null));
                this.f42512v = null;
                this.f42510t = null;
                this.f42511u = 3;
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$e */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {544}, m26368m = "decrementCollector")
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42528t;

        /* JADX INFO: renamed from: u */
        public Object f42529u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42530v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42531w;

        /* JADX INFO: renamed from: x */
        public int f42532x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C11614k<T> c11614k, InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42531w = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42530v = obj;
            this.f42532x |= Integer.MIN_VALUE;
            return this.f42531w.m45065p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: u3.k$f */
    @Metadata(m29991d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, m29992d2 = {"<anonymous>", "R", "T"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", m26366f = "DataStoreImpl.kt", m26367l = {416}, m26368m = "invokeSuspend")
    public static final class f<R> extends AbstractC6016m implements Function1<InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42533t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<InterfaceC4681b<? super R>, Object> f42534u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42534u = function1;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f42534u, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42533t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            Function1<InterfaceC4681b<? super R>, Object> function1 = this.f42534u;
            this.f42533t = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable InterfaceC4681b<? super R> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$g */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {237, 243, 246}, m26368m = "handleUpdate")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42535t;

        /* JADX INFO: renamed from: u */
        public Object f42536u;

        /* JADX INFO: renamed from: v */
        public Object f42537v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f42538w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11614k<T> f42539x;

        /* JADX INFO: renamed from: y */
        public int f42540y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C11614k<T> c11614k, InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42539x = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42538w = obj;
            this.f42540y |= Integer.MIN_VALUE;
            return this.f42539x.m45069t(null, this);
        }
    }

    /* JADX INFO: renamed from: u3.k$h */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {544}, m26368m = "incrementCollector")
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42541t;

        /* JADX INFO: renamed from: u */
        public Object f42542u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42543v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42544w;

        /* JADX INFO: renamed from: x */
        public int f42545x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C11614k<T> c11614k, InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42544w = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42543v = obj;
            this.f42545x |= Integer.MIN_VALUE;
            return this.f42544w.m45070u(this);
        }
    }

    /* JADX INFO: renamed from: u3.k$i */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", m26366f = "DataStoreImpl.kt", m26367l = {134, 135}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42546t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C11614k<T> f42547u;

        /* JADX INFO: renamed from: u3.k$i$a */
        @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", BuildConfig.FLAVOR, "it", "b", "(Lkotlin/Unit;Leu/b;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11614k<T> f42548a;

            public a(C11614k<T> c11614k) {
                this.f42548a = c11614k;
            }

            @Override // p087dv.InterfaceC3922i
            @Nullable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Unit unit, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objM45072w;
                return ((this.f42548a.inMemoryCache.m45100a() instanceof C11622r) || (objM45072w = this.f42548a.m45072w(true, interfaceC4681b)) != C5447c.m24843e()) ? Unit.f28062a : objM45072w;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C11614k<T> c11614k, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42547u = c11614k;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f42547u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42546t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                b bVar = this.f42547u.readAndInit;
                this.f42546t = 1;
                if (bVar.m45125a(this) != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            InterfaceC3920h interfaceC3920hM20010k = C3924j.m20010k(this.f42547u.m45067r().mo45020b());
            a aVar = new a(this.f42547u);
            this.f42546t = 2;
        }
    }

    /* JADX INFO: renamed from: u3.k$j */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {264, 266}, m26368m = "readAndInitOrPropagateAndThrowFailure")
    public static final class j extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42549t;

        /* JADX INFO: renamed from: u */
        public int f42550u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42551v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42552w;

        /* JADX INFO: renamed from: x */
        public int f42553x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C11614k<T> c11614k, InterfaceC4681b<? super j> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42552w = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42551v = obj;
            this.f42553x |= Integer.MIN_VALUE;
            return this.f42552w.m45071v(this);
        }
    }

    /* JADX INFO: renamed from: u3.k$k */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {287, 296, 304}, m26368m = "readDataAndUpdateCache")
    public static final class k extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42554t;

        /* JADX INFO: renamed from: u */
        public Object f42555u;

        /* JADX INFO: renamed from: v */
        public boolean f42556v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f42557w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11614k<T> f42558x;

        /* JADX INFO: renamed from: y */
        public int f42559y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C11614k<T> c11614k, InterfaceC4681b<? super k> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42558x = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42557w = obj;
            this.f42559y |= Integer.MIN_VALUE;
            return this.f42558x.m45072w(false, this);
        }
    }

    /* JADX INFO: renamed from: u3.k$l */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lkotlin/Pair;", "Lu3/d0;", BuildConfig.FLAVOR, "<anonymous>", "()Lkotlin/Pair;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", m26366f = "DataStoreImpl.kt", m26367l = {298, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m26368m = "invokeSuspend")
    public static final class l extends AbstractC6016m implements Function1<InterfaceC4681b<? super Pair<? extends AbstractC11601d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42560t;

        /* JADX INFO: renamed from: u */
        public int f42561u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11614k<T> f42562v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C11614k<T> c11614k, InterfaceC4681b<? super l> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42562v = c11614k;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new l(this.f42562v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            AbstractC11601d0 c11628x;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42561u;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11614k<T> c11614k = this.f42562v;
                    this.f42561u = 1;
                    obj = c11614k.m45074y(true, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th2 = (Throwable) this.f42560t;
                        C13947o.m52701b(obj);
                        c11628x = new C11628x(th2, ((Number) obj).intValue());
                        return C13951s.m52708a(c11628x, C6005b.m26361a(true));
                    }
                    C13947o.m52701b(obj);
                }
                c11628x = (AbstractC11601d0) obj;
            } catch (Throwable th3) {
                InterfaceC11624t interfaceC11624tM45067r = this.f42562v.m45067r();
                this.f42560t = th3;
                this.f42561u = 2;
                Object objMo45019a = interfaceC11624tM45067r.mo45019a(this);
                if (objMo45019a != objM24843e) {
                    th2 = th3;
                    obj = objMo45019a;
                }
                return objM24843e;
            }
            return C13951s.m52708a(c11628x, C6005b.m26361a(true));
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable InterfaceC4681b<? super Pair<? extends AbstractC11601d0<T>, Boolean>> interfaceC4681b) {
            return ((l) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$m */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"T", BuildConfig.FLAVOR, "locked", "Lkotlin/Pair;", "Lu3/d0;", "<anonymous>", "(Z)Lkotlin/Pair;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", m26366f = "DataStoreImpl.kt", m26367l = {306, 309}, m26368m = "invokeSuspend")
    public static final class m extends AbstractC6016m implements Function2<Boolean, InterfaceC4681b<? super Pair<? extends AbstractC11601d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42563t;

        /* JADX INFO: renamed from: u */
        public int f42564u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ boolean f42565v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42566w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ int f42567x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C11614k<T> c11614k, int i10, InterfaceC4681b<? super m> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42566w = c11614k;
            this.f42567x = i10;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            m mVar = new m(this.f42566w, this.f42567x, interfaceC4681b);
            mVar.f42565v = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return m45090m(bool.booleanValue(), (InterfaceC4681b) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            int iIntValue;
            ?? r10;
            ?? r11;
            AbstractC11601d0 abstractC11601d0;
            ?? r12;
            Object objM24843e = C5447c.m24843e();
            ?? r13 = this.f42564u;
            try {
                if (r13 == 0) {
                    C13947o.m52701b(obj);
                    boolean z10 = this.f42565v;
                    C11614k<T> c11614k = this.f42566w;
                    this.f42565v = z10;
                    this.f42564u = 1;
                    obj = c11614k.m45074y(z10, this);
                    r13 = z10;
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (r13 != 1) {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z11 = this.f42565v;
                        th2 = (Throwable) this.f42563t;
                        C13947o.m52701b(obj);
                        r11 = z11;
                        iIntValue = ((Number) obj).intValue();
                        r10 = r11;
                        C11628x c11628x = new C11628x(th2, iIntValue);
                        r12 = r10;
                        abstractC11601d0 = c11628x;
                        return C13951s.m52708a(abstractC11601d0, C6005b.m26361a(r12));
                    }
                    boolean z12 = this.f42565v;
                    C13947o.m52701b(obj);
                    r13 = z12;
                }
                abstractC11601d0 = (AbstractC11601d0) obj;
                r12 = r13;
            } catch (Throwable th3) {
                if (r13 != 0) {
                    InterfaceC11624t interfaceC11624tM45067r = this.f42566w.m45067r();
                    this.f42563t = th3;
                    this.f42565v = r13;
                    this.f42564u = 2;
                    Object objMo45019a = interfaceC11624tM45067r.mo45019a(this);
                    if (objMo45019a != objM24843e) {
                        r11 = r13;
                        th2 = th3;
                        obj = objMo45019a;
                    }
                    return objM24843e;
                }
                ?? r14 = r13;
                th2 = th3;
                iIntValue = this.f42567x;
                r10 = r14 == true ? 1 : 0;
            }
            return C13951s.m52708a(abstractC11601d0, C6005b.m26361a(r12));
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final Object m45090m(boolean z10, @Nullable InterfaceC4681b<? super Pair<? extends AbstractC11601d0<T>, Boolean>> interfaceC4681b) {
            return ((m) create(Boolean.valueOf(z10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$n */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {365, 366, 368, 369, 380, 384}, m26368m = "readDataOrHandleCorruption")
    public static final class n extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ C11614k<T> f42568A;

        /* JADX INFO: renamed from: B */
        public int f42569B;

        /* JADX INFO: renamed from: t */
        public Object f42570t;

        /* JADX INFO: renamed from: u */
        public Object f42571u;

        /* JADX INFO: renamed from: v */
        public Object f42572v;

        /* JADX INFO: renamed from: w */
        public Object f42573w;

        /* JADX INFO: renamed from: x */
        public boolean f42574x;

        /* JADX INFO: renamed from: y */
        public int f42575y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f42576z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C11614k<T> c11614k, InterfaceC4681b<? super n> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42568A = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42576z = obj;
            this.f42569B |= Integer.MIN_VALUE;
            return this.f42568A.m45074y(false, this);
        }
    }

    /* JADX INFO: renamed from: u3.k$o */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", BuildConfig.FLAVOR, "locked", "Lu3/f;", "<anonymous>", "(Z)Lu3/f;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", m26366f = "DataStoreImpl.kt", m26367l = {370, 371}, m26368m = "invokeSuspend")
    public static final class o extends AbstractC6016m implements Function2<Boolean, InterfaceC4681b<? super C11604f<T>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42577t;

        /* JADX INFO: renamed from: u */
        public int f42578u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ boolean f42579v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42580w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ int f42581x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C11614k<T> c11614k, int i10, InterfaceC4681b<? super o> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42580w = c11614k;
            this.f42581x = i10;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            o oVar = new o(this.f42580w, this.f42581x, interfaceC4681b);
            oVar.f42579v = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return m45091m(bool.booleanValue(), (InterfaceC4681b) obj);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42578u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                z10 = this.f42579v;
                C11614k<T> c11614k = this.f42580w;
                this.f42579v = z10;
                this.f42578u = 1;
                obj = c11614k.m45073x(this);
                if (obj != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                z10 = this.f42579v;
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f42577t;
                C13947o.m52701b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C11604f(obj2, iHashCode, iIntValue);
            if (z10) {
                InterfaceC11624t interfaceC11624tM45067r = this.f42580w.m45067r();
                this.f42577t = obj;
                this.f42578u = 2;
                Object objMo45019a = interfaceC11624tM45067r.mo45019a(this);
                if (objMo45019a != objM24843e) {
                    obj2 = obj;
                    obj = objMo45019a;
                    iIntValue = ((Number) obj).intValue();
                }
                return objM24843e;
            }
            obj2 = obj;
            iIntValue = this.f42581x;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C11604f(obj2, iHashCode, iIntValue);
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final Object m45091m(boolean z10, @Nullable InterfaceC4681b<? super C11604f<T>> interfaceC4681b) {
            return ((o) create(Boolean.valueOf(z10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$p */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "T"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", m26366f = "DataStoreImpl.kt", m26367l = {387, 388, 390}, m26368m = "invokeSuspend")
    public static final class p extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42582t;

        /* JADX INFO: renamed from: u */
        public int f42583u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7250c0<T> f42584v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11614k<T> f42585w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C7246a0 f42586x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C7250c0<T> c7250c0, C11614k<T> c11614k, C7246a0 c7246a0, InterfaceC4681b<? super p> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42584v = c7250c0;
            this.f42585w = c11614k;
            this.f42586x = c7246a0;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new p(this.f42584v, this.f42585w, this.f42586x, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C7246a0 c7246a0;
            C7250c0<T> c7250c0;
            C7246a0 c7246a1;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42583u;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    c7250c0 = this.f42584v;
                    C11614k<T> c11614k = this.f42585w;
                    this.f42582t = c7250c0;
                    this.f42583u = 1;
                    obj = (T) c11614k.m45073x(this);
                    if (obj == objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    c7250c0 = (C7250c0) this.f42582t;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c7246a0 = (C7246a0) this.f42582t;
                        C13947o.m52701b(obj);
                        c7246a0.f28152a = ((Number) obj).intValue();
                        return Unit.f28062a;
                    }
                    c7246a1 = (C7246a0) this.f42582t;
                    C13947o.m52701b(obj);
                }
                c7246a1.f28152a = ((Number) obj).intValue();
                return Unit.f28062a;
                c7250c0.f28156a = (T) obj;
                c7246a1 = this.f42586x;
                InterfaceC11624t interfaceC11624tM45067r = this.f42585w.m45067r();
                this.f42582t = c7246a1;
                this.f42583u = 2;
                obj = (T) interfaceC11624tM45067r.mo45019a(this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
                c7246a1.f28152a = ((Number) obj).intValue();
            } catch (C11600d unused) {
                C7246a0 c7246a2 = this.f42586x;
                C11614k<T> c11614k2 = this.f42585w;
                T t8 = this.f42584v.f28156a;
                this.f42582t = c7246a2;
                this.f42583u = 3;
                Object objM45064B = c11614k2.m45064B(t8, true, this);
                if (objM45064B != objM24843e) {
                    c7246a0 = c7246a2;
                    obj = (T) objM45064B;
                }
                return objM24843e;
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((p) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$q */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", "Lav/p0;", "Lu3/d0;", "<anonymous>", "(Lav/p0;)Lu3/d0;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$readState$2", m26366f = "DataStoreImpl.kt", m26367l = {218, 226}, m26368m = "invokeSuspend")
    public static final class q extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC11601d0<T>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42587t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C11614k<T> f42588u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ boolean f42589v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C11614k<T> c11614k, boolean z10, InterfaceC4681b<? super q> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42588u = c11614k;
            this.f42589v = z10;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new q(this.f42588u, this.f42589v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super AbstractC11601d0<T>> interfaceC4681b) {
            return ((q) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        @Override // gu.AbstractC6004a
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42587t;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C13947o.m52701b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return (AbstractC11601d0) obj;
                }
                C13947o.m52701b(obj);
                if (this.f42588u.inMemoryCache.m45100a() instanceof C11622r) {
                    return this.f42588u.inMemoryCache.m45100a();
                }
                C11614k<T> c11614k = this.f42588u;
                this.f42587t = 1;
                if (c11614k.m45071v(this) != objM24843e) {
                }
                return objM24843e;
                C11614k<T> c11614k2 = this.f42588u;
                boolean z10 = this.f42589v;
                this.f42587t = 2;
                obj = c11614k2.m45072w(z10, this);
            } catch (Throwable th2) {
                return new C11628x(th2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: u3.k$r */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"T", "Lu3/f0;", "b", "()Lu3/f0;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class r extends AbstractC7267m implements Function0<InterfaceC11605f0<T>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C11614k<T> f42590i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C11614k<T> c11614k) {
            super(0);
            this.f42590i = c11614k;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC11605f0<T> invoke() {
            return this.f42590i.storage.mo45027a();
        }
    }

    /* JADX INFO: renamed from: u3.k$s */
    @Metadata(m29991d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, m29992d2 = {"<anonymous>", "T"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", m26366f = "DataStoreImpl.kt", m26367l = {330, 331, 337}, m26368m = "invokeSuspend")
    public static final class s extends AbstractC6016m implements Function1<InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42591t;

        /* JADX INFO: renamed from: u */
        public int f42592u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11614k<T> f42593v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ CoroutineContext f42594w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function2<T, InterfaceC4681b<? super T>, Object> f42595x;

        /* JADX INFO: renamed from: u3.k$s$a */
        @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", m26366f = "DataStoreImpl.kt", m26367l = {331}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42596t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Function2<T, InterfaceC4681b<? super T>, Object> f42597u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C11604f<T> f42598v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, C11604f<T> c11604f, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42597u = function2;
                this.f42598v = c11604f;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f42597u, this.f42598v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super T> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to u3.k$s$a for r3v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.AbstractC6004a
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = p140fu.C5447c.m24843e()
                    int r1 = r3.f42596t
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    p634zt.C13947o.m52701b(r4)
                    return r4
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    p634zt.C13947o.m52701b(r4)
                    kotlin.jvm.functions.Function2<T, eu.b<? super T>, java.lang.Object> r4 = r3.f42597u
                    u3.f<T> r1 = r3.f42598v
                    java.lang.Object r1 = r1.m45029c()
                    r3.f42596t = r2
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L2b
                    return r0
                L2b:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p468u3.C11614k.s.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(C11614k<T> c11614k, CoroutineContext coroutineContext, Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super s> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42593v = c11614k;
            this.f42594w = coroutineContext;
            this.f42595x = function2;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new s(this.f42593v, this.f42594w, this.f42595x, interfaceC4681b);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to u3.k$s for r8v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r8.f42592u
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r8.f42591t
                p634zt.C13947o.m52701b(r9)
                return r0
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1f:
                java.lang.Object r1 = r8.f42591t
                u3.f r1 = (p468u3.C11604f) r1
                p634zt.C13947o.m52701b(r9)
                goto L51
            L27:
                p634zt.C13947o.m52701b(r9)
                goto L39
            L2b:
                p634zt.C13947o.m52701b(r9)
                u3.k<T> r9 = r8.f42593v
                r8.f42592u = r4
                java.lang.Object r9 = p468u3.C11614k.m45061n(r9, r4, r8)
                if (r9 != r0) goto L39
                goto L6a
            L39:
                r1 = r9
                u3.f r1 = (p468u3.C11604f) r1
                kotlin.coroutines.CoroutineContext r9 = r8.f42594w
                u3.k$s$a r5 = new u3.k$s$a
                kotlin.jvm.functions.Function2<T, eu.b<? super T>, java.lang.Object> r6 = r8.f42595x
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.f42591t = r1
                r8.f42592u = r3
                java.lang.Object r9 = p019av.C0987i.m5707g(r9, r5, r8)
                if (r9 != r0) goto L51
                goto L6a
            L51:
                r1.m45028b()
                java.lang.Object r1 = r1.m45029c()
                boolean r1 = p638kotlin.jvm.internal.Intrinsics.m30301c(r1, r9)
                if (r1 != 0) goto L6b
                u3.k<T> r1 = r8.f42593v
                r8.f42591t = r9
                r8.f42592u = r2
                java.lang.Object r1 = r1.m45064B(r9, r4, r8)
                if (r1 != r0) goto L6b
            L6a:
                return r0
            L6b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: p468u3.C11614k.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable InterfaceC4681b<? super T> interfaceC4681b) {
            return ((s) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$t */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$updateData$2", m26366f = "DataStoreImpl.kt", m26367l = {169}, m26368m = "invokeSuspend")
    public static final class t extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42599t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42600u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11614k<T> f42601v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Function2<T, InterfaceC4681b<? super T>, Object> f42602w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(C11614k<T> c11614k, Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super t> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42601v = c11614k;
            this.f42602w = function2;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            t tVar = new t(this.f42601v, this.f42602w, interfaceC4681b);
            tVar.f42600u = obj;
            return tVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super T> interfaceC4681b) {
            return ((t) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42599t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f42600u;
            InterfaceC1052x interfaceC1052xM5961c = C1060z.m5961c(null, 1, null);
            this.f42601v.writeActor.m45017e(new AbstractC11627w.a(this.f42602w, interfaceC1052xM5961c, this.f42601v.inMemoryCache.m45100a(), interfaceC1021p0.getCoroutineContext()));
            this.f42599t = 1;
            Object objMo5954y = interfaceC1052xM5961c.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }
    }

    /* JADX INFO: renamed from: u3.k$u */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class u extends AbstractC7267m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C11614k<T> f42603i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(C11614k<T> c11614k) {
            super(1);
            this.f42603i = c11614k;
        }

        /* JADX INFO: renamed from: a */
        public final void m45095a(@Nullable Throwable th2) {
            if (th2 != null) {
                this.f42603i.inMemoryCache.m45102c(new C11622r(th2));
            }
            if (this.f42603i.storageConnectionDelegate.isInitialized()) {
                this.f42603i.m45068s().close();
            }
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m45095a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: u3.k$v */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"T", "Lu3/w$a;", "msg", BuildConfig.FLAVOR, "ex", BuildConfig.FLAVOR, "a", "(Lu3/w$a;Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class v extends AbstractC7267m implements Function2<AbstractC11627w.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public static final v f42604i = new v();

        public v() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m45096a(@NotNull AbstractC11627w.a<T> msg, @Nullable Throwable th2) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            InterfaceC1052x<T> interfaceC1052xM45120a = msg.m45120a();
            if (th2 == null) {
                th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC1052xM45120a.mo5955r(th2);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th2) {
            m45096a((AbstractC11627w.a) obj, th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: u3.k$w */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lu3/w$a;", "msg", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/w$a;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$writeActor$3", m26366f = "DataStoreImpl.kt", m26367l = {MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD}, m26368m = "invokeSuspend")
    public static final class w extends AbstractC6016m implements Function2<AbstractC11627w.a<T>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42605t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42606u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11614k<T> f42607v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(C11614k<T> c11614k, InterfaceC4681b<? super w> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42607v = c11614k;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            w wVar = new w(this.f42607v, interfaceC4681b);
            wVar.f42606u = obj;
            return wVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42605t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AbstractC11627w.a aVar = (AbstractC11627w.a) this.f42606u;
                C11614k<T> c11614k = this.f42607v;
                this.f42605t = 1;
                if (c11614k.m45069t(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC11627w.a<T> aVar, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((w) create(aVar, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u3.k$x */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl", m26366f = "DataStoreImpl.kt", m26367l = {348}, m26368m = "writeData$datastore_core_release")
    public static final class x extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42608t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42609u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11614k<T> f42610v;

        /* JADX INFO: renamed from: w */
        public int f42611w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(C11614k<T> c11614k, InterfaceC4681b<? super x> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42610v = c11614k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42609u = obj;
            this.f42611w |= Integer.MIN_VALUE;
            return this.f42610v.m45064B(null, false, this);
        }
    }

    /* JADX INFO: renamed from: u3.k$y */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", "Lu3/k0;", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/k0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.DataStoreImpl$writeData$2", m26366f = "DataStoreImpl.kt", m26367l = {352, 353}, m26368m = "invokeSuspend")
    public static final class y extends AbstractC6016m implements Function2<InterfaceC11615k0<T>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42612t;

        /* JADX INFO: renamed from: u */
        public int f42613u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42614v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C7246a0 f42615w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11614k<T> f42616x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ T f42617y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ boolean f42618z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(C7246a0 c7246a0, C11614k<T> c11614k, T t8, boolean z10, InterfaceC4681b<? super y> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42615w = c7246a0;
            this.f42616x = c11614k;
            this.f42617y = t8;
            this.f42618z = z10;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            y yVar = new y(this.f42615w, this.f42616x, this.f42617y, this.f42618z, interfaceC4681b);
            yVar.f42614v = obj;
            return yVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.mo45099e(r7, r6) == r0) goto L16;
         */
        @Override // gu.AbstractC6004a
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            C7246a0 c7246a0;
            InterfaceC11615k0 interfaceC11615k0;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42613u;
            if (i10 != 0) {
                if (i10 == 1) {
                    c7246a0 = (C7246a0) this.f42612t;
                    interfaceC11615k0 = (InterfaceC11615k0) this.f42614v;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                if (this.f42618z) {
                    C11616l c11616l = this.f42616x.inMemoryCache;
                    T t8 = this.f42617y;
                    c11616l.m45102c(new C11604f(t8, t8 != null ? t8.hashCode() : 0, this.f42615w.f28152a));
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            InterfaceC11615k0 interfaceC11615k1 = (InterfaceC11615k0) this.f42614v;
            c7246a0 = this.f42615w;
            InterfaceC11624t interfaceC11624tM45067r = this.f42616x.m45067r();
            this.f42614v = interfaceC11615k1;
            this.f42612t = c7246a0;
            this.f42613u = 1;
            Object objMo45022d = interfaceC11624tM45067r.mo45022d(this);
            if (objMo45022d != objM24843e) {
                interfaceC11615k0 = interfaceC11615k1;
                obj = objMo45022d;
            }
            return objM24843e;
            c7246a0.f28152a = ((Number) obj).intValue();
            T t10 = this.f42617y;
            this.f42614v = null;
            this.f42612t = null;
            this.f42613u = 2;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC11615k0<T> interfaceC11615k0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((y) create(interfaceC11615k0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C11614k(@NotNull InterfaceC11603e0<T> storage, @NotNull List<? extends Function2<? super InterfaceC11623s<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object>> initTasksList, @NotNull InterfaceC11602e<T> corruptionHandler, @NotNull InterfaceC1021p0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = C3924j.m20022w(new d(this, null));
        this.collectorMutex = C7389g.m30891b(false, 1, null);
        this.inMemoryCache = new C11616l<>();
        this.readAndInit = new b(this, initTasksList);
        this.storageConnectionDelegate = C13941i.m52686a(new r(this));
        this.coordinator = C13941i.m52686a(new c(this));
        this.writeActor = new C11597b0<>(scope, new u(this), v.f42604i, new w(this, null));
    }

    /* JADX INFO: renamed from: A */
    public final Object m45063A(Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, CoroutineContext coroutineContext, InterfaceC4681b<? super T> interfaceC4681b) {
        return m45067r().mo45023e(new s(this, coroutineContext, function2, null), interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: B */
    public final Object m45064B(T t8, boolean z10, @NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        x xVar;
        C7246a0 c7246a0;
        if (interfaceC4681b instanceof x) {
            xVar = (x) interfaceC4681b;
            int i10 = xVar.f42611w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f42611w = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, interfaceC4681b);
            }
        } else {
            xVar = new x(this, interfaceC4681b);
        }
        Object obj = xVar.f42609u;
        Object objM24843e = C5447c.m24843e();
        int i11 = xVar.f42611w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C7246a0 c7246a1 = new C7246a0();
            InterfaceC11605f0<T> interfaceC11605f0M45068s = m45068s();
            y yVar = new y(c7246a1, this, t8, z10, null);
            xVar.f42608t = c7246a1;
            xVar.f42611w = 1;
            if (interfaceC11605f0M45068s.mo45030b(yVar, xVar) == objM24843e) {
                return objM24843e;
            }
            c7246a0 = c7246a1;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7246a0 = (C7246a0) xVar.f42608t;
            C13947o.m52701b(obj);
        }
        return C6005b.m26363c(c7246a0.f28152a);
    }

    @Override // p468u3.InterfaceC11610i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45044a(@NotNull Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        C11613j0 c11613j0 = (C11613j0) interfaceC4681b.getContext().get(C11613j0.Companion.C14229a.f42468a);
        if (c11613j0 != null) {
            c11613j0.m45048a(this);
        }
        return C0987i.m5707g(new C11613j0(c11613j0, this), new t(this, function2, null), interfaceC4681b);
    }

    @Override // p468u3.InterfaceC11610i
    @NotNull
    public InterfaceC3920h<T> getData() {
        return this.data;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m45065p(InterfaceC4681b<? super Unit> interfaceC4681b) {
        e eVar;
        C11614k<T> c11614k;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f42532x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f42532x = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, interfaceC4681b);
            }
        } else {
            eVar = new e(this, interfaceC4681b);
        }
        Object obj = eVar.f42530v;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f42532x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.collectorMutex;
            eVar.f42528t = this;
            eVar.f42529u = interfaceC7383a2;
            eVar.f42532x = 1;
            if (interfaceC7383a2.mo221d(null, eVar) == objM24843e) {
                return objM24843e;
            }
            c11614k = this;
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) eVar.f42529u;
            c11614k = (C11614k) eVar.f42528t;
            C13947o.m52701b(obj);
        }
        try {
            int i12 = c11614k.collectorCounter - 1;
            c11614k.collectorCounter = i12;
            if (i12 == 0) {
                InterfaceC0965d2 interfaceC0965d2 = c11614k.collectorJob;
                if (interfaceC0965d2 != null) {
                    InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                }
                c11614k.collectorJob = null;
            }
            Unit unit = Unit.f28062a;
            return Unit.f28062a;
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }

    /* JADX INFO: renamed from: q */
    public final <R> Object m45066q(boolean z10, Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, InterfaceC4681b<? super R> interfaceC4681b) {
        return z10 ? function1.invoke(interfaceC4681b) : m45067r().mo45023e(new f(function1, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC11624t m45067r() {
        return (InterfaceC11624t) this.coordinator.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final InterfaceC11605f0<T> m45068s() {
        return this.storageConnectionDelegate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        if (r9 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, u3.k, u3.k<T>] */
    /* JADX WARN: Type inference failed for: r9v3, types: [av.x] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45069t(AbstractC11627w.a<T> aVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
        g gVar;
        Object objM52691b;
        ?? r10;
        InterfaceC1052x<T> interfaceC1052xM45120a;
        ?? r11;
        Object objM45063A;
        AbstractC11627w.a<T> aVar2;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f42540y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f42540y = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, interfaceC4681b);
            }
        } else {
            gVar = new g(this, interfaceC4681b);
        }
        Object obj = gVar.f42538w;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar.f42540y;
        boolean z10 = true;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        InterfaceC1052x<T> interfaceC1052x = (InterfaceC1052x) gVar.f42537v;
                        C11614k c11614k = (C11614k) gVar.f42536u;
                        AbstractC11627w.a<T> aVar3 = (AbstractC11627w.a) gVar.f42535t;
                        C13947o.m52701b(obj);
                        interfaceC1052xM45120a = interfaceC1052x;
                        r11 = c11614k;
                        aVar2 = aVar3;
                    } else if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                AbstractC11627w.a<T> aVar4 = (AbstractC11627w.a<T>) ((InterfaceC1052x) gVar.f42535t);
                C13947o.m52701b(obj);
                aVar = aVar4;
                objM52691b = C13946n.m52691b(obj);
                r10 = aVar;
                C1060z.m5962d(r10, objM52691b);
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            interfaceC1052xM45120a = aVar.m45120a();
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                AbstractC11601d0<T> abstractC11601d0M45100a = this.inMemoryCache.m45100a();
                if (abstractC11601d0M45100a instanceof C11604f) {
                    Function2<T, InterfaceC4681b<? super T>, Object> function2M45123d = aVar.m45123d();
                    CoroutineContext callerContext = aVar.getCallerContext();
                    gVar.f42535t = interfaceC1052xM45120a;
                    gVar.f42540y = 1;
                    objM45063A = m45063A(function2M45123d, callerContext, gVar);
                    if (objM45063A == objM24843e) {
                    }
                    InterfaceC1052x<T> interfaceC1052x2 = interfaceC1052xM45120a;
                    obj = objM45063A;
                    aVar = (AbstractC11627w.a<T>) interfaceC1052x2;
                    objM52691b = C13946n.m52691b(obj);
                    r10 = aVar;
                    C1060z.m5962d(r10, objM52691b);
                    return Unit.f28062a;
                }
                if (!(abstractC11601d0M45100a instanceof C11628x)) {
                    z10 = abstractC11601d0M45100a instanceof C11609h0;
                }
                if (!z10) {
                    if (abstractC11601d0M45100a instanceof C11622r) {
                        throw ((C11622r) abstractC11601d0M45100a).getFinalException();
                    }
                    throw new C13944l();
                }
                if (abstractC11601d0M45100a != aVar.m45122c()) {
                    Intrinsics.m30302d(abstractC11601d0M45100a, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((C11628x) abstractC11601d0M45100a).getReadException();
                }
                gVar.f42535t = aVar;
                gVar.f42536u = this;
                gVar.f42537v = interfaceC1052xM45120a;
                gVar.f42540y = 2;
                if (m45071v(gVar) != objM24843e) {
                    r11 = this;
                    aVar2 = aVar;
                }
                return objM24843e;
            } catch (Throwable th2) {
                th = th2;
                aVar = interfaceC1052xM45120a;
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                r10 = aVar;
            }
            Function2<T, InterfaceC4681b<? super T>, Object> function2M45123d2 = aVar2.m45123d();
            CoroutineContext callerContext2 = aVar2.getCallerContext();
            gVar.f42535t = interfaceC1052xM45120a;
            gVar.f42536u = null;
            gVar.f42537v = null;
            gVar.f42540y = 3;
            objM45063A = r11.m45063A(function2M45123d2, callerContext2, gVar);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m45070u(InterfaceC4681b<? super Unit> interfaceC4681b) {
        h hVar;
        C11614k<T> c11614k;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i10 = hVar.f42545x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f42545x = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, interfaceC4681b);
            }
        } else {
            hVar = new h(this, interfaceC4681b);
        }
        Object obj = hVar.f42543v;
        Object objM24843e = C5447c.m24843e();
        int i11 = hVar.f42545x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.collectorMutex;
            hVar.f42541t = this;
            hVar.f42542u = interfaceC7383a2;
            hVar.f42545x = 1;
            if (interfaceC7383a2.mo221d(null, hVar) == objM24843e) {
                return objM24843e;
            }
            c11614k = this;
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) hVar.f42542u;
            c11614k = (C11614k) hVar.f42541t;
            C13947o.m52701b(obj);
        }
        try {
            int i12 = c11614k.collectorCounter + 1;
            c11614k.collectorCounter = i12;
            if (i12 == 1) {
                c11614k.collectorJob = C0997k.m5804d(c11614k.scope, null, null, new i(c11614k, null), 3, null);
            }
            Unit unit = Unit.f28062a;
            return Unit.f28062a;
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.m45126c(r0) == r1) goto L27;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45071v(InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        j jVar;
        C11614k<T> c11614k;
        int iIntValue;
        int i10;
        Throwable th2;
        C11614k<T> c11614k2;
        if (interfaceC4681b instanceof j) {
            jVar = (j) interfaceC4681b;
            int i11 = jVar.f42553x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jVar.f42553x = i11 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, interfaceC4681b);
            }
        } else {
            jVar = new j(this, interfaceC4681b);
        }
        Object objMo45019a = jVar.f42551v;
        Object objM24843e = C5447c.m24843e();
        int i12 = jVar.f42553x;
        try {
            if (i12 == 0) {
                C13947o.m52701b(objMo45019a);
                InterfaceC11624t interfaceC11624tM45067r = m45067r();
                jVar.f42549t = this;
                jVar.f42553x = 1;
                objMo45019a = interfaceC11624tM45067r.mo45019a(jVar);
                if (objMo45019a != objM24843e) {
                    c11614k = this;
                }
                return objM24843e;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = jVar.f42550u;
                c11614k2 = (C11614k) jVar.f42549t;
                try {
                    C13947o.m52701b(objMo45019a);
                    return Unit.f28062a;
                } catch (Throwable th3) {
                    th2 = th3;
                    c11614k2.inMemoryCache.m45102c(new C11628x(th2, i10));
                    throw th2;
                }
            }
            c11614k = (C11614k) jVar.f42549t;
            C13947o.m52701b(objMo45019a);
            C11614k<T>.b bVar = c11614k.readAndInit;
            jVar.f42549t = c11614k;
            jVar.f42550u = iIntValue;
            jVar.f42553x = 2;
        } catch (Throwable th4) {
            i10 = iIntValue;
            th2 = th4;
            c11614k2 = c11614k;
            c11614k2.inMemoryCache.m45102c(new C11628x(th2, i10));
            throw th2;
        }
        iIntValue = ((Number) objMo45019a).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45072w(boolean z10, InterfaceC4681b<? super AbstractC11601d0<T>> interfaceC4681b) {
        k kVar;
        AbstractC11601d0<T> abstractC11601d0;
        Object obj;
        boolean z11;
        C11614k<T> c11614k;
        Pair pair;
        AbstractC11601d0<T> abstractC11601d1;
        if (interfaceC4681b instanceof k) {
            kVar = (k) interfaceC4681b;
            int i10 = kVar.f42559y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f42559y = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, interfaceC4681b);
            }
        } else {
            kVar = new k(this, interfaceC4681b);
        }
        Object objMo45021c = kVar.f42557w;
        Object objM24843e = C5447c.m24843e();
        int i11 = kVar.f42559y;
        if (i11 == 0) {
            C13947o.m52701b(objMo45021c);
            AbstractC11601d0<T> abstractC11601d0M45100a = this.inMemoryCache.m45100a();
            if (abstractC11601d0M45100a instanceof C11609h0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            InterfaceC11624t interfaceC11624tM45067r = m45067r();
            kVar.f42554t = this;
            kVar.f42555u = abstractC11601d0M45100a;
            kVar.f42556v = z10;
            kVar.f42559y = 1;
            Object objMo45019a = interfaceC11624tM45067r.mo45019a(kVar);
            if (objMo45019a != objM24843e) {
                abstractC11601d0 = abstractC11601d0M45100a;
                obj = objMo45019a;
                z11 = z10;
                c11614k = this;
            }
            return objM24843e;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c11614k = (C11614k) kVar.f42554t;
                C13947o.m52701b(objMo45021c);
                pair = (Pair) objMo45021c;
                abstractC11601d1 = (AbstractC11601d0) pair.m29998a();
                if (((Boolean) pair.m29999b()).booleanValue()) {
                    c11614k.inMemoryCache.m45102c(abstractC11601d1);
                }
                return abstractC11601d1;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11614k = (C11614k) kVar.f42554t;
            C13947o.m52701b(objMo45021c);
            pair = (Pair) objMo45021c;
            abstractC11601d1 = (AbstractC11601d0) pair.m29998a();
            if (((Boolean) pair.m29999b()).booleanValue()) {
                c11614k.inMemoryCache.m45102c(abstractC11601d1);
            }
            return abstractC11601d1;
        }
        boolean z12 = kVar.f42556v;
        AbstractC11601d0<T> abstractC11601d2 = (AbstractC11601d0) kVar.f42555u;
        C11614k<T> c11614k2 = (C11614k) kVar.f42554t;
        C13947o.m52701b(objMo45021c);
        z11 = z12;
        c11614k = c11614k2;
        abstractC11601d0 = abstractC11601d2;
        obj = objMo45021c;
        int iIntValue = ((Number) obj).intValue();
        boolean z13 = abstractC11601d0 instanceof C11604f;
        int version = z13 ? abstractC11601d0.getVersion() : -1;
        if (z13 && iIntValue == version) {
            return abstractC11601d0;
        }
        if (z11) {
            InterfaceC11624t interfaceC11624tM45067r2 = c11614k.m45067r();
            l lVar = new l(c11614k, null);
            kVar.f42554t = c11614k;
            kVar.f42555u = null;
            kVar.f42559y = 2;
            objMo45021c = interfaceC11624tM45067r2.mo45023e(lVar, kVar);
        } else {
            InterfaceC11624t interfaceC11624tM45067r3 = c11614k.m45067r();
            m mVar = new m(c11614k, version, null);
            kVar.f42554t = c11614k;
            kVar.f42555u = null;
            kVar.f42559y = 3;
            objMo45021c = interfaceC11624tM45067r3.mo45021c(mVar, kVar);
        }
        return objM24843e;
    }

    /* JADX INFO: renamed from: x */
    public final Object m45073x(InterfaceC4681b<? super T> interfaceC4681b) {
        return C11607g0.m45036a(m45068s(), interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r6v10, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, u3.k, u3.k<T>] */
    /* JADX INFO: renamed from: y */
    public final Object m45074y(boolean z10, InterfaceC4681b<? super C11604f<T>> interfaceC4681b) throws C11600d, IllegalAccessException, InvocationTargetException {
        n nVar;
        ?? r10;
        C7250c0 c7250c0;
        Object objMo45026a;
        C11600d c11600d;
        C7250c0 c7250c1;
        ?? r11;
        C7246a0 c7246a0;
        C11600d c11600d2;
        p pVar;
        C7246a0 c7246a1;
        C7250c0 c7250c2;
        ?? r12;
        ?? r13;
        int iHashCode;
        Object objMo45019a;
        boolean z11;
        int i10;
        Object obj;
        ?? r14;
        ?? r15;
        if (interfaceC4681b instanceof n) {
            nVar = (n) interfaceC4681b;
            int i11 = nVar.f42569B;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                nVar.f42569B = i11 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, interfaceC4681b);
            }
        } else {
            nVar = new n(this, interfaceC4681b);
        }
        Object obj2 = (T) nVar.f42576z;
        Object objM24843e = C5447c.m24843e();
        ?? r16 = nVar.f42569B;
        try {
            switch (r16) {
                case 0:
                    C13947o.m52701b(obj2);
                    try {
                        if (z10) {
                            nVar.f42570t = this;
                            nVar.f42574x = z10;
                            nVar.f42569B = 1;
                            obj2 = (T) m45073x(nVar);
                            if (obj2 != objM24843e) {
                                r13 = this;
                                if (obj2 != null) {
                                    try {
                                        iHashCode = obj2.hashCode();
                                    } catch (C11600d e10) {
                                        e = e10;
                                        r14 = r13;
                                        r10 = r14;
                                        c7250c0 = new C7250c0();
                                        InterfaceC11602e<T> interfaceC11602e = r10.corruptionHandler;
                                        nVar.f42570t = r10;
                                        nVar.f42571u = e;
                                        nVar.f42572v = c7250c0;
                                        nVar.f42573w = c7250c0;
                                        nVar.f42574x = z10;
                                        nVar.f42569B = 5;
                                        objMo45026a = interfaceC11602e.mo45026a(e, nVar);
                                        if (objMo45026a != objM24843e) {
                                            c11600d = e;
                                            obj2 = (T) objMo45026a;
                                            c7250c1 = c7250c0;
                                            r11 = r10;
                                            c7250c1.f28156a = (T) obj2;
                                            c7246a0 = new C7246a0();
                                            try {
                                                pVar = new p(c7250c0, r11, c7246a0, null);
                                                nVar.f42570t = c11600d;
                                                nVar.f42571u = c7250c0;
                                                nVar.f42572v = c7246a0;
                                                nVar.f42573w = null;
                                                nVar.f42569B = 6;
                                                if (r11.m45066q(z10, pVar, nVar) != objM24843e) {
                                                    c7246a1 = c7246a0;
                                                    c7250c2 = c7250c0;
                                                    T t8 = c7250c2.f28156a;
                                                    return new C11604f(t8, t8 != null ? t8.hashCode() : 0, c7246a1.f28152a);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c11600d2 = c11600d;
                                                C13927a.m52660a(c11600d2, th);
                                                throw c11600d2;
                                            }
                                        }
                                    }
                                } else {
                                    iHashCode = 0;
                                }
                                InterfaceC11624t interfaceC11624tM45067r = r13.m45067r();
                                nVar.f42570t = r13;
                                nVar.f42571u = obj2;
                                nVar.f42574x = z10;
                                nVar.f42575y = iHashCode;
                                nVar.f42569B = 2;
                                objMo45019a = interfaceC11624tM45067r.mo45019a(nVar);
                                if (objMo45019a != objM24843e) {
                                    int i12 = iHashCode;
                                    z11 = z10;
                                    i10 = i12;
                                    obj = obj2;
                                    obj2 = (T) objMo45019a;
                                    r15 = r13;
                                    return new C11604f(obj, i10, ((Number) obj2).intValue());
                                }
                            }
                        } else {
                            InterfaceC11624t interfaceC11624tM45067r2 = m45067r();
                            nVar.f42570t = this;
                            nVar.f42574x = z10;
                            nVar.f42569B = 3;
                            obj2 = (T) interfaceC11624tM45067r2.mo45019a(nVar);
                            if (obj2 != objM24843e) {
                                r12 = this;
                                int iIntValue = ((Number) obj2).intValue();
                                InterfaceC11624t interfaceC11624tM45067r3 = r12.m45067r();
                                o oVar = new o(r12, iIntValue, null);
                                nVar.f42570t = r12;
                                nVar.f42574x = z10;
                                nVar.f42569B = 4;
                                obj2 = (T) interfaceC11624tM45067r3.mo45021c(oVar, nVar);
                                if (obj2 == objM24843e) {
                                }
                                return (C11604f) obj2;
                            }
                        }
                    } catch (C11600d e11) {
                        e = e11;
                        r10 = this;
                        c7250c0 = new C7250c0();
                        InterfaceC11602e<T> interfaceC11602e2 = r10.corruptionHandler;
                        nVar.f42570t = r10;
                        nVar.f42571u = e;
                        nVar.f42572v = c7250c0;
                        nVar.f42573w = c7250c0;
                        nVar.f42574x = z10;
                        nVar.f42569B = 5;
                        objMo45026a = interfaceC11602e2.mo45026a(e, nVar);
                        if (objMo45026a != objM24843e) {
                            c11600d = e;
                            obj2 = (T) objMo45026a;
                            c7250c1 = c7250c0;
                            r11 = r10;
                            c7250c1.f28156a = (T) obj2;
                            c7246a0 = new C7246a0();
                            pVar = new p(c7250c0, r11, c7246a0, null);
                            nVar.f42570t = c11600d;
                            nVar.f42571u = c7250c0;
                            nVar.f42572v = c7246a0;
                            nVar.f42573w = null;
                            nVar.f42569B = 6;
                            if (r11.m45066q(z10, pVar, nVar) != objM24843e) {
                                c7246a1 = c7246a0;
                                c7250c2 = c7250c0;
                                T t10 = c7250c2.f28156a;
                                return new C11604f(t10, t10 != null ? t10.hashCode() : 0, c7246a1.f28152a);
                            }
                        }
                    }
                    return objM24843e;
                case 1:
                    z10 = nVar.f42574x;
                    C11614k c11614k = (C11614k) nVar.f42570t;
                    C13947o.m52701b(obj2);
                    r13 = c11614k;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC11624t interfaceC11624tM45067r4 = r13.m45067r();
                    nVar.f42570t = r13;
                    nVar.f42571u = obj2;
                    nVar.f42574x = z10;
                    nVar.f42575y = iHashCode;
                    nVar.f42569B = 2;
                    objMo45019a = interfaceC11624tM45067r4.mo45019a(nVar);
                    if (objMo45019a != objM24843e) {
                        int i13 = iHashCode;
                        z11 = z10;
                        i10 = i13;
                        obj = obj2;
                        obj2 = (T) objMo45019a;
                        r15 = r13;
                        return new C11604f(obj, i10, ((Number) obj2).intValue());
                    }
                    return objM24843e;
                case 2:
                    i10 = nVar.f42575y;
                    z11 = nVar.f42574x;
                    obj = nVar.f42571u;
                    r15 = (C11614k) nVar.f42570t;
                    try {
                        C13947o.m52701b(obj2);
                        r15 = r15;
                        return new C11604f(obj, i10, ((Number) obj2).intValue());
                    } catch (C11600d e12) {
                        e = e12;
                        z10 = z11;
                        r14 = r15;
                        r10 = r14;
                        c7250c0 = new C7250c0();
                        InterfaceC11602e<T> interfaceC11602e3 = r10.corruptionHandler;
                        nVar.f42570t = r10;
                        nVar.f42571u = e;
                        nVar.f42572v = c7250c0;
                        nVar.f42573w = c7250c0;
                        nVar.f42574x = z10;
                        nVar.f42569B = 5;
                        objMo45026a = interfaceC11602e3.mo45026a(e, nVar);
                        if (objMo45026a != objM24843e) {
                            c11600d = e;
                            obj2 = (T) objMo45026a;
                            c7250c1 = c7250c0;
                            r11 = r10;
                            c7250c1.f28156a = (T) obj2;
                            c7246a0 = new C7246a0();
                            pVar = new p(c7250c0, r11, c7246a0, null);
                            nVar.f42570t = c11600d;
                            nVar.f42571u = c7250c0;
                            nVar.f42572v = c7246a0;
                            nVar.f42573w = null;
                            nVar.f42569B = 6;
                            if (r11.m45066q(z10, pVar, nVar) != objM24843e) {
                                c7246a1 = c7246a0;
                                c7250c2 = c7250c0;
                                T t11 = c7250c2.f28156a;
                                return new C11604f(t11, t11 != null ? t11.hashCode() : 0, c7246a1.f28152a);
                            }
                        }
                        return objM24843e;
                    }
                case 3:
                    z10 = nVar.f42574x;
                    C11614k c11614k2 = (C11614k) nVar.f42570t;
                    C13947o.m52701b(obj2);
                    r12 = c11614k2;
                    int iIntValue2 = ((Number) obj2).intValue();
                    InterfaceC11624t interfaceC11624tM45067r5 = r12.m45067r();
                    o oVar2 = new o(r12, iIntValue2, null);
                    nVar.f42570t = r12;
                    nVar.f42574x = z10;
                    nVar.f42569B = 4;
                    obj2 = (T) interfaceC11624tM45067r5.mo45021c(oVar2, nVar);
                    if (obj2 == objM24843e) {
                        return objM24843e;
                    }
                    return (C11604f) obj2;
                case 4:
                    boolean z12 = nVar.f42574x;
                    C13947o.m52701b(obj2);
                    return (C11604f) obj2;
                case 5:
                    z10 = nVar.f42574x;
                    C7250c0 c7250c3 = (C7250c0) nVar.f42573w;
                    C7250c0 c7250c4 = (C7250c0) nVar.f42572v;
                    c11600d = (C11600d) nVar.f42571u;
                    C11614k c11614k3 = (C11614k) nVar.f42570t;
                    C13947o.m52701b(obj2);
                    c7250c1 = c7250c3;
                    c7250c0 = c7250c4;
                    r11 = c11614k3;
                    c7250c1.f28156a = (T) obj2;
                    c7246a0 = new C7246a0();
                    pVar = new p(c7250c0, r11, c7246a0, null);
                    nVar.f42570t = c11600d;
                    nVar.f42571u = c7250c0;
                    nVar.f42572v = c7246a0;
                    nVar.f42573w = null;
                    nVar.f42569B = 6;
                    if (r11.m45066q(z10, pVar, nVar) != objM24843e) {
                        c7246a1 = c7246a0;
                        c7250c2 = c7250c0;
                        T t12 = c7250c2.f28156a;
                        return new C11604f(t12, t12 != null ? t12.hashCode() : 0, c7246a1.f28152a);
                    }
                    return objM24843e;
                case 6:
                    c7246a1 = (C7246a0) nVar.f42572v;
                    c7250c2 = (C7250c0) nVar.f42571u;
                    c11600d2 = (C11600d) nVar.f42570t;
                    try {
                        C13947o.m52701b(obj2);
                        T t13 = c7250c2.f28156a;
                        return new C11604f(t13, t13 != null ? t13.hashCode() : 0, c7246a1.f28152a);
                    } catch (Throwable th3) {
                        th = th3;
                        C13927a.m52660a(c11600d2, th);
                        throw c11600d2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C11600d e13) {
            e = e13;
            r10 = r16;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Object m45075z(boolean z10, InterfaceC4681b<? super AbstractC11601d0<T>> interfaceC4681b) {
        return C0987i.m5707g(this.scope.getCoroutineContext(), new q(this, z10, null), interfaceC4681b);
    }
}

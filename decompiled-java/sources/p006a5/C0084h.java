package p006a5;

import android.database.SQLException;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5640c;
import p582y4.InterfaceC13065g0;
import p612z4.C13659d;
import p634zt.C13927a;
import p634zt.C13933d;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: a5.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\fJB\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u001a0-j\b\u0012\u0004\u0012\u00020\u001a`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, m29992d2 = {"La5/h;", "La5/c;", "Lg5/c;", "driver", BuildConfig.FLAVOR, "fileName", BuildConfig.FLAVOR, "preparedStatementCacheSize", "<init>", "(Lg5/c;Ljava/lang/String;I)V", "maxNumOfReaders", "maxNumOfWriters", "(Lg5/c;Ljava/lang/String;III)V", "R", BuildConfig.FLAVOR, "isReadOnly", "Lkotlin/Function2;", "Ly4/g0;", "Leu/b;", BuildConfig.FLAVOR, "block", "r1", "(ZLkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "close", "()V", "La5/p;", "connection", "Lkotlin/coroutines/CoroutineContext;", "h", "(La5/p;)Lkotlin/coroutines/CoroutineContext;", "k", "(Z)V", "a", "Lg5/c;", "La5/o;", "b", "La5/o;", "readers", "c", "writers", "La5/b;", "d", "La5/b;", "connectionElementKey", "Ljava/lang/ThreadLocal;", "Landroidx/room/concurrent/ThreadLocal;", "e", "Ljava/lang/ThreadLocal;", "connectionThreadLocal", "f", "Z", "isClosed", "Lkotlin/time/a;", "g", "J", "getTimeout-UwyO8pc$room_runtime", "()J", "setTimeout-LRDsOJo$room_runtime", "(J)V", "timeout", "I", "getOnTimeout$room_runtime", "()I", "setOnTimeout$room_runtime", "(I)V", "onTimeout", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0084h implements InterfaceC0079c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5640c driver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0091o readers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0091o writers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0078b connectionElementKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<C0092p> connectionThreadLocal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean isClosed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long timeout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int onTimeout;

    /* JADX INFO: renamed from: a5.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.ConnectionPoolImpl", m26366f = "ConnectionPoolImpl.kt", m26367l = {131, 135, 154, 159}, m26368m = "useConnection")
    public static final class a<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f183A;

        /* JADX INFO: renamed from: C */
        public int f185C;

        /* JADX INFO: renamed from: t */
        public boolean f186t;

        /* JADX INFO: renamed from: u */
        public Object f187u;

        /* JADX INFO: renamed from: v */
        public Object f188v;

        /* JADX INFO: renamed from: w */
        public Object f189w;

        /* JADX INFO: renamed from: x */
        public Object f190x;

        /* JADX INFO: renamed from: y */
        public Object f191y;

        /* JADX INFO: renamed from: z */
        public Object f192z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f183A = obj;
            this.f185C |= Integer.MIN_VALUE;
            return C0084h.this.mo203r1(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: a5.h$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", m26366f = "ConnectionPoolImpl.kt", m26367l = {132}, m26368m = "invokeSuspend")
    public static final class b<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f193t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> f194u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C0092p f195v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, C0092p c0092p, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f194u = function2;
            this.f195v = c0092p;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f194u, this.f195v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f193t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> function2 = this.f194u;
            C0092p c0092p = this.f195v;
            this.f193t = 1;
            Object objInvoke = function2.invoke(c0092p, this);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: a5.h$c */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", m26366f = "ConnectionPoolImpl.kt", m26367l = {159}, m26368m = "invokeSuspend")
    public static final class c<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f196t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> f197u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7250c0<C0092p> f198v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, C7250c0<C0092p> c7250c0, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f197u = function2;
            this.f198v = c7250c0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f197u, this.f198v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to a5.h$c<R> for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r3.f196t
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
                kotlin.jvm.functions.Function2<y4.g0, eu.b<? super R>, java.lang.Object> r4 = r3.f197u
                kotlin.jvm.internal.c0<a5.p> r1 = r3.f198v
                T r1 = r1.f28156a
                r3.f196t = r2
                java.lang.Object r4 = r4.invoke(r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p006a5.C0084h.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C0084h(@NotNull final InterfaceC5640c driver, @NotNull final String fileName, int i10) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.connectionElementKey = new C0078b();
        this.connectionThreadLocal = new ThreadLocal<>();
        C7321a.Companion companion = C7321a.INSTANCE;
        this.timeout = C7322b.m30699p(30, EnumC13960b.SECONDS);
        this.onTimeout = 2;
        this.driver = driver;
        C0091o c0091o = new C0091o(1, new Function0() { // from class: a5.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0084h.m209e(driver, fileName);
            }
        }, i10);
        this.readers = c0091o;
        this.writers = c0091o;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC5639b m209e(InterfaceC5640c interfaceC5640c, String str) {
        return interfaceC5640c.mo25525a(str);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC5639b m210f(InterfaceC5640c interfaceC5640c, String str) {
        InterfaceC5639b interfaceC5639bMo25525a = interfaceC5640c.mo25525a(str);
        C5638a.m25523a(interfaceC5639bMo25525a, "PRAGMA query_only = 1");
        return interfaceC5639bMo25525a;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC5639b m211g(InterfaceC5640c interfaceC5640c, String str) {
        return interfaceC5640c.mo25525a(str);
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m212m(C0084h c0084h, boolean z10) {
        c0084h.m214k(z10);
        return Unit.f28062a;
    }

    @Override // p006a5.InterfaceC0079c, java.lang.AutoCloseable
    public void close() {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.readers.m253c();
        this.writers.m253c();
    }

    /* JADX INFO: renamed from: h */
    public final CoroutineContext m213h(C0092p connection) {
        return new C0077a(this.connectionElementKey, connection).plus(C13659d.m52098a(this.connectionThreadLocal, connection));
    }

    /* JADX INFO: renamed from: k */
    public final void m214k(boolean isReadOnly) {
        String str = isReadOnly ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append('\n');
        sb2.append('\n');
        sb2.append("Writer pool:");
        sb2.append('\n');
        this.writers.m254d(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.readers.m254d(sb2);
        try {
            C5638a.m25524b(5, sb2.toString());
            throw new C13933d();
        } catch (SQLException e10) {
            int i10 = this.onTimeout;
            if (i10 == 1) {
                throw e10;
            }
            if (i10 != 2) {
                return;
            }
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #2 {all -> 0x0176, blocks: (B:64:0x0121, B:69:0x0131, B:71:0x013c, B:81:0x017a, B:82:0x0181), top: B:101:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a A[Catch: all -> 0x0176, TRY_ENTER, TryCatch #2 {all -> 0x0176, blocks: (B:64:0x0121, B:69:0x0131, B:71:0x013c, B:81:0x017a, B:82:0x0181), top: B:101:0x0121 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, a5.p] */
    @Override // p006a5.InterfaceC0079c
    @Nullable
    /* JADX INFO: renamed from: r1 */
    public <R> Object mo203r1(boolean z10, @NotNull Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) throws IllegalAccessException, InvocationTargetException {
        a aVar;
        C7250c0 c7250c0;
        Throwable th2;
        C0091o c0091o;
        CoroutineContext context;
        Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function3;
        C0078b c0078b;
        C0091o c0091o2;
        C7250c0 c7250c1;
        T t8;
        C7250c0 c7250c2;
        C0092p c0092p;
        final boolean z11 = z10;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f185C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f185C = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM5707g = aVar.f183A;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f185C;
        boolean z12 = true;
        if (i11 != 0) {
            if (i11 == 1) {
                C13947o.m52701b(objM5707g);
                return objM5707g;
            }
            if (i11 == 2) {
                C13947o.m52701b(objM5707g);
                return objM5707g;
            }
            if (i11 == 3) {
                z11 = aVar.f186t;
                c0078b = (C0078b) aVar.f192z;
                C7250c0 c7250c3 = (C7250c0) aVar.f191y;
                CoroutineContext coroutineContext = (CoroutineContext) aVar.f190x;
                C7250c0 c7250c4 = (C7250c0) aVar.f189w;
                c0091o2 = (C0091o) aVar.f188v;
                function3 = (Function2) aVar.f187u;
                try {
                    C13947o.m52701b(objM5707g);
                    c7250c1 = c7250c3;
                    c7250c0 = c7250c4;
                    context = coroutineContext;
                    try {
                        C0086j c0086jM220c = ((C0086j) objM5707g).m220c(context);
                        if (this.readers != this.writers || !z11) {
                            z12 = false;
                        }
                        c7250c1.f28156a = new C0092p(c0078b, c0086jM220c, z12);
                        t8 = c7250c0.f28156a;
                        if (t8 != 0) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        CoroutineContext coroutineContextM213h = m213h((C0092p) t8);
                        c cVar = new c(function3, c7250c0, null);
                        aVar.f187u = c0091o2;
                        aVar.f188v = c7250c0;
                        aVar.f189w = null;
                        aVar.f190x = null;
                        aVar.f191y = null;
                        aVar.f192z = null;
                        aVar.f185C = 4;
                        objM5707g = C0987i.m5707g(coroutineContextM213h, cVar, aVar);
                        if (objM5707g != objM24843e) {
                            c7250c2 = c7250c0;
                            c0091o = c0091o2;
                        }
                        return objM24843e;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c0091o = c0091o2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c7250c0 = c7250c4;
                    c0091o = c0091o2;
                    throw th2;
                }
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c2 = (C7250c0) aVar.f188v;
            c0091o = (C0091o) aVar.f187u;
            try {
                C13947o.m52701b(objM5707g);
            } catch (Throwable th5) {
                c7250c0 = c7250c2;
                th2 = th5;
            }
            c0092p = (C0092p) c7250c2.f28156a;
            if (c0092p != null) {
                c0092p.m267n();
                c0092p.getDelegate().m224g();
                c0091o.m255e(c0092p.getDelegate());
            }
            return objM5707g;
        }
        C13947o.m52701b(objM5707g);
        if (this.isClosed) {
            C5638a.m25524b(21, "Connection pool is closed");
            throw new C13933d();
        }
        C0092p connectionWrapper = this.connectionThreadLocal.get();
        if (connectionWrapper == null) {
            C0077a c0077a = (C0077a) aVar.getContext().get(this.connectionElementKey);
            connectionWrapper = c0077a != null ? c0077a.getConnectionWrapper() : null;
        }
        if (connectionWrapper == null) {
            C0091o c0091o3 = z11 ? this.readers : this.writers;
            c7250c0 = new C7250c0();
            try {
                context = aVar.getContext();
                C0078b c0078b2 = this.connectionElementKey;
                long j10 = this.timeout;
                Function0<Unit> function0 = new Function0() { // from class: a5.f
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0084h.m212m(this.f171a, z11);
                    }
                };
                aVar.f187u = function2;
                aVar.f188v = c0091o3;
                aVar.f189w = c7250c0;
                aVar.f190x = context;
                aVar.f191y = c7250c0;
                aVar.f192z = c0078b2;
                aVar.f186t = z11;
                aVar.f185C = 3;
                Object objM252b = c0091o3.m252b(j10, function0, aVar);
                if (objM252b != objM24843e) {
                    function3 = function2;
                    c0078b = c0078b2;
                    c0091o2 = c0091o3;
                    objM5707g = objM252b;
                    c7250c1 = c7250c0;
                    C0086j c0086jM220c2 = ((C0086j) objM5707g).m220c(context);
                    if (this.readers != this.writers) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    c7250c1.f28156a = new C0092p(c0078b, c0086jM220c2, z12);
                    t8 = c7250c0.f28156a;
                    if (t8 != 0) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    CoroutineContext coroutineContextM213h2 = m213h((C0092p) t8);
                    c cVar2 = new c(function3, c7250c0, null);
                    aVar.f187u = c0091o2;
                    aVar.f188v = c7250c0;
                    aVar.f189w = null;
                    aVar.f190x = null;
                    aVar.f191y = null;
                    aVar.f192z = null;
                    aVar.f185C = 4;
                    objM5707g = C0987i.m5707g(coroutineContextM213h2, cVar2, aVar);
                    if (objM5707g != objM24843e) {
                        c7250c2 = c7250c0;
                        c0091o = c0091o2;
                        c0092p = (C0092p) c7250c2.f28156a;
                        if (c0092p != null) {
                            c0092p.m267n();
                            c0092p.getDelegate().m224g();
                            c0091o.m255e(c0092p.getDelegate());
                        }
                        return objM5707g;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                c0091o = c0091o3;
            }
        } else {
            if (!z11 && connectionWrapper.getIsReadOnly()) {
                C5638a.m25524b(1, "Cannot upgrade connection from reader to writer");
                throw new C13933d();
            }
            if (aVar.getContext().get(this.connectionElementKey) == null) {
                CoroutineContext coroutineContextM213h3 = m213h(connectionWrapper);
                b bVar = new b(function2, connectionWrapper, null);
                aVar.f185C = 1;
                Object objM5707g2 = C0987i.m5707g(coroutineContextM213h3, bVar, aVar);
                if (objM5707g2 != objM24843e) {
                    return objM5707g2;
                }
            } else {
                aVar.f185C = 2;
                Object objInvoke = function2.invoke(connectionWrapper, aVar);
                if (objInvoke != objM24843e) {
                    return objInvoke;
                }
            }
        }
        return objM24843e;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                C0092p c0092p2 = (C0092p) c7250c0.f28156a;
                if (c0092p2 == null) {
                    throw th7;
                }
                c0092p2.m267n();
                c0092p2.getDelegate().m224g();
                c0091o.m255e(c0092p2.getDelegate());
                throw th7;
            } catch (Throwable th8) {
                C13927a.m52660a(th2, th8);
                throw th7;
            }
        }
    }

    public C0084h(@NotNull final InterfaceC5640c driver, @NotNull final String fileName, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.connectionElementKey = new C0078b();
        this.connectionThreadLocal = new ThreadLocal<>();
        C7321a.Companion companion = C7321a.INSTANCE;
        this.timeout = C7322b.m30699p(30, EnumC13960b.SECONDS);
        this.onTimeout = 2;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i11 > 0) {
            this.driver = driver;
            this.readers = new C0091o(i10, new Function0() { // from class: a5.d
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0084h.m210f(driver, fileName);
                }
            }, i12);
            this.writers = new C0091o(i11, new Function0() { // from class: a5.e
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0084h.m211g(driver, fileName);
                }
            }, i12);
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}

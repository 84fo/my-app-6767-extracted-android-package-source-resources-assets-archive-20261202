package p006a5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p257kv.C7394l;
import p257kv.InterfaceC7390h;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7206i;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\f2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b$\u0010 R\u0018\u0010(\u001a\u00060%j\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, m29992d2 = {"La5/o;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "capacity", "Lkotlin/Function0;", "Lg5/b;", "connectionFactory", "preparedStatementCacheSize", "<init>", "(ILkotlin/jvm/functions/Function0;I)V", "Lkotlin/time/a;", "timeout", BuildConfig.FLAVOR, "onTimeout", "La5/j;", "b", "(JLkotlin/jvm/functions/Function0;Leu/b;)Ljava/lang/Object;", "a", "(Leu/b;)Ljava/lang/Object;", "connection", "e", "(La5/j;)V", "c", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "d", "(Ljava/lang/StringBuilder;)V", "f", "I", "getCapacity", "()I", "Lkotlin/jvm/functions/Function0;", "getConnectionFactory", "()Lkotlin/jvm/functions/Function0;", "getPreparedStatementCacheSize", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "size", BuildConfig.FLAVOR, "Z", "isClosed", BuildConfig.FLAVOR, "g", "[La5/j;", "connections", "Lkv/h;", "h", "Lkv/h;", "connectionPermits", "Lkotlin/collections/i;", "i", "Lkotlin/collections/i;", "availableConnections", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0091o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<InterfaceC5639b> connectionFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int preparedStatementCacheSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReentrantLock lock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isClosed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0086j[] connections;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7390h connectionPermits;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C7206i<C0086j> availableConnections;

    /* JADX INFO: renamed from: a5.o$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.Pool", m26366f = "ConnectionPoolImpl.kt", m26367l = {253}, m26368m = "acquire")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f260t;

        /* JADX INFO: renamed from: v */
        public int f262v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f260t = obj;
            this.f262v |= Integer.MIN_VALUE;
            return C0091o.this.m251a(this);
        }
    }

    /* JADX INFO: renamed from: a5.o$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.Pool", m26366f = "ConnectionPoolImpl.kt", m26367l = {231}, m26368m = "acquireWithTimeout-KLykuaI")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public long f263t;

        /* JADX INFO: renamed from: u */
        public Object f264u;

        /* JADX INFO: renamed from: v */
        public Object f265v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f266w;

        /* JADX INFO: renamed from: y */
        public int f268y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f266w = obj;
            this.f268y |= Integer.MIN_VALUE;
            return C0091o.this.m252b(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: a5.o$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.Pool$acquireWithTimeout$2", m26366f = "ConnectionPoolImpl.kt", m26367l = {231}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f269t;

        /* JADX INFO: renamed from: u */
        public int f270u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7250c0<C0086j> f271v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C0091o f272w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C7250c0<C0086j> c7250c0, C0091o c0091o, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f271v = c7250c0;
            this.f272w = c0091o;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f271v, this.f272w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C7250c0<C0086j> c7250c0;
            T t8;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f270u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7250c0<C0086j> c7250c1 = this.f271v;
                C0091o c0091o = this.f272w;
                this.f269t = c7250c1;
                this.f270u = 1;
                Object objM251a = c0091o.m251a(this);
                if (objM251a == objM24843e) {
                    return objM24843e;
                }
                c7250c0 = c7250c1;
                t8 = objM251a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7250c0 = (C7250c0) this.f269t;
                C13947o.m52701b(obj);
                t8 = obj;
            }
            c7250c0.f28156a = t8;
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0091o(int i10, @NotNull Function0<? extends InterfaceC5639b> connectionFactory, int i11) {
        Intrinsics.checkNotNullParameter(connectionFactory, "connectionFactory");
        this.capacity = i10;
        this.connectionFactory = connectionFactory;
        this.preparedStatementCacheSize = i11;
        this.lock = new ReentrantLock();
        this.connections = new C0086j[i10];
        this.connectionPermits = C7394l.m30918b(i10, 0, 2, null);
        this.availableConnections = new C7206i<>(i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m251a(@NotNull InterfaceC4681b<? super C0086j> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f262v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f262v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f260t;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f262v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7390h interfaceC7390h = this.connectionPermits;
            aVar.f262v = 1;
            if (interfaceC7390h.m30895c(aVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (this.isClosed) {
                    C5638a.m25524b(21, "Connection pool is closed");
                    throw new C13933d();
                }
                if (this.availableConnections.isEmpty()) {
                    m256f();
                }
                C0086j c0086jRemoveLast = this.availableConnections.removeLast();
                reentrantLock.unlock();
                return c0086jRemoveLast;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            this.connectionPermits.m30893a();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007e A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005a -> B:24:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m252b(long r8, @org.jetbrains.annotations.NotNull p638kotlin.jvm.functions.Function0<p638kotlin.Unit> r10, @org.jetbrains.annotations.NotNull eu.InterfaceC4681b<? super p006a5.C0086j> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p006a5.C0091o.b
            if (r0 == 0) goto L13
            r0 = r11
            a5.o$b r0 = (p006a5.C0091o.b) r0
            int r1 = r0.f268y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f268y = r1
            goto L18
        L13:
            a5.o$b r0 = new a5.o$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f266w
            java.lang.Object r1 = p140fu.C5447c.m24843e()
            int r2 = r0.f268y
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            long r8 = r0.f263t
            java.lang.Object r10 = r0.f265v
            kotlin.jvm.internal.c0 r10 = (p638kotlin.jvm.internal.C7250c0) r10
            java.lang.Object r2 = r0.f264u
            kotlin.jvm.functions.Function0 r2 = (p638kotlin.jvm.functions.Function0) r2
            p634zt.C13947o.m52701b(r11)     // Catch: java.lang.Throwable -> L34
            goto L5c
        L34:
            r11 = move-exception
            goto L66
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            p634zt.C13947o.m52701b(r11)
        L41:
            kotlin.jvm.internal.c0 r11 = new kotlin.jvm.internal.c0
            r11.<init>()
            a5.o$c r2 = new a5.o$c     // Catch: java.lang.Throwable -> L61
            r2.<init>(r11, r7, r4)     // Catch: java.lang.Throwable -> L61
            r0.f264u = r10     // Catch: java.lang.Throwable -> L61
            r0.f265v = r11     // Catch: java.lang.Throwable -> L61
            r0.f263t = r8     // Catch: java.lang.Throwable -> L61
            r0.f268y = r3     // Catch: java.lang.Throwable -> L61
            java.lang.Object r2 = p019av.C0981g3.m5681d(r8, r2, r0)     // Catch: java.lang.Throwable -> L61
            if (r2 != r1) goto L5a
            return r1
        L5a:
            r2 = r10
            r10 = r11
        L5c:
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r4
            goto L6b
        L61:
            r2 = move-exception
            r6 = r2
            r2 = r10
            r10 = r11
            r11 = r6
        L66:
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r6
        L6b:
            boolean r5 = r0 instanceof p019av.C0971e3     // Catch: java.lang.Throwable -> L73
            if (r5 == 0) goto L75
            r10.invoke()     // Catch: java.lang.Throwable -> L73
            goto L7c
        L73:
            r8 = move-exception
            goto L7f
        L75:
            if (r0 != 0) goto L7e
            T r11 = r11.f28156a     // Catch: java.lang.Throwable -> L73
            if (r11 == 0) goto L7c
            return r11
        L7c:
            r0 = r2
            goto L41
        L7e:
            throw r0     // Catch: java.lang.Throwable -> L73
        L7f:
            T r9 = r11.f28156a
            a5.j r9 = (p006a5.C0086j) r9
            if (r9 == 0) goto L88
            r7.m255e(r9)
        L88:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p006a5.C0091o.m252b(long, kotlin.jvm.functions.Function0, eu.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m253c() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.isClosed = true;
            for (C0086j c0086j : this.connections) {
                if (c0086j != null) {
                    c0086j.close();
                }
            }
            Unit unit = Unit.f28062a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m254d(@NotNull StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            List listM30200c = C7218o.m30200c();
            int size = this.availableConnections.size();
            for (int i10 = 0; i10 < size; i10++) {
                listM30200c.add(this.availableConnections.get(i10));
            }
            List listM30198a = C7218o.m30198a(listM30200c);
            builder.append('\t' + super.toString() + " (");
            builder.append("capacity=" + this.capacity + ", ");
            builder.append("permits=" + this.connectionPermits.m30894b() + ", ");
            builder.append("queue=(size=" + listM30198a.size() + ")[" + CollectionsKt.m30042m0(listM30198a, null, null, null, 0, null, null, 63, null) + ']');
            builder.append(")");
            builder.append('\n');
            C0086j[] c0086jArr = this.connections;
            int length = c0086jArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                C0086j c0086j = c0086jArr[i12];
                i11++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i11);
                sb2.append("] - ");
                sb2.append(c0086j != null ? c0086j.toString() : null);
                builder.append(sb2.toString());
                builder.append('\n');
                if (c0086j != null) {
                    c0086j.m219b(builder);
                }
            }
            Unit unit = Unit.f28062a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m255e(@NotNull C0086j connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.availableConnections.addLast(connection);
            Unit unit = Unit.f28062a;
            reentrantLock.unlock();
            this.connectionPermits.m30893a();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m256f() {
        if (this.size >= this.capacity) {
            return;
        }
        C0086j c0086j = new C0086j(this.connectionFactory.invoke(), null, this.preparedStatementCacheSize, 2, null);
        C0086j[] c0086jArr = this.connections;
        int i10 = this.size;
        this.size = i10 + 1;
        c0086jArr[i10] = c0086j;
        this.availableConnections.addLast(c0086j);
    }
}

package p006a5;

import android.database.SQLException;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.concurrent.atomic.AtomicInteger;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p582y4.InterfaceC13063f0;
import p582y4.InterfaceC13065g0;
import p634zt.C13927a;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012BQ\u0012@\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0015\u001a\u00020\u00142(\u0010\u0011\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJH\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0015\u001a\u00020\u00142(\u0010\u0011\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0082@¢\u0006\u0004\b\u001c\u0010\u0018RQ\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00060#j\u0002`$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\"¨\u0006+"}, m29992d2 = {"La5/l;", "Ly4/g0;", "La5/q;", "Lkotlin/Function2;", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "Lg5/b;", "delegate", "<init>", "(Lkotlin/jvm/functions/Function2;Lg5/b;)V", "R", BuildConfig.FLAVOR, "sql", "Lg5/d;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Ly4/g0$a;", Payload.TYPE, "Ly4/f0;", "c", "(Ly4/g0$a;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "g", "Lkotlin/jvm/functions/Function2;", "getTransactionWrapper", "()Lkotlin/jvm/functions/Function2;", "Lg5/b;", "f", "()Lg5/b;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nestedTransactionCount", "d", "Ly4/g0$a;", "currentTransactionType", "rawConnection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0088l implements InterfaceC13065g0, InterfaceC0093q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Function2<Function1<? super InterfaceC4681b<Object>, ? extends Object>, InterfaceC4681b<Object>, Object> transactionWrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5639b delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AtomicInteger nestedTransactionCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public InterfaceC13065g0.a currentTransactionType;

    /* JADX INFO: renamed from: a5.l$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"La5/l$a;", "T", "Ly4/f0;", "La5/q;", "<init>", "(La5/l;)V", "R", BuildConfig.FLAVOR, "sql", "Lkotlin/Function1;", "Lg5/d;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lg5/b;", "d", "()Lg5/b;", "rawConnection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a<T> implements InterfaceC13063f0<T>, InterfaceC0093q {
        public a() {
        }

        @Override // p582y4.InterfaceC13076m
        @Nullable
        /* JADX INFO: renamed from: a */
        public <R> Object mo240a(@NotNull String str, @NotNull Function1<? super InterfaceC5641d, ? extends R> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
            return C0088l.this.mo240a(str, function1, interfaceC4681b);
        }

        @Override // p006a5.InterfaceC0093q
        @NotNull
        /* JADX INFO: renamed from: d */
        public InterfaceC5639b getDelegate() {
            return C0088l.this.getDelegate();
        }
    }

    /* JADX INFO: renamed from: a5.l$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f223a;

        static {
            int[] iArr = new int[InterfaceC13065g0.a.values().length];
            try {
                iArr[InterfaceC13065g0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC13065g0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC13065g0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f223a = iArr;
        }
    }

    /* JADX INFO: renamed from: a5.l$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PassthroughConnection", m26366f = "PassthroughConnectionPool.kt", m26367l = {127}, m26368m = "transaction")
    public static final class c<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f224t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f225u;

        /* JADX INFO: renamed from: w */
        public int f227w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f225u = obj;
            this.f227w |= Integer.MIN_VALUE;
            return C0088l.this.m245g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a5.l$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PassthroughConnection", m26366f = "PassthroughConnectionPool.kt", m26367l = {89, 91}, m26368m = "usePrepared")
    public static final class d<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f228t;

        /* JADX INFO: renamed from: u */
        public Object f229u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f230v;

        /* JADX INFO: renamed from: x */
        public int f232x;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f230v = obj;
            this.f232x |= Integer.MIN_VALUE;
            return C0088l.this.mo240a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a5.l$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PassthroughConnection$usePrepared$2", m26366f = "PassthroughConnectionPool.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Object>, Object> {

        /* JADX INFO: renamed from: t */
        public int f233t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f235v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Function1<InterfaceC5641d, R> f236w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, Function1<? super InterfaceC5641d, ? extends R> function1, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f235v = str;
            this.f236w = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C0088l.this.new e(this.f235v, this.f236w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Exception {
            C5447c.m24843e();
            if (this.f233t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC5641d interfaceC5641dMo225w3 = C0088l.this.m244f().mo225w3(this.f235v);
            try {
                Object objInvoke = this.f236w.invoke(interfaceC5641dMo225w3);
                C9042a.m36932a(interfaceC5641dMo225w3, null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(interfaceC5641dMo225w3, th2);
                    throw th3;
                }
            }
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<Object> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: a5.l$f */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PassthroughConnection$withTransaction$2", m26366f = "PassthroughConnectionPool.kt", m26367l = {103}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function1<InterfaceC4681b<? super Object>, Object> {

        /* JADX INFO: renamed from: t */
        public int f237t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC13065g0.a f239v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> f240w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC13065g0.a aVar, Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f239v = aVar;
            this.f240w = function2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C0088l.this.new f(this.f239v, this.f240w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f237t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C0088l c0088l = C0088l.this;
            InterfaceC13065g0.a aVar = this.f239v;
            Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> function2 = this.f240w;
            this.f237t = 1;
            Object objM245g = c0088l.m245g(aVar, function2, this);
            return objM245g == objM24843e ? objM24843e : objM245g;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<Object> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0088l(@Nullable Function2<? super Function1<? super InterfaceC4681b<Object>, ? extends Object>, ? super InterfaceC4681b<Object>, ? extends Object> function2, @NotNull InterfaceC5639b delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.transactionWrapper = function2;
        this.delegate = delegate;
        this.nestedTransactionCount = new AtomicInteger(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p582y4.InterfaceC13076m
    @Nullable
    /* JADX INFO: renamed from: a */
    public <R> Object mo240a(@NotNull String str, @NotNull Function1<? super InterfaceC5641d, ? extends R> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) throws Exception {
        d dVar;
        Function2<Function1<? super InterfaceC4681b<Object>, ? extends Object>, InterfaceC4681b<Object>, Object> function2;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f232x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f232x = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objMo241b = dVar.f230v;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f232x;
        if (i11 == 0) {
            C13947o.m52701b(objMo241b);
            dVar.f228t = str;
            dVar.f229u = function1;
            dVar.f232x = 1;
            objMo241b = mo241b(dVar);
            if (objMo241b != objM24843e) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objMo241b);
            return objMo241b;
        }
        function1 = (Function1) dVar.f229u;
        str = (String) dVar.f228t;
        C13947o.m52701b(objMo241b);
        if (((Boolean) objMo241b).booleanValue() && (function2 = this.transactionWrapper) != null) {
            e eVar = new e(str, function1, null);
            dVar.f228t = null;
            dVar.f229u = null;
            dVar.f232x = 2;
            Object objInvoke = function2.invoke(eVar, dVar);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = this.delegate.mo225w3(str);
        try {
            R rInvoke = function1.invoke(interfaceC5641dMo225w3);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return rInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    @Override // p582y4.InterfaceC13065g0
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo241b(@NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C6005b.m26361a(this.currentTransactionType != null || this.delegate.mo218G());
    }

    @Override // p582y4.InterfaceC13065g0
    @Nullable
    /* JADX INFO: renamed from: c */
    public <R> Object mo242c(@NotNull InterfaceC13065g0.a aVar, @NotNull Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        Function2<Function1<? super InterfaceC4681b<Object>, ? extends Object>, InterfaceC4681b<Object>, Object> function3 = this.transactionWrapper;
        if (function3 == null) {
            return m245g(aVar, function2, interfaceC4681b);
        }
        Object objInvoke = function3.invoke(new f(aVar, function2, null), interfaceC4681b);
        C5447c.m24843e();
        return objInvoke;
    }

    @Override // p006a5.InterfaceC0093q
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public InterfaceC5639b getDelegate() {
        return this.delegate;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final InterfaceC5639b m244f() {
        return this.delegate;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00c6 A[Catch: SQLException -> 0x00c9, TryCatch #0 {SQLException -> 0x00c9, blocks: (B:56:0x00be, B:58:0x00c6, B:61:0x00cb), top: B:67:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final <R> Object m245g(InterfaceC13065g0.a aVar, Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super R> interfaceC4681b) throws Throwable {
        c cVar;
        InterfaceC0079c.a aVar2;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f227w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f227w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object objInvoke = cVar.f225u;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f227w;
        int i12 = 1;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objInvoke);
                int i13 = b.f223a[aVar.ordinal()];
                if (i13 == 1) {
                    C5638a.m25523a(this.delegate, "BEGIN DEFERRED TRANSACTION");
                } else if (i13 == 2) {
                    C5638a.m25523a(this.delegate, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i13 != 3) {
                        throw new C13944l();
                    }
                    C5638a.m25523a(this.delegate, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (this.nestedTransactionCount.incrementAndGet() > 0) {
                    this.currentTransactionType = aVar;
                }
                a aVar3 = new a();
                cVar.f224t = 1;
                cVar.f227w = 1;
                objInvoke = function2.invoke(aVar3, cVar);
                if (objInvoke == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = cVar.f224t;
                C13947o.m52701b(objInvoke);
            }
            if (this.nestedTransactionCount.decrementAndGet() == 0) {
                this.currentTransactionType = null;
            }
            if (i12 != 0) {
                C5638a.m25523a(this.delegate, "END TRANSACTION");
                return objInvoke;
            }
            C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterfaceC0079c.a) {
                    Object objM204a = th2.m204a();
                    if (this.nestedTransactionCount.decrementAndGet() == 0) {
                        this.currentTransactionType = null;
                    }
                    C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
                    return objM204a;
                }
                try {
                    throw th2;
                } catch (Throwable th3) {
                    aVar2 = th2;
                    th = th3;
                    if (this.nestedTransactionCount.decrementAndGet() == 0) {
                        this.currentTransactionType = null;
                    }
                    C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2 = null;
            }
            try {
                if (this.nestedTransactionCount.decrementAndGet() == 0) {
                    this.currentTransactionType = null;
                }
                C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
                throw th;
            } catch (SQLException e10) {
                if (aVar2 == null) {
                    throw e10;
                }
                C13927a.m52660a(aVar2, e10);
                throw th;
            }
        }
    }
}

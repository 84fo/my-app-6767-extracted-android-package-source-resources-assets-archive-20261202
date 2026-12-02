package p468u3;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.c0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, m29992d2 = {"Lu3/c0;", "Lu3/t;", BuildConfig.FLAVOR, "filePath", "<init>", "(Ljava/lang/String;)V", "T", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "block", "e", "(Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lkotlin/Function2;", BuildConfig.FLAVOR, "c", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "(Leu/b;)Ljava/lang/Object;", "d", "Ljava/lang/String;", "Lkv/a;", "b", "Lkv/a;", "mutex", "Lu3/b;", "Lu3/b;", "version", "Ldv/h;", BuildConfig.FLAVOR, "Ldv/h;", "()Ldv/h;", "updateNotifications", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11599c0 implements InterfaceC11624t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String filePath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C11596b version;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<Unit> updateNotifications;

    /* JADX INFO: renamed from: u3.c0$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.SingleProcessCoordinator", m26366f = "SingleProcessCoordinator.kt", m26367l = {66, RequestError.NO_DEV_KEY}, m26368m = "lock")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42427t;

        /* JADX INFO: renamed from: u */
        public Object f42428u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42429v;

        /* JADX INFO: renamed from: x */
        public int f42431x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42429v = obj;
            this.f42431x |= Integer.MIN_VALUE;
            return C11599c0.this.mo45023e(null, this);
        }
    }

    /* JADX INFO: renamed from: u3.c0$b */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.SingleProcessCoordinator", m26366f = "SingleProcessCoordinator.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "tryLock")
    public static final class b<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42432t;

        /* JADX INFO: renamed from: u */
        public boolean f42433u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42434v;

        /* JADX INFO: renamed from: x */
        public int f42436x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42434v = obj;
            this.f42436x |= Integer.MIN_VALUE;
            return C11599c0.this.mo45021c(null, this);
        }
    }

    /* JADX INFO: renamed from: u3.c0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", m26366f = "SingleProcessCoordinator.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super Unit>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42437t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new c(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f42437t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC3922i<? super Unit> interfaceC3922i, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C11599c0(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.mutex = C7389g.m30891b(false, 1, null);
        this.version = new C11596b(0);
        this.updateNotifications = C3924j.m20022w(new c(null));
    }

    @Override // p468u3.InterfaceC11624t
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45019a(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        return C6005b.m26363c(this.version.m45010b());
    }

    @Override // p468u3.InterfaceC11624t
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC3920h<Unit> mo45020b() {
        return this.updateNotifications;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p468u3.InterfaceC11624t
    @Nullable
    /* JADX INFO: renamed from: c */
    public <T> Object mo45021c(@NotNull Function2<? super Boolean, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        b bVar;
        InterfaceC7383a interfaceC7383a;
        Throwable th2;
        boolean z10;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f42436x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f42436x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f42434v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f42436x;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = bVar.f42433u;
            interfaceC7383a = (InterfaceC7383a) bVar.f42432t;
            try {
                C13947o.m52701b(obj);
                if (z10) {
                    interfaceC7383a.mo223f(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z10) {
                    interfaceC7383a.mo223f(null);
                }
                throw th2;
            }
        }
        C13947o.m52701b(obj);
        InterfaceC7383a interfaceC7383a2 = this.mutex;
        boolean zMo222e = interfaceC7383a2.mo222e(null);
        try {
            Boolean boolM26361a = C6005b.m26361a(zMo222e);
            bVar.f42432t = interfaceC7383a2;
            bVar.f42433u = zMo222e;
            bVar.f42436x = 1;
            Object objInvoke = function2.invoke(boolM26361a, bVar);
            if (objInvoke == objM24843e) {
                return objM24843e;
            }
            interfaceC7383a = interfaceC7383a2;
            obj = objInvoke;
            z10 = zMo222e;
            if (z10) {
                interfaceC7383a.mo223f(null);
            }
            return obj;
        } catch (Throwable th4) {
            interfaceC7383a = interfaceC7383a2;
            th2 = th4;
            z10 = zMo222e;
            if (z10) {
                interfaceC7383a.mo223f(null);
            }
            throw th2;
        }
    }

    @Override // p468u3.InterfaceC11624t
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo45022d(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        return C6005b.m26363c(this.version.m45012d());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p468u3.InterfaceC11624t
    @Nullable
    /* JADX INFO: renamed from: e */
    public <T> Object mo45023e(@NotNull Function1<? super InterfaceC4681b<? super T>, ? extends Object> function1, @NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        a aVar;
        InterfaceC7383a interfaceC7383a;
        Throwable th2;
        InterfaceC7383a interfaceC7383a2;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42431x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42431x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f42429v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42431x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                interfaceC7383a = this.mutex;
                aVar.f42427t = function1;
                aVar.f42428u = interfaceC7383a;
                aVar.f42431x = 1;
                if (interfaceC7383a.mo221d(null, aVar) != objM24843e) {
                }
                return objM24843e;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7383a2 = (InterfaceC7383a) aVar.f42427t;
                try {
                    C13947o.m52701b(obj);
                    interfaceC7383a2.mo223f(null);
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC7383a2.mo223f(null);
                    throw th2;
                }
            }
            InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) aVar.f42428u;
            Function1<? super InterfaceC4681b<? super T>, ? extends Object> function2 = (Function1) aVar.f42427t;
            C13947o.m52701b(obj);
            interfaceC7383a = interfaceC7383a3;
            function1 = function2;
            aVar.f42427t = interfaceC7383a;
            aVar.f42428u = null;
            aVar.f42431x = 2;
            Object objInvoke = function1.invoke(aVar);
            if (objInvoke != objM24843e) {
                InterfaceC7383a interfaceC7383a4 = interfaceC7383a;
                obj = objInvoke;
                interfaceC7383a2 = interfaceC7383a4;
                interfaceC7383a2.mo223f(null);
                return obj;
            }
            return objM24843e;
        } catch (Throwable th4) {
            InterfaceC7383a interfaceC7383a5 = interfaceC7383a;
            th2 = th4;
            interfaceC7383a2 = interfaceC7383a5;
            interfaceC7383a2.mo223f(null);
            throw th2;
        }
    }
}

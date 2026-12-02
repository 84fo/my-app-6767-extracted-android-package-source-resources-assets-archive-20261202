package p552x6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.Closeable;
import lu.C7713c;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8394e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p471u6.InterfaceC11659i;
import p471u6.NetworkRequest;
import p471u6.NetworkResponse;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, m29992d2 = {"Lx6/a;", "Lu6/i;", "Lmv/e$a;", "callFactory", "c", "(Lmv/e$a;)Lmv/e$a;", "T", "Lu6/o;", "request", "Lkotlin/Function2;", "Lu6/q;", "Leu/b;", BuildConfig.FLAVOR, "block", "e", "(Lmv/e$a;Lu6/o;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lmv/e$a;", "coil-network-okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12792a implements InterfaceC11659i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8394e.a callFactory;

    /* JADX INFO: renamed from: x6.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", m26366f = "utils.kt", m26367l = {24, 24, 25}, m26368m = "executeRequest-impl")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f46470A;

        /* JADX INFO: renamed from: t */
        public Object f46471t;

        /* JADX INFO: renamed from: u */
        public Object f46472u;

        /* JADX INFO: renamed from: v */
        public Object f46473v;

        /* JADX INFO: renamed from: w */
        public Object f46474w;

        /* JADX INFO: renamed from: x */
        public Object f46475x;

        /* JADX INFO: renamed from: y */
        public int f46476y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f46477z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46477z = obj;
            this.f46470A |= Integer.MIN_VALUE;
            return C12792a.m48670e(null, null, null, this);
        }
    }

    public /* synthetic */ C12792a(InterfaceC8394e.a aVar) {
        this.callFactory = aVar;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C12792a m48667b(InterfaceC8394e.a aVar) {
        return new C12792a(aVar);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC8394e.a m48668c(@NotNull InterfaceC8394e.a aVar) {
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m48669d(InterfaceC8394e.a aVar, Object obj) {
        return (obj instanceof C12792a) && Intrinsics.m30301c(aVar, ((C12792a) obj).getCallFactory());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: e */
    public static <T> Object m48670e(InterfaceC8394e.a aVar, @NotNull NetworkRequest networkRequest, @NotNull Function2<? super NetworkResponse, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        a aVar2;
        InterfaceC8394e.a aVar3;
        Function2<? super NetworkResponse, ? super InterfaceC4681b<? super T>, ? extends Object> function3;
        InterfaceC8394e.a aVar4;
        Closeable closeable;
        Closeable closeable2;
        Object objInvoke;
        if (interfaceC4681b instanceof a) {
            aVar2 = (a) interfaceC4681b;
            int i10 = aVar2.f46470A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f46470A = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(interfaceC4681b);
            }
        } else {
            aVar2 = new a(interfaceC4681b);
        }
        Object objM48684h = aVar2.f46477z;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar2.f46470A;
        if (i11 == 0) {
            C13947o.m52701b(objM48684h);
            aVar2.f46471t = C6015l.m26378a(aVar);
            aVar2.f46472u = C6015l.m26378a(networkRequest);
            aVar2.f46473v = function2;
            aVar2.f46474w = aVar;
            aVar2.f46470A = 1;
            objM48684h = C12796e.m48684h(networkRequest, aVar2);
            if (objM48684h != objM24843e) {
                aVar3 = aVar;
            }
            return objM24843e;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable2 = (Closeable) aVar2.f46474w;
                try {
                    C13947o.m52701b(objM48684h);
                    C7713c.m31849a(closeable2, null);
                    return objM48684h;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        C7713c.m31849a(closeable2, th);
                        throw th3;
                    }
                }
            }
            function3 = (Function2) aVar2.f46473v;
            networkRequest = (NetworkRequest) aVar2.f46472u;
            aVar4 = (InterfaceC8394e.a) aVar2.f46471t;
            C13947o.m52701b(objM48684h);
            closeable = (Closeable) objM48684h;
            try {
                C8401h0 c8401h0 = (C8401h0) closeable;
                NetworkResponse networkResponseM48683g = C12796e.m48683g(c8401h0);
                aVar2.f46471t = C6015l.m26378a(aVar4);
                aVar2.f46472u = C6015l.m26378a(networkRequest);
                aVar2.f46473v = C6015l.m26378a(function3);
                aVar2.f46474w = closeable;
                aVar2.f46475x = C6015l.m26378a(c8401h0);
                aVar2.f46476y = 0;
                aVar2.f46470A = 3;
                objInvoke = function3.invoke(networkResponseM48683g, aVar2);
                if (objInvoke != objM24843e) {
                    objM48684h = objInvoke;
                    closeable2 = closeable;
                    C7713c.m31849a(closeable2, null);
                    return objM48684h;
                }
                return objM24843e;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        aVar = (InterfaceC8394e.a) aVar2.f46474w;
        function2 = (Function2) aVar2.f46473v;
        networkRequest = (NetworkRequest) aVar2.f46472u;
        aVar3 = (InterfaceC8394e.a) aVar2.f46471t;
        C13947o.m52701b(objM48684h);
        InterfaceC8394e interfaceC8394eMo34289a = aVar.mo34289a((C8397f0) objM48684h);
        aVar2.f46471t = C6015l.m26378a(aVar3);
        aVar2.f46472u = C6015l.m26378a(networkRequest);
        aVar2.f46473v = function2;
        aVar2.f46474w = null;
        aVar2.f46470A = 2;
        objM48684h = C12793b.m48674a(interfaceC8394eMo34289a, aVar2);
        if (objM48684h != objM24843e) {
            function3 = function2;
            aVar4 = aVar3;
            closeable = (Closeable) objM48684h;
            C8401h0 c8401h1 = (C8401h0) closeable;
            NetworkResponse networkResponseM48683g2 = C12796e.m48683g(c8401h1);
            aVar2.f46471t = C6015l.m26378a(aVar4);
            aVar2.f46472u = C6015l.m26378a(networkRequest);
            aVar2.f46473v = C6015l.m26378a(function3);
            aVar2.f46474w = closeable;
            aVar2.f46475x = C6015l.m26378a(c8401h1);
            aVar2.f46476y = 0;
            aVar2.f46470A = 3;
            objInvoke = function3.invoke(networkResponseM48683g2, aVar2);
            if (objInvoke != objM24843e) {
                objM48684h = objInvoke;
                closeable2 = closeable;
                C7713c.m31849a(closeable2, null);
                return objM48684h;
            }
        }
        return objM24843e;
    }

    /* JADX INFO: renamed from: f */
    public static int m48671f(InterfaceC8394e.a aVar) {
        return aVar.hashCode();
    }

    /* JADX INFO: renamed from: g */
    public static String m48672g(InterfaceC8394e.a aVar) {
        return "CallFactoryNetworkClient(callFactory=" + aVar + ')';
    }

    @Override // p471u6.InterfaceC11659i
    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> Object mo45171a(@NotNull NetworkRequest networkRequest, @NotNull Function2<? super NetworkResponse, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m48670e(this.callFactory, networkRequest, function2, interfaceC4681b);
    }

    public boolean equals(Object other) {
        return m48669d(this.callFactory, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ InterfaceC8394e.a getCallFactory() {
        return this.callFactory;
    }

    public int hashCode() {
        return m48671f(this.callFactory);
    }

    public String toString() {
        return m48672g(this.callFactory);
    }
}

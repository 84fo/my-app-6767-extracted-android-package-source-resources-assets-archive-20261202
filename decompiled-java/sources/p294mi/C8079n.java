package p294mi;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import mv.InterfaceC8415r;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0992j;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1060z;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1052x;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mi.n */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R,\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lmi/n;", "Lmv/r;", "systemDns", "<init>", "(Lmv/r;)V", BuildConfig.FLAVOR, "hostname", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "Ljava/net/InetAddress;", "a", "(Ljava/lang/String;)Ljava/util/List;", "f", "()V", "c", "Lmv/r;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lav/x;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "prewarmingFutures", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8079n implements InterfaceC8415r {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C8079n f30248f = new C8079n(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8415r systemDns;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, InterfaceC1052x<List<InetAddress>>> prewarmingFutures;

    /* JADX INFO: renamed from: mi.n$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Lmi/n$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmi/n;", "Instance", "Lmi/n;", "a", "()Lmi/n;", "getInstance$annotations", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C8079n m32899a() {
            return C8079n.f30248f;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: mi.n$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "Ljava/net/InetAddress;", "<anonymous>", "(Lav/p0;)Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.http.PrewarmableDnsResolver$lookup$1", m26366f = "PrewarmableDnsResolver.kt", m26367l = {79}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super List<? extends InetAddress>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30251t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC1052x<List<InetAddress>> f30252u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8079n f30253v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f30254w;

        /* JADX INFO: renamed from: mi.n$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.http.PrewarmableDnsResolver$lookup$1$1", m26366f = "PrewarmableDnsResolver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f30255t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC1052x<List<InetAddress>> f30256u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C8079n f30257v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ String f30258w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1052x<List<InetAddress>> interfaceC1052x, C8079n c8079n, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f30256u = interfaceC1052x;
                this.f30257v = c8079n;
                this.f30258w = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f30256u, this.f30257v, this.f30258w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f30255t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                try {
                    this.f30256u.mo5956s(this.f30257v.systemDns.mo32896a(this.f30258w));
                } catch (UnknownHostException unused) {
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1052x<List<InetAddress>> interfaceC1052x, C8079n c8079n, String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30252u = interfaceC1052x;
            this.f30253v = c8079n;
            this.f30254w = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f30252u, this.f30253v, this.f30254w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<? extends InetAddress>> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30251t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C0997k.m5804d(C1025q0.m5911a(C0979g1.m5662b()), null, null, new a(this.f30252u, this.f30253v, this.f30254w, null), 3, null);
            InterfaceC1052x<List<InetAddress>> interfaceC1052x = this.f30252u;
            this.f30251t = 1;
            Object objMo5954y = interfaceC1052x.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }
    }

    /* JADX INFO: renamed from: mi.n$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.http.PrewarmableDnsResolver$prewarmIOThread$1", m26366f = "PrewarmableDnsResolver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30259t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f30259t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return Unit.f28062a;
        }
    }

    public C8079n(@NotNull InterfaceC8415r systemDns) {
        Intrinsics.checkNotNullParameter(systemDns, "systemDns");
        this.systemDns = systemDns;
        this.prewarmingFutures = new ConcurrentHashMap<>();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C8079n m32895d() {
        return INSTANCE.m32899a();
    }

    @Override // mv.InterfaceC8415r
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<InetAddress> mo32896a(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        InterfaceC1052x<List<InetAddress>> interfaceC1052x = this.prewarmingFutures.get(hostname);
        if (interfaceC1052x == null) {
            return this.systemDns.mo32896a(hostname);
        }
        try {
            return interfaceC1052x.mo5616d() ? interfaceC1052x.mo5953f() : (List) C0992j.m5717b(null, new b(interfaceC1052x, this, hostname, null), 1, null);
        } catch (UnknownHostException unused) {
            return this.systemDns.mo32896a(hostname);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m32897e(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        InterfaceC1052x<List<InetAddress>> interfaceC1052xM5961c = C1060z.m5961c(null, 1, null);
        if (this.prewarmingFutures.putIfAbsent(hostname, interfaceC1052xM5961c) == null) {
            try {
                m32898f();
                interfaceC1052xM5961c.mo5956s(this.systemDns.mo32896a(hostname));
            } catch (UnknownHostException e10) {
                if (interfaceC1052xM5961c.mo5955r(e10)) {
                    this.prewarmingFutures.remove(hostname, interfaceC1052xM5961c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m32898f() {
        C0997k.m5804d(C1025q0.m5911a(C0979g1.m5662b()), null, null, new c(null), 3, null);
    }

    public /* synthetic */ C8079n(InterfaceC8415r interfaceC8415r, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? InterfaceC8415r.f32172b : interfaceC8415r);
    }
}

package ai;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.roblox.client.JNIAAssetManagerSetup;
import com.roblox.client.RobloxApplication;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.webrtc.WebRtcLoader;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.C1061z0;
import p019av.C1063z2;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p047ce.AbstractC1543e;
import p047ce.C1539c;
import p047ce.C1541d;
import p047ce.InterfaceC1536b;
import p047ce.InterfaceC1545f;
import p130fe.C5162b;
import p140fu.C5446b;
import p140fu.C5447c;
import p311nk.C8770c;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ai.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ;\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000205008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00103R4\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b088\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010\u0003\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, m29992d2 = {"Lai/h;", "Lce/f;", "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lai/a;", "policies", BuildConfig.FLAVOR, "r", "(Ljava/util/Map;)V", "moduleName", "m", "(Ljava/lang/String;)V", "l", BuildConfig.FLAVOR, "k", "(Ljava/lang/String;)Z", "y", "()Z", "loadIntoProcess", "i", "(Ljava/lang/String;ZLeu/b;)Ljava/lang/Object;", "Lce/e;", "state", "v", "(Lce/e;)V", "t", BuildConfig.FLAVOR, "moduleNames", "s", "(Ljava/util/List;)Ljava/lang/String;", "status", BuildConfig.FLAVOR, "retryAttempt", "installDurationBucket", "w", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "Lce/b;", "b", "Lce/b;", "splitInstallManager", "c", "Ljava/util/List;", "standardFields", "d", "Ljava/util/Map;", "retryPolicies", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicInteger;", "e", "Ljava/util/concurrent/ConcurrentHashMap;", "retryCounts", BuildConfig.FLAVOR, "f", "downloadRequestedAtMs", "Lkotlin/Function1;", "g", "Lkotlin/jvm/functions/Function1;", "getLoadWebRtcLibrary$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function1;", "setLoadWebRtcLibrary$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function1;)V", "getLoadWebRtcLibrary$NativeShell_googleProdRelease$annotations", "loadWebRtcLibrary", "Lav/p0;", "h", "Lav/p0;", "retryScope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0192h implements InterfaceC1545f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0192h f579a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static InterfaceC1536b splitInstallManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> standardFields;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static Map<String, ExpBackOffRetryPolicy> retryPolicies;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, AtomicInteger> retryCounts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> downloadRequestedAtMs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super String, Unit> loadWebRtcLibrary;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC1021p0 retryScope;

    /* JADX INFO: renamed from: ai.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.featuredelivery.RobloxFeatureDelivery", m26366f = "RobloxFeatureDelivery.kt", m26367l = {396}, m26368m = "awaitModuleInstalled", m26369v = 1)
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f587A;

        /* JADX INFO: renamed from: t */
        public Object f588t;

        /* JADX INFO: renamed from: u */
        public Object f589u;

        /* JADX INFO: renamed from: v */
        public Object f590v;

        /* JADX INFO: renamed from: w */
        public boolean f591w;

        /* JADX INFO: renamed from: x */
        public int f592x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f593y;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f593y = obj;
            this.f587A |= Integer.MIN_VALUE;
            return C0192h.this.m637i(null, false, this);
        }
    }

    /* JADX INFO: renamed from: ai.h$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC1545f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f595a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC1012n<Unit> f596b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AtomicBoolean f597c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f598d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, InterfaceC1012n<? super Unit> interfaceC1012n, AtomicBoolean atomicBoolean, boolean z10) {
            this.f595a = str;
            this.f596b = interfaceC1012n;
            this.f597c = atomicBoolean;
            this.f598d = z10;
        }

        @Override // p558xd.InterfaceC12833a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void mo636a(AbstractC1543e state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state.mo8298i() == 5 && state.m8295f().contains(this.f595a)) {
                C0192h.m624j(this.f596b, this.f597c, this.f598d, this.f595a);
            }
        }
    }

    /* JADX INFO: renamed from: ai.h$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.featuredelivery.RobloxFeatureDelivery$onStateUpdate$2$1", m26366f = "RobloxFeatureDelivery.kt", m26367l = {275}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f599t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f600u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f601v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, String str, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f600u = j10;
            this.f601v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f600u, this.f601v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f599t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f600u;
                this.f599t = 1;
                if (C1061z0.m5964b(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            String str = this.f601v;
            Intrinsics.checkNotNull(str);
            C0192h.m627m(str);
            return Unit.f28062a;
        }
    }

    static {
        C0192h c0192h = new C0192h();
        f579a = c0192h;
        standardFields = C7218o.m30201d(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);
        retryPolicies = C7211k0.m30117j();
        retryCounts = new ConcurrentHashMap<>();
        downloadRequestedAtMs = new ConcurrentHashMap<>();
        loadWebRtcLibrary = new Function1() { // from class: ai.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0192h.m633u((String) obj);
            }
        };
        retryScope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));
        Context contextM15178f = RobloxApplication.m15178f();
        InterfaceC1536b interfaceC1536bM24102a = C1336h.m7066a().mo7312i3() ? C5162b.m24102a(contextM15178f) : C1539c.m8276a(contextM15178f);
        interfaceC1536bM24102a.mo8272c(c0192h);
        Intrinsics.checkNotNullExpressionValue(interfaceC1536bM24102a, "apply(...)");
        splitInstallManager = interfaceC1536bM24102a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m624j(InterfaceC1012n<? super Unit> interfaceC1012n, AtomicBoolean atomicBoolean, boolean z10, String str) {
        if (interfaceC1012n.mo5839b() && atomicBoolean.compareAndSet(false, true)) {
            if (z10) {
                Context contextM15178f = RobloxApplication.m15178f();
                Intrinsics.checkNotNullExpressionValue(contextM15178f, "getAppContext(...)");
                C0194j.m644a(contextM15178f);
            }
            Log.i("rbx.featuredelivery", "awaitModuleInstalled: " + str + " installed");
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
        }
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m625k(@NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        InterfaceC1536b interfaceC1536b = splitInstallManager;
        if (interfaceC1536b == null) {
            Intrinsics.m30319u("splitInstallManager");
            interfaceC1536b = null;
        }
        return interfaceC1536b.mo8271b().contains(moduleName);
    }

    /* JADX INFO: renamed from: l */
    public static final void m626l(@NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        InterfaceC1536b interfaceC1536b = splitInstallManager;
        if (interfaceC1536b == null) {
            Intrinsics.m30319u("splitInstallManager");
            interfaceC1536b = null;
        }
        interfaceC1536b.mo8274e(C7218o.m30201d(moduleName));
    }

    /* JADX INFO: renamed from: m */
    public static final void m627m(@NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (m625k(moduleName)) {
            Log.i("rbx.featuredelivery", "Module already installed: " + moduleName);
            return;
        }
        downloadRequestedAtMs.putIfAbsent(moduleName, Long.valueOf(SystemClock.elapsedRealtime()));
        C1541d c1541dM8288b = C1541d.m8282c().m8287a(moduleName).m8288b();
        Intrinsics.checkNotNullExpressionValue(c1541dM8288b, "build(...)");
        InterfaceC1536b interfaceC1536b = splitInstallManager;
        if (interfaceC1536b == null) {
            Intrinsics.m30319u("splitInstallManager");
            interfaceC1536b = null;
        }
        Task<Integer> taskMo8273d = interfaceC1536b.mo8273d(c1541dM8288b);
        final Function1 function1 = new Function1() { // from class: ai.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0192h.m628n((Integer) obj);
            }
        };
        taskMo8273d.mo12263g(new InterfaceC11284g() { // from class: ai.e
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                C0192h.m629o(function1, obj);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: ai.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                C0192h.m630p(task);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: ai.g
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                C0192h.m631q(exc);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m628n(Integer num) {
        Log.i("rbx.featuredelivery", "Module download started: " + num);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final void m629o(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: p */
    public static final void m630p(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.i("rbx.featuredelivery", "Module download completed");
    }

    /* JADX INFO: renamed from: q */
    public static final void m631q(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.e("rbx.featuredelivery", "Module download failed", e10);
    }

    /* JADX INFO: renamed from: r */
    public static final void m632r(@NotNull Map<String, ExpBackOffRetryPolicy> policies) {
        Intrinsics.checkNotNullParameter(policies, "policies");
        retryPolicies = policies;
        retryCounts.clear();
        Iterator<T> it = policies.keySet().iterator();
        while (it.hasNext()) {
            retryCounts.put((String) it.next(), new AtomicInteger(0));
        }
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m633u(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebRtcLoader.initialize(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m634x(C0192h c0192h, String str, List list, int i10, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        c0192h.m641w(str, list, i10, str2);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m635y() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, ai.h$b, ce.f] */
    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object m637i(String str, boolean z10, InterfaceC4681b interfaceC4681b) throws Throwable {
        a aVar;
        C7250c0 c7250c0;
        InterfaceC1545f interfaceC1545f;
        InterfaceC1536b interfaceC1536b;
        InterfaceC1545f interfaceC1545f2;
        InterfaceC1536b interfaceC1536b2;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f587A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f587A = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f593y;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f587A;
        InterfaceC1536b interfaceC1536b3 = null;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c0 = (C7250c0) aVar.f589u;
            try {
                C13947o.m52701b(obj);
                interfaceC1545f2 = (InterfaceC1545f) c7250c0.f28156a;
                if (interfaceC1545f2 != null) {
                    interfaceC1536b2 = splitInstallManager;
                    if (interfaceC1536b2 == null) {
                        Intrinsics.m30319u("splitInstallManager");
                    } else {
                        interfaceC1536b3 = interfaceC1536b2;
                    }
                    interfaceC1536b3.mo8275f(interfaceC1545f2);
                }
                return Unit.f28062a;
            } catch (Throwable th2) {
                th = th2;
                interfaceC1545f = (InterfaceC1545f) c7250c0.f28156a;
                if (interfaceC1545f != null) {
                    interfaceC1536b = splitInstallManager;
                    if (interfaceC1536b == null) {
                        Intrinsics.m30319u("splitInstallManager");
                    } else {
                        interfaceC1536b3 = interfaceC1536b;
                    }
                    interfaceC1536b3.mo8275f(interfaceC1545f);
                }
                throw th;
            }
        }
        C13947o.m52701b(obj);
        C7250c0 c7250c1 = new C7250c0();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            aVar.f588t = str;
            aVar.f589u = c7250c1;
            aVar.f590v = atomicBoolean;
            aVar.f591w = z10;
            aVar.f592x = 0;
            aVar.f587A = 1;
            C1020p c1020p = new C1020p(C5446b.m24841c(aVar), 1);
            c1020p.m5884G();
            ?? bVar = new b(str, c1020p, atomicBoolean, z10);
            c7250c1.f28156a = bVar;
            InterfaceC1536b interfaceC1536b4 = splitInstallManager;
            InterfaceC1536b interfaceC1536b5 = interfaceC1536b4;
            if (interfaceC1536b4 == null) {
                Intrinsics.m30319u("splitInstallManager");
                interfaceC1536b5 = 0;
            }
            interfaceC1536b5.mo8272c(bVar);
            if (m625k(str)) {
                m624j(c1020p, atomicBoolean, z10, str);
            }
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(aVar);
            }
            if (objM5908y == objM24843e) {
                return objM24843e;
            }
            c7250c0 = c7250c1;
            interfaceC1545f2 = (InterfaceC1545f) c7250c0.f28156a;
            if (interfaceC1545f2 != null) {
                interfaceC1536b2 = splitInstallManager;
                if (interfaceC1536b2 == null) {
                    Intrinsics.m30319u("splitInstallManager");
                } else {
                    interfaceC1536b3 = interfaceC1536b2;
                }
                interfaceC1536b3.mo8275f(interfaceC1545f2);
            }
            return Unit.f28062a;
        } catch (Throwable th3) {
            th = th3;
            c7250c0 = c7250c1;
            interfaceC1545f = (InterfaceC1545f) c7250c0.f28156a;
            if (interfaceC1545f != null) {
                interfaceC1536b = splitInstallManager;
                if (interfaceC1536b == null) {
                    Intrinsics.m30319u("splitInstallManager");
                } else {
                    interfaceC1536b3 = interfaceC1536b;
                }
                interfaceC1536b3.mo8275f(interfaceC1545f);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final String m638s(List<String> moduleNames) {
        Long lRemove;
        Iterator<T> it = moduleNames.iterator();
        do {
            if (!it.hasNext()) {
                lRemove = null;
                break;
            }
            lRemove = downloadRequestedAtMs.remove((String) it.next());
        } while (lRemove == null);
        if (lRemove == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - lRemove.longValue();
        if (jElapsedRealtime < 5000) {
            return "lt5s";
        }
        if (jElapsedRealtime < 15000) {
            return "5to15s";
        }
        return jElapsedRealtime < 60000 ? "15to60s" : "gte60s";
    }

    /* JADX INFO: renamed from: t */
    public final void m639t() {
        Context contextM15178f = RobloxApplication.m15178f();
        Intrinsics.checkNotNull(contextM15178f);
        C0194j.m644a(contextM15178f);
        String strM609f = C0186b.m609f(contextM15178f, "robloxwebrtc", null, 4, null);
        if (strM609f != null) {
            loadWebRtcLibrary.invoke(strM609f);
            m634x(this, "WebRtcLoadRequested", C7218o.m30201d("webrtcsdk"), 0, null, 12, null);
        } else {
            Log.w("rbx.featuredelivery", "Installed webrtcsdk but could not resolve librobloxwebrtc.so");
            m634x(this, "WebRtcResolvePathFailed", C7218o.m30201d("webrtcsdk"), 0, null, 12, null);
        }
    }

    @Override // p558xd.InterfaceC12833a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo636a(@NotNull AbstractC1543e state) {
        AtomicInteger atomicIntegerPutIfAbsent;
        Intrinsics.checkNotNullParameter(state, "state");
        switch (state.mo8298i()) {
            case 0:
                Log.i("rbx.featuredelivery", "Status: UNKNOWN for module " + state.m8295f());
                List<String> listM8295f = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f, "moduleNames(...)");
                m634x(this, "Unknown", listM8295f, 0, null, 12, null);
                break;
            case 1:
                Log.i("rbx.featuredelivery", "Status: PENDING for module " + state.m8295f());
                List<String> listM8295f2 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f2, "moduleNames(...)");
                m634x(this, "Pending", listM8295f2, 0, null, 12, null);
                break;
            case 2:
                Log.i("rbx.featuredelivery", state.mo8299j() == 0 ? "Downloading " + state.m8295f() : "Downloading " + state.m8295f() + ", " + ((state.mo8291a() * ((long) 100)) / state.mo8299j()) + "%");
                List<String> listM8295f3 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f3, "moduleNames(...)");
                m634x(this, "Downloading", listM8295f3, 0, null, 12, null);
                break;
            case 3:
                Log.i("rbx.featuredelivery", "Status: DOWNLOADED for module " + state.m8295f());
                List<String> listM8295f4 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f4, "moduleNames(...)");
                m634x(this, "Downloaded", listM8295f4, 0, null, 12, null);
                break;
            case 4:
                Log.i("rbx.featuredelivery", "Installing " + state.m8295f());
                List<String> listM8295f5 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f5, "moduleNames(...)");
                m634x(this, "Installing", listM8295f5, 0, null, 12, null);
                break;
            case 5:
                Log.i("rbx.featuredelivery", "Installed " + state.m8295f());
                List<String> listM8295f6 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f6, "moduleNames(...)");
                List<String> listM8295f7 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f7, "moduleNames(...)");
                m634x(this, "Installed", listM8295f6, 0, m638s(listM8295f7), 4, null);
                if (C1336h.m7066a().mo7210U3()) {
                    List<String> listM8295f8 = state.m8295f();
                    Intrinsics.checkNotNullExpressionValue(listM8295f8, "moduleNames(...)");
                    Iterator<T> it = listM8295f8.iterator();
                    while (it.hasNext()) {
                        AtomicInteger atomicInteger = retryCounts.get((String) it.next());
                        if (atomicInteger != null) {
                            atomicInteger.set(0);
                        }
                    }
                }
                JNIAAssetManagerSetup.m15162a(RobloxApplication.m15178f());
                if (state.m8295f().contains("webrtcsdk")) {
                    m639t();
                }
                break;
            case 6:
                Log.e("rbx.featuredelivery", "Status: Failed for module " + state.m8295f() + ", errorCode=" + state.mo8292c());
                List<String> listM8295f9 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f9, "moduleNames(...)");
                m634x(this, "Failed", listM8295f9, 0, null, 12, null);
                if (C1336h.m7066a().mo7210U3()) {
                    List<String> listM8295f10 = state.m8295f();
                    Intrinsics.checkNotNullExpressionValue(listM8295f10, "moduleNames(...)");
                    for (String str : listM8295f10) {
                        ExpBackOffRetryPolicy expBackOffRetryPolicy = retryPolicies.get(str);
                        if (expBackOffRetryPolicy != null) {
                            ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = retryCounts;
                            AtomicInteger atomicInteger2 = concurrentHashMap.get(str);
                            if (atomicInteger2 == null && (atomicIntegerPutIfAbsent = concurrentHashMap.putIfAbsent(str, (atomicInteger2 = new AtomicInteger(0)))) != null) {
                                atomicInteger2 = atomicIntegerPutIfAbsent;
                            }
                            AtomicInteger atomicInteger3 = atomicInteger2;
                            if (C0193i.f602a.contains(Integer.valueOf(state.mo8292c()))) {
                                int andIncrement = atomicInteger3.getAndIncrement();
                                if (andIncrement < expBackOffRetryPolicy.getMaxRetries()) {
                                    long baseDelayMs = expBackOffRetryPolicy.getBaseDelayMs() * (1 << andIncrement);
                                    Log.i("rbx.featuredelivery", "Scheduling " + str + " retry #" + (andIncrement + 1) + " in " + baseDelayMs + "ms");
                                    C0997k.m5804d(retryScope, null, null, new c(baseDelayMs, str, null), 3, null);
                                } else {
                                    Log.e("rbx.featuredelivery", str + ": max retries exhausted after " + andIncrement + " attempts");
                                    C0192h c0192h = f579a;
                                    List<String> listM8295f11 = state.m8295f();
                                    Intrinsics.checkNotNullExpressionValue(listM8295f11, "moduleNames(...)");
                                    m634x(c0192h, "RetryExhausted", listM8295f11, andIncrement, null, 8, null);
                                }
                            } else {
                                Log.e("rbx.featuredelivery", str + ": non-retryable error " + state.mo8292c());
                                C0192h c0192h2 = f579a;
                                List<String> listM8295f12 = state.m8295f();
                                Intrinsics.checkNotNullExpressionValue(listM8295f12, "moduleNames(...)");
                                m634x(c0192h2, "PermanentFailure", listM8295f12, 0, null, 12, null);
                            }
                        }
                    }
                } else {
                    Log.i("rbx.featuredelivery", "Retry disabled globally via kill switch");
                }
                break;
            case 7:
                Log.i("rbx.featuredelivery", "Status: CANCELED for module " + state.m8295f());
                List<String> listM8295f13 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f13, "moduleNames(...)");
                m634x(this, "Canceled", listM8295f13, 0, null, 12, null);
                break;
            case 8:
                Log.i("rbx.featuredelivery", "REQUIRES_USER_CONFIRMATION is unsupported " + state.m8295f());
                List<String> listM8295f14 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f14, "moduleNames(...)");
                m634x(this, "Requires User Confirmation", listM8295f14, 0, null, 12, null);
                break;
            case 9:
                Log.i("rbx.featuredelivery", "Status: CANCELING for module " + state.m8295f());
                List<String> listM8295f15 = state.m8295f();
                Intrinsics.checkNotNullExpressionValue(listM8295f15, "moduleNames(...)");
                m634x(this, "Canceling", listM8295f15, 0, null, 12, null);
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m641w(String status, List<String> moduleNames, int retryAttempt, String installDurationBucket) {
        List<Pair<String, String>> listX0;
        List<String> listM30201d = C7218o.m30201d(RobloxTelemetryEventConfig.POINTS_BACKEND);
        List<Pair<String, String>> listM30218n = C1336h.m7066a().mo7377r5() ? C7220p.m30218n(new Pair("fingerprint", Build.FINGERPRINT), new Pair("lib_status", status), new Pair("module_names", CollectionsKt.m30042m0(moduleNames, ",", null, null, 0, null, null, 62, null)), new Pair("retry_attempt", String.valueOf(retryAttempt)), new Pair("user_id", String.valueOf(C8770c.m36077c().m36086j()))) : C7220p.m30218n(new Pair("fingerprint", Build.FINGERPRINT), new Pair("lib_status", status), new Pair("module_names", CollectionsKt.m30042m0(moduleNames, ",", null, null, 0, null, null, 62, null)), new Pair("retry_attempt", String.valueOf(retryAttempt)));
        if (installDurationBucket != null && (listX0 = CollectionsKt.m30053x0(listM30218n, new Pair("install_duration", installDurationBucket))) != null) {
            listM30218n = listX0;
        }
        RobloxTelemetryEvent robloxTelemetryEventM16290b = RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(listM30201d).mo16249e(C1336h.m7066a().mo7199T()).mo16248d("roblox_feature_delivery").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(standardFields).mo16251c(listM30218n).m16292b()).m16290b();
        Intrinsics.checkNotNullExpressionValue(robloxTelemetryEventM16290b, "build(...)");
        LoggingProtocol.m16517j(robloxTelemetryEventM16290b);
    }
}

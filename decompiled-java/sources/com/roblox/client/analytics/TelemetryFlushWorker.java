package com.roblox.client.analytics;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC0839c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bi.C1336h;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.analytics.TelemetryFlushWorker;
import com.roblox.engine.jni.NativeReportingInterface;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0972f;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13140z;
import p583y5.EnumC13101f0;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u001b2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R.\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u000e\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u001c"}, m29992d2 = {"Lcom/roblox/client/analytics/TelemetryFlushWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "a", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "setNativeFlushV1$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function0;)V", "getNativeFlushV1$NativeShell_googleProdRelease$annotations", "()V", "nativeFlushV1", "b", "f", "setNativeFlushV2$NativeShell_googleProdRelease", "getNativeFlushV2$NativeShell_googleProdRelease$annotations", "nativeFlushV2", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TelemetryFlushWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> nativeFlushV1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> nativeFlushV2;

    /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lcom/roblox/client/analytics/TelemetryFlushWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "WORK_NAME", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15215a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C13140z.a aVarM50158k = new C13140z.a(TelemetryFlushWorker.class).m50158k(new C13096d(EnumC13136x.CONNECTED, false, false, false, 14, null));
            if (Build.VERSION.SDK_INT >= 31) {
                aVarM50158k.m50159l(EnumC13101f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
            }
            C13140z c13140zM50151b = aVarM50158k.m50151b();
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("TelemetryFlushUniqueWork", EnumC13108j.REPLACE, c13140zM50151b);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.TelemetryFlushWorker", m26366f = "TelemetryFlushWorker.kt", m26367l = {RequestError.NO_DEV_KEY}, m26368m = "doWork", m26369v = 1)
    public static final class C2936b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f11540t;

        /* JADX INFO: renamed from: v */
        public int f11542v;

        public C2936b(InterfaceC4681b<? super C2936b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11540t = obj;
            this.f11542v |= Integer.MIN_VALUE;
            return TelemetryFlushWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.TelemetryFlushWorker$doWork$2", m26366f = "TelemetryFlushWorker.kt", m26367l = {42}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2937c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11543t;

        /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.analytics.TelemetryFlushWorker$doWork$2$1", m26366f = "TelemetryFlushWorker.kt", m26367l = {59}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f11545t;

            /* JADX INFO: renamed from: u */
            public int f11546u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f11547v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ TelemetryFlushWorker f11548w;

            /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$c$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.roblox.client.analytics.TelemetryFlushWorker$doWork$2$1$flushes$1$1", m26366f = "TelemetryFlushWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class C14010a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

                /* JADX INFO: renamed from: t */
                public int f11549t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f11550u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ TelemetryFlushWorker f11551v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14010a(TelemetryFlushWorker telemetryFlushWorker, InterfaceC4681b<? super C14010a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f11551v = telemetryFlushWorker;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    C14010a c14010a = new C14010a(this.f11551v, interfaceC4681b);
                    c14010a.f11550u = obj;
                    return c14010a;
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                    return ((C14010a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    Object objM52691b;
                    C5447c.m24843e();
                    if (this.f11549t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    TelemetryFlushWorker telemetryFlushWorker = this.f11551v;
                    try {
                        C13946n.Companion companion = C13946n.INSTANCE;
                        telemetryFlushWorker.m15213e().invoke();
                        objM52691b = C13946n.m52691b(Unit.f28062a);
                    } catch (Throwable th2) {
                        C13946n.Companion companion2 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                    }
                    Throwable thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        C9721q.m38946f("TelemetryFlushWorker", "V1 telemetry flush failed: " + thM52694e.getMessage(), thM52694e);
                    }
                    return C6005b.m26361a(C13946n.m52696g(objM52691b));
                }
            }

            /* JADX INFO: renamed from: com.roblox.client.analytics.TelemetryFlushWorker$c$a$b */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.roblox.client.analytics.TelemetryFlushWorker$doWork$2$1$flushes$1$2", m26366f = "TelemetryFlushWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

                /* JADX INFO: renamed from: t */
                public int f11552t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f11553u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ TelemetryFlushWorker f11554v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(TelemetryFlushWorker telemetryFlushWorker, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f11554v = telemetryFlushWorker;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    b bVar = new b(this.f11554v, interfaceC4681b);
                    bVar.f11553u = obj;
                    return bVar;
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                    return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    Object objM52691b;
                    C5447c.m24843e();
                    if (this.f11552t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    TelemetryFlushWorker telemetryFlushWorker = this.f11554v;
                    try {
                        C13946n.Companion companion = C13946n.INSTANCE;
                        telemetryFlushWorker.m15214f().invoke();
                        objM52691b = C13946n.m52691b(Unit.f28062a);
                    } catch (Throwable th2) {
                        C13946n.Companion companion2 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                    }
                    Throwable thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        C9721q.m38946f("TelemetryFlushWorker", "V2 telemetry flush failed: " + thM52694e.getMessage(), thM52694e);
                    }
                    return C6005b.m26361a(C13946n.m52696g(objM52691b));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TelemetryFlushWorker telemetryFlushWorker, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11548w = telemetryFlushWorker;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f11548w, interfaceC4681b);
                aVar.f11547v = obj;
                return aVar;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                AbstractC0839c.a aVarM5057a;
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f11547v;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f11546u;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    TelemetryFlushWorker telemetryFlushWorker = this.f11548w;
                    List listM30200c = C7218o.m30200c();
                    if (C1336h.m7066a().mo7195S2()) {
                        listM30200c.add(C0997k.m5802b(interfaceC1021p0, null, null, new C14010a(telemetryFlushWorker, null), 3, null));
                    }
                    if (C1336h.m7066a().mo7287f()) {
                        listM30200c.add(C0997k.m5802b(interfaceC1021p0, null, null, new b(telemetryFlushWorker, null), 3, null));
                    }
                    List listM30198a = C7218o.m30198a(listM30200c);
                    this.f11547v = C6015l.m26378a(interfaceC1021p0);
                    this.f11545t = C6015l.m26378a(listM30198a);
                    this.f11546u = 1;
                    obj = C0972f.m5650a(listM30198a, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                Iterable iterable = (Iterable) obj;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    aVarM5057a = AbstractC0839c.a.m5060d();
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue()) {
                            aVarM5057a = AbstractC0839c.a.m5057a();
                        }
                    }
                    aVarM5057a = AbstractC0839c.a.m5060d();
                }
                Intrinsics.checkNotNull(aVarM5057a);
                return aVarM5057a;
            }
        }

        public C2937c(InterfaceC4681b<? super C2937c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return TelemetryFlushWorker.this.new C2937c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C2937c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f11543t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            a aVar = new a(TelemetryFlushWorker.this, null);
            this.f11543t = 1;
            Object objM5917g = C1025q0.m5917g(aVar, this);
            return objM5917g == objM24843e ? objM24843e : objM5917g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TelemetryFlushWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.nativeFlushV1 = new Function0() { // from class: eh.l0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelemetryFlushWorker.m15211g();
            }
        };
        this.nativeFlushV2 = new Function0() { // from class: eh.m0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelemetryFlushWorker.m15212h();
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static final void m15210d(@NotNull Context context) {
        INSTANCE.m15215a(context);
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m15211g() {
        NativeReportingInterface.flushEngineTelemetryV1Events();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m15212h() {
        NativeReportingInterface.flushEngineTelemetryV2Events();
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2936b c2936b;
        if (interfaceC4681b instanceof C2936b) {
            c2936b = (C2936b) interfaceC4681b;
            int i10 = c2936b.f11542v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2936b.f11542v = i10 - Integer.MIN_VALUE;
            } else {
                c2936b = new C2936b(interfaceC4681b);
            }
        } else {
            c2936b = new C2936b(interfaceC4681b);
        }
        Object objM5707g = c2936b.f11540t;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2936b.f11542v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            C2937c c2937c = new C2937c(null);
            c2936b.f11542v = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, c2937c, c2936b);
            if (objM5707g == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        Intrinsics.checkNotNullExpressionValue(objM5707g, "withContext(...)");
        return objM5707g;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final Function0<Unit> m15213e() {
        return this.nativeFlushV1;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Function0<Unit> m15214f() {
        return this.nativeFlushV2;
    }
}

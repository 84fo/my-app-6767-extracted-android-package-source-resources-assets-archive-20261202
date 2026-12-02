package np;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3270i;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import mo.DeviceMetrics;
import mo.InterfaceC8133d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lnp/f;", BuildConfig.FLAVOR, "Lmo/d;", "collector", "Lcom/withpersona/sdk2/inquiry/internal/network/e;", "apiHelper", "Lav/l0;", "dispatcher", "<init>", "(Lmo/d;Lcom/withpersona/sdk2/inquiry/internal/network/e;Lav/l0;)V", BuildConfig.FLAVOR, "sessionToken", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "c", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "b", "()V", "Lmo/d;", "Lcom/withpersona/sdk2/inquiry/internal/network/e;", "Lav/l0;", "Lav/p0;", "d", "Lav/p0;", "scope", BuildConfig.FLAVOR, "e", "Z", "hasSent", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8938f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8133d collector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3266e apiHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile boolean hasSent;

    /* JADX INFO: renamed from: np.f$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.DeviceMetricsOrchestrator$collectAndSend$1", m26366f = "DeviceMetricsOrchestrator.kt", m26367l = {44}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34086t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f34088v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34088v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8938f.this.new a(this.f34088v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34086t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C8938f c8938f = C8938f.this;
                String str = this.f34088v;
                this.f34086t = 1;
                if (c8938f.m36635c(str, this) == objM24843e) {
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
    }

    /* JADX INFO: renamed from: np.f$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.DeviceMetricsOrchestrator", m26366f = "DeviceMetricsOrchestrator.kt", m26367l = {52}, m26368m = "perform")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f34089t;

        /* JADX INFO: renamed from: u */
        public Object f34090u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f34091v;

        /* JADX INFO: renamed from: x */
        public int f34093x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34091v = obj;
            this.f34093x |= Integer.MIN_VALUE;
            return C8938f.this.m36635c(null, this);
        }
    }

    public C8938f(@NotNull InterfaceC8133d collector, @NotNull C3266e apiHelper, @NotNull AbstractC1003l0 dispatcher) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Intrinsics.checkNotNullParameter(apiHelper, "apiHelper");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.collector = collector;
        this.apiHelper = apiHelper;
        this.dispatcher = dispatcher;
        this.scope = C1025q0.m5911a(dispatcher.plus(C1063z2.m5969b(null, 1, null)));
    }

    /* JADX INFO: renamed from: a */
    public final void m36633a(@NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        if (this.hasSent) {
            return;
        }
        this.hasSent = true;
        C0997k.m5804d(this.scope, null, null, new a(sessionToken, null), 3, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m36634b() {
        C1025q0.m5916f(this.scope, null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m36635c(@NotNull String str, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f34093x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f34093x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM17441s = bVar.f34091v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f34093x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM17441s);
                DeviceMetrics deviceMetricsMo33062a = this.collector.mo33062a();
                C3266e c3266e = this.apiHelper;
                bVar.f34089t = C6015l.m26378a(str);
                bVar.f34090u = C6015l.m26378a(deviceMetricsMo33062a);
                bVar.f34093x = 1;
                objM17441s = c3266e.m17441s(str, deviceMetricsMo33062a, bVar);
                if (objM17441s == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM17441s);
            }
            AbstractC3270i abstractC3270i = (AbstractC3270i) objM17441s;
            if (!(abstractC3270i instanceof AbstractC3270i.b) && !(abstractC3270i instanceof AbstractC3270i.Error)) {
                throw new C13944l();
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused) {
        }
        return Unit.f28062a;
    }
}

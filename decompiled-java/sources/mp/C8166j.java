package mp;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationEventData;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationState;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6664b;
import java.util.List;
import ls.AbstractC7683d;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p279lp.BrowserSelection;
import p279lp.C7650c;
import p279lp.C7654g;
import p279lp.C7655h;
import p279lp.C7660m;
import p279lp.C7669v;
import p346or.C9768d;
import p346or.InterfaceC9767c;
import p397qr.InterfaceC10529x5;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mp.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u000256BG\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J5\u0010)\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001a0'0%0$2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m29992d2 = {"Lmp/j;", "Lls/d;", "Llp/v$b;", "Llp/v$e;", "Llp/v$c;", "Llp/m;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Landroid/content/Context;", "applicationContext", "Lir/b;", "navigationStateManager", "Llp/c$a;", "integrationBrowserWorkerFactory", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lav/p0;", "coroutineScope", "<init>", "(Llp/v$b;Landroidx/lifecycle/l0;Landroid/content/Context;Lir/b;Llp/c$a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lav/p0;)V", "props", "p", "(Llp/v$b;)Llp/v$e;", "renderProps", "renderState", BuildConfig.FLAVOR, "s", "(Llp/v$b;Llp/v$e;)V", "Lmp/j$b;", "event", "v", "(Lmp/j$b;)V", "Llp/v$e$a;", "q", "(Llp/v$b;Llp/v$e$a;)V", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", "n", "(Llp/v$b;)Ljava/util/List;", "e", "Landroidx/lifecycle/l0;", "f", "Landroid/content/Context;", "g", "Lir/b;", "h", "Llp/c$a;", "i", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "c", "b", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8166j extends AbstractC7683d<C7669v.Input, C7669v.e, C7669v.c, C7660m> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C7650c.a integrationBrowserWorkerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: mp.j$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.integration.fragment.IntegrationStepStateManager$2", m26366f = "IntegrationStepStateManager.kt", m26367l = {60}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30483t;

        /* JADX INFO: renamed from: mp.j$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14146a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8166j f30485a;

            public C14146a(C8166j c8166j) {
                this.f30485a = c8166j;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C7669v.Input bVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C8166j c8166j = this.f30485a;
                C7669v.e eVar = (C7669v.e) c8166j.m31742d().m31756i();
                if (eVar == null) {
                    return Unit.f28062a;
                }
                c8166j.m33163s(bVar, eVar);
                return Unit.f28062a;
            }
        }

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8166j.this.new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30483t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C7669v.Input> interfaceC3911c0M31740b = C8166j.this.m31740b();
                C14146a c14146a = new C14146a(C8166j.this);
                this.f30483t = 1;
                if (interfaceC3911c0M31740b.collect(c14146a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: mp.j$b */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m29992d2 = {"Lmp/j$b;", BuildConfig.FLAVOR, "a", "b", "c", "Lmp/j$b$a;", "Lmp/j$b$b;", "Lmp/j$b$c;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {

        /* JADX INFO: renamed from: mp.j$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmp/j$b$a;", "Lmp/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f30486a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1679929975;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: mp.j$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmp/j$b$b;", "Lmp/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14147b implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14147b f30487a = new C14147b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14147b);
            }

            public int hashCode() {
                return 523949724;
            }

            @NotNull
            public String toString() {
                return "Cancel";
            }
        }

        /* JADX INFO: renamed from: mp.j$b$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmp/j$b$c;", "Lmp/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f30488a = new c();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -323947876;
            }

            @NotNull
            public String toString() {
                return "OpenBrowser";
            }
        }
    }

    /* JADX INFO: renamed from: mp.j$c */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lmp/j$c;", BuildConfig.FLAVOR, "Llp/v$b;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lmp/j;", "a", "(Llp/v$b;Landroidx/lifecycle/l0;)Lmp/j;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        @NotNull
        /* JADX INFO: renamed from: a */
        C8166j mo33166a(@NotNull C7669v.Input initialProps, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8166j(@NotNull C7669v.Input initialProps, @NotNull C0703l0 savedStateHandle, @NotNull Context applicationContext, @NotNull C6664b navigationStateManager, @NotNull C7650c.a integrationBrowserWorkerFactory, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull InterfaceC1021p0 coroutineScope) {
        super(initialProps, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(integrationBrowserWorkerFactory, "integrationBrowserWorkerFactory");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.savedStateHandle = savedStateHandle;
        this.applicationContext = applicationContext;
        this.navigationStateManager = navigationStateManager;
        this.integrationBrowserWorkerFactory = integrationBrowserWorkerFactory;
        this.trackingEventsLogger = trackingEventsLogger;
        if (m31742d().m31756i() == null) {
            m31742d().m31762p(m33161p(m31740b().getValue()));
        }
        m31742d().m31761o(new Function1() { // from class: mp.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8166j.m33154l(this.f30471a, (C7669v.e) obj);
            }
        });
        C0997k.m5804d(coroutineScope, null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m33154l(C8166j c8166j, C7669v.e eVar) {
        if (eVar == null) {
            return Unit.f28062a;
        }
        c8166j.m33163s(c8166j.m31740b().getValue(), eVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m33156o(C8166j c8166j, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8166j.m33164v(b.c.f30488a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m33157r(C8166j c8166j, C7669v.Input bVar, BrowserSelection browserSelection, C7650c.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof C7650c.b.a)) {
            throw new C13944l();
        }
        InterfaceC7687h interfaceC7687hM31756i = c8166j.m31742d().m31756i();
        C7669v.e.Starting aVar = interfaceC7687hM31756i instanceof C7669v.e.Starting ? (C7669v.e.Starting) interfaceC7687hM31756i : null;
        if (aVar == null) {
            return Unit.f28062a;
        }
        TrackingEventsLogger.logIntegrationEvent$default(c8166j.trackingEventsLogger, new IntegrationEventData(IntegrationState.Complete, bVar.getFlowUrl(), Boolean.valueOf(browserSelection.getSupportsAuthTab()), null, 8, null), false, 2, null);
        c8166j.m31742d().m31762p(aVar.m31719u(null));
        c8166j.m31743e(C7669v.c.d.f29227a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m33158t(C8166j c8166j) {
        c8166j.m33164v(b.a.f30486a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m33159u(C8166j c8166j) {
        c8166j.m33164v(b.C14147b.f30487a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m33160n(C7669v.Input props) {
        C7654g c7654gM31713k = props.getStartPage();
        return c7654gM31713k == null ? C7220p.m30215k() : new InterfaceC9767c.a().m39126a(c7654gM31713k.getOpenBrowserButton(), new Function1() { // from class: mp.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8166j.m33156o(this.f30474a, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    /* JADX INFO: renamed from: p */
    public final C7669v.e m33161p(C7669v.Input props) {
        return new C7669v.e.Starting(C7669v.d.a.f29228a);
    }

    /* JADX INFO: renamed from: q */
    public final void m33162q(final C7669v.Input renderProps, C7669v.e.Starting renderState) {
        C7669v.d dVarM31720v = renderState.getPendingAction();
        if (!(dVarM31720v instanceof C7669v.d.a)) {
            if (dVarM31720v != null) {
                throw new C13944l();
            }
        } else {
            final BrowserSelection browserSelectionM31670c = C7655h.f29170a.m31670c(this.applicationContext);
            TrackingEventsLogger.logIntegrationEvent$default(this.trackingEventsLogger, new IntegrationEventData(IntegrationState.ShowingIntegration, renderProps.getFlowUrl(), Boolean.valueOf(browserSelectionM31670c.getSupportsAuthTab()), null, 8, null), false, 2, null);
            m31742d().m31760n(this.integrationBrowserWorkerFactory.mo31656a(renderProps.getFlowUrl(), renderProps.getRedirectPath(), browserSelectionM31670c, renderProps.getIntegrationStepBrowserType()), new Function1() { // from class: mp.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8166j.m33157r(this.f30475a, renderProps, browserSelectionM31670c, (C7650c.b) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m33163s(C7669v.Input renderProps, C7669v.e renderState) {
        if (!(renderState instanceof C7669v.e.Starting)) {
            throw new C13944l();
        }
        C7669v.e.Starting aVar = (C7669v.e.Starting) renderState;
        m33162q(renderProps, aVar);
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), aVar.getPendingAction() == null && !renderProps.getIsSubmitting(), false, 8, null);
        C7654g c7654gM31713k = renderProps.getStartPage();
        Intrinsics.checkNotNull(c7654gM31713k);
        m31741c().setValue(new C7660m(C9768d.m39128a(c7654gM31713k), this.navigationStateManager.m28161b(), new Function0() { // from class: mp.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8166j.m33158t(this.f30472a);
            }
        }, new Function0() { // from class: mp.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8166j.m33159u(this.f30473a);
            }
        }, m33160n(renderProps), aVar.getPendingAction() != null || renderProps.getIsSubmitting()));
    }

    /* JADX INFO: renamed from: v */
    public final void m33164v(b event) {
        if (event instanceof b.a) {
            m31743e(C7669v.c.a.f29224a);
            return;
        }
        if (event instanceof b.C14147b) {
            m31743e(C7669v.c.b.f29225a);
            return;
        }
        if (!(event instanceof b.c)) {
            throw new C13944l();
        }
        InterfaceC7687h interfaceC7687hM31756i = m31742d().m31756i();
        C7669v.e.Starting aVar = interfaceC7687hM31756i instanceof C7669v.e.Starting ? (C7669v.e.Starting) interfaceC7687hM31756i : null;
        if (aVar == null) {
            return;
        }
        m31742d().m31762p(aVar.m31719u(C7669v.d.a.f29228a));
    }
}

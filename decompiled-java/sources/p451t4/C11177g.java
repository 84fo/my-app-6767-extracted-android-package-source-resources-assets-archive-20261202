package p451t4;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.view.InputEvent;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p093e3.ExecutorC4037n;
import p140fu.C5446b;
import p140fu.C5447c;
import p467u2.C11591n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0097@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0018H\u0097@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0097@¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m29992d2 = {"Lt4/g;", "Lt4/b;", "Landroid/adservices/measurement/MeasurementManager;", "mMeasurementManager", "<init>", "(Landroid/adservices/measurement/MeasurementManager;)V", "Lt4/a;", "deletionRequest", BuildConfig.FLAVOR, "a", "(Lt4/a;Leu/b;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "c", "(Landroid/net/Uri;Landroid/view/InputEvent;Leu/b;)Ljava/lang/Object;", "trigger", "e", "(Landroid/net/Uri;Leu/b;)Ljava/lang/Object;", "Lt4/i;", "request", "f", "(Lt4/i;Leu/b;)Ljava/lang/Object;", "Lt4/h;", "d", "(Lt4/h;Leu/b;)Ljava/lang/Object;", "Lt4/j;", "g", "(Lt4/j;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "Landroid/adservices/measurement/MeasurementManager;", "i", "()Landroid/adservices/measurement/MeasurementManager;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public class C11177g extends AbstractC11172b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MeasurementManager mMeasurementManager;

    /* JADX INFO: renamed from: t4.g$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", m26366f = "MeasurementManagerImplCommon.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41424t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f41425u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11178h f41426v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11177g f41427w;

        /* JADX INFO: renamed from: t4.g$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4$1$1", m26366f = "MeasurementManagerImplCommon.kt", m26367l = {131}, m26368m = "invokeSuspend")
        public static final class C14224a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f41428t;

            /* JADX INFO: renamed from: u */
            public Object f41429u;

            /* JADX INFO: renamed from: v */
            public Object f41430v;

            /* JADX INFO: renamed from: w */
            public int f41431w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ C11177g f41432x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ Uri f41433y;

            /* JADX INFO: renamed from: z */
            public final /* synthetic */ C11178h f41434z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14224a(C11177g c11177g, Uri uri, C11178h c11178h, InterfaceC4681b<? super C14224a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f41432x = c11177g;
                this.f41433y = uri;
                this.f41434z = c11178h;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14224a(this.f41432x, this.f41433y, this.f41434z, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14224a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f41431w;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11177g c11177g = this.f41432x;
                    Uri uri = this.f41433y;
                    C11178h c11178h = this.f41434z;
                    this.f41428t = c11177g;
                    this.f41429u = uri;
                    this.f41430v = c11178h;
                    this.f41431w = 1;
                    C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
                    c1020p.m5884G();
                    c11177g.getMMeasurementManager().registerSource(uri, c11178h.getInputEvent(), new ExecutorC4037n(), C11591n.m45001a(c1020p));
                    Object objM5908y = c1020p.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(this);
                    }
                    if (objM5908y == objM24843e) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11178h c11178h, C11177g c11177g, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41426v = c11178h;
            this.f41427w = c11177g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f41426v, this.f41427w, interfaceC4681b);
            aVar.f41425u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41424t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f41425u;
            List<Uri> listM43985b = this.f41426v.m43985b();
            C11177g c11177g = this.f41427w;
            C11178h c11178h = this.f41426v;
            Iterator<T> it = listM43985b.iterator();
            while (it.hasNext()) {
                C0997k.m5804d(interfaceC1021p0, null, null, new C14224a(c11177g, (Uri) it.next(), c11178h, null), 3, null);
            }
            return Unit.f28062a;
        }
    }

    public C11177g(@NotNull MeasurementManager mMeasurementManager) {
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.mMeasurementManager = mMeasurementManager;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m43976h(C11177g c11177g, C11171a c11171a, InterfaceC4681b<? super Unit> interfaceC4681b) {
        new C1020p(C5446b.m24841c(interfaceC4681b), 1).m5884G();
        c11177g.getMMeasurementManager();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m43977j(C11177g c11177g, InterfaceC4681b<? super Integer> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c11177g.getMMeasurementManager().getMeasurementApiStatus(new ExecutorC4037n(), C11591n.m45001a(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m43978k(C11177g c11177g, Uri uri, InputEvent inputEvent, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c11177g.getMMeasurementManager().registerSource(uri, inputEvent, new ExecutorC4037n(), C11591n.m45001a(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m43979l(C11177g c11177g, C11178h c11178h, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5917g = C1025q0.m5917g(new a(c11178h, c11177g, null), interfaceC4681b);
        return objM5917g == C5447c.m24843e() ? objM5917g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m43980m(C11177g c11177g, Uri uri, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c11177g.getMMeasurementManager().registerTrigger(uri, new ExecutorC4037n(), C11591n.m45001a(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m43981n(C11177g c11177g, C11179i c11179i, InterfaceC4681b<? super Unit> interfaceC4681b) {
        new C1020p(C5446b.m24841c(interfaceC4681b), 1).m5884G();
        c11177g.getMMeasurementManager();
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Object m43982o(C11177g c11177g, C11180j c11180j, InterfaceC4681b<? super Unit> interfaceC4681b) {
        new C1020p(C5446b.m24841c(interfaceC4681b), 1).m5884G();
        c11177g.getMMeasurementManager();
        throw null;
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo43965a(@NotNull C11171a c11171a, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43976h(this, c11171a, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo43966b(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        return m43977j(this, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo43967c(@NotNull Uri uri, @Nullable InputEvent inputEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43978k(this, uri, inputEvent, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo43968d(@NotNull C11178h c11178h, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43979l(this, c11178h, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: e */
    public Object mo43969e(@NotNull Uri uri, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43980m(this, uri, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: f */
    public Object mo43970f(@NotNull C11179i c11179i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43981n(this, c11179i, interfaceC4681b);
    }

    @Override // p451t4.AbstractC11172b
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo43971g(@NotNull C11180j c11180j, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m43982o(this, c11180j, interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final MeasurementManager getMMeasurementManager() {
        return this.mMeasurementManager;
    }
}

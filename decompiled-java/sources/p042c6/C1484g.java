package p042c6;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import cv.C3480t;
import cv.InterfaceC3482v;
import cv.InterfaceC3485y;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p068d6.InterfaceC3577e;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p150g6.C5670j0;
import p165h6.C6132u;
import p583y5.AbstractC13134w;
import p583y5.C13096d;
import p583y5.EnumC13136x;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c6.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lc6/g;", "Ld6/e;", "Landroid/net/ConnectivityManager;", "connManager", BuildConfig.FLAVOR, "timeoutMs", "<init>", "(Landroid/net/ConnectivityManager;J)V", "Ly5/d;", "constraints", "Ldv/h;", "Lc6/b;", "a", "(Ly5/d;)Ldv/h;", "Lg6/j0;", "workSpec", BuildConfig.FLAVOR, "b", "(Lg6/j0;)Z", "Landroid/net/ConnectivityManager;", "J", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1484g implements InterfaceC3577e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ConnectivityManager connManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long timeoutMs;

    /* JADX INFO: renamed from: c6.g$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lcv/v;", "Lc6/b;", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/v;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", m26366f = "WorkConstraintsTracker.kt", m26367l = {191}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3482v<? super AbstractC1479b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6283t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f6284u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C13096d f6285v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C1484g f6286w;

        /* JADX INFO: renamed from: c6.g$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", m26366f = "WorkConstraintsTracker.kt", m26367l = {162}, m26368m = "invokeSuspend")
        public static final class C13999a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f6287t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C1484g f6288u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC3482v<AbstractC1479b> f6289v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C13999a(C1484g c1484g, InterfaceC3482v<? super AbstractC1479b> interfaceC3482v, InterfaceC4681b<? super C13999a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f6288u = c1484g;
                this.f6289v = interfaceC3482v;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C13999a(this.f6288u, this.f6289v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C13999a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f6287t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    long j10 = this.f6288u.timeoutMs;
                    this.f6287t = 1;
                    if (C1061z0.m5964b(j10, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                AbstractC13134w.m50183e().mo50186a(C1490m.f6309a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.f6288u.timeoutMs + " ms");
                this.f6289v.mo18441v(new AbstractC1479b.ConstraintsNotMet(7));
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13096d c13096d, C1484g c1484g, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f6285v = c13096d;
            this.f6286w = c1484g;
        }

        /* JADX INFO: renamed from: r */
        public static final Unit m8125r(InterfaceC0965d2 interfaceC0965d2, InterfaceC3482v interfaceC3482v, AbstractC1479b abstractC1479b) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            interfaceC3482v.mo18441v(abstractC1479b);
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: s */
        public static final Unit m8126s(Function0 function0) {
            function0.invoke();
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f6285v, this.f6286w, interfaceC4681b);
            aVar.f6284u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6283t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                final InterfaceC3482v interfaceC3482v = (InterfaceC3482v) this.f6284u;
                NetworkRequest networkRequestM50079d = this.f6285v.m50079d();
                if (networkRequestM50079d == null) {
                    networkRequestM50079d = C6132u.m26697a(this.f6285v.getRequiredNetworkType());
                }
                if (networkRequestM50079d == null) {
                    InterfaceC3485y.a.m18545a(interfaceC3482v.mo18544a(), null, 1, null);
                    return Unit.f28062a;
                }
                final InterfaceC0965d2 interfaceC0965d2M5804d = C0997k.m5804d(interfaceC3482v, null, null, new C13999a(this.f6286w, interfaceC3482v, null), 3, null);
                Function1<? super AbstractC1479b, Unit> function1 = new Function1() { // from class: c6.e
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C1484g.a.m8125r(interfaceC0965d2M5804d, interfaceC3482v, (AbstractC1479b) obj2);
                    }
                };
                final Function0<Unit> function0M8137b = Build.VERSION.SDK_INT >= 30 ? C1488k.f6297a.m8137b(this.f6286w.connManager, networkRequestM50079d, function1) : C1481d.INSTANCE.m8118b(this.f6286w.connManager, networkRequestM50079d, function1);
                Function0 function0 = new Function0() { // from class: c6.f
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C1484g.a.m8126s(function0M8137b);
                    }
                };
                this.f6283t = 1;
                if (C3480t.m18537a(interfaceC3482v, function0, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3482v<? super AbstractC1479b> interfaceC3482v, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC3482v, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C1484g(@NotNull ConnectivityManager connManager, long j10) {
        Intrinsics.checkNotNullParameter(connManager, "connManager");
        this.connManager = connManager;
        this.timeoutMs = j10;
    }

    @Override // p068d6.InterfaceC3577e
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC3920h<AbstractC1479b> mo8121a(@NotNull C13096d constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return C3924j.m20003d(new a(constraints, this, null));
    }

    @Override // p068d6.InterfaceC3577e
    /* JADX INFO: renamed from: b */
    public boolean mo8122b(@NotNull C5670j0 workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return (workSpec.constraints.m50079d() == null && workSpec.constraints.getRequiredNetworkType() == EnumC13136x.NOT_REQUIRED) ? false : true;
    }

    public /* synthetic */ C1484g(ConnectivityManager connectivityManager, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i10 & 2) != 0 ? 1000L : j10);
    }
}

package p042c6;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p068d6.C3575c;
import p068d6.C3576d;
import p068d6.C3578f;
import p068d6.C3579g;
import p068d6.C3580h;
import p068d6.C3581i;
import p068d6.C3582j;
import p068d6.InterfaceC3577e;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p096e6.AbstractC4084h;
import p096e6.C4090n;
import p140fu.C5447c;
import p150g6.C5670j0;
import p583y5.AbstractC13134w;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c6.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016*$\b\u0002\u0010\u001b\"\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¨\u0006\u001c"}, m29992d2 = {"Lc6/l;", "Lg6/j0;", "spec", "Lav/l0;", "dispatcher", "Lc6/i;", "listener", "Lav/d2;", "e", "(Lc6/l;Lg6/j0;Lav/l0;Lc6/i;)Lav/d2;", "Le6/n;", "trackers", BuildConfig.FLAVOR, "Ld6/e;", "d", "(Le6/n;)Ljava/util/List;", "Landroid/content/Context;", "context", "Lc6/g;", "a", "(Landroid/content/Context;)Lc6/g;", BuildConfig.FLAVOR, "Ljava/lang/String;", "TAG", "Lkotlin/Function1;", "Lc6/b;", BuildConfig.FLAVOR, "OnConstraintState", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1490m {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f6309a;

    /* JADX INFO: renamed from: c6.m$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", m26366f = "WorkConstraintsTracker.kt", m26367l = {69}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6310t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C1489l f6311u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C5670j0 f6312v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC1486i f6313w;

        /* JADX INFO: renamed from: c6.m$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14001a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1486i f6314a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C5670j0 f6315b;

            public C14001a(InterfaceC1486i interfaceC1486i, C5670j0 c5670j0) {
                this.f6314a = interfaceC1486i;
                this.f6315b = c5670j0;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC1479b abstractC1479b, InterfaceC4681b<? super Unit> interfaceC4681b) {
                this.f6314a.mo275c(this.f6315b, abstractC1479b);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1489l c1489l, C5670j0 c5670j0, InterfaceC1486i interfaceC1486i, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f6311u = c1489l;
            this.f6312v = c5670j0;
            this.f6313w = interfaceC1486i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f6311u, this.f6312v, this.f6313w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6310t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<AbstractC1479b> interfaceC3920hM8140a = this.f6311u.m8140a(this.f6312v);
                C14001a c14001a = new C14001a(this.f6313w, this.f6312v);
                this.f6310t = 1;
                if (interfaceC3920hM8140a.collect(c14001a, this) == objM24843e) {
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

    static {
        String strM50185i = AbstractC13134w.m50185i("WorkConstraintsTracker");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f6309a = strM50185i;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C1484g m8143a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new C1484g((ConnectivityManager) systemService, 0L, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public static final List<InterfaceC3577e> m8146d(C4090n c4090n) {
        List<InterfaceC3577e> listM30220p = C7220p.m30220p(new C3575c(c4090n.m20450a()), new C3576d(c4090n.getBatteryNotLowTracker()), new C3582j(c4090n.m20454e()));
        if (Build.VERSION.SDK_INT >= 28) {
            listM30220p.add(m8143a(c4090n.getContext()));
            return listM30220p;
        }
        AbstractC4084h<NetworkState> abstractC4084hM20453d = c4090n.m20453d();
        Intrinsics.checkNotNull(abstractC4084hM20453d);
        listM30220p.addAll(C7220p.m30218n(new C3578f(abstractC4084hM20453d), new C3581i(c4090n.m20453d()), new C3580h(c4090n.m20453d()), new C3579g(c4090n.m20453d())));
        return listM30220p;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final InterfaceC0965d2 m8147e(@NotNull C1489l c1489l, @NotNull C5670j0 spec, @NotNull AbstractC1003l0 dispatcher, @NotNull InterfaceC1486i listener) {
        Intrinsics.checkNotNullParameter(c1489l, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C0997k.m5804d(C1025q0.m5911a(dispatcher), null, null, new a(c1489l, spec, listener, null), 3, null);
    }
}

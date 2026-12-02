package p613z5;

import android.content.Context;
import androidx.work.C0837a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p165h6.C6133v;
import p165h6.C6135x;
import p369pu.InterfaceC10126o;
import p583y5.AbstractC13134w;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.d0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lav/p0;", "Landroid/content/Context;", "appContext", "Landroidx/work/a;", "configuration", "Landroidx/work/impl/WorkDatabase;", "db", BuildConfig.FLAVOR, "c", "(Lav/p0;Landroid/content/Context;Landroidx/work/a;Landroidx/work/impl/WorkDatabase;)V", BuildConfig.FLAVOR, "a", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "b", "J", "MAX_DELAY_MS", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13670d0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f49955a;

    /* JADX INFO: renamed from: b */
    public static final long f49956b;

    /* JADX INFO: renamed from: z5.d0$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"Ldv/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "throwable", BuildConfig.FLAVOR, "attempt", "<anonymous>", "(Ldv/i;Ljava/lang/Throwable;J)Z"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", m26366f = "UnfinishedWorkListener.kt", m26367l = {59}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements InterfaceC10126o<InterfaceC3922i<? super Boolean>, Throwable, Long, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f49957t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f49958u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ long f49959v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(4, interfaceC4681b);
        }

        @Override // p369pu.InterfaceC10126o
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo16603e(InterfaceC3922i<? super Boolean> interfaceC3922i, Throwable th2, Long l10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return m52113m(interfaceC3922i, th2, l10.longValue(), interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f49957t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Throwable th2 = (Throwable) this.f49958u;
                long j10 = this.f49959v;
                AbstractC13134w.m50183e().mo50189d(C13670d0.f49955a, "Cannot check for unfinished work", th2);
                long jMin = Math.min(j10 * ((long) 30000), C13670d0.f49956b);
                this.f49957t = 1;
                if (C1061z0.m5964b(jMin, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return C6005b.m26361a(true);
        }

        /* JADX INFO: renamed from: m */
        public final Object m52113m(InterfaceC3922i<? super Boolean> interfaceC3922i, Throwable th2, long j10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f49958u = th2;
            aVar.f49959v = j10;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: z5.d0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "hasUnfinishedWork", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2", m26366f = "UnfinishedWorkListener.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<Boolean, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f49960t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ boolean f49961u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f49962v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f49962v = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f49962v, interfaceC4681b);
            bVar.f49961u = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return m52114m(bool.booleanValue(), interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f49960t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C6133v.m26700c(this.f49962v, RescheduleReceiver.class, this.f49961u);
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: m */
        public final Object m52114m(boolean z10, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(Boolean.valueOf(z10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    static {
        String strM50185i = AbstractC13134w.m50185i("UnfinishedWorkListener");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f49955a = strM50185i;
        f49956b = TimeUnit.HOURS.toMillis(1L);
    }

    /* JADX INFO: renamed from: c */
    public static final void m52112c(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull Context appContext, @NotNull C0837a configuration, @NotNull WorkDatabase db2) {
        Intrinsics.checkNotNullParameter(interfaceC1021p0, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(db2, "db");
        if (C6135x.m26707b(appContext, configuration)) {
            C3924j.m20025z(C3924j.m19983E(C3924j.m20012m(C3924j.m20010k(C3924j.m19987I(db2.mo5068c0().mo25615s(), new a(null)))), new b(appContext, null)), interfaceC1021p0);
        }
    }
}

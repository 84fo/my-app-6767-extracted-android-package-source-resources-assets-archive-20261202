package p478uh;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p504vh.AnalyticEvent;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: uh.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bg\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\n\u0010\tJ$\u0010\u000e\u001a\u00020\r2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u000b\"\u00020\u0007H§@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\u00020\u00102\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u000b\"\u00020\u0007H\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJ\u001e\u0010\u0012\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u001aÀ\u0006\u0003"}, m29992d2 = {"Luh/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "l", "(Leu/b;)Ljava/lang/Object;", "batchSize", BuildConfig.FLAVOR, "Lvh/a;", "f", "(ILeu/b;)Ljava/lang/Object;", "b", BuildConfig.FLAVOR, "events", BuildConfig.FLAVOR, "h", "([Lvh/a;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "d", "e", "(Ljava/util/List;Leu/b;)Ljava/lang/Object;", "c", "event", "i", "(Lvh/a;Leu/b;)Ljava/lang/Object;", "j", "a", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11689a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f42826a;

    /* JADX INFO: renamed from: uh.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Luh/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f42826a = new Companion();
    }

    /* JADX INFO: renamed from: uh.a$b */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.AnalyticEventDao$safeDeleteEvent$2", m26366f = "AnalyticEventDao.kt", m26367l = {42}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42827t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AnalyticEvent f42829v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AnalyticEvent analyticEvent, InterfaceC4681b<? super b> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42829v = analyticEvent;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return InterfaceC11689a.this.new b(this.f42829v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42827t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11689a interfaceC11689a = InterfaceC11689a.this;
                AnalyticEvent analyticEvent = this.f42829v;
                this.f42827t = 1;
                if (interfaceC11689a.mo45308i(analyticEvent, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: uh.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "Lvh/a;", "<anonymous>", "()Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.AnalyticEventDao$safeGetEventsBatch$2", m26366f = "AnalyticEventDao.kt", m26367l = {24}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function1<InterfaceC4681b<? super List<? extends AnalyticEvent>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42830t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f42832v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, InterfaceC4681b<? super c> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42832v = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return InterfaceC11689a.this.new c(this.f42832v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42830t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11689a interfaceC11689a = InterfaceC11689a.this;
            int i11 = this.f42832v;
            this.f42830t = 1;
            Object objMo45306f = interfaceC11689a.mo45306f(i11, this);
            return objMo45306f == objM24843e ? objM24843e : objMo45306f;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b) {
            return ((c) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: uh.a$d */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.AnalyticEventDao$safeInsertEvents$2", m26366f = "AnalyticEventDao.kt", m26367l = {BacktraceMetrics.defaultTimeIntervalInMin}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42833t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AnalyticEvent[] f42835v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AnalyticEvent[] analyticEventArr, InterfaceC4681b<? super d> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42835v = analyticEventArr;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return InterfaceC11689a.this.new d(this.f42835v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42833t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11689a interfaceC11689a = InterfaceC11689a.this;
                AnalyticEvent[] analyticEventArr = this.f42835v;
                AnalyticEvent[] analyticEventArr2 = (AnalyticEvent[]) Arrays.copyOf(analyticEventArr, analyticEventArr.length);
                this.f42833t = 1;
                if (interfaceC11689a.mo45307h(analyticEventArr2, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: uh.a$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.AnalyticEventDao$safeUpdateEvents$2", m26366f = "AnalyticEventDao.kt", m26367l = {36}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42836t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ List<AnalyticEvent> f42838v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<AnalyticEvent> list, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42838v = list;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return InterfaceC11689a.this.new e(this.f42838v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42836t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11689a interfaceC11689a = InterfaceC11689a.this;
                List<AnalyticEvent> list = this.f42838v;
                this.f42836t = 1;
                if (interfaceC11689a.mo45305e(list, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ Object m45298a(InterfaceC11689a interfaceC11689a, AnalyticEvent[] analyticEventArr, InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C11696h.m45330b("AnalyticEventDao", interfaceC11689a.new d(analyticEventArr, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ Object m45299g(InterfaceC11689a interfaceC11689a, int i10, InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b) {
        return C11696h.m45329a("AnalyticEventDao", interfaceC11689a.new c(i10, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ Object m45300k(InterfaceC11689a interfaceC11689a, AnalyticEvent analyticEvent, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM45331c = C11696h.m45331c("AnalyticEventDao", interfaceC11689a.new b(analyticEvent, null), interfaceC4681b);
        return objM45331c == C5447c.m24843e() ? objM45331c : Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Object m45301m(InterfaceC11689a interfaceC11689a, List<AnalyticEvent> list, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM45331c = C11696h.m45331c("AnalyticEventDao", interfaceC11689a.new e(list, null), interfaceC4681b);
        return objM45331c == C5447c.m24843e() ? objM45331c : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    default Object mo45302b(int i10, @NotNull InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b) {
        return m45299g(this, i10, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    default Object mo45303c(@NotNull List<AnalyticEvent> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m45301m(this, list, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    default Object mo45304d(@NotNull AnalyticEvent[] analyticEventArr, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return m45298a(this, analyticEventArr, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    Object mo45305e(@NotNull List<AnalyticEvent> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: f */
    Object mo45306f(int i10, @NotNull InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: h */
    Object mo45307h(@NotNull AnalyticEvent[] analyticEventArr, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: i */
    Object mo45308i(@NotNull AnalyticEvent analyticEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: j */
    default Object mo45309j(@NotNull AnalyticEvent analyticEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m45300k(this, analyticEvent, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    Object mo45310l(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b);
}

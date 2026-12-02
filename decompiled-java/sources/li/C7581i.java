package li;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0695h0;
import androidx.p637lifecycle.C0699j0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.roblox.client.RobloxApplication;
import com.roblox.universalapp.achievement.C3166b;
import eu.InterfaceC4681b;
import gm.Achievement;
import gm.C5961t;
import gm.C5964w;
import gm.InterfaceC5943b;
import gm.LocalAchievement;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import lv.C7726b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p100ea.C4129c;
import p100ea.C4140i;
import p100ea.C4141j;
import p100ea.InterfaceC4125a;
import p100ea.InterfaceC4137g;
import p121f4.ActivityC4929v;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p311nk.C8772e;
import p340ok.C9707d0;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: li.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0087@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\tH\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b*\u0010&R!\u00101\u001a\u00020+8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0003\u001a\u0004\b.\u0010/R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, m29992d2 = {"Lli/i;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "l", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "q", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "btid", "n", "(Landroid/content/Context;J)V", "m", "Lf4/v;", "activity", "o", "(Lf4/v;)V", "p", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onStop", "Lgm/w;", "replicator", BuildConfig.FLAVOR, "r", "(Lgm/w;Leu/b;)Ljava/lang/Object;", "Lea/g;", "signInClient", "Lzt/n;", "k", "(Lea/g;Leu/b;)Ljava/lang/Object;", "t", "(Leu/b;)Ljava/lang/Object;", "s", "()Z", "i", "v", "Lli/m;", "b", "Lzt/h;", "j", "()Lli/m;", "getStreakTracker$annotations", "streakTracker", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasUnlockedAllStreaks", "d", "Z", "observerAttached", "Lav/d2;", "e", "Lav/d2;", "achievementsInitJob", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7581i implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7581i f28899a = new C7581i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h streakTracker = C13941i.m52686a(new Function0() { // from class: li.h
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7581i.m31431u();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static AtomicBoolean hasUnlockedAllStreaks = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile boolean observerAttached;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static InterfaceC0965d2 achievementsInitJob;

    /* JADX INFO: renamed from: li.i$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$checkUnlockedAllStreaks$2", m26366f = "PlayGamesIntegration.kt", m26367l = {258}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28904t;

        /* JADX INFO: renamed from: u */
        public int f28905u;

        /* JADX INFO: renamed from: v */
        public int f28906v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28906v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C7581i.hasUnlockedAllStreaks.get()) {
                    Log.i("rbx.achievements.playgames", "Already unlocked all streak achievements, skipping check");
                    return Unit.f28062a;
                }
                InterfaceC5943b interfaceC5943bM16484a = C3166b.f12849a.m16484a();
                if (interfaceC5943bM16484a != null) {
                    this.f28904t = C6015l.m26378a(interfaceC5943bM16484a);
                    this.f28905u = 0;
                    this.f28906v = 1;
                    obj = interfaceC5943bM16484a.mo16469c(this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                }
                return Unit.f28062a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Achievement) it.next()).getCodeName());
            }
            Set setQ0 = CollectionsKt.m30018Q0(arrayList);
            List<Achievement> listM31396a = C7574b.m31396a();
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listM31396a, 10));
            Iterator<T> it2 = listM31396a.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Achievement) it2.next()).getRobloxId());
            }
            List listU0 = CollectionsKt.m30050u0(arrayList2, setQ0);
            Log.i("rbx.achievements.playgames", "Locked streak achievements: " + listU0);
            C7581i.hasUnlockedAllStreaks.set(listU0.isEmpty());
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: li.i$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration", m26366f = "PlayGamesIntegration.kt", m26367l = {231}, m26368m = "isPgsAuthenticated-gIAlu-s", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f28907t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f28908u;

        /* JADX INFO: renamed from: w */
        public int f28910w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f28908u = obj;
            this.f28910w |= Integer.MIN_VALUE;
            Object objM31434k = C7581i.this.m31434k(null, this);
            return objM31434k == C5447c.m24843e() ? objM31434k : C13946n.m52690a(objM31434k);
        }
    }

    /* JADX INFO: renamed from: li.i$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$isPgsAuthenticated$2", m26366f = "PlayGamesIntegration.kt", m26367l = {233}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28911t;

        /* JADX INFO: renamed from: u */
        public int f28912u;

        /* JADX INFO: renamed from: v */
        public int f28913v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f28914w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC4137g f28915x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4137g interfaceC4137g, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28915x = interfaceC4137g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = new c(this.f28915x, interfaceC4681b);
            cVar.f28914w = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28914w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28913v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC4137g interfaceC4137g = this.f28915x;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    Task<C4129c> taskMo20515a = interfaceC4137g.mo20515a();
                    Intrinsics.checkNotNullExpressionValue(taskMo20515a, "isAuthenticated(...)");
                    this.f28914w = C6015l.m26378a(interfaceC1021p0);
                    this.f28911t = C6015l.m26378a(interfaceC1021p0);
                    this.f28912u = 0;
                    this.f28913v = 1;
                    obj = C7726b.m31892a(taskMo20515a, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b(C6005b.m26361a(((C4129c) obj).m20505a()));
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            C13946n c13946nM52690a = C13946n.m52690a(objM52691b);
            Object value = c13946nM52690a.getValue();
            if (C13946n.m52696g(value)) {
                value = null;
            }
            Boolean bool = (Boolean) value;
            Log.i("rbx.achievements.playgames", "PGS isAuthenticated: " + (bool != null ? bool.booleanValue() : false));
            return c13946nM52690a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Boolean>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<Boolean>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: li.i$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onAppCreate$1", m26366f = "PlayGamesIntegration.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28916t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f28917u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28917u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f28917u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f28916t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Context context = this.f28917u;
            Intrinsics.checkNotNull(context);
            C3166b.m16483b(context);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: li.i$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1", m26366f = "PlayGamesIntegration.kt", m26367l = {163}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28918t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC6690b f28919u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC5943b f28920v;

        /* JADX INFO: renamed from: li.i$e$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1", m26366f = "PlayGamesIntegration.kt", m26367l = {164, 197}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ ActivityC6690b f28921A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ InterfaceC5943b f28922B;

            /* JADX INFO: renamed from: t */
            public Object f28923t;

            /* JADX INFO: renamed from: u */
            public Object f28924u;

            /* JADX INFO: renamed from: v */
            public Object f28925v;

            /* JADX INFO: renamed from: w */
            public boolean f28926w;

            /* JADX INFO: renamed from: x */
            public int f28927x;

            /* JADX INFO: renamed from: y */
            public int f28928y;

            /* JADX INFO: renamed from: z */
            public /* synthetic */ Object f28929z;

            /* JADX INFO: renamed from: li.i$e$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$1", m26366f = "PlayGamesIntegration.kt", m26367l = {182, 193}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class C14131a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public Object f28930t;

                /* JADX INFO: renamed from: u */
                public Object f28931u;

                /* JADX INFO: renamed from: v */
                public int f28932v;

                /* JADX INFO: renamed from: w */
                public int f28933w;

                /* JADX INFO: renamed from: x */
                public /* synthetic */ Object f28934x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ C5964w f28935y;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14131a(C5964w c5964w, InterfaceC4681b<? super C14131a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f28935y = c5964w;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    C14131a c14131a = new C14131a(this.f28935y, interfaceC4681b);
                    c14131a.f28934x = obj;
                    return c14131a;
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14131a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
                
                    if (r5.m31432i(r9) == r1) goto L33;
                 */
                @Override // gu.AbstractC6004a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object objM52691b;
                    InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28934x;
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f28933w;
                    try {
                        if (i10 != 0) {
                            if (i10 == 1) {
                                C13947o.m52701b(obj);
                            } else {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                C13947o.m52701b(obj);
                            }
                            return Unit.f28062a;
                        }
                        C13947o.m52701b(obj);
                        Log.i("rbx.achievements.playgames", "starting one time remote to local sync");
                        C5964w c5964w = this.f28935y;
                        C13946n.Companion companion = C13946n.INSTANCE;
                        this.f28934x = C6015l.m26378a(interfaceC1021p0);
                        this.f28930t = C6015l.m26378a(interfaceC1021p0);
                        this.f28932v = 0;
                        this.f28933w = 1;
                        obj = c5964w.m26250d(this);
                        if (obj == objM24843e) {
                        }
                        return objM24843e;
                        objM52691b = C13946n.m52691b((Serializable) obj);
                    } catch (Throwable th2) {
                        C13946n.Companion companion2 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                    }
                    Throwable thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        Log.w("rbx.achievements.playgames", "unable to sync remote to local", thM52694e);
                        if (C1336h.m7066a().mo7081C()) {
                            C5961t.f23095a.m26237o("local", false);
                        }
                    }
                    if (C13946n.m52697h(objM52691b)) {
                        Serializable serializable = (Serializable) objM52691b;
                        Log.i("rbx.achievements.playgames", "remote to local sync completed");
                        if (C1336h.m7066a().mo7081C()) {
                            C5961t.f23095a.m26237o("local", true);
                        }
                        C7581i c7581i = C7581i.f28899a;
                        this.f28934x = C6015l.m26378a(interfaceC1021p0);
                        this.f28930t = objM52691b;
                        this.f28931u = C6015l.m26378a(serializable);
                        this.f28932v = 0;
                        this.f28933w = 2;
                    }
                    return Unit.f28062a;
                }
            }

            /* JADX INFO: renamed from: li.i$e$a$b */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$2", m26366f = "PlayGamesIntegration.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f28936t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f28937u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ C5964w f28938v;

                /* JADX INFO: renamed from: li.i$e$a$b$a, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
                @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$2$1", m26366f = "PlayGamesIntegration.kt", m26367l = {198}, m26368m = "invokeSuspend", m26369v = 1)
                public static final class C14132a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                    /* JADX INFO: renamed from: t */
                    public int f28939t;

                    /* JADX INFO: renamed from: u */
                    public final /* synthetic */ C5964w f28940u;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C14132a(C5964w c5964w, InterfaceC4681b<? super C14132a> interfaceC4681b) {
                        super(2, interfaceC4681b);
                        this.f28940u = c5964w;
                    }

                    @Override // gu.AbstractC6004a
                    public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                        return new C14132a(this.f28940u, interfaceC4681b);
                    }

                    @Override // p638kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                        return ((C14132a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        Object objM24843e = C5447c.m24843e();
                        int i10 = this.f28939t;
                        if (i10 == 0) {
                            C13947o.m52701b(obj);
                            C7581i c7581i = C7581i.f28899a;
                            C5964w c5964w = this.f28940u;
                            this.f28939t = 1;
                            if (c7581i.m31435r(c5964w, this) == objM24843e) {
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
                public b(C5964w c5964w, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f28938v = c5964w;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    b bVar = new b(this.f28938v, interfaceC4681b);
                    bVar.f28937u = obj;
                    return bVar;
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28937u;
                    C5447c.m24843e();
                    if (this.f28936t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    C0997k.m5804d(interfaceC1021p0, null, null, new C14132a(this.f28938v, null), 3, null);
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ActivityC6690b activityC6690b, InterfaceC5943b interfaceC5943b, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f28921A = activityC6690b;
                this.f28922B = interfaceC5943b;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f28921A, this.f28922B, interfaceC4681b);
                aVar.f28929z = obj;
                return aVar;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00d2  */
            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM31434k;
                Object obj2;
                Throwable thM52694e;
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28929z;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f28928y;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C7581i c7581i = C7581i.f28899a;
                    InterfaceC4137g interfaceC4137gM20519b = C4140i.m20519b(this.f28921A);
                    Intrinsics.checkNotNullExpressionValue(interfaceC4137gM20519b, "getGamesSignInClient(...)");
                    this.f28929z = interfaceC1021p0;
                    this.f28928y = 1;
                    objM31434k = c7581i.m31434k(interfaceC4137gM20519b, this);
                    if (objM31434k != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                    objM31434k = ((C13946n) obj).getValue();
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f28923t;
                    C13947o.m52701b(obj);
                }
                objM31434k = obj2;
                thM52694e = C13946n.m52694e(objM31434k);
                if (thM52694e != null) {
                    Log.w("rbx.achievements.playgames", "GooglePlayGames signIn failed exceptionally", thM52694e);
                }
                return Unit.f28062a;
                ActivityC6690b activityC6690b = this.f28921A;
                InterfaceC5943b interfaceC5943b = this.f28922B;
                if (C13946n.m52697h(objM31434k)) {
                    boolean zBooleanValue = ((Boolean) objM31434k).booleanValue();
                    if (C1336h.m7066a().mo7081C()) {
                        C5961t.f23095a.m26235m(zBooleanValue, C7579g.m31416a());
                    }
                    if (zBooleanValue) {
                        InterfaceC4125a interfaceC4125aM20518a = C4140i.m20518a(activityC6690b);
                        Intrinsics.checkNotNullExpressionValue(interfaceC4125aM20518a, "getAchievementsClient(...)");
                        C7583k c7583k = new C7583k(interfaceC4125aM20518a);
                        C5964w c5964w = new C5964w(interfaceC5943b, c7583k);
                        C0997k.m5804d(interfaceC1021p0, null, null, new C14131a(c5964w, null), 3, null);
                        AbstractC0702l.b bVar = AbstractC0702l.b.RESUMED;
                        b bVar2 = new b(c5964w, null);
                        this.f28929z = C6015l.m26378a(interfaceC1021p0);
                        this.f28923t = objM31434k;
                        this.f28924u = C6015l.m26378a(c7583k);
                        this.f28925v = C6015l.m26378a(c5964w);
                        this.f28926w = zBooleanValue;
                        this.f28927x = 0;
                        this.f28928y = 2;
                        if (C0699j0.m3664b(activityC6690b, bVar, bVar2, this) != objM24843e) {
                            obj2 = objM31434k;
                            objM31434k = obj2;
                        }
                        return objM24843e;
                    }
                    C6005b.m26363c(Log.w("rbx.achievements.playgames", "PGS is not authenticated."));
                }
                thM52694e = C13946n.m52694e(objM31434k);
                if (thM52694e != null) {
                    Log.w("rbx.achievements.playgames", "GooglePlayGames signIn failed exceptionally", thM52694e);
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ActivityC6690b activityC6690b, InterfaceC5943b interfaceC5943b, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28919u = activityC6690b;
            this.f28920v = interfaceC5943b;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f28919u, this.f28920v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28918t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                ActivityC6690b activityC6690b = this.f28919u;
                AbstractC0702l.b bVar = AbstractC0702l.b.CREATED;
                a aVar = new a(activityC6690b, this.f28920v, null);
                this.f28918t = 1;
                if (C0699j0.m3664b(activityC6690b, bVar, aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: li.i$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onHomePageInteractive$1", m26366f = "PlayGamesIntegration.kt", m26367l = {124}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28941t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC4929v f28942u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ActivityC4929v activityC4929v, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28942u = activityC4929v;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f28942u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28941t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC0965d2 interfaceC0965d2 = C7581i.achievementsInitJob;
                if (interfaceC0965d2 != null) {
                    this.f28941t = 1;
                    if (interfaceC0965d2.mo5620z(this) == objM24843e) {
                        return objM24843e;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f28942u.mo3649a().mo3678a(C7581i.f28899a);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: li.i$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onHomePageLoaded$1", m26366f = "PlayGamesIntegration.kt", m26367l = {148}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28943t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC4929v f28944u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ActivityC4929v activityC4929v, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28944u = activityC4929v;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f28944u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28943t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC0965d2 interfaceC0965d2 = C7581i.achievementsInitJob;
                if (interfaceC0965d2 != null) {
                    this.f28943t = 1;
                    if (interfaceC0965d2.mo5620z(this) == objM24843e) {
                        return objM24843e;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f28944u.mo3649a().mo3678a(C7581i.f28899a);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: li.i$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onStop$1", m26366f = "PlayGamesIntegration.kt", m26367l = {212}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28945t;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new h(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28945t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7585m c7585mM31433j = C7581i.f28899a.m31433j();
                this.f28945t = 1;
                if (c7585mM31433j.m31471l(this) == objM24843e) {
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

    /* JADX INFO: renamed from: li.i$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$repeatOnResumed$2", m26366f = "PlayGamesIntegration.kt", m26367l = {219, 220}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Object>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28946t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C5964w f28947u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C5964w c5964w, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28947u = c5964w;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f28947u, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<Object> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28946t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C7581i c7581i = C7581i.f28899a;
                    this.f28946t = 1;
                    if (c7581i.m31437t(this) == objM24843e) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                C5964w c5964w = this.f28947u;
                this.f28946t = 2;
                Object objM26249c = c5964w.m26249c(this);
                return objM26249c == objM24843e ? objM24843e : objM26249c;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                Log.w("rbx.achievements.playgames", "unable to continue achievement sync", e11);
                if (C1336h.m7066a().mo7081C()) {
                    C5961t.f23095a.m26237o("remote", false);
                }
                return Unit.f28062a;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Object> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<Object>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: li.i$j */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration", m26366f = "PlayGamesIntegration.kt", m26367l = {241, 244}, m26368m = "startStreakTracker", m26369v = 1)
    public static final class j extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public long f28948t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f28949u;

        /* JADX INFO: renamed from: w */
        public int f28951w;

        public j(InterfaceC4681b<? super j> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f28949u = obj;
            this.f28951w |= Integer.MIN_VALUE;
            return C7581i.this.m31437t(this);
        }
    }

    /* JADX INFO: renamed from: li.i$k */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayGamesIntegration$updateAndGrantStreak$2", m26366f = "PlayGamesIntegration.kt", m26367l = {273, 275, 279, 283, 287}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class k extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28952t;

        /* JADX INFO: renamed from: u */
        public int f28953u;

        /* JADX INFO: renamed from: v */
        public int f28954v;

        /* JADX INFO: renamed from: w */
        public int f28955w;

        public k(InterfaceC4681b<? super k> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new k(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00da  */
        /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ff A[PHI: r1 r4 r5
          0x00ff: PHI (r1v9 int) = (r1v8 int), (r1v10 int) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]
          0x00ff: PHI (r4v5 int) = (r4v3 int), (r4v7 int) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]
          0x00ff: PHI (r5v4 gm.b) = (r5v3 gm.b), (r5v5 gm.b) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x0103  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00d1, code lost:
        
            if (r1.mo16471e(r9, r12) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0125, code lost:
        
            if (r5.mo16471e(r13, r12) == r0) goto L46;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10;
            InterfaceC5943b interfaceC5943b;
            int iIntValue;
            InterfaceC5943b interfaceC5943b2;
            int i11;
            LocalAchievement localAchievement;
            int i12;
            InterfaceC5943b interfaceC5943b3;
            Object objM24843e = C5447c.m24843e();
            int i13 = this.f28955w;
            if (i13 == 0) {
                C13947o.m52701b(obj);
                C7581i c7581i = C7581i.f28899a;
                if (!c7581i.m31436s()) {
                    Log.i("rbx.achievements.playgames", "Skip updating and granting streak achievements");
                    return Unit.f28062a;
                }
                C7585m c7585mM31433j = c7581i.m31433j();
                this.f28955w = 1;
                if (c7585mM31433j.m31472m(this) != objM24843e) {
                }
                return objM24843e;
            }
            if (i13 == 1) {
                C13947o.m52701b(obj);
            } else {
                if (i13 == 2) {
                    int i14 = this.f28953u;
                    InterfaceC5943b interfaceC5943b4 = (InterfaceC5943b) this.f28952t;
                    C13947o.m52701b(obj);
                    i10 = i14;
                    interfaceC5943b = interfaceC5943b4;
                    iIntValue = ((Number) obj).intValue();
                    Log.i("rbx.achievements.playgames", "Current login streak: " + iIntValue);
                    if (iIntValue >= 3) {
                        Log.i("rbx.achievements.playgames", "Granting 3 day streak achievement");
                        LocalAchievement localAchievement2 = new LocalAchievement(C7574b.m31398c().getRobloxId(), null, 2, null);
                        this.f28952t = interfaceC5943b;
                        this.f28953u = i10;
                        this.f28954v = iIntValue;
                        this.f28955w = 3;
                    }
                    interfaceC5943b2 = interfaceC5943b;
                    i11 = iIntValue;
                    if (i11 >= 10) {
                        Log.i("rbx.achievements.playgames", "Granting 10 day streak achievement");
                        localAchievement = new LocalAchievement(C7574b.m31397b().getRobloxId(), null, 2, null);
                        this.f28952t = interfaceC5943b2;
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 4;
                        if (interfaceC5943b2.mo16471e(localAchievement, this) != objM24843e) {
                            i12 = i10;
                            interfaceC5943b3 = interfaceC5943b2;
                            interfaceC5943b2 = interfaceC5943b3;
                            i10 = i12;
                            if (i11 >= 20) {
                                Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                                LocalAchievement localAchievement3 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                                this.f28952t = C6015l.m26378a(interfaceC5943b2);
                                this.f28953u = i10;
                                this.f28954v = i11;
                                this.f28955w = 5;
                            }
                        }
                    } else if (i11 >= 20) {
                        Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                        LocalAchievement localAchievement4 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                        this.f28952t = C6015l.m26378a(interfaceC5943b2);
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 5;
                    }
                    return objM24843e;
                }
                if (i13 == 3) {
                    i11 = this.f28954v;
                    i10 = this.f28953u;
                    interfaceC5943b2 = (InterfaceC5943b) this.f28952t;
                    C13947o.m52701b(obj);
                    if (i11 >= 10) {
                        Log.i("rbx.achievements.playgames", "Granting 10 day streak achievement");
                        localAchievement = new LocalAchievement(C7574b.m31397b().getRobloxId(), null, 2, null);
                        this.f28952t = interfaceC5943b2;
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 4;
                        if (interfaceC5943b2.mo16471e(localAchievement, this) != objM24843e) {
                            i12 = i10;
                            interfaceC5943b3 = interfaceC5943b2;
                            interfaceC5943b2 = interfaceC5943b3;
                            i10 = i12;
                            if (i11 >= 20) {
                                Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                                LocalAchievement localAchievement5 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                                this.f28952t = C6015l.m26378a(interfaceC5943b2);
                                this.f28953u = i10;
                                this.f28954v = i11;
                                this.f28955w = 5;
                            }
                        }
                    } else if (i11 >= 20) {
                        Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                        LocalAchievement localAchievement6 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                        this.f28952t = C6015l.m26378a(interfaceC5943b2);
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 5;
                    }
                    return objM24843e;
                }
                if (i13 == 4) {
                    i11 = this.f28954v;
                    i12 = this.f28953u;
                    interfaceC5943b3 = (InterfaceC5943b) this.f28952t;
                    C13947o.m52701b(obj);
                    interfaceC5943b2 = interfaceC5943b3;
                    i10 = i12;
                    if (i11 >= 20) {
                        Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                        LocalAchievement localAchievement7 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                        this.f28952t = C6015l.m26378a(interfaceC5943b2);
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 5;
                    }
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
            }
            return Unit.f28062a;
            InterfaceC5943b interfaceC5943bM16484a = C3166b.f12849a.m16484a();
            if (interfaceC5943bM16484a != null) {
                C7585m c7585mM31433j2 = C7581i.f28899a.m31433j();
                this.f28952t = interfaceC5943bM16484a;
                i10 = 0;
                this.f28953u = 0;
                this.f28955w = 2;
                Object objM31468i = c7585mM31433j2.m31468i(this);
                if (objM31468i != objM24843e) {
                    interfaceC5943b = interfaceC5943bM16484a;
                    obj = objM31468i;
                    iIntValue = ((Number) obj).intValue();
                    Log.i("rbx.achievements.playgames", "Current login streak: " + iIntValue);
                    if (iIntValue >= 3) {
                        Log.i("rbx.achievements.playgames", "Granting 3 day streak achievement");
                        LocalAchievement localAchievement8 = new LocalAchievement(C7574b.m31398c().getRobloxId(), null, 2, null);
                        this.f28952t = interfaceC5943b;
                        this.f28953u = i10;
                        this.f28954v = iIntValue;
                        this.f28955w = 3;
                    }
                    interfaceC5943b2 = interfaceC5943b;
                    i11 = iIntValue;
                    if (i11 >= 10) {
                        Log.i("rbx.achievements.playgames", "Granting 10 day streak achievement");
                        localAchievement = new LocalAchievement(C7574b.m31397b().getRobloxId(), null, 2, null);
                        this.f28952t = interfaceC5943b2;
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 4;
                        if (interfaceC5943b2.mo16471e(localAchievement, this) != objM24843e) {
                            i12 = i10;
                            interfaceC5943b3 = interfaceC5943b2;
                            interfaceC5943b2 = interfaceC5943b3;
                            i10 = i12;
                            if (i11 >= 20) {
                                Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                                LocalAchievement localAchievement9 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                                this.f28952t = C6015l.m26378a(interfaceC5943b2);
                                this.f28953u = i10;
                                this.f28954v = i11;
                                this.f28955w = 5;
                            }
                        }
                    } else if (i11 >= 20) {
                        Log.i("rbx.achievements.playgames", "Granting 20 day streak achievement");
                        LocalAchievement localAchievement10 = new LocalAchievement(C7574b.m31399d().getRobloxId(), null, 2, null);
                        this.f28952t = C6015l.m26378a(interfaceC5943b2);
                        this.f28953u = i10;
                        this.f28954v = i11;
                        this.f28955w = 5;
                    }
                }
                return objM24843e;
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m31425l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1336h.m7066a().mo7178P5()) {
            return true;
        }
        if (C1336h.m7066a().mo7146L1() && C7578f.f28897a.m31413b()) {
            return true;
        }
        if (C1336h.m7066a().mo7082C0() && C1336h.m7066a().mo7417x3()) {
            return C7576d.m31404e(context);
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final void m31426m(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!m31425l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onAppCreate");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        achievementsInitJob = C0997k.m5804d(C0718t.m3722a(C0695h0.INSTANCE.m3658a()), C0979g1.m5662b(), null, new d(applicationContext, null), 2, null);
        C4141j.m20520a(applicationContext);
    }

    /* JADX INFO: renamed from: n */
    public static final void m31427n(@NotNull Context context, long btid) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!m31425l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onBtidObtained");
        } else if (C1336h.m7066a().mo7082C0()) {
            C7576d.m31405f(context, btid);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m31428o(@NotNull ActivityC4929v activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!m31425l(activity)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onHomePageInteractive");
        } else {
            observerAttached = true;
            C0997k.m5804d(C0718t.m3722a(activity), null, null, new f(activity, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m31429p(@NotNull ActivityC4929v activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!m31425l(activity)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onHomePageLoaded");
        } else if (observerAttached) {
            C0997k.m5804d(C0718t.m3722a(activity), null, null, new g(activity, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m31430q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!m31425l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onSettingsLoaded");
            return;
        }
        if (C1336h.m7066a().mo7082C0()) {
            C7576d.m31406g(context);
        }
        m31426m(context);
    }

    /* JADX INFO: renamed from: u */
    public static final C7585m m31431u() {
        SharedPreferences sharedPreferences = RobloxApplication.m15178f().getSharedPreferences("play_games_streak", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return new C7585m(sharedPreferences, C0979g1.m5662b(), C1336h.m7066a().mo7409w2() ? 60000L : 86400000L, new C9707d0());
    }

    /* JADX INFO: renamed from: i */
    public final Object m31432i(InterfaceC4681b<? super Unit> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new a(null), interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C7585m m31433j() {
        return (C7585m) streakTracker.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m31434k(InterfaceC4137g interfaceC4137g, InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f28910w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f28910w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM5707g = bVar.f28908u;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f28910w;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            c cVar = new c(interfaceC4137g, null);
            bVar.f28907t = C6015l.m26378a(interfaceC4137g);
            bVar.f28910w = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, cVar, bVar);
            if (objM5707g == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        return ((C13946n) objM5707g).getValue();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ActivityC6690b activityC6690b = owner instanceof ActivityC6690b ? (ActivityC6690b) owner : null;
        if (activityC6690b == null) {
            return;
        }
        InterfaceC5943b interfaceC5943bM16484a = C3166b.f12849a.m16484a();
        if (interfaceC5943bM16484a == null) {
            Log.w("rbx.achievements.playgames", "no local achievement storage - google play games disabled");
        } else {
            C0997k.m5804d(C0718t.m3722a(activityC6690b), null, null, new e(activityC6690b, interfaceC5943bM16484a, null), 3, null);
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onDestroy(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onDestroy(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStop(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C0997k.m5804d(C0718t.m3722a(owner), null, null, new h(null), 3, null);
    }

    @Nullable
    /* JADX INFO: renamed from: r */
    public final Object m31435r(@NotNull C5964w c5964w, @NotNull InterfaceC4681b<Object> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new i(c5964w, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m31436s() {
        return !hasUnlockedAllStreaks.get() && C8772e.f33481a.m36102b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m31437t(InterfaceC4681b<? super Unit> interfaceC4681b) {
        j jVar;
        if (interfaceC4681b instanceof j) {
            jVar = (j) interfaceC4681b;
            int i10 = jVar.f28951w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f28951w = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC4681b);
            }
        } else {
            jVar = new j(interfaceC4681b);
        }
        Object objM36101a = jVar.f28949u;
        Object objM24843e = C5447c.m24843e();
        int i11 = jVar.f28951w;
        if (i11 == 0) {
            C13947o.m52701b(objM36101a);
            Log.i("rbx.achievements.playgames", "Waiting for valid user id to update streak");
            C8772e c8772e = C8772e.f33481a;
            jVar.f28951w = 1;
            objM36101a = c8772e.m36101a(jVar);
            if (objM36101a != objM24843e) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM36101a);
            return objM36101a;
        }
        C13947o.m52701b(objM36101a);
        long jLongValue = ((Number) objM36101a).longValue();
        Log.i("rbx.achievements.playgames", "User id " + jLongValue + " signed in, updating streak");
        jVar.f28948t = jLongValue;
        jVar.f28951w = 2;
        Object objM31438v = m31438v(jVar);
        return objM31438v == objM24843e ? objM24843e : objM31438v;
    }

    /* JADX INFO: renamed from: v */
    public final Object m31438v(InterfaceC4681b<? super Unit> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new k(null), interfaceC4681b);
    }
}

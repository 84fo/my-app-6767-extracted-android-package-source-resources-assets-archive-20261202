package li;

import android.content.SharedPreferences;
import android.util.Log;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gm.C5961t;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p272lg.C7563u;
import p340ok.C9718n;
import p340ok.InterfaceC9705c0;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: li.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 &2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u000eJ\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m29992d2 = {"Lli/m;", BuildConfig.FLAVOR, "Landroid/content/SharedPreferences;", "sharedPref", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", BuildConfig.FLAVOR, "streakIntervalMs", "Lok/c0;", "clock", "<init>", "(Landroid/content/SharedPreferences;Lkotlin/coroutines/CoroutineContext;JLok/c0;)V", BuildConfig.FLAVOR, "i", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "m", "l", "Lli/c;", "j", BuildConfig.FLAVOR, "streakKey", "k", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "elapsedTimeStreak", "currentTimeNow", "h", "(Lli/c;J)Lli/c;", "g", "()J", "a", "Landroid/content/SharedPreferences;", "b", "Lkotlin/coroutines/CoroutineContext;", "c", "J", "d", "Lok/c0;", "e", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7585m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPref;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long streakIntervalMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC9705c0 clock;

    /* JADX INFO: renamed from: li.m$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.StreakTracker$getStreak$2", m26366f = "StreakTracker.kt", m26367l = {39}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Integer>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28986t;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C7585m.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Integer> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            int iM31466g;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28986t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7585m c7585m = C7585m.this;
                this.f28986t = 1;
                obj = c7585m.m31469j(this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            LoginStreak loginStreak = (LoginStreak) obj;
            if (loginStreak != null) {
                C7585m c7585m2 = C7585m.this;
                iM31466g = ((int) ((c7585m2.m31466g() - loginStreak.getStreakStartTimestamp()) / c7585m2.streakIntervalMs)) + 1;
            } else {
                iM31466g = 0;
            }
            return C6005b.m26363c(iM31466g);
        }
    }

    /* JADX INFO: renamed from: li.m$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lli/c;", "<anonymous>", "(Lav/p0;)Lli/c;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.StreakTracker$readStreak$3", m26366f = "StreakTracker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super LoginStreak>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28988t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f28990v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28990v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C7585m.this.new c(this.f28990v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super LoginStreak> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f28988t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            String string = C7585m.this.sharedPref.getString(this.f28990v, null);
            if (string != null) {
                try {
                    return C9718n.m38937b().m31293h(string, LoginStreak.class);
                } catch (C7563u e10) {
                    Log.e("rbx.achievements.streak_tracker", "Failed to parse login streak from shared preferences", e10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: li.m$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.StreakTracker$updateLastActive$2", m26366f = "StreakTracker.kt", m26367l = {99}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f28991t;

        /* JADX INFO: renamed from: u */
        public int f28992u;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C7585m.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            long jM31466g;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28992u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                jM31466g = C7585m.this.m31466g();
                C7585m c7585m = C7585m.this;
                this.f28991t = jM31466g;
                this.f28992u = 1;
                obj = c7585m.m31469j(this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j10 = this.f28991t;
                C13947o.m52701b(obj);
                jM31466g = j10;
            }
            LoginStreak loginStreak = (LoginStreak) obj;
            if (loginStreak != null) {
                Log.i("rbx.achievements.streak_tracker", "Continuing existing streak started at " + loginStreak.getStreakStartTimestamp());
                LoginStreak loginStreakM31400b = LoginStreak.m31400b(loginStreak, 0L, jM31466g, 1, null);
                SharedPreferences.Editor editorEdit = C7585m.this.sharedPref.edit();
                editorEdit.putString("login_streak_current_time", C9718n.m38938c(loginStreakM31400b));
                editorEdit.apply();
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: li.m$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.StreakTracker$updateStreak$2", m26366f = "StreakTracker.kt", m26367l = {52, 55}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f28994t;

        /* JADX INFO: renamed from: u */
        public Object f28995u;

        /* JADX INFO: renamed from: v */
        public int f28996v;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C7585m.this.new e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0184  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
        
            if (r2 == r1) goto L18;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long jM31466g;
            Object objM31469j;
            long j10;
            Pair pairM52708a;
            Object objM31470k;
            boolean zBooleanValue;
            SharedPreferences.Editor editorEdit;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28996v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                jM31466g = C7585m.this.m31466g();
                C7585m c7585m = C7585m.this;
                this.f28994t = jM31466g;
                this.f28996v = 1;
                objM31469j = c7585m.m31469j(this);
                if (objM31469j != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                jM31466g = this.f28994t;
                C13947o.m52701b(obj);
                objM31469j = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j11 = this.f28994t;
                C13947o.m52701b(obj);
                j10 = j11;
                objM31470k = obj;
            }
            LoginStreak loginStreak = (LoginStreak) objM31470k;
            LoginStreak loginStreakM31467h = loginStreak != null ? C7585m.this.m31467h(loginStreak, j10) : null;
            if (loginStreakM31467h != null) {
                if (C1336h.m7066a().mo7081C()) {
                    C5961t.f23095a.m26238p("migrated");
                }
                Log.i("rbx.achievements.streak_tracker", "Continuing migrated streak started at " + loginStreakM31467h.getStreakStartTimestamp() + ". now is " + j10);
                pairM52708a = C13951s.m52708a(loginStreakM31467h, C6005b.m26361a(true));
            } else {
                if (C1336h.m7066a().mo7081C()) {
                    C5961t.f23095a.m26238p("new");
                }
                Log.i("rbx.achievements.streak_tracker", "Starting a new current time streak at " + j10);
                pairM52708a = C13951s.m52708a(new LoginStreak(j10, j10), C6005b.m26361a(false));
            }
            LoginStreak loginStreak2 = (LoginStreak) pairM52708a.m29998a();
            zBooleanValue = ((Boolean) pairM52708a.m29999b()).booleanValue();
            editorEdit = C7585m.this.sharedPref.edit();
            editorEdit.putString("login_streak_current_time", C9718n.m38938c(loginStreak2));
            if (zBooleanValue) {
                editorEdit.remove("login_streak");
            }
            editorEdit.apply();
            return Unit.f28062a;
            j10 = jM31466g;
            LoginStreak loginStreak3 = (LoginStreak) objM31469j;
            if (loginStreak3 == null) {
                C7585m c7585m2 = C7585m.this;
                this.f28995u = C6015l.m26378a(loginStreak3);
                this.f28994t = j10;
                this.f28996v = 2;
                objM31470k = c7585m2.m31470k("login_streak", this);
            } else if (j10 - loginStreak3.getLastActiveTimestamp() > C7585m.this.streakIntervalMs) {
                if (C1336h.m7066a().mo7081C()) {
                    C5961t.f23095a.m26238p("new");
                }
                Log.i("rbx.achievements.streak_tracker", "Starting a new streak at " + j10);
                pairM52708a = C13951s.m52708a(new LoginStreak(j10, j10), C6005b.m26361a(false));
            } else {
                if (C1336h.m7066a().mo7081C()) {
                    C5961t.f23095a.m26238p("continued");
                }
                Log.i("rbx.achievements.streak_tracker", "Continuing existing streak started at " + loginStreak3.getStreakStartTimestamp() + ". now is " + j10);
                pairM52708a = C13951s.m52708a(LoginStreak.m31400b(loginStreak3, 0L, j10, 1, null), C6005b.m26361a(false));
            }
            LoginStreak loginStreak4 = (LoginStreak) pairM52708a.m29998a();
            zBooleanValue = ((Boolean) pairM52708a.m29999b()).booleanValue();
            editorEdit = C7585m.this.sharedPref.edit();
            editorEdit.putString("login_streak_current_time", C9718n.m38938c(loginStreak4));
            if (zBooleanValue) {
                editorEdit.remove("login_streak");
            }
            editorEdit.apply();
            return Unit.f28062a;
        }
    }

    public C7585m(@NotNull SharedPreferences sharedPref, @NotNull CoroutineContext coroutineContext, long j10, @NotNull InterfaceC9705c0 clock) {
        Intrinsics.checkNotNullParameter(sharedPref, "sharedPref");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.sharedPref = sharedPref;
        this.coroutineContext = coroutineContext;
        this.streakIntervalMs = j10;
        this.clock = clock;
    }

    /* JADX INFO: renamed from: g */
    public final long m31466g() {
        return this.clock.mo38907a();
    }

    /* JADX INFO: renamed from: h */
    public final LoginStreak m31467h(LoginStreak elapsedTimeStreak, long currentTimeNow) {
        long jMo38908b = this.clock.mo38908b();
        if (jMo38908b < elapsedTimeStreak.getLastActiveTimestamp() || jMo38908b > elapsedTimeStreak.getLastActiveTimestamp() + this.streakIntervalMs) {
            Log.i("rbx.achievements.streak_tracker", "Elapsed time streak invalid or expired");
            return null;
        }
        long streakStartTimestamp = jMo38908b - elapsedTimeStreak.getStreakStartTimestamp();
        Log.i("rbx.achievements.streak_tracker", "Migrating streak from elapsed time to current time at " + currentTimeNow + ", streak duration is " + streakStartTimestamp + "ms");
        return new LoginStreak(currentTimeNow - streakStartTimestamp, currentTimeNow);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Object m31468i(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        return C0987i.m5707g(this.coroutineContext, new b(null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: j */
    public final Object m31469j(InterfaceC4681b<? super LoginStreak> interfaceC4681b) {
        return m31470k("login_streak_current_time", interfaceC4681b);
    }

    /* JADX INFO: renamed from: k */
    public final Object m31470k(String str, InterfaceC4681b<? super LoginStreak> interfaceC4681b) {
        return C0987i.m5707g(this.coroutineContext, new c(str, null), interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final Object m31471l(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.coroutineContext, new d(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final Object m31472m(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.coroutineContext, new e(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}

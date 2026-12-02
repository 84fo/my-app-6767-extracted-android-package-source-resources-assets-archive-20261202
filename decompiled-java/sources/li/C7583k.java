package li;

import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import eu.InterfaceC4681b;
import gm.Achievement;
import gm.InterfaceC5963v;
import gm.RemoteAchievement;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import ke.AbstractC7142q;
import lu.C7713c;
import lv.C7726b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p100ea.C4127b;
import p100ea.InterfaceC4125a;
import p127fa.C4996b;
import p127fa.InterfaceC4995a;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: li.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\nJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0013\u0010\u0017\u001a\u00020\u0010*\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lli/k;", "Lgm/v;", "Lea/a;", "achievementsClient", "<init>", "(Lea/a;)V", "Lgm/a;", "a", "Lzt/n;", BuildConfig.FLAVOR, "(Lgm/a;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lgm/u;", "b", "(Leu/b;)Ljava/lang/Object;", "Lfa/a;", "Lli/l;", "h", "(Lfa/a;)Ljava/lang/String;", "Lli/j;", "g", "(Lgm/a;)Ljava/lang/String;", "f", "i", "Lea/a;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7583k implements InterfaceC5963v {

    /* JADX INFO: renamed from: c */
    public static final AbstractC7142q<C7584l, C7582j> f28958c = new AbstractC7142q.a().mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementOneNameManyFaces")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQAg"))).mo29804f(C7584l.m31453a(C7574b.m31398c().getRobloxId()), C7582j.m31439a(C7574b.m31398c().getPlayId())).mo29804f(C7584l.m31453a(C7574b.m31397b().getRobloxId()), C7582j.m31439a(C7574b.m31397b().getPlayId())).mo29804f(C7584l.m31453a(C7574b.m31399d().getRobloxId()), C7582j.m31439a(C7574b.m31399d().getPlayId())).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementMarathon")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQBg"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementFoursCompany")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQBw"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementPollster")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQCA"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementScout")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQCQ"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementExplorer")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQCg"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementTrailblazer")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQCw"))).mo29804f(C7584l.m31453a(C7584l.m31454b("AchievementStrengthInNumbers")), C7582j.m31439a(C7582j.m31440b("CgkIyM-UotMBEAIQDA"))).mo29802a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4125a achievementsClient;

    /* JADX INFO: renamed from: li.k$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayStoreRemoteAchievementRepository", m26366f = "PlayStoreRemoteAchievementRepository.kt", m26367l = {43}, m26368m = "grantAchievement-gIAlu-s", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f28960t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f28961u;

        /* JADX INFO: renamed from: w */
        public int f28963w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f28961u = obj;
            this.f28963w |= Integer.MIN_VALUE;
            Object objMo26245a = C7583k.this.mo26245a(null, this);
            return objMo26245a == C5447c.m24843e() ? objMo26245a : C13946n.m52690a(objMo26245a);
        }
    }

    /* JADX INFO: renamed from: li.k$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayStoreRemoteAchievementRepository$grantAchievement$2", m26366f = "PlayStoreRemoteAchievementRepository.kt", m26367l = {46}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28964t;

        /* JADX INFO: renamed from: u */
        public Object f28965u;

        /* JADX INFO: renamed from: v */
        public int f28966v;

        /* JADX INFO: renamed from: w */
        public int f28967w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f28968x;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Achievement f28970z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Achievement achievement, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28970z = achievement;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C7583k.this.new c(this.f28970z, interfaceC4681b);
            cVar.f28968x = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28968x;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28967w;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C7583k c7583k = C7583k.this;
                    Achievement achievement = this.f28970z;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    String strM31450g = c7583k.m31450g(achievement);
                    C7582j c7582jM31439a = strM31450g != null ? C7582j.m31439a(strM31450g) : null;
                    if (c7582jM31439a == null) {
                        throw new IllegalStateException((achievement.getCodeName() + " has no mapping to Play store achievement").toString());
                    }
                    String id2 = c7582jM31439a.getId();
                    Task<Void> taskMo20502b = c7583k.achievementsClient.mo20502b(id2);
                    Intrinsics.checkNotNullExpressionValue(taskMo20502b, "unlockImmediate(...)");
                    this.f28968x = C6015l.m26378a(interfaceC1021p0);
                    this.f28964t = C6015l.m26378a(interfaceC1021p0);
                    this.f28965u = C6015l.m26378a(id2);
                    this.f28966v = 0;
                    this.f28967w = 1;
                    if (C7726b.m31892a(taskMo20502b, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b(C6005b.m26361a(true));
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                try {
                    Log.w("rbx.achievements.playgames", "Unable to grant achievement", thM52694e);
                    objM52691b = C13946n.m52691b(C6005b.m26361a(false));
                } catch (Throwable th3) {
                    C13946n.Companion companion3 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th3));
                }
            }
            return C13946n.m52690a(objM52691b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Boolean>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<Boolean>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: li.k$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayStoreRemoteAchievementRepository", m26366f = "PlayStoreRemoteAchievementRepository.kt", m26367l = {57}, m26368m = "listGrantedAchievements-IoAF18A", m26369v = 1)
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f28971t;

        /* JADX INFO: renamed from: v */
        public int f28973v;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f28971t = obj;
            this.f28973v |= Integer.MIN_VALUE;
            Object objMo26246b = C7583k.this.mo26246b(this);
            return objMo26246b == C5447c.m24843e() ? objMo26246b : C13946n.m52690a(objMo26246b);
        }
    }

    /* JADX INFO: renamed from: li.k$e */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "Lgm/u;", "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.googleplaygames.PlayStoreRemoteAchievementRepository$listGrantedAchievements$2", m26366f = "PlayStoreRemoteAchievementRepository.kt", m26367l = {59}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends List<? extends RemoteAchievement>>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28974t;

        /* JADX INFO: renamed from: u */
        public Object f28975u;

        /* JADX INFO: renamed from: v */
        public int f28976v;

        /* JADX INFO: renamed from: w */
        public int f28977w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f28978x;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = C7583k.this.new e(interfaceC4681b);
            eVar.f28978x = obj;
            return eVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends List<RemoteAchievement>>> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            Throwable thM52694e;
            C7583k c7583k;
            List arrayList;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28978x;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28977w;
            int i11 = 0;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C7583k c7583k2 = C7583k.this;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    Task<C4127b<C4996b>> taskMo20501a = c7583k2.achievementsClient.mo20501a(false);
                    Intrinsics.checkNotNullExpressionValue(taskMo20501a, "load(...)");
                    this.f28978x = C6015l.m26378a(interfaceC1021p0);
                    this.f28974t = c7583k2;
                    this.f28975u = C6015l.m26378a(interfaceC1021p0);
                    this.f28976v = 0;
                    this.f28977w = 1;
                    Object objM31892a = C7726b.m31892a(taskMo20501a, this);
                    if (objM31892a == objM24843e) {
                        return objM24843e;
                    }
                    c7583k = c7583k2;
                    obj = objM31892a;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7583k = (C7583k) this.f28974t;
                    C13947o.m52701b(obj);
                }
                C4996b c4996b = (C4996b) ((C4127b) obj).m20504a();
                if (c4996b != null) {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        for (InterfaceC4995a interfaceC4995a : c4996b) {
                            InterfaceC4995a interfaceC4995a2 = interfaceC4995a;
                            Intrinsics.checkNotNull(interfaceC4995a2);
                            if (c7583k.m31451h(interfaceC4995a2) != null && interfaceC4995a2.getState() == 0) {
                                arrayList2.add(interfaceC4995a);
                            }
                        }
                        arrayList = new ArrayList();
                        int size = arrayList2.size();
                        while (true) {
                            RemoteAchievement remoteAchievement = null;
                            if (i11 >= size) {
                                break;
                            }
                            Object obj2 = arrayList2.get(i11);
                            i11++;
                            InterfaceC4995a interfaceC4995a3 = (InterfaceC4995a) obj2;
                            Intrinsics.checkNotNull(interfaceC4995a3);
                            String strM31451h = c7583k.m31451h(interfaceC4995a3);
                            if (strM31451h != null) {
                                String id2 = C7584l.m31453a(strM31451h).getId();
                                Instant instantOfEpochMilli = Instant.ofEpochMilli(interfaceC4995a3.mo9850g1());
                                Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
                                remoteAchievement = new RemoteAchievement(id2, instantOfEpochMilli);
                            }
                            if (remoteAchievement != null) {
                                arrayList.add(remoteAchievement);
                            }
                            C13946n.Companion companion2 = C13946n.INSTANCE;
                            objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                            thM52694e = C13946n.m52694e(objM52691b);
                            if (thM52694e != null) {
                                Log.w("rbx.achievements.playgames", "Unable to list Google Play Games Achievements", thM52694e);
                                objM52691b = C13946n.m52691b(C7220p.m30215k());
                            }
                            return C13946n.m52690a(objM52691b);
                        }
                        C7713c.m31849a(c4996b, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C7713c.m31849a(c4996b, th2);
                            throw th3;
                        }
                    }
                } else {
                    arrayList = C7220p.m30215k();
                }
                objM52691b = C13946n.m52691b(arrayList);
            } catch (Throwable th4) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th4));
            }
            thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                Log.w("rbx.achievements.playgames", "Unable to list Google Play Games Achievements", thM52694e);
                objM52691b = C13946n.m52691b(C7220p.m30215k());
            }
            return C13946n.m52690a(objM52691b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends List<? extends RemoteAchievement>>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<? extends List<RemoteAchievement>>>) interfaceC4681b);
        }
    }

    public C7583k(@NotNull InterfaceC4125a achievementsClient) {
        Intrinsics.checkNotNullParameter(achievementsClient, "achievementsClient");
        this.achievementsClient = achievementsClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gm.InterfaceC5963v
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo26245a(@NotNull Achievement achievement, @NotNull InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f28963w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f28963w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM5707g = bVar.f28961u;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f28963w;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            c cVar = new c(achievement, null);
            bVar.f28960t = C6015l.m26378a(achievement);
            bVar.f28963w = 1;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gm.InterfaceC5963v
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo26246b(@NotNull InterfaceC4681b<? super C13946n<? extends List<RemoteAchievement>>> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f28973v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f28973v = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objM5707g = dVar.f28971t;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f28973v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            e eVar = new e(null);
            dVar.f28973v = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, eVar, dVar);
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

    /* JADX INFO: renamed from: f */
    public final String m31449f(InterfaceC4995a interfaceC4995a) {
        String strMo9845I0 = interfaceC4995a.mo9845I0();
        Intrinsics.checkNotNullExpressionValue(strMo9845I0, "getAchievementId(...)");
        return C7582j.m31440b(strMo9845I0);
    }

    /* JADX INFO: renamed from: g */
    public final String m31450g(Achievement achievement) {
        C7582j c7582j = f28958c.get(C7584l.m31453a(m31452i(achievement)));
        if (c7582j != null) {
            return c7582j.getId();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final String m31451h(InterfaceC4995a interfaceC4995a) {
        C7584l c7584l = f28958c.mo29788r().get(C7582j.m31439a(m31449f(interfaceC4995a)));
        if (c7584l != null) {
            return c7584l.getId();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final String m31452i(Achievement achievement) {
        return C7584l.m31454b(achievement.getCodeName());
    }
}

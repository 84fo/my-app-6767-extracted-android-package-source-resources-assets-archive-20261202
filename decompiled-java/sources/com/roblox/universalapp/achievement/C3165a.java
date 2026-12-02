package com.roblox.universalapp.achievement;

import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.achievement.C3165a;
import eu.InterfaceC4681b;
import gm.Achievement;
import gm.C5951j;
import gm.EnumC5954m;
import gm.InterfaceC5943b;
import gm.LocalAchievement;
import gm.RemoteAchievement;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006a5.C0087k;
import p067d5.C3557a;
import p067d5.C3566j;
import p067d5.C3570n;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13062f;
import p582y4.AbstractC13084u;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.universalapp.achievement.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010!\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,¨\u00062"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/a;", "Lgm/b;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lgm/l;", "localAchievement", BuildConfig.FLAVOR, "e", "(Lgm/l;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lgm/u;", "remoteAchievements", BuildConfig.FLAVOR, "g", "(Ljava/util/List;Leu/b;)Ljava/lang/Object;", "d", "Lgm/a;", "c", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "highWatermarkId", "Ldv/h;", "b", "(I)Ldv/h;", BuildConfig.FLAVOR, "codeName", "i", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "codeNames", "Ljava/time/Instant;", "syncedAt", "h", "(Ljava/util/List;Ljava/time/Instant;Leu/b;)Ljava/lang/Object;", "Lgm/m;", "_value", "p", "(Lgm/m;)Ljava/lang/String;", "q", "(Ljava/lang/String;)Lgm/m;", "a", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfLocalAchievementAsAchievement", "Lgm/j;", "Lgm/j;", "__converters", "__insertAdapterOfRemoteAchievementAsAchievement", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3165a implements InterfaceC5943b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<LocalAchievement> __insertAdapterOfLocalAchievementAsAchievement;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5951j __converters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<RemoteAchievement> __insertAdapterOfRemoteAchievementAsAchievement;

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.a$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"com/roblox/universalapp/achievement/a$a", "Ly4/f;", "Lgm/l;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lgm/l;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<LocalAchievement> {
        public a() {
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR IGNORE INTO `achievements` (`code_name`,`created_ts`,`origin`) VALUES (?,?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, LocalAchievement entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getCodeName());
            Long lM26211b = C3165a.this.__converters.m26211b(entity.getCreatedTs());
            if (lM26211b == null) {
                statement.mo228F(2);
            } else {
                statement.mo226B(2, lM26211b.longValue());
            }
            statement.mo232m0(3, C3165a.this.m16475p(entity.getOrigin()));
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.a$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"com/roblox/universalapp/achievement/a$b", "Ly4/f;", "Lgm/u;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lgm/u;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC13062f<RemoteAchievement> {
        public b() {
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR IGNORE INTO `achievements` (`code_name`,`synced_ts`,`origin`,`created_ts`) VALUES (?,?,?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, RemoteAchievement entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getCodeName());
            Long lM26211b = C3165a.this.__converters.m26211b(entity.getSyncedTs());
            if (lM26211b == null) {
                statement.mo228F(2);
            } else {
                statement.mo226B(2, lM26211b.longValue());
            }
            statement.mo232m0(3, C3165a.this.m16475p(entity.getOrigin()));
            Long lM26211b2 = C3165a.this.__converters.m26211b(entity.getCreatedTs());
            if (lM26211b2 == null) {
                statement.mo228F(4);
            } else {
                statement.mo226B(4, lM26211b2.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.a$c, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/a$c;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m16481a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.a$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12845a;

        static {
            int[] iArr = new int[EnumC5954m.values().length];
            try {
                iArr[EnumC5954m.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5954m.REMOTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12845a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.a$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.AchievementDao_Impl$replicateRemoteAchievements$2", m26366f = "AchievementDao_Impl.kt", m26367l = {87}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12846t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ List<RemoteAchievement> f12848v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<RemoteAchievement> list, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f12848v = list;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3165a.this.new e(this.f12848v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12846t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C3165a c3165a = C3165a.this;
                List<RemoteAchievement> list = this.f12848v;
                this.f12846t = 1;
                if (C3165a.super.mo16470d(list, this) == objM24843e) {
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

    public C3165a(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__converters = new C5951j();
        this.__db = __db;
        this.__insertAdapterOfLocalAchievementAsAchievement = new a();
        this.__insertAdapterOfRemoteAchievementAsAchievement = new b();
    }

    /* JADX INFO: renamed from: u */
    public static final long m16462u(C3165a c3165a, LocalAchievement localAchievement, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return c3165a.__insertAdapterOfLocalAchievementAsAchievement.m49918f(_connection, localAchievement);
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m16463v(C3165a c3165a, List list, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c3165a.__insertAdapterOfRemoteAchievementAsAchievement.m49915c(_connection, list);
        return Unit.f28062a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public static final Achievement m16464w(String str, String str2, C3165a c3165a, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "Id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "code_name");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "origin");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "created_ts");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "synced_ts");
            Achievement achievement = null;
            Long lValueOf = null;
            if (interfaceC5641dMo225w3.mo233n3()) {
                int i10 = (int) interfaceC5641dMo225w3.getLong(iM19024c);
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c2);
                EnumC5954m enumC5954mM16476q = c3165a.m16476q(interfaceC5641dMo225w3.mo230I2(iM19024c3));
                Instant instantM26210a = c3165a.__converters.m26210a(interfaceC5641dMo225w3.isNull(iM19024c4) ? null : Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c4)));
                if (instantM26210a == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.Instant', but it was NULL.");
                }
                if (!interfaceC5641dMo225w3.isNull(iM19024c5)) {
                    lValueOf = Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c5));
                }
                achievement = new Achievement(i10, strMo230I2, enumC5954mM16476q, instantM26210a, c3165a.__converters.m26210a(lValueOf));
            }
            interfaceC5641dMo225w3.close();
            return achievement;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final List m16465x(String str, C3165a c3165a, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "Id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "code_name");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "origin");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "created_ts");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "synced_ts");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                int i10 = (int) interfaceC5641dMo225w3.getLong(iM19024c);
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c2);
                EnumC5954m enumC5954mM16476q = c3165a.m16476q(interfaceC5641dMo225w3.mo230I2(iM19024c3));
                Long lValueOf = null;
                Instant instantM26210a = c3165a.__converters.m26210a(interfaceC5641dMo225w3.isNull(iM19024c4) ? null : Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c4)));
                if (instantM26210a == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.Instant', but it was NULL.");
                }
                if (!interfaceC5641dMo225w3.isNull(iM19024c5)) {
                    lValueOf = Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c5));
                }
                arrayList.add(new Achievement(i10, strMo230I2, enumC5954mM16476q, instantM26210a, c3165a.__converters.m26210a(lValueOf)));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m16466y(String str, C3165a c3165a, Instant instant, List list, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            Long lM26211b = c3165a.__converters.m26211b(instant);
            if (lM26211b == null) {
                interfaceC5641dMo225w3.mo228F(1);
            } else {
                interfaceC5641dMo225w3.mo226B(1, lM26211b.longValue());
            }
            Iterator it = list.iterator();
            int i10 = 2;
            while (it.hasNext()) {
                interfaceC5641dMo225w3.mo232m0(i10, (String) it.next());
                i10++;
            }
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: z */
    public static final List m16467z(String str, int i10, C3165a c3165a, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "Id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "code_name");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "origin");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "created_ts");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "synced_ts");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                int i11 = (int) interfaceC5641dMo225w3.getLong(iM19024c);
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c2);
                EnumC5954m enumC5954mM16476q = c3165a.m16476q(interfaceC5641dMo225w3.mo230I2(iM19024c3));
                Long lValueOf = null;
                Instant instantM26210a = c3165a.__converters.m26210a(interfaceC5641dMo225w3.isNull(iM19024c4) ? null : Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c4)));
                if (instantM26210a == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.time.Instant', but it was NULL.");
                }
                if (!interfaceC5641dMo225w3.isNull(iM19024c5)) {
                    lValueOf = Long.valueOf(interfaceC5641dMo225w3.getLong(iM19024c5));
                }
                arrayList.add(new Achievement(i11, strMo230I2, enumC5954mM16476q, instantM26210a, c3165a.__converters.m26210a(lValueOf)));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    @Override // gm.InterfaceC5943b
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC3920h<List<Achievement>> mo16468b(final int highWatermarkId) {
        final String str = "SELECT * FROM achievements where id > ? and synced_ts IS NULL";
        return C0087k.m238a(this.__db, false, new String[]{"achievements"}, new Function1() { // from class: gm.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3165a.m16467z(str, highWatermarkId, this, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo16469c(@NotNull InterfaceC4681b<? super List<Achievement>> interfaceC4681b) {
        final String str = "SELECT * FROM achievements";
        return C3557a.m18992e(this.__db, true, false, new Function1() { // from class: gm.g
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3165a.m16465x(str, this, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo16470d(@NotNull List<RemoteAchievement> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18991d = C3557a.m18991d(this.__db, new e(list, null), interfaceC4681b);
        return objM18991d == C5447c.m24843e() ? objM18991d : Unit.f28062a;
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: e */
    public Object mo16471e(@NotNull final LocalAchievement localAchievement, @NotNull InterfaceC4681b<? super Long> interfaceC4681b) {
        return C3557a.m18992e(this.__db, false, true, new Function1() { // from class: gm.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(C3165a.m16462u(this.f23070a, localAchievement, (InterfaceC5639b) obj));
            }
        }, interfaceC4681b);
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo16472g(@NotNull final List<RemoteAchievement> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: gm.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3165a.m16463v(this.f23080a, list, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: h */
    public Object mo16473h(@NotNull final List<String> list, @NotNull final Instant instant, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE achievements SET synced_ts = ");
        sb2.append("?");
        sb2.append(" WHERE code_name in (");
        C3570n.m19036a(sb2, list.size());
        sb2.append(") and synced_ts IS NULL");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: gm.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3165a.m16466y(string, this, instant, list, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // gm.InterfaceC5943b
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo16474i(@NotNull final String str, @NotNull InterfaceC4681b<? super Achievement> interfaceC4681b) {
        final String str2 = "SELECT * from achievements WHERE code_name = ?";
        return C3557a.m18992e(this.__db, true, false, new Function1() { // from class: gm.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3165a.m16464w(str2, str, this, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
    }

    /* JADX INFO: renamed from: p */
    public final String m16475p(EnumC5954m _value) {
        int i10 = d.f12845a[_value.ordinal()];
        if (i10 == 1) {
            return "LOCAL";
        }
        if (i10 == 2) {
            return "REMOTE";
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: q */
    public final EnumC5954m m16476q(String _value) {
        if (Intrinsics.m30301c(_value, "LOCAL")) {
            return EnumC5954m.LOCAL;
        }
        if (Intrinsics.m30301c(_value, "REMOTE")) {
            return EnumC5954m.REMOTE;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
}

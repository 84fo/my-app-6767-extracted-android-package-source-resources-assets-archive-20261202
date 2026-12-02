package com.roblox.universalapp.achievement;

import androidx.room.C0811c;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.achievement.AchievementDatabase_Impl;
import gm.InterfaceC5943b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p025b5.AbstractC1115b;
import p025b5.InterfaceC1114a;
import p067d5.C3557a;
import p067d5.C3571o;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13053a0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/AchievementDatabase_Impl;", "Lcom/roblox/universalapp/achievement/AchievementDatabase;", "<init>", "()V", "Ly4/a0;", "d0", "()Ly4/a0;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", BuildConfig.FLAVOR, "Lxu/c;", BuildConfig.FLAVOR, "y", "()Ljava/util/Map;", BuildConfig.FLAVOR, "Lb5/a;", "w", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb5/b;", "j", "(Ljava/util/Map;)Ljava/util/List;", "Lgm/b;", "Z", "()Lgm/b;", "Lzt/h;", "q", "Lzt/h;", "_achievementDao", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class AchievementDatabase_Impl extends AchievementDatabase {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5943b> _achievementDao = C13941i.m52686a(new Function0() { // from class: gm.i
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchievementDatabase_Impl.m16447b0(this.f23082a);
        }
    });

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.AchievementDatabase_Impl$a */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"com/roblox/universalapp/achievement/AchievementDatabase_Impl$a", "Ly4/a0;", "Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)V", "b", "f", "g", "i", "h", "Ly4/a0$a;", "j", "(Lg5/b;)Ly4/a0$a;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3162a extends AbstractC13053a0 {
        public C3162a() {
            super(1, "82442decbc35917f4ce6f2980cce65b6", "53e6a217c7eeb335c766df948e698df4");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: a */
        public void mo5096a(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `achievements` (`Id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code_name` TEXT NOT NULL, `origin` TEXT NOT NULL, `created_ts` INTEGER NOT NULL, `synced_ts` INTEGER)");
            C5638a.m25523a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_achievements_code_name` ON `achievements` (`code_name`)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            C5638a.m25523a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '82442decbc35917f4ce6f2980cce65b6')");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: b */
        public void mo5097b(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `achievements`");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: f */
        public void mo5098f(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: g */
        public void mo5099g(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AchievementDatabase_Impl.this.m50001K(connection);
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: h */
        public void mo5100h(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: i */
        public void mo5101i(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C3557a.m18988a(connection);
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: j */
        public AbstractC13053a0.a mo5102j(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("Id", new C3571o.a("Id", "INTEGER", true, 1, null, 1));
            linkedHashMap.put("code_name", new C3571o.a("code_name", "TEXT", true, 0, null, 1));
            linkedHashMap.put("origin", new C3571o.a("origin", "TEXT", true, 0, null, 1));
            linkedHashMap.put("created_ts", new C3571o.a("created_ts", "INTEGER", true, 0, null, 1));
            linkedHashMap.put("synced_ts", new C3571o.a("synced_ts", "INTEGER", false, 0, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new C3571o.d("index_achievements_code_name", true, C7218o.m30201d("code_name"), C7218o.m30201d("ASC")));
            C3571o c3571o = new C3571o("achievements", linkedHashMap, linkedHashSet, linkedHashSet2);
            C3571o c3571oM19038a = C3571o.INSTANCE.m19038a(connection, "achievements");
            if (c3571o.equals(c3571oM19038a)) {
                return new AbstractC13053a0.a(true, null);
            }
            return new AbstractC13053a0.a(false, "achievements(com.roblox.universalapp.achievement.Achievement).\n Expected:\n" + c3571o + "\n Found:\n" + c3571oM19038a);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static final C3165a m16447b0(AchievementDatabase_Impl achievementDatabase_Impl) {
        return new C3165a(achievementDatabase_Impl);
    }

    @Override // com.roblox.universalapp.achievement.AchievementDatabase
    @NotNull
    /* JADX INFO: renamed from: Z */
    public InterfaceC5943b mo16444Z() {
        return this._achievementDao.getValue();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public AbstractC13053a0 mo5092n() {
        return new C3162a();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: j */
    public List<AbstractC1115b> mo5090j(@NotNull Map<InterfaceC12969c<? extends InterfaceC1114a>, ? extends InterfaceC1114a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: m */
    public C0811c mo5091m() {
        return new C0811c(this, new LinkedHashMap(), new LinkedHashMap(), "achievements");
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: w */
    public Set<InterfaceC12969c<? extends InterfaceC1114a>> mo5094w() {
        return new LinkedHashSet();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: y */
    public Map<InterfaceC12969c<?>, List<InterfaceC12969c<?>>> mo5095y() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5943b.class), C3165a.INSTANCE.m16481a());
        return linkedHashMap;
    }
}

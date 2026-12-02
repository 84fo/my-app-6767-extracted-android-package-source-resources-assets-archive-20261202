package com.roblox.client.p050db;

import androidx.room.C0811c;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.p050db.RobloxDatabase_Impl;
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
import p478uh.C11695g;
import p478uh.C11701m;
import p478uh.InterfaceC11689a;
import p478uh.InterfaceC11697i;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13053a0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import th.C11382d;
import th.C11383e;
import th.C11384f;
import th.C11385g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, m29992d2 = {"Lcom/roblox/client/db/RobloxDatabase_Impl;", "Lcom/roblox/client/db/RobloxDatabase;", "<init>", "()V", "Ly4/a0;", "e0", "()Ly4/a0;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", BuildConfig.FLAVOR, "Lxu/c;", BuildConfig.FLAVOR, "y", "()Ljava/util/Map;", BuildConfig.FLAVOR, "Lb5/a;", "w", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb5/b;", "j", "(Ljava/util/Map;)Ljava/util/List;", "Luh/a;", "X", "()Luh/a;", "Luh/i;", "Y", "()Luh/i;", "Lzt/h;", "o", "Lzt/h;", "_analyticEventDao", "p", "_notificationIdDao", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class RobloxDatabase_Impl extends RobloxDatabase {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC11689a> _analyticEventDao = C13941i.m52686a(new Function0() { // from class: th.h
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RobloxDatabase_Impl.m15456b0(this.f41819a);
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC11697i> _notificationIdDao = C13941i.m52686a(new Function0() { // from class: th.i
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RobloxDatabase_Impl.m15457c0(this.f41820a);
        }
    });

    /* JADX INFO: renamed from: com.roblox.client.db.RobloxDatabase_Impl$a */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"com/roblox/client/db/RobloxDatabase_Impl$a", "Ly4/a0;", "Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)V", "b", "f", "g", "i", "h", "Ly4/a0$a;", "j", "(Lg5/b;)Ly4/a0$a;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C2956a extends AbstractC13053a0 {
        public C2956a() {
            super(5, "88309002ec78233a9a3477c82fbe69af", "9db1597f250c1e8481d7591a61408d45");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: a */
        public void mo5096a(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `analytic_event` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `serialized_event` TEXT NOT NULL, `event_name` TEXT, `event_context` TEXT, `serialized_params` TEXT, `retry_attempt_count` INTEGER)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `notification_id` (`notification_id` TEXT NOT NULL, `last_received_timestamp_ms` INTEGER NOT NULL, PRIMARY KEY(`notification_id`))");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            C5638a.m25523a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '88309002ec78233a9a3477c82fbe69af')");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: b */
        public void mo5097b(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `analytic_event`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `notification_id`");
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
            RobloxDatabase_Impl.this.m50001K(connection);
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
            linkedHashMap.put("id", new C3571o.a("id", "INTEGER", true, 1, null, 1));
            linkedHashMap.put("serialized_event", new C3571o.a("serialized_event", "TEXT", true, 0, null, 1));
            linkedHashMap.put("event_name", new C3571o.a("event_name", "TEXT", false, 0, null, 1));
            linkedHashMap.put("event_context", new C3571o.a("event_context", "TEXT", false, 0, null, 1));
            linkedHashMap.put("serialized_params", new C3571o.a("serialized_params", "TEXT", false, 0, null, 1));
            linkedHashMap.put("retry_attempt_count", new C3571o.a("retry_attempt_count", "INTEGER", false, 0, null, 1));
            C3571o c3571o = new C3571o("analytic_event", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            C3571o.Companion companion = C3571o.INSTANCE;
            C3571o c3571oM19038a = companion.m19038a(connection, "analytic_event");
            if (!c3571o.equals(c3571oM19038a)) {
                return new AbstractC13053a0.a(false, "analytic_event(com.roblox.client.db.entities.AnalyticEvent).\n Expected:\n" + c3571o + "\n Found:\n" + c3571oM19038a);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("notification_id", new C3571o.a("notification_id", "TEXT", true, 1, null, 1));
            linkedHashMap2.put("last_received_timestamp_ms", new C3571o.a("last_received_timestamp_ms", "INTEGER", true, 0, null, 1));
            C3571o c3571o2 = new C3571o("notification_id", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
            C3571o c3571oM19038a2 = companion.m19038a(connection, "notification_id");
            if (c3571o2.equals(c3571oM19038a2)) {
                return new AbstractC13053a0.a(true, null);
            }
            return new AbstractC13053a0.a(false, "notification_id(com.roblox.client.db.entities.NotificationId).\n Expected:\n" + c3571o2 + "\n Found:\n" + c3571oM19038a2);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static final C11695g m15456b0(RobloxDatabase_Impl robloxDatabase_Impl) {
        return new C11695g(robloxDatabase_Impl);
    }

    /* JADX INFO: renamed from: c0 */
    public static final C11701m m15457c0(RobloxDatabase_Impl robloxDatabase_Impl) {
        return new C11701m(robloxDatabase_Impl);
    }

    @Override // com.roblox.client.p050db.RobloxDatabase
    @NotNull
    /* JADX INFO: renamed from: X */
    public InterfaceC11689a mo15452X() {
        return this._analyticEventDao.getValue();
    }

    @Override // com.roblox.client.p050db.RobloxDatabase
    @NotNull
    /* JADX INFO: renamed from: Y */
    public InterfaceC11697i mo15453Y() {
        return this._notificationIdDao.getValue();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public AbstractC13053a0 mo5092n() {
        return new C2956a();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: j */
    public List<AbstractC1115b> mo5090j(@NotNull Map<InterfaceC12969c<? extends InterfaceC1114a>, ? extends InterfaceC1114a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C11382d());
        arrayList.add(new C11383e());
        arrayList.add(new C11384f());
        arrayList.add(new C11385g());
        return arrayList;
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: m */
    public C0811c mo5091m() {
        return new C0811c(this, new LinkedHashMap(), new LinkedHashMap(), "analytic_event", "notification_id");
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
        linkedHashMap.put(C7252d0.m30323b(InterfaceC11689a.class), C11695g.INSTANCE.m45328a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC11697i.class), C11701m.INSTANCE.m45345a());
        return linkedHashMap;
    }
}

package androidx.work.impl;

import androidx.room.C0811c;
import androidx.work.impl.WorkDatabase_Impl;
import com.github.luben.zstd.BuildConfig;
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
import p150g6.C5646b0;
import p150g6.C5660g;
import p150g6.C5664h0;
import p150g6.C5675l;
import p150g6.C5681n;
import p150g6.C5683n1;
import p150g6.C5702u;
import p150g6.C5704u1;
import p150g6.InterfaceC5645b;
import p150g6.InterfaceC5652d0;
import p150g6.InterfaceC5666i;
import p150g6.InterfaceC5673k0;
import p150g6.InterfaceC5678m;
import p150g6.InterfaceC5687p;
import p150g6.InterfaceC5692q1;
import p150g6.InterfaceC5712y;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13053a0;
import p613z5.C13691k0;
import p613z5.C13694l0;
import p613z5.C13697m0;
import p613z5.C13700n0;
import p613z5.C13703o0;
import p613z5.C13706p0;
import p613z5.C13709q0;
import p613z5.C13712r0;
import p613z5.C13715s0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020 0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020#0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020&0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020)0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010.R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.¨\u0006>"}, m29992d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "Ly4/a0;", "v0", "()Ly4/a0;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", BuildConfig.FLAVOR, "Lxu/c;", BuildConfig.FLAVOR, "y", "()Ljava/util/Map;", BuildConfig.FLAVOR, "Lb5/a;", "w", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb5/b;", "j", "(Ljava/util/Map;)Ljava/util/List;", "Lg6/k0;", "c0", "()Lg6/k0;", "Lg6/b;", "X", "()Lg6/b;", "Lg6/q1;", "d0", "()Lg6/q1;", "Lg6/p;", "Z", "()Lg6/p;", "Lg6/y;", "a0", "()Lg6/y;", "Lg6/d0;", "b0", "()Lg6/d0;", "Lg6/i;", "Y", "()Lg6/i;", "Lzt/h;", "p", "Lzt/h;", "_workSpecDao", "q", "_dependencyDao", "r", "_workTagDao", "s", "_systemIdInfoDao", "t", "_workNameDao", "u", "_workProgressDao", "v", "_preferenceDao", "Lg6/m;", "_rawWorkInfoDao", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5673k0> _workSpecDao = C13941i.m52686a(new Function0() { // from class: z5.t0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5087s0(this.f50096a);
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5645b> _dependencyDao = C13941i.m52686a(new Function0() { // from class: z5.u0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5081m0(this.f50097a);
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5692q1> _workTagDao = C13941i.m52686a(new Function0() { // from class: z5.v0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5088t0(this.f50102a);
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5687p> _systemIdInfoDao = C13941i.m52686a(new Function0() { // from class: z5.w0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5084p0(this.f50107a);
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5712y> _workNameDao = C13941i.m52686a(new Function0() { // from class: z5.x0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5085q0(this.f50109a);
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5652d0> _workProgressDao = C13941i.m52686a(new Function0() { // from class: z5.y0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5086r0(this.f50111a);
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5666i> _preferenceDao = C13941i.m52686a(new Function0() { // from class: z5.z0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5082n0(this.f50114a);
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC5678m> _rawWorkInfoDao = C13941i.m52686a(new Function0() { // from class: z5.a1
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkDatabase_Impl.m5083o0(this.f49945a);
        }
    });

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase_Impl$a */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"androidx/work/impl/WorkDatabase_Impl$a", "Ly4/a0;", "Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)V", "b", "f", "g", "i", "h", "Ly4/a0$a;", "j", "(Lg5/b;)Ly4/a0$a;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class C0841a extends AbstractC13053a0 {
        public C0841a() {
            super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: a */
        public void mo5096a(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            C5638a.m25523a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            C5638a.m25523a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: b */
        public void mo5097b(InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `Dependency`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `WorkSpec`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `WorkTag`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `SystemIdInfo`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `WorkName`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `WorkProgress`");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS `Preference`");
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
            C5638a.m25523a(connection, "PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.m50001K(connection);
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
            linkedHashMap.put("work_spec_id", new C3571o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap.put("prerequisite_id", new C3571o.a("prerequisite_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("work_spec_id"), C7218o.m30201d("id")));
            linkedHashSet.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("prerequisite_id"), C7218o.m30201d("id")));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new C3571o.d("index_Dependency_work_spec_id", false, C7218o.m30201d("work_spec_id"), C7218o.m30201d("ASC")));
            linkedHashSet2.add(new C3571o.d("index_Dependency_prerequisite_id", false, C7218o.m30201d("prerequisite_id"), C7218o.m30201d("ASC")));
            C3571o c3571o = new C3571o("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
            C3571o.Companion companion = C3571o.INSTANCE;
            C3571o c3571oM19038a = companion.m19038a(connection, "Dependency");
            if (!c3571o.equals(c3571oM19038a)) {
                return new AbstractC13053a0.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c3571o + "\n Found:\n" + c3571oM19038a);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("id", new C3571o.a("id", "TEXT", true, 1, null, 1));
            linkedHashMap2.put("state", new C3571o.a("state", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("worker_class_name", new C3571o.a("worker_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input_merger_class_name", new C3571o.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input", new C3571o.a("input", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("output", new C3571o.a("output", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("initial_delay", new C3571o.a("initial_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("interval_duration", new C3571o.a("interval_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("flex_duration", new C3571o.a("flex_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_attempt_count", new C3571o.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_policy", new C3571o.a("backoff_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_delay_duration", new C3571o.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("last_enqueue_time", new C3571o.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            linkedHashMap2.put("minimum_retention_duration", new C3571o.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("schedule_requested_at", new C3571o.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_in_foreground", new C3571o.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("out_of_quota_policy", new C3571o.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("period_count", new C3571o.a("period_count", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("generation", new C3571o.a("generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("next_schedule_time_override", new C3571o.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            linkedHashMap2.put("next_schedule_time_override_generation", new C3571o.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("stop_reason", new C3571o.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            linkedHashMap2.put("trace_tag", new C3571o.a("trace_tag", "TEXT", false, 0, null, 1));
            linkedHashMap2.put("backoff_on_system_interruptions", new C3571o.a("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
            linkedHashMap2.put("required_network_type", new C3571o.a("required_network_type", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("required_network_request", new C3571o.a("required_network_request", "BLOB", true, 0, "x''", 1));
            linkedHashMap2.put("requires_charging", new C3571o.a("requires_charging", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_device_idle", new C3571o.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_battery_not_low", new C3571o.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_storage_not_low", new C3571o.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_content_update_delay", new C3571o.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_max_content_delay", new C3571o.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("content_uri_triggers", new C3571o.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new C3571o.d("index_WorkSpec_schedule_requested_at", false, C7218o.m30201d("schedule_requested_at"), C7218o.m30201d("ASC")));
            linkedHashSet4.add(new C3571o.d("index_WorkSpec_last_enqueue_time", false, C7218o.m30201d("last_enqueue_time"), C7218o.m30201d("ASC")));
            C3571o c3571o2 = new C3571o("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
            C3571o c3571oM19038a2 = companion.m19038a(connection, "WorkSpec");
            if (!c3571o2.equals(c3571oM19038a2)) {
                return new AbstractC13053a0.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c3571o2 + "\n Found:\n" + c3571oM19038a2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("tag", new C3571o.a("tag", "TEXT", true, 1, null, 1));
            linkedHashMap3.put("work_spec_id", new C3571o.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("work_spec_id"), C7218o.m30201d("id")));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new C3571o.d("index_WorkTag_work_spec_id", false, C7218o.m30201d("work_spec_id"), C7218o.m30201d("ASC")));
            C3571o c3571o3 = new C3571o("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
            C3571o c3571oM19038a3 = companion.m19038a(connection, "WorkTag");
            if (!c3571o3.equals(c3571oM19038a3)) {
                return new AbstractC13053a0.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c3571o3 + "\n Found:\n" + c3571oM19038a3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("work_spec_id", new C3571o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap4.put("generation", new C3571o.a("generation", "INTEGER", true, 2, "0", 1));
            linkedHashMap4.put("system_id", new C3571o.a("system_id", "INTEGER", true, 0, null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("work_spec_id"), C7218o.m30201d("id")));
            C3571o c3571o4 = new C3571o("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
            C3571o c3571oM19038a4 = companion.m19038a(connection, "SystemIdInfo");
            if (!c3571o4.equals(c3571oM19038a4)) {
                return new AbstractC13053a0.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c3571o4 + "\n Found:\n" + c3571oM19038a4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("name", new C3571o.a("name", "TEXT", true, 1, null, 1));
            linkedHashMap5.put("work_spec_id", new C3571o.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("work_spec_id"), C7218o.m30201d("id")));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new C3571o.d("index_WorkName_work_spec_id", false, C7218o.m30201d("work_spec_id"), C7218o.m30201d("ASC")));
            C3571o c3571o5 = new C3571o("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
            C3571o c3571oM19038a5 = companion.m19038a(connection, "WorkName");
            if (!c3571o5.equals(c3571oM19038a5)) {
                return new AbstractC13053a0.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c3571o5 + "\n Found:\n" + c3571oM19038a5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("work_spec_id", new C3571o.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap6.put("progress", new C3571o.a("progress", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new C3571o.c("WorkSpec", "CASCADE", "CASCADE", C7218o.m30201d("work_spec_id"), C7218o.m30201d("id")));
            C3571o c3571o6 = new C3571o("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
            C3571o c3571oM19038a6 = companion.m19038a(connection, "WorkProgress");
            if (!c3571o6.equals(c3571oM19038a6)) {
                return new AbstractC13053a0.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c3571o6 + "\n Found:\n" + c3571oM19038a6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("key", new C3571o.a("key", "TEXT", true, 1, null, 1));
            linkedHashMap7.put("long_value", new C3571o.a("long_value", "INTEGER", false, 0, null, 1));
            C3571o c3571o7 = new C3571o("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
            C3571o c3571oM19038a7 = companion.m19038a(connection, "Preference");
            if (c3571o7.equals(c3571oM19038a7)) {
                return new AbstractC13053a0.a(true, null);
            }
            return new AbstractC13053a0.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c3571o7 + "\n Found:\n" + c3571oM19038a7);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static final C5660g m5081m0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5660g(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: n0 */
    public static final C5675l m5082n0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5675l(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: o0 */
    public static final C5681n m5083o0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5681n(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: p0 */
    public static final C5702u m5084p0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5702u(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: q0 */
    public static final C5646b0 m5085q0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5646b0(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: r0 */
    public static final C5664h0 m5086r0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5664h0(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: s0 */
    public static final C5683n1 m5087s0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5683n1(workDatabase_Impl);
    }

    /* JADX INFO: renamed from: t0 */
    public static final C5704u1 m5088t0(WorkDatabase_Impl workDatabase_Impl) {
        return new C5704u1(workDatabase_Impl);
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: X */
    public InterfaceC5645b mo5063X() {
        return this._dependencyDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: Y */
    public InterfaceC5666i mo5064Y() {
        return this._preferenceDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: Z */
    public InterfaceC5687p mo5065Z() {
        return this._systemIdInfoDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: a0 */
    public InterfaceC5712y mo5066a0() {
        return this._workNameDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: b0 */
    public InterfaceC5652d0 mo5067b0() {
        return this._workProgressDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: c0 */
    public InterfaceC5673k0 mo5068c0() {
        return this._workSpecDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    @NotNull
    /* JADX INFO: renamed from: d0 */
    public InterfaceC5692q1 mo5069d0() {
        return this._workTagDao.getValue();
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: j */
    public List<AbstractC1115b> mo5090j(@NotNull Map<InterfaceC12969c<? extends InterfaceC1114a>, ? extends InterfaceC1114a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C13691k0());
        arrayList.add(new C13694l0());
        arrayList.add(new C13697m0());
        arrayList.add(new C13700n0());
        arrayList.add(new C13703o0());
        arrayList.add(new C13706p0());
        arrayList.add(new C13709q0());
        arrayList.add(new C13712r0());
        arrayList.add(new C13715s0());
        return arrayList;
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: m */
    public C0811c mo5091m() {
        return new C0811c(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // p582y4.AbstractC13084u
    @NotNull
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public AbstractC13053a0 mo5092n() {
        return new C0841a();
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
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5673k0.class), C5683n1.INSTANCE.m25690a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5645b.class), C5660g.INSTANCE.m25555a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5692q1.class), C5704u1.INSTANCE.m25721a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5687p.class), C5702u.INSTANCE.m25713a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5712y.class), C5646b0.INSTANCE.m25540a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5652d0.class), C5664h0.INSTANCE.m25565a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5666i.class), C5675l.INSTANCE.m25628a());
        linkedHashMap.put(C7252d0.m30323b(InterfaceC5678m.class), C5681n.INSTANCE.m25629a());
        return linkedHashMap;
    }
}

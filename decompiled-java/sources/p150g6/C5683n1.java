package p150g6;

import androidx.work.C0838b;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006a5.C0087k;
import p067d5.C3557a;
import p067d5.C3565i;
import p067d5.C3566j;
import p087dv.InterfaceC3920h;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p165h6.NetworkRequestCompat;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13060e;
import p582y4.AbstractC13062f;
import p582y4.AbstractC13084u;
import p583y5.C13096d;
import p583y5.C13119o0;
import p583y5.EnumC13090a;
import p583y5.EnumC13101f0;
import p583y5.EnumC13136x;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g6.n1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 I2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010$J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0016¢\u0006\u0004\b)\u0010&J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0016¢\u0006\u0004\b*\u0010&J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020!H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020!2\u0006\u00103\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u00102J\u001f\u0010:\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u00107J\u0017\u0010@\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u00107J\u001f\u0010B\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010A\u001a\u00020!H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020!2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020!H\u0016¢\u0006\u0004\bG\u00100J\u001f\u0010I\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010H\u001a\u00020!H\u0016¢\u0006\u0004\bI\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00060K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010O¨\u0006Q"}, m29992d2 = {"Lg6/n1;", "Lg6/k0;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lg6/j0;", "workSpec", BuildConfig.FLAVOR, "o", "(Lg6/j0;)V", "p", BuildConfig.FLAVOR, "id", "h", "(Ljava/lang/String;)Lg6/j0;", "name", BuildConfig.FLAVOR, "Lg6/j0$b;", "r", "(Ljava/lang/String;)Ljava/util/List;", "Ly5/o0$c;", "g", "(Ljava/lang/String;)Ly5/o0$c;", "Landroidx/work/b;", "l", "tag", "k", "f", "Ldv/h;", BuildConfig.FLAVOR, "s", "()Ldv/h;", BuildConfig.FLAVOR, "schedulerLimit", "t", "(I)Ljava/util/List;", "x", "()Ljava/util/List;", "maxLimit", "m", "e", "w", BuildConfig.FLAVOR, "startingAt", "c", "(J)Ljava/util/List;", "A", "()I", "a", "(Ljava/lang/String;)V", "state", "j", "(Ly5/o0$c;Ljava/lang/String;)I", "i", "(Ljava/lang/String;)I", "b", "output", "u", "(Ljava/lang/String;Landroidx/work/b;)V", "enqueueTime", "v", "(Ljava/lang/String;J)V", "z", "y", "overrideGeneration", "B", "(Ljava/lang/String;I)V", "startTime", "q", "(Ljava/lang/String;J)I", "n", "stopReason", "d", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfWorkSpec", "Ly4/e;", "Ly4/e;", "__updateAdapterOfWorkSpec", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5683n1 implements InterfaceC5673k0 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<C5670j0> __insertAdapterOfWorkSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13060e<C5670j0> __updateAdapterOfWorkSpec;

    /* JADX INFO: renamed from: g6.n1$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/n1$a", "Ly4/f;", "Lg6/j0;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lg6/j0;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<C5670j0> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, C5670j0 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.id);
            statement.mo226B(2, C5707v1.m25733k(entity.state));
            statement.mo232m0(3, entity.workerClassName);
            statement.mo232m0(4, entity.inputMergerClassName);
            C0838b.Companion companion = C0838b.INSTANCE;
            statement.mo227C(5, companion.m5055e(entity.input));
            statement.mo227C(6, companion.m5055e(entity.output));
            statement.mo226B(7, entity.initialDelay);
            statement.mo226B(8, entity.intervalDuration);
            statement.mo226B(9, entity.flexDuration);
            statement.mo226B(10, entity.runAttemptCount);
            statement.mo226B(11, C5707v1.m25723a(entity.backoffPolicy));
            statement.mo226B(12, entity.backoffDelayDuration);
            statement.mo226B(13, entity.lastEnqueueTime);
            statement.mo226B(14, entity.minimumRetentionDuration);
            statement.mo226B(15, entity.scheduleRequestedAt);
            statement.mo226B(16, entity.expedited ? 1L : 0L);
            statement.mo226B(17, C5707v1.m25731i(entity.outOfQuotaPolicy));
            statement.mo226B(18, entity.getPeriodCount());
            statement.mo226B(19, entity.getGeneration());
            statement.mo226B(20, entity.getNextScheduleTimeOverride());
            statement.mo226B(21, entity.getNextScheduleTimeOverrideGeneration());
            statement.mo226B(22, entity.getStopReason());
            String traceTag = entity.getTraceTag();
            if (traceTag == null) {
                statement.mo228F(23);
            } else {
                statement.mo232m0(23, traceTag);
            }
            Boolean backOffOnSystemInterruptions = entity.getBackOffOnSystemInterruptions();
            Integer numValueOf = backOffOnSystemInterruptions != null ? Integer.valueOf(backOffOnSystemInterruptions.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.mo228F(24);
            } else {
                statement.mo226B(24, numValueOf.intValue());
            }
            C13096d c13096d = entity.constraints;
            statement.mo226B(25, C5707v1.m25730h(c13096d.getRequiredNetworkType()));
            statement.mo227C(26, C5707v1.m25725c(c13096d.getRequiredNetworkRequestCompat()));
            statement.mo226B(27, c13096d.getRequiresCharging() ? 1L : 0L);
            statement.mo226B(28, c13096d.getRequiresDeviceIdle() ? 1L : 0L);
            statement.mo226B(29, c13096d.getRequiresBatteryNotLow() ? 1L : 0L);
            statement.mo226B(30, c13096d.getRequiresStorageNotLow() ? 1L : 0L);
            statement.mo226B(31, c13096d.getContentTriggerUpdateDelayMillis());
            statement.mo226B(32, c13096d.getContentTriggerMaxDelayMillis());
            statement.mo227C(33, C5707v1.m25732j(c13096d.m50078c()));
        }
    }

    /* JADX INFO: renamed from: g6.n1$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/n1$b", "Ly4/e;", "Lg6/j0;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "e", "(Lg5/d;Lg6/j0;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b extends AbstractC13060e<C5670j0> {
        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: b */
        public String mo25688b() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo25687a(InterfaceC5641d statement, C5670j0 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.id);
            statement.mo226B(2, C5707v1.m25733k(entity.state));
            statement.mo232m0(3, entity.workerClassName);
            statement.mo232m0(4, entity.inputMergerClassName);
            C0838b.Companion companion = C0838b.INSTANCE;
            statement.mo227C(5, companion.m5055e(entity.input));
            statement.mo227C(6, companion.m5055e(entity.output));
            statement.mo226B(7, entity.initialDelay);
            statement.mo226B(8, entity.intervalDuration);
            statement.mo226B(9, entity.flexDuration);
            statement.mo226B(10, entity.runAttemptCount);
            statement.mo226B(11, C5707v1.m25723a(entity.backoffPolicy));
            statement.mo226B(12, entity.backoffDelayDuration);
            statement.mo226B(13, entity.lastEnqueueTime);
            statement.mo226B(14, entity.minimumRetentionDuration);
            statement.mo226B(15, entity.scheduleRequestedAt);
            statement.mo226B(16, entity.expedited ? 1L : 0L);
            statement.mo226B(17, C5707v1.m25731i(entity.outOfQuotaPolicy));
            statement.mo226B(18, entity.getPeriodCount());
            statement.mo226B(19, entity.getGeneration());
            statement.mo226B(20, entity.getNextScheduleTimeOverride());
            statement.mo226B(21, entity.getNextScheduleTimeOverrideGeneration());
            statement.mo226B(22, entity.getStopReason());
            String traceTag = entity.getTraceTag();
            if (traceTag == null) {
                statement.mo228F(23);
            } else {
                statement.mo232m0(23, traceTag);
            }
            Boolean backOffOnSystemInterruptions = entity.getBackOffOnSystemInterruptions();
            Integer numValueOf = backOffOnSystemInterruptions != null ? Integer.valueOf(backOffOnSystemInterruptions.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.mo228F(24);
            } else {
                statement.mo226B(24, numValueOf.intValue());
            }
            C13096d c13096d = entity.constraints;
            statement.mo226B(25, C5707v1.m25730h(c13096d.getRequiredNetworkType()));
            statement.mo227C(26, C5707v1.m25725c(c13096d.getRequiredNetworkRequestCompat()));
            statement.mo226B(27, c13096d.getRequiresCharging() ? 1L : 0L);
            statement.mo226B(28, c13096d.getRequiresDeviceIdle() ? 1L : 0L);
            statement.mo226B(29, c13096d.getRequiresBatteryNotLow() ? 1L : 0L);
            statement.mo226B(30, c13096d.getRequiresStorageNotLow() ? 1L : 0L);
            statement.mo226B(31, c13096d.getContentTriggerUpdateDelayMillis());
            statement.mo226B(32, c13096d.getContentTriggerMaxDelayMillis());
            statement.mo227C(33, C5707v1.m25732j(c13096d.m50078c()));
            statement.mo232m0(34, entity.id);
        }
    }

    /* JADX INFO: renamed from: g6.n1$c, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg6/n1$c;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m25690a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C5683n1(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfWorkSpec = new a();
        this.__updateAdapterOfWorkSpec = new b();
    }

    /* JADX INFO: renamed from: A0 */
    public static final int m25630A0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m25631B0(String str, long j10, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, j10);
            interfaceC5641dMo225w3.mo232m0(2, str2);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m25633C0(String str, C0838b c0838b, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo227C(1, C0838b.INSTANCE.m5055e(c0838b));
            interfaceC5641dMo225w3.mo232m0(2, str2);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public static final int m25635D0(String str, C13119o0.c cVar, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, C5707v1.m25733k(cVar));
            interfaceC5641dMo225w3.mo232m0(2, str2);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public static final Unit m25637E0(String str, int i10, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            interfaceC5641dMo225w3.mo232m0(2, str2);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m25639F0(C5683n1 c5683n1, C5670j0 c5670j0, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5683n1.__updateAdapterOfWorkSpec.m49910c(_connection, c5670j0);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final int m25664e0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            return interfaceC5641dMo225w3.mo233n3() ? (int) interfaceC5641dMo225w3.getLong(0) : 0;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m25665f0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static final List m25666g0(String str, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i11 = iM19024c13;
                int i12 = iM19024c14;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i13 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i14 = iM19024c;
                int i15 = iM19024c2;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(i11);
                long j15 = interfaceC5641dMo225w3.getLong(i12);
                int i16 = iM19024c15;
                long j16 = interfaceC5641dMo225w3.getLong(i16);
                iM19024c15 = i16;
                int i17 = iM19024c16;
                int i18 = iM19024c3;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i17)) != 0;
                int i19 = iM19024c17;
                int i20 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i19));
                int i21 = iM19024c18;
                int i22 = (int) interfaceC5641dMo225w3.getLong(i21);
                int i23 = iM19024c19;
                int i24 = (int) interfaceC5641dMo225w3.getLong(i23);
                int i25 = iM19024c20;
                long j17 = interfaceC5641dMo225w3.getLong(i25);
                int i26 = iM19024c21;
                int i27 = (int) interfaceC5641dMo225w3.getLong(i26);
                iM19024c21 = i26;
                iM19024c22 = iM19024c22;
                int i28 = (int) interfaceC5641dMo225w3.getLong(iM19024c22);
                int i29 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i29) ? null : interfaceC5641dMo225w3.mo230I2(i29);
                int i30 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i30) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i31 = iM19024c25;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i31));
                int i32 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i32));
                int i33 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                int i34 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                int i35 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i35)) != 0;
                iM19024c29 = i35;
                int i36 = iM19024c30;
                int i37 = iM19024c31;
                int i38 = iM19024c32;
                iM19024c31 = i37;
                int i39 = iM19024c33;
                arrayList.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i36)) != 0, interfaceC5641dMo225w3.getLong(i37), interfaceC5641dMo225w3.getLong(i38), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i39))), i13, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i22, i24, j17, i27, i28, strMo230I5, bool));
                iM19024c28 = i34;
                iM19024c4 = i20;
                iM19024c17 = i19;
                iM19024c18 = i21;
                iM19024c19 = i23;
                iM19024c20 = i25;
                iM19024c23 = i29;
                iM19024c24 = i30;
                iM19024c25 = i31;
                iM19024c26 = i32;
                iM19024c27 = i33;
                iM19024c33 = i39;
                iM19024c32 = i38;
                iM19024c30 = i36;
                iM19024c = i14;
                iM19024c13 = i11;
                iM19024c14 = i12;
                iM19024c2 = i15;
                iM19024c3 = i18;
                iM19024c16 = i17;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static final List m25667h0(String str, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i11 = iM19024c13;
                int i12 = iM19024c14;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i13 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i14 = iM19024c;
                int i15 = iM19024c2;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(i11);
                long j15 = interfaceC5641dMo225w3.getLong(i12);
                int i16 = iM19024c15;
                long j16 = interfaceC5641dMo225w3.getLong(i16);
                iM19024c15 = i16;
                int i17 = iM19024c16;
                int i18 = iM19024c3;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i17)) != 0;
                int i19 = iM19024c17;
                int i20 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i19));
                int i21 = iM19024c18;
                int i22 = (int) interfaceC5641dMo225w3.getLong(i21);
                int i23 = iM19024c19;
                int i24 = (int) interfaceC5641dMo225w3.getLong(i23);
                int i25 = iM19024c20;
                long j17 = interfaceC5641dMo225w3.getLong(i25);
                int i26 = iM19024c21;
                int i27 = (int) interfaceC5641dMo225w3.getLong(i26);
                iM19024c21 = i26;
                iM19024c22 = iM19024c22;
                int i28 = (int) interfaceC5641dMo225w3.getLong(iM19024c22);
                int i29 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i29) ? null : interfaceC5641dMo225w3.mo230I2(i29);
                int i30 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i30) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i31 = iM19024c25;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i31));
                int i32 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i32));
                int i33 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                int i34 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                int i35 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i35)) != 0;
                iM19024c29 = i35;
                int i36 = iM19024c30;
                int i37 = iM19024c31;
                int i38 = iM19024c32;
                iM19024c31 = i37;
                int i39 = iM19024c33;
                arrayList.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i36)) != 0, interfaceC5641dMo225w3.getLong(i37), interfaceC5641dMo225w3.getLong(i38), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i39))), i13, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i22, i24, j17, i27, i28, strMo230I5, bool));
                iM19024c28 = i34;
                iM19024c4 = i20;
                iM19024c17 = i19;
                iM19024c18 = i21;
                iM19024c19 = i23;
                iM19024c20 = i25;
                iM19024c23 = i29;
                iM19024c24 = i30;
                iM19024c25 = i31;
                iM19024c26 = i32;
                iM19024c27 = i33;
                iM19024c33 = i39;
                iM19024c32 = i38;
                iM19024c30 = i36;
                iM19024c = i14;
                iM19024c13 = i11;
                iM19024c14 = i12;
                iM19024c2 = i15;
                iM19024c3 = i18;
                iM19024c16 = i17;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static final List m25668i0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i10 = iM19024c14;
                ArrayList arrayList2 = arrayList;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i11 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i12 = iM19024c2;
                int i13 = iM19024c3;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(iM19024c13);
                long j15 = interfaceC5641dMo225w3.getLong(i10);
                int i14 = iM19024c15;
                long j16 = interfaceC5641dMo225w3.getLong(i14);
                int i15 = iM19024c;
                int i16 = iM19024c16;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i16)) != 0;
                int i17 = iM19024c17;
                int i18 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i17));
                int i19 = iM19024c18;
                int i20 = iM19024c5;
                int i21 = (int) interfaceC5641dMo225w3.getLong(i19);
                int i22 = iM19024c19;
                int i23 = (int) interfaceC5641dMo225w3.getLong(i22);
                int i24 = iM19024c20;
                long j17 = interfaceC5641dMo225w3.getLong(i24);
                int i25 = iM19024c21;
                int i26 = (int) interfaceC5641dMo225w3.getLong(i25);
                int i27 = iM19024c22;
                int i28 = (int) interfaceC5641dMo225w3.getLong(i27);
                int i29 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i29) ? null : interfaceC5641dMo225w3.mo230I2(i29);
                int i30 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i30) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iM19024c25;
                Boolean bool = boolValueOf;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i31));
                int i32 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i32));
                iM19024c25 = i31;
                iM19024c26 = i32;
                int i33 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                iM19024c27 = i33;
                int i34 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                int i35 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i35)) != 0;
                iM19024c29 = i35;
                int i36 = iM19024c30;
                int i37 = iM19024c31;
                int i38 = iM19024c32;
                int i39 = iM19024c33;
                iM19024c33 = i39;
                arrayList2.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i36)) != 0, interfaceC5641dMo225w3.getLong(i37), interfaceC5641dMo225w3.getLong(i38), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i39))), i11, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i21, i23, j17, i26, i28, strMo230I5, bool));
                iM19024c30 = i36;
                iM19024c4 = i18;
                iM19024c17 = i17;
                iM19024c19 = i22;
                iM19024c22 = i27;
                iM19024c24 = i30;
                iM19024c31 = i37;
                iM19024c32 = i38;
                iM19024c2 = i12;
                iM19024c14 = i10;
                iM19024c3 = i13;
                arrayList = arrayList2;
                iM19024c = i15;
                iM19024c15 = i14;
                iM19024c16 = i16;
                iM19024c20 = i24;
                iM19024c21 = i25;
                iM19024c23 = i29;
                iM19024c28 = i34;
                iM19024c5 = i20;
                iM19024c18 = i19;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static final List m25669j0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                arrayList.add(C0838b.INSTANCE.m5054a(interfaceC5641dMo225w3.getBlob(0)));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final List m25670k0(String str, long j10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, j10);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i10 = iM19024c13;
                int i11 = iM19024c14;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i12 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i13 = iM19024c;
                int i14 = iM19024c2;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j14 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j15 = interfaceC5641dMo225w3.getLong(i10);
                long j16 = interfaceC5641dMo225w3.getLong(i11);
                int i15 = iM19024c15;
                long j17 = interfaceC5641dMo225w3.getLong(i15);
                iM19024c15 = i15;
                int i16 = iM19024c16;
                int i17 = iM19024c3;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i16)) != 0;
                int i18 = iM19024c17;
                int i19 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i18));
                int i20 = iM19024c18;
                int i21 = (int) interfaceC5641dMo225w3.getLong(i20);
                int i22 = iM19024c19;
                int i23 = (int) interfaceC5641dMo225w3.getLong(i22);
                int i24 = iM19024c20;
                long j18 = interfaceC5641dMo225w3.getLong(i24);
                int i25 = iM19024c21;
                int i26 = (int) interfaceC5641dMo225w3.getLong(i25);
                iM19024c21 = i25;
                iM19024c22 = iM19024c22;
                int i27 = (int) interfaceC5641dMo225w3.getLong(iM19024c22);
                int i28 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i28) ? null : interfaceC5641dMo225w3.mo230I2(i28);
                int i29 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i29) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i29));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i30 = iM19024c25;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i30));
                int i31 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i31));
                int i32 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i32)) != 0;
                int i33 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                int i34 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                iM19024c29 = i34;
                int i35 = iM19024c30;
                int i36 = iM19024c31;
                int i37 = iM19024c32;
                iM19024c31 = i36;
                int i38 = iM19024c33;
                arrayList.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j11, j12, j13, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i35)) != 0, interfaceC5641dMo225w3.getLong(i36), interfaceC5641dMo225w3.getLong(i37), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i38))), i12, enumC13090aM25726d, j14, j15, j16, j17, z10, enumC13101f0M25728f, i21, i23, j18, i26, i27, strMo230I5, bool));
                iM19024c4 = i19;
                iM19024c17 = i18;
                iM19024c18 = i20;
                iM19024c19 = i22;
                iM19024c20 = i24;
                iM19024c23 = i28;
                iM19024c24 = i29;
                iM19024c25 = i30;
                iM19024c26 = i31;
                iM19024c27 = i32;
                iM19024c28 = i33;
                iM19024c33 = i38;
                iM19024c32 = i37;
                iM19024c30 = i35;
                iM19024c = i13;
                iM19024c13 = i10;
                iM19024c14 = i11;
                iM19024c2 = i14;
                iM19024c3 = i17;
                iM19024c16 = i16;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static final List m25671l0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i10 = iM19024c14;
                ArrayList arrayList2 = arrayList;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i11 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i12 = iM19024c2;
                int i13 = iM19024c3;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(iM19024c13);
                long j15 = interfaceC5641dMo225w3.getLong(i10);
                int i14 = iM19024c15;
                long j16 = interfaceC5641dMo225w3.getLong(i14);
                int i15 = iM19024c;
                int i16 = iM19024c16;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i16)) != 0;
                int i17 = iM19024c17;
                int i18 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i17));
                int i19 = iM19024c18;
                int i20 = iM19024c5;
                int i21 = (int) interfaceC5641dMo225w3.getLong(i19);
                int i22 = iM19024c19;
                int i23 = (int) interfaceC5641dMo225w3.getLong(i22);
                int i24 = iM19024c20;
                long j17 = interfaceC5641dMo225w3.getLong(i24);
                int i25 = iM19024c21;
                int i26 = (int) interfaceC5641dMo225w3.getLong(i25);
                int i27 = iM19024c22;
                int i28 = (int) interfaceC5641dMo225w3.getLong(i27);
                int i29 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i29) ? null : interfaceC5641dMo225w3.mo230I2(i29);
                int i30 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i30) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iM19024c25;
                Boolean bool = boolValueOf;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i31));
                int i32 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i32));
                iM19024c25 = i31;
                iM19024c26 = i32;
                int i33 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                iM19024c27 = i33;
                int i34 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                int i35 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i35)) != 0;
                iM19024c29 = i35;
                int i36 = iM19024c30;
                int i37 = iM19024c31;
                int i38 = iM19024c32;
                int i39 = iM19024c33;
                iM19024c33 = i39;
                arrayList2.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i36)) != 0, interfaceC5641dMo225w3.getLong(i37), interfaceC5641dMo225w3.getLong(i38), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i39))), i11, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i21, i23, j17, i26, i28, strMo230I5, bool));
                iM19024c30 = i36;
                iM19024c4 = i18;
                iM19024c17 = i17;
                iM19024c19 = i22;
                iM19024c22 = i27;
                iM19024c24 = i30;
                iM19024c31 = i37;
                iM19024c32 = i38;
                iM19024c2 = i12;
                iM19024c14 = i10;
                iM19024c3 = i13;
                arrayList = arrayList2;
                iM19024c = i15;
                iM19024c15 = i14;
                iM19024c16 = i16;
                iM19024c20 = i24;
                iM19024c21 = i25;
                iM19024c23 = i29;
                iM19024c28 = i34;
                iM19024c5 = i20;
                iM19024c18 = i19;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static final List m25672m0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                int i10 = iM19024c14;
                ArrayList arrayList2 = arrayList;
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i11 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                int i12 = iM19024c2;
                int i13 = iM19024c3;
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(iM19024c13);
                long j15 = interfaceC5641dMo225w3.getLong(i10);
                int i14 = iM19024c15;
                long j16 = interfaceC5641dMo225w3.getLong(i14);
                int i15 = iM19024c;
                int i16 = iM19024c16;
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(i16)) != 0;
                int i17 = iM19024c17;
                int i18 = iM19024c4;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(i17));
                int i19 = iM19024c18;
                int i20 = iM19024c5;
                int i21 = (int) interfaceC5641dMo225w3.getLong(i19);
                int i22 = iM19024c19;
                int i23 = (int) interfaceC5641dMo225w3.getLong(i22);
                int i24 = iM19024c20;
                long j17 = interfaceC5641dMo225w3.getLong(i24);
                int i25 = iM19024c21;
                int i26 = (int) interfaceC5641dMo225w3.getLong(i25);
                int i27 = iM19024c22;
                int i28 = (int) interfaceC5641dMo225w3.getLong(i27);
                int i29 = iM19024c23;
                Boolean boolValueOf = null;
                String strMo230I5 = interfaceC5641dMo225w3.isNull(i29) ? null : interfaceC5641dMo225w3.mo230I2(i29);
                int i30 = iM19024c24;
                Integer numValueOf = interfaceC5641dMo225w3.isNull(i30) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(i30));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i31 = iM19024c25;
                Boolean bool = boolValueOf;
                EnumC13136x enumC13136xM25727e = C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(i31));
                int i32 = iM19024c26;
                NetworkRequestCompat networkRequestCompatM25734l = C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(i32));
                iM19024c25 = i31;
                iM19024c26 = i32;
                int i33 = iM19024c27;
                boolean z11 = ((int) interfaceC5641dMo225w3.getLong(i33)) != 0;
                iM19024c27 = i33;
                int i34 = iM19024c28;
                boolean z12 = ((int) interfaceC5641dMo225w3.getLong(i34)) != 0;
                int i35 = iM19024c29;
                boolean z13 = ((int) interfaceC5641dMo225w3.getLong(i35)) != 0;
                iM19024c29 = i35;
                int i36 = iM19024c30;
                int i37 = iM19024c31;
                int i38 = iM19024c32;
                int i39 = iM19024c33;
                iM19024c33 = i39;
                arrayList2.add(new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(networkRequestCompatM25734l, enumC13136xM25727e, z11, z12, z13, ((int) interfaceC5641dMo225w3.getLong(i36)) != 0, interfaceC5641dMo225w3.getLong(i37), interfaceC5641dMo225w3.getLong(i38), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(i39))), i11, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i21, i23, j17, i26, i28, strMo230I5, bool));
                iM19024c30 = i36;
                iM19024c4 = i18;
                iM19024c17 = i17;
                iM19024c19 = i22;
                iM19024c22 = i27;
                iM19024c24 = i30;
                iM19024c31 = i37;
                iM19024c32 = i38;
                iM19024c2 = i12;
                iM19024c14 = i10;
                iM19024c3 = i13;
                arrayList = arrayList2;
                iM19024c = i15;
                iM19024c15 = i14;
                iM19024c16 = i16;
                iM19024c20 = i24;
                iM19024c21 = i25;
                iM19024c23 = i29;
                iM19024c28 = i34;
                iM19024c5 = i20;
                iM19024c18 = i19;
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static final C13119o0.c m25673n0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            C13119o0.c cVarM25729g = null;
            if (interfaceC5641dMo225w3.mo233n3()) {
                Integer numValueOf = interfaceC5641dMo225w3.isNull(0) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(0));
                if (numValueOf != null) {
                    cVarM25729g = C5707v1.m25729g(numValueOf.intValue());
                }
            }
            return cVarM25729g;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public static final List m25674o0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                arrayList.add(interfaceC5641dMo225w3.mo230I2(0));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public static final List m25675p0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                arrayList.add(interfaceC5641dMo225w3.mo230I2(0));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public static final C5670j0 m25676q0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "state");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "worker_class_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "input_merger_class_name");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "input");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "output");
            int iM19024c7 = C3566j.m19024c(interfaceC5641dMo225w3, "initial_delay");
            int iM19024c8 = C3566j.m19024c(interfaceC5641dMo225w3, "interval_duration");
            int iM19024c9 = C3566j.m19024c(interfaceC5641dMo225w3, "flex_duration");
            int iM19024c10 = C3566j.m19024c(interfaceC5641dMo225w3, "run_attempt_count");
            int iM19024c11 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_policy");
            int iM19024c12 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_delay_duration");
            int iM19024c13 = C3566j.m19024c(interfaceC5641dMo225w3, "last_enqueue_time");
            int iM19024c14 = C3566j.m19024c(interfaceC5641dMo225w3, "minimum_retention_duration");
            int iM19024c15 = C3566j.m19024c(interfaceC5641dMo225w3, "schedule_requested_at");
            int iM19024c16 = C3566j.m19024c(interfaceC5641dMo225w3, "run_in_foreground");
            int iM19024c17 = C3566j.m19024c(interfaceC5641dMo225w3, "out_of_quota_policy");
            int iM19024c18 = C3566j.m19024c(interfaceC5641dMo225w3, "period_count");
            int iM19024c19 = C3566j.m19024c(interfaceC5641dMo225w3, "generation");
            int iM19024c20 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override");
            int iM19024c21 = C3566j.m19024c(interfaceC5641dMo225w3, "next_schedule_time_override_generation");
            int iM19024c22 = C3566j.m19024c(interfaceC5641dMo225w3, "stop_reason");
            int iM19024c23 = C3566j.m19024c(interfaceC5641dMo225w3, "trace_tag");
            int iM19024c24 = C3566j.m19024c(interfaceC5641dMo225w3, "backoff_on_system_interruptions");
            int iM19024c25 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_type");
            int iM19024c26 = C3566j.m19024c(interfaceC5641dMo225w3, "required_network_request");
            int iM19024c27 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_charging");
            int iM19024c28 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_device_idle");
            int iM19024c29 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_battery_not_low");
            int iM19024c30 = C3566j.m19024c(interfaceC5641dMo225w3, "requires_storage_not_low");
            int iM19024c31 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_content_update_delay");
            int iM19024c32 = C3566j.m19024c(interfaceC5641dMo225w3, "trigger_max_content_delay");
            int iM19024c33 = C3566j.m19024c(interfaceC5641dMo225w3, "content_uri_triggers");
            C5670j0 c5670j0 = null;
            Boolean boolValueOf = null;
            if (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19024c);
                C13119o0.c cVarM25729g = C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(iM19024c2));
                String strMo230I3 = interfaceC5641dMo225w3.mo230I2(iM19024c3);
                String strMo230I4 = interfaceC5641dMo225w3.mo230I2(iM19024c4);
                byte[] blob = interfaceC5641dMo225w3.getBlob(iM19024c5);
                C0838b.Companion companion = C0838b.INSTANCE;
                C0838b c0838bM5054a = companion.m5054a(blob);
                C0838b c0838bM5054a2 = companion.m5054a(interfaceC5641dMo225w3.getBlob(iM19024c6));
                long j10 = interfaceC5641dMo225w3.getLong(iM19024c7);
                long j11 = interfaceC5641dMo225w3.getLong(iM19024c8);
                long j12 = interfaceC5641dMo225w3.getLong(iM19024c9);
                int i10 = (int) interfaceC5641dMo225w3.getLong(iM19024c10);
                EnumC13090a enumC13090aM25726d = C5707v1.m25726d((int) interfaceC5641dMo225w3.getLong(iM19024c11));
                long j13 = interfaceC5641dMo225w3.getLong(iM19024c12);
                long j14 = interfaceC5641dMo225w3.getLong(iM19024c13);
                long j15 = interfaceC5641dMo225w3.getLong(iM19024c14);
                long j16 = interfaceC5641dMo225w3.getLong(iM19024c15);
                boolean z10 = ((int) interfaceC5641dMo225w3.getLong(iM19024c16)) != 0;
                EnumC13101f0 enumC13101f0M25728f = C5707v1.m25728f((int) interfaceC5641dMo225w3.getLong(iM19024c17));
                int i11 = (int) interfaceC5641dMo225w3.getLong(iM19024c18);
                int i12 = (int) interfaceC5641dMo225w3.getLong(iM19024c19);
                long j17 = interfaceC5641dMo225w3.getLong(iM19024c20);
                int i13 = (int) interfaceC5641dMo225w3.getLong(iM19024c21);
                int i14 = (int) interfaceC5641dMo225w3.getLong(iM19024c22);
                String strMo230I5 = interfaceC5641dMo225w3.isNull(iM19024c23) ? null : interfaceC5641dMo225w3.mo230I2(iM19024c23);
                Integer numValueOf = interfaceC5641dMo225w3.isNull(iM19024c24) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(iM19024c24));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                c5670j0 = new C5670j0(strMo230I2, cVarM25729g, strMo230I3, strMo230I4, c0838bM5054a, c0838bM5054a2, j10, j11, j12, new C13096d(C5707v1.m25734l(interfaceC5641dMo225w3.getBlob(iM19024c26)), C5707v1.m25727e((int) interfaceC5641dMo225w3.getLong(iM19024c25)), ((int) interfaceC5641dMo225w3.getLong(iM19024c27)) != 0, ((int) interfaceC5641dMo225w3.getLong(iM19024c28)) != 0, ((int) interfaceC5641dMo225w3.getLong(iM19024c29)) != 0, ((int) interfaceC5641dMo225w3.getLong(iM19024c30)) != 0, interfaceC5641dMo225w3.getLong(iM19024c31), interfaceC5641dMo225w3.getLong(iM19024c32), C5707v1.m25724b(interfaceC5641dMo225w3.getBlob(iM19024c33))), i10, enumC13090aM25726d, j13, j14, j15, j16, z10, enumC13101f0M25728f, i11, i12, j17, i13, i14, strMo230I5, boolValueOf);
            }
            return c5670j0;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public static final List m25677r0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                arrayList.add(new C5670j0.IdAndState(interfaceC5641dMo225w3.mo230I2(0), C5707v1.m25729g((int) interfaceC5641dMo225w3.getLong(1))));
            }
            interfaceC5641dMo225w3.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC5641dMo225w3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static final boolean m25678s0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            boolean z10 = false;
            if (interfaceC5641dMo225w3.mo233n3() && ((int) interfaceC5641dMo225w3.getLong(0)) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m25679t0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static final int m25680u0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m25681v0(C5683n1 c5683n1, C5670j0 c5670j0, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5683n1.__insertAdapterOfWorkSpec.m49916d(_connection, c5670j0);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final int m25682w0(String str, long j10, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, j10);
            interfaceC5641dMo225w3.mo232m0(2, str2);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static final int m25683x0(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m25684y0(String str, String str2, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo226B(2, i10);
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static final int m25685z0(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: A */
    public int mo25595A() {
        final String str = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)";
        return ((Number) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.h1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25664e0(str, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: B */
    public void mo25596B(@NotNull final String id2, final int overrideGeneration) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.y0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25684y0(str, id2, overrideGeneration, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: a */
    public void mo25597a(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "DELETE FROM workspec WHERE id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.i1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25665f0(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: b */
    public void mo25598b(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.a1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25679t0(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: c */
    public List<C5670j0> mo25599c(final long startingAt) {
        final String str = "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.m0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25670k0(str, startingAt, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: d */
    public void mo25600d(@NotNull final String id2, final int stopReason) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET stop_reason=? WHERE id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.g1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25637E0(str, stopReason, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: e */
    public List<C5670j0> mo25601e() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.n0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25672m0(str, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: f */
    public List<String> mo25602f(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.t0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25674o0(str, name, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @Nullable
    /* JADX INFO: renamed from: g */
    public C13119o0.c mo25603g(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT state FROM workspec WHERE id=?";
        return (C13119o0.c) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.s0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25673n0(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @Nullable
    /* JADX INFO: renamed from: h */
    public C5670j0 mo25604h(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT * FROM workspec WHERE id=?";
        return (C5670j0) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25676q0(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: i */
    public int mo25605i(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.u0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25630A0(str, id2, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: j */
    public int mo25606j(@NotNull final C13119o0.c state, @NotNull final String id2) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET state=? WHERE id=?";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.r0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25635D0(str, state, id2, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: k */
    public List<String> mo25607k(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.b1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25675p0(str, tag, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: l */
    public List<C0838b> mo25608l(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.d1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25669j0(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: m */
    public List<C5670j0> mo25609m(final int maxLimit) {
        final String str = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.k1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25666g0(str, maxLimit, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: n */
    public int mo25610n() {
        final String str = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.l1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25683x0(str, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: o */
    public void mo25611o(@NotNull final C5670j0 workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.w0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25681v0(this.f22563a, workSpec, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: p */
    public void mo25612p(@NotNull final C5670j0 workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.c1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25639F0(this.f22410a, workSpec, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: q */
    public int mo25613q(@NotNull final String id2, final long startTime) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.p0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25682w0(str, startTime, id2, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: r */
    public List<C5670j0.IdAndState> mo25614r(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final String str = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.m1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25677r0(str, name, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: s */
    public InterfaceC3920h<Boolean> mo25615s() {
        final String str = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1";
        return C0087k.m238a(this.__db, false, new String[]{"workspec"}, new Function1() { // from class: g6.j1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5683n1.m25678s0(str, (InterfaceC5639b) obj));
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: t */
    public List<C5670j0> mo25616t(final int schedulerLimit) {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.o0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25667h0(str, schedulerLimit, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: u */
    public void mo25617u(@NotNull final String id2, @NotNull final C0838b output) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(output, "output");
        final String str = "UPDATE workspec SET output=? WHERE id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.v0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25633C0(str, output, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: v */
    public void mo25618v(@NotNull final String id2, final long enqueueTime) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.x0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25631B0(str, enqueueTime, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: w */
    public List<C5670j0> mo25619w() {
        final String str = "SELECT * FROM workspec WHERE state=1";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.q0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25671l0(str, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    @NotNull
    /* JADX INFO: renamed from: x */
    public List<C5670j0> mo25620x() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5683n1.m25668i0(str, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: y */
    public int mo25621y(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.z0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25685z0(str, id2, (InterfaceC5639b) obj));
            }
        })).intValue();
    }

    @Override // p150g6.InterfaceC5673k0
    /* JADX INFO: renamed from: z */
    public int mo25622z(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        return ((Number) C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.e1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C5683n1.m25680u0(str, id2, (InterfaceC5639b) obj));
            }
        })).intValue();
    }
}

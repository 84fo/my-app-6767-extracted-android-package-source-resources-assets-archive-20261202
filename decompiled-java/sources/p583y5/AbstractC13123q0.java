package p583y5;

import android.annotation.SuppressLint;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import com.github.luben.zstd.BuildConfig;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p150g6.C5670j0;
import p165h6.C6120i;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: y5.q0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000b\u000eB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068G¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Ly5/q0;", BuildConfig.FLAVOR, "Ljava/util/UUID;", "id", "Lg6/j0;", "workSpec", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tags", "<init>", "(Ljava/util/UUID;Lg6/j0;Ljava/util/Set;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Lg6/j0;", "d", "()Lg6/j0;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13123q0 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UUID id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5670j0 workSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<String> tags;

    /* JADX INFO: renamed from: y5.q0$a */
    @Metadata(m29991d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010%J\u001f\u0010(\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00028\u00002\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00028\u0001¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00028\u0001H ¢\u0006\u0004\b0\u0010/R\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b2\u00103R\"\u0010:\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010F\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER \u0010K\u001a\b\u0012\u0004\u0012\u00020\"0G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010N\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, m29992d2 = {"Ly5/q0$a;", "B", "Ly5/q0;", "W", BuildConfig.FLAVOR, "Ljava/lang/Class;", "Landroidx/work/c;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "m", "(Ljava/util/UUID;)Ly5/q0$a;", "Ly5/a;", "backoffPolicy", BuildConfig.FLAVOR, "backoffDelay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "i", "(Ly5/a;JLjava/util/concurrent/TimeUnit;)Ly5/q0$a;", "Ljava/time/Duration;", "duration", "j", "(Ly5/a;Ljava/time/Duration;)Ly5/q0$a;", "Ly5/d;", "constraints", "k", "(Ly5/d;)Ly5/q0$a;", "Landroidx/work/b;", "inputData", "o", "(Landroidx/work/b;)Ly5/q0$a;", BuildConfig.FLAVOR, "tag", "a", "(Ljava/lang/String;)Ly5/q0$a;", "traceTag", "p", "n", "(JLjava/util/concurrent/TimeUnit;)Ly5/q0$a;", "Ly5/f0;", "policy", "l", "(Ly5/f0;)Ly5/q0$a;", "b", "()Ly5/q0;", "c", "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", BuildConfig.FLAVOR, "Z", "d", "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "Lg6/j0;", "Lg6/j0;", "h", "()Lg6/j0;", "setWorkSpec$work_runtime_release", "(Lg6/j0;)V", "workSpec", BuildConfig.FLAVOR, "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()Ly5/q0$a;", "thisObject", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class a<B extends a<B, ?>, W extends AbstractC13123q0> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Class<? extends AbstractC0839c> workerClass;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean backoffCriteriaSet;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public UUID id;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C5670j0 workSpec;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Set<String> tags;

        public a(@NotNull Class<? extends AbstractC0839c> workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            this.workerClass = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            this.id = uuidRandomUUID;
            String string = this.id.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.workSpec = new C5670j0(string, name);
            String name2 = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            this.tags = C7223q0.m30232e(name2);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final B m50150a(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tags.add(tag);
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final W m50151b() {
            W w5 = (W) mo50116c();
            C13096d c13096d = this.workSpec.constraints;
            boolean z10 = c13096d.m50082g() || c13096d.getRequiresBatteryNotLow() || c13096d.getRequiresCharging() || c13096d.getRequiresDeviceIdle();
            C5670j0 c5670j0 = this.workSpec;
            if (c5670j0.expedited) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (c5670j0.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String traceTag = c5670j0.getTraceTag();
            if (traceTag == null) {
                C5670j0 c5670j1 = this.workSpec;
                c5670j1.m25588u(AbstractC13123q0.INSTANCE.m50165b(c5670j1.workerClassName));
            } else if (traceTag.length() > 127) {
                this.workSpec.m25588u(C7297c0.m30545z1(traceTag, 127));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            m50160m(uuidRandomUUID);
            return w5;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public abstract W mo50116c();

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBackoffCriteriaSet() {
            return this.backoffCriteriaSet;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final UUID getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final Set<String> m50154f() {
            return this.tags;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public abstract B mo50117g();

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final C5670j0 getWorkSpec() {
            return this.workSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final B m50156i(@NotNull EnumC13090a backoffPolicy, long backoffDelay, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.backoffCriteriaSet = true;
            C5670j0 c5670j0 = this.workSpec;
            c5670j0.backoffPolicy = backoffPolicy;
            c5670j0.m25583p(timeUnit.toMillis(backoffDelay));
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final B m50157j(@NotNull EnumC13090a backoffPolicy, @NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(duration, "duration");
            this.backoffCriteriaSet = true;
            C5670j0 c5670j0 = this.workSpec;
            c5670j0.backoffPolicy = backoffPolicy;
            c5670j0.m25583p(C6120i.m26665a(duration));
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final B m50158k(@NotNull C13096d constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.workSpec.constraints = constraints;
            return (B) mo50117g();
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NotNull
        /* JADX INFO: renamed from: l */
        public B m50159l(@NotNull EnumC13101f0 policy) {
            Intrinsics.checkNotNullParameter(policy, "policy");
            C5670j0 c5670j0 = this.workSpec;
            c5670j0.expedited = true;
            c5670j0.outOfQuotaPolicy = policy;
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: m */
        public final B m50160m(@NotNull UUID id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.id = id2;
            String string = id2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.workSpec = new C5670j0(string, this.workSpec);
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public B m50161n(long duration, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.workSpec.initialDelay = timeUnit.toMillis(duration);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.workSpec.initialDelay) {
                return (B) mo50117g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final B m50162o(@NotNull C0838b inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.workSpec.input = inputData;
            return (B) mo50117g();
        }

        @NotNull
        /* JADX INFO: renamed from: p */
        public final B m50163p(@NotNull String traceTag) {
            Intrinsics.checkNotNullParameter(traceTag, "traceTag");
            this.workSpec.m25588u(traceTag);
            return (B) mo50117g();
        }
    }

    /* JADX INFO: renamed from: y5.q0$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Ly5/q0$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "workerClassName", "b", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "MIN_BACKOFF_MILLIS", BuildConfig.FLAVOR, "MAX_TRACE_SPAN_LENGTH", "I", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final String m50165b(String workerClassName) {
            List listSplit$default = StringsKt.split$default(workerClassName, new String[]{"."}, false, 0, 6, null);
            String str = listSplit$default.size() == 1 ? (String) listSplit$default.get(0) : (String) CollectionsKt.m30044o0(listSplit$default);
            return str.length() <= 127 ? str : C7297c0.m30545z1(str, 127);
        }

        public Companion() {
        }
    }

    public AbstractC13123q0(@NotNull UUID id2, @NotNull C5670j0 workSpec, @NotNull Set<String> tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.id = id2;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public UUID getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m50147b() {
        String string = getId().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Set<String> m50148c() {
        return this.tags;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C5670j0 getWorkSpec() {
        return this.workSpec;
    }
}

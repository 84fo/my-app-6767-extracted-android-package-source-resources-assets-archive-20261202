package p583y5;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.C0837a;
import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p613z5.C13677f1;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.p0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001eB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\rH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Ly5/p0;", BuildConfig.FLAVOR, "<init>", "()V", "Ly5/q0;", "request", "Ly5/a0;", "d", "(Ly5/q0;)Ly5/a0;", BuildConfig.FLAVOR, "requests", "c", "(Ljava/util/List;)Ly5/a0;", BuildConfig.FLAVOR, "uniqueWorkName", "Ly5/j;", "existingWorkPolicy", "Ly5/z;", "g", "(Ljava/lang/String;Ly5/j;Ly5/z;)Ly5/a0;", "f", "(Ljava/lang/String;Ly5/j;Ljava/util/List;)Ly5/a0;", "Ly5/i;", "existingPeriodicWorkPolicy", "Ly5/g0;", "e", "(Ljava/lang/String;Ly5/i;Ly5/g0;)Ly5/a0;", "tag", "a", "(Ljava/lang/String;)Ly5/a0;", "b", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
@SuppressLint({"AddedAbstractMethod"})
public abstract class AbstractC13121p0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y5.p0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Ly5/p0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Ly5/p0;", "a", "(Landroid/content/Context;)Ly5/p0;", "Landroidx/work/a;", "configuration", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Landroidx/work/a;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public AbstractC13121p0 m50143a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C13677f1 c13677f1M52133p = C13677f1.m52133p(context);
            Intrinsics.checkNotNullExpressionValue(c13677f1M52133p, "getInstance(...)");
            return c13677f1M52133p;
        }

        /* JADX INFO: renamed from: b */
        public void m50144b(@NotNull Context context, @NotNull C0837a configuration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            C13677f1.m52130i(context, configuration);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: y5.p0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Ly5/p0$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public enum b {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f48133e = C6362b.m27375a(m50145a());
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static AbstractC13121p0 m50134h(@NotNull Context context) {
        return INSTANCE.m50143a(context);
    }

    /* JADX INFO: renamed from: i */
    public static void m50135i(@NotNull Context context, @NotNull C0837a c0837a) {
        INSTANCE.m50144b(context, c0837a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract InterfaceC13091a0 mo50136a(@NotNull String tag);

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract InterfaceC13091a0 mo50137b(@NotNull String uniqueWorkName);

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract InterfaceC13091a0 mo50138c(@NotNull List<? extends AbstractC13123q0> requests);

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC13091a0 m50139d(@NotNull AbstractC13123q0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return mo50138c(C7218o.m30201d(request));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract InterfaceC13091a0 mo50140e(@NotNull String uniqueWorkName, @NotNull EnumC13106i existingPeriodicWorkPolicy, @NotNull C13103g0 request);

    @NotNull
    /* JADX INFO: renamed from: f */
    public abstract InterfaceC13091a0 mo50141f(@NotNull String uniqueWorkName, @NotNull EnumC13108j existingWorkPolicy, @NotNull List<C13140z> requests);

    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC13091a0 m50142g(@NotNull String uniqueWorkName, @NotNull EnumC13108j existingWorkPolicy, @NotNull C13140z request) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        return mo50141f(uniqueWorkName, existingWorkPolicy, C7218o.m30201d(request));
    }
}

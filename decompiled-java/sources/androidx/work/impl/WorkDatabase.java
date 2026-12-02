package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p150g6.InterfaceC5645b;
import p150g6.InterfaceC5652d0;
import p150g6.InterfaceC5666i;
import p150g6.InterfaceC5673k0;
import p150g6.InterfaceC5687p;
import p150g6.InterfaceC5692q1;
import p150g6.InterfaceC5712y;
import p164h5.InterfaceC6100d;
import p189i5.C6422i;
import p582y4.AbstractC13084u;
import p582y4.C13077n;
import p583y5.InterfaceC13092b;
import p613z5.C13666c;
import p613z5.C13675f;
import p613z5.C13678g;
import p613z5.C13680g1;
import p613z5.C13681h;
import p613z5.C13684i;
import p613z5.C13687j;
import p613z5.C13690k;
import p613z5.C13693l;
import p613z5.C13696m;
import p613z5.C13699n;
import p613z5.C13702o;
import p613z5.C13717t;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m29992d2 = {"Landroidx/work/impl/WorkDatabase;", "Ly4/u;", "<init>", "()V", "Lg6/k0;", "c0", "()Lg6/k0;", "Lg6/b;", "X", "()Lg6/b;", "Lg6/q1;", "d0", "()Lg6/q1;", "Lg6/p;", "Z", "()Lg6/p;", "Lg6/y;", "a0", "()Lg6/y;", "Lg6/d0;", "b0", "()Lg6/d0;", "Lg6/i;", "Y", "()Lg6/i;", "o", "a", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class WorkDatabase extends AbstractC13084u {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Landroidx/work/impl/WorkDatabase$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Ly5/b;", "clock", BuildConfig.FLAVOR, "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ly5/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static final InterfaceC6100d m5071c(Context context, InterfaceC6100d.b configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            InterfaceC6100d.b.a aVarM26633a = InterfaceC6100d.b.INSTANCE.m26633a(context);
            aVarM26633a.m26631d(configuration.name).m26630c(configuration.callback).m26632e(true).m26628a(true);
            return new C6422i().mo8108a(aVarM26633a.m26629b());
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final WorkDatabase m5072b(@NotNull final Context context, @NotNull Executor queryExecutor, @NotNull InterfaceC13092b clock, boolean useTestDatabase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? C13077n.m49971b(context, WorkDatabase.class).m50028c() : C13077n.m49970a(context, WorkDatabase.class, "androidx.work.workdb").m50031f(new InterfaceC6100d.c() { // from class: z5.g0
                @Override // p164h5.InterfaceC6100d.c
                /* JADX INFO: renamed from: a */
                public final InterfaceC6100d mo8108a(InterfaceC6100d.b bVar) {
                    return WorkDatabase.Companion.m5071c(context, bVar);
                }
            })).m50032g(queryExecutor).m50026a(new C13666c(clock)).m50027b(C13687j.f50004c).m50027b(new C13717t(context, 2, 3)).m50027b(C13690k.f50010c).m50027b(C13693l.f50011c).m50027b(new C13717t(context, 5, 6)).m50027b(C13696m.f50020c).m50027b(C13699n.f50021c).m50027b(C13702o.f50023c).m50027b(new C13680g1(context)).m50027b(new C13717t(context, 10, 11)).m50027b(C13675f.f49967c).m50027b(C13678g.f49993c).m50027b(C13681h.f49996c).m50027b(C13684i.f49999c).m50027b(new C13717t(context, 21, 22)).m50030e(true).m50029d();
        }

        public Companion() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: X */
    public abstract InterfaceC5645b mo5063X();

    @NotNull
    /* JADX INFO: renamed from: Y */
    public abstract InterfaceC5666i mo5064Y();

    @NotNull
    /* JADX INFO: renamed from: Z */
    public abstract InterfaceC5687p mo5065Z();

    @NotNull
    /* JADX INFO: renamed from: a0 */
    public abstract InterfaceC5712y mo5066a0();

    @NotNull
    /* JADX INFO: renamed from: b0 */
    public abstract InterfaceC5652d0 mo5067b0();

    @NotNull
    /* JADX INFO: renamed from: c0 */
    public abstract InterfaceC5673k0 mo5068c0();

    @NotNull
    /* JADX INFO: renamed from: d0 */
    public abstract InterfaceC5692q1 mo5069d0();
}

package p150g6;

import androidx.work.C0838b;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p067d5.C3557a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13062f;
import p582y4.AbstractC13084u;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g6.h0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lg6/h0;", "Lg6/d0;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lg6/c0;", "progress", BuildConfig.FLAVOR, "c", "(Lg6/c0;)V", BuildConfig.FLAVOR, "workSpecId", "a", "(Ljava/lang/String;)V", "b", "()V", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfWorkProgress", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5664h0 implements InterfaceC5652d0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<C5649c0> __insertAdapterOfWorkProgress;

    /* JADX INFO: renamed from: g6.h0$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/h0$a", "Ly4/f;", "Lg6/c0;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lg6/c0;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<C5649c0> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, C5649c0 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getWorkSpecId());
            statement.mo227C(2, C0838b.INSTANCE.m5055e(entity.getProgress()));
        }
    }

    /* JADX INFO: renamed from: g6.h0$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg6/h0$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m25565a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C5664h0(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfWorkProgress = new a();
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m25561g(String str, String str2, InterfaceC5639b _connection) {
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

    /* JADX INFO: renamed from: h */
    public static final Unit m25562h(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo233n3();
            return Unit.f28062a;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m25563i(C5664h0 c5664h0, C5649c0 c5649c0, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5664h0.__insertAdapterOfWorkProgress.m49916d(_connection, c5649c0);
        return Unit.f28062a;
    }

    @Override // p150g6.InterfaceC5652d0
    /* JADX INFO: renamed from: a */
    public void mo25543a(@NotNull final String workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        final String str = "DELETE from WorkProgress where work_spec_id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5664h0.m25561g(str, workSpecId, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5652d0
    /* JADX INFO: renamed from: b */
    public void mo25544b() {
        final String str = "DELETE FROM WorkProgress";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.e0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5664h0.m25562h(str, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5652d0
    /* JADX INFO: renamed from: c */
    public void mo25545c(@NotNull final C5649c0 progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.g0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5664h0.m25563i(this.f22429a, progress, (InterfaceC5639b) obj);
            }
        });
    }
}

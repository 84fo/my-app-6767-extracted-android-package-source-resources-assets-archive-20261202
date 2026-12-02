package p150g6;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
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

/* JADX INFO: renamed from: g6.u1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lg6/u1;", "Lg6/q1;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lg6/p1;", "workTag", BuildConfig.FLAVOR, "c", "(Lg6/p1;)V", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Ljava/util/List;", "b", "(Ljava/lang/String;)V", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfWorkTag", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5704u1 implements InterfaceC5692q1 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<C5689p1> __insertAdapterOfWorkTag;

    /* JADX INFO: renamed from: g6.u1$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/u1$a", "Ly4/f;", "Lg6/p1;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lg6/p1;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<C5689p1> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, C5689p1 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getTag());
            statement.mo232m0(2, entity.getWorkSpecId());
        }
    }

    /* JADX INFO: renamed from: g6.u1$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg6/u1$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m25721a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C5704u1(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfWorkTag = new a();
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m25717h(String str, String str2, InterfaceC5639b _connection) {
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

    /* JADX INFO: renamed from: i */
    public static final List m25718i(String str, String str2, InterfaceC5639b _connection) {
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

    /* JADX INFO: renamed from: j */
    public static final Unit m25719j(C5704u1 c5704u1, C5689p1 c5689p1, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5704u1.__insertAdapterOfWorkTag.m49916d(_connection, c5689p1);
        return Unit.f28062a;
    }

    @Override // p150g6.InterfaceC5692q1
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<String> mo25700a(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.r1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5704u1.m25718i(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5692q1
    /* JADX INFO: renamed from: b */
    public void mo25701b(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "DELETE FROM worktag WHERE work_spec_id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.t1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5704u1.m25717h(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5692q1
    /* JADX INFO: renamed from: c */
    public void mo25702c(@NotNull final C5689p1 workTag) {
        Intrinsics.checkNotNullParameter(workTag, "workTag");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.s1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5704u1.m25719j(this.f22537a, workTag, (InterfaceC5639b) obj);
            }
        });
    }
}

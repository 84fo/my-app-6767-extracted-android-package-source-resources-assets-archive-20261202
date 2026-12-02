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

/* JADX INFO: renamed from: g6.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lg6/g;", "Lg6/b;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lg6/a;", "dependency", BuildConfig.FLAVOR, "c", "(Lg6/a;)V", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)Z", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Ljava/util/List;", "d", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfDependency", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5660g implements InterfaceC5645b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<C5642a> __insertAdapterOfDependency;

    /* JADX INFO: renamed from: g6.g$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/g$a", "Ly4/f;", "Lg6/a;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lg6/a;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<C5642a> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, C5642a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getWorkSpecId());
            statement.mo232m0(2, entity.getPrerequisiteId());
        }
    }

    /* JADX INFO: renamed from: g6.g$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg6/g$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m25555a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C5660g(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfDependency = new a();
    }

    /* JADX INFO: renamed from: i */
    public static final List m25550i(String str, String str2, InterfaceC5639b _connection) {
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
    public static final boolean m25551j(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            boolean z10 = false;
            if (interfaceC5641dMo225w3.mo233n3()) {
                z10 = ((int) interfaceC5641dMo225w3.getLong(0)) != 0;
            }
            return z10;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m25552k(String str, String str2, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            boolean z10 = false;
            if (interfaceC5641dMo225w3.mo233n3()) {
                z10 = ((int) interfaceC5641dMo225w3.getLong(0)) != 0;
            }
            return z10;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m25553l(C5660g c5660g, C5642a c5642a, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5660g.__insertAdapterOfDependency.m49916d(_connection, c5642a);
        return Unit.f28062a;
    }

    @Override // p150g6.InterfaceC5645b
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<String> mo25529a(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5660g.m25550i(str, id2, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5645b
    /* JADX INFO: renamed from: b */
    public boolean mo25530b(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)";
        return ((Boolean) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5660g.m25551j(str, id2, (InterfaceC5639b) obj));
            }
        })).booleanValue();
    }

    @Override // p150g6.InterfaceC5645b
    /* JADX INFO: renamed from: c */
    public void mo25531c(@NotNull final C5642a dependency) {
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5660g.m25553l(this.f22406a, dependency, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5645b
    /* JADX INFO: renamed from: d */
    public boolean mo25532d(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?";
        return ((Boolean) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5660g.m25552k(str, id2, (InterfaceC5639b) obj));
            }
        })).booleanValue();
    }
}

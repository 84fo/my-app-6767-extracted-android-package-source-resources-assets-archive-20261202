package p150g6;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3557a;
import p067d5.C3566j;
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

/* JADX INFO: renamed from: g6.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lg6/u;", "Lg6/p;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", "Lg6/o;", "systemIdInfo", BuildConfig.FLAVOR, "b", "(Lg6/o;)V", BuildConfig.FLAVOR, "workSpecId", BuildConfig.FLAVOR, "generation", "c", "(Ljava/lang/String;I)Lg6/o;", BuildConfig.FLAVOR, "d", "()Ljava/util/List;", "e", "(Ljava/lang/String;)V", "a", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfSystemIdInfo", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5702u implements InterfaceC5687p {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<SystemIdInfo> __insertAdapterOfSystemIdInfo;

    /* JADX INFO: renamed from: g6.u$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"g6/u$a", "Ly4/f;", "Lg6/o;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lg6/o;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<SystemIdInfo> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, SystemIdInfo entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.workSpecId);
            statement.mo226B(2, entity.getGeneration());
            statement.mo226B(3, entity.systemId);
        }
    }

    /* JADX INFO: renamed from: g6.u$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg6/u$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m25713a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C5702u(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfSystemIdInfo = new a();
    }

    /* JADX INFO: renamed from: j */
    public static final SystemIdInfo m25708j(String str, String str2, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo232m0(1, str2);
            interfaceC5641dMo225w3.mo226B(2, i10);
            return interfaceC5641dMo225w3.mo233n3() ? new SystemIdInfo(interfaceC5641dMo225w3.mo230I2(C3566j.m19024c(interfaceC5641dMo225w3, "work_spec_id")), (int) interfaceC5641dMo225w3.getLong(C3566j.m19024c(interfaceC5641dMo225w3, "generation")), (int) interfaceC5641dMo225w3.getLong(C3566j.m19024c(interfaceC5641dMo225w3, "system_id"))) : null;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final List m25709k(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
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

    /* JADX INFO: renamed from: l */
    public static final Unit m25710l(C5702u c5702u, SystemIdInfo systemIdInfo, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c5702u.__insertAdapterOfSystemIdInfo.m49916d(_connection, systemIdInfo);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m25711m(String str, String str2, InterfaceC5639b _connection) {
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

    @Override // p150g6.InterfaceC5687p
    /* JADX INFO: renamed from: b */
    public void mo25694b(@NotNull final SystemIdInfo systemIdInfo) {
        Intrinsics.checkNotNullParameter(systemIdInfo, "systemIdInfo");
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5702u.m25710l(this.f22523a, systemIdInfo, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5687p
    @Nullable
    /* JADX INFO: renamed from: c */
    public SystemIdInfo mo25695c(@NotNull final String workSpecId, final int generation) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        final String str = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?";
        return (SystemIdInfo) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.s
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5702u.m25708j(str, workSpecId, generation, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5687p
    @NotNull
    /* JADX INFO: renamed from: d */
    public List<String> mo25696d() {
        final String str = "SELECT DISTINCT work_spec_id FROM SystemIdInfo";
        return (List) C3557a.m18990c(this.__db, true, false, new Function1() { // from class: g6.r
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5702u.m25709k(str, (InterfaceC5639b) obj);
            }
        });
    }

    @Override // p150g6.InterfaceC5687p
    /* JADX INFO: renamed from: e */
    public void mo25697e(@NotNull final String workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        final String str = "DELETE FROM SystemIdInfo where work_spec_id=?";
        C3557a.m18990c(this.__db, false, true, new Function1() { // from class: g6.t
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5702u.m25711m(str, workSpecId, (InterfaceC5639b) obj);
            }
        });
    }
}

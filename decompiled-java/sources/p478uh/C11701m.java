package p478uh;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3557a;
import p067d5.C3565i;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p504vh.NotificationId;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13062f;
import p582y4.AbstractC13084u;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uh.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u001a"}, m29992d2 = {"Luh/m;", "Luh/i;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", BuildConfig.FLAVOR, "Lvh/b;", "notificationIds", BuildConfig.FLAVOR, "b", "([Lvh/b;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "maxRowsCount", "a", "(ILeu/b;)Ljava/lang/Object;", "Ly4/u;", "Ly4/f;", "Ly4/f;", "__insertAdapterOfNotificationId", "d", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11701m implements InterfaceC11697i {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<NotificationId> __insertAdapterOfNotificationId;

    /* JADX INFO: renamed from: uh.m$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"uh/m$a", "Ly4/f;", "Lvh/b;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lvh/b;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<NotificationId> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR REPLACE INTO `notification_id` (`notification_id`,`last_received_timestamp_ms`) VALUES (?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, NotificationId entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo232m0(1, entity.getNotificationId());
            statement.mo226B(2, entity.getLastReceivedTimestampMs());
        }
    }

    /* JADX INFO: renamed from: uh.m$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Luh/m$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m45345a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C11701m(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfNotificationId = new a();
    }

    /* JADX INFO: renamed from: i */
    public static final int m45341i(String str, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            interfaceC5641dMo225w3.mo233n3();
            return C3565i.m19021b(_connection);
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m45342j(String str, String str2, InterfaceC5639b _connection) {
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
    public static final Unit m45343k(C11701m c11701m, NotificationId[] notificationIdArr, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c11701m.__insertAdapterOfNotificationId.m49917e(_connection, notificationIdArr);
        return Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11697i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45333a(final int i10, @NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        final String str = "\n        DELETE FROM notification_id\n        WHERE notification_id IN (\n            SELECT notification_id\n            FROM notification_id\n            ORDER BY last_received_timestamp_ms DESC\n            LIMIT -1 OFFSET ?\n        )\n    ";
        return C3557a.m18992e(this.__db, false, true, new Function1() { // from class: uh.k
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C11701m.m45341i(str, i10, (InterfaceC5639b) obj));
            }
        }, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11697i
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo45334b(@NotNull final NotificationId[] notificationIdArr, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: uh.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11701m.m45343k(this.f42874a, notificationIdArr, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11697i
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo45335c(@NotNull final String str, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        final String str2 = "SELECT COUNT(*) > 0 FROM notification_id WHERE notification_id = ?";
        return C3557a.m18992e(this.__db, true, false, new Function1() { // from class: uh.j
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C11701m.m45342j(str2, str, (InterfaceC5639b) obj));
            }
        }, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11697i
    @Nullable
    /* JADX INFO: renamed from: e */
    public /* bridge */ Object mo45336e(@NotNull NotificationId[] notificationIdArr, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return super.mo45336e(notificationIdArr, interfaceC4681b);
    }
}

package p478uh;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3557a;
import p067d5.C3566j;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p504vh.AnalyticEvent;
import p575xu.InterfaceC12969c;
import p582y4.AbstractC13060e;
import p582y4.AbstractC13062f;
import p582y4.AbstractC13084u;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uh.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0015\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006#"}, m29992d2 = {"Luh/g;", "Luh/a;", "Ly4/u;", "__db", "<init>", "(Ly4/u;)V", BuildConfig.FLAVOR, "Lvh/a;", "events", BuildConfig.FLAVOR, "h", "([Lvh/a;Leu/b;)Ljava/lang/Object;", "event", "i", "(Lvh/a;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "e", "(Ljava/util/List;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "l", "(Leu/b;)Ljava/lang/Object;", "batchSize", "f", "(ILeu/b;)Ljava/lang/Object;", "b", "Ly4/u;", "Ly4/f;", "c", "Ly4/f;", "__insertAdapterOfAnalyticEvent", "Ly4/e;", "d", "Ly4/e;", "__deleteAdapterOfAnalyticEvent", "__updateAdapterOfAnalyticEvent", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11695g implements InterfaceC11689a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u __db;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13062f<AnalyticEvent> __insertAdapterOfAnalyticEvent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13060e<AnalyticEvent> __deleteAdapterOfAnalyticEvent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13060e<AnalyticEvent> __updateAdapterOfAnalyticEvent;

    /* JADX INFO: renamed from: uh.g$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"uh/g$a", "Ly4/f;", "Lvh/a;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "g", "(Lg5/d;Lvh/a;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC13062f<AnalyticEvent> {
        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: b */
        public String mo16478b() {
            return "INSERT OR ABORT INTO `analytic_event` (`id`,`serialized_event`,`event_name`,`event_context`,`serialized_params`,`retry_attempt_count`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // p582y4.AbstractC13062f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo16477a(InterfaceC5641d statement, AnalyticEvent entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo226B(1, entity.getId());
            statement.mo232m0(2, entity.getSerializedEvent());
            String eventName = entity.getEventName();
            if (eventName == null) {
                statement.mo228F(3);
            } else {
                statement.mo232m0(3, eventName);
            }
            String eventContext = entity.getEventContext();
            if (eventContext == null) {
                statement.mo228F(4);
            } else {
                statement.mo232m0(4, eventContext);
            }
            String serializedParams = entity.getSerializedParams();
            if (serializedParams == null) {
                statement.mo228F(5);
            } else {
                statement.mo232m0(5, serializedParams);
            }
            Integer retryAttemptCount = entity.getRetryAttemptCount();
            if (retryAttemptCount == null) {
                statement.mo228F(6);
            } else {
                statement.mo226B(6, retryAttemptCount.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: uh.g$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"uh/g$b", "Ly4/e;", "Lvh/a;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "e", "(Lg5/d;Lvh/a;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC13060e<AnalyticEvent> {
        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: b */
        public String mo25688b() {
            return "DELETE FROM `analytic_event` WHERE `id` = ?";
        }

        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo25687a(InterfaceC5641d statement, AnalyticEvent entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo226B(1, entity.getId());
        }
    }

    /* JADX INFO: renamed from: uh.g$c */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"uh/g$c", "Ly4/e;", "Lvh/a;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "e", "(Lg5/d;Lvh/a;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends AbstractC13060e<AnalyticEvent> {
        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: b */
        public String mo25688b() {
            return "UPDATE OR ABORT `analytic_event` SET `id` = ?,`serialized_event` = ?,`event_name` = ?,`event_context` = ?,`serialized_params` = ?,`retry_attempt_count` = ? WHERE `id` = ?";
        }

        @Override // p582y4.AbstractC13060e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo25687a(InterfaceC5641d statement, AnalyticEvent entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo226B(1, entity.getId());
            statement.mo232m0(2, entity.getSerializedEvent());
            String eventName = entity.getEventName();
            if (eventName == null) {
                statement.mo228F(3);
            } else {
                statement.mo232m0(3, eventName);
            }
            String eventContext = entity.getEventContext();
            if (eventContext == null) {
                statement.mo228F(4);
            } else {
                statement.mo232m0(4, eventContext);
            }
            String serializedParams = entity.getSerializedParams();
            if (serializedParams == null) {
                statement.mo228F(5);
            } else {
                statement.mo232m0(5, serializedParams);
            }
            Integer retryAttemptCount = entity.getRetryAttemptCount();
            if (retryAttemptCount == null) {
                statement.mo228F(6);
            } else {
                statement.mo226B(6, retryAttemptCount.intValue());
            }
            statement.mo226B(7, entity.getId());
        }
    }

    /* JADX INFO: renamed from: uh.g$d, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Luh/g$d;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lxu/c;", "a", "()Ljava/util/List;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC12969c<?>> m45328a() {
            return C7220p.m30215k();
        }

        public Companion() {
        }
    }

    public C11695g(@NotNull AbstractC13084u __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfAnalyticEvent = new a();
        this.__deleteAdapterOfAnalyticEvent = new b();
        this.__updateAdapterOfAnalyticEvent = new c();
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m45320s(C11695g c11695g, AnalyticEvent analyticEvent, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c11695g.__deleteAdapterOfAnalyticEvent.m49910c(_connection, analyticEvent);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final List m45321t(String str, int i10, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            interfaceC5641dMo225w3.mo226B(1, i10);
            int iM19024c = C3566j.m19024c(interfaceC5641dMo225w3, "id");
            int iM19024c2 = C3566j.m19024c(interfaceC5641dMo225w3, "serialized_event");
            int iM19024c3 = C3566j.m19024c(interfaceC5641dMo225w3, "event_name");
            int iM19024c4 = C3566j.m19024c(interfaceC5641dMo225w3, "event_context");
            int iM19024c5 = C3566j.m19024c(interfaceC5641dMo225w3, "serialized_params");
            int iM19024c6 = C3566j.m19024c(interfaceC5641dMo225w3, "retry_attempt_count");
            ArrayList arrayList = new ArrayList();
            while (interfaceC5641dMo225w3.mo233n3()) {
                arrayList.add(new AnalyticEvent((int) interfaceC5641dMo225w3.getLong(iM19024c), interfaceC5641dMo225w3.mo230I2(iM19024c2), interfaceC5641dMo225w3.isNull(iM19024c3) ? null : interfaceC5641dMo225w3.mo230I2(iM19024c3), interfaceC5641dMo225w3.isNull(iM19024c4) ? null : interfaceC5641dMo225w3.mo230I2(iM19024c4), interfaceC5641dMo225w3.isNull(iM19024c5) ? null : interfaceC5641dMo225w3.mo230I2(iM19024c5), interfaceC5641dMo225w3.isNull(iM19024c6) ? null : Integer.valueOf((int) interfaceC5641dMo225w3.getLong(iM19024c6))));
            }
            return arrayList;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: u */
    public static final int m45322u(String str, InterfaceC5639b _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        InterfaceC5641d interfaceC5641dMo225w3 = _connection.mo225w3(str);
        try {
            return interfaceC5641dMo225w3.mo233n3() ? (int) interfaceC5641dMo225w3.getLong(0) : 0;
        } finally {
            interfaceC5641dMo225w3.close();
        }
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m45323v(C11695g c11695g, AnalyticEvent[] analyticEventArr, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c11695g.__insertAdapterOfAnalyticEvent.m49917e(_connection, analyticEventArr);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m45324w(C11695g c11695g, List list, InterfaceC5639b _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        c11695g.__updateAdapterOfAnalyticEvent.m49911d(_connection, list);
        return Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: b */
    public /* bridge */ Object mo45302b(int i10, @NotNull InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b) {
        return super.mo45302b(i10, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: c */
    public /* bridge */ Object mo45303c(@NotNull List<AnalyticEvent> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return super.mo45303c(list, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: d */
    public /* bridge */ Object mo45304d(@NotNull AnalyticEvent[] analyticEventArr, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return super.mo45304d(analyticEventArr, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: e */
    public Object mo45305e(@NotNull final List<AnalyticEvent> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: uh.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11695g.m45324w(this.f42842a, list, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: f */
    public Object mo45306f(final int i10, @NotNull InterfaceC4681b<? super List<AnalyticEvent>> interfaceC4681b) {
        final String str = "SELECT * FROM analytic_event LIMIT ?";
        return C3557a.m18992e(this.__db, true, false, new Function1() { // from class: uh.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11695g.m45321t(str, i10, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: h */
    public Object mo45307h(@NotNull final AnalyticEvent[] analyticEventArr, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: uh.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11695g.m45323v(this.f42846a, analyticEventArr, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo45308i(@NotNull final AnalyticEvent analyticEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM18992e = C3557a.m18992e(this.__db, false, true, new Function1() { // from class: uh.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11695g.m45320s(this.f42844a, analyticEvent, (InterfaceC5639b) obj);
            }
        }, interfaceC4681b);
        return objM18992e == C5447c.m24843e() ? objM18992e : Unit.f28062a;
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: j */
    public /* bridge */ Object mo45309j(@NotNull AnalyticEvent analyticEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return super.mo45309j(analyticEvent, interfaceC4681b);
    }

    @Override // p478uh.InterfaceC11689a
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo45310l(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        final String str = "SELECT COUNT(*) FROM analytic_event";
        return C3557a.m18992e(this.__db, true, false, new Function1() { // from class: uh.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C11695g.m45322u(str, (InterfaceC5639b) obj));
            }
        }, interfaceC4681b);
    }
}

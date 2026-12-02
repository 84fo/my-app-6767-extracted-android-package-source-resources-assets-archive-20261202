package p582y4;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006a5.C0085i;
import p006a5.C0090n;
import p006a5.InterfaceC0079c;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5640c;
import p164h5.InterfaceC6099c;
import p164h5.InterfaceC6100d;
import p210j5.C6731a;
import p210j5.C6732b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.p */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0002DEBW\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\rBc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0007\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\u0010JB\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0013\u001a\u00020\u00122\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\u001eJ'\u0010$\u001a\u00020\u0002*\u00020\u00022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u0007H\u0002¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010@\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, m29992d2 = {"Ly4/p;", "Ly4/a;", "Ly4/c;", "config", "Ly4/a0;", "openDelegate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Ly4/c;Ly4/a0;Lkotlin/jvm/functions/Function2;)V", "Lh5/d;", "supportOpenHelperFactory", "(Ly4/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "R", BuildConfig.FLAVOR, "isReadOnly", "Ly4/g0;", "block", "K", "(ZLkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "F", "()V", "J", "()Z", "H", "Lh5/c;", "onOpen", "I", "(Ly4/c;Lkotlin/jvm/functions/Function1;)Ly4/c;", "d", "Ly4/c;", "o", "()Ly4/c;", "configuration", "e", "Ly4/a0;", "r", "()Ly4/a0;", BuildConfig.FLAVOR, "Ly4/u$b;", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "callbacks", "La5/c;", "g", "La5/c;", "getConnectionPool$room_runtime", "()La5/c;", "connectionPool", "h", "Lh5/d;", "G", "()Lh5/d;", "supportOpenHelper", "i", "Lh5/c;", "supportDatabase", "b", "a", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13079p extends AbstractC13052a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C13056c configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13053a0 openDelegate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC13084u.b> callbacks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0079c connectionPool;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC6100d supportOpenHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC6099c supportDatabase;

    /* JADX INFO: renamed from: y4.p$a */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, m29992d2 = {"Ly4/p$a;", "Ly4/a0;", "<init>", "()V", "Lg5/b;", "connection", BuildConfig.FLAVOR, "f", "(Lg5/b;)V", "i", "Ly4/a0$a;", "j", "(Lg5/b;)Ly4/a0$a;", "h", "g", "a", "b", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends AbstractC13053a0 {
        public a() {
            super(-1, BuildConfig.FLAVOR, BuildConfig.FLAVOR);
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: a */
        public void mo5096a(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: b */
        public void mo5097b(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: f */
        public void mo5098f(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: g */
        public void mo5099g(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: h */
        public void mo5100h(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        /* JADX INFO: renamed from: i */
        public void mo5101i(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // p582y4.AbstractC13053a0
        @NotNull
        /* JADX INFO: renamed from: j */
        public AbstractC13053a0.a mo5102j(@NotNull InterfaceC5639b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: renamed from: y4.p$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m29992d2 = {"Ly4/p$b;", "Lh5/d$a;", BuildConfig.FLAVOR, "version", "<init>", "(Ly4/p;I)V", "Lh5/c;", "db", BuildConfig.FLAVOR, "d", "(Lh5/c;)V", "oldVersion", "newVersion", "g", "(Lh5/c;II)V", "e", "f", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class b extends InterfaceC6100d.a {
        public b(int i10) {
            super(i10);
        }

        @Override // p164h5.InterfaceC6100d.a
        /* JADX INFO: renamed from: d */
        public void mo26624d(@NotNull InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C13079p.this.m49892x(new C6731a(db2));
        }

        @Override // p164h5.InterfaceC6100d.a
        /* JADX INFO: renamed from: e */
        public void mo26625e(@NotNull InterfaceC6099c db2, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db2, "db");
            mo26627g(db2, oldVersion, newVersion);
        }

        @Override // p164h5.InterfaceC6100d.a
        /* JADX INFO: renamed from: f */
        public void mo26626f(@NotNull InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C13079p.this.m49894z(new C6731a(db2));
            C13079p.this.supportDatabase = db2;
        }

        @Override // p164h5.InterfaceC6100d.a
        /* JADX INFO: renamed from: g */
        public void mo26627g(@NotNull InterfaceC6099c db2, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db2, "db");
            C13079p.this.m49893y(new C6731a(db2), oldVersion, newVersion);
        }
    }

    /* JADX INFO: renamed from: y4.p$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"y4/p$c", "Ly4/u$b;", "Lh5/c;", "db", BuildConfig.FLAVOR, "f", "(Lh5/c;)V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c extends AbstractC13084u.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1<InterfaceC6099c, Unit> f47967a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC6099c, Unit> function1) {
            this.f47967a = function1;
        }

        @Override // p582y4.AbstractC13084u.b
        /* JADX INFO: renamed from: f */
        public void mo49981f(InterfaceC6099c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.f47967a.invoke(db2);
        }
    }

    public C13079p(@NotNull C13056c config, @NotNull AbstractC13053a0 openDelegate, @NotNull Function2<? super Function1<? super InterfaceC4681b<Object>, ? extends Object>, ? super InterfaceC4681b<Object>, ? extends Object> transactionWrapper) {
        InterfaceC0079c interfaceC0079cM216b;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(openDelegate, "openDelegate");
        Intrinsics.checkNotNullParameter(transactionWrapper, "transactionWrapper");
        this.configuration = config;
        this.openDelegate = openDelegate;
        List<AbstractC13084u.b> list = config.callbacks;
        this.callbacks = list == null ? C7220p.m30215k() : list;
        InterfaceC5640c interfaceC5640c = config.sqliteDriver;
        if (interfaceC5640c != null) {
            this.supportOpenHelper = null;
            if (interfaceC5640c.mo25526b()) {
                AbstractC13052a.b bVar = new AbstractC13052a.b(this, config.sqliteDriver);
                String str = config.name;
                interfaceC0079cM216b = new C0090n(bVar, str != null ? str : ":memory:", transactionWrapper);
            } else {
                interfaceC0079cM216b = config.name == null ? C0085i.m216b(new AbstractC13052a.b(this, config.sqliteDriver), ":memory:", config.getPreparedStatementCacheSize()) : C0085i.m215a(new AbstractC13052a.b(this, config.sqliteDriver), config.name, m49884p(config.journalMode), m49885q(config.journalMode), config.getPreparedStatementCacheSize());
            }
            this.connectionPool = interfaceC0079cM216b;
        } else {
            if (config.sqliteOpenHelperFactory == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            InterfaceC6100d interfaceC6100dMo8108a = config.sqliteOpenHelperFactory.mo8108a(InterfaceC6100d.b.INSTANCE.m26633a(config.context).m26631d(config.name).m26630c(new b(openDelegate.getVersion())).m26629b());
            this.supportOpenHelper = interfaceC6100dMo8108a;
            C6732b c6732b = new C6732b(interfaceC6100dMo8108a);
            String str2 = config.name;
            this.connectionPool = new C0090n(c6732b, str2 != null ? str2 : ":memory:", transactionWrapper);
        }
        m49977H();
    }

    /* JADX INFO: renamed from: D */
    public static final Unit m49973D(C13079p c13079p, InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        c13079p.supportDatabase = db2;
        return Unit.f28062a;
    }

    @Override // p582y4.AbstractC13052a
    @NotNull
    /* JADX INFO: renamed from: A */
    public String mo49872A(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (Intrinsics.m30301c(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = getConfiguration().context.getDatabasePath(fileName).getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    /* JADX INFO: renamed from: F */
    public final void m49975F() {
        this.connectionPool.close();
        InterfaceC6100d interfaceC6100d = this.supportOpenHelper;
        if (interfaceC6100d != null) {
            interfaceC6100d.close();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final InterfaceC6100d getSupportOpenHelper() {
        return this.supportOpenHelper;
    }

    /* JADX INFO: renamed from: H */
    public final void m49977H() {
        boolean z10 = getConfiguration().journalMode == AbstractC13084u.d.WRITE_AHEAD_LOGGING;
        InterfaceC6100d interfaceC6100d = this.supportOpenHelper;
        if (interfaceC6100d != null) {
            interfaceC6100d.setWriteAheadLoggingEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: I */
    public final C13056c m49978I(C13056c c13056c, Function1<? super InterfaceC6099c, Unit> function1) {
        List<AbstractC13084u.b> listM30215k = c13056c.callbacks;
        if (listM30215k == null) {
            listM30215k = C7220p.m30215k();
        }
        return C13056c.m49902b(c13056c, null, null, null, null, CollectionsKt.m30053x0(listM30215k, new c(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m49979J() {
        InterfaceC6099c interfaceC6099c = this.supportDatabase;
        if (interfaceC6099c != null) {
            return interfaceC6099c.isOpen();
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: K */
    public <R> Object m49980K(boolean z10, @NotNull Function2<? super InterfaceC13065g0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        return this.connectionPool.mo203r1(z10, function2, interfaceC4681b);
    }

    @Override // p582y4.AbstractC13052a
    @NotNull
    /* JADX INFO: renamed from: n */
    public List<AbstractC13084u.b> mo49882n() {
        return this.callbacks;
    }

    @Override // p582y4.AbstractC13052a
    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public C13056c getConfiguration() {
        return this.configuration;
    }

    @Override // p582y4.AbstractC13052a
    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public AbstractC13053a0 getOpenDelegate() {
        return this.openDelegate;
    }

    public C13079p(@NotNull C13056c config, @NotNull Function1<? super C13056c, ? extends InterfaceC6100d> supportOpenHelperFactory, @NotNull Function2<? super Function1<? super InterfaceC4681b<Object>, ? extends Object>, ? super InterfaceC4681b<Object>, ? extends Object> transactionWrapper) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportOpenHelperFactory");
        Intrinsics.checkNotNullParameter(transactionWrapper, "transactionWrapper");
        this.configuration = config;
        this.openDelegate = new a();
        List<AbstractC13084u.b> list = config.callbacks;
        this.callbacks = list == null ? C7220p.m30215k() : list;
        InterfaceC6100d interfaceC6100dInvoke = supportOpenHelperFactory.invoke(m49978I(config, new Function1() { // from class: y4.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13079p.m49973D(this.f47959a, (InterfaceC6099c) obj);
            }
        }));
        this.supportOpenHelper = interfaceC6100dInvoke;
        C6732b c6732b = new C6732b(interfaceC6100dInvoke);
        String str = config.name;
        this.connectionPool = new C0090n(c6732b, str == null ? ":memory:" : str, transactionWrapper);
        m49977H();
    }
}

package p582y4;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import p025b5.AbstractC1115b;
import p067d5.C3564h;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5640c;
import p149g5.InterfaceC5641d;
import p612z4.C13657b;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: y4.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 92\u00020\u0001:\u0002*'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001c\u0010\bJ'\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\"\u0010\bJ\u0013\u0010$\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b&\u0010%R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8$X¤\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, m29992d2 = {"Ly4/a;", BuildConfig.FLAVOR, "<init>", "()V", "Lg5/b;", "connection", BuildConfig.FLAVOR, "i", "(Lg5/b;)V", "g", "j", "k", "h", BuildConfig.FLAVOR, "s", "(Lg5/b;)Z", "B", "l", "m", "f", "t", "u", "v", "w", BuildConfig.FLAVOR, "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "x", BuildConfig.FLAVOR, "oldVersion", "newVersion", "y", "(Lg5/b;II)V", "z", "Ly4/u$d;", "p", "(Ly4/u$d;)I", "q", "a", "Z", "isConfigured", "b", "isInitializing", "Ly4/c;", "o", "()Ly4/c;", "configuration", "Ly4/a0;", "r", "()Ly4/a0;", "openDelegate", BuildConfig.FLAVOR, "Ly4/u$b;", "n", "()Ljava/util/List;", "callbacks", "c", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13052a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isConfigured;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isInitializing;

    /* JADX INFO: renamed from: y4.a$b */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0084\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Ly4/a$b;", "Lg5/c;", "actual", "<init>", "(Ly4/a;Lg5/c;)V", BuildConfig.FLAVOR, "fileName", "Lg5/b;", "a", "(Ljava/lang/String;)Lg5/b;", "filename", "d", "Lg5/c;", BuildConfig.FLAVOR, "b", "()Z", "hasConnectionPool", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class b implements InterfaceC5640c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5640c actual;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC13052a f47807b;

        /* JADX INFO: renamed from: y4.a$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class a implements Function1 {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f47808a;

            public a(String str) {
                this.f47808a = str;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                throw new IllegalStateException("Unable to open database '" + this.f47808a + "'. Was a proper path / name used in Room's database builder?", error);
            }
        }

        public b(@NotNull AbstractC13052a abstractC13052a, InterfaceC5640c actual) {
            Intrinsics.checkNotNullParameter(actual, "actual");
            this.f47807b = abstractC13052a;
            this.actual = actual;
        }

        /* JADX INFO: renamed from: e */
        public static final InterfaceC5639b m49896e(AbstractC13052a abstractC13052a, b bVar, String str) throws Exception {
            if (abstractC13052a.isInitializing) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            InterfaceC5639b interfaceC5639bMo25525a = bVar.actual.mo25525a(str);
            if (abstractC13052a.isConfigured) {
                abstractC13052a.m49875g(interfaceC5639bMo25525a);
                return interfaceC5639bMo25525a;
            }
            try {
                abstractC13052a.isInitializing = true;
                abstractC13052a.m49877i(interfaceC5639bMo25525a);
                return interfaceC5639bMo25525a;
            } finally {
                abstractC13052a.isInitializing = false;
            }
        }

        @Override // p149g5.InterfaceC5640c
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC5639b mo25525a(@NotNull String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return m49897d(this.f47807b.mo49872A(fileName));
        }

        @Override // p149g5.InterfaceC5640c
        /* JADX INFO: renamed from: b */
        public boolean mo25526b() {
            return this.actual.mo25526b();
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC5639b m49897d(final String filename) {
            C13657b c13657b = new C13657b(filename, (this.f47807b.isConfigured || this.f47807b.isInitializing || Intrinsics.m30301c(filename, ":memory:")) ? false : true);
            final AbstractC13052a abstractC13052a = this.f47807b;
            return (InterfaceC5639b) c13657b.m52091b(new Function0() { // from class: y4.b
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractC13052a.b.m49896e(abstractC13052a, this, filename);
                }
            }, new a(filename));
        }
    }

    /* JADX INFO: renamed from: y4.a$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47809a;

        static {
            int[] iArr = new int[AbstractC13084u.d.values().length];
            try {
                iArr[AbstractC13084u.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC13084u.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47809a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: A */
    public abstract String mo49872A(@NotNull String fileName);

    /* JADX INFO: renamed from: B */
    public final void m49873B(InterfaceC5639b connection) {
        m49880l(connection);
        C5638a.m25523a(connection, C13089z.m50063a(getOpenDelegate().getIdentityHash()));
    }

    /* JADX INFO: renamed from: f */
    public final void m49874f(InterfaceC5639b connection) throws Exception {
        Object objM52691b;
        if (m49888t(connection)) {
            InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strMo230I2 = interfaceC5641dMo225w3.mo233n3() ? interfaceC5641dMo225w3.mo230I2(0) : null;
                C9042a.m36932a(interfaceC5641dMo225w3, null);
                if (Intrinsics.m30301c(getOpenDelegate().getIdentityHash(), strMo230I2) || Intrinsics.m30301c(getOpenDelegate().getLegacyIdentityHash(), strMo230I2)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + getOpenDelegate().getIdentityHash() + ", found: " + strMo230I2).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(interfaceC5641dMo225w3, th2);
                    throw th3;
                }
            }
        }
        C5638a.m25523a(connection, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            AbstractC13053a0.a aVarMo5102j = getOpenDelegate().mo5102j(connection);
            if (!aVarMo5102j.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo5102j.expectedFoundMsg).toString());
            }
            getOpenDelegate().mo5100h(connection);
            m49873B(connection);
            objM52691b = C13946n.m52691b(Unit.f28062a);
            if (C13946n.m52697h(objM52691b)) {
                C5638a.m25523a(connection, "END TRANSACTION");
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e == null) {
                C13946n.m52690a(objM52691b);
            } else {
                C5638a.m25523a(connection, "ROLLBACK TRANSACTION");
                throw thM52694e;
            }
        } catch (Throwable th4) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th4));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m49875g(InterfaceC5639b connection) throws Exception {
        m49876h(connection);
        m49879k(connection);
        getOpenDelegate().mo5099g(connection);
    }

    /* JADX INFO: renamed from: h */
    public final void m49876h(InterfaceC5639b connection) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("PRAGMA busy_timeout");
        try {
            interfaceC5641dMo225w3.mo233n3();
            long j10 = interfaceC5641dMo225w3.getLong(0);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            if (j10 < 3000) {
                C5638a.m25523a(connection, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m49877i(InterfaceC5639b connection) throws Exception {
        Object objM52691b;
        m49876h(connection);
        m49878j(connection);
        m49879k(connection);
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("PRAGMA user_version");
        try {
            interfaceC5641dMo225w3.mo233n3();
            int i10 = (int) interfaceC5641dMo225w3.getLong(0);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            if (i10 != getOpenDelegate().getVersion()) {
                C5638a.m25523a(connection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    if (i10 == 0) {
                        m49892x(connection);
                    } else {
                        m49893y(connection, i10, getOpenDelegate().getVersion());
                    }
                    C5638a.m25523a(connection, "PRAGMA user_version = " + getOpenDelegate().getVersion());
                    objM52691b = C13946n.m52691b(Unit.f28062a);
                } catch (Throwable th2) {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                }
                if (C13946n.m52697h(objM52691b)) {
                    C5638a.m25523a(connection, "END TRANSACTION");
                }
                Throwable thM52694e = C13946n.m52694e(objM52691b);
                if (thM52694e != null) {
                    C5638a.m25523a(connection, "ROLLBACK TRANSACTION");
                    throw thM52694e;
                }
            }
            m49894z(connection);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C9042a.m36932a(interfaceC5641dMo225w3, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m49878j(InterfaceC5639b connection) {
        if (getConfiguration().journalMode == AbstractC13084u.d.WRITE_AHEAD_LOGGING) {
            C5638a.m25523a(connection, "PRAGMA journal_mode = WAL");
        } else {
            C5638a.m25523a(connection, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m49879k(InterfaceC5639b connection) {
        if (getConfiguration().journalMode == AbstractC13084u.d.WRITE_AHEAD_LOGGING) {
            C5638a.m25523a(connection, "PRAGMA synchronous = NORMAL");
        } else {
            C5638a.m25523a(connection, "PRAGMA synchronous = FULL");
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m49880l(InterfaceC5639b connection) {
        C5638a.m25523a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: m */
    public final void m49881m(InterfaceC5639b connection) throws Exception {
        if (!getConfiguration().allowDestructiveMigrationForAllTables) {
            getOpenDelegate().mo5097b(connection);
            return;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listM30200c = C7218o.m30200c();
            while (interfaceC5641dMo225w3.mo233n3()) {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(0);
                if (!C7318x.m30637T(strMo230I2, "sqlite_", false, 2, null) && !Intrinsics.m30301c(strMo230I2, "android_metadata")) {
                    listM30200c.add(C13951s.m52708a(strMo230I2, Boolean.valueOf(Intrinsics.m30301c(interfaceC5641dMo225w3.mo230I2(1), "view"))));
                }
            }
            List<Pair> listM30198a = C7218o.m30198a(listM30200c);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            for (Pair pair : listM30198a) {
                String str = (String) pair.m29998a();
                if (((Boolean) pair.m29999b()).booleanValue()) {
                    C5638a.m25523a(connection, "DROP VIEW IF EXISTS `" + str + '`');
                } else {
                    C5638a.m25523a(connection, "DROP TABLE IF EXISTS `" + str + '`');
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public abstract List<AbstractC13084u.b> mo49882n();

    @NotNull
    /* JADX INFO: renamed from: o */
    public abstract C13056c getConfiguration();

    /* JADX INFO: renamed from: p */
    public final int m49884p(@NotNull AbstractC13084u.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int i10 = c.f47809a[dVar.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    /* JADX INFO: renamed from: q */
    public final int m49885q(@NotNull AbstractC13084u.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int i10 = c.f47809a[dVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public abstract AbstractC13053a0 getOpenDelegate();

    /* JADX INFO: renamed from: s */
    public final boolean m49887s(InterfaceC5639b connection) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (interfaceC5641dMo225w3.mo233n3() && interfaceC5641dMo225w3.getLong(0) == 0) {
                z10 = true;
            }
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m49888t(InterfaceC5639b connection) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = false;
            if (interfaceC5641dMo225w3.mo233n3() && interfaceC5641dMo225w3.getLong(0) != 0) {
                z10 = true;
            }
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m49889u(InterfaceC5639b connection) {
        Iterator<T> it = mo49882n().iterator();
        while (it.hasNext()) {
            ((AbstractC13084u.b) it.next()).m50033a(connection);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m49890v(InterfaceC5639b connection) {
        Iterator<T> it = mo49882n().iterator();
        while (it.hasNext()) {
            ((AbstractC13084u.b) it.next()).m50035c(connection);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m49891w(InterfaceC5639b connection) {
        Iterator<T> it = mo49882n().iterator();
        while (it.hasNext()) {
            ((AbstractC13084u.b) it.next()).m50037e(connection);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m49892x(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        boolean zM49887s = m49887s(connection);
        getOpenDelegate().mo5096a(connection);
        if (!zM49887s) {
            AbstractC13053a0.a aVarMo5102j = getOpenDelegate().mo5102j(connection);
            if (!aVarMo5102j.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo5102j.expectedFoundMsg).toString());
            }
        }
        m49873B(connection);
        getOpenDelegate().mo5098f(connection);
        m49889u(connection);
    }

    /* JADX INFO: renamed from: y */
    public final void m49893y(@NotNull InterfaceC5639b connection, int oldVersion, int newVersion) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List<AbstractC1115b> listM19017b = C3564h.m19017b(getConfiguration().migrationContainer, oldVersion, newVersion);
        if (listM19017b == null) {
            if (!C3564h.m19019d(getConfiguration(), oldVersion, newVersion)) {
                m49881m(connection);
                m49890v(connection);
                getOpenDelegate().mo5096a(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        getOpenDelegate().mo5101i(connection);
        Iterator<T> it = listM19017b.iterator();
        while (it.hasNext()) {
            ((AbstractC1115b) it.next()).mo6307a(connection);
        }
        AbstractC13053a0.a aVarMo5102j = getOpenDelegate().mo5102j(connection);
        if (aVarMo5102j.isValid) {
            getOpenDelegate().mo5100h(connection);
            m49873B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarMo5102j.expectedFoundMsg).toString());
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m49894z(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        m49874f(connection);
        getOpenDelegate().mo5099g(connection);
        m49891w(connection);
        this.isConfigured = true;
    }
}

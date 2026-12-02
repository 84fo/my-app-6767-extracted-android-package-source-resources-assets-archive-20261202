package p025b5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p149g5.InterfaceC5639b;
import p164h5.InterfaceC6099c;
import p210j5.C6731a;
import p634zt.C13945m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lb5/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "startVersion", "endVersion", "<init>", "(II)V", "Lh5/c;", "db", BuildConfig.FLAVOR, "b", "(Lh5/c;)V", "Lg5/b;", "connection", "a", "(Lg5/b;)V", "I", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1115b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int startVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int endVersion;

    public AbstractC1115b(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    /* JADX INFO: renamed from: a */
    public void mo6307a(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!(connection instanceof C6731a)) {
            throw new C13945m("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo6308b(((C6731a) connection).getDb());
    }

    /* JADX INFO: renamed from: b */
    public void mo6308b(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        throw new C13945m("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}

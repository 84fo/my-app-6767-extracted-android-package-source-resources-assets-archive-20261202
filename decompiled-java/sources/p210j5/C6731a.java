package p210j5;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p164h5.InterfaceC6099c;
import p634zt.C13933d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lj5/a;", "Lg5/b;", "Lh5/c;", "db", "<init>", "(Lh5/c;)V", BuildConfig.FLAVOR, "G", "()Z", BuildConfig.FLAVOR, "sql", "Lg5/d;", "w3", "(Ljava/lang/String;)Lg5/d;", BuildConfig.FLAVOR, "close", "()V", "a", "Lh5/c;", "()Lh5/c;", "sqlite-framework"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6731a implements InterfaceC5639b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6099c db;

    public C6731a(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.db = db2;
    }

    @Override // p149g5.InterfaceC5639b
    /* JADX INFO: renamed from: G */
    public boolean mo218G() {
        return this.db.mo8075G();
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC6099c getDb() {
        return this.db;
    }

    @Override // p149g5.InterfaceC5639b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.db.close();
    }

    @Override // p149g5.InterfaceC5639b
    @NotNull
    /* JADX INFO: renamed from: w3 */
    public InterfaceC5641d mo225w3(@NotNull String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        if (this.db.isOpen()) {
            return AbstractC6733c.INSTANCE.m28582a(this.db, sql);
        }
        C5638a.m25524b(21, "connection is closed");
        throw new C13933d();
    }
}

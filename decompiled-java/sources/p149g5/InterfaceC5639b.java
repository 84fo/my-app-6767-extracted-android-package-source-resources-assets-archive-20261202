package p149g5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13945m;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: g5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m29992d2 = {"Lg5/b;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", BuildConfig.FLAVOR, "G", "()Z", BuildConfig.FLAVOR, "sql", "Lg5/d;", "w3", "(Ljava/lang/String;)Lg5/d;", BuildConfig.FLAVOR, "close", "()V", "sqlite"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC5639b extends AutoCloseable {
    /* JADX INFO: renamed from: G */
    default boolean mo218G() {
        throw new C13945m(this + " does not implement inTransaction().");
    }

    @Override // java.lang.AutoCloseable
    void close();

    @NotNull
    /* JADX INFO: renamed from: w3 */
    InterfaceC5641d mo225w3(@NotNull String sql);
}

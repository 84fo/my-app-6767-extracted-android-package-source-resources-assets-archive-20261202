package p149g5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: g5.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J!\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00162\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0003H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0016H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H&¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0007H&¢\u0006\u0004\b$\u0010\"ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, m29992d2 = {"Lg5/d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "C", "(I[B)V", BuildConfig.FLAVOR, "B", "(IJ)V", BuildConfig.FLAVOR, "m0", "(ILjava/lang/String;)V", "F", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", BuildConfig.FLAVOR, "d2", "(I)Z", "I2", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "n3", "()Z", "reset", "()V", "H", "close", "sqlite"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC5641d extends AutoCloseable {
    /* JADX INFO: renamed from: B */
    void mo226B(int index, long value);

    /* JADX INFO: renamed from: C */
    void mo227C(int index, @NotNull byte[] value);

    /* JADX INFO: renamed from: F */
    void mo228F(int index);

    /* JADX INFO: renamed from: H */
    void mo229H();

    @NotNull
    /* JADX INFO: renamed from: I2 */
    String mo230I2(int index);

    @Override // java.lang.AutoCloseable
    void close();

    /* JADX INFO: renamed from: d2 */
    default boolean mo231d2(int index) {
        return getLong(index) != 0;
    }

    @NotNull
    byte[] getBlob(int index);

    int getColumnCount();

    @NotNull
    String getColumnName(int index);

    long getLong(int index);

    boolean isNull(int index);

    /* JADX INFO: renamed from: m0 */
    void mo232m0(int index, @NotNull String value);

    /* JADX INFO: renamed from: n3 */
    boolean mo233n3();

    void reset();
}

package p164h5;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: h5.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, m29992d2 = {"Lh5/e;", "Ljava/io/Closeable;", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "F", "(I)V", BuildConfig.FLAVOR, "value", "B", "(IJ)V", BuildConfig.FLAVOR, "g0", "(ID)V", BuildConfig.FLAVOR, "N1", "(ILjava/lang/String;)V", BuildConfig.FLAVOR, "C", "(I[B)V", "H", "()V", "sqlite"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC6101e extends Closeable {
    /* JADX INFO: renamed from: B */
    void mo8097B(int index, long value);

    /* JADX INFO: renamed from: C */
    void mo8098C(int index, @NotNull byte[] value);

    /* JADX INFO: renamed from: F */
    void mo8099F(int index);

    /* JADX INFO: renamed from: H */
    void mo8100H();

    /* JADX INFO: renamed from: N1 */
    void mo8101N1(int index, @NotNull String value);

    /* JADX INFO: renamed from: g0 */
    void mo8105g0(int index, double value);
}

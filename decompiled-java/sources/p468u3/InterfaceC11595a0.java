package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.io.InputStream;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: u3.a0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m29992d2 = {"Lu3/a0;", "T", BuildConfig.FLAVOR, "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Leu/b;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", BuildConfig.FLAVOR, "writeTo", "(Ljava/lang/Object;Ljava/io/OutputStream;Leu/b;)Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "defaultValue", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public interface InterfaceC11595a0<T> {
    T getDefaultValue();

    @Nullable
    Object readFrom(@NotNull InputStream inputStream, @NotNull InterfaceC4681b<? super T> interfaceC4681b);

    @Nullable
    Object writeTo(T t8, @NotNull OutputStream outputStream, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);
}

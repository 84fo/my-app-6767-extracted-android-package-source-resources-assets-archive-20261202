package lu;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import org.jetbrains.annotations.Nullable;
import p634zt.C13927a;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: lu.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Ljava/io/Closeable;", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "a", "(Ljava/io/Closeable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7713c {
    /* JADX INFO: renamed from: a */
    public static final void m31849a(@Nullable Closeable closeable, @Nullable Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                C13927a.m52660a(th2, th3);
            }
        }
    }
}

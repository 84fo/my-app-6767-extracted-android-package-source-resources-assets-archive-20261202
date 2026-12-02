package nu;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p089e.C3973j0;
import p634zt.C13927a;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: nu.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006*\f\b\u0007\u0010\u0007\"\u00020\u00002\u00020\u0000¨\u0006\b"}, m29992d2 = {"Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "a", "(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V", "AutoCloseable", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9042a {
    /* JADX INFO: renamed from: a */
    public static final void m36932a(@Nullable AutoCloseable autoCloseable, @Nullable Throwable th2) throws Exception {
        if (autoCloseable != null) {
            if (th2 == null) {
                C3973j0.m20140a(autoCloseable);
                return;
            }
            try {
                C3973j0.m20140a(autoCloseable);
            } catch (Throwable th3) {
                C13927a.m52660a(th2, th3);
            }
        }
    }
}

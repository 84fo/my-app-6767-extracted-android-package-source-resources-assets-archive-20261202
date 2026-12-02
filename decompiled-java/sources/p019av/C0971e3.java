package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.e3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u001b\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lav/e3;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "message", "Lav/d2;", "coroutine", "<init>", "(Ljava/lang/String;Lav/d2;)V", "(Ljava/lang/String;)V", "a", "Lav/d2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0971e3 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final transient InterfaceC0965d2 coroutine;

    public C0971e3(@NotNull String str, @Nullable InterfaceC0965d2 interfaceC0965d2) {
        super(str);
        this.coroutine = interfaceC0965d2;
    }

    public C0971e3(@NotNull String str) {
        this(str, null);
    }
}

package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u000b\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¨\u0006\u000e"}, m29992d2 = {"Lav/s;", "Lav/c0;", "Leu/b;", "continuation", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "handled", "<init>", "(Leu/b;Ljava/lang/Throwable;Z)V", "e", "()Z", "Lkotlinx/atomicfu/AtomicBoolean;", "_resumed", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1032s extends C0958c0 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4432c = AtomicIntegerFieldUpdater.newUpdater(C1032s.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C1032s(@NotNull InterfaceC4681b<?> interfaceC4681b, @Nullable Throwable th2, boolean z10) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + interfaceC4681b + " was cancelled normally");
        }
        super(th2, z10);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5933e() {
        return f4432c.compareAndSet(this, 0, 1);
    }
}

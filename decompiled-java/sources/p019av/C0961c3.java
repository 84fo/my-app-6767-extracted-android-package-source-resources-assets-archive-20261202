package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6026e0;
import p157gv.C6046o0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.c3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, m29992d2 = {"Lav/c3;", BuildConfig.FLAVOR, "<init>", "()V", "Lav/m1;", "a", "()Lav/m1;", BuildConfig.FLAVOR, "c", "eventLoop", "d", "(Lav/m1;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", "ref", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0961c3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0961c3 f4322a = new C0961c3();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ThreadLocal<AbstractC1009m1> ref = C6046o0.m26462a(new C6026e0("ThreadLocalEventLoop"));

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AbstractC1009m1 m5604a() {
        return ref.get();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC1009m1 m5605b() {
        ThreadLocal<AbstractC1009m1> threadLocal = ref;
        AbstractC1009m1 abstractC1009m1 = threadLocal.get();
        if (abstractC1009m1 != null) {
            return abstractC1009m1;
        }
        AbstractC1009m1 abstractC1009m1M5910a = C1022p1.m5910a();
        threadLocal.set(abstractC1009m1M5910a);
        return abstractC1009m1M5910a;
    }

    /* JADX INFO: renamed from: c */
    public final void m5606c() {
        ref.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m5607d(@NotNull AbstractC1009m1 eventLoop) {
        ref.set(eventLoop);
    }
}

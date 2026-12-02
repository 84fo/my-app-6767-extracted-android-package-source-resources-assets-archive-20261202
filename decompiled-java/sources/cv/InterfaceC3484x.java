package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p231jv.InterfaceC6928h;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: cv.x */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128&X§\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m29992d2 = {"Lcv/x;", "E", BuildConfig.FLAVOR, "x", "(Leu/b;)Ljava/lang/Object;", "Lcv/k;", "p", "F", "()Ljava/lang/Object;", "Lcv/i;", "iterator", "()Lcv/i;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", BuildConfig.FLAVOR, "c", "(Ljava/util/concurrent/CancellationException;)V", BuildConfig.FLAVOR, "g", "()Z", "isClosedForReceive$annotations", "()V", "isClosedForReceive", "Ljv/h;", "A", "()Ljv/h;", "onReceive", "B", "onReceiveCatching", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC3484x<E> {
    @NotNull
    /* JADX INFO: renamed from: A */
    InterfaceC6928h<E> mo18366A();

    @NotNull
    /* JADX INFO: renamed from: B */
    InterfaceC6928h<C3471k<E>> mo18368B();

    @NotNull
    /* JADX INFO: renamed from: F */
    Object mo18373F();

    /* JADX INFO: renamed from: c */
    void mo18408c(@Nullable CancellationException cause);

    /* JADX INFO: renamed from: g */
    boolean mo18416g();

    @NotNull
    InterfaceC3469i<E> iterator();

    @Nullable
    /* JADX INFO: renamed from: p */
    Object mo18430p(@NotNull InterfaceC4681b<? super C3471k<? extends E>> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: x */
    Object mo18445x(@NotNull InterfaceC4681b<? super E> interfaceC4681b);
}

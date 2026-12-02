package p257kv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.AbstractC6020b0;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: kv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0006¨\u0006\u001a"}, m29992d2 = {"Lkv/m;", "Lgv/b0;", BuildConfig.FLAVOR, "id", "prev", BuildConfig.FLAVOR, "pointers", "<init>", "(JLkv/m;I)V", "index", BuildConfig.FLAVOR, "cause", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", BuildConfig.FLAVOR, "acquirers", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C7395m extends AbstractC6020b0<C7395m> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f28474e;

    public C7395m(long j10, @Nullable C7395m c7395m, int i10) {
        super(j10, c7395m, i10);
        this.f28474e = new AtomicReferenceArray(C7394l.f28473f);
    }

    @Override // p157gv.AbstractC6020b0
    /* JADX INFO: renamed from: r */
    public int mo18523r() {
        return C7394l.f28473f;
    }

    @Override // p157gv.AbstractC6020b0
    /* JADX INFO: renamed from: s */
    public void mo18524s(int index, @Nullable Throwable cause, @NotNull CoroutineContext context) {
        getF28474e().set(index, C7394l.f28472e);
        m26386t();
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + hashCode() + ']';
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final /* synthetic */ AtomicReferenceArray getF28474e() {
        return this.f28474e;
    }
}

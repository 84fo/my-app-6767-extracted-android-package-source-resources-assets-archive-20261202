package p257kv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p157gv.C6026e0;
import p157gv.C6032h0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kv.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010\"\u0014\u0010\u0019\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m29992d2 = {BuildConfig.FLAVOR, "permits", "acquiredPermits", "Lkv/h;", "a", "(II)Lkv/h;", BuildConfig.FLAVOR, "id", "Lkv/m;", "prev", "j", "(JLkv/m;)Lkv/m;", "I", "MAX_SPIN_CYCLES", "Lgv/e0;", "b", "Lgv/e0;", "PERMIT", "c", "TAKEN", "d", "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C7394l {

    /* JADX INFO: renamed from: a */
    public static final int f28468a = C6032h0.m26424e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f28469b = new C6026e0("PERMIT");

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C6026e0 f28470c = new C6026e0("TAKEN");

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C6026e0 f28471d = new C6026e0("BROKEN");

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C6026e0 f28472e = new C6026e0("CANCELLED");

    /* JADX INFO: renamed from: f */
    public static final int f28473f = C6032h0.m26424e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7390h m30917a(int i10, int i11) {
        return new C7393k(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7390h m30918b(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m30917a(i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static final C7395m m30926j(long j10, C7395m c7395m) {
        return new C7395m(j10, c7395m, 0);
    }
}

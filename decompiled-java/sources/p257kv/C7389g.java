package p257kv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p157gv.C6026e0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kv.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "locked", "Lkv/a;", "a", "(Z)Lkv/a;", "Lgv/e0;", "Lgv/e0;", "NO_OWNER", "b", "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C7389g {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f28456a = new C6026e0("NO_OWNER");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f28457b = new C6026e0("ALREADY_LOCKED_BY_OWNER");

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7383a m30890a(boolean z10) {
        return new C7388f(z10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7383a m30891b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m30890a(z10);
    }
}

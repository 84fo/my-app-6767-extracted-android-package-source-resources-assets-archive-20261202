package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6026e0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.k2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, m29992d2 = {BuildConfig.FLAVOR, "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lgv/e0;", "a", "Lgv/e0;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "e", "SEALED", "Lav/l1;", "f", "Lav/l1;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1000k2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f4383a = new C6026e0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f4384b = new C6026e0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C6026e0 f4385c = new C6026e0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C6026e0 f4386d = new C6026e0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C6026e0 f4387e = new C6026e0("SEALED");

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C1004l1 f4388f = new C1004l1(false);

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final C1004l1 f4389g = new C1004l1(true);

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final Object m5812g(@Nullable Object obj) {
        return obj instanceof InterfaceC1058y1 ? new C1062z1((InterfaceC1058y1) obj) : obj;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static final Object m5813h(@Nullable Object obj) {
        InterfaceC1058y1 interfaceC1058y1;
        C1062z1 c1062z1 = obj instanceof C1062z1 ? (C1062z1) obj : null;
        return (c1062z1 == null || (interfaceC1058y1 = c1062z1.state) == null) ? obj : interfaceC1058y1;
    }
}

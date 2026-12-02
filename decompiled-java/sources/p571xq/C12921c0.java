package p571xq;

import com.github.luben.zstd.BuildConfig;
import fr.C5421c;
import fr.InterfaceC5419a;
import org.jetbrains.annotations.NotNull;
import p227jr.C6913a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lxq/c0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "controlNavigationBar", "controlStatusBar", "<init>", "(ZZ)V", "Lfr/c;", "imageHelper", "Lfr/a;", "b", "(Lfr/c;)Lfr/a;", "Lxq/x;", "fileHelper", "Lxq/k;", "a", "(Lxq/x;)Lxq/k;", "Ljr/a;", "c", "()Ljr/a;", "Z", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12921c0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean controlNavigationBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean controlStatusBar;

    /* JADX WARN: Illegal instructions before constructor call */
    public C12921c0() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC12936k m49452a(@NotNull C12955x fileHelper) {
        Intrinsics.checkNotNullParameter(fileHelper, "fileHelper");
        return fileHelper;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC5419a m49453b(@NotNull C5421c imageHelper) {
        Intrinsics.checkNotNullParameter(imageHelper, "imageHelper");
        return imageHelper;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C6913a m49454c() {
        return new C6913a(this.controlNavigationBar, this.controlStatusBar);
    }

    public C12921c0(boolean z10, boolean z11) {
        this.controlNavigationBar = z10;
        this.controlStatusBar = z11;
    }

    public /* synthetic */ C12921c0(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11);
    }
}

package p165h6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p549x2.InterfaceC12772a;
import p583y5.AbstractC13134w;
import p583y5.C13129t0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.h0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lx2/a;", "Ly5/t0;", "info", BuildConfig.FLAVOR, "tag", BuildConfig.FLAVOR, "a", "(Lx2/a;Ly5/t0;Ljava/lang/String;)V", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6119h0 {
    /* JADX INFO: renamed from: a */
    public static final void m26664a(@NotNull InterfaceC12772a<C13129t0> interfaceC12772a, @NotNull C13129t0 info, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(interfaceC12772a, "<this>");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            interfaceC12772a.accept(info);
        } catch (Throwable th2) {
            AbstractC13134w.m50183e().mo50189d(tag, "Exception handler threw an exception", th2);
        }
    }
}

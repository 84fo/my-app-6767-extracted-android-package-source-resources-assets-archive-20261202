package p112ep;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6913a;
import p346or.InterfaceC9772h;
import p509vo.InterfaceC12267y3;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ep.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lep/a;", "Lor/h;", "Lvo/y3$g;", "wrapped", "<init>", "(Lor/h;)V", "rendering", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "a", "(Lvo/y3$g;Ljr/a;)V", "b", "Lor/h;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4385a implements InterfaceC9772h<InterfaceC12267y3.g> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC9772h<InterfaceC12267y3.g> wrapped;

    public C4385a(@NotNull InterfaceC9772h<InterfaceC12267y3.g> wrapped) {
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        this.wrapped = wrapped;
    }

    @Override // p346or.InterfaceC9772h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21376b(@NotNull InterfaceC12267y3.g rendering, @Nullable C6913a systemUiController) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        this.wrapped.mo21376b(rendering, systemUiController);
    }
}

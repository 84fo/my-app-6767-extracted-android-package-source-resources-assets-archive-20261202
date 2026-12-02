package ar;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ar.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lar/d;", "Lar/a;", "<init>", "()V", "Lar/f;", "stepData", BuildConfig.FLAVOR, "c", "(Lar/f;)V", BuildConfig.FLAVOR, "a", "Z", "b", "()Z", "isActive", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0928d implements InterfaceC0925a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isActive;

    @Override // ar.InterfaceC0925a
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    @Override // ar.InterfaceC0925a
    /* JADX INFO: renamed from: c */
    public void mo5428c(@NotNull InterfaceC0930f stepData) {
        Intrinsics.checkNotNullParameter(stepData, "stepData");
    }
}

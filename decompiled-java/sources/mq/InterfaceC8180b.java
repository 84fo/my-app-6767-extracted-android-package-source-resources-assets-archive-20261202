package mq;

import com.github.luben.zstd.BuildConfig;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: mq.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\n\u000b\f¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lmq/b;", "Lmq/a;", BuildConfig.FLAVOR, "a", "()J", "startCaptureTimestamp", BuildConfig.FLAVOR, "o", "()Z", "manualCaptureEnabled", "Lmq/y0$b;", "Lmq/y0$e;", "Lmq/y0$m;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8180b extends InterfaceC8172a {
    /* JADX INFO: renamed from: a */
    long mo33189a();

    /* JADX INFO: renamed from: o */
    default boolean mo33190o() {
        PoseConfig poseConfigMo33183l = mo33183l();
        if (!mo33179g() || poseConfigMo33183l.getManualCaptureEnabled()) {
            return (mo33179g() && poseConfigMo33183l.getAutoCaptureEnabled() && System.currentTimeMillis() - mo33189a() <= poseConfigMo33183l.getManualCaptureDelayMs()) ? false : true;
        }
        return false;
    }
}

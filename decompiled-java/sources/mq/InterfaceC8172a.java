package mq;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p428rq.PoseInfo;
import p568xn.EnumC12881a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import sn.C11060v;

/* JADX INFO: renamed from: mq.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0001\u0006&'()*+¨\u0006,À\u0006\u0003"}, m29992d2 = {"Lmq/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lrq/a;", "i", "()Ljava/util/List;", "posesNeeded", "Lxn/a;", "k", "()Lxn/a;", "currentPose", "p", "()Lrq/a;", "currentPoseInfo", "n", "currentPoseOrNull", "Lmq/t;", "j", "()Lmq/t;", "poseConfigs", "Lmq/s;", "l", "()Lmq/s;", "currentPoseConfig", BuildConfig.FLAVOR, "g", "()Z", "autoCaptureSupported", "s", "isFlashEnabled", "Lsn/v;", "f", "()Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "t", "()J", "startSelfieTimestamp", "Lmq/b;", "Lmq/y0$a;", "Lmq/y0$d;", "Lmq/y0$l;", "Lmq/y0$n;", "Lmq/y0$q;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8172a {
    @NotNull
    /* JADX INFO: renamed from: f */
    C11060v mo33178f();

    /* JADX INFO: renamed from: g */
    boolean mo33179g();

    @NotNull
    /* JADX INFO: renamed from: i */
    List<PoseInfo> mo33180i();

    @NotNull
    /* JADX INFO: renamed from: j */
    PoseConfigs mo33181j();

    @NotNull
    /* JADX INFO: renamed from: k */
    default EnumC12881a mo33182k() {
        return ((PoseInfo) CollectionsKt.m30033d0(mo33180i())).getPose();
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    default PoseConfig mo33183l() {
        EnumC12881a enumC12881aMo33184n = mo33184n();
        return enumC12881aMo33184n == null ? PoseConfig.INSTANCE.m33898a() : mo33181j().m33901a(enumC12881aMo33184n);
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    default EnumC12881a mo33184n() {
        PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(mo33180i());
        if (poseInfo != null) {
            return poseInfo.getPose();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    default PoseInfo mo33185p() {
        return (PoseInfo) CollectionsKt.m30033d0(mo33180i());
    }

    /* JADX INFO: renamed from: s */
    boolean mo33186s();

    /* JADX INFO: renamed from: t */
    long mo33187t();
}

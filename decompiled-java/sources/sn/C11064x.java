package sn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p118f1.C4825r0;
import p144g0.C5507f1;
import p144g0.InterfaceC5529l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018R$\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lsn/x;", BuildConfig.FLAVOR, "Lg0/l;", "camera", "Lg0/f1;", "imageCapture", "Lf1/r0;", "recorder", "Lsn/v;", "cameraProperties", "<init>", "(Lg0/l;Lg0/f1;Lf1/r0;Lsn/v;)V", "a", "Lg0/l;", "()Lg0/l;", "b", "Lg0/f1;", "d", "()Lg0/f1;", "c", "Lf1/r0;", "e", "()Lf1/r0;", "Lsn/v;", "()Lsn/v;", "Lsn/y0;", "Lsn/y0;", "()Lsn/y0;", "f", "(Lsn/y0;)V", "currentRecordingHelper", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11064x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5529l camera;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final C5507f1 imageCapture;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final C4825r0 recorder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11060v cameraProperties;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public C11067y0 currentRecordingHelper;

    public C11064x(@NotNull InterfaceC5529l camera, @Nullable C5507f1 c5507f1, @Nullable C4825r0 c4825r0, @NotNull C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        this.camera = camera;
        this.imageCapture = c5507f1;
        this.recorder = c4825r0;
        this.cameraProperties = cameraProperties;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC5529l getCamera() {
        return this.camera;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C11060v getCameraProperties() {
        return this.cameraProperties;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final C11067y0 getCurrentRecordingHelper() {
        return this.currentRecordingHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C5507f1 getImageCapture() {
        return this.imageCapture;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C4825r0 getRecorder() {
        return this.recorder;
    }

    /* JADX INFO: renamed from: f */
    public final void m43573f(@Nullable C11067y0 c11067y0) {
        this.currentRecordingHelper = c11067y0;
    }
}

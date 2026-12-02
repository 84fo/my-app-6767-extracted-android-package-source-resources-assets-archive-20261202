package p483un;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import er.C4468c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083dr.C3888c;
import p254ks.InterfaceC7375a;
import p599yn.InterfaceC13301a;
import p628zn.EnumC13875a;
import p631zq.C13909a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import to.C11426b0;
import to.C11430e;
import to.C11446u;

/* JADX INFO: renamed from: un.b0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001(B\u0087\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00106R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, m29992d2 = {"Lun/b0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lyn/a;", "cameraStatsManager", "Ler/c;", "sdkFilesManager", "Lun/i0;", "cameraChoiceHelper", "Lzq/a;", "coroutineScopeFactory", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Ldr/c;", "externalEventLogger", "Lto/e;", "featureFlagManager", "Lun/k0;", "cameraChoices", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "previewView", "Lun/g;", "analyzer", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "isAudioRequired", "<init>", "(Landroid/content/Context;Lyn/a;Ler/c;Lun/i0;Lzq/a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Ldr/c;Lto/e;Lun/k0;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Lun/g;Lzn/a;Lks/a;Z)V", BuildConfig.FLAVOR, "f", "()V", "i", "()Z", "Lun/s;", "h", "()Lun/s;", "a", "Landroid/content/Context;", "b", "Lyn/a;", "c", "Ler/c;", "d", "Lun/i0;", "e", "Lzq/a;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "g", "Ldr/c;", "Lto/e;", "Lun/k0;", "j", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "k", "Lun/g;", "l", "Lzn/a;", "m", "Lks/a;", "n", "Z", BuildConfig.FLAVOR, "o", "I", "choiceIndex", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11800b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11814i0 cameraChoiceHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C13909a coroutineScopeFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CameraChoices cameraChoices;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Camera2PreviewView previewView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11809g analyzer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final EnumC13875a videoCaptureMethod;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7375a webRtcManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean isAudioRequired;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int choiceIndex;

    /* JADX INFO: renamed from: un.b0$a */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, m29992d2 = {"Lun/b0$a;", BuildConfig.FLAVOR, "Lun/k0;", "cameraChoices", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "previewView", "Lun/g;", "analyzer", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "isAudioRequired", "Lun/b0;", "a", "(Lun/k0;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Lun/g;Lzn/a;Lks/a;Z)Lun/b0;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C11800b0 mo45639a(@NotNull CameraChoices cameraChoices, @NotNull Camera2PreviewView previewView, @NotNull InterfaceC11809g analyzer, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a webRtcManager, boolean isAudioRequired);
    }

    public C11800b0(@NotNull Context context, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C4468c sdkFilesManager, @NotNull C11814i0 cameraChoiceHelper, @NotNull C13909a coroutineScopeFactory, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C3888c externalEventLogger, @NotNull C11430e featureFlagManager, @NotNull CameraChoices cameraChoices, @NotNull Camera2PreviewView previewView, @NotNull InterfaceC11809g analyzer, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(cameraChoiceHelper, "cameraChoiceHelper");
        Intrinsics.checkNotNullParameter(coroutineScopeFactory, "coroutineScopeFactory");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(cameraChoices, "cameraChoices");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(analyzer, "analyzer");
        Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
        this.context = context;
        this.cameraStatsManager = cameraStatsManager;
        this.sdkFilesManager = sdkFilesManager;
        this.cameraChoiceHelper = cameraChoiceHelper;
        this.coroutineScopeFactory = coroutineScopeFactory;
        this.trackingEventsLogger = trackingEventsLogger;
        this.externalEventLogger = externalEventLogger;
        this.featureFlagManager = featureFlagManager;
        this.cameraChoices = cameraChoices;
        this.previewView = previewView;
        this.analyzer = analyzer;
        this.videoCaptureMethod = videoCaptureMethod;
        this.webRtcManager = interfaceC7375a;
        this.isAudioRequired = z10;
        Iterator<C11812h0> it = cameraChoices.m45702a().iterator();
        final int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else {
                if (!this.cameraChoiceHelper.m45698b(it.next())) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.choiceIndex = i10 != -1 ? i10 : 0;
        TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.x
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11800b0.m45633e(this.f43432a, i10);
            }
        }, false, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m45629a(C11800b0 c11800b0, String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return id2 + "=" + C11808f0.m45674d(c11800b0.context, id2);
    }

    /* JADX INFO: renamed from: e */
    public static final String m45633e(final C11800b0 c11800b0, int i10) {
        List<C11812h0> listM45702a = c11800b0.cameraChoices.m45702a();
        int i11 = 0;
        if (!(listM45702a instanceof Collection) || !listM45702a.isEmpty()) {
            Iterator<T> it = listM45702a.iterator();
            while (it.hasNext()) {
                if (c11800b0.cameraChoiceHelper.m45698b((C11812h0) it.next()) && (i11 = i11 + 1) < 0) {
                    C7220p.m30223s();
                }
            }
        }
        List<C11812h0> listM45702a2 = c11800b0.cameraChoices.m45702a();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM45702a2, 10));
        Iterator<T> it2 = listM45702a2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C11812h0) it2.next()).getId());
        }
        String strM0 = CollectionsKt.m30042m0(CollectionsKt.m30027X(arrayList), null, null, null, 0, null, new Function1() { // from class: un.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11800b0.m45629a(this.f43434a, (String) obj);
            }
        }, 31, null);
        return "Camera2ManagerFactory created. choices=" + CollectionsKt.m30042m0(c11800b0.cameraChoices.m45702a(), null, null, null, 0, null, null, 63, null) + ", hardwareLevels=[" + strM0 + "], preMarkedBadCount=" + i11 + "/" + c11800b0.cameraChoices.m45702a().size() + ", startIndex=" + c11800b0.choiceIndex + (i10 == -1 ? " (ALL choices pre-marked bad, falling back to index 0)" : BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: g */
    public static final String m45634g(C11800b0 c11800b0) {
        return "Marking camera choice as bad: " + c11800b0.cameraChoices.m45702a().get(c11800b0.choiceIndex);
    }

    /* JADX INFO: renamed from: j */
    public static final String m45635j(C11800b0 c11800b0) {
        return "Skipping pre-marked-bad camera choice: " + c11800b0.cameraChoices.m45702a().get(c11800b0.choiceIndex);
    }

    /* JADX INFO: renamed from: f */
    public final void m45636f() {
        TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.z
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11800b0.m45634g(this.f43435a);
            }
        }, false, 4, null);
        this.cameraChoiceHelper.m45697a(this.cameraChoices.m45702a().get(this.choiceIndex));
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C11833s m45637h() {
        return new C11833s(this.context, this.cameraChoices.m45702a().get(this.choiceIndex), this.previewView, this.analyzer, this.videoCaptureMethod, this.webRtcManager, this.isAudioRequired, this.cameraStatsManager, this.sdkFilesManager, this.coroutineScopeFactory, this.trackingEventsLogger, this.externalEventLogger, this.featureFlagManager.m44600a(C11426b0.f42031a), this.featureFlagManager.m44600a(C11446u.f42063a));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m45638i() {
        while (this.choiceIndex + 1 < this.cameraChoices.m45702a().size()) {
            this.choiceIndex++;
            if (!this.cameraChoiceHelper.m45698b(this.cameraChoices.m45702a().get(this.choiceIndex))) {
                return true;
            }
            TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.a0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11800b0.m45635j(this.f43176a);
                }
            }, false, 4, null);
        }
        return false;
    }
}

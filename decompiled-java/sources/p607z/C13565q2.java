package p607z;

import android.hardware.camera2.CameraManager;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.C0013f;
import p001a0.C0034p0;
import p144g0.C5557s;
import p144g0.C5577x;
import p297n0.AbstractC8445b;
import p404r0.C10577n;
import p579y1.C13018c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.q2 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019¨\u0006\u001d"}, m29992d2 = {"Lz/q2;", "Ln0/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialCameraIds", "La0/p0;", "cameraManager", "Ljava/util/concurrent/Executor;", "systemCallbackExecutor", "<init>", "(Ljava/util/List;La0/p0;Ljava/util/concurrent/Executor;)V", BuildConfig.FLAVOR, "g", "()V", "h", "Lpe/x;", "Lg0/s;", "b", "()Lpe/x;", "q", "(Lpe/x;)V", "f", "La0/p0;", "Ljava/util/concurrent/Executor;", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "systemAvailabilityCallback", "i", "a", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C13565q2 extends AbstractC8445b {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0034p0 cameraManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Executor systemCallbackExecutor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public CameraManager.AvailabilityCallback systemAvailabilityCallback;

    /* JADX INFO: renamed from: z.q2$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"z/q2$b", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", BuildConfig.FLAVOR, "cameraId", BuildConfig.FLAVOR, "onCameraAvailable", "(Ljava/lang/String;)V", "onCameraUnavailable", "onCameraAccessPrioritiesChanged", "()V", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b extends CameraManager.AvailabilityCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            Log.d("Camera2PresenceSrc", "System onCameraAccessPrioritiesChanged.");
            C13565q2 c13565q2 = C13565q2.this;
            c13565q2.m51578q(c13565q2.mo32253b());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Log.d("Camera2PresenceSrc", "System onCameraAvailable: " + cameraId);
            C13565q2 c13565q2 = C13565q2.this;
            c13565q2.m51578q(c13565q2.mo32253b());
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Log.d("Camera2PresenceSrc", "System onCameraUnavailable: " + cameraId);
            C13565q2 c13565q2 = C13565q2.this;
            c13565q2.m51578q(c13565q2.mo32253b());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13565q2(@NotNull List<String> initialCameraIds, @NotNull C0034p0 cameraManager, @NotNull Executor systemCallbackExecutor) {
        super(initialCameraIds);
        Intrinsics.checkNotNullParameter(initialCameraIds, "initialCameraIds");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(systemCallbackExecutor, "systemCallbackExecutor");
        this.cameraManager = cameraManager;
        this.systemCallbackExecutor = systemCallbackExecutor;
    }

    /* JADX INFO: renamed from: o */
    public static final Object m51576o(final C13565q2 c13565q2, final C13018c.a completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        c13565q2.systemCallbackExecutor.execute(new Runnable() { // from class: z.o2
            @Override // java.lang.Runnable
            public final void run() {
                C13565q2.m51577p(this.f49391a, completer);
            }
        });
        return "FetchData for CameraAvailability";
    }

    /* JADX INFO: renamed from: p */
    public static final void m51577p(C13565q2 c13565q2, C13018c.a aVar) {
        try {
            String[] strArrM65d = c13565q2.cameraManager.m65d();
            Intrinsics.checkNotNullExpressionValue(strArrM65d, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList(strArrM65d.length);
            for (String str : strArrM65d) {
                C5557s.Companion companion = C5557s.INSTANCE;
                Intrinsics.checkNotNull(str);
                arrayList.add(C5557s.Companion.m25305d(companion, str, null, null, 6, null));
            }
            Log.d("Camera2PresenceSrc", "[FetchData] Refreshed camera list: " + CollectionsKt.m30042m0(arrayList, null, null, null, 0, null, null, 63, null));
            c13565q2.m34718i(arrayList);
            aVar.m49680c(arrayList);
        } catch (C0013f e10) {
            Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e10);
            C5577x c5577xM51174a = C13439a3.m51174a(e10);
            Intrinsics.checkNotNullExpressionValue(c5577xM51174a, "createFrom(...)");
            c13565q2.m34719j(c5577xM51174a);
            aVar.m49683f(c5577xM51174a);
        }
    }

    @Override // p297n0.InterfaceC8443a3
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC10017x<List<C5557s>> mo32253b() {
        InterfaceFutureC10017x<List<C5557s>> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: z.p2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13565q2.m51576o(this.f49405a, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture(...)");
        return interfaceFutureC10017xM49677a;
    }

    @Override // p297n0.AbstractC8445b
    /* JADX INFO: renamed from: g */
    public void mo34716g() {
        if (this.systemAvailabilityCallback != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            mo34717h();
        }
        Log.i("Camera2PresenceSrc", "Starting system availability monitoring.");
        b bVar = new b();
        this.systemAvailabilityCallback = bVar;
        C0034p0 c0034p0 = this.cameraManager;
        Executor executor = this.systemCallbackExecutor;
        Intrinsics.checkNotNull(bVar);
        c0034p0.m68g(executor, bVar);
        m51578q(mo32253b());
    }

    @Override // p297n0.AbstractC8445b
    /* JADX INFO: renamed from: h */
    public void mo34717h() {
        Log.i("Camera2PresenceSrc", "Stopping system availability monitoring.");
        CameraManager.AvailabilityCallback availabilityCallback = this.systemAvailabilityCallback;
        if (availabilityCallback != null) {
            try {
                try {
                    this.cameraManager.m69h(availabilityCallback);
                    Unit unit = Unit.f28062a;
                } catch (Exception e10) {
                    Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e10);
                }
            } finally {
                this.systemAvailabilityCallback = null;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m51578q(InterfaceFutureC10017x<?> interfaceFutureC10017x) {
        C10577n.m41855z(interfaceFutureC10017x);
    }
}

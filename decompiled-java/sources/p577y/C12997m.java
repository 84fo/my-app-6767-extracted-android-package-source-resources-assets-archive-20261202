package p577y;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.C0008c0;
import p001a0.C0013f;
import p001a0.C0034p0;
import p020b0.C1071c;
import p020b0.C1073e;
import p037c1.C1440e;
import p037c1.InterfaceC1439d;
import p089e.C3973j0;
import p144g0.C5555r1;
import p144g0.C5577x;
import p205j0.InterfaceC6709a;
import p297n0.C8523o3;
import p372q0.C10212c;
import p607z.C13439a3;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7249c;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002D%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0010*\u00020\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\u0004*\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u00105\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u001b\u00109\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b7\u00108R\u001d\u0010>\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b<\u0010=R\u001b\u0010B\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010A¨\u0006E"}, m29992d2 = {"Ly/m;", "Lj0/a;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "cameraId", "La0/p0;", "cameraManagerCompat", "<init>", "(Landroid/content/Context;Ljava/lang/String;La0/p0;)V", "Ln0/o3;", "sessionConfig", BuildConfig.FLAVOR, "b", "(Ln0/o3;)Z", BuildConfig.FLAVOR, "Ly/m$a;", "l", "(Ln0/o3;)Ljava/util/List;", "Ln0/o3$f;", "v", "(Ln0/o3$f;)Ly/m$a;", "w", "Landroid/hardware/camera2/params/OutputConfiguration;", "outputConfig", BuildConfig.FLAVOR, "h", "(Landroid/hardware/camera2/params/OutputConfiguration;Ln0/o3$f;)V", "outputConfigs", "cameraXSessionConfig", "Landroid/hardware/camera2/params/SessionConfiguration;", "n", "(Ljava/util/List;Ln0/o3;)Landroid/hardware/camera2/params/SessionConfiguration;", "x", "(Ln0/o3;)Ljava/lang/String;", "s", "()Ljava/lang/Boolean;", "c", "Landroid/content/Context;", "d", "Ljava/lang/String;", "e", "La0/p0;", "Lc1/d;", "f", "Lzt/h;", "q", "()Lc1/d;", "cameraDeviceSetupCompat", "Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;", "g", "p", "()Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;", "cameraDeviceSetup", "La0/c0;", "o", "()La0/c0;", "cameraCharacteristics", "Landroid/hardware/camera2/params/DynamicRangeProfiles;", "i", "r", "()Landroid/hardware/camera2/params/DynamicRangeProfiles;", "dynamicRangeProfiles", "j", "t", "()Z", "isDeferredSurfaceSupported", "k", "a", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C12997m implements InterfaceC6709a {

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final b f47621l = new b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String cameraId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0034p0 cameraManagerCompat;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h cameraDeviceSetupCompat;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h cameraDeviceSetup;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h cameraCharacteristics;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h dynamicRangeProfiles;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h isDeferredSurfaceSupported;

    /* JADX INFO: renamed from: y.m$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"y/m$b", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "p0", BuildConfig.FLAVOR, "onConfigured", "(Landroid/hardware/camera2/CameraCaptureSession;)V", "onConfigureFailed", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b extends CameraCaptureSession.StateCallback {
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
        }
    }

    public C12997m(@NotNull Context context, @NotNull String cameraId, @NotNull C0034p0 cameraManagerCompat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraManagerCompat, "cameraManagerCompat");
        this.context = context;
        this.cameraId = cameraId;
        this.cameraManagerCompat = cameraManagerCompat;
        this.cameraDeviceSetupCompat = C13941i.m52686a(new Function0() { // from class: y.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12997m.m49601j(this.f47616a);
            }
        });
        this.cameraDeviceSetup = C13941i.m52686a(new Function0() { // from class: y.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12997m.m49602k(this.f47617a);
            }
        });
        this.cameraCharacteristics = C13941i.m52686a(new Function0() { // from class: y.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12997m.m49600i(this.f47618a);
            }
        });
        this.dynamicRangeProfiles = C13941i.m52686a(new Function0() { // from class: y.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12997m.m49603m(this.f47619a);
            }
        });
        this.isDeferredSurfaceSupported = C13941i.m52686a(new Function0() { // from class: y.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C12997m.m49604u(this.f47615a));
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static final C0008c0 m49600i(C12997m c12997m) throws C5577x {
        try {
            C0008c0 c0008c0M64c = c12997m.cameraManagerCompat.m64c(c12997m.cameraId);
            Intrinsics.checkNotNull(c0008c0M64c);
            return c0008c0M64c;
        } catch (C0013f e10) {
            throw C13439a3.m51174a(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1439d m49601j(C12997m c12997m) {
        return new C1440e(c12997m.context).m7718a(c12997m.cameraId);
    }

    /* JADX INFO: renamed from: k */
    public static final CameraDevice.CameraDeviceSetup m49602k(C12997m c12997m) {
        if (c12997m.cameraManagerCompat.m70i().isCameraDeviceSetupSupported(c12997m.cameraId)) {
            return c12997m.cameraManagerCompat.m70i().getCameraDeviceSetup(c12997m.cameraId);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final DynamicRangeProfiles m49603m(C12997m c12997m) {
        return C1073e.m5994a(c12997m.m49608o()).m5998d();
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m49604u(C12997m c12997m) {
        return Intrinsics.m30301c(c12997m.m49612s(), Boolean.FALSE);
    }

    @Override // p205j0.InterfaceC6709a
    /* JADX INFO: renamed from: b */
    public boolean mo28527b(@NotNull C8523o3 sessionConfig) throws Exception {
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        List<CloseableOutputConfiguration> listM49606l = m49606l(sessionConfig);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM49606l, 10));
        Iterator<T> it = listM49606l.iterator();
        while (it.hasNext()) {
            arrayList.add(((CloseableOutputConfiguration) it.next()).getValue());
        }
        SessionConfiguration sessionConfigurationM49607n = m49607n(arrayList, sessionConfig);
        if (sessionConfigurationM49607n == null) {
            return false;
        }
        int iM7717a = m49610q().mo7714a(sessionConfigurationM49607n).m7717a();
        C5555r1.m25289a("FeatureCombinationQueryImpl", "isSupported: supported = " + iM7717a + " for session config with " + m49616x(sessionConfig));
        boolean z10 = iM7717a == 1;
        Iterator<T> it2 = listM49606l.iterator();
        while (it2.hasNext()) {
            C3973j0.m20140a((AutoCloseable) it2.next());
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public final void m49605h(OutputConfiguration outputConfiguration, C8523o3.f fVar) {
        DynamicRangeProfiles dynamicRangeProfilesM49611r = m49611r();
        if (dynamicRangeProfilesM49611r == null) {
            return;
        }
        Long lM5991a = C1071c.m5991a(fVar.mo35058b(), dynamicRangeProfilesM49611r);
        if (lM5991a == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        outputConfiguration.setDynamicRangeProfile(lM5991a.longValue());
    }

    /* JADX INFO: renamed from: l */
    public final List<CloseableOutputConfiguration> m49606l(C8523o3 sessionConfig) {
        CloseableOutputConfiguration closeableOutputConfigurationM49614v;
        List<C8523o3.f> listM35017i = sessionConfig.m35017i();
        Intrinsics.checkNotNullExpressionValue(listM35017i, "getOutputConfigs(...)");
        List<C8523o3.f> list = listM35017i;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (C8523o3.f fVar : list) {
            if (m49613t()) {
                Intrinsics.checkNotNull(fVar);
                closeableOutputConfigurationM49614v = m49615w(fVar);
            } else {
                Intrinsics.checkNotNull(fVar);
                closeableOutputConfigurationM49614v = m49614v(fVar);
            }
            if (fVar.mo35062f().m35147g() != null) {
                m49605h(closeableOutputConfigurationM49614v.getValue(), fVar);
            }
            arrayList.add(closeableOutputConfigurationM49614v);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final SessionConfiguration m49607n(List<OutputConfiguration> outputConfigs, C8523o3 cameraXSessionConfig) {
        C12989e.m49592a();
        SessionConfiguration sessionConfigurationM49591a = C12988d.m49591a(0, outputConfigs, C10212c.m40915b(), f47621l);
        CameraDevice.CameraDeviceSetup cameraDeviceSetupM49609p = m49609p();
        if (cameraDeviceSetupM49609p == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDeviceSetupM49609p.createCaptureRequest(cameraXSessionConfig.m35025q());
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, cameraXSessionConfig.m35014e());
        if (cameraXSessionConfig.m35020l().m34959h() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        }
        sessionConfigurationM49591a.setSessionParameters(builderCreateCaptureRequest.build());
        return sessionConfigurationM49591a;
    }

    /* JADX INFO: renamed from: o */
    public final C0008c0 m49608o() {
        return (C0008c0) this.cameraCharacteristics.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final CameraDevice.CameraDeviceSetup m49609p() {
        return C12991g.m49594a(this.cameraDeviceSetup.getValue());
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC1439d m49610q() {
        return (InterfaceC1439d) this.cameraDeviceSetupCompat.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final DynamicRangeProfiles m49611r() {
        return C12990f.m49593a(this.dynamicRangeProfiles.getValue());
    }

    /* JADX INFO: renamed from: s */
    public final Boolean m49612s() {
        try {
            ServiceInfo[] serviceInfoArr = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return Boolean.FALSE;
            }
            Iterator itM30320a = C7249c.m30320a(serviceInfoArr);
            while (itM30320a.hasNext()) {
                Bundle bundle = ((ServiceInfo) itM30320a.next()).metaData;
                if (bundle != null && bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m49613t() {
        return ((Boolean) this.isDeferredSurfaceSupported.getValue()).booleanValue();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: v */
    public final CloseableOutputConfiguration m49614v(C8523o3.f fVar) {
        long j10;
        Class<?> clsM35147g = fVar.mo35062f().m35147g();
        if (Intrinsics.m30301c(clsM35147g, MediaCodec.class)) {
            j10 = 65536;
        } else if (Intrinsics.m30301c(clsM35147g, SurfaceHolder.class)) {
            j10 = 2048;
        } else {
            j10 = Intrinsics.m30301c(clsM35147g, SurfaceTexture.class) ? 256L : 0L;
        }
        long j11 = j10;
        C5555r1.m25289a("FeatureCombinationQueryImpl", "toConcreteOutputConfiguration: surface containerClass = " + fVar.mo35062f().m35147g() + ", usageFlag = " + j11);
        ImageReader imageReaderNewInstance = ImageReader.newInstance(fVar.mo35062f().m35148h().getWidth(), fVar.mo35062f().m35148h().getHeight(), fVar.mo35062f().m35149i(), 1, j11);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        return new CloseableOutputConfiguration(new OutputConfiguration(imageReaderNewInstance.getSurface()), imageReaderNewInstance);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: w */
    public final CloseableOutputConfiguration m49615w(C8523o3.f fVar) {
        OutputConfiguration outputConfigurationM49589a;
        Class<?> clsM35147g = fVar.mo35062f().m35147g();
        C5555r1.m25289a("FeatureCombinationQueryImpl", "toDeferredOutputConfiguration: surface containerClass = " + fVar.mo35062f().m35147g());
        if (clsM35147g != null) {
            Size sizeM35148h = fVar.mo35062f().m35148h();
            if (sizeM35148h == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            outputConfigurationM49589a = new OutputConfiguration(sizeM35148h, clsM35147g);
        } else {
            C12987c.m49590a();
            outputConfigurationM49589a = C12986b.m49589a(fVar.mo35062f().m35149i(), fVar.mo35062f().m35148h());
        }
        return new CloseableOutputConfiguration(outputConfigurationM49589a, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: x */
    public final String m49616x(C8523o3 c8523o3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sessionParameters=[");
        sb2.append("fpsRange=" + c8523o3.m35014e());
        sb2.append(", previewStabilizationMode=" + c8523o3.m35020l().m34959h());
        sb2.append("], ");
        sb2.append("outputConfigurations=[");
        List<C8523o3.f> listM35017i = c8523o3.m35017i();
        Intrinsics.checkNotNullExpressionValue(listM35017i, "getOutputConfigs(...)");
        int i10 = 0;
        for (Object obj : listM35017i) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C7220p.m30224t();
            }
            C8523o3.f fVar = (C8523o3.f) obj;
            if (i10 != 0) {
                sb2.append(",");
            }
            sb2.append("{format=" + fVar.mo35062f().m35149i() + ", size=" + fVar.mo35062f().m35148h() + ", dynamicRange=" + fVar.mo35058b() + ", class=" + fVar.mo35062f().m35147g() + '}');
            i10 = i11;
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: y.m$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m29992d2 = {"Ly/m$a;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/hardware/camera2/params/OutputConfiguration;", "value", "Landroid/media/ImageReader;", "backingImageReader", "<init>", "(Landroid/hardware/camera2/params/OutputConfiguration;Landroid/media/ImageReader;)V", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/hardware/camera2/params/OutputConfiguration;", "()Landroid/hardware/camera2/params/OutputConfiguration;", "b", "Landroid/media/ImageReader;", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final /* data */ class CloseableOutputConfiguration implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final OutputConfiguration value;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final ImageReader backingImageReader;

        public CloseableOutputConfiguration(@NotNull OutputConfiguration value, @Nullable ImageReader imageReader) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.backingImageReader = imageReader;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final OutputConfiguration getValue() {
            return this.value;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            ImageReader imageReader = this.backingImageReader;
            if (imageReader != null) {
                imageReader.close();
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseableOutputConfiguration)) {
                return false;
            }
            CloseableOutputConfiguration closeableOutputConfiguration = (CloseableOutputConfiguration) other;
            return Intrinsics.m30301c(this.value, closeableOutputConfiguration.value) && Intrinsics.m30301c(this.backingImageReader, closeableOutputConfiguration.backingImageReader);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            ImageReader imageReader = this.backingImageReader;
            return iHashCode + (imageReader == null ? 0 : imageReader.hashCode());
        }

        @NotNull
        public String toString() {
            return "CloseableOutputConfiguration(value=" + this.value + ", backingImageReader=" + this.backingImageReader + ')';
        }

        public /* synthetic */ CloseableOutputConfiguration(OutputConfiguration outputConfiguration, ImageReader imageReader, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(outputConfiguration, (i10 & 2) != 0 ? null : imageReader);
        }
    }
}

package p483un;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import cv.C3470j;
import cv.C3471k;
import cv.EnumC3461a;
import cv.InterfaceC3467g;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import kp.C7329c;
import lu.C7713c;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0950a2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p083dr.C3888c;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p254ks.InterfaceC7375a;
import p261l2.C7418b;
import p571xq.C12928g;
import p599yn.InterfaceC13301a;
import p628zn.EnumC13875a;
import p631zq.C13909a;
import p634zt.C13927a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7246a0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;
import sn.C11047o0;
import sn.C11057t0;
import sn.C11060v;
import vn.C12141f;

/* JADX INFO: renamed from: un.s */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ¼\u00012\u00020\u0001:\u0003IMQBy\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!H\u0086@¢\u0006\u0004\b\"\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020$0!H\u0086@¢\u0006\u0004\b%\u0010#J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020$0!H\u0086@¢\u0006\u0004\b&\u0010#J\r\u0010'\u001a\u00020\u001e¢\u0006\u0004\b'\u0010 J\u0015\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000e¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b-\u0010 J\u0010\u0010.\u001a\u00020\u001eH\u0083@¢\u0006\u0004\b.\u0010#J\u000f\u0010/\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010 J\u001c\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00100\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b4\u0010#J,\u0010<\u001a\u00020;2\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\n\b\u0002\u0010:\u001a\u0004\u0018\u000109H\u0083@¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u0004\u0018\u00010$*\u00020AH\u0002¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010,R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010,R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010,R\u0017\u0010i\u001a\u00020d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010,R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010,R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u0090\u0001\u001a\u0002098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010,R\u0018\u0010\u0097\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010,R\u0018\u0010\u0099\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010,R\u0018\u0010\u009b\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010,R&\u0010\u009f\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020$\u0018\u00010!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001f\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u009e\u0001R#\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010£\u00018\u0006¢\u0006\u000f\n\u0005\by\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010©\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010,R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010°\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u009a\u0001R\u0019\u0010³\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R \u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020A0´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u0010»\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001¨\u0006½\u0001"}, m29992d2 = {"Lun/s;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lun/h0;", "cameraChoice", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "previewView", "Lun/g;", "analyzer", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "isAudioRequired", "Lyn/a;", "cameraStatsManager", "Ler/c;", "sdkFilesManager", "Lzq/a;", "coroutineScopeFactory", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Ldr/c;", "externalEventLogger", "isImageReaderRecorderEnabled", "forceImageReaderRecorder", "<init>", "(Landroid/content/Context;Lun/h0;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Lun/g;Lzn/a;Lks/a;ZLyn/a;Ler/c;Lzq/a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Ldr/c;ZZ)V", BuildConfig.FLAVOR, "r0", "()V", "Lzt/n;", "x0", "(Leu/b;)Ljava/lang/Object;", "Ljava/io/File;", "z0", "o0", "Y", "analyzerEnabled", "q0", "(Z)V", "enable", "Z", "a0", "g0", "j0", "retryOnError", "Lun/g0;", "V", "(ZLeu/b;)Ljava/lang/Object;", "X", "Landroid/hardware/camera2/CameraManager;", "manager", BuildConfig.FLAVOR, "cameraId", "Landroid/os/Handler;", "handler", "Landroid/hardware/camera2/CameraDevice;", "l0", "(Landroid/hardware/camera2/CameraManager;Ljava/lang/String;Landroid/os/Handler;Leu/b;)Ljava/lang/Object;", "Landroid/media/ImageReader;", "h0", "()Landroid/media/ImageReader;", "Landroid/media/Image;", "image", "n0", "(Landroid/media/Image;)V", "p0", "(Landroid/media/Image;)Ljava/io/File;", "a", "Landroid/content/Context;", "b", "Lun/h0;", "b0", "()Lun/h0;", "c", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "d0", "()Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "d", "Lun/g;", "e", "Lzn/a;", "f", "Lks/a;", "g", "h", "Lyn/a;", "i", "Ler/c;", "j", "Lzq/a;", "k", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "l", "Ldr/c;", "m", "n", "Lsn/v;", "o", "Lsn/v;", "c0", "()Lsn/v;", "cameraProperties", "Lav/p0;", "p", "Lav/p0;", "coroutineScope", "q", "Ljava/lang/String;", "r", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "Landroid/hardware/camera2/CameraCharacteristics;", "s", "Landroid/hardware/camera2/CameraCharacteristics;", "characteristics", BuildConfig.FLAVOR, "t", "I", "orientation", "u", "recordAudio", "Lun/r0;", "v", "Lun/r0;", "mediaRecorderWrapper", "Lvn/f;", "w", "Lvn/f;", "imageReaderVideoRecorder", "x", "useImageReaderRecorder", "y", "Landroid/hardware/camera2/CameraDevice;", "camera", "Landroid/os/HandlerThread;", "z", "Landroid/os/HandlerThread;", "cameraThread", "A", "Landroid/os/Handler;", "cameraHandler", "B", "Lun/g0;", "session", "C", "recordingStarted", "D", "isAnalyzerEnabled", "E", "isImageCaptureRequested", "F", "isPreviewSurfaceAvailable", "Ldv/c0;", "G", "Ldv/c0;", "imageCaptureResult", "Lun/s$d;", "H", "_state", "Ldv/p0;", "Ldv/p0;", "e0", "()Ldv/p0;", "state", "J", "isPreviewStarted", "Landroid/view/SurfaceHolder$Callback;", "K", "Landroid/view/SurfaceHolder$Callback;", "surfaceHolderCallback", BuildConfig.FLAVOR, "L", "analysisSizeScaling", "M", "Landroid/media/ImageReader;", "imageReader", "Lcv/g;", "N", "Lcv/g;", "imageProcessingChannel", "Landroid/os/ConditionVariable;", "O", "Landroid/os/ConditionVariable;", "processImageHaltedCv", "P", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11833s {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Handler cameraHandler;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    public C11810g0 session;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public volatile boolean recordingStarted;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public volatile boolean isAnalyzerEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public volatile boolean isImageCaptureRequested;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public volatile boolean isPreviewSurfaceAvailable;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<C13946n<File>> imageCaptureResult;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<d> _state;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3937p0<d> state;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public boolean isPreviewStarted;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @Nullable
    public SurfaceHolder.Callback surfaceHolderCallback;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public float analysisSizeScaling;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    public ImageReader imageReader;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3467g<Image> imageProcessingChannel;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    public ConditionVariable processImageHaltedCv;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11812h0 cameraChoice;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Camera2PreviewView previewView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11809g analyzer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC13875a videoCaptureMethod;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7375a webRtcManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isAudioRequired;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C13909a coroutineScopeFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final boolean isImageReaderRecorderEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean forceImageReaderRecorder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C11060v cameraProperties;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String cameraId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final CameraManager cameraManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final CameraCharacteristics characteristics;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int orientation;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final boolean recordAudio;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C11832r0 mediaRecorderWrapper;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final C12141f imageReaderVideoRecorder;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean useImageReaderRecorder;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    public CameraDevice camera;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final HandlerThread cameraThread;

    /* JADX INFO: renamed from: un.s$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$1", m26366f = "Camera2Manager.kt", m26367l = {183}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43370t;

        /* JADX INFO: renamed from: un.s$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14241a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11833s f43372a;

            public C14241a(C11833s c11833s) {
                this.f43372a = c11833s;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(Image image, InterfaceC4681b<? super Unit> interfaceC4681b) throws Exception {
                this.f43372a.m45800n0(image);
                return Unit.f28062a;
            }
        }

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43370t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19986H = C3924j.m19986H(C11833s.this.imageProcessingChannel);
                C14241a c14241a = new C14241a(C11833s.this);
                this.f43370t = 1;
                if (interfaceC3920hM19986H.collect(c14241a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.s$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\n\u000bB\t\b\u0014¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0014\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0003\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m29992d2 = {"Lun/s$c;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "cause", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "b", "a", "Lun/s$c$a;", "Lun/s$c$b;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c extends Exception {

        /* JADX INFO: renamed from: un.s$c$a */
        @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lun/s$c$a;", "Lun/s$c;", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends c {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String message, @NotNull Throwable cause) {
                super(message, cause, null);
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(cause, "cause");
            }
        }

        /* JADX INFO: renamed from: un.s$c$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lun/s$c$b;", "Lun/s$c;", "<init>", "()V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends c {
            public b() {
                super(null);
            }
        }

        public /* synthetic */ c(String str, Throwable th2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, th2);
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }

        public c(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* JADX INFO: renamed from: un.s$d */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lun/s$d;", BuildConfig.FLAVOR, "a", "d", "b", "c", "Lun/s$d$a;", "Lun/s$d$b;", "Lun/s$d$c;", "Lun/s$d$d;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d {

        /* JADX INFO: renamed from: un.s$d$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lun/s$d$a;", "Lun/s$d;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements d {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f43373a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1835001754;
            }

            @NotNull
            public String toString() {
                return "Created";
            }
        }

        /* JADX INFO: renamed from: un.s$d$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lun/s$d$b;", "Lun/s$d;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b implements d {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f43374a = new b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1111701481;
            }

            @NotNull
            public String toString() {
                return "Destroyed";
            }
        }

        /* JADX INFO: renamed from: un.s$d$c, reason: from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lun/s$d$c;", "Lun/s$d;", "Lun/s$c;", "error", "<init>", "(Lun/s$c;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lun/s$c;", "()Lun/s$c;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final c error;

            public Error(@NotNull c error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final c getError() {
                return this.error;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.error, ((Error) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ")";
            }
        }

        /* JADX INFO: renamed from: un.s$d$d, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lun/s$d$d;", "Lun/s$d;", BuildConfig.FLAVOR, "firstFrameReceived", "<init>", "(Z)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Started implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean firstFrameReceived;

            public Started(boolean z10) {
                this.firstFrameReceived = z10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getFirstFrameReceived() {
                return this.firstFrameReceived;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Started) && this.firstFrameReceived == ((Started) other).firstFrameReceived;
            }

            public int hashCode() {
                return Boolean.hashCode(this.firstFrameReceived);
            }

            @NotNull
            public String toString() {
                return "Started(firstFrameReceived=" + this.firstFrameReceived + ")";
            }
        }
    }

    /* JADX INFO: renamed from: un.s$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lun/g0;", "<anonymous>", "(Lav/p0;)Lun/g0;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$createCameraCaptureSession$2", m26366f = "Camera2Manager.kt", m26367l = {317, 335, 372}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C11810g0>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f43377t;

        /* JADX INFO: renamed from: u */
        public Object f43378u;

        /* JADX INFO: renamed from: v */
        public Object f43379v;

        /* JADX INFO: renamed from: w */
        public int f43380w;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ boolean f43382y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f43382y = z10;
        }

        /* JADX INFO: renamed from: q */
        public static final Unit m45812q(C11833s c11833s) {
            Object value = c11833s._state.getValue();
            d.Started started = value instanceof d.Started ? (d.Started) value : null;
            if (started != null && !started.getFirstFrameReceived()) {
                c11833s._state.setValue(new d.Started(true));
            }
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: r */
        public static final String m45813r(C11833s c11833s, Exception exc) {
            return "createCaptureSession failed on first attempt for choice " + c11833s.getCameraChoice() + " (videoCaptureMethod=" + c11833s.videoCaptureMethod + "): " + exc + ". Retrying.";
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new e(this.f43382y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C11810g0> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0083  */
        /* JADX WARN: Code duplicated, block: B:34:0x0103  */
        /* JADX WARN: Code duplicated, block: B:45:0x0134  */
        /* JADX WARN: Code duplicated, block: B:47:0x013e  */
        /* JADX WARN: Code duplicated, block: B:55:0x017c  */
        /* JADX WARN: Code duplicated, block: B:56:0x017d  */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0176, code lost:
        
            if (r15 == r1) goto L52;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            C11833s c11833s;
            CameraDevice cameraDevice;
            List<? extends Surface> listM30220p;
            e eVar;
            final Exception exc;
            List<? extends Surface> list;
            CameraDevice cameraDevice2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43380w;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C11833s.this.camera == null) {
                    c11833s = C11833s.this;
                    CameraManager cameraManager = c11833s.cameraManager;
                    String id2 = C11833s.this.getCameraChoice().getId();
                    Handler handler = C11833s.this.cameraHandler;
                    this.f43377t = c11833s;
                    this.f43380w = 1;
                    obj = c11833s.m45799l0(cameraManager, id2, handler, this);
                    if (obj == objM24843e) {
                    }
                } else {
                    cameraDevice = C11833s.this.camera;
                    if (cameraDevice != null) {
                        throw new IllegalStateException("Unable to open camera");
                    }
                    listM30220p = C7220p.m30220p(C11833s.this.getPreviewView().getHolder().getSurface(), C11833s.this.imageReader.getSurface());
                    if (C11833s.this.videoCaptureMethod == EnumC13875a.Upload && !C11833s.this.useImageReaderRecorder) {
                        C11833s.this.mediaRecorderWrapper.m45722m();
                        listM30220p.add(C11833s.this.mediaRecorderWrapper.m45718i());
                    }
                    try {
                        C11810g0.Companion aVar = C11810g0.INSTANCE;
                        C11812h0 cameraChoice = C11833s.this.getCameraChoice();
                        CameraCharacteristics cameraCharacteristics = C11833s.this.characteristics;
                        Handler handler2 = C11833s.this.cameraHandler;
                        final C11833s c11833s2 = C11833s.this;
                        Function0<Unit> function0 = new Function0() { // from class: un.t
                            @Override // p638kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C11833s.e.m45812q(c11833s2);
                            }
                        };
                        C13909a c13909a = C11833s.this.coroutineScopeFactory;
                        this.f43377t = C6015l.m26378a(cameraDevice);
                        this.f43378u = C6015l.m26378a(listM30220p);
                        this.f43380w = 2;
                        eVar = this;
                        try {
                            obj = aVar.m45689a(cameraChoice, cameraCharacteristics, listM30220p, cameraDevice, handler2, function0, c13909a, eVar);
                            if (obj != objM24843e) {
                                list = listM30220p;
                                cameraDevice2 = cameraDevice;
                                C11833s.this.session = (C11810g0) obj;
                                return (C11810g0) obj;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            list = listM30220p;
                            cameraDevice2 = cameraDevice;
                            TrackingEventsLogger trackingEventsLogger = C11833s.this.trackingEventsLogger;
                            final C11833s c11833s3 = C11833s.this;
                            TrackingEventsLogger.logDebugLogEvent$default(trackingEventsLogger, "camera", new Function0() { // from class: un.u
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C11833s.e.m45813r(c11833s3, exc);
                                }
                            }, false, 4, null);
                            if (!eVar.f43382y) {
                                throw exc;
                            }
                            if (C11833s.this.videoCaptureMethod == EnumC13875a.Upload) {
                                C11833s.this.useImageReaderRecorder = true;
                            }
                            C11833s.this.analysisSizeScaling = 1.0f;
                            C11833s c11833s4 = C11833s.this;
                            c11833s4.imageReader = c11833s4.m45797h0();
                            C11833s c11833s5 = C11833s.this;
                            eVar.f43377t = C6015l.m26378a(cameraDevice2);
                            eVar.f43378u = C6015l.m26378a(list);
                            eVar.f43379v = C6015l.m26378a(exc);
                            eVar.f43380w = 3;
                            obj = c11833s5.m45787V(false, this);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        eVar = this;
                    }
                }
                return objM24843e;
            }
            if (i10 == 1) {
                c11833s = (C11833s) this.f43377t;
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return (C11810g0) obj;
                }
                list = (List) this.f43378u;
                cameraDevice2 = (CameraDevice) this.f43377t;
                try {
                    C13947o.m52701b(obj);
                    eVar = this;
                    try {
                        C11833s.this.session = (C11810g0) obj;
                        return (C11810g0) obj;
                    } catch (Exception e12) {
                        exc = e12;
                        TrackingEventsLogger trackingEventsLogger2 = C11833s.this.trackingEventsLogger;
                        final C11833s c11833s6 = C11833s.this;
                        TrackingEventsLogger.logDebugLogEvent$default(trackingEventsLogger2, "camera", new Function0() { // from class: un.u
                            @Override // p638kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C11833s.e.m45813r(c11833s6, exc);
                            }
                        }, false, 4, null);
                        if (!eVar.f43382y) {
                            throw exc;
                        }
                        if (C11833s.this.videoCaptureMethod == EnumC13875a.Upload && C11833s.this.isImageReaderRecorderEnabled) {
                            C11833s.this.useImageReaderRecorder = true;
                        }
                        C11833s.this.analysisSizeScaling = 1.0f;
                        C11833s c11833s7 = C11833s.this;
                        c11833s7.imageReader = c11833s7.m45797h0();
                        C11833s c11833s8 = C11833s.this;
                        eVar.f43377t = C6015l.m26378a(cameraDevice2);
                        eVar.f43378u = C6015l.m26378a(list);
                        eVar.f43379v = C6015l.m26378a(exc);
                        eVar.f43380w = 3;
                        obj = c11833s8.m45787V(false, this);
                    }
                } catch (Exception e13) {
                    exc = e13;
                    eVar = this;
                    TrackingEventsLogger trackingEventsLogger3 = C11833s.this.trackingEventsLogger;
                    final C11833s c11833s9 = C11833s.this;
                    TrackingEventsLogger.logDebugLogEvent$default(trackingEventsLogger3, "camera", new Function0() { // from class: un.u
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C11833s.e.m45813r(c11833s9, exc);
                        }
                    }, false, 4, null);
                    if (!eVar.f43382y) {
                        throw exc;
                    }
                    if (C11833s.this.videoCaptureMethod == EnumC13875a.Upload) {
                        C11833s.this.useImageReaderRecorder = true;
                    }
                    C11833s.this.analysisSizeScaling = 1.0f;
                    C11833s c11833s10 = C11833s.this;
                    c11833s10.imageReader = c11833s10.m45797h0();
                    C11833s c11833s11 = C11833s.this;
                    eVar.f43377t = C6015l.m26378a(cameraDevice2);
                    eVar.f43378u = C6015l.m26378a(list);
                    eVar.f43379v = C6015l.m26378a(exc);
                    eVar.f43380w = 3;
                    obj = c11833s11.m45787V(false, this);
                }
            }
            c11833s.camera = (CameraDevice) obj;
            cameraDevice = C11833s.this.camera;
            if (cameraDevice != null) {
                throw new IllegalStateException("Unable to open camera");
            }
            listM30220p = C7220p.m30220p(C11833s.this.getPreviewView().getHolder().getSurface(), C11833s.this.imageReader.getSurface());
            if (C11833s.this.videoCaptureMethod == EnumC13875a.Upload) {
                C11833s.this.mediaRecorderWrapper.m45722m();
                listM30220p.add(C11833s.this.mediaRecorderWrapper.m45718i());
            }
            C11810g0.Companion aVar2 = C11810g0.INSTANCE;
            C11812h0 cameraChoice2 = C11833s.this.getCameraChoice();
            CameraCharacteristics cameraCharacteristics2 = C11833s.this.characteristics;
            Handler handler3 = C11833s.this.cameraHandler;
            final C11833s c11833s12 = C11833s.this;
            Function0<Unit> function1 = new Function0() { // from class: un.t
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.e.m45812q(c11833s12);
                }
            };
            C13909a c13909a2 = C11833s.this.coroutineScopeFactory;
            this.f43377t = C6015l.m26378a(cameraDevice);
            this.f43378u = C6015l.m26378a(listM30220p);
            this.f43380w = 2;
            eVar = this;
            obj = aVar2.m45689a(cameraChoice2, cameraCharacteristics2, listM30220p, cameraDevice, handler3, function1, c13909a2, eVar);
            if (obj != objM24843e) {
                list = listM30220p;
                cameraDevice2 = cameraDevice;
                C11833s.this.session = (C11810g0) obj;
                return (C11810g0) obj;
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: un.s$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$destroy$2", m26366f = "Camera2Manager.kt", m26367l = {499}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43383t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43383t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Object value = C11833s.this._state.getValue();
                d.b bVar = d.b.f43374a;
                if (Intrinsics.m30301c(value, bVar)) {
                    return Unit.f28062a;
                }
                C11833s.this._state.setValue(bVar);
                C11833s.this.getPreviewView().getHolder().removeCallback(C11833s.this.surfaceHolderCallback);
                C11833s.this.processImageHaltedCv.block(2000L);
                C11832r0 c11832r0 = C11833s.this.mediaRecorderWrapper;
                this.f43383t = 1;
                if (c11832r0.m45717h(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C11833s.this.imageReaderVideoRecorder.m46786i();
            C11833s.this.imageReader.close();
            C11810g0 c11810g0 = C11833s.this.session;
            if (c11810g0 != null) {
                c11810g0.m45681f();
            }
            C11833s.this.session = null;
            CameraDevice cameraDevice = C11833s.this.camera;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
            C11833s.this.camera = null;
            C11833s.this.cameraStatsManager.mo50818c();
            C1025q0.m5916f(C11833s.this.coroutineScope, null, 1, null);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.s$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$destroyAsync$1", m26366f = "Camera2Manager.kt", m26367l = {481}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43385t;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new g(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43385t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11833s c11833s = C11833s.this;
                this.f43385t = 1;
                if (c11833s.m45788X(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.s$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$initializeCamera$2", m26366f = "Camera2Manager.kt", m26367l = {293}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43387t;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new h(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43387t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11833s c11833s = C11833s.this;
                this.f43387t = 1;
                obj = C11833s.m45750W(c11833s, false, this, 1, null);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C11810g0 c11810g0 = (C11810g0) obj;
            if (c11810g0 != null && C11833s.this.useImageReaderRecorder) {
                C11833s.this.m45798j0();
            }
            if (c11810g0 != null) {
                C13946n.m52690a(c11810g0.m45688m());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.s$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager", m26366f = "Camera2Manager.kt", m26367l = {760, 583}, m26368m = "openCamera")
    public static final class i extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f43390B;

        /* JADX INFO: renamed from: t */
        public Object f43391t;

        /* JADX INFO: renamed from: u */
        public Object f43392u;

        /* JADX INFO: renamed from: v */
        public Object f43393v;

        /* JADX INFO: renamed from: w */
        public Object f43394w;

        /* JADX INFO: renamed from: x */
        public Object f43395x;

        /* JADX INFO: renamed from: y */
        public int f43396y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f43397z;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43397z = obj;
            this.f43390B |= Integer.MIN_VALUE;
            return C11833s.this.m45799l0(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: un.s$j */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"un/s$j", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "Landroid/hardware/camera2/CameraDevice;", "device", BuildConfig.FLAVOR, "onOpened", "(Landroid/hardware/camera2/CameraDevice;)V", "onDisconnected", BuildConfig.FLAVOR, "error", "onError", "(Landroid/hardware/camera2/CameraDevice;I)V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<CameraDevice> f43398a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11833s f43399b;

        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC1012n<? super CameraDevice> interfaceC1012n, C11833s c11833s) {
            this.f43398a = interfaceC1012n;
            this.f43399b = c11833s;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            this.f43399b.camera = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice device, int error) {
            Intrinsics.checkNotNullParameter(device, "device");
            try {
                device.close();
            } catch (Exception unused) {
            }
            if (this.f43398a.mo5839b()) {
                InterfaceC1012n<CameraDevice> interfaceC1012n = this.f43398a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(new C11820l0(error))));
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            this.f43398a.resumeWith(C13946n.m52691b(device));
        }
    }

    /* JADX INFO: renamed from: un.s$k */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager", m26366f = "Camera2Manager.kt", m26367l = {459}, m26368m = "requestImageCapture-IoAF18A")
    public static final class k extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f43400t;

        /* JADX INFO: renamed from: v */
        public int f43402v;

        public k(InterfaceC4681b<? super k> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43400t = obj;
            this.f43402v |= Integer.MIN_VALUE;
            Object objM45801o0 = C11833s.this.m45801o0(this);
            return objM45801o0 == C5447c.m24843e() ? objM45801o0 : C13946n.m52690a(objM45801o0);
        }
    }

    /* JADX INFO: renamed from: un.s$l */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", "Ljava/io/File;", "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$requestImageCapture$2", m26366f = "Camera2Manager.kt", m26367l = {471}, m26368m = "invokeSuspend")
    public static final class l extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends File>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43403t;

        public l(InterfaceC4681b<? super l> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new l(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
            return ((l) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43403t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C11833s.this.isImageCaptureRequested) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    return C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(new C11826o0())));
                }
                C11833s.this.imageCaptureResult.setValue(null);
                C11833s.this.isImageCaptureRequested = true;
                InterfaceC3920h interfaceC3920hM20018s = C3924j.m20018s(C11833s.this.imageCaptureResult);
                this.f43403t = 1;
                obj = C3924j.m20019t(interfaceC3920hM20018s, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            Object value = ((C13946n) obj).getValue();
            C11833s.this.isImageCaptureRequested = false;
            return C13946n.m52690a(value);
        }
    }

    /* JADX INFO: renamed from: un.s$m */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m29992d2 = {"un/s$m", "Landroid/view/SurfaceHolder$Callback;", "Landroid/view/SurfaceHolder;", "holder", BuildConfig.FLAVOR, "surfaceDestroyed", "(Landroid/view/SurfaceHolder;)V", BuildConfig.FLAVOR, "format", "width", "height", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceCreated", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class m implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: un.s$m$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$start$2$surfaceCreated$1$1", m26366f = "Camera2Manager.kt", m26367l = {265}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f43406t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C11833s f43407u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C11833s c11833s, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f43407u = c11833s;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f43407u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f43406t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11833s c11833s = this.f43407u;
                    this.f43406t = 1;
                    if (C11833s.m45774s0(c11833s, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: un.s$m$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$start$2$surfaceDestroyed$1", m26366f = "Camera2Manager.kt", m26367l = {243}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f43408t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C11833s f43409u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C11833s c11833s, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f43409u = c11833s;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f43409u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f43408t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C11833s c11833s = this.f43409u;
                    this.f43408t = 1;
                    if (c11833s.m45788X(this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
        }

        public m() {
        }

        /* JADX INFO: renamed from: b */
        public static final void m45815b(C11833s c11833s) {
            C0997k.m5804d(c11833s.coroutineScope, null, null, new a(c11833s, null), 3, null);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            C11833s.this.isPreviewSurfaceAvailable = true;
            C11833s.this.getPreviewView().m16610b(C11833s.this.getCameraChoice().getSize().getWidth(), C11833s.this.getCameraChoice().getSize().getHeight(), C11833s.this.orientation);
            Camera2PreviewView previewView = C11833s.this.getPreviewView();
            final C11833s c11833s = C11833s.this;
            previewView.post(new Runnable() { // from class: un.v
                @Override // java.lang.Runnable
                public final void run() {
                    C11833s.m.m45815b(c11833s);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            C11833s.this.isPreviewSurfaceAvailable = false;
            C0997k.m5804d(C11833s.this.coroutineScope, null, null, new b(C11833s.this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: un.s$n */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$start$3$1", m26366f = "Camera2Manager.kt", m26367l = {274}, m26368m = "invokeSuspend")
    public static final class n extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43410t;

        public n(InterfaceC4681b<? super n> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new n(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((n) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43410t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11833s c11833s = C11833s.this;
                this.f43410t = 1;
                if (C11833s.m45774s0(c11833s, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: un.s$o */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager", m26366f = "Camera2Manager.kt", m26367l = {218}, m26368m = "start$initializeCameraAndSetState")
    public static final class o extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f43412t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f43413u;

        /* JADX INFO: renamed from: v */
        public int f43414v;

        public o(InterfaceC4681b<? super o> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43413u = obj;
            this.f43414v |= Integer.MIN_VALUE;
            return C11833s.m45774s0(null, this);
        }
    }

    /* JADX INFO: renamed from: un.s$p */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager", m26366f = "Camera2Manager.kt", m26367l = {385, HttpStatusCode.UNAUTHORIZED_401}, m26368m = "startVideo-IoAF18A")
    public static final class p extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f43415t;

        /* JADX INFO: renamed from: u */
        public int f43416u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f43417v;

        /* JADX INFO: renamed from: x */
        public int f43419x;

        public p(InterfaceC4681b<? super p> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43417v = obj;
            this.f43419x |= Integer.MIN_VALUE;
            Object objM45805x0 = C11833s.this.m45805x0(this);
            return objM45805x0 == C5447c.m24843e() ? objM45805x0 : C13946n.m52690a(objM45805x0);
        }
    }

    /* JADX INFO: renamed from: un.s$q */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$startVideo$2$startResult$1", m26366f = "Camera2Manager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class q extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43420t;

        public q(InterfaceC4681b<? super q> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new q(interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
            return ((q) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f43420t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C13946n.m52690a(C11833s.this.imageReaderVideoRecorder.m46792o());
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Unit>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<Unit>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: un.s$r */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager", m26366f = "Camera2Manager.kt", m26367l = {421, 449}, m26368m = "stopVideo-IoAF18A")
    public static final class r extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f43422t;

        /* JADX INFO: renamed from: v */
        public int f43424v;

        public r(InterfaceC4681b<? super r> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43422t = obj;
            this.f43424v |= Integer.MIN_VALUE;
            Object objM45806z0 = C11833s.this.m45806z0(this);
            return objM45806z0 == C5447c.m24843e() ? objM45806z0 : C13946n.m52690a(objM45806z0);
        }
    }

    /* JADX INFO: renamed from: un.s$s */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lvn/f$e;", "<anonymous>", "(Lav/p0;)Lvn/f$e;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.camera2.Camera2Manager$stopVideo$recording$result$1", m26366f = "Camera2Manager.kt", m26367l = {HttpStatusCode.UNPROCESSABLE_ENTITY_422}, m26368m = "invokeSuspend")
    public static final class s extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C12141f.e>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43425t;

        public s(InterfaceC4681b<? super s> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        /* JADX INFO: renamed from: p */
        public static final C12141f.e m45817p(C11833s c11833s) {
            return c11833s.imageReaderVideoRecorder.m46793s();
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11833s.this.new s(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C12141f.e> interfaceC4681b) {
            return ((s) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43425t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            final C11833s c11833s = C11833s.this;
            Function0 function0 = new Function0() { // from class: un.w
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.s.m45817p(c11833s);
                }
            };
            this.f43425t = 1;
            Object objM5581c = C0950a2.m5581c(null, function0, this, 1, null);
            return objM5581c == objM24843e ? objM24843e : objM5581c;
        }
    }

    public C11833s(@NotNull Context context, @NotNull C11812h0 cameraChoice, @NotNull Camera2PreviewView previewView, @NotNull InterfaceC11809g analyzer, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z10, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C4468c sdkFilesManager, @NotNull C13909a coroutineScopeFactory, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C3888c externalEventLogger, boolean z11, boolean z12) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraChoice, "cameraChoice");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(analyzer, "analyzer");
        Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(coroutineScopeFactory, "coroutineScopeFactory");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        this.context = context;
        this.cameraChoice = cameraChoice;
        this.previewView = previewView;
        this.analyzer = analyzer;
        this.videoCaptureMethod = videoCaptureMethod;
        this.webRtcManager = interfaceC7375a;
        this.isAudioRequired = z10;
        this.cameraStatsManager = cameraStatsManager;
        this.sdkFilesManager = sdkFilesManager;
        this.coroutineScopeFactory = coroutineScopeFactory;
        this.trackingEventsLogger = trackingEventsLogger;
        this.externalEventLogger = externalEventLogger;
        this.isImageReaderRecorderEnabled = z11;
        this.forceImageReaderRecorder = z12;
        this.cameraProperties = cameraChoice.getCameraProperties();
        InterfaceC1021p0 interfaceC1021p0M52606a = coroutineScopeFactory.m52606a();
        this.coroutineScope = interfaceC1021p0M52606a;
        String id2 = cameraChoice.getId();
        this.cameraId = id2;
        Object systemService = context.getSystemService("camera");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        this.cameraManager = cameraManager;
        CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(id2);
        Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
        this.characteristics = cameraCharacteristics;
        Object obj = cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int iIntValue = ((Number) obj).intValue();
        this.orientation = iIntValue;
        boolean z13 = z10 && C12928g.m49501f(context);
        this.recordAudio = z13;
        Object upper = cameraChoice.m45696g().getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
        this.mediaRecorderWrapper = new C11832r0(context, cameraChoice, ((Number) upper).intValue(), iIntValue, z13);
        int width = cameraChoice.getSize().getWidth();
        int height = cameraChoice.getSize().getHeight();
        Object upper2 = cameraChoice.m45696g().getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
        this.imageReaderVideoRecorder = new C12141f(width, height, ((Number) upper2).intValue(), iIntValue, z13, sdkFilesManager);
        this.useImageReaderRecorder = z12;
        HandlerThread handlerThread = new HandlerThread("CameraThread");
        handlerThread.start();
        this.cameraThread = handlerThread;
        this.cameraHandler = new Handler(handlerThread.getLooper());
        this.isAnalyzerEnabled = true;
        this.imageCaptureResult = C3941r0.m20075a(null);
        InterfaceC3911c0<d> interfaceC3911c0M20075a = C3941r0.m20075a(d.a.f43373a);
        this._state = interfaceC3911c0M20075a;
        this.state = interfaceC3911c0M20075a;
        this.analysisSizeScaling = 1.0f;
        this.imageReader = m45797h0();
        this.imageProcessingChannel = C3470j.m18499a(1, EnumC3461a.DROP_OLDEST, new Function1() { // from class: un.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C11833s.m45757f0((Image) obj2);
            }
        });
        this.processImageHaltedCv = new ConditionVariable();
        C0997k.m5804d(interfaceC1021p0M52606a, null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: A0 */
    public static final String m45728A0(Throwable th2) {
        return "stopVideo failed due to reason " + C7252d0.m30323b(th2.getClass()).mo30347f() + ": " + C7297c0.m30545z1(C13927a.m52661b(th2), 4000);
    }

    /* JADX INFO: renamed from: B0 */
    public static final String m45730B0(Throwable th2) {
        return "stopVideo warning - audio failed to record due to " + C7252d0.m30323b(th2.getClass()).mo30347f() + ": " + C7297c0.m30545z1(C13927a.m52661b(th2), 4000);
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ Object m45750W(C11833s c11833s, boolean z10, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return c11833s.m45787V(z10, interfaceC4681b);
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m45757f0(Image it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.close();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m45761i0(C11833s c11833s, ImageReader imageReader) {
        InterfaceC7375a interfaceC7375a;
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        int rotation = c11833s.cameraChoice.getRotation();
        if (c11833s.videoCaptureMethod == EnumC13875a.Stream && (interfaceC7375a = c11833s.webRtcManager) != null) {
            interfaceC7375a.m30841c(imageAcquireNextImage, rotation);
        }
        if (imageAcquireNextImage != null) {
            if (c11833s.useImageReaderRecorder && c11833s.recordingStarted) {
                c11833s.imageReaderVideoRecorder.m46789l(imageAcquireNextImage);
            }
            Object objMo18441v = c11833s.imageProcessingChannel.mo18441v(imageAcquireNextImage);
            if (objMo18441v instanceof C3471k.c) {
                C3471k.m18505e(objMo18441v);
                imageAcquireNextImage.close();
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final String m45764k0() {
        return "Unable to setup camera with 3 streams. Falling back to 2 streams instead.";
    }

    /* JADX INFO: renamed from: m0 */
    public static final String m45767m0(boolean z10, C7246a0 c7246a0, String str, C11820l0 c11820l0) {
        boolean z11 = !z10 || c7246a0.f28152a > 2;
        return "openCamera error for camera " + str + ": code=" + c11820l0.getErrorCode() + " (" + C11806e0.m45669b(c11820l0.getErrorCode()) + "), attempt=" + (c7246a0.f28152a + 1) + ", retriable=" + z10 + ", exhaustedAllRetries=" + z11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s0 */
    public static final Object m45774s0(final C11833s c11833s, InterfaceC4681b<? super Unit> interfaceC4681b) {
        o oVar;
        if (interfaceC4681b instanceof o) {
            oVar = (o) interfaceC4681b;
            int i10 = oVar.f43414v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f43414v = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(interfaceC4681b);
            }
        } else {
            oVar = new o(interfaceC4681b);
        }
        Object obj = oVar.f43413u;
        Object objM24843e = C5447c.m24843e();
        int i11 = oVar.f43414v;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                oVar.f43412t = c11833s;
                oVar.f43414v = 1;
                if (c11833s.m45796g0(oVar) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11833s = (C11833s) oVar.f43412t;
                C13947o.m52701b(obj);
            }
            TrackingEventsLogger.logDebugLogEvent$default(c11833s.trackingEventsLogger, "camera", new Function0() { // from class: un.p
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.m45776t0(this.f43299a);
                }
            }, false, 4, null);
            c11833s._state.setValue(new d.Started(false));
        } catch (Exception e10) {
            TrackingEventsLogger.logDebugLogEvent$default(c11833s.trackingEventsLogger, "camera", new Function0() { // from class: un.q
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.m45778u0(this.f43300a, e10);
                }
            }, false, 4, null);
            c11833s._state.setValue(new d.Error(new c.a("Unable to initialize Camera2 classes", e10)));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final String m45776t0(C11833s c11833s) {
        return "initializeCamera succeeded for choice " + c11833s.cameraChoice;
    }

    /* JADX INFO: renamed from: u0 */
    public static final String m45778u0(C11833s c11833s, Exception exc) {
        return "initializeCamera failed for choice " + c11833s.cameraChoice + ": " + C7297c0.m30545z1(C13927a.m52661b(exc), 4000);
    }

    /* JADX INFO: renamed from: v0 */
    public static final String m45780v0(C11833s c11833s, boolean z10) {
        return "Camera not started for choice " + c11833s.cameraChoice + ": missing permission (audioPermissionMissing=" + z10 + ")";
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m45782w0(C11833s c11833s) {
        if (c11833s.isPreviewSurfaceAvailable) {
            C0997k.m5804d(c11833s.coroutineScope, null, null, c11833s.new n(null), 3, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final String m45785y0(Throwable th2) {
        return "startVideo failed due to reason " + C7252d0.m30323b(th2.getClass()).mo30347f() + ": " + C7297c0.m30545z1(C13927a.m52661b(th2), 4000);
    }

    /* JADX INFO: renamed from: V */
    public final Object m45787V(boolean z10, InterfaceC4681b<? super C11810g0> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5663c(), new e(z10, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: X */
    public final Object m45788X(InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(C0979g1.m5661a(), new f(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public final void m45789Y() {
        C0997k.m5804d(this.coroutineScope, null, null, new g(null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m45790Z(boolean enable) {
        C11810g0 c11810g0 = this.session;
        if (c11810g0 != null) {
            c11810g0.m45685j(enable);
            C13946n.m52690a(c11810g0.m45688m());
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m45791a0() {
        C11810g0 c11810g0 = this.session;
        if (c11810g0 != null) {
            c11810g0.m45686k(this.cameraChoice.getSize().getWidth() / 2, this.cameraChoice.getSize().getHeight() / 2, new Size((int) (((double) this.cameraChoice.getSize().getWidth()) * 0.15d), (int) (((double) this.cameraChoice.getSize().getHeight()) * 0.15d)), 5000L);
            C13946n.m52690a(c11810g0.m45688m());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b0, reason: from getter */
    public final C11812h0 getCameraChoice() {
        return this.cameraChoice;
    }

    @NotNull
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final C11060v getCameraProperties() {
        return this.cameraProperties;
    }

    @NotNull
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final Camera2PreviewView getPreviewView() {
        return this.previewView;
    }

    @NotNull
    /* JADX INFO: renamed from: e0 */
    public final InterfaceC3937p0<d> m45795e0() {
        return this.state;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: g0 */
    public final Object m45796g0(InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(C0979g1.m5663c(), new h(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public final ImageReader m45797h0() {
        ImageReader imageReaderNewInstance = ImageReader.newInstance((int) (this.cameraChoice.getSize().getWidth() * this.analysisSizeScaling), (int) (this.cameraChoice.getSize().getHeight() * this.analysisSizeScaling), 35, 3);
        imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: un.k
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                C11833s.m45761i0(this.f43283a, imageReader);
            }
        }, this.cameraHandler);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "also(...)");
        return imageReaderNewInstance;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m45798j0() {
        TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.r
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11833s.m45764k0();
            }
        }, false, 4, null);
        this.externalEventLogger.m19865b(C7329c.f28341a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:12|13|49|22|(1:24)|(1:30)|44) */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7 A[Catch: l0 -> 0x00ab, TRY_LEAVE, TryCatch #1 {l0 -> 0x00ab, blocks: (B:22:0x007a, B:24:0x00a7), top: B:49:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ab, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        r18 = r10;
        r10 = r2;
        r2 = r9;
        r9 = r4;
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0101, code lost:
    
        if (p019av.C1061z0.m5964b(((long) r12) * 2000, r2) == r3) goto L44;
     */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0101 -> B:13:0x0044). Please report as a decompilation issue!!! */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45799l0(CameraManager cameraManager, String str, Handler handler, InterfaceC4681b<? super CameraDevice> interfaceC4681b) throws CameraAccessException {
        i iVar;
        String str2;
        Handler handler2;
        C7246a0 c7246a0;
        i iVar2;
        CameraManager cameraManager2;
        CameraManager cameraManager3;
        final String str3;
        final C7246a0 c7246a1;
        final ?? r11;
        int i10;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i11 = iVar.f43390B;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f43390B = i11 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC4681b);
            }
        } else {
            iVar = new i(interfaceC4681b);
        }
        Object objM5908y = iVar.f43397z;
        Object objM24843e = C5447c.m24843e();
        int i12 = iVar.f43390B;
        if (i12 == 0) {
            C13947o.m52701b(objM5908y);
            str2 = str;
            handler2 = handler;
            c7246a0 = new C7246a0();
            iVar2 = iVar;
            cameraManager2 = cameraManager;
            iVar2.f43391t = cameraManager2;
            iVar2.f43392u = str2;
            iVar2.f43393v = handler2;
            iVar2.f43394w = c7246a0;
            iVar2.f43395x = null;
            iVar2.f43396y = 0;
            iVar2.f43390B = 1;
            C1020p c1020p = new C1020p(C5446b.m24841c(iVar2), 1);
            c1020p.m5884G();
            cameraManager2.openCamera(str2, new j(c1020p, this), handler2);
            objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(iVar2);
            }
            if (objM5908y != objM24843e) {
                C7246a0 c7246a2 = c7246a0;
                cameraManager3 = cameraManager2;
                iVar = iVar2;
                str3 = str2;
                c7246a1 = c7246a2;
            }
            return objM24843e;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7246a1 = (C7246a0) iVar.f43394w;
            handler2 = (Handler) iVar.f43393v;
            str3 = (String) iVar.f43392u;
            cameraManager3 = (CameraManager) iVar.f43391t;
            C13947o.m52701b(objM5908y);
            String str4 = str3;
            iVar2 = iVar;
            cameraManager2 = cameraManager3;
            c7246a0 = c7246a1;
            str2 = str4;
            iVar2.f43391t = cameraManager2;
            iVar2.f43392u = str2;
            iVar2.f43393v = handler2;
            iVar2.f43394w = c7246a0;
            iVar2.f43395x = null;
            iVar2.f43396y = 0;
            iVar2.f43390B = 1;
            C1020p c1020p2 = new C1020p(C5446b.m24841c(iVar2), 1);
            c1020p2.m5884G();
            cameraManager2.openCamera(str2, new j(c1020p2, this), handler2);
            objM5908y = c1020p2.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(iVar2);
            }
            if (objM5908y != objM24843e) {
                C7246a0 c7246a3 = c7246a0;
                cameraManager3 = cameraManager2;
                iVar = iVar2;
                str3 = str2;
                c7246a1 = c7246a3;
            }
            return objM24843e;
        }
        c7246a1 = (C7246a0) iVar.f43394w;
        handler2 = (Handler) iVar.f43393v;
        str3 = (String) iVar.f43392u;
        cameraManager3 = (CameraManager) iVar.f43391t;
        try {
            C13947o.m52701b(objM5908y);
        } catch (C11820l0 e10) {
            final C11820l0 e11 = e10;
            int errorCode = e11.getErrorCode();
            if (errorCode != 1 || errorCode == 2) {
                r11 = 1;
            } else {
                r11 = 0;
            }
            TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.m45767m0(r11, c7246a1, str3, e11);
                }
            }, false, 4, null);
            if (r11 != 0 || (i10 = c7246a1.f28152a) > 2) {
                throw new RuntimeException("Camera " + str3 + " error: (" + e11.getErrorCode() + ") " + C11806e0.m45669b(e11.getErrorCode()));
            }
            int i13 = i10 + 1;
            c7246a1.f28152a = i13;
            iVar.f43391t = cameraManager3;
            iVar.f43392u = str3;
            iVar.f43393v = handler2;
            iVar.f43394w = c7246a1;
            iVar.f43395x = C6015l.m26378a(e11);
            iVar.f43396y = r11;
            iVar.f43390B = 2;
        }
        return (CameraDevice) objM5908y;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m45800n0(Image image) throws Exception {
        try {
            try {
                if (Intrinsics.m30301c(this._state.getValue(), d.b.f43374a)) {
                    this.processImageHaltedCv.open();
                    C9042a.m36932a(image, null);
                    return;
                }
                if (!this.isAnalyzerEnabled && !this.isImageCaptureRequested) {
                    C9042a.m36932a(image, null);
                    return;
                }
                if (this.isImageCaptureRequested) {
                    File fileM45802p0 = m45802p0(image);
                    if (fileM45802p0 != null) {
                        this.imageCaptureResult.setValue(C13946n.m52690a(C13946n.m52691b(fileM45802p0)));
                    }
                } else if (this.isAnalyzerEnabled) {
                    try {
                        this.analyzer.mo43390i(image, this.orientation);
                    } catch (Exception unused) {
                    }
                }
                Unit unit = Unit.f28062a;
                C9042a.m36932a(image, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(image, th2);
                    throw th3;
                }
            }
        } catch (IllegalArgumentException unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: o0 */
    public final Object m45801o0(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        k kVar;
        if (interfaceC4681b instanceof k) {
            kVar = (k) interfaceC4681b;
            int i10 = kVar.f43402v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f43402v = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(interfaceC4681b);
            }
        } else {
            kVar = new k(interfaceC4681b);
        }
        Object objM5707g = kVar.f43400t;
        Object objM24843e = C5447c.m24843e();
        int i11 = kVar.f43402v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
            l lVar = new l(null);
            kVar.f43402v = 1;
            objM5707g = C0987i.m5707g(abstractC1015n2M5663c, lVar, kVar);
            if (objM5707g == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        return ((C13946n) objM5707g).getValue();
    }

    /* JADX INFO: renamed from: p0 */
    public final File m45802p0(Image image) {
        Bitmap bitmapM43503d = C11047o0.m43503d(image, this.orientation, null, 2, null);
        if (bitmapM43503d == null) {
            return null;
        }
        File fileM21649e = this.sdkFilesManager.m21649e("jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
        try {
            bitmapM43503d.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            C7713c.m31849a(fileOutputStream, null);
            bitmapM43503d.recycle();
            return fileM21649e;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m45803q0(boolean analyzerEnabled) {
        this.isAnalyzerEnabled = analyzerEnabled;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m45804r0() {
        final boolean z10 = this.isAudioRequired && C7418b.m30981a(this.context, "android.permission.RECORD_AUDIO") != 0;
        if (C7418b.m30981a(this.context, "android.permission.CAMERA") != 0 || z10) {
            TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.n
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.m45780v0(this.f43294a, z10);
                }
            }, false, 4, null);
            this._state.setValue(new d.Error(new c.b()));
        } else {
            if (this.isPreviewStarted) {
                return;
            }
            this.isPreviewStarted = true;
            this.isPreviewSurfaceAvailable = false;
            this.surfaceHolderCallback = new m();
            this.mediaRecorderWrapper.m45724o(new Function0() { // from class: un.o
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11833s.m45782w0(this.f43298a);
                }
            });
            this.previewView.m16609a();
            this.previewView.getHolder().addCallback(this.surfaceHolderCallback);
            this.cameraStatsManager.mo50819d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:40:0x00aa, B:20:0x0041, B:32:0x0076, B:34:0x0082, B:26:0x0058, B:28:0x005e, B:36:0x009a), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: x0 */
    public final Object m45805x0(@NotNull InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        p pVar;
        C11833s c11833s;
        final Throwable thM52694e;
        if (interfaceC4681b instanceof p) {
            pVar = (p) interfaceC4681b;
            int i10 = pVar.f43419x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f43419x = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(interfaceC4681b);
            }
        } else {
            pVar = new p(interfaceC4681b);
        }
        Object objM5707g = pVar.f43417v;
        Object objM24843e = C5447c.m24843e();
        int i11 = pVar.f43419x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM5707g);
                if (this.recordingStarted) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    return C13946n.m52691b(C6005b.m26361a(false));
                }
                C13946n.Companion companion2 = C13946n.INSTANCE;
                if (this.useImageReaderRecorder) {
                    AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
                    q qVar = new q(null);
                    pVar.f43415t = this;
                    pVar.f43416u = 0;
                    pVar.f43419x = 1;
                    objM5707g = C0987i.m5707g(abstractC1003l0M5661a, qVar, pVar);
                    if (objM5707g != objM24843e) {
                        c11833s = this;
                        thM52694e = C13946n.m52694e(((C13946n) objM5707g).getValue());
                        if (thM52694e != null) {
                            TrackingEventsLogger.logDebugLogEvent$default(c11833s.trackingEventsLogger, "camera", new Function0() { // from class: un.j
                                @Override // p638kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C11833s.m45785y0(thM52694e);
                                }
                            }, false, 4, null);
                            return C13946n.m52691b(C13947o.m52700a(thM52694e));
                        }
                    }
                } else {
                    C11832r0 c11832r0 = this.mediaRecorderWrapper;
                    pVar.f43415t = this;
                    pVar.f43416u = 0;
                    pVar.f43419x = 2;
                    if (c11832r0.m45725p(pVar) != objM24843e) {
                        c11833s = this;
                    }
                }
                return objM24843e;
            }
            if (i11 == 1) {
                c11833s = (C11833s) pVar.f43415t;
                C13947o.m52701b(objM5707g);
                thM52694e = C13946n.m52694e(((C13946n) objM5707g).getValue());
                if (thM52694e != null) {
                    TrackingEventsLogger.logDebugLogEvent$default(c11833s.trackingEventsLogger, "camera", new Function0() { // from class: un.j
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C11833s.m45785y0(thM52694e);
                        }
                    }, false, 4, null);
                    return C13946n.m52691b(C13947o.m52700a(thM52694e));
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11833s = (C11833s) pVar.f43415t;
                C13947o.m52701b(objM5707g);
            }
            c11833s.recordingStarted = true;
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(C6005b.m26361a(true));
        } catch (Throwable th2) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r11 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
    
        if (r11 == r1) goto L38;
     */
    @Nullable
    /* JADX INFO: renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45806z0(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        r rVar;
        final Throwable thM46828a;
        final Throwable thM46830c;
        if (interfaceC4681b instanceof r) {
            rVar = (r) interfaceC4681b;
            int i10 = rVar.f43424v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f43424v = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(interfaceC4681b);
            }
        } else {
            rVar = new r(interfaceC4681b);
        }
        Object objM45726q = rVar.f43422t;
        Object objM24843e = C5447c.m24843e();
        int i11 = rVar.f43424v;
        File fileM46829b = null;
        if (i11 == 0) {
            C13947o.m52701b(objM45726q);
            if (!this.recordingStarted) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C11057t0()));
            }
            this.recordingStarted = false;
            if (this.useImageReaderRecorder) {
                AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
                s sVar = new s(null);
                rVar.f43424v = 1;
                objM45726q = C0987i.m5707g(abstractC1003l0M5661a, sVar, rVar);
            } else {
                C11832r0 c11832r0 = this.mediaRecorderWrapper;
                rVar.f43424v = 2;
                objM45726q = c11832r0.m45726q(rVar);
            }
            return objM24843e;
        }
        if (i11 == 1) {
            C13947o.m52701b(objM45726q);
            C12141f.e eVar = (C12141f.e) objM45726q;
            if (eVar != null && (thM46830c = eVar.getVideoError()) != null) {
                TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.l
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11833s.m45728A0(thM46830c);
                    }
                }, false, 4, null);
            }
            if (eVar != null && (thM46828a = eVar.getAudioError()) != null) {
                TrackingEventsLogger.logDebugLogEvent$default(this.trackingEventsLogger, "camera", new Function0() { // from class: un.m
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11833s.m45730B0(thM46828a);
                    }
                }, false, 4, null);
            }
            if (eVar != null) {
                fileM46829b = eVar.getFile();
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM45726q);
            fileM46829b = (File) objM45726q;
        }
        if (fileM46829b != null) {
            return C13946n.m52691b(fileM46829b);
        }
        C13946n.Companion companion2 = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(new RuntimeException("Recording failed.")));
    }
}

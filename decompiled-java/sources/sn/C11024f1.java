package sn;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC0298d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import com.google.mlkit.vision.face.FaceLandmark;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p538wn.C12636d;
import p538wn.ViewfinderInfo;
import p568xn.C12882b;
import p568xn.C12884d;
import p568xn.EnumC12881a;
import p568xn.EnumC12883c;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7282a;
import p638kotlin.ranges.C7285d;
import tn.C11418k;
import to.C11428c0;
import to.C11430e;
import to.C11449x;

/* JADX INFO: renamed from: sn.f1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0003TC,B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0013\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00100J/\u00108\u001a\u0002072\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020 H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J+\u0010C\u001a\u0004\u0018\u00010>2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020:2\b\u0010B\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u00020\t*\u00020 2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u00020\t*\u00020 2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bH\u0010GJ\u001b\u0010I\u001a\u00020\t*\u00020 2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bI\u0010GJ\u001b\u0010J\u001a\u00020\t*\u00020 2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bJ\u0010GJ#\u0010L\u001a\u00020\t*\u00020 2\u0006\u0010E\u001a\u00020 2\u0006\u0010K\u001a\u000207H\u0002¢\u0006\u0004\bL\u0010MJ\u001b\u0010O\u001a\u00020\t*\u00020N2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010R\u001a\u00020 *\u00020QH\u0002¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010WR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010YR\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010YR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\\R\u0016\u0010`\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010ZR\u0014\u0010b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010ZR\u0016\u0010d\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010cR\u0014\u0010g\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bi\u0010k¨\u0006m"}, m29992d2 = {"Lsn/f1;", BuildConfig.FLAVOR, "Lto/e;", "featureFlagManager", "<init>", "(Lto/e;)V", BuildConfig.FLAVOR, "minFaceRatio", "maxFaceRatio", BuildConfig.FLAVOR, "analyzeLightConditions", BuildConfig.FLAVOR, "u", "(DDZ)V", "Lsn/f1$c;", "pose", "v", "(Lsn/f1$c;)V", "Landroid/media/Image;", "image", BuildConfig.FLAVOR, "rotationDegrees", "Lxn/d;", "d", "(Landroid/media/Image;I)Lxn/d;", "Landroidx/camera/core/d;", "e", "(Landroidx/camera/core/d;)Lxn/d;", "Lsn/l0;", "imageToAnalyze", "f", "(Lsn/l0;)Lxn/d;", "Landroid/graphics/Rect;", "rect", "previewRect", "w", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)V", "viewfinderRect", "Lxn/b;", "k", "(Lsn/l0;Landroid/graphics/Rect;)Lxn/b;", "x", "y", "angleInDegrees", "b", "(III)I", "degrees", "i", "(I)I", "h", "Ljava/nio/ByteBuffer;", "yPlaneBuffer", "imageWidth", "imageHeight", "region", BuildConfig.FLAVOR, "n", "(Ljava/nio/ByteBuffer;IILandroid/graphics/Rect;)F", "Lsn/f1$b;", Payload.TYPE, "Landroid/graphics/Bitmap;", "bitmap", "Lsn/d1;", "m", "(Lsn/f1$b;Landroid/graphics/Bitmap;)Lsn/d1;", "poseType", "cropRect", "c", "(Lsn/l0;Lsn/f1$b;Landroid/graphics/Rect;)Lsn/d1;", "imageRect", "p", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z", "q", "r", "s", "faceAngleY", "t", "(Landroid/graphics/Rect;Landroid/graphics/Rect;F)Z", "Lcom/google/mlkit/vision/face/Face;", "o", "(Lcom/google/mlkit/vision/face/Face;Landroid/graphics/Rect;)Z", "Lcom/google/mlkit/vision/common/InputImage;", "j", "(Lcom/google/mlkit/vision/common/InputImage;)Landroid/graphics/Rect;", "a", "Lto/e;", "Ltn/k;", "Ltn/k;", "lightConditionAnalyzer", "D", "Z", "Lwn/c;", "Lwn/c;", "viewfinderInfo", "g", "Lsn/f1$c;", "targetPose", "useOldFaceCenteredDetector", "relaxedSidePoseDistance", "Landroid/graphics/Rect;", "tempRect", BuildConfig.FLAVOR, "[B", "byteArr", "Lcom/google/mlkit/vision/face/FaceDetector;", "l", "Lzt/h;", "()Lcom/google/mlkit/vision/face/FaceDetector;", "faceDetector", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11024f1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11418k lightConditionAnalyzer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public double minFaceRatio;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public double maxFaceRatio;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean analyzeLightConditions;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ViewfinderInfo viewfinderInfo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public c targetPose;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean useOldFaceCenteredDetector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean relaxedSidePoseDistance;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Rect tempRect;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final byte[] byteArr;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h faceDetector;

    /* JADX INFO: renamed from: sn.f1$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m29992d2 = {"Lsn/f1$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        Center,
        Left,
        Right,
        Up,
        Down;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC6361a f40799g = C6362b.m27375a(m43446a());
    }

    /* JADX INFO: renamed from: sn.f1$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m29992d2 = {"Lsn/f1$c;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum c {
        Center,
        Left,
        Right,
        Up,
        Down,
        All,
        None;


        /* JADX INFO: renamed from: i */
        public static final /* synthetic */ InterfaceC6361a f40808i = C6362b.m27375a(m43447a());
    }

    /* JADX INFO: renamed from: sn.f1$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40809a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f40809a = iArr;
        }
    }

    public C11024f1(@NotNull C11430e featureFlagManager) {
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        this.featureFlagManager = featureFlagManager;
        this.lightConditionAnalyzer = new C11418k();
        this.minFaceRatio = 0.35d;
        this.maxFaceRatio = 0.8d;
        this.targetPose = c.All;
        this.useOldFaceCenteredDetector = featureFlagManager.m44600a(C11428c0.f42037a);
        this.relaxedSidePoseDistance = featureFlagManager.m44600a(C11449x.f42072a);
        this.tempRect = new Rect();
        this.byteArr = new byte[32768];
        this.faceDetector = C13941i.m52686a(new Function0() { // from class: sn.e1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11024f1.m43424g();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static final FaceDetector m43424g() {
        FaceDetector client = FaceDetection.getClient(new FaceDetectorOptions.Builder().setMinFaceSize(0.35f).setLandmarkMode(2).build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    /* JADX INFO: renamed from: b */
    public final int m43425b(int x5, int y10, int angleInDegrees) {
        int i10 = x5 - 1;
        int i11 = y10 - 1;
        return (((i11 * m43430h(angleInDegrees)) + (i10 * m43431i(angleInDegrees)) + 1) * 3) + ((m43430h(angleInDegrees) * i10) - (m43431i(angleInDegrees) * i11)) + 1;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC11018d1 m43426c(InterfaceC11041l0 imageToAnalyze, b poseType, Rect cropRect) {
        Bitmap bitmapMo43487b = cropRect != null ? imageToAnalyze.mo43487b(cropRect) : imageToAnalyze.mo43486a();
        if (bitmapMo43487b != null) {
            return m43435m(poseType, bitmapMo43487b);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C12884d m43427d(@NotNull Image image, int rotationDegrees) {
        Intrinsics.checkNotNullParameter(image, "image");
        return m43429f(C11047o0.m43504e(image, rotationDegrees));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C12884d m43428e(@NotNull InterfaceC0298d image) {
        Intrinsics.checkNotNullParameter(image, "image");
        InterfaceC11041l0 interfaceC11041l0M43505f = C11047o0.m43505f(image);
        return interfaceC11041l0M43505f == null ? new C12884d(null, EnumC12883c.Other, 0, false, false, false, 0.0f, 0.0f, 0.0f, null, null, null) : m43429f(interfaceC11041l0M43505f);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C12884d m43429f(@NotNull InterfaceC11041l0 imageToAnalyze) {
        boolean zM43438p;
        EnumC12883c enumC12883c;
        EnumC12881a enumC12881a;
        AbstractC11018d1 abstractC11018d1M43426c;
        EnumC12883c enumC12883c2;
        EnumC12883c enumC12883c3;
        AbstractC11018d1 abstractC11018d1;
        EnumC12881a enumC12881a2;
        EnumC12881a enumC12881a3;
        EnumC12883c enumC12883c4;
        AbstractC11018d1 abstractC11018d1M43426c2;
        Intrinsics.checkNotNullParameter(imageToAnalyze, "imageToAnalyze");
        ViewfinderInfo viewfinderInfo = this.viewfinderInfo;
        Rect rectM48301a = viewfinderInfo != null ? C12636d.m48301a(viewfinderInfo, imageToAnalyze) : null;
        InputImage inputImageMo43488c = imageToAnalyze.mo43488c();
        Rect rectM43432j = m43432j(inputImageMo43488c);
        C12882b c12882bM43433k = m43433k(imageToAnalyze, rectM48301a);
        Rect rectM48302b = rectM48301a != null ? C12636d.m48302b(rectM48301a, inputImageMo43488c.getRotationDegrees()) : null;
        Task<List<Face>> taskProcess = m43434l().process(inputImageMo43488c);
        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
        ImageLightCondition imageLightConditionM44591b = this.analyzeLightConditions ? this.lightConditionAnalyzer.m44591b(imageToAnalyze, rectM48301a) : null;
        try {
            List<Face> result = taskProcess.getResult();
            if (result.isEmpty()) {
                return new C12884d(null, EnumC12883c.FaceNotFound, result.size(), false, false, false, 0.0f, 0.0f, 0.0f, c12882bM43433k, null, imageLightConditionM44591b);
            }
            if (result.size() > 1) {
                return new C12884d(null, EnumC12883c.MultipleFaces, result.size(), false, false, false, 0.0f, 0.0f, 0.0f, c12882bM43433k, null, imageLightConditionM44591b);
            }
            Intrinsics.checkNotNull(result);
            Face face = (Face) CollectionsKt.m30033d0(result);
            Rect boundingBox = face.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(boundingBox, "getBoundingBox(...)");
            boolean zM43441s = m43441s(boundingBox, rectM48302b == null ? rectM43432j : rectM48302b);
            Rect boundingBox2 = face.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(boundingBox2, "getBoundingBox(...)");
            boolean zM43442t = m43442t(boundingBox2, rectM48302b == null ? rectM43432j : rectM48302b, face.getHeadEulerAngleY());
            if (this.useOldFaceCenteredDetector) {
                Rect boundingBox3 = face.getBoundingBox();
                Intrinsics.checkNotNullExpressionValue(boundingBox3, "getBoundingBox(...)");
                zM43438p = m43439q(boundingBox3, rectM48302b == null ? rectM43432j : rectM48302b);
            } else {
                Rect boundingBox4 = face.getBoundingBox();
                Intrinsics.checkNotNullExpressionValue(boundingBox4, "getBoundingBox(...)");
                zM43438p = m43438p(boundingBox4, rectM48302b == null ? rectM43432j : rectM48302b);
            }
            boolean z10 = zM43438p;
            Rect boundingBox5 = face.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(boundingBox5, "getBoundingBox(...)");
            if (rectM48302b == null) {
                rectM48302b = rectM43432j;
            }
            boolean zM43440r = m43440r(boundingBox5, rectM48302b);
            float headEulerAngleY = face.getHeadEulerAngleY();
            float headEulerAngleX = face.getHeadEulerAngleX();
            float headEulerAngleZ = face.getHeadEulerAngleZ();
            if (zM43441s) {
                enumC12883c = EnumC12883c.FaceTooClose;
            } else if (zM43442t) {
                enumC12883c = EnumC12883c.FaceTooFar;
            } else if (!z10) {
                enumC12883c = EnumC12883c.FaceNotCentered;
            } else {
                if (zM43440r) {
                    if (-10.0f >= headEulerAngleY || headEulerAngleY >= 10.0f) {
                        if (headEulerAngleY < -15.0f) {
                            enumC12881a = EnumC12881a.Right;
                            c cVar = this.targetPose;
                            if (cVar == c.Right || cVar == c.All) {
                                abstractC11018d1M43426c = m43426c(imageToAnalyze, b.Right, rectM48301a);
                                abstractC11018d1 = abstractC11018d1M43426c;
                                enumC12883c3 = null;
                            } else {
                                enumC12883c2 = EnumC12883c.IncorrectPose;
                                enumC12883c3 = enumC12883c2;
                                abstractC11018d1 = null;
                            }
                        } else if (15.0f < headEulerAngleY) {
                            enumC12881a = EnumC12881a.Left;
                            c cVar2 = this.targetPose;
                            if (cVar2 == c.Left || cVar2 == c.All) {
                                abstractC11018d1M43426c = m43426c(imageToAnalyze, b.Left, rectM48301a);
                                abstractC11018d1 = abstractC11018d1M43426c;
                                enumC12883c3 = null;
                            } else {
                                enumC12883c2 = EnumC12883c.IncorrectPose;
                                enumC12883c3 = enumC12883c2;
                                abstractC11018d1 = null;
                            }
                        } else {
                            enumC12883c = EnumC12883c.IncorrectPose;
                        }
                        enumC12881a2 = enumC12881a;
                    } else {
                        Intrinsics.checkNotNull(face);
                        if (m43437o(face, rectM43432j)) {
                            c cVar3 = this.targetPose;
                            if (cVar3 == c.Center || cVar3 == c.All) {
                                enumC12881a = EnumC12881a.Center;
                                abstractC11018d1M43426c = m43426c(imageToAnalyze, b.Center, rectM48301a);
                                abstractC11018d1 = abstractC11018d1M43426c;
                                enumC12883c3 = null;
                                enumC12881a2 = enumC12881a;
                            } else if (headEulerAngleX > 10.0f) {
                                enumC12881a3 = EnumC12881a.Up;
                                if (cVar3 == c.Up) {
                                    abstractC11018d1M43426c2 = m43426c(imageToAnalyze, b.Up, rectM48301a);
                                    abstractC11018d1 = abstractC11018d1M43426c2;
                                    enumC12883c3 = null;
                                    enumC12881a2 = enumC12881a3;
                                } else {
                                    enumC12883c4 = EnumC12883c.IncorrectPose;
                                    enumC12883c3 = enumC12883c4;
                                    abstractC11018d1 = null;
                                    enumC12881a2 = enumC12881a3;
                                }
                            } else if (headEulerAngleX < -5.0f) {
                                enumC12881a3 = EnumC12881a.Down;
                                if (cVar3 == c.Down) {
                                    abstractC11018d1M43426c2 = m43426c(imageToAnalyze, b.Down, rectM48301a);
                                    abstractC11018d1 = abstractC11018d1M43426c2;
                                    enumC12883c3 = null;
                                    enumC12881a2 = enumC12881a3;
                                } else {
                                    enumC12883c4 = EnumC12883c.IncorrectPose;
                                    enumC12883c3 = enumC12883c4;
                                    abstractC11018d1 = null;
                                    enumC12881a2 = enumC12881a3;
                                }
                            } else {
                                enumC12881a2 = EnumC12881a.Center;
                                enumC12883c3 = EnumC12883c.IncorrectPose;
                                abstractC11018d1 = null;
                            }
                        } else {
                            enumC12883c = EnumC12883c.FaceNotCentered;
                        }
                    }
                    return new C12884d(abstractC11018d1, enumC12883c3, result.size(), zM43441s, zM43442t, z10, headEulerAngleY, headEulerAngleX, headEulerAngleZ, c12882bM43433k, enumC12881a2, imageLightConditionM44591b);
                }
                enumC12883c = EnumC12883c.IncompleteFace;
            }
            enumC12883c3 = enumC12883c;
            abstractC11018d1 = null;
            enumC12881a2 = null;
            return new C12884d(abstractC11018d1, enumC12883c3, result.size(), zM43441s, zM43442t, z10, headEulerAngleY, headEulerAngleX, headEulerAngleZ, c12882bM43433k, enumC12881a2, imageLightConditionM44591b);
        } catch (ExecutionException unused) {
            return new C12884d(null, EnumC12883c.FaceDetectionUnsupported, 0, false, false, false, 0.0f, 0.0f, 0.0f, c12882bM43433k, null, imageLightConditionM44591b);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m43430h(int degrees) {
        return m43431i(degrees + 90);
    }

    /* JADX INFO: renamed from: i */
    public final int m43431i(int degrees) {
        int iAbs = Math.abs(degrees / 90) % 4;
        if (iAbs == 0) {
            return 0;
        }
        if (iAbs == 1) {
            return 1;
        }
        if (iAbs == 2) {
            return 0;
        }
        if (iAbs == 3) {
            return -1;
        }
        throw new IllegalStateException("unreachable");
    }

    /* JADX INFO: renamed from: j */
    public final Rect m43432j(InputImage inputImage) {
        return (inputImage.getRotationDegrees() == 90 || inputImage.getRotationDegrees() == 270) ? new Rect(0, 0, inputImage.getHeight(), inputImage.getWidth()) : new Rect(0, 0, inputImage.getWidth(), inputImage.getHeight());
    }

    /* JADX INFO: renamed from: k */
    public final C12882b m43433k(InterfaceC11041l0 image, Rect viewfinderRect) {
        Image.Plane plane;
        int width = image.getImage().getWidth();
        int height = image.getImage().getHeight();
        Image.Plane[] planes = image.getImage().getPlanes();
        if (width == 0 || height == 0 || planes == null || (plane = planes[0]) == null) {
            return null;
        }
        ByteBuffer buffer = plane.getBuffer();
        if (viewfinderRect == null) {
            viewfinderRect = new Rect(0, 0, width, height);
        }
        viewfinderRect.width();
        int iWidth = viewfinderRect.width() / 3;
        int iHeight = viewfinderRect.height() / 3;
        Rect rect = this.tempRect;
        int i10 = viewfinderRect.left;
        int i11 = viewfinderRect.top;
        rect.set(i10, i11, i10 + iWidth, i11 + iHeight);
        Float[] fArr = new Float[9];
        for (int i12 = 0; i12 < 9; i12++) {
            fArr[i12] = Float.valueOf(0.0f);
        }
        for (int i13 = 0; i13 < 3; i13++) {
            for (int i14 = 0; i14 < 3; i14++) {
                int iM43425b = m43425b(i14, i13, image.getRotationDegrees());
                Intrinsics.checkNotNull(buffer);
                fArr[iM43425b] = Float.valueOf(m43436n(buffer, width, height, this.tempRect));
                Rect rect2 = this.tempRect;
                rect2.left += iWidth;
                rect2.right += iWidth;
            }
            Rect rect3 = this.tempRect;
            rect3.left = viewfinderRect.left;
            rect3.right = viewfinderRect.left + iWidth;
            rect3.top += iHeight;
            rect3.bottom += iHeight;
        }
        buffer.rewind();
        return new C12882b(fArr);
    }

    /* JADX INFO: renamed from: l */
    public final FaceDetector m43434l() {
        return (FaceDetector) this.faceDetector.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC11018d1 m43435m(b type, Bitmap bitmap) {
        int i10 = d.f40809a[type.ordinal()];
        if (i10 == 1) {
            return new AbstractC11018d1.a(bitmap);
        }
        if (i10 == 2) {
            return new AbstractC11018d1.c(bitmap);
        }
        if (i10 == 3) {
            return new AbstractC11018d1.d(bitmap);
        }
        if (i10 == 4) {
            return new AbstractC11018d1.e(bitmap);
        }
        if (i10 == 5) {
            return new AbstractC11018d1.b(bitmap);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: n */
    public final float m43436n(ByteBuffer yPlaneBuffer, int imageWidth, int imageHeight, Rect region) {
        yPlaneBuffer.rewind();
        int iWidth = region.width();
        int iHeight = region.height() * iWidth;
        if (iWidth > 32768) {
            return 0.0f;
        }
        C7282a c7282aM30421p = C7285d.m30421p(C7285d.m30422q(region.top, region.bottom), 2);
        int first = c7282aM30421p.getFirst();
        int last = c7282aM30421p.getLast();
        int step = c7282aM30421p.getStep();
        long j10 = 0;
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                yPlaneBuffer.position((first * imageWidth) + region.left);
                yPlaneBuffer.get(this.byteArr, 0, iWidth);
                for (int i10 = 0; i10 < iWidth; i10++) {
                    j10 += (long) (this.byteArr[i10] & 255);
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return ((j10 / iHeight) / 255.0f) * 2;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m43437o(Face face, Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        FaceLandmark landmark = face.getLandmark(6);
        if (landmark == null) {
            return false;
        }
        double d10 = iWidth / 2;
        double dMin = (((double) Math.min(iWidth, iHeight)) * 0.4d) / ((double) 2);
        double d11 = iHeight / 2;
        return new Rect((int) (d10 - dMin), (int) (d11 - dMin), (int) (d10 + dMin), (int) (d11 + dMin)).contains((int) landmark.getPosition().x, (int) landmark.getPosition().y);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m43438p(Rect rect, Rect rect2) {
        return ((double) Math.abs(rect2.centerX() - rect.centerX())) / ((double) rect2.width()) <= 0.3d;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m43439q(Rect rect, Rect rect2) {
        int iWidth = rect2.width();
        int iHeight = rect2.height();
        int i10 = iWidth / 2;
        int i11 = iHeight / 2;
        int iMin = Math.min(iWidth, iHeight) / 2;
        Rect rect3 = new Rect(0, 0, iWidth, iHeight);
        rect3.inset(25, 25);
        return rect3.contains(rect) && ((double) Math.abs(C7285d.m30408c(rect2.width() - rect.right, 1) - C7285d.m30408c(rect.left, 1))) / ((double) rect2.width()) <= 0.3d && rect.left > i10 - iMin && rect.right < i10 + iMin && rect.top > i11 - iMin && rect.bottom < i11 + iMin;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m43440r(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect2);
        rect3.inset(25, 25);
        return rect3.contains(rect);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m43441s(Rect rect, Rect rect2) {
        return ((double) Math.max(rect.width(), rect.height())) > ((double) Math.min(rect2.width(), rect2.height())) * this.maxFaceRatio;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m43442t(Rect rect, Rect rect2, float f10) {
        return ((double) Math.max(rect.width(), rect.height())) < ((double) Math.min(rect2.width(), rect2.height())) * (this.minFaceRatio - ((!this.relaxedSidePoseDistance || !((f10 > (-15.0f) ? 1 : (f10 == (-15.0f) ? 0 : -1)) < 0 || (f10 > 15.0f ? 1 : (f10 == 15.0f ? 0 : -1)) > 0)) ? 0.0d : 0.05d));
    }

    /* JADX INFO: renamed from: u */
    public final void m43443u(double minFaceRatio, double maxFaceRatio, boolean analyzeLightConditions) {
        this.minFaceRatio = minFaceRatio;
        this.maxFaceRatio = maxFaceRatio;
        this.analyzeLightConditions = analyzeLightConditions;
    }

    /* JADX INFO: renamed from: v */
    public final void m43444v(@NotNull c pose) {
        Intrinsics.checkNotNullParameter(pose, "pose");
        this.targetPose = pose;
    }

    /* JADX INFO: renamed from: w */
    public final void m43445w(@NotNull Rect rect, @NotNull Rect previewRect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(previewRect, "previewRect");
        this.viewfinderInfo = new ViewfinderInfo(rect, previewRect);
    }
}

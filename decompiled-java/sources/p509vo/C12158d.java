package p509vo;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import androidx.camera.view.PreviewView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import org.jetbrains.annotations.NotNull;
import p483un.C11808f0;
import p483un.CameraChoices;
import p483un.EnumC11822m0;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11029h0;
import sn.C11056t;
import sn.C11059u0;
import sn.C11061v0;
import sn.InterfaceC11031i;
import sn.InterfaceC11068z;

/* JADX INFO: renamed from: vo.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lvo/y3$b;", "Landroid/content/Context;", "context", "Lsn/t;", "cameraPreview", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "camera2Preview", "Landroidx/camera/view/PreviewView;", "cameraXPreview", "Lsn/h0;", "governmentIdFeed", BuildConfig.FLAVOR, "useCameraXForVideo", "Lsn/i;", "a", "(Lvo/y3$b;Landroid/content/Context;Lsn/t;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Landroidx/camera/view/PreviewView;Lsn/h0;Z)Lsn/i;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12158d {

    /* JADX INFO: renamed from: vo.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44339a;

        static {
            int[] iArr = new int[EnumC13875a.values().length];
            try {
                iArr[EnumC13875a.Stream.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13875a.Upload.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13875a.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44339a = iArr;
        }
    }

    /* JADX INFO: renamed from: vo.d$b */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"vo/d$b", "Lsn/z;", BuildConfig.FLAVOR, "a", "()V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC11068z {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12267y3.b f44340a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11056t f44341b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PreviewView f44342c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11029h0 f44343d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f44344e;

        public b(InterfaceC12267y3.b bVar, C11056t c11056t, PreviewView previewView, C11029h0 c11029h0, boolean z10) {
            this.f44340a = bVar;
            this.f44341b = c11056t;
            this.f44342c = previewView;
            this.f44343d = c11029h0;
            this.f44344e = z10;
        }

        @Override // sn.InterfaceC11068z
        /* JADX INFO: renamed from: a */
        public void mo33370a() {
            this.f44341b.m43542f(this.f44342c, C11056t.a.BACK, this.f44343d, true, this.f44344e, this.f44340a.m47432D());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r14 == false) goto L12;
     */
    @NotNull
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC11031i m46916a(@NotNull InterfaceC12267y3.b bVar, @NotNull Context context, @NotNull C11056t cameraPreview, @NotNull Camera2PreviewView camera2Preview, @NotNull PreviewView cameraXPreview, @NotNull C11029h0 governmentIdFeed, boolean z10) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(camera2Preview, "camera2Preview");
        Intrinsics.checkNotNullParameter(cameraXPreview, "cameraXPreview");
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        int i10 = a.f44339a[bVar.getVideoCaptureMethod().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C13944l();
                }
            }
            return bVar.getCameraXControllerFactory().mo43381a(cameraPreview, cameraXPreview, new b(bVar, cameraPreview, cameraXPreview, governmentIdFeed, bVar.getVideoCaptureMethod() == EnumC13875a.Upload), bVar.getIsAudioRequired());
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CameraChoices cameraChoicesM45672b = C11808f0.m45672b(applicationContext, EnumC11822m0.BACK);
        if (cameraChoicesM45672b != null) {
            return bVar.getCamera2ControllerFactory().mo45656a(cameraChoicesM45672b, camera2Preview, governmentIdFeed, bVar.getVideoCaptureMethod(), bVar.getWebRtcManager(), bVar.getIsAudioRequired());
        }
        bVar.m47432D().invoke(new C11061v0());
        return new C11059u0(camera2Preview);
    }
}

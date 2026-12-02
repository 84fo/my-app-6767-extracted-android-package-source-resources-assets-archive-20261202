package p509vo;

import android.graphics.Bitmap;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureMethod;
import er.C4468c;
import java.io.File;
import java.io.FileOutputStream;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vo.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Landroid/graphics/Bitmap;", "Ler/c;", "sdkFilesManager", "Ljava/io/File;", "a", "(Landroid/graphics/Bitmap;Ler/c;)Ljava/io/File;", "Lvo/n$a;", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureMethod;", "b", "(Lvo/n$a;)Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureMethod;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12258x {

    /* JADX INFO: renamed from: vo.x$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44991a;

        static {
            int[] iArr = new int[InterfaceC12208n.a.values().length];
            try {
                iArr[InterfaceC12208n.a.f44737a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC12208n.a.f44738b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC12208n.a.f44739c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44991a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final File m47390a(@NotNull Bitmap bitmap, @NotNull C4468c sdkFilesManager) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        File fileM21649e = sdkFilesManager.m21649e("jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            C7713c.m31849a(fileOutputStream, null);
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

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final GovIdCaptureMethod m47391b(@NotNull InterfaceC12208n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        int i10 = a.f44991a[aVar.ordinal()];
        if (i10 == 1) {
            return GovIdCaptureMethod.AUTO;
        }
        if (i10 == 2) {
            return GovIdCaptureMethod.MANUAL;
        }
        if (i10 == 3) {
            return GovIdCaptureMethod.VIDEO_UPLOAD;
        }
        throw new C13944l();
    }
}

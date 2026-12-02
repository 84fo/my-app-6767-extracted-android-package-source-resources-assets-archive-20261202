package tn;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.android.renderscript.Toolkit;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import eu.InterfaceC4681b;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11025g;
import sn.InterfaceC11041l0;

/* JADX INFO: renamed from: tn.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m29992d2 = {"Ltn/d;", "Ltn/e;", BuildConfig.FLAVOR, "analyzeViewfinderRegionOnly", "<init>", "(Z)V", "Lsn/l0;", "image", "Landroid/graphics/Rect;", "viewfinderRect", "Lzt/n;", "Ltn/a;", "a", "(Lsn/l0;Landroid/graphics/Rect;Leu/b;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "original", "e", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Z", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "b", "Lzt/h;", "d", "()Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "barcodeDetector", "c", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11411d implements InterfaceC11412e {

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final float[] f41992d = {-0.15f, -0.15f, -0.15f, -0.15f, 2.2f, -0.15f, -0.15f, -0.15f, -0.15f};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean analyzeViewfinderRegionOnly;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h barcodeDetector = C13941i.m52686a(new Function0() { // from class: tn.c
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11411d.m44579c();
        }
    });

    public C11411d(boolean z10) {
        this.analyzeViewfinderRegionOnly = z10;
    }

    /* JADX INFO: renamed from: c */
    public static final BarcodeScanner m44579c() {
        BarcodeScanner client = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_PDF417, new int[0]).build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    @Override // tn.InterfaceC11412e
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44580a(@NotNull InterfaceC11041l0 interfaceC11041l0, @Nullable Rect rect, @NotNull InterfaceC4681b<? super C13946n<? extends AbstractC11408a>> interfaceC4681b) {
        Bitmap bitmapMo43486a = interfaceC11041l0.mo43486a();
        if (bitmapMo43486a == null) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(AbstractC11408a.b.f41985a);
        }
        Bitmap bitmapM44582e = m44582e(bitmapMo43486a);
        if (bitmapM44582e != null) {
            bitmapMo43486a = bitmapM44582e;
        }
        InputImage inputImageFromBitmap = InputImage.fromBitmap(bitmapMo43486a, interfaceC11041l0.mo43488c().getRotationDegrees());
        Intrinsics.checkNotNullExpressionValue(inputImageFromBitmap, "fromBitmap(...)");
        Task<List<Barcode>> taskProcess = m44581d().process(inputImageFromBitmap);
        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
        try {
            List<Barcode> result = taskProcess.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            Barcode barcode = (Barcode) CollectionsKt.m30035f0(result, 0);
            if (barcode == null) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            String rawValue = barcode.getRawValue();
            if (rawValue == null) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            if (barcode.getFormat() != 2048) {
                C13946n.Companion companion4 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            AbstractC11025g.Pdf417BarcodeInfo pdf417BarcodeInfo = new AbstractC11025g.Pdf417BarcodeInfo(rawValue);
            Rect rectM44583a = C11413f.m44583a(interfaceC11041l0, rect, this.analyzeViewfinderRegionOnly);
            Rect boundingBox = barcode.getBoundingBox();
            if (boundingBox == null) {
                C13946n.Companion companion5 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            rectM44583a.inset(1, 1);
            if (rectM44583a.contains(boundingBox)) {
                C13946n.Companion companion6 = C13946n.INSTANCE;
                return C13946n.m52691b(new AbstractC11408a.a(pdf417BarcodeInfo));
            }
            C13946n.Companion companion7 = C13946n.INSTANCE;
            return C13946n.m52691b(AbstractC11408a.b.f41985a);
        } catch (ExecutionException unused) {
            C13946n.Companion companion8 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new AbstractC11409b.b()));
        }
    }

    /* JADX INFO: renamed from: d */
    public final BarcodeScanner m44581d() {
        return (BarcodeScanner) this.barcodeDetector.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m44582e(Bitmap original) {
        try {
            return Toolkit.m13710b(Toolkit.f10844a, original, f41992d, null, 4, null);
        } catch (UnsatisfiedLinkError unused) {
            return null;
        }
    }
}

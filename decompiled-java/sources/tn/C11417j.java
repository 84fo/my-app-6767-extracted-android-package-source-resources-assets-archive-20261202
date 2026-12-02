package tn;

import android.graphics.Rect;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import eu.InterfaceC4681b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.ImageIdMetadata;
import sn.InterfaceC11041l0;

/* JADX INFO: renamed from: tn.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Ltn/j;", "Ltn/e;", BuildConfig.FLAVOR, "analyzeViewfinderRegionOnly", "<init>", "(Z)V", "Lsn/l0;", "image", "Landroid/graphics/Rect;", "viewfinderRect", "Lzt/n;", "Ltn/a;", "a", "(Lsn/l0;Landroid/graphics/Rect;Leu/b;)Ljava/lang/Object;", "Z", "Lcom/google/mlkit/vision/face/FaceDetector;", "b", "Lzt/h;", "e", "()Lcom/google/mlkit/vision/face/FaceDetector;", "faceDetector", "Lcom/google/mlkit/vision/text/TextRecognizer;", "c", "f", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "textDetector", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11417j implements InterfaceC11412e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean analyzeViewfinderRegionOnly;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h faceDetector = C13941i.m52686a(new Function0() { // from class: tn.h
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11417j.m44586d();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h textDetector = C13941i.m52686a(new Function0() { // from class: tn.i
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11417j.m44587g();
        }
    });

    public C11417j(boolean z10) {
        this.analyzeViewfinderRegionOnly = z10;
    }

    /* JADX INFO: renamed from: d */
    public static final FaceDetector m44586d() {
        FaceDetector client = FaceDetection.getClient(new FaceDetectorOptions.Builder().setMinFaceSize(0.1f).build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    /* JADX INFO: renamed from: g */
    public static final TextRecognizer m44587g() {
        TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    @Override // tn.InterfaceC11412e
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44580a(@NotNull InterfaceC11041l0 interfaceC11041l0, @Nullable Rect rect, @NotNull InterfaceC4681b<? super C13946n<? extends AbstractC11408a>> interfaceC4681b) {
        InputImage inputImageMo43488c = interfaceC11041l0.mo43488c();
        Task<List<Face>> taskProcess = m44588e().process(inputImageMo43488c);
        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
        Task<Text> taskProcess2 = m44589f().process(inputImageMo43488c);
        Intrinsics.checkNotNullExpressionValue(taskProcess2, "process(...)");
        try {
            List<Face> result = taskProcess.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            Face face = (Face) CollectionsKt.m30035f0(result, 0);
            if (face == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            List<Text.TextBlock> textBlocks = taskProcess2.getResult().getTextBlocks();
            Intrinsics.checkNotNullExpressionValue(textBlocks, "getTextBlocks(...)");
            List<Text.TextBlock> list = textBlocks;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Text.Line> lines = ((Text.TextBlock) it.next()).getLines();
                Intrinsics.checkNotNullExpressionValue(lines, "getLines(...)");
                List<Text.Line> list2 = lines;
                ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Text.Line) it2.next()).getText());
                }
                arrayList.add(arrayList2);
            }
            if (C7222q.m30230w(arrayList).size() < 5) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            Rect rectM44583a = C11413f.m44583a(interfaceC11041l0, rect, this.analyzeViewfinderRegionOnly);
            rectM44583a.inset(1, 1);
            if (!rectM44583a.contains(face.getBoundingBox())) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            C13946n.Companion companion4 = C13946n.INSTANCE;
            String text = taskProcess2.getResult().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            return C13946n.m52691b(new AbstractC11408a.d(new ImageIdMetadata(text)));
        } catch (ExecutionException unused) {
            C13946n.Companion companion5 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new AbstractC11409b.a()));
        }
    }

    /* JADX INFO: renamed from: e */
    public final FaceDetector m44588e() {
        return (FaceDetector) this.faceDetector.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final TextRecognizer m44589f() {
        return (TextRecognizer) this.textDetector.getValue();
    }
}

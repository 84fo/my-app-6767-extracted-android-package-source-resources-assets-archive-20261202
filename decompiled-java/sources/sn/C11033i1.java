package sn;

import android.graphics.BitmapFactory;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p457tb.C11296m;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.i1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lsn/i1;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "imagePath", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/mlkit/vision/text/TextRecognizer;", "a", "Lzt/h;", "c", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "textDetector", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11033i1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h textDetector = C13941i.m52686a(new Function0() { // from class: sn.h1
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11033i1.m43472d();
        }
    });

    /* JADX INFO: renamed from: d */
    public static final TextRecognizer m43472d() {
        TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m43473b(@NotNull String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        try {
            InputImage inputImageFromBitmap = InputImage.fromBitmap(BitmapFactory.decodeFile(imagePath), 0);
            Intrinsics.checkNotNullExpressionValue(inputImageFromBitmap, "fromBitmap(...)");
            Task<Text> taskProcess = m43474c().process(inputImageFromBitmap);
            Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
            try {
                C11296m.m44267a(taskProcess);
            } catch (ExecutionException unused) {
            }
            return taskProcess.getResult().getText();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final TextRecognizer m43474c() {
        return (TextRecognizer) this.textDetector.getValue();
    }
}

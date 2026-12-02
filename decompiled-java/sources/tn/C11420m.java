package tn;

import android.graphics.Rect;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import eu.InterfaceC4681b;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11025g;
import sn.InterfaceC11041l0;
import sn.MrzExtraction;

/* JADX INFO: renamed from: tn.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Ltn/m;", "Ltn/e;", "<init>", "()V", "Lsn/l0;", "image", "Landroid/graphics/Rect;", "viewfinderRect", "Lzt/n;", "Ltn/a;", "a", "(Lsn/l0;Landroid/graphics/Rect;Leu/b;)Ljava/lang/Object;", "Lcom/google/mlkit/vision/text/TextRecognizer;", "Lzt/h;", "c", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "textDetector", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11420m implements InterfaceC11412e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h textDetector = C13941i.m52686a(new Function0() { // from class: tn.l
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11420m.m44597d();
        }
    });

    /* JADX INFO: renamed from: c */
    private final TextRecognizer m44596c() {
        return (TextRecognizer) this.textDetector.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final TextRecognizer m44597d() {
        TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    @Override // tn.InterfaceC11412e
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44580a(@NotNull InterfaceC11041l0 interfaceC11041l0, @Nullable Rect rect, @NotNull InterfaceC4681b<? super C13946n<? extends AbstractC11408a>> interfaceC4681b) {
        Task<Text> taskProcess = m44596c().process(interfaceC11041l0.mo43488c());
        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
        try {
            String text = taskProcess.getResult().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (Intrinsics.m30301c(text, BuildConfig.FLAVOR)) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            MrzExtraction c11055s0M43531e = MrzExtraction.INSTANCE.m43531e(text);
            if (c11055s0M43531e == null) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(new AbstractC11408a.a(new AbstractC11025g.MrzBarcodeInfo(c11055s0M43531e.getRawText(), c11055s0M43531e.getIdentificationNumber(), c11055s0M43531e.getBirthdate(), c11055s0M43531e.getExpirationDate())));
        } catch (ExecutionException unused) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new AbstractC11409b.b()));
        }
    }
}

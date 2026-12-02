package tn;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.common.InputImage;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p059cs.InterfaceC3447a;
import p634zt.C13946n;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: tn.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Ltn/n;", "Lcs/a;", "Lcom/google/mlkit/vision/common/InputImage;", "inputImage", "Lzt/n;", "Ltn/a;", "b", "(Lcom/google/mlkit/vision/common/InputImage;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "close", "()V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11421n extends InterfaceC3447a {
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m44598b(@NotNull InputImage inputImage, @NotNull InterfaceC4681b<? super C13946n<? extends AbstractC11408a>> interfaceC4681b);

    void close();
}

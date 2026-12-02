package np;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p059cs.InterfaceC3447a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.f0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m29992d2 = {"Lnp/f0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "inquiry-dynamic-feature_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8939f0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8939f0 f34094a = new C8939f0();

    /* JADX INFO: renamed from: a */
    public final void m36636a() throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = Class.forName("com.withpersona.sdk2.inquiry.extraction.impl.TextEntityExtractorImpl").newInstance();
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.types.ModelBackedExtractor");
            ((InterfaceC3447a) objNewInstance).m18301a();
        } catch (ClassNotFoundException unused) {
        }
    }
}

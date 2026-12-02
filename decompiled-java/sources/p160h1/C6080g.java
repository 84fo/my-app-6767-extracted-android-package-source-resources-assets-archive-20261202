package p160h1;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import p118f1.AbstractC4833u;
import p118f1.C4821q;
import p118f1.C4824r;
import p118f1.C4830t;
import p144g0.C5555r1;
import p298n1.C8583e;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h1.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m29992d2 = {"Lh1/g;", "Lh1/f;", "Lf1/u;", "outputOptions", "<init>", "(Lf1/u;)V", BuildConfig.FLAVOR, "a", "()J", "Lf1/u;", "b", "camera-video_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C6080g implements InterfaceC6079f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4833u outputOptions;

    public C6080g(@NotNull AbstractC4833u outputOptions) {
        Intrinsics.checkNotNullParameter(outputOptions, "outputOptions");
        this.outputOptions = outputOptions;
    }

    @Override // p160h1.InterfaceC6079f
    /* JADX INFO: renamed from: a */
    public long mo26596a() {
        try {
            AbstractC4833u abstractC4833u = this.outputOptions;
            if (abstractC4833u instanceof C4824r) {
                File parentFile = ((C4824r) abstractC4833u).m22832d().getParentFile();
                Intrinsics.checkNotNull(parentFile);
                return C8583e.m35296b(parentFile);
            }
            if (abstractC4833u instanceof C4830t) {
                Uri uriM22972d = ((C4830t) abstractC4833u).m22972d();
                Intrinsics.checkNotNullExpressionValue(uriM22972d, "getCollectionUri(...)");
                return C8583e.m35298d(uriM22972d);
            }
            if (abstractC4833u instanceof C4821q) {
                return Long.MAX_VALUE;
            }
            throw new AssertionError("Unknown OutputOptions: " + this.outputOptions);
        } catch (RuntimeException e10) {
            C5555r1.m25301m("OutputStorageImpl", "Fail to access the available bytes.", e10);
            return Long.MAX_VALUE;
        }
    }
}

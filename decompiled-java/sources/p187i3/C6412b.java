package p187i3;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p120f3.AbstractC4868f;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i3.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, m29992d2 = {"Li3/b;", "Lf3/f;", BuildConfig.FLAVOR, "errorMessage", "<init>", "(Ljava/lang/CharSequence;)V", "d", "a", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6412b extends AbstractC4868f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6412b(@NotNull CharSequence errorMessage) {
        super("androidx.credentials.TYPE_E2EE_UNAVAILABLE_EXCEPTION", errorMessage);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
    }
}

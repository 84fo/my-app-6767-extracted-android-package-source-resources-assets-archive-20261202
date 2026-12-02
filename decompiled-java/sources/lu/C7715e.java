package lu;

import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayOutputStream;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lu.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Llu/e;", "Ljava/io/ByteArrayOutputStream;", BuildConfig.FLAVOR, "size", "<init>", "(I)V", BuildConfig.FLAVOR, "a", "()[B", "buffer", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7715e extends ByteArrayOutputStream {
    public C7715e(int i10) {
        super(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m31852a() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        Intrinsics.checkNotNullExpressionValue(buf, "buf");
        return buf;
    }
}

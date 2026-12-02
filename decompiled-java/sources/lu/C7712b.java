package lu;

import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lu.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", BuildConfig.FLAVOR, "bufferSize", BuildConfig.FLAVOR, "a", "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", BuildConfig.FLAVOR, "c", "(Ljava/io/InputStream;)[B", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7712b {
    /* JADX INFO: renamed from: a */
    public static final long m31846a(@NotNull InputStream inputStream, @NotNull OutputStream out, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(bArr, 0, i11);
            j10 += (long) i11;
            i11 = inputStream.read(bArr);
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m31847b(InputStream inputStream, OutputStream outputStream, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return m31846a(inputStream, outputStream, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final byte[] m31848c(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m31847b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}

package p366po;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileInputStream;
import lu.C7713c;
import mv.AbstractC8399g0;
import mv.C8389b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p115ew.InterfaceC4724f;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;
import su.C11119b;

/* JADX INFO: renamed from: po.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m29992d2 = {"Lpo/e;", "Lmv/g0;", "Ljava/io/File;", "file", "Lmv/b0;", "mediaType", "<init>", "(Ljava/io/File;Lmv/b0;)V", "b", "()Lmv/b0;", BuildConfig.FLAVOR, "a", "()J", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/f;)V", "Ldv/p0;", BuildConfig.FLAVOR, "i", "()Ldv/p0;", "c", "Ljava/io/File;", "d", "Lmv/b0;", "Ldv/c0;", "e", "Ldv/c0;", "flow", "f", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10094e extends AbstractC8399g0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final C8389b0 mediaType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<Integer> flow;

    public C10094e(@NotNull File file, @Nullable C8389b0 c8389b0) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.mediaType = c8389b0;
        this.flow = C3941r0.m20075a(0);
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: a */
    public long mo34225a() {
        return this.file.length();
    }

    @Override // mv.AbstractC8399g0
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public C8389b0 getMediaType() {
        return this.mediaType;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: h */
    public void mo34228h(@NotNull InterfaceC4724f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        float length = this.file.length();
        byte[] bArr = new byte[Barcode.FORMAT_PDF417];
        FileInputStream fileInputStream = new FileInputStream(this.file);
        try {
            int i10 = fileInputStream.read(bArr);
            long j10 = 0;
            int i11 = 0;
            while (i10 != -1) {
                j10 += (long) i10;
                sink.write(bArr, 0, i10);
                i10 = fileInputStream.read(bArr);
                int iM43761d = C11119b.m43761d((j10 / length) * 100.0f);
                if (iM43761d - i11 > 1 || iM43761d >= 100) {
                    this.flow.mo19922a(Integer.valueOf(iM43761d));
                    i11 = iM43761d;
                }
            }
            Unit unit = Unit.f28062a;
            C7713c.m31849a(fileInputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final InterfaceC3937p0<Integer> m40275i() {
        return C3924j.m20000a(this.flow);
    }
}

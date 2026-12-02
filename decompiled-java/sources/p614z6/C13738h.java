package p614z6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "width", "height", "Lz6/g;", "a", "(II)Lz6/g;", BuildConfig.FLAVOR, "b", "(Lz6/g;)Z", "isOriginal", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13738h {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Size m52265a(int i10, int i11) {
        return new Size(InterfaceC13731a.a.m52250a(C13732b.m52256a(i10)), InterfaceC13731a.a.m52250a(C13732b.m52256a(i11)));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m52266b(@NotNull Size size) {
        return Intrinsics.m30301c(size, Size.f50129d);
    }
}

package p143g;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p158h.C6066e;
import p158h.C6067f;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lh/f$h;", "mediaType", BuildConfig.FLAVOR, "maxItems", BuildConfig.FLAVOR, "isOrderedSelection", "Lh/f$b;", "defaultTab", "Lg/j;", "a", "(Lh/f$h;IZLh/f$b;)Lg/j;", "activity"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C5484k {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C5483j m25007a(@NotNull C6067f.h mediaType, int i10, boolean z10, @NotNull C6067f.b defaultTab) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        return new C5483j.a().m25005d(mediaType).m25004c(i10).m25006e(z10).m25003b(defaultTab).m25002a();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5483j m25008b(C6067f.h hVar, int i10, boolean z10, C6067f.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = C6067f.c.f23345a;
        }
        if ((i11 & 2) != 0) {
            i10 = C6066e.INSTANCE.m26541a();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        if ((i11 & 8) != 0) {
            bVar = C6067f.b.a.f23343a;
        }
        return m25007a(hVar, i10, z10, bVar);
    }
}

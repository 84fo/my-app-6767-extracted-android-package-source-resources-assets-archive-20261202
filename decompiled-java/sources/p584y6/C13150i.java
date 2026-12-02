package p584y6;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p069d7.AbstractC3585c;
import p124f7.C4949d;
import p265l6.C7462m;
import p265l6.Extras;
import p265l6.InterfaceC7468s;
import p614z6.C13738h;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7246a0;

/* JADX INFO: renamed from: y6.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u000e\u0010\u000f\" \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012\"\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\r*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001e\u001a\u00020\u0014*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010\u001e\u001a\u00020\u0014*\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0015\u0010#\u001a\u00020\u0001*\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\"\"\u0015\u0010&\u001a\u00020\u0001*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m29992d2 = {"Ly6/g$a;", BuildConfig.FLAVOR, "enable", "c", "(Ly6/g$a;Z)Ly6/g$a;", "Ll6/s$a;", "b", "(Ll6/s$a;Z)Ll6/s$a;", BuildConfig.FLAVOR, "Ld7/c;", "transformations", "j", "(Ly6/g$a;[Ld7/c;)Ly6/g$a;", BuildConfig.FLAVOR, "i", "(Ly6/g$a;Ljava/util/List;)Ly6/g$a;", "Ll6/l$c;", "a", "Ll6/l$c;", "transformationsKey", "Lz6/g;", "maxBitmapSizeKey", "addLastModifiedToFileCacheKeyKey", "d", "allowConversionToBitmapKey", "Ly6/g;", "h", "(Ly6/g;)Ljava/util/List;", "f", "(Ly6/g;)Lz6/g;", "maxBitmapSize", "Ly6/p;", "g", "(Ly6/p;)Lz6/g;", "(Ly6/p;)Z", "addLastModifiedToFileCacheKey", "e", "(Ly6/g;)Z", "allowConversionToBitmap", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13150i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Extras.c<List<AbstractC3585c>> f48280a = new Extras.c<>(C7220p.m30215k());

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Extras.c<Size> f48281b = new Extras.c<>(C13738h.m52265a(Barcode.FORMAT_AZTEC, Barcode.FORMAT_AZTEC));

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Extras.c<Boolean> f48282c = new Extras.c<>(Boolean.FALSE);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final Extras.c<Boolean> f48283d = new Extras.c<>(Boolean.TRUE);

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC7468s.a m50316b(@NotNull InterfaceC7468s.a aVar, boolean z10) {
        return C13151j.m50328c(aVar, z10 ? MlKitException.CODE_SCANNER_UNAVAILABLE : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final ImageRequest.a m50317c(@NotNull ImageRequest.a aVar, boolean z10) {
        return C13151j.m50329d(aVar, z10 ? MlKitException.CODE_SCANNER_UNAVAILABLE : 0);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m50318d(@NotNull Options options) {
        return ((Boolean) C7462m.m31120b(options, f48282c)).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m50319e(@NotNull ImageRequest imageRequest) {
        return ((Boolean) C7462m.m31119a(imageRequest, f48283d)).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Size m50320f(@NotNull ImageRequest imageRequest) {
        return (Size) C7462m.m31119a(imageRequest, f48281b);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final Size m50321g(@NotNull Options options) {
        return (Size) C7462m.m31120b(options, f48281b);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final List<AbstractC3585c> m50322h(@NotNull ImageRequest imageRequest) {
        return (List) C7462m.m31119a(imageRequest, f48280a);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final ImageRequest.a m50323i(@NotNull ImageRequest.a aVar, @NotNull List<? extends AbstractC3585c> list) {
        aVar.m50272h().m31117b(f48280a, C4949d.m23725c(list));
        final C7246a0 c7246a0 = new C7246a0();
        aVar.m50275k("coil#transformations", CollectionsKt.m30042m0(list, null, null, null, 0, null, new Function1() { // from class: y6.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13150i.m50325k(c7246a0, (AbstractC3585c) obj);
            }
        }, 31, null));
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final ImageRequest.a m50324j(@NotNull ImageRequest.a aVar, @NotNull AbstractC3585c... abstractC3585cArr) {
        return m50323i(aVar, C7214m.m30190j0(abstractC3585cArr));
    }

    /* JADX INFO: renamed from: k */
    public static final CharSequence m50325k(C7246a0 c7246a0, AbstractC3585c abstractC3585c) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = c7246a0.f28152a;
        c7246a0.f28152a = i10 + 1;
        sb2.append(i10);
        sb2.append(':');
        sb2.append(abstractC3585c.getCacheKey());
        return sb2.toString();
    }
}

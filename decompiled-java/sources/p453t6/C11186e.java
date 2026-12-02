package p453t6;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4958h0;
import p124f7.InterfaceC4972u;
import p265l6.AbstractC7458j;
import p265l6.BitmapImage;
import p265l6.InterfaceC7468s;
import p303n6.EnumC8613f;
import p378q6.C10234a;
import p378q6.InterfaceC10237d;
import p584y6.C13150i;
import p584y6.EnumC13144c;
import p584y6.ImageRequest;
import p584y6.InterfaceC13159r;
import p584y6.Options;
import p584y6.SuccessResult;
import p614z6.C13738h;
import p614z6.EnumC13733c;
import p614z6.EnumC13736f;
import p614z6.InterfaceC13731a;
import p614z6.Size;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J7\u0010)\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0018\u00100\u001a\u00020\u001d*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00064"}, m29992d2 = {"Lt6/e;", BuildConfig.FLAVOR, "Ll6/s;", "imageLoader", "Ly6/r;", "requestService", "Lf7/u;", "logger", "<init>", "(Ll6/s;Ly6/r;Lf7/u;)V", "Ly6/g;", "request", "mappedData", "Ly6/p;", "options", "Ll6/j;", "eventListener", "Lt6/d$b;", "f", "(Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;)Lt6/d$b;", "cacheKey", "Lz6/g;", "size", "Lz6/f;", "scale", "Lt6/d$c;", "a", "(Ly6/g;Lt6/d$b;Lz6/g;Lz6/f;)Lt6/d$c;", "cacheValue", BuildConfig.FLAVOR, "c", "(Ly6/g;Lt6/d$b;Lt6/d$c;Lz6/g;Lz6/f;)Z", "Lq6/a$b;", "result", "h", "(Lt6/d$b;Ly6/g;Lq6/a$b;)Z", "Lq6/d$a;", "chain", "Ly6/t;", "g", "(Lq6/d$a;Ly6/g;Lt6/d$b;Lt6/d$c;)Ly6/t;", "d", "Ll6/s;", "b", "Ly6/r;", "Lf7/u;", "e", "(Lt6/d$c;)Z", "isSampled", BuildConfig.FLAVOR, "(Lt6/d$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11186e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13159r requestService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC4972u logger;

    /* JADX INFO: renamed from: t6.e$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41454a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41455b;

        static {
            int[] iArr = new int[EnumC13736f.values().length];
            try {
                iArr[EnumC13736f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13736f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41454a = iArr;
            int[] iArr2 = new int[EnumC13733c.values().length];
            try {
                iArr2[EnumC13733c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC13733c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f41455b = iArr2;
        }
    }

    public C11186e(@NotNull InterfaceC7468s interfaceC7468s, @NotNull InterfaceC13159r interfaceC13159r, @Nullable InterfaceC4972u interfaceC4972u) {
        this.imageLoader = interfaceC7468s;
        this.requestService = interfaceC13159r;
        this.logger = interfaceC4972u;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC11185d.Value m44012a(@NotNull ImageRequest request, @NotNull InterfaceC11185d.Key cacheKey, @NotNull Size size, @NotNull EnumC13736f scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        InterfaceC11185d interfaceC11185dMo31126e = this.imageLoader.mo31126e();
        InterfaceC11185d.Value valueMo43997a = interfaceC11185dMo31126e != null ? interfaceC11185dMo31126e.mo43997a(cacheKey) : null;
        if (valueMo43997a == null || !m44014c(request, cacheKey, valueMo43997a, size, scale)) {
            return null;
        }
        return valueMo43997a;
    }

    /* JADX INFO: renamed from: b */
    public final String m44013b(InterfaceC11185d.Value value) {
        Object obj = value.m44010a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44014c(@NotNull ImageRequest request, @NotNull InterfaceC11185d.Key cacheKey, @NotNull InterfaceC11185d.Value cacheValue, @NotNull Size size, @NotNull EnumC13736f scale) {
        if (this.requestService.mo50213e(request, cacheValue)) {
            return m44015d(request, cacheKey, cacheValue, size, scale);
        }
        InterfaceC4972u interfaceC4972u = this.logger;
        if (interfaceC4972u == null) {
            return false;
        }
        InterfaceC4972u.a aVar = InterfaceC4972u.a.Debug;
        if (interfaceC4972u.m23786a().compareTo(aVar) > 0) {
            return false;
        }
        interfaceC4972u.m23787b("MemoryCacheService", aVar, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m44015d(ImageRequest request, InterfaceC11185d.Key cacheKey, InterfaceC11185d.Value cacheValue, Size size, EnumC13736f scale) {
        int iAbs;
        String str = cacheKey.m44009a().get("coil#size");
        if (str != null) {
            if (Intrinsics.m30301c(str, size.toString())) {
                return true;
            }
            InterfaceC4972u interfaceC4972u = this.logger;
            if (interfaceC4972u != null) {
                InterfaceC4972u.a aVar = InterfaceC4972u.a.Debug;
                if (interfaceC4972u.m23786a().compareTo(aVar) <= 0) {
                    interfaceC4972u.m23787b("MemoryCacheService", aVar, request.getData() + ": Memory cached image's size (" + str + ") does not exactly match the target size (" + size + ").", null);
                }
            }
            return false;
        }
        if (!m44016e(cacheValue) && (C13738h.m52266b(size) || request.getPrecision() == EnumC13733c.INEXACT)) {
            return true;
        }
        int width = cacheValue.getImage().getWidth();
        int height = cacheValue.getImage().getHeight();
        Size sizeM50320f = cacheValue.getImage() instanceof BitmapImage ? C13150i.m50320f(request) : Size.f50129d;
        InterfaceC13731a interfaceC13731aM52264d = size.m52264d();
        int px = interfaceC13731aM52264d instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52264d).getPx() : Integer.MAX_VALUE;
        InterfaceC13731a interfaceC13731aM52264d2 = sizeM50320f.m52264d();
        int iMin = Math.min(px, interfaceC13731aM52264d2 instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52264d2).getPx() : Integer.MAX_VALUE);
        InterfaceC13731a interfaceC13731aM52263c = size.m52263c();
        int px2 = interfaceC13731aM52263c instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52263c).getPx() : Integer.MAX_VALUE;
        InterfaceC13731a interfaceC13731aM52263c2 = sizeM50320f.m52263c();
        int iMin2 = Math.min(px2, interfaceC13731aM52263c2 instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52263c2).getPx() : Integer.MAX_VALUE);
        double d10 = ((double) iMin) / ((double) width);
        double d11 = ((double) iMin2) / ((double) height);
        int i10 = b.f41454a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? EnumC13736f.FIT : scale).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new C13944l();
            }
            if (d10 < d11) {
                iAbs = Math.abs(iMin - width);
            } else {
                iAbs = Math.abs(iMin2 - height);
                d10 = d11;
            }
        } else if (d10 > d11) {
            iAbs = Math.abs(iMin - width);
        } else {
            iAbs = Math.abs(iMin2 - height);
            d10 = d11;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i11 = b.f41455b[request.getPrecision().ordinal()];
        if (i11 == 1) {
            if (d10 == 1.0d) {
                return true;
            }
            InterfaceC4972u interfaceC4972u2 = this.logger;
            if (interfaceC4972u2 != null) {
                InterfaceC4972u.a aVar2 = InterfaceC4972u.a.Debug;
                if (interfaceC4972u2.m23786a().compareTo(aVar2) <= 0) {
                    interfaceC4972u2.m23787b("MemoryCacheService", aVar2, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") does not exactly match the target size (" + iMin + ", " + iMin2 + ").", null);
                }
            }
            return false;
        }
        if (i11 != 2) {
            throw new C13944l();
        }
        if (d10 <= 1.0d) {
            return true;
        }
        InterfaceC4972u interfaceC4972u3 = this.logger;
        if (interfaceC4972u3 != null) {
            InterfaceC4972u.a aVar3 = InterfaceC4972u.a.Debug;
            if (interfaceC4972u3.m23786a().compareTo(aVar3) <= 0) {
                interfaceC4972u3.m23787b("MemoryCacheService", aVar3, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") is smaller than the target size (" + iMin + ", " + iMin2 + ").", null);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m44016e(InterfaceC11185d.Value value) {
        Object obj = value.m44010a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final InterfaceC11185d.Key m44017f(@NotNull ImageRequest request, @NotNull Object mappedData, @NotNull Options options, @NotNull AbstractC7458j eventListener) {
        if (request.getMemoryCachePolicy() == EnumC13144c.DISABLED) {
            return null;
        }
        if (request.getMemoryCacheKey() != null) {
            return new InterfaceC11185d.Key(request.getMemoryCacheKey(), request.m50255r());
        }
        eventListener.m31098j(request, mappedData);
        String strM23752q = C4958h0.m23752q(this.imageLoader.getComponents(), mappedData, options, this.logger, "MemoryCacheService");
        eventListener.m31097i(request, strM23752q);
        if (strM23752q == null) {
            return null;
        }
        if (C13150i.m50322h(request).isEmpty()) {
            return new InterfaceC11185d.Key(strM23752q, request.m50255r());
        }
        Map mapM30132y = C7211k0.m30132y(request.m50255r());
        mapM30132y.put("coil#size", options.getSize().toString());
        return new InterfaceC11185d.Key(strM23752q, mapM30132y);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final SuccessResult m44018g(@NotNull InterfaceC10237d.a chain, @NotNull ImageRequest request, @NotNull InterfaceC11185d.Key cacheKey, @NotNull InterfaceC11185d.Value cacheValue) {
        return new SuccessResult(cacheValue.getImage(), request, EnumC8613f.MEMORY_CACHE, cacheKey, m44013b(cacheValue), m44016e(cacheValue), C4958h0.m23751p(chain));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m44019h(@Nullable InterfaceC11185d.Key cacheKey, @NotNull ImageRequest request, @NotNull C10234a.ExecuteResult result) {
        InterfaceC11185d interfaceC11185dMo31126e;
        if (cacheKey == null || !request.getMemoryCachePolicy().getWriteEnabled() || !result.getImage().getShareable() || (interfaceC11185dMo31126e = this.imageLoader.mo31126e()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
        String diskCacheKey = result.getDiskCacheKey();
        if (diskCacheKey != null) {
            linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
        }
        interfaceC11185dMo31126e.mo44002g(cacheKey, new InterfaceC11185d.Value(result.getImage(), linkedHashMap));
        return true;
    }
}

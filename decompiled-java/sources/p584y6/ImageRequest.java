package p584y6;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p043c7.InterfaceC1493c;
import p115ew.AbstractC4734k;
import p124f7.C4949d;
import p124f7.C4953f;
import p124f7.C4958h0;
import p124f7.C4965n;
import p265l6.Extras;
import p265l6.InterfaceC7463n;
import p303n6.InterfaceC8616i;
import p359p6.InterfaceC9960j;
import p453t6.InterfaceC11185d;
import p575xu.InterfaceC12969c;
import p614z6.C13738h;
import p614z6.C13740j;
import p614z6.EnumC13733c;
import p614z6.EnumC13736f;
import p614z6.InterfaceC13739i;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.g, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\u0018\u00002\u00020\u0001:\u0004HE76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bH\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010CR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010CR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bS\u0010bR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bg\u0010d\u001a\u0004\bg\u0010fR\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b^\u0010d\u001a\u0004\bP\u0010fR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b[\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\b`\u0010jR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bR\u0010l\u001a\u0004\bm\u0010nR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bU\u0010o\u001a\u0004\bp\u0010qR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bi\u0010o\u001a\u0004\br\u0010qR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bk\u0010o\u001a\u0004\bs\u0010qR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bm\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\by\u0010{\u001a\u0004\bw\u0010|R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bu\u0010}\u001a\u0004\bc\u0010~R\u0018\u0010/\u001a\u00020.8\u0006¢\u0006\r\n\u0004\bK\u0010\u007f\u001a\u0005\bY\u0010\u0080\u0001R\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b9\u0010\u0081\u0001\u001a\u0005\bW\u0010\u0082\u0001¨\u0006\u0083\u0001"}, m29992d2 = {"Ly6/g;", BuildConfig.FLAVOR, "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Lc7/c;", "target", "Ly6/g$d;", "listener", BuildConfig.FLAVOR, "memoryCacheKey", BuildConfig.FLAVOR, "memoryCacheKeyExtras", "diskCacheKey", "Lew/k;", "fileSystem", "Lkotlin/Pair;", "Lp6/j$a;", "Lxu/c;", "fetcherFactory", "Ln6/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Ly6/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lt6/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Ll6/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lz6/i;", "sizeResolver", "Lz6/f;", "scale", "Lz6/c;", "precision", "Ll6/l;", "extras", "Ly6/g$c;", "defined", "Ly6/g$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lc7/c;Ly6/g$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lew/k;Lkotlin/Pair;Ln6/i$a;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ly6/c;Ly6/c;Ly6/c;Lt6/d$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lz6/i;Lz6/f;Lz6/c;Ll6/l;Ly6/g$c;Ly6/g$b;)V", "B", "()Ll6/n;", "a", "b", "Ly6/g$a;", "z", "(Landroid/content/Context;)Ly6/g$a;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lc7/c;", "y", "()Lc7/c;", "Ly6/g$d;", "p", "()Ly6/g$d;", "e", "Ljava/lang/String;", "q", "f", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "g", "i", "h", "Lew/k;", "n", "()Lew/k;", "Lkotlin/Pair;", "m", "()Lkotlin/Pair;", "j", "Ln6/i$a;", "()Ln6/i$a;", "k", "Lkotlin/coroutines/CoroutineContext;", "o", "()Lkotlin/coroutines/CoroutineContext;", "l", "Ly6/c;", "s", "()Ly6/c;", "t", "Lt6/d$b;", "u", "()Lt6/d$b;", "Lkotlin/jvm/functions/Function1;", "getPlaceholderFactory", "()Lkotlin/jvm/functions/Function1;", "getErrorFactory", "getFallbackFactory", "Lz6/i;", "x", "()Lz6/i;", "v", "Lz6/f;", "w", "()Lz6/f;", "Lz6/c;", "()Lz6/c;", "Ll6/l;", "()Ll6/l;", "Ly6/g$c;", "()Ly6/g$c;", "Ly6/g$b;", "()Ly6/g$b;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ImageRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Object data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC1493c target;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final d listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String memoryCacheKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> memoryCacheKeyExtras;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String diskCacheKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Pair<InterfaceC9960j.a<?>, InterfaceC12969c<?>> fetcherFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC8616i.a decoderFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final CoroutineContext interceptorCoroutineContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final CoroutineContext fetcherCoroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final CoroutineContext decoderCoroutineContext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c memoryCachePolicy;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c diskCachePolicy;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c networkCachePolicy;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC11185d.Key placeholderMemoryCacheKey;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<ImageRequest, InterfaceC7463n> placeholderFactory;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<ImageRequest, InterfaceC7463n> errorFactory;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<ImageRequest, InterfaceC7463n> fallbackFactory;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC13739i sizeResolver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13736f scale;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13733c precision;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final Extras extras;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    @NotNull
    public final Defined defined;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    @NotNull
    public final Defaults defaults;

    /* JADX INFO: renamed from: y6.g$c, reason: from toString */
    @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b(\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b2\u00101R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b4\u00105R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00105R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b.\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b8\u0010=\u001a\u0004\b6\u0010>¨\u0006?"}, m29992d2 = {"Ly6/g$c;", BuildConfig.FLAVOR, "Lew/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Ly6/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Ly6/g;", "Ll6/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lz6/i;", "sizeResolver", "Lz6/f;", "scale", "Lz6/c;", "precision", "<init>", "(Lew/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ly6/c;Ly6/c;Ly6/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lz6/i;Lz6/f;Lz6/c;)V", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Lew/k;", "f", "()Lew/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "g", "()Lkotlin/coroutines/CoroutineContext;", "c", "e", "d", "Ly6/c;", "h", "()Ly6/c;", "i", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "k", "Lz6/i;", "m", "()Lz6/i;", "l", "Lz6/f;", "()Lz6/f;", "Lz6/c;", "()Lz6/c;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Defined {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC4734k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC13144c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC13144c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC13144c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<ImageRequest, InterfaceC7463n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<ImageRequest, InterfaceC7463n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<ImageRequest, InterfaceC7463n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final InterfaceC13739i sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC13736f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC13733c precision;

        /* JADX WARN: Multi-variable type inference failed */
        public Defined(@Nullable AbstractC4734k abstractC4734k, @Nullable CoroutineContext coroutineContext, @Nullable CoroutineContext coroutineContext2, @Nullable CoroutineContext coroutineContext3, @Nullable EnumC13144c enumC13144c, @Nullable EnumC13144c enumC13144c2, @Nullable EnumC13144c enumC13144c3, @Nullable Function1<? super ImageRequest, ? extends InterfaceC7463n> function1, @Nullable Function1<? super ImageRequest, ? extends InterfaceC7463n> function2, @Nullable Function1<? super ImageRequest, ? extends InterfaceC7463n> function3, @Nullable InterfaceC13739i interfaceC13739i, @Nullable EnumC13736f enumC13736f, @Nullable EnumC13733c enumC13733c) {
            this.fileSystem = abstractC4734k;
            this.interceptorCoroutineContext = coroutineContext;
            this.fetcherCoroutineContext = coroutineContext2;
            this.decoderCoroutineContext = coroutineContext3;
            this.memoryCachePolicy = enumC13144c;
            this.diskCachePolicy = enumC13144c2;
            this.networkCachePolicy = enumC13144c3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = interfaceC13739i;
            this.scale = enumC13736f;
            this.precision = enumC13733c;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final EnumC13144c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final Function1<ImageRequest, InterfaceC7463n> m50304c() {
            return this.errorFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final Function1<ImageRequest, InterfaceC7463n> m50305d() {
            return this.fallbackFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) other;
            return Intrinsics.m30301c(this.fileSystem, defined.fileSystem) && Intrinsics.m30301c(this.interceptorCoroutineContext, defined.interceptorCoroutineContext) && Intrinsics.m30301c(this.fetcherCoroutineContext, defined.fetcherCoroutineContext) && Intrinsics.m30301c(this.decoderCoroutineContext, defined.decoderCoroutineContext) && this.memoryCachePolicy == defined.memoryCachePolicy && this.diskCachePolicy == defined.diskCachePolicy && this.networkCachePolicy == defined.networkCachePolicy && Intrinsics.m30301c(this.placeholderFactory, defined.placeholderFactory) && Intrinsics.m30301c(this.errorFactory, defined.errorFactory) && Intrinsics.m30301c(this.fallbackFactory, defined.fallbackFactory) && Intrinsics.m30301c(this.sizeResolver, defined.sizeResolver) && this.scale == defined.scale && this.precision == defined.precision;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final AbstractC4734k getFileSystem() {
            return this.fileSystem;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final EnumC13144c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        public int hashCode() {
            AbstractC4734k abstractC4734k = this.fileSystem;
            int iHashCode = (abstractC4734k == null ? 0 : abstractC4734k.hashCode()) * 31;
            CoroutineContext coroutineContext = this.interceptorCoroutineContext;
            int iHashCode2 = (iHashCode + (coroutineContext == null ? 0 : coroutineContext.hashCode())) * 31;
            CoroutineContext coroutineContext2 = this.fetcherCoroutineContext;
            int iHashCode3 = (iHashCode2 + (coroutineContext2 == null ? 0 : coroutineContext2.hashCode())) * 31;
            CoroutineContext coroutineContext3 = this.decoderCoroutineContext;
            int iHashCode4 = (iHashCode3 + (coroutineContext3 == null ? 0 : coroutineContext3.hashCode())) * 31;
            EnumC13144c enumC13144c = this.memoryCachePolicy;
            int iHashCode5 = (iHashCode4 + (enumC13144c == null ? 0 : enumC13144c.hashCode())) * 31;
            EnumC13144c enumC13144c2 = this.diskCachePolicy;
            int iHashCode6 = (iHashCode5 + (enumC13144c2 == null ? 0 : enumC13144c2.hashCode())) * 31;
            EnumC13144c enumC13144c3 = this.networkCachePolicy;
            int iHashCode7 = (iHashCode6 + (enumC13144c3 == null ? 0 : enumC13144c3.hashCode())) * 31;
            Function1<ImageRequest, InterfaceC7463n> function1 = this.placeholderFactory;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<ImageRequest, InterfaceC7463n> function2 = this.errorFactory;
            int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1<ImageRequest, InterfaceC7463n> function3 = this.fallbackFactory;
            int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
            InterfaceC13739i interfaceC13739i = this.sizeResolver;
            int iHashCode11 = (iHashCode10 + (interfaceC13739i == null ? 0 : interfaceC13739i.hashCode())) * 31;
            EnumC13736f enumC13736f = this.scale;
            int iHashCode12 = (iHashCode11 + (enumC13736f == null ? 0 : enumC13736f.hashCode())) * 31;
            EnumC13733c enumC13733c = this.precision;
            return iHashCode12 + (enumC13733c != null ? enumC13733c.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final EnumC13144c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        @Nullable
        /* JADX INFO: renamed from: j */
        public final Function1<ImageRequest, InterfaceC7463n> m50311j() {
            return this.placeholderFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final EnumC13733c getPrecision() {
            return this.precision;
        }

        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public final EnumC13736f getScale() {
            return this.scale;
        }

        @Nullable
        /* JADX INFO: renamed from: m, reason: from getter */
        public final InterfaceC13739i getSizeResolver() {
            return this.sizeResolver;
        }

        @NotNull
        public String toString() {
            return "Defined(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ')';
        }
    }

    /* JADX INFO: renamed from: y6.g$d */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m29992d2 = {"Ly6/g$d;", BuildConfig.FLAVOR, "Ly6/g;", "request", BuildConfig.FLAVOR, "c", "(Ly6/g;)V", "b", "Ly6/e;", "result", "d", "(Ly6/g;Ly6/e;)V", "Ly6/t;", "a", "(Ly6/g;Ly6/t;)V", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d {
        /* JADX INFO: renamed from: a */
        default void mo31089a(@NotNull ImageRequest request, @NotNull SuccessResult result) {
        }

        /* JADX INFO: renamed from: b */
        default void mo31090b(@NotNull ImageRequest request) {
        }

        /* JADX INFO: renamed from: c */
        default void mo31091c(@NotNull ImageRequest request) {
        }

        /* JADX INFO: renamed from: d */
        default void mo31092d(@NotNull ImageRequest request, @NotNull ErrorResult result) {
        }
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, InterfaceC1493c interfaceC1493c, d dVar, String str, Map map, String str2, AbstractC4734k abstractC4734k, Pair pair, InterfaceC8616i.a aVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, EnumC13144c enumC13144c, EnumC13144c enumC13144c2, EnumC13144c enumC13144c3, InterfaceC11185d.Key key, Function1 function1, Function1 function2, Function1 function3, InterfaceC13739i interfaceC13739i, EnumC13736f enumC13736f, EnumC13733c enumC13733c, Extras c7461l, Defined defined, Defaults defaults, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, interfaceC1493c, dVar, str, map, str2, abstractC4734k, pair, aVar, coroutineContext, coroutineContext2, coroutineContext3, enumC13144c, enumC13144c2, enumC13144c3, key, function1, function2, function3, interfaceC13739i, enumC13736f, enumC13733c, c7461l, defined, defaults);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ a m50236A(ImageRequest imageRequest, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = imageRequest.context;
        }
        return imageRequest.m50263z(context);
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public final InterfaceC7463n m50237B() {
        InterfaceC7463n interfaceC7463nInvoke = this.placeholderFactory.invoke(this);
        return interfaceC7463nInvoke == null ? this.defaults.m50298m().invoke(this) : interfaceC7463nInvoke;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC7463n m50238a() {
        InterfaceC7463n interfaceC7463nInvoke = this.errorFactory.invoke(this);
        return interfaceC7463nInvoke == null ? this.defaults.m50290e().invoke(this) : interfaceC7463nInvoke;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final InterfaceC7463n m50239b() {
        InterfaceC7463n interfaceC7463nInvoke = this.fallbackFactory.invoke(this);
        return interfaceC7463nInvoke == null ? this.defaults.m50292g().invoke(this) : interfaceC7463nInvoke;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final CoroutineContext getDecoderCoroutineContext() {
        return this.decoderCoroutineContext;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) other;
        return Intrinsics.m30301c(this.context, imageRequest.context) && Intrinsics.m30301c(this.data, imageRequest.data) && Intrinsics.m30301c(this.target, imageRequest.target) && Intrinsics.m30301c(this.listener, imageRequest.listener) && Intrinsics.m30301c(this.memoryCacheKey, imageRequest.memoryCacheKey) && Intrinsics.m30301c(this.memoryCacheKeyExtras, imageRequest.memoryCacheKeyExtras) && Intrinsics.m30301c(this.diskCacheKey, imageRequest.diskCacheKey) && Intrinsics.m30301c(this.fileSystem, imageRequest.fileSystem) && Intrinsics.m30301c(this.fetcherFactory, imageRequest.fetcherFactory) && Intrinsics.m30301c(this.decoderFactory, imageRequest.decoderFactory) && Intrinsics.m30301c(this.interceptorCoroutineContext, imageRequest.interceptorCoroutineContext) && Intrinsics.m30301c(this.fetcherCoroutineContext, imageRequest.fetcherCoroutineContext) && Intrinsics.m30301c(this.decoderCoroutineContext, imageRequest.decoderCoroutineContext) && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && Intrinsics.m30301c(this.placeholderMemoryCacheKey, imageRequest.placeholderMemoryCacheKey) && Intrinsics.m30301c(this.placeholderFactory, imageRequest.placeholderFactory) && Intrinsics.m30301c(this.errorFactory, imageRequest.errorFactory) && Intrinsics.m30301c(this.fallbackFactory, imageRequest.fallbackFactory) && Intrinsics.m30301c(this.sizeResolver, imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.precision == imageRequest.precision && Intrinsics.m30301c(this.extras, imageRequest.extras) && Intrinsics.m30301c(this.defined, imageRequest.defined) && Intrinsics.m30301c(this.defaults, imageRequest.defaults);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC8616i.a getDecoderFactory() {
        return this.decoderFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Defaults getDefaults() {
        return this.defaults;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Defined getDefined() {
        return this.defined;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        InterfaceC1493c interfaceC1493c = this.target;
        int iHashCode2 = (iHashCode + (interfaceC1493c == null ? 0 : interfaceC1493c.hashCode())) * 31;
        d dVar = this.listener;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.memoryCacheKey;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.memoryCacheKeyExtras.hashCode()) * 31;
        String str2 = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fileSystem.hashCode()) * 31;
        Pair<InterfaceC9960j.a<?>, InterfaceC12969c<?>> pair = this.fetcherFactory;
        int iHashCode6 = (iHashCode5 + (pair == null ? 0 : pair.hashCode())) * 31;
        InterfaceC8616i.a aVar = this.decoderFactory;
        int iHashCode7 = (((((((((((((iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31;
        InterfaceC11185d.Key key = this.placeholderMemoryCacheKey;
        return ((((((((((((((((((iHashCode7 + (key != null ? key.hashCode() : 0)) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode()) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final EnumC13144c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final CoroutineContext getFetcherCoroutineContext() {
        return this.fetcherCoroutineContext;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final Pair<InterfaceC9960j.a<?>, InterfaceC12969c<?>> m50250m() {
        return this.fetcherFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final AbstractC4734k getFileSystem() {
        return this.fileSystem;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final CoroutineContext getInterceptorCoroutineContext() {
        return this.interceptorCoroutineContext;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getListener() {
        return this.listener;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final Map<String, String> m50255r() {
        return this.memoryCacheKeyExtras;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final EnumC13144c getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final EnumC13144c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    @NotNull
    public String toString() {
        return "ImageRequest(context=" + this.context + ", data=" + this.data + ", target=" + this.target + ", listener=" + this.listener + ", memoryCacheKey=" + this.memoryCacheKey + ", memoryCacheKeyExtras=" + this.memoryCacheKeyExtras + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", fetcherFactory=" + this.fetcherFactory + ", decoderFactory=" + this.decoderFactory + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderMemoryCacheKey=" + this.placeholderMemoryCacheKey + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ", defined=" + this.defined + ", defaults=" + this.defaults + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final InterfaceC11185d.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final EnumC13733c getPrecision() {
        return this.precision;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final EnumC13736f getScale() {
        return this.scale;
    }

    @NotNull
    /* JADX INFO: renamed from: x, reason: from getter */
    public final InterfaceC13739i getSizeResolver() {
        return this.sizeResolver;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final InterfaceC1493c getTarget() {
        return this.target;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final a m50263z(@NotNull Context context) {
        return new a(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageRequest(Context context, Object obj, InterfaceC1493c interfaceC1493c, d dVar, String str, Map<String, String> map, String str2, AbstractC4734k abstractC4734k, Pair<? extends InterfaceC9960j.a<?>, ? extends InterfaceC12969c<?>> pair, InterfaceC8616i.a aVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, EnumC13144c enumC13144c, EnumC13144c enumC13144c2, EnumC13144c enumC13144c3, InterfaceC11185d.Key key, Function1<? super ImageRequest, ? extends InterfaceC7463n> function1, Function1<? super ImageRequest, ? extends InterfaceC7463n> function2, Function1<? super ImageRequest, ? extends InterfaceC7463n> function3, InterfaceC13739i interfaceC13739i, EnumC13736f enumC13736f, EnumC13733c enumC13733c, Extras c7461l, Defined defined, Defaults defaults) {
        this.context = context;
        this.data = obj;
        this.target = interfaceC1493c;
        this.listener = dVar;
        this.memoryCacheKey = str;
        this.memoryCacheKeyExtras = map;
        this.diskCacheKey = str2;
        this.fileSystem = abstractC4734k;
        this.fetcherFactory = pair;
        this.decoderFactory = aVar;
        this.interceptorCoroutineContext = coroutineContext;
        this.fetcherCoroutineContext = coroutineContext2;
        this.decoderCoroutineContext = coroutineContext3;
        this.memoryCachePolicy = enumC13144c;
        this.diskCachePolicy = enumC13144c2;
        this.networkCachePolicy = enumC13144c3;
        this.placeholderMemoryCacheKey = key;
        this.placeholderFactory = function1;
        this.errorFactory = function2;
        this.fallbackFactory = function3;
        this.sizeResolver = interfaceC13739i;
        this.scale = enumC13736f;
        this.precision = enumC13733c;
        this.extras = c7461l;
        this.defined = defined;
        this.defaults = defaults;
    }

    /* JADX INFO: renamed from: y6.g$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u0000 @2\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÃ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b1\u00105R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b:\u0010;R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b2\u0010;R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b7\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b:\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010E\u001a\u0004\b6\u0010F¨\u0006G"}, m29992d2 = {"Ly6/g$b;", BuildConfig.FLAVOR, "Lew/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Ly6/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Ly6/g;", "Ll6/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lz6/i;", "sizeResolver", "Lz6/f;", "scale", "Lz6/c;", "precision", "Ll6/l;", "extras", "<init>", "(Lew/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ly6/c;Ly6/c;Ly6/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lz6/i;Lz6/f;Lz6/c;Ll6/l;)V", "a", "(Lew/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ly6/c;Ly6/c;Ly6/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lz6/i;Lz6/f;Lz6/c;Ll6/l;)Ly6/g$b;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lew/k;", "i", "()Lew/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "j", "()Lkotlin/coroutines/CoroutineContext;", "c", "h", "d", "e", "Ly6/c;", "k", "()Ly6/c;", "f", "g", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "Lz6/i;", "p", "()Lz6/i;", "Lz6/f;", "o", "()Lz6/f;", "Lz6/c;", "n", "()Lz6/c;", "Ll6/l;", "()Ll6/l;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Defaults {

        /* JADX INFO: renamed from: p */
        @NotNull
        public static final Defaults f48251p = new Defaults(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC4734k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC13144c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC13144c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC13144c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<ImageRequest, InterfaceC7463n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<ImageRequest, InterfaceC7463n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<ImageRequest, InterfaceC7463n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC13739i sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC13736f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC13733c precision;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final Extras extras;

        /* JADX WARN: Multi-variable type inference failed */
        public Defaults(@NotNull AbstractC4734k abstractC4734k, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2, @NotNull CoroutineContext coroutineContext3, @NotNull EnumC13144c enumC13144c, @NotNull EnumC13144c enumC13144c2, @NotNull EnumC13144c enumC13144c3, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> function1, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> function2, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> function3, @NotNull InterfaceC13739i interfaceC13739i, @NotNull EnumC13736f enumC13736f, @NotNull EnumC13733c enumC13733c, @NotNull Extras c7461l) {
            this.fileSystem = abstractC4734k;
            this.interceptorCoroutineContext = coroutineContext;
            this.fetcherCoroutineContext = coroutineContext2;
            this.decoderCoroutineContext = coroutineContext3;
            this.memoryCachePolicy = enumC13144c;
            this.diskCachePolicy = enumC13144c2;
            this.networkCachePolicy = enumC13144c3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = interfaceC13739i;
            this.scale = enumC13736f;
            this.precision = enumC13733c;
            this.extras = c7461l;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Defaults m50287a(@NotNull AbstractC4734k fileSystem, @NotNull CoroutineContext interceptorCoroutineContext, @NotNull CoroutineContext fetcherCoroutineContext, @NotNull CoroutineContext decoderCoroutineContext, @NotNull EnumC13144c memoryCachePolicy, @NotNull EnumC13144c diskCachePolicy, @NotNull EnumC13144c networkCachePolicy, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> placeholderFactory, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> errorFactory, @NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> fallbackFactory, @NotNull InterfaceC13739i sizeResolver, @NotNull EnumC13736f scale, @NotNull EnumC13733c precision, @NotNull Extras extras) {
            return new Defaults(fileSystem, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, memoryCachePolicy, diskCachePolicy, networkCachePolicy, placeholderFactory, errorFactory, fallbackFactory, sizeResolver, scale, precision, extras);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final EnumC13144c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final Function1<ImageRequest, InterfaceC7463n> m50290e() {
            return this.errorFactory;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) other;
            return Intrinsics.m30301c(this.fileSystem, defaults.fileSystem) && Intrinsics.m30301c(this.interceptorCoroutineContext, defaults.interceptorCoroutineContext) && Intrinsics.m30301c(this.fetcherCoroutineContext, defaults.fetcherCoroutineContext) && Intrinsics.m30301c(this.decoderCoroutineContext, defaults.decoderCoroutineContext) && this.memoryCachePolicy == defaults.memoryCachePolicy && this.diskCachePolicy == defaults.diskCachePolicy && this.networkCachePolicy == defaults.networkCachePolicy && Intrinsics.m30301c(this.placeholderFactory, defaults.placeholderFactory) && Intrinsics.m30301c(this.errorFactory, defaults.errorFactory) && Intrinsics.m30301c(this.fallbackFactory, defaults.fallbackFactory) && Intrinsics.m30301c(this.sizeResolver, defaults.sizeResolver) && this.scale == defaults.scale && this.precision == defaults.precision && Intrinsics.m30301c(this.extras, defaults.extras);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Extras getExtras() {
            return this.extras;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final Function1<ImageRequest, InterfaceC7463n> m50292g() {
            return this.fallbackFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.fileSystem.hashCode() * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode();
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final AbstractC4734k getFileSystem() {
            return this.fileSystem;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final EnumC13144c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        @NotNull
        /* JADX INFO: renamed from: l, reason: from getter */
        public final EnumC13144c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        @NotNull
        /* JADX INFO: renamed from: m */
        public final Function1<ImageRequest, InterfaceC7463n> m50298m() {
            return this.placeholderFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: n, reason: from getter */
        public final EnumC13733c getPrecision() {
            return this.precision;
        }

        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public final EnumC13736f getScale() {
            return this.scale;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final InterfaceC13739i getSizeResolver() {
            return this.sizeResolver;
        }

        @NotNull
        public String toString() {
            return "Defaults(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ')';
        }

        public /* synthetic */ Defaults(AbstractC4734k abstractC4734k, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, EnumC13144c enumC13144c, EnumC13144c enumC13144c2, EnumC13144c enumC13144c3, Function1 function1, Function1 function2, Function1 function3, InterfaceC13739i interfaceC13739i, EnumC13736f enumC13736f, EnumC13733c enumC13733c, Extras c7461l, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? C4965n.m23776a() : abstractC4734k, (i10 & 2) != 0 ? C7242e.f28124a : coroutineContext, (i10 & 4) != 0 ? C4953f.m23735a() : coroutineContext2, (i10 & 8) != 0 ? C4953f.m23735a() : coroutineContext3, (i10 & 16) != 0 ? EnumC13144c.ENABLED : enumC13144c, (i10 & 32) != 0 ? EnumC13144c.ENABLED : enumC13144c2, (i10 & 64) != 0 ? EnumC13144c.ENABLED : enumC13144c3, (i10 & Barcode.FORMAT_ITF) != 0 ? C4958h0.m23746k() : function1, (i10 & Barcode.FORMAT_QR_CODE) != 0 ? C4958h0.m23746k() : function2, (i10 & Barcode.FORMAT_UPC_A) != 0 ? C4958h0.m23746k() : function3, (i10 & Barcode.FORMAT_UPC_E) != 0 ? InterfaceC13739i.f50133b : interfaceC13739i, (i10 & Barcode.FORMAT_PDF417) != 0 ? EnumC13736f.FIT : enumC13736f, (i10 & Barcode.FORMAT_AZTEC) != 0 ? EnumC13733c.EXACT : enumC13733c, (i10 & 8192) != 0 ? Extras.f28606c : c7461l);
        }
    }

    /* JADX INFO: renamed from: y6.g$a */
    @Metadata(m29991d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00105J\u0015\u00107\u001a\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b7\u00105J\u0017\u0010:\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020\u00002\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001080<¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0007¢\u0006\u0004\bC\u0010DR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010GR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010HR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010MR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010PR\u0016\u0010S\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010HR\u0018\u0010U\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010WR,\u0010]\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030Z\u0012\b\u0012\u0006\u0012\u0002\b\u00030[\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010aR\u0018\u0010g\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010fR\u0018\u0010i\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010fR\u0018\u0010l\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010kR&\u0010n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010mR&\u0010o\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010mR&\u0010p\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010mR\u0018\u0010s\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010HR \u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010{R\u0011\u0010\u007f\u001a\u00020}8F¢\u0006\u0006\u001a\u0004\bR\u0010~¨\u0006\u0080\u0001"}, m29992d2 = {"Ly6/g$a;", BuildConfig.FLAVOR, "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Ly6/g;", "request", "(Ly6/g;Landroid/content/Context;)V", "data", "c", "(Ljava/lang/Object;)Ly6/g$a;", "Lc7/c;", "target", "v", "(Lc7/c;)Ly6/g$a;", BuildConfig.FLAVOR, "key", "j", "(Ljava/lang/String;)Ly6/g$a;", "value", "k", "(Ljava/lang/String;Ljava/lang/String;)Ly6/g$a;", "f", BuildConfig.FLAVOR, "width", "height", "s", "(II)Ly6/g$a;", "Lz6/g;", "size", "t", "(Lz6/g;)Ly6/g$a;", "Lz6/i;", "resolver", "u", "(Lz6/i;)Ly6/g$a;", "Lz6/f;", "scale", "r", "(Lz6/f;)Ly6/g$a;", "Lz6/c;", "precision", "q", "(Lz6/c;)Ly6/g$a;", "Ln6/i$a;", "factory", "d", "(Ln6/i$a;)Ly6/g$a;", "Ly6/c;", "policy", "l", "(Ly6/c;)Ly6/g$a;", "g", "m", "Ll6/n;", "image", "o", "(Ll6/n;)Ly6/g$a;", "Lkotlin/Function1;", "n", "(Lkotlin/jvm/functions/Function1;)Ly6/g$a;", "Ly6/g$b;", "defaults", "e", "(Ly6/g$b;)Ly6/g$a;", "b", "()Ly6/g;", "a", "Landroid/content/Context;", "Ly6/g$b;", "Ljava/lang/Object;", "Lc7/c;", "Ly6/g$d;", "Ly6/g$d;", "listener", "Ljava/lang/String;", "memoryCacheKey", BuildConfig.FLAVOR, "Z", "memoryCacheKeyExtrasAreMutable", "h", "lazyMemoryCacheKeyExtras", "i", "diskCacheKey", "Lew/k;", "Lew/k;", "fileSystem", "Lkotlin/Pair;", "Lp6/j$a;", "Lxu/c;", "Lkotlin/Pair;", "fetcherFactory", "Ln6/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "p", "Ly6/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lt6/d$b;", "Lt6/d$b;", "placeholderMemoryCacheKey", "Lkotlin/jvm/functions/Function1;", "placeholderFactory", "errorFactory", "fallbackFactory", "w", "Lz6/i;", "sizeResolver", "x", "Lz6/f;", "y", "Lz6/c;", "z", "lazyExtras", BuildConfig.FLAVOR, "()Ljava/util/Map;", "memoryCacheKeyExtras", "Ll6/l$a;", "()Ll6/l$a;", "extras", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public Object data;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public InterfaceC1493c target;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public d listener;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public String memoryCacheKey;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean memoryCacheKeyExtrasAreMutable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public Object lazyMemoryCacheKeyExtras;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        public String diskCacheKey;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        public AbstractC4734k fileSystem;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        public Pair<? extends InterfaceC9960j.a<?>, ? extends InterfaceC12969c<?>> fetcherFactory;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        public InterfaceC8616i.a decoderFactory;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        public CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Nullable
        public CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @Nullable
        public CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @Nullable
        public EnumC13144c memoryCachePolicy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @Nullable
        public EnumC13144c diskCachePolicy;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @Nullable
        public EnumC13144c networkCachePolicy;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @Nullable
        public InterfaceC11185d.Key placeholderMemoryCacheKey;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @Nullable
        public Function1<? super ImageRequest, ? extends InterfaceC7463n> placeholderFactory;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @Nullable
        public Function1<? super ImageRequest, ? extends InterfaceC7463n> errorFactory;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @Nullable
        public Function1<? super ImageRequest, ? extends InterfaceC7463n> fallbackFactory;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @Nullable
        public InterfaceC13739i sizeResolver;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @Nullable
        public EnumC13736f scale;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @Nullable
        public EnumC13733c precision;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @NotNull
        public Object lazyExtras;

        public a(@NotNull Context context) {
            this.context = context;
            this.defaults = Defaults.f48251p;
            this.data = null;
            this.target = null;
            this.listener = null;
            this.memoryCacheKey = null;
            this.lazyMemoryCacheKeyExtras = C7211k0.m30117j();
            this.diskCacheKey = null;
            this.fileSystem = null;
            this.fetcherFactory = null;
            this.decoderFactory = null;
            this.interceptorCoroutineContext = null;
            this.fetcherCoroutineContext = null;
            this.decoderCoroutineContext = null;
            this.memoryCachePolicy = null;
            this.diskCachePolicy = null;
            this.networkCachePolicy = null;
            this.placeholderMemoryCacheKey = null;
            this.placeholderFactory = C4958h0.m23746k();
            this.errorFactory = C4958h0.m23746k();
            this.fallbackFactory = C4958h0.m23746k();
            this.sizeResolver = null;
            this.scale = null;
            this.precision = null;
            this.lazyExtras = Extras.f28606c;
        }

        /* JADX INFO: renamed from: p */
        public static final InterfaceC7463n m50265p(InterfaceC7463n interfaceC7463n, ImageRequest imageRequest) {
            return interfaceC7463n;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final ImageRequest m50266b() {
            Map mapM23726d;
            Extras c7461lM31116a;
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = C13154m.f48293a;
            }
            Object obj2 = obj;
            InterfaceC1493c interfaceC1493c = this.target;
            d dVar = this.listener;
            String str = this.memoryCacheKey;
            Object obj3 = this.lazyMemoryCacheKeyExtras;
            if (Intrinsics.m30301c(obj3, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapM23726d = C4949d.m23726d(C7260h0.m30363d(obj3));
            } else {
                if (!(obj3 instanceof Map)) {
                    throw new AssertionError();
                }
                mapM23726d = (Map) obj3;
            }
            Map map = mapM23726d;
            Intrinsics.m30302d(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.diskCacheKey;
            AbstractC4734k fileSystem = this.fileSystem;
            if (fileSystem == null) {
                fileSystem = this.defaults.getFileSystem();
            }
            AbstractC4734k abstractC4734k = fileSystem;
            Pair<? extends InterfaceC9960j.a<?>, ? extends InterfaceC12969c<?>> pair = this.fetcherFactory;
            InterfaceC8616i.a aVar = this.decoderFactory;
            EnumC13144c memoryCachePolicy = this.memoryCachePolicy;
            if (memoryCachePolicy == null) {
                memoryCachePolicy = this.defaults.getMemoryCachePolicy();
            }
            EnumC13144c enumC13144c = memoryCachePolicy;
            EnumC13144c diskCachePolicy = this.diskCachePolicy;
            if (diskCachePolicy == null) {
                diskCachePolicy = this.defaults.getDiskCachePolicy();
            }
            EnumC13144c enumC13144c2 = diskCachePolicy;
            EnumC13144c networkCachePolicy = this.networkCachePolicy;
            if (networkCachePolicy == null) {
                networkCachePolicy = this.defaults.getNetworkCachePolicy();
            }
            EnumC13144c enumC13144c3 = networkCachePolicy;
            CoroutineContext interceptorCoroutineContext = this.interceptorCoroutineContext;
            if (interceptorCoroutineContext == null) {
                interceptorCoroutineContext = this.defaults.getInterceptorCoroutineContext();
            }
            CoroutineContext coroutineContext = interceptorCoroutineContext;
            CoroutineContext fetcherCoroutineContext = this.fetcherCoroutineContext;
            if (fetcherCoroutineContext == null) {
                fetcherCoroutineContext = this.defaults.getFetcherCoroutineContext();
            }
            CoroutineContext coroutineContext2 = fetcherCoroutineContext;
            CoroutineContext decoderCoroutineContext = this.decoderCoroutineContext;
            if (decoderCoroutineContext == null) {
                decoderCoroutineContext = this.defaults.getDecoderCoroutineContext();
            }
            CoroutineContext coroutineContext3 = decoderCoroutineContext;
            InterfaceC11185d.Key key = this.placeholderMemoryCacheKey;
            Function1 function1M50298m = this.placeholderFactory;
            if (function1M50298m == null) {
                function1M50298m = this.defaults.m50298m();
            }
            Function1 function1 = function1M50298m;
            Function1 function1M50290e = this.errorFactory;
            if (function1M50290e == null) {
                function1M50290e = this.defaults.m50290e();
            }
            Function1 function2 = function1M50290e;
            Function1 function1M50292g = this.fallbackFactory;
            if (function1M50292g == null) {
                function1M50292g = this.defaults.m50292g();
            }
            Function1 function3 = function1M50292g;
            InterfaceC13739i sizeResolver = this.sizeResolver;
            if (sizeResolver == null) {
                sizeResolver = this.defaults.getSizeResolver();
            }
            InterfaceC13739i interfaceC13739i = sizeResolver;
            EnumC13736f scale = this.scale;
            if (scale == null) {
                scale = this.defaults.getScale();
            }
            EnumC13736f enumC13736f = scale;
            EnumC13733c precision = this.precision;
            if (precision == null) {
                precision = this.defaults.getPrecision();
            }
            EnumC13733c enumC13733c = precision;
            Object obj4 = this.lazyExtras;
            if (obj4 instanceof Extras.a) {
                c7461lM31116a = ((Extras.a) obj4).m31116a();
            } else {
                if (!(obj4 instanceof Extras)) {
                    throw new AssertionError();
                }
                c7461lM31116a = (Extras) obj4;
            }
            return new ImageRequest(context, obj2, interfaceC1493c, dVar, str, map, str2, abstractC4734k, pair, aVar, coroutineContext, coroutineContext2, coroutineContext3, enumC13144c, enumC13144c2, enumC13144c3, key, function1, function2, function3, interfaceC13739i, enumC13736f, enumC13733c, c7461lM31116a, new Defined(this.fileSystem, this.interceptorCoroutineContext, this.fetcherCoroutineContext, this.decoderCoroutineContext, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy, this.placeholderFactory, this.errorFactory, this.fallbackFactory, this.sizeResolver, this.scale, this.precision), this.defaults, null);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m50267c(@Nullable Object data) {
            this.data = data;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m50268d(@NotNull InterfaceC8616i.a factory) {
            this.decoderFactory = factory;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m50269e(@NotNull Defaults defaults) {
            this.defaults = defaults;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final a m50270f(@Nullable String key) {
            this.diskCacheKey = key;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final a m50271g(@NotNull EnumC13144c policy) {
            this.diskCachePolicy = policy;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final Extras.a m50272h() {
            Object obj = this.lazyExtras;
            if (obj instanceof Extras.a) {
                return (Extras.a) obj;
            }
            if (!(obj instanceof Extras)) {
                throw new AssertionError();
            }
            Extras.a aVarM31115d = ((Extras) obj).m31115d();
            this.lazyExtras = aVarM31115d;
            return aVarM31115d;
        }

        /* JADX INFO: renamed from: i */
        public final Map<String, String> m50273i() {
            Object objM30132y = this.lazyMemoryCacheKeyExtras;
            if (!Intrinsics.m30301c(objM30132y, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                if (!(objM30132y instanceof Map)) {
                    throw new AssertionError();
                }
                objM30132y = C7211k0.m30132y((Map) objM30132y);
                this.lazyMemoryCacheKeyExtras = objM30132y;
                this.memoryCacheKeyExtrasAreMutable = true;
            }
            Intrinsics.m30302d(objM30132y, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
            return C7260h0.m30363d(objM30132y);
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final a m50274j(@Nullable String key) {
            this.memoryCacheKey = key;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final a m50275k(@NotNull String key, @Nullable String value) {
            if (value != null) {
                m50273i().put(key, value);
                return this;
            }
            m50273i().remove(key);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: l */
        public final a m50276l(@NotNull EnumC13144c policy) {
            this.memoryCachePolicy = policy;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: m */
        public final a m50277m(@NotNull EnumC13144c policy) {
            this.networkCachePolicy = policy;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final a m50278n(@NotNull Function1<? super ImageRequest, ? extends InterfaceC7463n> factory) {
            this.placeholderFactory = factory;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final a m50279o(@Nullable final InterfaceC7463n image) {
            return m50278n(new Function1() { // from class: y6.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageRequest.a.m50265p(image, (ImageRequest) obj);
                }
            });
        }

        @NotNull
        /* JADX INFO: renamed from: q */
        public final a m50280q(@NotNull EnumC13733c precision) {
            this.precision = precision;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: r */
        public final a m50281r(@NotNull EnumC13736f scale) {
            this.scale = scale;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: s */
        public final a m50282s(int width, int height) {
            return m50283t(C13738h.m52265a(width, height));
        }

        @NotNull
        /* JADX INFO: renamed from: t */
        public final a m50283t(@NotNull Size size) {
            return m50284u(C13740j.m52267a(size));
        }

        @NotNull
        /* JADX INFO: renamed from: u */
        public final a m50284u(@NotNull InterfaceC13739i resolver) {
            this.sizeResolver = resolver;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: v */
        public final a m50285v(@Nullable InterfaceC1493c target) {
            this.target = target;
            return this;
        }

        public a(@NotNull ImageRequest imageRequest, @NotNull Context context) {
            this.context = context;
            this.defaults = imageRequest.getDefaults();
            this.data = imageRequest.getData();
            this.target = imageRequest.getTarget();
            this.listener = imageRequest.getListener();
            this.memoryCacheKey = imageRequest.getMemoryCacheKey();
            this.lazyMemoryCacheKeyExtras = imageRequest.m50255r();
            this.diskCacheKey = imageRequest.getDiskCacheKey();
            this.fileSystem = imageRequest.getDefined().getFileSystem();
            this.fetcherFactory = imageRequest.m50250m();
            this.decoderFactory = imageRequest.getDecoderFactory();
            this.interceptorCoroutineContext = imageRequest.getDefined().getInterceptorCoroutineContext();
            this.fetcherCoroutineContext = imageRequest.getDefined().getFetcherCoroutineContext();
            this.decoderCoroutineContext = imageRequest.getDefined().getDecoderCoroutineContext();
            this.memoryCachePolicy = imageRequest.getDefined().getMemoryCachePolicy();
            this.diskCachePolicy = imageRequest.getDefined().getDiskCachePolicy();
            this.networkCachePolicy = imageRequest.getDefined().getNetworkCachePolicy();
            this.placeholderMemoryCacheKey = imageRequest.getPlaceholderMemoryCacheKey();
            this.placeholderFactory = imageRequest.getDefined().m50311j();
            this.errorFactory = imageRequest.getDefined().m50304c();
            this.fallbackFactory = imageRequest.getDefined().m50305d();
            this.sizeResolver = imageRequest.getDefined().getSizeResolver();
            this.scale = imageRequest.getDefined().getScale();
            this.precision = imageRequest.getDefined().getPrecision();
            this.lazyExtras = imageRequest.getExtras();
        }
    }
}

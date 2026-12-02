package p124f7;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p089e.C3973j0;
import p265l6.AbstractC7458j;
import p265l6.C7454h;
import p265l6.C7455h0;
import p265l6.InterfaceC7463n;
import p303n6.EnumC8613f;
import p303n6.InterfaceC8616i;
import p359p6.InterfaceC9960j;
import p378q6.C10238e;
import p378q6.InterfaceC10237d;
import p410r6.InterfaceC10592c;
import p575xu.InterfaceC12969c;
import p584y6.C13155n;
import p584y6.ErrorResult;
import p584y6.ImageRequest;
import p584y6.Options;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7218o;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.h0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0002*\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u0012\u001a\u0004\u0018\u00010\u0010*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\u001c\u0010\u0018\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u00020\u0014*\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\"(\u00104\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0018\u00108\u001a\u00020\u0010*\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010<\u001a\u00020 *\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010@\u001a\u00020=*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\" \u0010G\u001a\u0004\u0018\u00010B*\u00020A8@X\u0080\u0004¢\u0006\f\u0012\u0004\bE\u0010F\u001a\u0004\bC\u0010D¨\u0006H"}, m29992d2 = {"Ljava/io/Closeable;", "Lokio/Closeable;", BuildConfig.FLAVOR, "h", "(Ljava/io/Closeable;)V", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "i", "(Ljava/lang/AutoCloseable;)V", "Ll6/h;", BuildConfig.FLAVOR, "data", "Ly6/p;", "options", "Lf7/u;", "logger", BuildConfig.FLAVOR, "tag", "q", "(Ll6/h;Ljava/lang/Object;Ly6/p;Lf7/u;Ljava/lang/String;)Ljava/lang/String;", "Ll6/h$a;", "Lkotlin/Pair;", "Lp6/j$a;", "Lxu/c;", "pair", "d", "(Ll6/h$a;Lkotlin/Pair;)Ll6/h$a;", "Ln6/i$a;", "factory", "e", "(Ll6/h$a;Ln6/i$a;)Ll6/h$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "o", "(I)Z", "Ll6/h0;", "uri", "n", "(Ll6/h0;)Z", "Ly6/g;", "request", BuildConfig.FLAVOR, "throwable", "Ly6/e;", "c", "(Ly6/g;Ljava/lang/Throwable;)Ly6/e;", "Lkotlin/Function1;", "Ll6/n;", "a", "Lkotlin/jvm/functions/Function1;", "k", "()Lkotlin/jvm/functions/Function1;", "EMPTY_IMAGE_FACTORY", "Ln6/f;", "l", "(Ln6/f;)Ljava/lang/String;", "emoji", "Lq6/d$a;", "p", "(Lq6/d$a;)Z", "isPlaceholderCached", "Ll6/j;", "m", "(Lq6/d$a;)Ll6/j;", "eventListener", "Lkotlin/coroutines/CoroutineContext;", "Lav/l0;", "j", "(Lkotlin/coroutines/CoroutineContext;)Lav/l0;", "getDispatcher$annotations", "(Lkotlin/coroutines/CoroutineContext;)V", "dispatcher", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4958h0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Function1<ImageRequest, InterfaceC7463n> f20128a = a.f20129a;

    /* JADX INFO: renamed from: f7.h0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f20129a = new a();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ImageRequest imageRequest) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f7.h0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20130a;

        static {
            int[] iArr = new int[EnumC8613f.values().length];
            try {
                iArr[EnumC8613f.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8613f.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8613f.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8613f.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20130a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final ErrorResult m23738c(@NotNull ImageRequest imageRequest, @NotNull Throwable th2) {
        InterfaceC7463n interfaceC7463nM50238a;
        if (!(th2 instanceof C13155n) || (interfaceC7463nM50238a = imageRequest.m50239b()) == null) {
            interfaceC7463nM50238a = imageRequest.m50238a();
        }
        return new ErrorResult(interfaceC7463nM50238a, imageRequest, th2);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C7454h.a m23739d(@NotNull C7454h.a aVar, @Nullable final Pair<? extends InterfaceC9960j.a<?>, ? extends InterfaceC12969c<?>> pair) {
        if (pair != null) {
            aVar.m31072r().add(0, new Function0() { // from class: f7.f0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4958h0.m23741f(pair);
                }
            });
        }
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C7454h.a m23740e(@NotNull C7454h.a aVar, @Nullable final InterfaceC8616i.a aVar2) {
        if (aVar2 != null) {
            aVar.m31071q().add(0, new Function0() { // from class: f7.g0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4958h0.m23742g(aVar2);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: renamed from: f */
    public static final List m23741f(Pair pair) {
        return C7218o.m30201d(pair);
    }

    /* JADX INFO: renamed from: g */
    public static final List m23742g(InterfaceC8616i.a aVar) {
        return C7218o.m30201d(aVar);
    }

    /* JADX INFO: renamed from: h */
    public static final void m23743h(@NotNull Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m23744i(@NotNull AutoCloseable autoCloseable) {
        try {
            C3973j0.m20140a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public static final AbstractC1003l0 m23745j(@NotNull CoroutineContext coroutineContext) {
        return (AbstractC1003l0) coroutineContext.get(AbstractC1003l0.INSTANCE);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final Function1<ImageRequest, InterfaceC7463n> m23746k() {
        return f20128a;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final String m23747l(@NotNull EnumC8613f enumC8613f) {
        int i10 = b.f20130a[enumC8613f.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "🧠";
        }
        if (i10 == 3) {
            return "💾";
        }
        if (i10 == 4) {
            return "☁️";
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final AbstractC7458j m23748m(@NotNull InterfaceC10237d.a aVar) {
        return aVar instanceof C10238e ? ((C10238e) aVar).getEventListener() : AbstractC7458j.f28601b;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m23749n(@NotNull C7455h0 c7455h0) {
        return ((c7455h0.getScheme() != null && !Intrinsics.m30301c(c7455h0.getScheme(), "file")) || c7455h0.getPath() == null || C4960i0.m23764h(c7455h0)) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m23750o(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m23751p(@NotNull InterfaceC10237d.a aVar) {
        return (aVar instanceof C10238e) && ((C10238e) aVar).getIsPlaceholderCached();
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public static final String m23752q(@NotNull C7454h c7454h, @NotNull Object obj, @NotNull Options options, @Nullable InterfaceC4972u interfaceC4972u, @NotNull String str) {
        List<Pair<InterfaceC10592c<? extends Object>, InterfaceC12969c<? extends Object>>> listM31049h = c7454h.m31049h();
        int size = listM31049h.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            Pair<InterfaceC10592c<? extends Object>, InterfaceC12969c<? extends Object>> pair = listM31049h.get(i10);
            InterfaceC10592c<? extends Object> interfaceC10592cM29998a = pair.m29998a();
            if (pair.m29999b().mo30346b(obj)) {
                Intrinsics.m30302d(interfaceC10592cM29998a, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strMo41915a = interfaceC10592cM29998a.mo41915a(obj, options);
                if (strMo41915a != null) {
                    return strMo41915a;
                }
                z10 = true;
            }
        }
        if (!z10 && interfaceC4972u != null) {
            InterfaceC4972u.a aVar = InterfaceC4972u.a.Warn;
            if (interfaceC4972u.m23786a().compareTo(aVar) <= 0) {
                interfaceC4972u.m23787b(str, aVar, "No keyer is registered for data with type '" + C7252d0.m30323b(obj.getClass()).mo30348h() + "'. Register Keyer<" + C7252d0.m30323b(obj.getClass()).mo30348h() + "> in the component registry to cache the output image in the memory cache.", null);
            }
        }
        return null;
    }
}

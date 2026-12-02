package p265l6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4949d;
import p303n6.InterfaceC8616i;
import p359p6.InterfaceC9960j;
import p359p6.SourceFetchResult;
import p378q6.InterfaceC10237d;
import p410r6.InterfaceC10592c;
import p439s6.InterfaceC10884c;
import p575xu.InterfaceC12969c;
import p584y6.Options;
import p634zt.C13941i;
import p634zt.C13951s;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001'BÃ\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u00124\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u0002\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*RD\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010(R(\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R=\u00103\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u0010*R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u00102\u001a\u0004\b0\u0010*¨\u00065"}, m29992d2 = {"Ll6/h;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lq6/d;", "interceptors", "Lkotlin/Pair;", "Ls6/c;", "Lxu/c;", "mappers", "Lr6/c;", "keyers", "Lkotlin/Function0;", "Lp6/j$a;", "lazyFetcherFactories", "Ln6/i$a;", "lazyDecoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Ly6/p;", "options", "j", "(Ljava/lang/Object;Ly6/p;)Ljava/lang/Object;", "Ll6/s;", "imageLoader", BuildConfig.FLAVOR, "startIndex", "Lp6/j;", "m", "(Ljava/lang/Object;Ly6/p;Ll6/s;I)Lkotlin/Pair;", "Lp6/o;", "result", "Ln6/i;", "l", "(Lp6/o;Ly6/p;Ll6/s;I)Lkotlin/Pair;", "Ll6/h$a;", "k", "()Ll6/h$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "i", "c", "h", "d", "e", "f", "Lzt/h;", "fetcherFactories", "decoderFactories", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7454h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC10237d> interceptors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<InterfaceC10884c<? extends Object, ? extends Object>, InterfaceC12969c<? extends Object>>> mappers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<InterfaceC10592c<? extends Object>, InterfaceC12969c<? extends Object>>> keyers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<? extends Function0<? extends List<? extends Pair<? extends InterfaceC9960j.a<? extends Object>, ? extends InterfaceC12969c<? extends Object>>>>> lazyFetcherFactories;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<? extends Function0<? extends List<? extends InterfaceC8616i.a>>> lazyDecoderFactories;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h fetcherFactories;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h decoderFactories;

    public /* synthetic */ C7454h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: renamed from: c */
    public static final List m31044c(C7454h c7454h) {
        List<? extends Function0<? extends List<? extends InterfaceC8616i.a>>> list = c7454h.lazyDecoderFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C7229u.m30254z(arrayList, list.get(i10).invoke());
        }
        c7454h.lazyDecoderFactories = C7220p.m30215k();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final List m31045d(C7454h c7454h) {
        List<? extends Function0<? extends List<? extends Pair<? extends InterfaceC9960j.a<? extends Object>, ? extends InterfaceC12969c<? extends Object>>>>> list = c7454h.lazyFetcherFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C7229u.m30254z(arrayList, list.get(i10).invoke());
        }
        c7454h.lazyFetcherFactories = C7220p.m30215k();
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<InterfaceC8616i.a> m31046e() {
        return (List) this.decoderFactories.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<Pair<InterfaceC9960j.a<? extends Object>, InterfaceC12969c<? extends Object>>> m31047f() {
        return (List) this.fetcherFactories.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC10237d> m31048g() {
        return this.interceptors;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final List<Pair<InterfaceC10592c<? extends Object>, InterfaceC12969c<? extends Object>>> m31049h() {
        return this.keyers;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final List<Pair<InterfaceC10884c<? extends Object, ? extends Object>, InterfaceC12969c<? extends Object>>> m31050i() {
        return this.mappers;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final Object m31051j(@NotNull Object data, @NotNull Options options) {
        List<Pair<InterfaceC10884c<? extends Object, ? extends Object>, InterfaceC12969c<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair<InterfaceC10884c<? extends Object, ? extends Object>, InterfaceC12969c<? extends Object>> pair = list.get(i10);
            InterfaceC10884c<? extends Object, ? extends Object> interfaceC10884cM29998a = pair.m29998a();
            if (pair.m29999b().mo30346b(data)) {
                Intrinsics.m30302d(interfaceC10884cM29998a, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objMo43001a = interfaceC10884cM29998a.mo43001a(data, options);
                if (objMo43001a != null) {
                    data = objMo43001a;
                }
            }
        }
        return data;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final a m31052k() {
        return new a(this);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final Pair<InterfaceC8616i, Integer> m31053l(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull InterfaceC7468s imageLoader, int startIndex) {
        int size = m31046e().size();
        while (startIndex < size) {
            InterfaceC8616i interfaceC8616iMo307a = m31046e().get(startIndex).mo307a(result, options, imageLoader);
            if (interfaceC8616iMo307a != null) {
                return C13951s.m52708a(interfaceC8616iMo307a, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final Pair<InterfaceC9960j, Integer> m31054m(@NotNull Object data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader, int startIndex) {
        int size = m31047f().size();
        while (startIndex < size) {
            Pair<InterfaceC9960j.a<? extends Object>, InterfaceC12969c<? extends Object>> pair = m31047f().get(startIndex);
            InterfaceC9960j.a<? extends Object> aVarM29998a = pair.m29998a();
            if (pair.m29999b().mo30346b(data)) {
                Intrinsics.m30302d(aVarM29998a, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                InterfaceC9960j interfaceC9960jMo39766a = aVarM29998a.mo39766a(data, options, imageLoader);
                if (interfaceC9960jMo39766a != null) {
                    return C13951s.m52708a(interfaceC9960jMo39766a, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7454h(List<? extends InterfaceC10237d> list, List<? extends Pair<? extends InterfaceC10884c<? extends Object, ? extends Object>, ? extends InterfaceC12969c<? extends Object>>> list2, List<? extends Pair<? extends InterfaceC10592c<? extends Object>, ? extends InterfaceC12969c<? extends Object>>> list3, List<? extends Function0<? extends List<? extends Pair<? extends InterfaceC9960j.a<? extends Object>, ? extends InterfaceC12969c<? extends Object>>>>> list4, List<? extends Function0<? extends List<? extends InterfaceC8616i.a>>> list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.lazyFetcherFactories = list4;
        this.lazyDecoderFactories = list5;
        this.fetcherFactories = C13941i.m52686a(new Function0() { // from class: l6.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7454h.m31045d(this.f28568a);
            }
        });
        this.decoderFactories = C13941i.m52686a(new Function0() { // from class: l6.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7454h.m31044c(this.f28569a);
            }
        });
    }

    /* JADX INFO: renamed from: l6.h$a */
    @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001d\u001a\u00020\u00002.\u0010\u0017\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a¢\u0006\u0004\b\"\u0010\u001eJ\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R@\u0010-\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R<\u00100\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)RH\u00103\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R,\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)¨\u00067"}, m29992d2 = {"Ll6/h$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ll6/h;", "registry", "(Ll6/h;)V", "Lq6/d;", "interceptor", "i", "(Lq6/d;)Ll6/h$a;", "T", "Ls6/c;", "mapper", "Lxu/c;", Payload.TYPE, "k", "(Ls6/c;Lxu/c;)Ll6/h$a;", "Lr6/c;", "keyer", "j", "(Lr6/c;Lxu/c;)Ll6/h$a;", "Lp6/j$a;", "factory", "h", "(Lp6/j$a;Lxu/c;)Ll6/h$a;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "Lkotlin/Pair;", "o", "(Lkotlin/jvm/functions/Function0;)Ll6/h$a;", "Ln6/i$a;", "g", "(Ln6/i$a;)Ll6/h$a;", "n", "p", "()Ll6/h;", BuildConfig.FLAVOR, "a", "Ljava/util/List;", "getInterceptors$coil_core_release", "()Ljava/util/List;", "interceptors", "b", "getMappers$coil_core_release", "mappers", "c", "getKeyers$coil_core_release", "keyers", "d", "r", "lazyFetcherFactories", "e", "q", "lazyDecoderFactories", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC10237d> interceptors;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<InterfaceC10884c<? extends Object, ?>, InterfaceC12969c<? extends Object>>> mappers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<InterfaceC10592c<? extends Object>, InterfaceC12969c<? extends Object>>> keyers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Function0<List<Pair<InterfaceC9960j.a<? extends Object>, InterfaceC12969c<? extends Object>>>>> lazyFetcherFactories;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<Function0<List<InterfaceC8616i.a>>> lazyDecoderFactories;

        public a() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.lazyFetcherFactories = new ArrayList();
            this.lazyDecoderFactories = new ArrayList();
        }

        /* JADX INFO: renamed from: e */
        public static final List m31059e(Pair pair) {
            return C7218o.m30201d(pair);
        }

        /* JADX INFO: renamed from: f */
        public static final List m31060f(InterfaceC8616i.a aVar) {
            return C7218o.m30201d(aVar);
        }

        /* JADX INFO: renamed from: l */
        public static final List m31061l(InterfaceC8616i.a aVar) {
            return C7218o.m30201d(aVar);
        }

        /* JADX INFO: renamed from: m */
        public static final List m31062m(InterfaceC9960j.a aVar, InterfaceC12969c interfaceC12969c) {
            return C7218o.m30201d(C13951s.m52708a(aVar, interfaceC12969c));
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final a m31063g(@NotNull final InterfaceC8616i.a factory) {
            this.lazyDecoderFactories.add(new Function0() { // from class: l6.g
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7454h.a.m31061l(factory);
                }
            });
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final <T> a m31064h(@NotNull final InterfaceC9960j.a<T> factory, @NotNull final InterfaceC12969c<T> type) {
            this.lazyFetcherFactories.add(new Function0() { // from class: l6.f
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7454h.a.m31062m(factory, type);
                }
            });
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final a m31065i(@NotNull InterfaceC10237d interceptor) {
            this.interceptors.add(interceptor);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final <T> a m31066j(@NotNull InterfaceC10592c<T> keyer, @NotNull InterfaceC12969c<T> type) {
            this.keyers.add(C13951s.m52708a(keyer, type));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final <T> a m31067k(@NotNull InterfaceC10884c<T, ?> mapper, @NotNull InterfaceC12969c<T> type) {
            this.mappers.add(C13951s.m52708a(mapper, type));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final a m31068n(@NotNull Function0<? extends List<? extends InterfaceC8616i.a>> factory) {
            this.lazyDecoderFactories.add(factory);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final a m31069o(@NotNull Function0<? extends List<? extends Pair<? extends InterfaceC9960j.a<? extends Object>, ? extends InterfaceC12969c<? extends Object>>>> factory) {
            this.lazyFetcherFactories.add(factory);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: p */
        public final C7454h m31070p() {
            return new C7454h(C4949d.m23725c(this.interceptors), C4949d.m23725c(this.mappers), C4949d.m23725c(this.keyers), C4949d.m23725c(this.lazyFetcherFactories), C4949d.m23725c(this.lazyDecoderFactories), null);
        }

        @NotNull
        /* JADX INFO: renamed from: q */
        public final List<Function0<List<InterfaceC8616i.a>>> m31071q() {
            return this.lazyDecoderFactories;
        }

        @NotNull
        /* JADX INFO: renamed from: r */
        public final List<Function0<List<Pair<InterfaceC9960j.a<? extends Object>, InterfaceC12969c<? extends Object>>>>> m31072r() {
            return this.lazyFetcherFactories;
        }

        public a(@NotNull C7454h c7454h) {
            this.interceptors = CollectionsKt.m30016O0(c7454h.m31048g());
            this.mappers = CollectionsKt.m30016O0(c7454h.m31050i());
            this.keyers = CollectionsKt.m30016O0(c7454h.m31049h());
            List<Pair<InterfaceC9960j.a<? extends Object>, InterfaceC12969c<? extends Object>>> listM31047f = c7454h.m31047f();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM31047f.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                arrayList.add(new Function0() { // from class: l6.d
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7454h.a.m31059e(pair);
                    }
                });
            }
            this.lazyFetcherFactories = arrayList;
            List<InterfaceC8616i.a> listM31046e = c7454h.m31046e();
            ArrayList arrayList2 = new ArrayList();
            for (final InterfaceC8616i.a aVar : listM31046e) {
                arrayList2.add(new Function0() { // from class: l6.e
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7454h.a.m31060f(aVar);
                    }
                });
            }
            this.lazyDecoderFactories = arrayList2;
        }
    }

    public C7454h() {
        this(C7220p.m30215k(), C7220p.m30215k(), C7220p.m30215k(), C7220p.m30215k(), C7220p.m30215k());
    }
}

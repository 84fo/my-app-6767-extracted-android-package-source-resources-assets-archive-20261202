package p265l6;

import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1008m0;
import p019av.InterfaceC1021p0;
import p115ew.C4717b0;
import p124f7.C4948c0;
import p124f7.C4973v;
import p124f7.InterfaceC4955g;
import p124f7.InterfaceC4961j;
import p124f7.InterfaceC4972u;
import p303n6.InterfaceC8616i;
import p359p6.C9953c;
import p359p6.C9957g;
import p359p6.C9961k;
import p359p6.InterfaceC9960j;
import p410r6.C10591b;
import p410r6.C10593d;
import p439s6.C10885d;
import p439s6.C10887f;
import p575xu.InterfaceC12969c;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.AbstractC7238a;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l6.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lf7/u;", "logger", "Lav/p0;", "c", "(Lf7/u;)Lav/p0;", "Ll6/h$a;", "Ll6/w$a;", "options", "f", "(Ll6/h$a;Ll6/w$a;)Ll6/h$a;", "e", "(Ll6/h$a;)Ll6/h$a;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7475z {

    /* JADX INFO: renamed from: l6.z$a */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"l6/z$a", "Lkotlin/coroutines/a;", "Lav/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC7238a implements InterfaceC1008m0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4972u f28670b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1008m0.Companion companion, InterfaceC4972u interfaceC4972u) {
            super(companion);
            this.f28670b = interfaceC4972u;
        }

        @Override // p019av.InterfaceC1008m0
        public void handleException(CoroutineContext context, Throwable exception) {
            InterfaceC4972u interfaceC4972u = this.f28670b;
            if (interfaceC4972u != null) {
                C4973v.m23789a(interfaceC4972u, "RealImageLoader", exception);
            }
        }
    }

    /* JADX INFO: renamed from: l6.z$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(Integer.valueOf(((InterfaceC4961j) t10).priority()), Integer.valueOf(((InterfaceC4961j) t8).priority()));
        }
    }

    /* JADX INFO: renamed from: l6.z$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(Integer.valueOf(((InterfaceC4955g) t10).priority()), Integer.valueOf(((InterfaceC4955g) t8).priority()));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1021p0 m31167c(InterfaceC4972u interfaceC4972u) {
        return C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(new a(InterfaceC1008m0.INSTANCE, interfaceC4972u)));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C7454h.a m31169e(@NotNull C7454h.a aVar) {
        return aVar.m31067k(new C10887f(), C7252d0.m30323b(String.class)).m31067k(new C10885d(), C7252d0.m30323b(C4717b0.class)).m31066j(new C10591b(), C7252d0.m30323b(C7455h0.class)).m31066j(new C10593d(), C7252d0.m30323b(C7455h0.class)).m31064h(new C9961k.a(), C7252d0.m30323b(C7455h0.class)).m31064h(new C9953c.a(), C7252d0.m30323b(byte[].class)).m31064h(new C9957g.b(), C7252d0.m30323b(C7455h0.class));
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final C7454h.a m31170f(@NotNull C7454h.a aVar, @NotNull C7472w.Options options) {
        if (C7469t.m31138a(options)) {
            aVar.m31069o(new Function0() { // from class: l6.x
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7475z.m31171g();
                }
            });
            aVar.m31068n(new Function0() { // from class: l6.y
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7475z.m31172h();
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    public static final List m31171g() {
        InterfaceC12969c interfaceC12969cType;
        List listF0 = CollectionsKt.m30007F0(C4948c0.f20123a.m23722f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listF0.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC4961j interfaceC4961j = (InterfaceC4961j) listF0.get(i10);
            Intrinsics.m30302d(interfaceC4961j, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            InterfaceC9960j.a aVarMo23768a = interfaceC4961j.mo23768a();
            Pair pairM52708a = null;
            if (aVarMo23768a != null && (interfaceC12969cType = interfaceC4961j.type()) != null) {
                pairM52708a = C13951s.m52708a(aVarMo23768a, interfaceC12969cType);
            }
            if (pairM52708a != null) {
                arrayList.add(pairM52708a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final List m31172h() {
        List listF0 = CollectionsKt.m30007F0(C4948c0.f20123a.m23721e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listF0.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC8616i.a aVarMo6327a = ((InterfaceC4955g) listF0.get(i10)).mo6327a();
            if (aVarMo6327a != null) {
                arrayList.add(aVarMo6327a);
            }
        }
        return arrayList;
    }
}

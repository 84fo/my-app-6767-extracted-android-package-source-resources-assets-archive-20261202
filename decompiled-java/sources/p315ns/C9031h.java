package p315ns;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ns.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00112\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lns/h;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lns/i;", "c", "(Ljava/lang/String;)Lns/i;", BuildConfig.FLAVOR, "sortingMode", "b", "(Ljava/util/List;Lns/i;)Ljava/lang/Object;", "Lkotlin/Function0;", "ascSort", "descSort", "a", "(Lns/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9031h implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9031h f34458a = new C9031h();

    /* JADX INFO: renamed from: a */
    public final Object m36929a(AbstractC9032i sortingMode, Function0<? extends Object> ascSort, Function0<? extends Object> descSort) {
        if (Intrinsics.m30301c(sortingMode, AbstractC9032i.b.f34460a)) {
            return descSort.invoke();
        }
        if (Intrinsics.m30301c(sortingMode, AbstractC9032i.a.f34459a)) {
            return ascSort.invoke();
        }
        if (Intrinsics.m30301c(sortingMode, AbstractC9032i.c.f34461a)) {
            return null;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: b */
    public final Object m36930b(List<? extends Object> list, AbstractC9032i abstractC9032i) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.m30301c(numValueOf, list != null ? Integer.valueOf(list.size()) : null)) {
            if (!(list instanceof List)) {
                list = null;
            }
            if (list != null) {
                return m36929a(abstractC9032i, new C9029f(list), new C9030g(list));
            }
            return null;
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof Boolean) {
                    arrayList2.add(obj2);
                }
            }
            numValueOf2 = Integer.valueOf(arrayList2.size());
        } else {
            numValueOf2 = null;
        }
        if (Intrinsics.m30301c(numValueOf2, list != null ? Integer.valueOf(list.size()) : null)) {
            if (!(list instanceof List)) {
                list = null;
            }
            if (list != null) {
                return m36929a(abstractC9032i, new C9029f(list), new C9030g(list));
            }
            return null;
        }
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof Number) {
                    arrayList3.add(obj3);
                }
            }
            numValueOf3 = Integer.valueOf(arrayList3.size());
        } else {
            numValueOf3 = null;
        }
        if (!Intrinsics.m30301c(numValueOf3, list != null ? Integer.valueOf(list.size()) : null)) {
            return null;
        }
        List listA0 = CollectionsKt.m30030a0(C7378a.m30854b(list));
        return m36929a(abstractC9032i, new C9029f(listA0), new C9030g(listA0));
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC9032i m36931c(String str) {
        if (Intrinsics.m30301c(str, "desc")) {
            return AbstractC9032i.b.f34460a;
        }
        return Intrinsics.m30301c(str, "asc") ? AbstractC9032i.a.f34459a : AbstractC9032i.c.f34461a;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<Object> listM30855c = C7378a.m30855c(expression);
        Object objFirstOrNull = CollectionsKt.firstOrNull(listM30855c);
        List<? extends Object> list = objFirstOrNull instanceof List ? (List) objFirstOrNull : null;
        if (list == null) {
            return null;
        }
        C9031h c9031h = f34458a;
        Object objM30863b = C7380c.m30863b(listM30855c);
        return c9031h.m36930b(list, c9031h.m36931c(objM30863b instanceof String ? (String) objM30863b : null));
    }
}

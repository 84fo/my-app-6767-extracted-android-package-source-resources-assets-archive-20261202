package ms;

import com.github.luben.zstd.BuildConfig;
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
import p638kotlin.text.C7297c0;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ms.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\n2\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00122\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lms/g;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lms/h;", "k", "(Ljava/lang/String;)Lms/h;", BuildConfig.FLAVOR, "count", "mode", "e", "(Ljava/lang/Object;ILms/h;)Ljava/lang/Object;", "Lkotlin/Function0;", "first", "last", "j", "(Lms/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8373g implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8373g f31652a = new C8373g();

    /* JADX INFO: renamed from: f */
    public static final Object m34059f(Object obj, int i10) {
        return C7297c0.m30538s1((String) obj, i10);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m34060g(Object obj, int i10) {
        return C7297c0.m30539t1((String) obj, i10);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m34061h(Object obj, int i10) {
        return CollectionsKt.m30028Y((Iterable) obj, i10);
    }

    /* JADX INFO: renamed from: i */
    public static final Object m34062i(Object obj, int i10) {
        return CollectionsKt.m30029Z((List) obj, i10);
    }

    /* JADX INFO: renamed from: e */
    public final Object m34063e(final Object obj, final int i10, AbstractC8374h abstractC8374h) {
        if (obj instanceof String) {
            return m34064j(abstractC8374h, new Function0() { // from class: ms.c
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8373g.m34059f(obj, i10);
                }
            }, new Function0() { // from class: ms.d
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8373g.m34060g(obj, i10);
                }
            });
        }
        if (obj instanceof List) {
            return m34064j(abstractC8374h, new Function0() { // from class: ms.e
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8373g.m34061h(obj, i10);
                }
            }, new Function0() { // from class: ms.f
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8373g.m34062i(obj, i10);
                }
            });
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final Object m34064j(AbstractC8374h mode, Function0<? extends Object> first, Function0<? extends Object> last) {
        if (Intrinsics.m30301c(mode, AbstractC8374h.a.f31653a)) {
            return first.invoke();
        }
        if (Intrinsics.m30301c(mode, AbstractC8374h.b.f31654a)) {
            return last.invoke();
        }
        if (Intrinsics.m30301c(mode, AbstractC8374h.c.f31655a)) {
            return null;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC8374h m34065k(String str) {
        if (Intrinsics.m30301c(str, "first")) {
            return AbstractC8374h.a.f31653a;
        }
        return Intrinsics.m30301c(str, "last") ? AbstractC8374h.b.f31654a : AbstractC8374h.c.f31655a;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<Object> listM30855c = C7378a.m30855c(expression);
        Object objFirstOrNull = CollectionsKt.firstOrNull(listM30855c);
        Object objM30863b = C7380c.m30863b(listM30855c);
        C8373g c8373g = f31652a;
        Object objM30864c = C7380c.m30864c(listM30855c);
        AbstractC8374h abstractC8374hM34065k = c8373g.m34065k(objM30864c instanceof String ? (String) objM30864c : null);
        Integer num = objM30863b instanceof Integer ? (Integer) objM30863b : null;
        if (num != null) {
            return c8373g.m34063e(objFirstOrNull, num.intValue(), abstractC8374hM34065k);
        }
        return null;
    }
}

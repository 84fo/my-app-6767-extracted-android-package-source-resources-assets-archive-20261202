package p462ts;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;

/* JADX INFO: renamed from: ts.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0016\u001a\u0004\u0018\u00010\u0005*\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lts/g;", "Lrs/a;", "Lts/a;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "Lts/b;", "operationInput", "initialValue", "b", "(Lts/b;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "accumulator", "evaluatedValue", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mappingOperation", "n", "(Lms/l;Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;", "current", "o", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11561g implements InterfaceC10821a, InterfaceC11555a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11561g f42328a = new C11561g();

    @Override // p462ts.InterfaceC11555a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44919a(@Nullable Map<String, ? extends Object> map, @NotNull List<? extends Object> list) {
        return super.mo44919a(map, list);
    }

    /* JADX INFO: renamed from: b */
    public final Object m44934b(ArrayOperationInputData operationInput, Object initialValue, InterfaceC8378l evaluator) {
        List<Object> listM44922b = operationInput.m44922b();
        if (listM44922b != null) {
            Iterator<T> it = listM44922b.iterator();
            Object objM44935n = initialValue;
            while (it.hasNext()) {
                objM44935n = f42328a.m44935n(evaluator, objM44935n, it.next(), operationInput.m44921a());
                if (objM44935n == null) {
                    return operationInput.getOperationDefault();
                }
            }
            if (objM44935n != null) {
                return objM44935n;
            }
        }
        return initialValue;
    }

    @Override // p462ts.InterfaceC11555a
    @NotNull
    /* JADX INFO: renamed from: e */
    public ArrayOperationInputData mo44920e(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo44920e(list, obj, interfaceC8378l);
    }

    @Override // rs.InterfaceC10821a
    @Nullable
    /* JADX INFO: renamed from: j */
    public Object mo36919j(@Nullable Object expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        List<? extends Object> listM30855c = C7378a.m30855c(expression);
        C11561g c11561g = f42328a;
        return c11561g.m44934b(c11561g.mo44920e(listM30855c, data, evaluator), C7380c.m30864c(listM30855c), evaluator);
    }

    @Override // p229jt.InterfaceC6919a
    @Nullable
    /* JADX INFO: renamed from: l */
    public List<Object> mo29032l(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo29032l(list, obj, interfaceC8378l);
    }

    /* JADX INFO: renamed from: n */
    public final Object m44935n(InterfaceC8378l interfaceC8378l, Object obj, Object obj2, Map<String, ? extends Object> map) {
        if (map != null) {
            return interfaceC8378l.mo34073a(map, f42328a.m44936o(obj, obj2));
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final Map<String, Object> m44936o(Object accumulator, Object current) {
        return C7211k0.m30120m(C13951s.m52708a("accumulator", accumulator), C13951s.m52708a("current", current));
    }
}

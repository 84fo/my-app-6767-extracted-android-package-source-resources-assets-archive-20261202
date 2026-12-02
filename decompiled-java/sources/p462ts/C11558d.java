package p462ts;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;

/* JADX INFO: renamed from: ts.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0016\u001a\u0004\u0018\u00010\u0005*\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lts/d;", "Lrs/a;", "Lts/f;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "Lts/b;", "operationInput", BuildConfig.FLAVOR, "n", "(Lts/b;Lms/l;)Ljava/util/List;", "evaluatedValue", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mappingOperation", "operationDefault", "o", "(Lms/l;Ljava/lang/Object;Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11558d implements InterfaceC10821a, InterfaceC11560f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11558d f42326a = new C11558d();

    /* JADX INFO: renamed from: ts.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<ArrayOperationInputData, InterfaceC8378l, List<? extends Object>> {
        public a(Object obj) {
            super(2, obj, C11558d.class, "mapOrEmptyList", "mapOrEmptyList(Lcom/withpersona/sdk2/jsonlogic/operations/array/ArrayOperationInputData;Lcom/withpersona/sdk2/jsonlogic/LogicEvaluator;)Ljava/util/List;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(ArrayOperationInputData p8, InterfaceC8378l p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            return ((C11558d) this.receiver).m44930n(p8, p10);
        }
    }

    @Override // p462ts.InterfaceC11555a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44919a(@Nullable Map<String, ? extends Object> map, @NotNull List<? extends Object> list) {
        return super.mo44919a(map, list);
    }

    @Override // p462ts.InterfaceC11555a
    @NotNull
    /* JADX INFO: renamed from: e */
    public ArrayOperationInputData mo44920e(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo44920e(list, obj, interfaceC8378l);
    }

    @Override // p462ts.InterfaceC11560f
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo44925i(@Nullable Object obj, @Nullable Object obj2, @NotNull InterfaceC8378l interfaceC8378l, @NotNull Function2<? super ArrayOperationInputData, ? super InterfaceC8378l, ? extends Object> function2) {
        return super.mo44925i(obj, obj2, interfaceC8378l, function2);
    }

    @Override // rs.InterfaceC10821a
    @Nullable
    /* JADX INFO: renamed from: j */
    public Object mo36919j(@Nullable Object expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        return mo44925i(expression, data, evaluator, new a(this));
    }

    @Override // p229jt.InterfaceC6919a
    @Nullable
    /* JADX INFO: renamed from: l */
    public List<Object> mo29032l(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo29032l(list, obj, interfaceC8378l);
    }

    /* JADX INFO: renamed from: n */
    public final List<Object> m44930n(ArrayOperationInputData operationInput, InterfaceC8378l evaluator) {
        List<Object> listM44922b = operationInput.m44922b();
        if (listM44922b == null) {
            listM44922b = C7220p.m30215k();
        }
        List<Object> list = listM44922b;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f42326a.m44931o(evaluator, it.next(), operationInput.m44921a(), operationInput.getOperationDefault()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public final Object m44931o(InterfaceC8378l interfaceC8378l, Object obj, Map<String, ? extends Object> map, Object obj2) {
        Object objMo34073a;
        return (map == null || (objMo34073a = interfaceC8378l.mo34073a(map, obj)) == null) ? obj2 : objMo34073a;
    }
}

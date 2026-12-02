package p462ts;

import at.InterfaceC0938d;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;

/* JADX INFO: renamed from: ts.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0018\u001a\u00020\u0017*\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lts/c;", "Lrs/a;", "Lts/f;", "Lat/d;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "Lts/b;", "operationInput", BuildConfig.FLAVOR, "o", "(Lts/b;Lms/l;)Ljava/util/List;", "evaluatedValue", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mappingOperation", "operationDefault", BuildConfig.FLAVOR, "p", "(Lms/l;Ljava/lang/Object;Ljava/util/Map;Ljava/lang/Object;)Z", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11557c implements InterfaceC10821a, InterfaceC11560f, InterfaceC0938d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11557c f42325a = new C11557c();

    /* JADX INFO: renamed from: ts.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<ArrayOperationInputData, InterfaceC8378l, List<? extends Object>> {
        public a(Object obj) {
            super(2, obj, C11557c.class, "filterOrEmptyList", "filterOrEmptyList(Lcom/withpersona/sdk2/jsonlogic/operations/array/ArrayOperationInputData;Lcom/withpersona/sdk2/jsonlogic/LogicEvaluator;)Ljava/util/List;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(ArrayOperationInputData p8, InterfaceC8378l p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            return ((C11557c) this.receiver).m44926o(p8, p10);
        }
    }

    @Override // p462ts.InterfaceC11555a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44919a(@Nullable Map<String, ? extends Object> map, @NotNull List<? extends Object> list) {
        return super.mo44919a(map, list);
    }

    @Override // at.InterfaceC0938d
    /* JADX INFO: renamed from: b */
    public boolean mo5453b(@Nullable Object obj) {
        return super.mo5453b(obj);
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

    /* JADX INFO: renamed from: o */
    public final List<Object> m44926o(ArrayOperationInputData operationInput, InterfaceC8378l evaluator) {
        List<Object> listM44922b = operationInput.m44922b();
        if (listM44922b == null) {
            listM44922b = C7220p.m30215k();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM44922b) {
            if (f42325a.m44927p(evaluator, obj, operationInput.m44921a(), operationInput.getOperationDefault())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m44927p(InterfaceC8378l interfaceC8378l, Object obj, Map<String, ? extends Object> map, Object obj2) {
        Object objMo34073a;
        if (map != null && (objMo34073a = interfaceC8378l.mo34073a(map, obj)) != null) {
            obj2 = objMo34073a;
        }
        return mo5453b(obj2);
    }
}

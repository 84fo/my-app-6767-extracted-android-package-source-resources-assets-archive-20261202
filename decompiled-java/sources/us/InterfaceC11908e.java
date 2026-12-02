package us;

import at.InterfaceC0938d;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p462ts.ArrayOperationInputData;
import p462ts.InterfaceC11560f;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: us.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u00012\u00020\u0002J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u001a\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, m29992d2 = {"Lus/e;", "Lts/f;", "Lat/d;", "Lus/c;", "data", "Lms/l;", "evaluator", BuildConfig.FLAVOR, "f", "(Lus/c;Lms/l;)Ljava/lang/Object;", "expression", "c", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mappingOperation", BuildConfig.FLAVOR, "expressionValues", BuildConfig.FLAVOR, "a", "(Ljava/util/Map;Ljava/util/List;)Ljava/lang/Boolean;", "Lts/b;", "operationInput", "Lkotlin/Function2;", "arrayOperation", "h", "(Lts/b;Lms/l;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "m", "(Lts/b;)Lus/c;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11908e extends InterfaceC11560f, InterfaceC0938d {

    /* JADX INFO: renamed from: us.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<OccurrenceCheckInputData, InterfaceC8378l, Object> {
        public a(Object obj) {
            super(2, obj, InterfaceC11908e.class, "check", "check(Lcom/withpersona/sdk2/jsonlogic/operations/array/occurence/OccurrenceCheckInputData;Lcom/withpersona/sdk2/jsonlogic/LogicEvaluator;)Ljava/lang/Object;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(OccurrenceCheckInputData p8, InterfaceC8378l p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            return ((InterfaceC11908e) this.receiver).mo46073f(p8, p10);
        }
    }

    /* JADX INFO: renamed from: g */
    static Object m46078g(InterfaceC11908e interfaceC11908e, ArrayOperationInputData input, InterfaceC8378l logicEvaluator) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(logicEvaluator, "logicEvaluator");
        return interfaceC11908e.m46079h(input, logicEvaluator, new a(interfaceC11908e));
    }

    @Override // p462ts.InterfaceC11555a
    /* JADX INFO: renamed from: a */
    /* bridge */ /* synthetic */ default Object mo44919a(Map map, List list) {
        return mo44919a((Map<String, ? extends Object>) map, (List<? extends Object>) list);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    default Object mo46072c(@Nullable Object expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        return mo44925i(expression, data, evaluator, new Function2() { // from class: us.d
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InterfaceC11908e.m46078g(this.f43646a, (ArrayOperationInputData) obj, (InterfaceC8378l) obj2);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    Object mo46073f(@NotNull OccurrenceCheckInputData data, @NotNull InterfaceC8378l evaluator);

    /* JADX INFO: renamed from: h */
    default Object m46079h(ArrayOperationInputData operationInput, InterfaceC8378l evaluator, Function2<? super OccurrenceCheckInputData, ? super InterfaceC8378l, ? extends Object> arrayOperation) {
        Object objInvoke;
        OccurrenceCheckInputData occurrenceCheckInputDataM46080m = m46080m(operationInput);
        return (occurrenceCheckInputDataM46080m == null || (objInvoke = arrayOperation.invoke(occurrenceCheckInputDataM46080m, evaluator)) == null) ? operationInput.getOperationDefault() : objInvoke;
    }

    /* JADX INFO: renamed from: m */
    default OccurrenceCheckInputData m46080m(ArrayOperationInputData arrayOperationInputData) {
        if (arrayOperationInputData.m44921a() == null || arrayOperationInputData.m44922b() == null || arrayOperationInputData.m44922b().isEmpty()) {
            return null;
        }
        return new OccurrenceCheckInputData(arrayOperationInputData.m44922b(), arrayOperationInputData.m44921a(), arrayOperationInputData.getOperationDefault());
    }

    @Override // p462ts.InterfaceC11555a
    @NotNull
    /* JADX INFO: renamed from: a */
    default Boolean mo44919a(@Nullable Map<String, ? extends Object> mappingOperation, @NotNull List<? extends Object> expressionValues) {
        Intrinsics.checkNotNullParameter(expressionValues, "expressionValues");
        return Boolean.FALSE;
    }
}

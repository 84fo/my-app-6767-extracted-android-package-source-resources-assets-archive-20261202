package p462ts;

import com.github.luben.zstd.BuildConfig;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ts.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001JI\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Lts/f;", "Lts/a;", BuildConfig.FLAVOR, "expression", "operationData", "Lms/l;", "evaluator", "Lkotlin/Function2;", "Lts/b;", "arrayOperation", "i", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11560f extends InterfaceC11555a {
    @Nullable
    /* JADX INFO: renamed from: i */
    default Object mo44925i(@Nullable Object expression, @Nullable Object operationData, @NotNull InterfaceC8378l evaluator, @NotNull Function2<? super ArrayOperationInputData, ? super InterfaceC8378l, ? extends Object> arrayOperation) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Intrinsics.checkNotNullParameter(arrayOperation, "arrayOperation");
        return arrayOperation.invoke(mo44920e(C7378a.m30855c(expression), operationData, evaluator), evaluator);
    }
}

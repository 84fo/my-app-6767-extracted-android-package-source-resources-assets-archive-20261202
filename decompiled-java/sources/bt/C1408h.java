package bt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: bt.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lbt/h;", "Lrs/b;", "Lbt/d;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1408h implements InterfaceC10822b, InterfaceC1404d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1408h f5912a = new C1408h();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Double m7645b(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m30049t0(it);
    }

    @Override // bt.InterfaceC1404d
    @Nullable
    /* JADX INFO: renamed from: c */
    public Double mo7638c(@Nullable Object obj, @NotNull Function1<? super List<Double>, Double> function1) {
        return super.mo7638c(obj, function1);
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        return mo7638c(expression, new Function1() { // from class: bt.g
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1408h.m7645b((List) obj);
            }
        });
    }
}

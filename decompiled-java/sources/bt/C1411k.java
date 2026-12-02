package bt;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p085dt.InterfaceC3904b;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: bt.k */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lbt/k;", "Lrs/b;", "Lbt/d;", "Ldt/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1411k implements InterfaceC10822b, InterfaceC1404d, InterfaceC3904b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1411k f5914a = new C1411k();

    /* JADX INFO: renamed from: e */
    public static final Double m7648e(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = it.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = Double.valueOf(((Number) next).doubleValue() * ((Number) it2.next()).doubleValue());
        }
        return (Double) next;
    }

    @Override // p085dt.InterfaceC3904b
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<Object> mo7637a(@Nullable Object obj) {
        return super.mo7637a(obj);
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
        List<Object> listM30855c = C7378a.m30855c(expression);
        int size = listM30855c.size();
        if (size != 0) {
            return size != 1 ? mo7638c(mo7637a(expression), new Function1() { // from class: bt.j
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1411k.m7648e((List) obj);
                }
            }) : CollectionsKt.m30033d0(listM30855c);
        }
        return null;
    }
}

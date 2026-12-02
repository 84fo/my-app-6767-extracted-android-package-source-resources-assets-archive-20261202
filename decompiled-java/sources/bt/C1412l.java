package bt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p085dt.InterfaceC3903a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: bt.l */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lbt/l;", "Lrs/b;", "Ldt/a;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Double;", "first", "second", "e", "(Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1412l implements InterfaceC10822b, InterfaceC3903a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1412l f5915a = new C1412l();

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<Double> listMo7641c = mo7641c(expression);
        int size = listMo7641c.size();
        if (size != 0) {
            if (size != 1) {
                return f5915a.m7650e((Double) CollectionsKt.m30033d0(listMo7641c), listMo7641c.get(1));
            }
            Double d10 = (Double) CollectionsKt.m30033d0(listMo7641c);
            if (d10 != null) {
                return Double.valueOf(-d10.doubleValue());
            }
        }
        return null;
    }

    @Override // p085dt.InterfaceC3903a
    @NotNull
    /* JADX INFO: renamed from: c */
    public List<Double> mo7641c(@Nullable Object obj) {
        return super.mo7641c(obj);
    }

    /* JADX INFO: renamed from: e */
    public final Double m7650e(Double first, Double second) {
        if (first == null || second == null) {
            return null;
        }
        return Double.valueOf(first.doubleValue() - second.doubleValue());
    }
}

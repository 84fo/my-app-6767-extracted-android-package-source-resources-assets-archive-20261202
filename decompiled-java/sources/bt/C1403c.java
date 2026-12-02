package bt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p085dt.InterfaceC3903a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: bt.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lbt/c;", "Lrs/b;", "Ldt/a;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Double;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1403c implements InterfaceC10822b, InterfaceC3903a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1403c f5910a = new C1403c();

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<Double> listMo7641c = mo7641c(expression);
        if (listMo7641c.size() < 2) {
            listMo7641c = null;
        }
        if (listMo7641c != null) {
            Double d10 = listMo7641c.get(1);
            Double d11 = (Double) CollectionsKt.m30033d0(listMo7641c);
            if (d11 != null && d10 != null && !Intrinsics.m30299a(d10, 0.0d)) {
                return Double.valueOf(d11.doubleValue() / d10.doubleValue());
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
}

package p398qs;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: qs.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lqs/b;", "Lrs/b;", "Lqs/c;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10545b implements InterfaceC10822b, InterfaceC10546c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10545b f39445a = new C10545b();

    /* JADX INFO: renamed from: d */
    public static final String m41742d(String formatSequence, double d10) {
        Intrinsics.checkNotNullParameter(formatSequence, "formatSequence");
        String str = String.format(formatSequence, Double.valueOf(d10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // p398qs.InterfaceC10546c
    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo41743a(@Nullable Object obj, @Nullable Object obj2, @NotNull Function2<? super String, ? super Double, String> function2) {
        return super.mo41743a(obj, obj2, function2);
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        return mo41743a(expression, data, new Function2() { // from class: qs.a
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C10545b.m41742d((String) obj, ((Double) obj2).doubleValue());
            }
        });
    }
}

package p462ts;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7229u;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ts.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lts/e;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "(Ljava/util/List;)Ljava/util/List;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11559e implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11559e f42327a = new C11559e();

    /* JADX INFO: renamed from: a */
    public final List<Object> m44933a(List<? extends Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C7229u.m30254z(arrayList, obj instanceof List ? (List) obj : C7218o.m30201d(obj));
        }
        return arrayList;
    }

    @Override // rs.InterfaceC10822b
    @NotNull
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        return m44933a(C7378a.m30855c(expression));
    }
}

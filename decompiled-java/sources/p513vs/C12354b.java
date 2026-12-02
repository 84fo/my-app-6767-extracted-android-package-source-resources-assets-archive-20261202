package p513vs;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7380c;
import p255kt.C7381d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: vs.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lvs/b;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12354b implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12354b f45496a = new C12354b();

    @Override // rs.InterfaceC10822b
    @NotNull
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        Object objFirstOrNull;
        String string;
        boolean z10 = expression instanceof List;
        List list = z10 ? (List) expression : null;
        long jM30867c = (list == null || (objFirstOrNull = CollectionsKt.firstOrNull(list)) == null || (string = objFirstOrNull.toString()) == null) ? 0L : C7381d.m30867c(string);
        List list2 = z10 ? (List) expression : null;
        Object objM30863b = list2 != null ? C7380c.m30863b(list2) : null;
        List listM30215k = objM30863b instanceof List ? (List) objM30863b : null;
        if (listM30215k == null) {
            listM30215k = C7220p.m30215k();
        }
        List<Object> listMo7639l = C12353a.f45495a.mo7639l(listM30215k, data);
        List<Object> list3 = ((long) (listM30215k.size() - listMo7639l.size())) < jM30867c ? listMo7639l : null;
        return list3 == null ? C7220p.m30215k() : list3;
    }
}

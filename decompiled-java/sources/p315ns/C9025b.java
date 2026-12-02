package p315ns;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p229jt.InterfaceC6919a;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;

/* JADX INFO: renamed from: ns.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lns/b;", "Lrs/a;", "Ljt/a;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9025b implements InterfaceC10821a, InterfaceC6919a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9025b f34447a = new C9025b();

    @Override // rs.InterfaceC10821a
    @Nullable
    /* JADX INFO: renamed from: j */
    public Object mo36919j(@Nullable Object expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        List<? extends Object> listM30855c = C7378a.m30855c(expression);
        List<Object> listMo29032l = f34447a.mo29032l(listM30855c, data, evaluator);
        Map<String, ? extends Object> mapM30862a = C7380c.m30862a(listM30855c);
        if (mapM30862a != null && listMo29032l != null) {
            for (Object obj : listMo29032l) {
                if (Intrinsics.m30301c(evaluator.mo34073a(mapM30862a, obj), Boolean.TRUE)) {
                    return obj;
                }
            }
        }
        return null;
    }

    @Override // p229jt.InterfaceC6919a
    @Nullable
    /* JADX INFO: renamed from: l */
    public List<Object> mo29032l(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo29032l(list, obj, interfaceC8378l);
    }
}

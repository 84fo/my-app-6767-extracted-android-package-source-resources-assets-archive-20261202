package p573xs;

import at.InterfaceC0938d;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: xs.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lxs/c;", "Lrs/b;", "Lat/d;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "e", "(Ljava/util/List;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12963c implements InterfaceC10822b, InterfaceC0938d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12963c f47593a = new C12963c();

    @Override // at.InterfaceC0938d
    /* JADX INFO: renamed from: b */
    public boolean mo5453b(@Nullable Object obj) {
        return super.mo5453b(obj);
    }

    /* JADX INFO: renamed from: e */
    public final Object m49569e(List<? extends Object> list) {
        int size = list.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return CollectionsKt.firstOrNull(list);
        }
        if (size != 2) {
            if (size != 3) {
                return mo5453b(CollectionsKt.firstOrNull(list)) ? C7380c.m30863b(list) : m49569e(list.subList(2, list.size()));
            }
            return mo5453b(CollectionsKt.firstOrNull(list)) ? C7380c.m30863b(list) : C7380c.m30864c(list);
        }
        if (mo5453b(CollectionsKt.firstOrNull(list))) {
            return C7380c.m30863b(list);
        }
        return null;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        return m49569e(C7378a.m30855c(expression));
    }
}

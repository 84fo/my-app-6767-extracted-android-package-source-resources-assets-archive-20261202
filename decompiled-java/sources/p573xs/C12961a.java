package p573xs;

import at.InterfaceC0938d;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: xs.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lxs/a;", "Lrs/b;", "Lat/d;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12961a implements InterfaceC10822b, InterfaceC0938d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12961a f47591a = new C12961a();

    @Override // at.InterfaceC0938d
    /* JADX INFO: renamed from: b */
    public boolean mo5453b(@Nullable Object obj) {
        return super.mo5453b(obj);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[RETURN] */
    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<Object> listM30855c = C7378a.m30855c(expression);
        List<Object> list = listM30855c;
        boolean z10 = list instanceof Collection;
        if (!z10 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof Boolean)) {
                    for (Object obj : list) {
                        if (!f47591a.mo5453b(obj)) {
                            if (obj == null) {
                                return CollectionsKt.m30044o0(listM30855c);
                            }
                            return obj;
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        return CollectionsKt.m30044o0(listM30855c);
                    }
                    return obj;
                }
            }
        }
        boolean z11 = true;
        if (!z10 || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!f47591a.mo5453b(it2.next())) {
                    z11 = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z11);
    }
}

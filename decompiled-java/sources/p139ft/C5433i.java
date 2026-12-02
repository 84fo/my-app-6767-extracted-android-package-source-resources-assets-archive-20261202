package p139ft;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ft.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lft/i;", "Lrs/b;", "Lft/o;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5433i implements InterfaceC10822b, InterfaceC5439o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5433i f21329a = new C5433i();

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        Object objM52691b;
        List<Object> listM30855c = C7378a.m30855c(expression);
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object obj = listM30855c.get(0);
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = listM30855c.get(1);
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = listM30855c.get(2);
            Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.String");
            ReplaceData replaceData = new ReplaceData((String) obj, (String) obj2, (String) obj3);
            AbstractC5435k.Companion companion2 = AbstractC5435k.INSTANCE;
            Object obj4 = listM30855c.get(3);
            Intrinsics.m30302d(obj4, "null cannot be cast to non-null type kotlin.String");
            objM52691b = C13946n.m52691b(companion2.m24825a((String) obj4, replaceData).invoke());
        } catch (Throwable th2) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return objM52691b;
        }
        return null;
    }
}

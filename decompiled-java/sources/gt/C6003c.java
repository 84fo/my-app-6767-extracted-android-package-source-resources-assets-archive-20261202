package gt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p139ft.InterfaceC5439o;
import p255kt.C7378a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7323c;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: gt.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lgt/c;", "Lrs/b;", "Lft/o;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lkotlin/time/c;", "c", "(Ljava/util/List;)Ljava/util/List;", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)Ljava/lang/Integer;", "Lgt/b;", "Lgt/b;", "formatter", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6003c implements InterfaceC10822b, InterfaceC5439o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6003c f23263a = new C6003c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C6002b formatter = new C6002b();

    /* JADX INFO: renamed from: b */
    public final Integer m26359b(List<C7323c> list) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(Integer.valueOf(((C7323c) CollectionsKt.m30033d0(list)).compareTo((C7323c) CollectionsKt.m30044o0(list))));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (!C13946n.m52697h(objM52691b)) {
            if (C13946n.m52696g(objM52691b)) {
                objM52691b = null;
            }
            return (Integer) objM52691b;
        }
        int iIntValue = ((Number) objM52691b).intValue();
        if (iIntValue > 0) {
            return 1;
        }
        return iIntValue < 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public final List<C7323c> m26360c(List<? extends Object> list) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object obj = list.get(2);
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            EnumC6001a enumC6001aValueOf = EnumC6001a.valueOf((String) obj);
            C6002b c6002b = formatter;
            Object obj2 = list.get(0);
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.String");
            C7323c c7323cM26356a = c6002b.m26356a((String) obj2, enumC6001aValueOf);
            Object obj3 = list.get(1);
            Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.String");
            objM52691b = C13946n.m52691b(C7220p.m30218n(c7323cM26356a, c6002b.m26356a((String) obj3, enumC6001aValueOf)));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        return (List) objM52691b;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<C7323c> listM26360c = m26360c(C7378a.m30855c(expression));
        if (listM26360c != null) {
            return m26359b(listM26360c);
        }
        return null;
    }
}

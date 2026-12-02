package p315ns;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ns.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lns/c;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lns/d;", "c", "(Ljava/util/List;)Lns/d;", BuildConfig.FLAVOR, "a", "(Ljava/util/List;)Ljava/lang/Integer;", BuildConfig.FLAVOR, "b", "(Lns/d;)Ljava/lang/String;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9026c implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9026c f34448a = new C9026c();

    /* JADX INFO: renamed from: a */
    public final Integer m36920a(List<? extends Object> list) {
        Object obj = list.get(4);
        Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.Number");
        Number number = (Number) obj;
        if (number.doubleValue() != number.intValue()) {
            number = null;
        }
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m36921b(JoinToStringArguments joinToStringArguments) {
        return CollectionsKt.m30042m0(joinToStringArguments.m36923a(), joinToStringArguments.getSeparator(), joinToStringArguments.getPrefix(), joinToStringArguments.getPostfix(), joinToStringArguments.getLimit(), joinToStringArguments.getTruncated(), null, 32, null);
    }

    /* JADX INFO: renamed from: c */
    public final JoinToStringArguments m36922c(List<? extends Object> list) {
        Object objM52691b;
        JoinToStringArguments joinToStringArguments;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Integer numM36920a = f34448a.m36920a(list);
            if (numM36920a != null) {
                int iIntValue = numM36920a.intValue();
                List<Object> listM30855c = C7378a.m30855c(list.get(0));
                Object obj = list.get(1);
                Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = list.get(2);
                Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                Object obj3 = list.get(3);
                Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = list.get(5);
                Intrinsics.m30302d(obj4, "null cannot be cast to non-null type kotlin.String");
                joinToStringArguments = new JoinToStringArguments(listM30855c, str, str2, (String) obj3, iIntValue, (String) obj4);
            } else {
                joinToStringArguments = null;
            }
            objM52691b = C13946n.m52691b(joinToStringArguments);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return (JoinToStringArguments) objM52691b;
        }
        return null;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        JoinToStringArguments joinToStringArgumentsM36922c = m36922c(C7378a.m30855c(expression));
        if (joinToStringArgumentsM36922c != null) {
            return m36921b(joinToStringArgumentsM36922c);
        }
        return null;
    }
}

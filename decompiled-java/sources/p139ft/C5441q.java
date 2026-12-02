package p139ft;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;
import p638kotlin.text.StringsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ft.q */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f*\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lft/q;", "Lrs/b;", "Lft/o;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lft/r;", "c", "(Ljava/util/List;)Lft/r;", BuildConfig.FLAVOR, "Lft/s;", "d", "(Ljava/lang/String;)Lft/s;", "b", "(Lft/r;)Ljava/lang/String;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5441q implements InterfaceC10822b, InterfaceC5439o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5441q f21338a = new C5441q();

    /* JADX INFO: renamed from: b */
    public final String m24832b(TrimArguments trimArguments) {
        AbstractC5443s mode = trimArguments.getMode();
        if (Intrinsics.m30301c(mode, AbstractC5443s.c.f21344a)) {
            return StringsKt.m30515q1(trimArguments.getText(), trimArguments.getChar());
        }
        if (Intrinsics.m30301c(mode, AbstractC5443s.b.f21343a)) {
            return StringsKt.m30513p1(trimArguments.getText(), trimArguments.getChar());
        }
        if (Intrinsics.m30301c(mode, AbstractC5443s.a.f21342a)) {
            return StringsKt.m30511o1(trimArguments.getText(), trimArguments.getChar());
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: c */
    public final TrimArguments m24833c(List<? extends Object> list) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object obj = list.get(0);
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.String");
            char cM30544y1 = C7297c0.m30544y1((String) obj2);
            C5441q c5441q = f21338a;
            Object obj3 = list.get(2);
            Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.String");
            objM52691b = C13946n.m52691b(new TrimArguments((String) obj, cM30544y1, c5441q.m24834d((String) obj3)));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return (TrimArguments) objM52691b;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC5443s m24834d(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 100571) {
                if (iHashCode != 109757538) {
                    if (iHashCode == 2144573977 && str.equals("bothEnds")) {
                        return AbstractC5443s.a.f21342a;
                    }
                } else if (str.equals("start")) {
                    return AbstractC5443s.c.f21344a;
                }
            } else if (str.equals("end")) {
                return AbstractC5443s.b.f21343a;
            }
        }
        throw new IllegalStateException("Invalid TrimMode value");
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        TrimArguments trimArgumentsM24833c = m24833c(C7378a.m30855c(expression));
        if (trimArgumentsM24833c != null) {
            return m24832b(trimArgumentsM24833c);
        }
        return null;
    }
}

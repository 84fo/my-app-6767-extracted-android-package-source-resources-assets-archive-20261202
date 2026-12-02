package p060ct;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ct.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lct/h;", "Lrs/b;", "Lct/i;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3455h implements InterfaceC10822b, InterfaceC3456i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3455h f15045a = new C3455h();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m18314g(int i10, int i11) {
        return i10 <= i11;
    }

    @Override // ss.InterfaceC11110a
    @Nullable
    /* JADX INFO: renamed from: b */
    public Boolean mo18304b(@Nullable Object obj) {
        return super.mo18304b(obj);
    }

    @Override // ss.InterfaceC11111b
    @Nullable
    /* JADX INFO: renamed from: d */
    public List<Comparable<?>> mo18305d(@Nullable Comparable<?> comparable, @Nullable Comparable<?> comparable2) {
        return super.mo18305d(comparable, comparable2);
    }

    @Override // ss.InterfaceC11112c
    /* JADX INFO: renamed from: e */
    public boolean mo18306e(@Nullable List<? extends Object> list, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2) {
        return super.mo18306e(list, function2);
    }

    @Override // ss.InterfaceC11111b
    @Nullable
    /* JADX INFO: renamed from: h */
    public List<Comparable<?>> mo18307h(@Nullable Comparable<?> comparable, @Nullable Comparable<?> comparable2) {
        return super.mo18307h(comparable, comparable2);
    }

    @Override // p060ct.InterfaceC3456i
    /* JADX INFO: renamed from: i */
    public boolean mo18312i(@Nullable List<? extends Object> list, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2) {
        return super.mo18312i(list, function2);
    }

    @Override // rs.InterfaceC10822b
    @NotNull
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        return Boolean.valueOf(mo18312i(C7378a.m30855c(expression), new Function2() { // from class: ct.g
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C3455h.m18314g(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        }));
    }
}

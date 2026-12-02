package p633zs;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: zs.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lzs/b;", "Lrs/b;", "Lzs/e;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", BuildConfig.FLAVOR, "r", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13923b implements InterfaceC10822b, InterfaceC13926e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13923b f50545a = new C13923b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m52655s(int i10, int i11) {
        return i10 == i11;
    }

    @Override // p633zs.InterfaceC13926e, at.InterfaceC0935a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo5447a(@Nullable Object obj) {
        return super.mo5447a(obj);
    }

    @Override // ss.InterfaceC11110a
    @Nullable
    /* JADX INFO: renamed from: b */
    public Boolean mo18304b(@Nullable Object obj) {
        return super.mo18304b(obj);
    }

    @Override // p633zs.InterfaceC13926e, p604ys.InterfaceC13402c
    /* JADX INFO: renamed from: c */
    public boolean mo51076c(@Nullable Object obj, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2) {
        return super.mo51076c(obj, function2);
    }

    @Override // p633zs.InterfaceC13926e, ss.InterfaceC11111b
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

    @Override // at.InterfaceC0937c
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo5451k(@Nullable Object obj) {
        return super.mo5451k(obj);
    }

    @Override // rs.InterfaceC10822b
    @NotNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Boolean mo7639l(@Nullable Object expression, @Nullable Object data) {
        return Boolean.valueOf(!mo51076c(expression, new Function2() { // from class: zs.a
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C13923b.m52655s(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        }));
    }
}

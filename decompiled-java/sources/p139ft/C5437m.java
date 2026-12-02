package p139ft;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ft.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t*\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lft/m;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lft/n;", "b", "(Ljava/util/List;)Lft/n;", BuildConfig.FLAVOR, "a", "(Lft/n;)Ljava/util/List;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5437m implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5437m f21334a = new C5437m();

    /* JADX INFO: renamed from: a */
    public final List<String> m24828a(SplitArguments splitArguments) {
        List<Object> listM24830a = splitArguments.m24830a();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM24830a, 10));
        for (Object obj : listM24830a) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) obj);
        }
        String[] strArr = (String[]) CollectionsKt.m30018Q0(arrayList).toArray(new String[0]);
        return StringsKt.split$default(splitArguments.getText(), (String[]) Arrays.copyOf(strArr, strArr.length), false, 0, 6, null);
    }

    /* JADX INFO: renamed from: b */
    public final SplitArguments m24829b(List<? extends Object> list) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object obj = list.get(0);
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            objM52691b = C13946n.m52691b(new SplitArguments((String) obj, (List) obj2));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return (SplitArguments) objM52691b;
        }
        return null;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        SplitArguments splitArgumentsM24829b = m24829b(C7378a.m30855c(expression));
        if (splitArgumentsM24829b != null) {
            return m24828a(splitArgumentsM24829b);
        }
        return null;
    }
}

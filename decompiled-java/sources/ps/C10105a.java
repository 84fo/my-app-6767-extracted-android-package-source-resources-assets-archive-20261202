package ps;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ms.C8376j;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ps.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u0004\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ)\u0010\u0013\u001a\u00020\u0011*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lps/a;", "Lms/l;", "Lps/b;", "operations", "<init>", "(Lps/b;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "expression", "data", "a", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "logic", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "c", "Lrs/b;", "operator", "d", "(Ljava/util/Map;Ljava/lang/Object;)Lrs/b;", "Lps/b;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10105a implements InterfaceC8378l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LogicOperations operations;

    public C10105a(@NotNull LogicOperations operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.operations = operations;
    }

    @Override // ms.InterfaceC8378l
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo34073a(@NotNull Map<String, ? extends Object> expression, @Nullable Object data) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        return m40345b(expression, data);
    }

    /* JADX INFO: renamed from: b */
    public final Object m40345b(Object logic, Object data) {
        if (!(logic instanceof List)) {
            if (!(logic instanceof Map)) {
                return logic;
            }
            Map<?, ?> map = (Map) logic;
            return map.isEmpty() ? data : m40346c(map, data);
        }
        Iterable iterable = (Iterable) logic;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m40345b(it.next(), data));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public final Object m40346c(Map<?, ?> logic, Object data) throws C8376j {
        Object objM40345b;
        Object objE0 = CollectionsKt.m30034e0(logic.keySet());
        Object obj = logic.get(objE0);
        if (CollectionsKt.m30026W(this.operations.m40348a().keySet(), objE0)) {
            InterfaceC10821a interfaceC10821a = this.operations.m40348a().get(objE0);
            if (interfaceC10821a != null) {
                return interfaceC10821a.mo36919j(obj, data, this);
            }
            return null;
        }
        InterfaceC10822b interfaceC10822bM40347d = m40347d(this.operations.m40349b(), objE0);
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            objM40345b = new ArrayList(C7222q.m30228u(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                objM40345b.add(m40345b(it.next(), data));
            }
        } else {
            objM40345b = obj instanceof Map ? m40345b(obj, data) : m40345b(obj, data);
        }
        return interfaceC10822bM40347d.mo7639l(objM40345b, data);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC10822b m40347d(Map<String, ? extends InterfaceC10822b> map, Object obj) throws C8376j {
        InterfaceC10822b interfaceC10822b = map.get(obj);
        if (interfaceC10822b != null) {
            return interfaceC10822b;
        }
        throw new C8376j("Operation " + obj + " not found.");
    }
}

package us;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p462ts.ArrayOperationInputData;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10821a;

/* JADX INFO: renamed from: us.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lus/b;", "Lrs/a;", "Lus/e;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mappingOperation", BuildConfig.FLAVOR, "expressionValues", BuildConfig.FLAVOR, "a", "(Ljava/util/Map;Ljava/util/List;)Ljava/lang/Boolean;", "Lus/c;", "f", "(Lus/c;Lms/l;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11905b implements InterfaceC10821a, InterfaceC11908e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11905b f43642a = new C11905b();

    @Override // us.InterfaceC11908e, p462ts.InterfaceC11555a
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo44919a(Map map, List list) {
        return mo44919a((Map<String, ? extends Object>) map, (List<? extends Object>) list);
    }

    @Override // at.InterfaceC0938d
    /* JADX INFO: renamed from: b */
    public boolean mo5453b(@Nullable Object obj) {
        return super.mo5453b(obj);
    }

    @Override // us.InterfaceC11908e
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo46072c(@Nullable Object obj, @Nullable Object obj2, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo46072c(obj, obj2, interfaceC8378l);
    }

    @Override // p462ts.InterfaceC11555a
    @NotNull
    /* JADX INFO: renamed from: e */
    public ArrayOperationInputData mo44920e(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo44920e(list, obj, interfaceC8378l);
    }

    @Override // us.InterfaceC11908e
    @Nullable
    /* JADX INFO: renamed from: f */
    public Object mo46073f(@NotNull OccurrenceCheckInputData data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Iterator<T> it = data.m46075b().iterator();
        while (it.hasNext()) {
            if (f43642a.mo5453b(evaluator.mo34073a(data.m46074a(), it.next()))) {
                return Boolean.FALSE;
            }
        }
        return data.getOperationDefault();
    }

    @Override // p462ts.InterfaceC11560f
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo44925i(@Nullable Object obj, @Nullable Object obj2, @NotNull InterfaceC8378l interfaceC8378l, @NotNull Function2<? super ArrayOperationInputData, ? super InterfaceC8378l, ? extends Object> function2) {
        return super.mo44925i(obj, obj2, interfaceC8378l, function2);
    }

    @Override // rs.InterfaceC10821a
    @Nullable
    /* JADX INFO: renamed from: j */
    public Object mo36919j(@Nullable Object expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        return mo46072c(expression, data, evaluator);
    }

    @Override // p229jt.InterfaceC6919a
    @Nullable
    /* JADX INFO: renamed from: l */
    public List<Object> mo29032l(@NotNull List<? extends Object> list, @Nullable Object obj, @NotNull InterfaceC8378l interfaceC8378l) {
        return super.mo29032l(list, obj, interfaceC8378l);
    }

    @Override // us.InterfaceC11908e, p462ts.InterfaceC11555a
    @NotNull
    /* JADX INFO: renamed from: a */
    public Boolean mo44919a(@Nullable Map<String, ? extends Object> mappingOperation, @NotNull List<? extends Object> expressionValues) {
        Intrinsics.checkNotNullParameter(expressionValues, "expressionValues");
        return Boolean.TRUE;
    }
}

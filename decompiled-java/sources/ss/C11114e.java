package ss;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ss.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lss/e;", "Lrs/b;", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "logger", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11114e implements InterfaceC10822b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Function1<Object, Unit> logger;

    public C11114e(@Nullable Function1<Object, Unit> function1) {
        this.logger = function1;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        Object objFirstOrNull = CollectionsKt.firstOrNull(C7378a.m30855c(expression));
        Function1<Object, Unit> function1 = this.logger;
        if (function1 != null) {
            function1.invoke(objFirstOrNull);
        }
        return objFirstOrNull;
    }
}

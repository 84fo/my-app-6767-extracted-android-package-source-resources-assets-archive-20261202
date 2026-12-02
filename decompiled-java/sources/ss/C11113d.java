package ss;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.text.StringsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ss.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lss/d;", "Lrs/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11113d implements InterfaceC10822b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11113d f41176a = new C11113d();

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean mo7639l(@Nullable Object expression, @Nullable Object data) {
        Object objFirstOrNull = CollectionsKt.firstOrNull(C7378a.m30855c(expression));
        Object objM30863b = C7380c.m30863b(C7378a.m30855c(expression));
        if (objM30863b instanceof String) {
            return Boolean.valueOf(StringsKt.m30482a0((CharSequence) objM30863b, String.valueOf(objFirstOrNull), false, 2, null));
        }
        return objM30863b instanceof List ? Boolean.valueOf(((List) objM30863b).contains(objFirstOrNull)) : Boolean.FALSE;
    }
}

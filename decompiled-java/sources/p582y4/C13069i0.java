package p582y4;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.i0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Ly4/m;", BuildConfig.FLAVOR, "sql", BuildConfig.FLAVOR, "b", "(Ly4/m;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13069i0 {
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m49921b(@NotNull InterfaceC13076m interfaceC13076m, @NotNull String str, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objMo240a = interfaceC13076m.mo240a(str, new Function1() { // from class: y4.h0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C13069i0.m49922c((InterfaceC5641d) obj));
            }
        }, interfaceC4681b);
        return objMo240a == C5447c.m24843e() ? objMo240a : Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m49922c(InterfaceC5641d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo233n3();
    }
}

package p583y5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7266l;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.m0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, m29992d2 = {"T", "Ly5/l0;", BuildConfig.FLAVOR, "label", "Lkotlin/Function0;", "block", "a", "(Ly5/l0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13115m0 {
    /* JADX INFO: renamed from: a */
    public static final <T> T m50128a(@NotNull InterfaceC13113l0 interfaceC13113l0, @NotNull String label, @NotNull Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(interfaceC13113l0, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean zIsEnabled = interfaceC13113l0.isEnabled();
        if (zIsEnabled) {
            try {
                interfaceC13113l0.mo50072a(label);
            } finally {
                C7266l.m30385b(1);
                if (zIsEnabled) {
                    interfaceC13113l0.mo50075d();
                }
                C7266l.m30384a(1);
            }
        }
        return block.invoke();
    }
}

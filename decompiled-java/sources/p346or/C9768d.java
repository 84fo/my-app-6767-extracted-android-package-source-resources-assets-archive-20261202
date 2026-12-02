package p346or;

import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: or.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lor/c;", "Lor/i;", "a", "(Lor/c;)Lor/i;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9768d {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final UiComponentScreen m39128a(@NotNull InterfaceC9767c interfaceC9767c) {
        Intrinsics.checkNotNullParameter(interfaceC9767c, "<this>");
        return new UiComponentScreen(interfaceC9767c.getComponents(), interfaceC9767c.mo31663W0(), interfaceC9767c.getStyles());
    }
}

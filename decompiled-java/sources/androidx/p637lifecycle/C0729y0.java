package androidx.p637lifecycle;

import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1021p0;
import p286m4.C7879b;
import p286m4.C7880c;
import p286m4.C7883f;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.y0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lm4/f;", "a", "Lm4/f;", "VIEW_MODEL_SCOPE_LOCK", "Landroidx/lifecycle/x0;", "Lav/p0;", "(Landroidx/lifecycle/x0;)Lav/p0;", "viewModelScope", "lifecycle-viewmodel"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0729y0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7883f f3098a = new C7883f();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1021p0 m3756a(@NotNull AbstractC0727x0 abstractC0727x0) {
        C7879b c7879bM32353a;
        Intrinsics.checkNotNullParameter(abstractC0727x0, "<this>");
        synchronized (f3098a) {
            c7879bM32353a = (C7879b) abstractC0727x0.m3754c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c7879bM32353a == null) {
                c7879bM32353a = C7880c.m32353a();
                abstractC0727x0.m3752a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c7879bM32353a);
            }
        }
        return c7879bM32353a;
    }
}

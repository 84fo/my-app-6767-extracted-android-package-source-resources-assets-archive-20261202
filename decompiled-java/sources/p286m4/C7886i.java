package p286m4;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import org.jetbrains.annotations.NotNull;
import p263l4.CreationExtras;
import p349ou.C9807a;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m4.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/a1$c;", "factory", "Lxu/c;", "modelClass", "Ll4/a;", "extras", "a", "(Landroidx/lifecycle/a1$c;Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "lifecycle-viewmodel"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7886i {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <VM extends AbstractC0727x0> VM m32367a(@NotNull C0677a1.c factory, @NotNull InterfaceC12969c<VM> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            try {
                return (VM) factory.mo3617c(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return (VM) factory.mo3584a(C9807a.m39206a(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) factory.mo3585b(C9807a.m39206a(modelClass), extras);
        }
    }
}

package p286m4;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import org.jetbrains.annotations.NotNull;
import p263l4.CreationExtras;
import p349ou.C9807a;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m4.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lm4/d;", "Landroidx/lifecycle/a1$c;", "<init>", "()V", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", "Ll4/a;", "extras", "c", "(Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7881d implements C0677a1.c {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C7881d f29829b = new C7881d();

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: c */
    public <T extends AbstractC0727x0> T mo3617c(@NotNull InterfaceC12969c<T> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return (T) C7882e.f29830a.m32354a(C9807a.m39206a(modelClass));
    }
}

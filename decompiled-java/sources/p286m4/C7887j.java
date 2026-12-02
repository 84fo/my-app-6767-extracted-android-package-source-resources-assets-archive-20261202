package p286m4;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p263l4.CreationExtras;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m4.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lm4/j;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", BuildConfig.FLAVOR, "c", "(Lxu/c;)Ljava/lang/String;", "VM", "d", "()Landroidx/lifecycle/x0;", "Landroidx/lifecycle/c1;", "owner", "Landroidx/lifecycle/a1$c;", "b", "(Landroidx/lifecycle/c1;)Landroidx/lifecycle/a1$c;", "Ll4/a;", "a", "(Landroidx/lifecycle/c1;)Ll4/a;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7887j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7887j f29839a = new C7887j();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CreationExtras m32368a(@NotNull InterfaceC0683c1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof InterfaceC0698j ? ((InterfaceC0698j) owner).mo3662Y() : CreationExtras.b.f28558c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C0677a1.c m32369b(@NotNull InterfaceC0683c1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof InterfaceC0698j ? ((InterfaceC0698j) owner).mo3661W() : C7881d.f29829b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final <T extends AbstractC0727x0> String m32370c(@NotNull InterfaceC12969c<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String strM32352a = C7878a.m32352a(modelClass);
        if (strM32352a == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strM32352a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final <VM extends AbstractC0727x0> VM m32371d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}

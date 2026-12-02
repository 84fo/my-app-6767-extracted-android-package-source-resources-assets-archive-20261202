package p549x2;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x2.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lx2/f;", BuildConfig.FLAVOR, "T", "Lx2/e;", BuildConfig.FLAVOR, "maxPoolSize", "<init>", "(I)V", "b", "()Ljava/lang/Object;", "instance", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/Object;", "lock", "core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C12777f<T> extends C12776e<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    public C12777f(int i10) {
        super(i10);
        this.lock = new Object();
    }

    @Override // p549x2.C12776e, p549x2.InterfaceC12775d
    /* JADX INFO: renamed from: a */
    public boolean mo48578a(@NotNull T instance) {
        boolean zMo48578a;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.lock) {
            zMo48578a = super.mo48578a(instance);
        }
        return zMo48578a;
    }

    @Override // p549x2.C12776e, p549x2.InterfaceC12775d
    @Nullable
    /* JADX INFO: renamed from: b */
    public T mo48579b() {
        T t8;
        synchronized (this.lock) {
            t8 = (T) super.mo48579b();
        }
        return t8;
    }
}

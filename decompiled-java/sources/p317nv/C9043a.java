package p317nv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lnv/a;", "Lnv/g;", "<init>", "()V", BuildConfig.FLAVOR, "T", "Lxu/c;", "key", "value", "b", "(Lxu/c;Ljava/lang/Object;)Lnv/g;", "a", "(Lxu/c;)Ljava/lang/Object;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9043a extends AbstractC9049g {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9043a f34462a = new C9043a();

    public C9043a() {
        super(null);
    }

    @Override // p317nv.AbstractC9049g
    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T mo36933a(@NotNull InterfaceC12969c<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // p317nv.AbstractC9049g
    @NotNull
    /* JADX INFO: renamed from: b */
    public <T> AbstractC9049g mo36934b(@NotNull InterfaceC12969c<T> key, @Nullable T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return value != null ? new C9048f(key, value, this) : this;
    }

    @NotNull
    public String toString() {
        return "{}";
    }
}

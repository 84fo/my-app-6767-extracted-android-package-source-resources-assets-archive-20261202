package p313nn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: nn.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u001a\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u001b"}, m29992d2 = {"Lnn/m;", BuildConfig.FLAVOR, "W", "Lnn/g;", "wrapped", BuildConfig.FLAVOR, "name", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "c", "Ljava/lang/String;", "getName", "d", "compatibilityKey", "wf1-core-common"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final /* data */ class C8804m<W> implements InterfaceC8793g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final W wrapped;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String compatibilityKey;

    public C8804m(@NotNull W wrapped, @NotNull String name) {
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(name, "name");
        this.wrapped = wrapped;
        this.name = name;
        if (StringsKt.m30512p0(name)) {
            throw new IllegalArgumentException("name must not be blank.");
        }
        this.compatibilityKey = InterfaceC8793g.INSTANCE.m36155a(wrapped, name);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final W m36185a() {
        return this.wrapped;
    }

    @Override // p313nn.InterfaceC8793g
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getCompatibilityKey() {
        return this.compatibilityKey;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C8804m)) {
            return false;
        }
        C8804m c8804m = (C8804m) other;
        return Intrinsics.m30301c(this.wrapped, c8804m.wrapped) && Intrinsics.m30301c(this.name, c8804m.name);
    }

    public int hashCode() {
        return (this.wrapped.hashCode() * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return super.toString() + ": " + getCompatibilityKey();
    }
}

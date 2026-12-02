package p069d7;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, m29992d2 = {"Ld7/c;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/graphics/Bitmap;", "Lcoil3/Bitmap;", "input", "Lz6/g;", "size", "b", "(Landroid/graphics/Bitmap;Lz6/g;Leu/b;)Ljava/lang/Object;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "cacheKey", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC3585c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract String getCacheKey();

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract Object mo19070b(@NotNull Bitmap bitmap, @NotNull Size size, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b);

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AbstractC3585c) && Intrinsics.m30301c(getCacheKey(), ((AbstractC3585c) other).getCacheKey());
    }

    public int hashCode() {
        return getCacheKey().hashCode();
    }

    @NotNull
    public String toString() {
        return C7252d0.m30323b(getClass()).mo30348h() + "(cacheKey=" + getCacheKey() + ')';
    }
}

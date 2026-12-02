package p468u3;

import com.github.luben.zstd.BuildConfig;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: u3.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lu3/f;", "T", "Lu3/d0;", "value", BuildConfig.FLAVOR, "hashCode", "version", "<init>", "(Ljava/lang/Object;II)V", BuildConfig.FLAVOR, "b", "()V", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "I", "getHashCode", "()I", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11604f<T> extends AbstractC11601d0<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final T value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int hashCode;

    public C11604f(T t8, int i10, int i11) {
        super(i11, null);
        this.value = t8;
        this.hashCode = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m45028b() {
        T t8 = this.value;
        if ((t8 != null ? t8.hashCode() : 0) != this.hashCode) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final T m45029c() {
        return this.value;
    }
}

package p613z5;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p150g6.WorkGenerationalId;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.b0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lz5/b0;", "Lz5/z;", "delegate", "<init>", "(Lz5/z;)V", "Lg6/w;", "id", "Lz5/y;", "c", "(Lg6/w;)Lz5/y;", "f", BuildConfig.FLAVOR, "workSpecId", BuildConfig.FLAVOR, "remove", "(Ljava/lang/String;)Ljava/util/List;", BuildConfig.FLAVOR, "b", "(Lg6/w;)Z", "Lz5/z;", BuildConfig.FLAVOR, "Ljava/lang/Object;", "lock", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13664b0 implements InterfaceC13729z {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13729z delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    public C13664b0(@NotNull InterfaceC13729z delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.lock = new Object();
    }

    @Override // p613z5.InterfaceC13729z
    /* JADX INFO: renamed from: b */
    public boolean mo52100b(@NotNull WorkGenerationalId id2) {
        boolean zMo52100b;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.lock) {
            zMo52100b = this.delegate.mo52100b(id2);
        }
        return zMo52100b;
    }

    @Override // p613z5.InterfaceC13729z
    @NotNull
    /* JADX INFO: renamed from: c */
    public C13727y mo52101c(@NotNull WorkGenerationalId id2) {
        C13727y c13727yMo52101c;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.lock) {
            c13727yMo52101c = this.delegate.mo52101c(id2);
        }
        return c13727yMo52101c;
    }

    @Override // p613z5.InterfaceC13729z
    @Nullable
    /* JADX INFO: renamed from: f */
    public C13727y mo52102f(@NotNull WorkGenerationalId id2) {
        C13727y c13727yMo52102f;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.lock) {
            c13727yMo52102f = this.delegate.mo52102f(id2);
        }
        return c13727yMo52102f;
    }

    @Override // p613z5.InterfaceC13729z
    @NotNull
    public List<C13727y> remove(@NotNull String workSpecId) {
        List<C13727y> listRemove;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.lock) {
            listRemove = this.delegate.remove(workSpecId);
        }
        return listRemove;
    }
}

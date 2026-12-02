package p124f7;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p614z6.Size;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: f7.q */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\r"}, m29992d2 = {"Lf7/q;", "Lf7/o;", BuildConfig.FLAVOR, "allowHardware", "<init>", "(Z)V", "Lz6/g;", "size", "a", "(Lz6/g;)Z", "b", "()Z", "Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4968q implements InterfaceC4966o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean allowHardware;

    public C4968q(boolean z10) {
        this.allowHardware = z10;
    }

    @Override // p124f7.InterfaceC4966o
    /* JADX INFO: renamed from: a */
    public boolean mo23777a(@NotNull Size size) {
        return this.allowHardware;
    }

    @Override // p124f7.InterfaceC4966o
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getAllowHardware() {
        return this.allowHardware;
    }
}

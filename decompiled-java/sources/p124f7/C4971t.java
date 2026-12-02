package p124f7;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p614z6.InterfaceC13731a;
import p614z6.Size;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: f7.t */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lf7/t;", "Lf7/o;", "Lf7/u;", "logger", "<init>", "(Lf7/u;)V", "Lz6/g;", "size", BuildConfig.FLAVOR, "a", "(Lz6/g;)Z", "b", "()Z", "Lf7/u;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4971t implements InterfaceC4966o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC4972u logger;

    public C4971t(@Nullable InterfaceC4972u interfaceC4972u) {
        this.logger = interfaceC4972u;
    }

    @Override // p124f7.InterfaceC4966o
    /* JADX INFO: renamed from: a */
    public boolean mo23777a(@NotNull Size size) {
        InterfaceC13731a interfaceC13731aM52264d = size.m52264d();
        if ((interfaceC13731aM52264d instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52264d).getPx() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        InterfaceC13731a interfaceC13731aM52263c = size.m52263c();
        return (interfaceC13731aM52263c instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52263c).getPx() : Integer.MAX_VALUE) > 100;
    }

    @Override // p124f7.InterfaceC4966o
    /* JADX INFO: renamed from: b */
    public boolean getAllowHardware() {
        return C4962k.f20137a.m23770b(this.logger);
    }
}

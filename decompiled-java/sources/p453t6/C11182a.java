package p453t6;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.InterfaceC7463n;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: t6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\"\u0010\"\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u001e\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0014\u0010%\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010!¨\u0006&"}, m29992d2 = {"Lt6/a;", "Lt6/i;", "Lt6/j;", "weakMemoryCache", "<init>", "(Lt6/j;)V", "Lt6/d$b;", "key", "Lt6/d$c;", "a", "(Lt6/d$b;)Lt6/d$c;", "Ll6/n;", "image", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "extras", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "g", "(Lt6/d$b;Ll6/n;Ljava/util/Map;J)V", BuildConfig.FLAVOR, "e", "(Lt6/d$b;)Z", "f", "(J)V", "clear", "()V", "Lt6/j;", "b", "J", "d", "()J", "maxSize", "i", "c", "initialMaxSize", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11182a implements InterfaceC11190i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11191j weakMemoryCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long maxSize;

    public C11182a(@NotNull InterfaceC11191j interfaceC11191j) {
        this.weakMemoryCache = interfaceC11191j;
    }

    @Override // p453t6.InterfaceC11190i
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC11185d.Value mo43986a(@NotNull InterfaceC11185d.Key key) {
        return null;
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: b */
    public void mo43987b(long j10) {
        this.maxSize = j10;
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: c */
    public long getInitialMaxSize() {
        return 0L;
    }

    @Override // p453t6.InterfaceC11190i
    public void clear() {
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: e */
    public boolean mo43990e(@NotNull InterfaceC11185d.Key key) {
        return false;
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: f */
    public void mo43991f(long size) {
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: g */
    public void mo43992g(@NotNull InterfaceC11185d.Key key, @NotNull InterfaceC7463n image, @NotNull Map<String, ? extends Object> extras, long size) {
        this.weakMemoryCache.mo43996g(key, image, extras, size);
    }

    @Override // p453t6.InterfaceC11190i
    /* JADX INFO: renamed from: i */
    public long mo43993i() {
        return 0L;
    }
}

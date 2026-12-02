package p453t6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: t6.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R$\u0010%\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010#\"\u0004\b\u001b\u0010\u0017R\u0014\u0010&\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010#¨\u0006'"}, m29992d2 = {"Lt6/f;", "Lt6/d;", "Lt6/i;", "strongMemoryCache", "Lt6/j;", "weakMemoryCache", "<init>", "(Lt6/i;Lt6/j;)V", "Lt6/d$b;", "key", "Lt6/d$c;", "a", "(Lt6/d$b;)Lt6/d$c;", "value", BuildConfig.FLAVOR, "g", "(Lt6/d$b;Lt6/d$c;)V", BuildConfig.FLAVOR, "e", "(Lt6/d$b;)Z", BuildConfig.FLAVOR, "size", "f", "(J)V", "clear", "()V", "Lt6/i;", "b", "Lt6/j;", BuildConfig.FLAVOR, "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "i", "()J", "d", "maxSize", "initialMaxSize", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11187f implements InterfaceC11185d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11190i strongMemoryCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11191j weakMemoryCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    public C11187f(@NotNull InterfaceC11190i interfaceC11190i, @NotNull InterfaceC11191j interfaceC11191j) {
        this.strongMemoryCache = interfaceC11190i;
        this.weakMemoryCache = interfaceC11191j;
    }

    @Override // p453t6.InterfaceC11185d
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC11185d.Value mo43997a(@NotNull InterfaceC11185d.Key key) {
        InterfaceC11185d.Value valueMo43986a;
        synchronized (this.lock) {
            try {
                valueMo43986a = this.strongMemoryCache.mo43986a(key);
                if (valueMo43986a == null) {
                    valueMo43986a = this.weakMemoryCache.mo43994a(key);
                }
                if (valueMo43986a != null && !valueMo43986a.getImage().getShareable()) {
                    m44020e(key);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return valueMo43986a;
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: b */
    public void mo43998b(long j10) {
        synchronized (this.lock) {
            this.strongMemoryCache.mo43987b(j10);
            Unit unit = Unit.f28062a;
        }
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: c */
    public long mo43999c() {
        long jMo43988c;
        synchronized (this.lock) {
            jMo43988c = this.strongMemoryCache.getInitialMaxSize();
        }
        return jMo43988c;
    }

    @Override // p453t6.InterfaceC11185d
    public void clear() {
        synchronized (this.lock) {
            this.strongMemoryCache.clear();
            this.weakMemoryCache.clear();
            Unit unit = Unit.f28062a;
        }
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: d */
    public long mo44000d() {
        long maxSize;
        synchronized (this.lock) {
            maxSize = this.strongMemoryCache.getMaxSize();
        }
        return maxSize;
    }

    /* JADX INFO: renamed from: e */
    public boolean m44020e(@NotNull InterfaceC11185d.Key key) {
        boolean z10;
        synchronized (this.lock) {
            z10 = this.strongMemoryCache.mo43990e(key) || this.weakMemoryCache.mo43995e(key);
        }
        return z10;
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: f */
    public void mo44001f(long size) {
        synchronized (this.lock) {
            this.strongMemoryCache.mo43991f(size);
            Unit unit = Unit.f28062a;
        }
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: g */
    public void mo44002g(@NotNull InterfaceC11185d.Key key, @NotNull InterfaceC11185d.Value value) {
        synchronized (this.lock) {
            long jMo311i = value.getImage().mo311i();
            if (jMo311i < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jMo311i).toString());
            }
            this.strongMemoryCache.mo43992g(key, value.getImage(), value.m44010a(), jMo311i);
            Unit unit = Unit.f28062a;
        }
    }

    @Override // p453t6.InterfaceC11185d
    /* JADX INFO: renamed from: i */
    public long mo44003i() {
        long jMo43993i;
        synchronized (this.lock) {
            jMo43993i = this.strongMemoryCache.mo43993i();
        }
        return jMo43993i;
    }
}

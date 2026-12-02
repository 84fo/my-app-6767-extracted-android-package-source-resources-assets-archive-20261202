package p433s0;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p144g0.C5507f1;
import p144g0.C5555r1;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s0.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\nB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Ls0/k;", "Lg0/f1$j;", "screenFlash", "<init>", "(Lg0/f1$j;)V", BuildConfig.FLAVOR, "expirationTimeMillis", "Lg0/f1$k;", "screenFlashListener", BuildConfig.FLAVOR, "a", "(JLg0/f1$k;)V", "clear", "()V", "h", "()Lg0/f1$j;", "f", "e", "d", "Lg0/f1$j;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "lock", BuildConfig.FLAVOR, "c", "Z", "isClearScreenFlashPending", "Lg0/f1$k;", "pendingListener", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C10863k implements C5507f1.j {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C5507f1.j screenFlash;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isClearScreenFlashPending;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public C5507f1.k pendingListener;

    /* JADX INFO: renamed from: s0.k$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Ls0/k$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lg0/f1$j;", "screenFlash", "Ls0/k;", "a", "(Lg0/f1$j;)Ls0/k;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C10863k m42849a(@Nullable C5507f1.j screenFlash) {
            return new C10863k(screenFlash, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C10863k(C5507f1.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar);
    }

    /* JADX INFO: renamed from: c */
    public static final void m42843c(C10863k c10863k) {
        synchronized (c10863k.lock) {
            try {
                if (c10863k.pendingListener == null) {
                    C5555r1.m25300l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                c10863k.m42846e();
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C10863k m42844g(@Nullable C5507f1.j jVar) {
        return INSTANCE.m42849a(jVar);
    }

    @Override // p144g0.C5507f1.j
    /* JADX INFO: renamed from: a */
    public void mo25166a(long expirationTimeMillis, @NotNull C5507f1.k screenFlashListener) {
        Intrinsics.checkNotNullParameter(screenFlashListener, "screenFlashListener");
        synchronized (this.lock) {
            this.isClearScreenFlashPending = true;
            this.pendingListener = screenFlashListener;
            Unit unit = Unit.f28062a;
        }
        C5507f1.j jVar = this.screenFlash;
        if (jVar != null) {
            jVar.mo25166a(expirationTimeMillis, new C5507f1.k() { // from class: s0.j
                @Override // p144g0.C5507f1.k
                /* JADX INFO: renamed from: a */
                public final void mo25167a() {
                    C10863k.m42843c(this.f40257a);
                }
            });
        } else {
            C5555r1.m25291c("ScreenFlashWrapper", "apply: screenFlash is null!");
            m42846e();
        }
    }

    @Override // p144g0.C5507f1.j
    public void clear() {
        m42845d();
    }

    /* JADX INFO: renamed from: d */
    public final void m42845d() {
        synchronized (this.lock) {
            try {
                if (this.isClearScreenFlashPending) {
                    C5507f1.j jVar = this.screenFlash;
                    if (jVar != null) {
                        jVar.clear();
                    } else {
                        C5555r1.m25291c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    C5555r1.m25300l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.isClearScreenFlashPending = false;
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m42846e() {
        synchronized (this.lock) {
            try {
                C5507f1.k kVar = this.pendingListener;
                if (kVar != null) {
                    kVar.mo25167a();
                }
                this.pendingListener = null;
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m42847f() {
        m42846e();
        m42845d();
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final C5507f1.j getScreenFlash() {
        return this.screenFlash;
    }

    public C10863k(C5507f1.j jVar) {
        this.screenFlash = jVar;
        this.lock = new Object();
    }
}

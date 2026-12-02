package okhttp3.internal.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.CloseGuard;
import android.util.Log;
import bw.AbstractC1425c;
import bw.InterfaceC1427e;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import mv.EnumC8395e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p576xv.C12982a;
import p576xv.C12983b;
import p576xv.InterfaceC12984c;
import p606yv.C13424a;
import p606yv.C13425b;
import p606yv.C13429f;
import p606yv.C13430g;
import p606yv.C13431h;
import p606yv.C13432i;
import p606yv.InterfaceC13433j;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okhttp3.internal.platform.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J)\u0010+\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010-8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002050\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106¨\u00068"}, m29992d2 = {"Lokhttp3/internal/platform/a;", "Lokhttp3/internal/platform/c;", "Lxv/c;", "<init>", "()V", "Ljavax/net/ssl/SSLContext;", "o", "()Ljavax/net/ssl/SSLContext;", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "Lbw/e;", "f", "(Ljavax/net/ssl/X509TrustManager;)Lbw/e;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", BuildConfig.FLAVOR, "hostname", BuildConfig.FLAVOR, "Lmv/e0;", "protocols", BuildConfig.FLAVOR, "g", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", "j", "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "closer", BuildConfig.FLAVOR, "k", "(Ljava/lang/String;)Ljava/lang/Object;", "message", "stackTrace", "n", "(Ljava/lang/String;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "l", "(Ljava/lang/String;)Z", "Lbw/c;", "e", "(Ljavax/net/ssl/X509TrustManager;)Lbw/c;", BuildConfig.FLAVOR, "level", BuildConfig.FLAVOR, "t", "m", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "Landroid/content/Context;", "d", "Landroid/content/Context;", "b", "()Landroid/content/Context;", "a", "(Landroid/content/Context;)V", "applicationContext", "Lyv/j;", "Ljava/util/List;", "socketAdapters", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9731a extends C9733c implements InterfaceC12984c {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final boolean f36532g;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Context applicationContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC13433j> socketAdapters;

    /* JADX INFO: renamed from: okhttp3.internal.platform.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lokhttp3/internal/platform/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lokhttp3/internal/platform/c;", "a", "()Lokhttp3/internal/platform/c;", BuildConfig.FLAVOR, "isSupported", "Z", "b", "()Z", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final C9733c m39010a() {
            if (m39011b()) {
                return new C9731a();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m39011b() {
            return C9731a.f36532g;
        }

        public Companion() {
        }
    }

    static {
        f36532g = C9733c.INSTANCE.m39028f() && Build.VERSION.SDK_INT >= 29;
    }

    public C9731a() {
        List listM30219o = C7220p.m30219o(C13424a.INSTANCE.m51139a(), new C13432i(C13429f.INSTANCE.m51152d()), new C13432i(C13431h.INSTANCE.m51162b()), new C13432i(C13430g.INSTANCE.m51157a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM30219o) {
            if (((InterfaceC13433j) obj).mo51135a()) {
                arrayList.add(obj);
            }
        }
        this.socketAdapters = arrayList;
    }

    @Override // p576xv.InterfaceC12984c
    /* JADX INFO: renamed from: a */
    public void mo38999a(@Nullable Context context) {
        this.applicationContext = context;
    }

    @Override // p576xv.InterfaceC12984c
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public Context getApplicationContext() {
        return this.applicationContext;
    }

    @Override // okhttp3.internal.platform.C9733c
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC1425c mo39001e(@NotNull X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        C13425b c13425bM51141a = C13425b.INSTANCE.m51141a(trustManager);
        return c13425bM51141a != null ? c13425bM51141a : super.mo39001e(trustManager);
    }

    @Override // okhttp3.internal.platform.C9733c
    @NotNull
    /* JADX INFO: renamed from: f */
    public InterfaceC1427e mo39002f(@NotNull X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        StrictMode.noteSlowCall("buildTrustRootIndex");
        return super.mo39002f(trustManager);
    }

    @Override // okhttp3.internal.platform.C9733c
    /* JADX INFO: renamed from: g */
    public void mo39003g(@NotNull SSLSocket sslSocket, @Nullable String hostname, @NotNull List<? extends EnumC8395e0> protocols) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator<T> it = this.socketAdapters.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC13433j) next).mo51136b(sslSocket));
        InterfaceC13433j interfaceC13433j = (InterfaceC13433j) next;
        if (interfaceC13433j != null) {
            interfaceC13433j.mo51138d(sslSocket, hostname, protocols);
        }
    }

    @Override // okhttp3.internal.platform.C9733c
    @Nullable
    /* JADX INFO: renamed from: j */
    public String mo39004j(@NotNull SSLSocket sslSocket) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator<T> it = this.socketAdapters.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC13433j) next).mo51136b(sslSocket));
        InterfaceC13433j interfaceC13433j = (InterfaceC13433j) next;
        if (interfaceC13433j != null) {
            return interfaceC13433j.mo51137c(sslSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.C9733c
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo39005k(@NotNull String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        if (Build.VERSION.SDK_INT < 30) {
            return super.mo39005k(closer);
        }
        CloseGuard closeGuardM49574a = C12982a.m49574a();
        closeGuardM49574a.open(closer);
        return closeGuardM49574a;
    }

    @Override // okhttp3.internal.platform.C9733c
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: l */
    public boolean mo39006l(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // okhttp3.internal.platform.C9733c
    /* JADX INFO: renamed from: m */
    public void mo39007m(@NotNull String message, int level, @Nullable Throwable t8) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (level == 5) {
            Log.w(C9732b.INSTANCE.m39016b(), message, t8);
        } else {
            Log.i(C9732b.INSTANCE.m39016b(), message, t8);
        }
    }

    @Override // okhttp3.internal.platform.C9733c
    /* JADX INFO: renamed from: n */
    public void mo39008n(@NotNull String message, @Nullable Object stackTrace) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Build.VERSION.SDK_INT < 30) {
            super.mo39008n(message, stackTrace);
        } else {
            Intrinsics.m30302d(stackTrace, "null cannot be cast to non-null type android.util.CloseGuard");
            C12983b.m49575a(stackTrace).warnIfOpen();
        }
    }

    @Override // okhttp3.internal.platform.C9733c
    @NotNull
    /* JADX INFO: renamed from: o */
    public SSLContext mo39009o() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.mo39009o();
    }
}

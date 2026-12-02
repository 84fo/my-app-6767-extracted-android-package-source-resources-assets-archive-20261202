package mv;

import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9044b;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u001e\u000fB9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\"\u0010!R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0019\u0010*\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8G¢\u0006\u0006\u001a\u0004\b#\u0010)R\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010'8G¢\u0006\u0006\u001a\u0004\b,\u0010)¨\u0006."}, m29992d2 = {"Lmv/m;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "isTls", "supportsTlsExtensions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "cipherSuitesAsString", "tlsVersionsAsString", "<init>", "(ZZ[Ljava/lang/String;[Ljava/lang/String;)V", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "isFallback", BuildConfig.FLAVOR, "b", "(Ljavax/net/ssl/SSLSocket;Z)V", "socket", "e", "(Ljavax/net/ssl/SSLSocket;)Z", "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "g", "(Ljavax/net/ssl/SSLSocket;Z)Lmv/m;", "a", "Z", "f", "()Z", "h", "c", "[Ljava/lang/String;", "d", "()[Ljava/lang/String;", BuildConfig.FLAVOR, "Lmv/j;", "()Ljava/util/List;", "cipherSuites", "Lmv/k0;", "i", "tlsVersions", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8410m {

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final List<C8404j> f32129f;

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final List<C8404j> f32130g;

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final C8410m f32131h;

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C8410m f32132i;

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C8410m f32133j;

    /* JADX INFO: renamed from: k */
    @NotNull
    public static final C8410m f32134k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isTls;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean supportsTlsExtensions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String[] cipherSuitesAsString;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String[] tlsVersionsAsString;

    static {
        C8404j c8404j = C8404j.f32084o1;
        C8404j c8404j2 = C8404j.f32087p1;
        C8404j c8404j3 = C8404j.f32090q1;
        C8404j c8404j4 = C8404j.f32042a1;
        C8404j c8404j5 = C8404j.f32054e1;
        C8404j c8404j6 = C8404j.f32045b1;
        C8404j c8404j7 = C8404j.f32057f1;
        C8404j c8404j8 = C8404j.f32075l1;
        C8404j c8404j9 = C8404j.f32072k1;
        List<C8404j> listM30218n = C7220p.m30218n(c8404j, c8404j2, c8404j3, c8404j4, c8404j5, c8404j6, c8404j7, c8404j8, c8404j9);
        f32129f = listM30218n;
        List<C8404j> listM30218n2 = C7220p.m30218n(c8404j, c8404j2, c8404j3, c8404j4, c8404j5, c8404j6, c8404j7, c8404j8, c8404j9, C8404j.f32012L0, C8404j.f32014M0, C8404j.f32068j0, C8404j.f32071k0, C8404j.f32003H, C8404j.f32011L, C8404j.f32073l);
        f32130g = listM30218n2;
        a aVar = new a(true);
        C8404j[] c8404jArr = (C8404j[]) listM30218n.toArray(new C8404j[0]);
        a aVarM34521c = aVar.m34521c((C8404j[]) Arrays.copyOf(c8404jArr, c8404jArr.length));
        EnumC8407k0 enumC8407k0 = EnumC8407k0.TLS_1_3;
        EnumC8407k0 enumC8407k1 = EnumC8407k0.TLS_1_2;
        f32131h = aVarM34521c.m34524f(enumC8407k0, enumC8407k1).m34522d(true).m34519a();
        a aVar2 = new a(true);
        C8404j[] c8404jArr2 = (C8404j[]) listM30218n2.toArray(new C8404j[0]);
        f32132i = aVar2.m34521c((C8404j[]) Arrays.copyOf(c8404jArr2, c8404jArr2.length)).m34524f(enumC8407k0, enumC8407k1).m34522d(true).m34519a();
        a aVar3 = new a(true);
        C8404j[] c8404jArr3 = (C8404j[]) listM30218n2.toArray(new C8404j[0]);
        f32133j = aVar3.m34521c((C8404j[]) Arrays.copyOf(c8404jArr3, c8404jArr3.length)).m34524f(enumC8407k0, enumC8407k1, EnumC8407k0.TLS_1_1, EnumC8407k0.TLS_1_0).m34522d(true).m34519a();
        f32134k = new a(false).m34519a();
    }

    public C8410m(boolean z10, boolean z11, @Nullable String[] strArr, @Nullable String[] strArr2) {
        this.isTls = z10;
        this.supportsTlsExtensions = z11;
        this.cipherSuitesAsString = strArr;
        this.tlsVersionsAsString = strArr2;
    }

    /* JADX INFO: renamed from: b */
    public final void m34511b(@NotNull SSLSocket sslSocket, boolean isFallback) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        C8410m c8410mM34516g = m34516g(sslSocket, isFallback);
        if (c8410mM34516g.m34518i() != null) {
            sslSocket.setEnabledProtocols(c8410mM34516g.tlsVersionsAsString);
        }
        if (c8410mM34516g.m34512c() != null) {
            sslSocket.setEnabledCipherSuites(c8410mM34516g.cipherSuitesAsString);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<C8404j> m34512c() {
        String[] strArr = this.cipherSuitesAsString;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C8404j.INSTANCE.m34496b(str));
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String[] getCipherSuitesAsString() {
        return this.cipherSuitesAsString;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m34514e(@NotNull SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.isTls) {
            return false;
        }
        String[] strArr = this.tlsVersionsAsString;
        if (strArr != null && !C9056n.m37006n(strArr, socket.getEnabledProtocols(), C3457a.m18317b())) {
            return false;
        }
        String[] strArr2 = this.cipherSuitesAsString;
        return strArr2 == null || C9056n.m37006n(strArr2, socket.getEnabledCipherSuites(), C8404j.INSTANCE.m34497c());
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof C8410m)) {
            return false;
        }
        if (other == this) {
            return true;
        }
        boolean z10 = this.isTls;
        C8410m c8410m = (C8410m) other;
        if (z10 != c8410m.isTls) {
            return false;
        }
        return !z10 || (Arrays.equals(this.cipherSuitesAsString, c8410m.cipherSuitesAsString) && Arrays.equals(this.tlsVersionsAsString, c8410m.tlsVersionsAsString) && this.supportsTlsExtensions == c8410m.supportsTlsExtensions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsTls() {
        return this.isTls;
    }

    /* JADX INFO: renamed from: g */
    public final C8410m m34516g(SSLSocket sslSocket, boolean isFallback) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sslSocket.getEnabledCipherSuites();
        Intrinsics.checkNotNull(enabledCipherSuites);
        String[] strArrM36937c = C9044b.m36937c(this, enabledCipherSuites);
        if (this.tlsVersionsAsString != null) {
            String[] enabledProtocols2 = sslSocket.getEnabledProtocols();
            Intrinsics.checkNotNullExpressionValue(enabledProtocols2, "getEnabledProtocols(...)");
            enabledProtocols = C9056n.m37015w(enabledProtocols2, this.tlsVersionsAsString, C3457a.m18317b());
        } else {
            enabledProtocols = sslSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sslSocket.getSupportedCipherSuites();
        Intrinsics.checkNotNull(supportedCipherSuites);
        int iM37007o = C9056n.m37007o(supportedCipherSuites, "TLS_FALLBACK_SCSV", C8404j.INSTANCE.m34497c());
        if (isFallback && iM37007o != -1) {
            String str = supportedCipherSuites[iM37007o];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            strArrM36937c = C9056n.m36999g(strArrM36937c, str);
        }
        return new a(this).m34520b((String[]) Arrays.copyOf(strArrM36937c, strArrM36937c.length)).m34523e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).m34519a();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getSupportsTlsExtensions() {
        return this.supportsTlsExtensions;
    }

    public int hashCode() {
        if (!this.isTls) {
            return 17;
        }
        String[] strArr = this.cipherSuitesAsString;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.tlsVersionsAsString;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.supportsTlsExtensions ? 1 : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final List<EnumC8407k0> m34518i() {
        String[] strArr = this.tlsVersionsAsString;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(EnumC8407k0.INSTANCE.m34507a(str));
        }
        return arrayList;
    }

    @NotNull
    public String toString() {
        if (!this.isTls) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m34512c(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m34518i(), "[all enabled]") + ", supportsTlsExtensions=" + this.supportsTlsExtensions + ')';
    }

    /* JADX INFO: renamed from: mv.m$a */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\t\"\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\t\"\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\t\"\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0005R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u0016\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u0005¨\u0006("}, m29992d2 = {"Lmv/m$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tls", "<init>", "(Z)V", "Lmv/m;", "connectionSpec", "(Lmv/m;)V", BuildConfig.FLAVOR, "Lmv/j;", "cipherSuites", "c", "([Lmv/j;)Lmv/m$a;", BuildConfig.FLAVOR, "b", "([Ljava/lang/String;)Lmv/m$a;", "Lmv/k0;", "tlsVersions", "f", "([Lmv/k0;)Lmv/m$a;", "e", "supportsTlsExtensions", "d", "(Z)Lmv/m$a;", "a", "()Lmv/m;", "Z", "getTls$okhttp", "()Z", "setTls$okhttp", "[Ljava/lang/String;", "getCipherSuites$okhttp", "()[Ljava/lang/String;", "setCipherSuites$okhttp", "([Ljava/lang/String;)V", "getTlsVersions$okhttp", "setTlsVersions$okhttp", "getSupportsTlsExtensions$okhttp", "setSupportsTlsExtensions$okhttp", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean tls;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public String[] cipherSuites;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public String[] tlsVersions;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean supportsTlsExtensions;

        public a(boolean z10) {
            this.tls = z10;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C8410m m34519a() {
            return new C8410m(this.tls, this.supportsTlsExtensions, this.cipherSuites, this.tlsVersions);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m34520b(@NotNull String... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.tls) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            Object[] objArrCopyOf = Arrays.copyOf(cipherSuites, cipherSuites.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.cipherSuites = (String[]) objArrCopyOf;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m34521c(@NotNull C8404j... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.tls) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C8404j c8404j : cipherSuites) {
                arrayList.add(c8404j.getJavaName());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m34520b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m34522d(boolean supportsTlsExtensions) {
            if (!this.tls) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.supportsTlsExtensions = supportsTlsExtensions;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m34523e(@NotNull String... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.tls) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            Object[] objArrCopyOf = Arrays.copyOf(tlsVersions, tlsVersions.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.tlsVersions = (String[]) objArrCopyOf;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final a m34524f(@NotNull EnumC8407k0... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.tls) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (EnumC8407k0 enumC8407k0 : tlsVersions) {
                arrayList.add(enumC8407k0.getJavaName());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m34523e((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(@NotNull C8410m connectionSpec) {
            Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.tls = connectionSpec.getIsTls();
            this.cipherSuites = connectionSpec.getCipherSuitesAsString();
            this.tlsVersions = connectionSpec.tlsVersionsAsString;
            this.supportsTlsExtensions = connectionSpec.getSupportsTlsExtensions();
        }
    }
}

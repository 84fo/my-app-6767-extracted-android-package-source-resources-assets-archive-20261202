package mv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import lu.C7713c;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.AbstractC4738m;
import p115ew.AbstractC4740n;
import p115ew.C4717b0;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4737l0;
import p317nv.C9056n;
import p370pv.C10135d;
import p370pv.C10137f;
import p370pv.InterfaceC10134c;
import p401qv.C10557d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;
import sv.C11125f;
import sv.C11130k;

/* JADX INFO: renamed from: mv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u000449\u0014\u0019B)\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0018\u00010\u0010R\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010&J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0013H\u0000¢\u0006\u0004\b-\u0010&R\u001a\u00101\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100R\"\u00108\u001a\u0002028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010;\u001a\u0002028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u0016\u0010<\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u0010=\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00103R\u0016\u0010>\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00103¨\u0006?"}, m29992d2 = {"Lmv/c;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Lew/b0;", "directory", BuildConfig.FLAVOR, "maxSize", "Lew/k;", "fileSystem", "Lqv/d;", "taskRunner", "<init>", "(Lew/b0;JLew/k;Lqv/d;)V", "(Lew/k;Lew/b0;J)V", "Ljava/io/File;", "(Ljava/io/File;J)V", "Lpv/f$b;", "Lpv/f;", "editor", BuildConfig.FLAVOR, "a", "(Lpv/f$b;)V", "Lmv/f0;", "request", "Lmv/h0;", "b", "(Lmv/f0;)Lmv/h0;", Payload.RESPONSE, "Lpv/c;", "f", "(Lmv/h0;)Lpv/c;", "g", "(Lmv/f0;)V", "cached", "network", "o", "(Lmv/h0;Lmv/h0;)V", "e", "()V", "flush", "close", "Lpv/d;", "cacheStrategy", "n", "(Lpv/d;)V", "m", "Lpv/f;", "getCache$okhttp", "()Lpv/f;", "cache", BuildConfig.FLAVOR, "I", "d", "()I", "k", "(I)V", "writeSuccessCount", "c", "h", "writeAbortCount", "networkCount", "hitCount", "requestCount", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8390c implements Closeable, Flushable {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10137f cache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int writeSuccessCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int writeAbortCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int networkCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int hitCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int requestCount;

    /* JADX INFO: renamed from: mv.c$a */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lmv/c$a;", "Lmv/i0;", "Lpv/f$d;", "Lpv/f;", "snapshot", BuildConfig.FLAVOR, "contentType", "contentLength", "<init>", "(Lpv/f$d;Ljava/lang/String;Ljava/lang/String;)V", "Lmv/b0;", "f", "()Lmv/b0;", BuildConfig.FLAVOR, "e", "()J", "Lew/g;", "l3", "()Lew/g;", "d", "Lpv/f$d;", "k", "()Lpv/f$d;", "Ljava/lang/String;", "g", "Lew/g;", "bodySource", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC8403i0 {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C10137f.d snapshot;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public final String contentType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public final String contentLength;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4726g bodySource;

        /* JADX INFO: renamed from: mv.c$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"mv/c$a$a", "Lew/n;", BuildConfig.FLAVOR, "close", "()V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14168a extends AbstractC4740n {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ a f31765b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14168a(InterfaceC4737l0 interfaceC4737l0, a aVar) {
                super(interfaceC4737l0);
                this.f31765b = aVar;
            }

            @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f31765b.getSnapshot().close();
                super.close();
            }
        }

        public a(@NotNull C10137f.d snapshot, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = C4751v.m22556c(new C14168a(snapshot.m40427b(1), this));
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: e */
        public long getContentLength() {
            String str = this.contentLength;
            if (str != null) {
                return C9056n.m36987C(str, -1L);
            }
            return -1L;
        }

        @Override // mv.AbstractC8403i0
        @Nullable
        /* JADX INFO: renamed from: f */
        public C8389b0 getMediaType() {
            String str = this.contentType;
            if (str != null) {
                return C8389b0.INSTANCE.m34190b(str);
            }
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final C10137f.d getSnapshot() {
            return this.snapshot;
        }

        @Override // mv.AbstractC8403i0
        @NotNull
        /* JADX INFO: renamed from: l3, reason: from getter */
        public InterfaceC4726g getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String() {
            return this.bodySource;
        }
    }

    /* JADX INFO: renamed from: mv.c$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0014*\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u00020\u0010*\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b*\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006'"}, m29992d2 = {"Lmv/c$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/z;", "url", BuildConfig.FLAVOR, "b", "(Lmv/z;)Ljava/lang/String;", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "c", "(Lew/g;)I", "Lmv/h0;", "cachedResponse", "Lmv/y;", "cachedRequest", "Lmv/f0;", "newRequest", BuildConfig.FLAVOR, "g", "(Lmv/h0;Lmv/y;Lmv/f0;)Z", "a", "(Lmv/h0;)Z", "f", "(Lmv/h0;)Lmv/y;", BuildConfig.FLAVOR, "d", "(Lmv/y;)Ljava/util/Set;", "requestHeaders", "responseHeaders", "e", "(Lmv/y;Lmv/y;)Lmv/y;", "VERSION", "I", "ENTRY_METADATA", "ENTRY_BODY", "ENTRY_COUNT", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m34207a(@NotNull C8401h0 c8401h0) {
            Intrinsics.checkNotNullParameter(c8401h0, "<this>");
            return m34210d(c8401h0.getHeaders()).contains("*");
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m34208b(@NotNull C8423z url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return C4728h.INSTANCE.m22478d(url.getUrl()).m22443B().mo22467r();
        }

        /* JADX INFO: renamed from: c */
        public final int m34209c(@NotNull InterfaceC4726g source) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                long jMo22406l2 = source.mo22406l2();
                String strMo22388b1 = source.mo22388b1();
                if (jMo22406l2 >= 0 && jMo22406l2 <= 2147483647L && strMo22388b1.length() <= 0) {
                    return (int) jMo22406l2;
                }
                throw new IOException("expected an int but was \"" + jMo22406l2 + strMo22388b1 + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: d */
        public final Set<String> m34210d(C8422y c8422y) {
            int size = c8422y.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (C7318x.m30622E("Vary", c8422y.m34574c(i10), true)) {
                    String strM34577g = c8422y.m34577g(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(C7318x.m30624G(C7258g0.f28165a));
                    }
                    Iterator it = StringsKt.m30463N0(strM34577g, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(StringsKt.m30509n1((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? C7223q0.m30231d() : treeSet;
        }

        /* JADX INFO: renamed from: e */
        public final C8422y m34211e(C8422y requestHeaders, C8422y responseHeaders) {
            Set<String> setM34210d = m34210d(responseHeaders);
            if (setM34210d.isEmpty()) {
                return C8422y.f32191c;
            }
            C8422y.a aVar = new C8422y.a();
            int size = requestHeaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strM34574c = requestHeaders.m34574c(i10);
                if (setM34210d.contains(strM34574c)) {
                    aVar.m34579a(strM34574c, requestHeaders.m34577g(i10));
                }
            }
            return aVar.m34584f();
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C8422y m34212f(@NotNull C8401h0 c8401h0) {
            Intrinsics.checkNotNullParameter(c8401h0, "<this>");
            C8401h0 networkResponse = c8401h0.getNetworkResponse();
            Intrinsics.checkNotNull(networkResponse);
            return m34211e(networkResponse.getRequest().getHeaders(), c8401h0.getHeaders());
        }

        /* JADX INFO: renamed from: g */
        public final boolean m34213g(@NotNull C8401h0 cachedResponse, @NotNull C8422y cachedRequest, @NotNull C8397f0 newRequest) {
            Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
            Intrinsics.checkNotNullParameter(cachedRequest, "cachedRequest");
            Intrinsics.checkNotNullParameter(newRequest, "newRequest");
            Set<String> setM34210d = m34210d(cachedResponse.getHeaders());
            if ((setM34210d instanceof Collection) && setM34210d.isEmpty()) {
                return true;
            }
            for (String str : setM34210d) {
                if (!Intrinsics.m30301c(cachedRequest.m34578h(str), newRequest.m34375f(str))) {
                    return false;
                }
            }
            return true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: mv.c$d */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lmv/c$d;", "Lpv/c;", "Lpv/f$b;", "Lpv/f;", "editor", "<init>", "(Lmv/c;Lpv/f$b;)V", BuildConfig.FLAVOR, "a", "()V", "Lew/j0;", "b", "()Lew/j0;", "Lpv/f$b;", "Lew/j0;", "cacheOut", "c", "body", BuildConfig.FLAVOR, "d", "Z", "()Z", "e", "(Z)V", "done", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class d implements InterfaceC10134c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C10137f.b editor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4733j0 cacheOut;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4733j0 body;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean done;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C8390c f31783e;

        /* JADX INFO: renamed from: mv.c$d$a */
        @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"mv/c$d$a", "Lew/m;", BuildConfig.FLAVOR, "close", "()V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends AbstractC4738m {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8390c f31784b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ d f31785c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C8390c c8390c, d dVar, InterfaceC4733j0 interfaceC4733j0) {
                super(interfaceC4733j0);
                this.f31784b = c8390c;
                this.f31785c = dVar;
            }

            @Override // p115ew.AbstractC4738m, p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C8390c c8390c = this.f31784b;
                d dVar = this.f31785c;
                synchronized (c8390c) {
                    if (dVar.getDone()) {
                        return;
                    }
                    dVar.m34223e(true);
                    c8390c.m34199k(c8390c.getWriteSuccessCount() + 1);
                    super.close();
                    this.f31785c.editor.m40402c();
                }
            }
        }

        public d(@NotNull C8390c c8390c, C10137f.b editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f31783e = c8390c;
            this.editor = editor;
            InterfaceC4733j0 interfaceC4733j0M40406g = editor.m40406g(1);
            this.cacheOut = interfaceC4733j0M40406g;
            this.body = new a(c8390c, this, interfaceC4733j0M40406g);
        }

        @Override // p370pv.InterfaceC10134c
        /* JADX INFO: renamed from: a */
        public void mo34220a() {
            C8390c c8390c = this.f31783e;
            synchronized (c8390c) {
                if (this.done) {
                    return;
                }
                this.done = true;
                c8390c.m34198h(c8390c.getWriteAbortCount() + 1);
                C9056n.m36998f(this.cacheOut);
                try {
                    this.editor.m40401b();
                } catch (IOException unused) {
                }
            }
        }

        @Override // p370pv.InterfaceC10134c
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public InterfaceC4733j0 getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: e */
        public final void m34223e(boolean z10) {
            this.done = z10;
        }
    }

    public C8390c(@NotNull C4717b0 directory, long j10, @NotNull AbstractC4734k fileSystem, @NotNull C10557d taskRunner) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.cache = new C10137f(fileSystem, directory, 201105, 2, j10, taskRunner);
    }

    /* JADX INFO: renamed from: a */
    public final void m34191a(C10137f.b editor) {
        if (editor != null) {
            try {
                editor.m40401b();
            } catch (IOException unused) {
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C8401h0 m34192b(@NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            C10137f.d dVarM40394s = this.cache.m40394s(INSTANCE.m34208b(request.getUrl()));
            if (dVarM40394s == null) {
                return null;
            }
            try {
                c cVar = new c(dVarM40394s.m40427b(0));
                C8401h0 c8401h0M34216c = cVar.m34216c(dVarM40394s);
                if (cVar.m34214a(request, c8401h0M34216c)) {
                    return c8401h0M34216c;
                }
                C9056n.m36998f(c8401h0M34216c.getBody());
                return null;
            } catch (IOException unused) {
                C9056n.m36998f(dVarM40394s);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getWriteAbortCount() {
        return this.writeAbortCount;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.cache.close();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getWriteSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX INFO: renamed from: e */
    public final void m34195e() {
        this.cache.m40378A();
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final InterfaceC10134c m34196f(@NotNull C8401h0 response) {
        C10137f.b bVarM40377r;
        Intrinsics.checkNotNullParameter(response, "response");
        String method = response.getRequest().getMethod();
        if (C11125f.m43787a(response.getRequest().getMethod())) {
            try {
                m34197g(response.getRequest());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.m30301c(method, "GET")) {
            return null;
        }
        Companion companion = INSTANCE;
        if (companion.m34207a(response)) {
            return null;
        }
        c cVar = new c(response);
        try {
            bVarM40377r = C10137f.m40377r(this.cache, companion.m34208b(response.getRequest().getUrl()), 0L, 2, null);
            if (bVarM40377r == null) {
                return null;
            }
            try {
                cVar.m34218e(bVarM40377r);
                return new d(this, bVarM40377r);
            } catch (IOException unused2) {
                m34191a(bVarM40377r);
                return null;
            }
        } catch (IOException unused3) {
            bVarM40377r = null;
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        this.cache.flush();
    }

    /* JADX INFO: renamed from: g */
    public final void m34197g(@NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.cache.m40385T(INSTANCE.m34208b(request.getUrl()));
    }

    /* JADX INFO: renamed from: h */
    public final void m34198h(int i10) {
        this.writeAbortCount = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m34199k(int i10) {
        this.writeSuccessCount = i10;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m34200m() {
        this.hitCount++;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m34201n(@NotNull C10135d cacheStrategy) {
        try {
            Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m34202o(@NotNull C8401h0 cached, @NotNull C8401h0 network) {
        C10137f.b bVarM40426a;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        c cVar = new c(network);
        AbstractC8403i0 body = cached.getBody();
        Intrinsics.m30302d(body, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarM40426a = ((a) body).getSnapshot().m40426a();
            if (bVarM40426a == null) {
                return;
            }
            try {
                cVar.m34218e(bVarM40426a);
                bVarM40426a.m40402c();
            } catch (IOException unused) {
                m34191a(bVarM40426a);
            }
        } catch (IOException unused2) {
            bVarM40426a = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8390c(@NotNull AbstractC4734k fileSystem, @NotNull C4717b0 directory, long j10) {
        this(directory, j10, fileSystem, C10557d.f39460m);
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8390c(@NotNull File directory, long j10) {
        this(AbstractC4734k.f19058b, C4717b0.Companion.m22319d(C4717b0.INSTANCE, directory, false, 1, null), j10);
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    /* JADX INFO: renamed from: mv.c$c */
    @Metadata(m29991d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u0000 @2\u00020\u0001:\u0001\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0019\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tR\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\n\u0010\u0015\u001a\u00060\u0014R\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00100R\u0014\u00103\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u0014\u00105\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010'R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006A"}, m29992d2 = {"Lmv/c$c;", BuildConfig.FLAVOR, "Lew/l0;", "rawSource", "<init>", "(Lew/l0;)V", "Lmv/h0;", Payload.RESPONSE, "(Lmv/h0;)V", "Lpv/f$b;", "Lpv/f;", "editor", BuildConfig.FLAVOR, "e", "(Lpv/f$b;)V", "Lmv/f0;", "request", BuildConfig.FLAVOR, "a", "(Lmv/f0;Lmv/h0;)Z", "Lpv/f$d;", "snapshot", "c", "(Lpv/f$d;)Lmv/h0;", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "Ljava/security/cert/Certificate;", "b", "(Lew/g;)Ljava/util/List;", "Lew/f;", "sink", "certificates", "d", "(Lew/f;Ljava/util/List;)V", "Lmv/z;", "Lmv/z;", "url", "Lmv/y;", "Lmv/y;", "varyHeaders", BuildConfig.FLAVOR, "Ljava/lang/String;", "requestMethod", "Lmv/e0;", "Lmv/e0;", "protocol", BuildConfig.FLAVOR, "I", "code", "f", "message", "g", "responseHeaders", "Lmv/x;", "h", "Lmv/x;", "handshake", BuildConfig.FLAVOR, "i", "J", "sentRequestMillis", "j", "receivedResponseMillis", "k", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: l */
        @NotNull
        public static final String f31767l;

        /* JADX INFO: renamed from: m */
        @NotNull
        public static final String f31768m;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C8423z url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C8422y varyHeaders;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String requestMethod;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final EnumC8395e0 protocol;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int code;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final String message;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C8422y responseHeaders;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public final C8421x handshake;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final long sentRequestMillis;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final long receivedResponseMillis;

        static {
            StringBuilder sb2 = new StringBuilder();
            C9733c.Companion companion = C9733c.INSTANCE;
            sb2.append(companion.m39027e().m39020i());
            sb2.append("-Sent-Millis");
            f31767l = sb2.toString();
            f31768m = companion.m39027e().m39020i() + "-Received-Millis";
        }

        public c(@NotNull InterfaceC4737l0 rawSource) {
            Intrinsics.checkNotNullParameter(rawSource, "rawSource");
            try {
                InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(rawSource);
                String strMo22388b1 = interfaceC4726gM22556c.mo22388b1();
                C8423z c8423zM34646d = C8423z.INSTANCE.m34646d(strMo22388b1);
                if (c8423zM34646d == null) {
                    IOException iOException = new IOException("Cache corruption for " + strMo22388b1);
                    C9733c.INSTANCE.m39027e().mo39007m("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = c8423zM34646d;
                this.requestMethod = interfaceC4726gM22556c.mo22388b1();
                C8422y.a aVar = new C8422y.a();
                int iM34209c = C8390c.INSTANCE.m34209c(interfaceC4726gM22556c);
                for (int i10 = 0; i10 < iM34209c; i10++) {
                    aVar.m34581c(interfaceC4726gM22556c.mo22388b1());
                }
                this.varyHeaders = aVar.m34584f();
                C11130k c11130kM43811a = C11130k.INSTANCE.m43811a(interfaceC4726gM22556c.mo22388b1());
                this.protocol = c11130kM43811a.protocol;
                this.code = c11130kM43811a.code;
                this.message = c11130kM43811a.message;
                C8422y.a aVar2 = new C8422y.a();
                int iM34209c2 = C8390c.INSTANCE.m34209c(interfaceC4726gM22556c);
                for (int i11 = 0; i11 < iM34209c2; i11++) {
                    aVar2.m34581c(interfaceC4726gM22556c.mo22388b1());
                }
                String str = f31767l;
                String strM34585g = aVar2.m34585g(str);
                String str2 = f31768m;
                String strM34585g2 = aVar2.m34585g(str2);
                aVar2.m34587i(str);
                aVar2.m34587i(str2);
                this.sentRequestMillis = strM34585g != null ? Long.parseLong(strM34585g) : 0L;
                this.receivedResponseMillis = strM34585g2 != null ? Long.parseLong(strM34585g2) : 0L;
                this.responseHeaders = aVar2.m34584f();
                if (this.url.m34598i()) {
                    String strMo22388b2 = interfaceC4726gM22556c.mo22388b1();
                    if (strMo22388b2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo22388b2 + '\"');
                    }
                    this.handshake = C8421x.INSTANCE.m34570d(!interfaceC4726gM22556c.mo22391c2() ? EnumC8407k0.INSTANCE.m34507a(interfaceC4726gM22556c.mo22388b1()) : EnumC8407k0.SSL_3_0, C8404j.INSTANCE.m34496b(interfaceC4726gM22556c.mo22388b1()), m34215b(interfaceC4726gM22556c), m34215b(interfaceC4726gM22556c));
                } else {
                    this.handshake = null;
                }
                Unit unit = Unit.f28062a;
                C7713c.m31849a(rawSource, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(rawSource, th2);
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m34214a(@NotNull C8397f0 request, @NotNull C8401h0 response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            return Intrinsics.m30301c(this.url, request.getUrl()) && Intrinsics.m30301c(this.requestMethod, request.getMethod()) && C8390c.INSTANCE.m34213g(response, this.varyHeaders, request);
        }

        /* JADX INFO: renamed from: b */
        public final List<Certificate> m34215b(InterfaceC4726g source) throws IOException {
            int iM34209c = C8390c.INSTANCE.m34209c(source);
            if (iM34209c == -1) {
                return C7220p.m30215k();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM34209c);
                for (int i10 = 0; i10 < iM34209c; i10++) {
                    String strMo22388b1 = source.mo22388b1();
                    C4722e c4722e = new C4722e();
                    C4728h c4728hM22475a = C4728h.INSTANCE.m22475a(strMo22388b1);
                    if (c4728hM22475a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c4722e.mo22425z1(c4728hM22475a);
                    arrayList.add(certificateFactory.generateCertificate(c4722e.mo22421x3()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C8401h0 m34216c(@NotNull C10137f.d snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String strM34572a = this.responseHeaders.m34572a("Content-Type");
            String strM34572a2 = this.responseHeaders.m34572a("Content-Length");
            return new C8401h0.a().m34472q(new C8397f0(this.url, this.varyHeaders, this.requestMethod, null, 8, null)).m34470o(this.protocol).m34461f(this.code).m34467l(this.message).m34465j(this.responseHeaders).m34457b(new a(snapshot, strM34572a, strM34572a2)).m34463h(this.handshake).m34473r(this.sentRequestMillis).m34471p(this.receivedResponseMillis).m34458c();
        }

        /* JADX INFO: renamed from: d */
        public final void m34217d(InterfaceC4724f sink, List<? extends Certificate> certificates) throws IOException {
            try {
                sink.mo22360A1(certificates.size()).writeByte(10);
                Iterator<? extends Certificate> it = certificates.iterator();
                while (it.hasNext()) {
                    byte[] encoded = it.next().getEncoded();
                    C4728h.Companion companion = C4728h.INSTANCE;
                    Intrinsics.checkNotNull(encoded);
                    sink.mo22363D0(C4728h.Companion.m22474g(companion, encoded, 0, 0, 3, null).mo22458a()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m34218e(@NotNull C10137f.b editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            InterfaceC4724f interfaceC4724fM22555b = C4751v.m22555b(editor.m40406g(0));
            try {
                interfaceC4724fM22555b.mo22363D0(this.url.getUrl()).writeByte(10);
                interfaceC4724fM22555b.mo22363D0(this.requestMethod).writeByte(10);
                interfaceC4724fM22555b.mo22360A1(this.varyHeaders.size()).writeByte(10);
                int size = this.varyHeaders.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC4724fM22555b.mo22363D0(this.varyHeaders.m34574c(i10)).mo22363D0(": ").mo22363D0(this.varyHeaders.m34577g(i10)).writeByte(10);
                }
                interfaceC4724fM22555b.mo22363D0(new C11130k(this.protocol, this.code, this.message).toString()).writeByte(10);
                interfaceC4724fM22555b.mo22360A1(this.responseHeaders.size() + 2).writeByte(10);
                int size2 = this.responseHeaders.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC4724fM22555b.mo22363D0(this.responseHeaders.m34574c(i11)).mo22363D0(": ").mo22363D0(this.responseHeaders.m34577g(i11)).writeByte(10);
                }
                interfaceC4724fM22555b.mo22363D0(f31767l).mo22363D0(": ").mo22360A1(this.sentRequestMillis).writeByte(10);
                interfaceC4724fM22555b.mo22363D0(f31768m).mo22363D0(": ").mo22360A1(this.receivedResponseMillis).writeByte(10);
                if (this.url.m34598i()) {
                    interfaceC4724fM22555b.writeByte(10);
                    C8421x c8421x = this.handshake;
                    Intrinsics.checkNotNull(c8421x);
                    interfaceC4724fM22555b.mo22363D0(c8421x.getCipherSuite().getJavaName()).writeByte(10);
                    m34217d(interfaceC4724fM22555b, this.handshake.m34563e());
                    m34217d(interfaceC4724fM22555b, this.handshake.m34562d());
                    interfaceC4724fM22555b.mo22363D0(this.handshake.getTlsVersion().getJavaName()).writeByte(10);
                }
                Unit unit = Unit.f28062a;
                C7713c.m31849a(interfaceC4724fM22555b, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(interfaceC4724fM22555b, th2);
                    throw th3;
                }
            }
        }

        public c(@NotNull C8401h0 response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.url = response.getRequest().getUrl();
            this.varyHeaders = C8390c.INSTANCE.m34212f(response);
            this.requestMethod = response.getRequest().getMethod();
            this.protocol = response.getProtocol();
            this.code = response.getCode();
            this.message = response.getMessage();
            this.responseHeaders = response.getHeaders();
            this.handshake = response.getHandshake();
            this.sentRequestMillis = response.getSentRequestAtMillis();
            this.receivedResponseMillis = response.getReceivedResponseAtMillis();
        }
    }
}

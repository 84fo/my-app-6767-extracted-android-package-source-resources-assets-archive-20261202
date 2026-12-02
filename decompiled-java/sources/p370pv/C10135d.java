package p370pv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import mv.C8392d;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import sv.C11122c;

/* JADX INFO: renamed from: pv.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\n\bB\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lpv/d;", BuildConfig.FLAVOR, "Lmv/f0;", "networkRequest", "Lmv/h0;", "cacheResponse", "<init>", "(Lmv/f0;Lmv/h0;)V", "a", "Lmv/f0;", "b", "()Lmv/f0;", "Lmv/h0;", "()Lmv/h0;", "c", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10135d {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C8397f0 networkRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final C8401h0 cacheResponse;

    /* JADX INFO: renamed from: pv.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lpv/d$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/h0;", Payload.RESPONSE, "Lmv/f0;", "request", BuildConfig.FLAVOR, "a", "(Lmv/h0;Lmv/f0;)Z", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        /* JADX INFO: renamed from: a */
        public final boolean m40360a(@NotNull C8401h0 response, @NotNull C8397f0 request) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(request, "request");
            int code = response.getCode();
            if (code != 200 && code != 410 && code != 414 && code != 501 && code != 203 && code != 204) {
                if (code == 307) {
                    if (C8401h0.m34436n(response, "Expires", null, 2, null) == null && response.m34440c().getMaxAgeSeconds() == -1 && !response.m34440c().getIsPublic() && !response.m34440c().getIsPrivate()) {
                        return false;
                    }
                } else if (code != 308 && code != 404 && code != 405) {
                    switch (code) {
                        case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
                        case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
                            break;
                        case 302:
                            if (C8401h0.m34436n(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.m34440c().getNoStore() || request.m34371b().getNoStore()) ? false : true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: pv.d$b */
    @Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Lpv/d$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "nowMillis", "Lmv/f0;", "request", "Lmv/h0;", "cacheResponse", "<init>", "(JLmv/f0;Lmv/h0;)V", "Lpv/d;", "b", "()Lpv/d;", BuildConfig.FLAVOR, "f", "()Z", "c", "d", "()J", "a", "e", "(Lmv/f0;)Z", "J", "Lmv/f0;", "getRequest$okhttp", "()Lmv/f0;", "Lmv/h0;", "Ljava/util/Date;", "Ljava/util/Date;", "servedDate", BuildConfig.FLAVOR, "Ljava/lang/String;", "servedDateString", "lastModified", "g", "lastModifiedString", "h", "expires", "i", "sentRequestMillis", "j", "receivedResponseMillis", "k", "etag", BuildConfig.FLAVOR, "l", "I", "ageSeconds", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long nowMillis;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C8397f0 request;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final C8401h0 cacheResponse;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public Date servedDate;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public String servedDateString;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public Date lastModified;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public String lastModifiedString;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public Date expires;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public long sentRequestMillis;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public long receivedResponseMillis;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        public String etag;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public int ageSeconds;

        public b(long j10, @NotNull C8397f0 request, @Nullable C8401h0 c8401h0) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.nowMillis = j10;
            this.request = request;
            this.cacheResponse = c8401h0;
            this.ageSeconds = -1;
            if (c8401h0 != null) {
                this.sentRequestMillis = c8401h0.getSentRequestAtMillis();
                this.receivedResponseMillis = c8401h0.getReceivedResponseAtMillis();
                C8422y headers = c8401h0.getHeaders();
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strM34574c = headers.m34574c(i10);
                    String strM34577g = headers.m34577g(i10);
                    if (C7318x.m30622E(strM34574c, "Date", true)) {
                        this.servedDate = C11122c.m43766a(strM34577g);
                        this.servedDateString = strM34577g;
                    } else if (C7318x.m30622E(strM34574c, "Expires", true)) {
                        this.expires = C11122c.m43766a(strM34577g);
                    } else if (C7318x.m30622E(strM34574c, "Last-Modified", true)) {
                        this.lastModified = C11122c.m43766a(strM34577g);
                        this.lastModifiedString = strM34577g;
                    } else if (C7318x.m30622E(strM34574c, "ETag", true)) {
                        this.etag = strM34577g;
                    } else if (C7318x.m30622E(strM34574c, "Age", true)) {
                        this.ageSeconds = C9056n.m36988D(strM34577g, -1);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final long m40361a() {
            Date date = this.servedDate;
            long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
            int i10 = this.ageSeconds;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            return jMax + Math.max(0L, this.receivedResponseMillis - this.sentRequestMillis) + Math.max(0L, this.nowMillis - this.receivedResponseMillis);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C10135d m40362b() {
            C10135d c10135dM40363c = m40363c();
            return (c10135dM40363c.getNetworkRequest() == null || !this.request.m34371b().getOnlyIfCached()) ? c10135dM40363c : new C10135d(null, null);
        }

        /* JADX INFO: renamed from: c */
        public final C10135d m40363c() {
            String str;
            if (this.cacheResponse == null) {
                return new C10135d(this.request, null);
            }
            if ((!this.request.m34377h() || this.cacheResponse.getHandshake() != null) && C10135d.INSTANCE.m40360a(this.cacheResponse, this.request)) {
                C8392d c8392dM34371b = this.request.m34371b();
                if (c8392dM34371b.getNoCache() || m40365e(this.request)) {
                    return new C10135d(this.request, null);
                }
                C8392d c8392dM34440c = this.cacheResponse.m34440c();
                long jM40361a = m40361a();
                long jM40364d = m40364d();
                if (c8392dM34371b.getMaxAgeSeconds() != -1) {
                    jM40364d = Math.min(jM40364d, TimeUnit.SECONDS.toMillis(c8392dM34371b.getMaxAgeSeconds()));
                }
                long millis = 0;
                long millis2 = c8392dM34371b.getMinFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(c8392dM34371b.getMinFreshSeconds()) : 0L;
                if (!c8392dM34440c.getMustRevalidate() && c8392dM34371b.getMaxStaleSeconds() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(c8392dM34371b.getMaxStaleSeconds());
                }
                if (!c8392dM34440c.getNoCache()) {
                    long j10 = millis2 + jM40361a;
                    if (j10 < millis + jM40364d) {
                        C8401h0.a aVarM34451s = this.cacheResponse.m34451s();
                        if (j10 >= jM40364d) {
                            aVarM34451s.m34456a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jM40361a > 86400000 && m40366f()) {
                            aVarM34451s.m34456a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new C10135d(null, aVarM34451s.m34458c());
                    }
                }
                String str2 = this.etag;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.lastModified != null) {
                        str2 = this.lastModifiedString;
                    } else {
                        if (this.servedDate == null) {
                            return new C10135d(this.request, null);
                        }
                        str2 = this.servedDateString;
                    }
                    str = "If-Modified-Since";
                }
                C8422y.a aVarM34576e = this.request.getHeaders().m34576e();
                Intrinsics.checkNotNull(str2);
                aVarM34576e.m34582d(str, str2);
                return new C10135d(this.request.m34379j().m34396n(aVarM34576e.m34584f()).m34384b(), this.cacheResponse);
            }
            return new C10135d(this.request, null);
        }

        /* JADX INFO: renamed from: d */
        public final long m40364d() {
            C8401h0 c8401h0 = this.cacheResponse;
            Intrinsics.checkNotNull(c8401h0);
            C8392d c8392dM34440c = c8401h0.m34440c();
            if (c8392dM34440c.getMaxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(c8392dM34440c.getMaxAgeSeconds());
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.lastModified != null && this.cacheResponse.getRequest().getUrl().m34603n() == null) {
                Date date3 = this.servedDate;
                long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
                Date date4 = this.lastModified;
                Intrinsics.checkNotNull(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m40365e(C8397f0 request) {
            return (request.m34374e("If-Modified-Since") == null && request.m34374e("If-None-Match") == null) ? false : true;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m40366f() {
            C8401h0 c8401h0 = this.cacheResponse;
            Intrinsics.checkNotNull(c8401h0);
            return c8401h0.m34440c().getMaxAgeSeconds() == -1 && this.expires == null;
        }
    }

    public C10135d(@Nullable C8397f0 c8397f0, @Nullable C8401h0 c8401h0) {
        this.networkRequest = c8397f0;
        this.cacheResponse = c8401h0;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C8401h0 getCacheResponse() {
        return this.cacheResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C8397f0 getNetworkRequest() {
        return this.networkRequest;
    }
}

package mv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4724f;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.c0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0003\u001b\u0016\u0014B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u0011\u0010+\u001a\u00020(8G¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m29992d2 = {"Lmv/c0;", "Lmv/g0;", "Lew/h;", "boundaryByteString", "Lmv/b0;", Payload.TYPE, BuildConfig.FLAVOR, "Lmv/c0$c;", "parts", "<init>", "(Lew/h;Lmv/b0;Ljava/util/List;)V", "Lew/f;", "sink", BuildConfig.FLAVOR, "countBytes", BuildConfig.FLAVOR, "l", "(Lew/f;Z)J", "g", "()Z", "b", "()Lmv/b0;", "a", "()J", BuildConfig.FLAVOR, "h", "(Lew/f;)V", "c", "Lew/h;", "d", "Lmv/b0;", "k", "e", "Ljava/util/List;", "j", "()Ljava/util/List;", "f", "contentType", "J", "contentLength", BuildConfig.FLAVOR, "i", "()Ljava/lang/String;", "boundary", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8391c0 extends AbstractC8399g0 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C8389b0 f31787i;

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C8389b0 f31788j;

    /* JADX INFO: renamed from: k */
    @NotNull
    public static final C8389b0 f31789k;

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final C8389b0 f31790l;

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final C8389b0 f31791m;

    /* JADX INFO: renamed from: n */
    @NotNull
    public static final byte[] f31792n;

    /* JADX INFO: renamed from: o */
    @NotNull
    public static final byte[] f31793o;

    /* JADX INFO: renamed from: p */
    @NotNull
    public static final byte[] f31794p;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4728h boundaryByteString;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C8389b0 type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<c> parts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C8389b0 contentType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long contentLength;

    /* JADX INFO: renamed from: mv.c0$a */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001f¨\u0006!"}, m29992d2 = {"Lmv/c0$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "boundary", "<init>", "(Ljava/lang/String;)V", "Lmv/b0;", Payload.TYPE, "e", "(Lmv/b0;)Lmv/c0$a;", "Lmv/y;", "headers", "Lmv/g0;", "body", "b", "(Lmv/y;Lmv/g0;)Lmv/c0$a;", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lmv/c0$a;", "Lmv/c0$c;", "part", "c", "(Lmv/c0$c;)Lmv/c0$a;", "Lmv/c0;", "d", "()Lmv/c0;", "Lew/h;", "Lew/h;", "Lmv/b0;", BuildConfig.FLAVOR, "Ljava/util/List;", "parts", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C4728h boundary;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public C8389b0 type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<c> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m34232a(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            m34234c(c.INSTANCE.m34241b(name, value));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m34233b(@Nullable C8422y headers, @NotNull AbstractC8399g0 body) {
            Intrinsics.checkNotNullParameter(body, "body");
            m34234c(c.INSTANCE.m34240a(headers, body));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m34234c(@NotNull c part) {
            Intrinsics.checkNotNullParameter(part, "part");
            this.parts.add(part);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C8391c0 m34235d() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C8391c0(this.boundary, this.type, C9059q.m37040v(this.parts));
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m34236e(@NotNull C8389b0 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.m30301c(type.getType(), "multipart")) {
                this.type = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(@NotNull String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.boundary = C4728h.INSTANCE.m22478d(boundary);
            this.type = C8391c0.f31787i;
            this.parts = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            this(str);
        }
    }

    /* JADX INFO: renamed from: mv.c0$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m29992d2 = {"Lmv/c0$b;", BuildConfig.FLAVOR, "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "a", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "Lmv/b0;", "MIXED", "Lmv/b0;", "ALTERNATIVE", "DIGEST", "PARALLEL", "FORM", BuildConfig.FLAVOR, "COLONSPACE", "[B", "CRLF", "DASHDASH", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m34237a(@NotNull StringBuilder sb2, @NotNull String key) {
            Intrinsics.checkNotNullParameter(sb2, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            sb2.append('\"');
            int length = key.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = key.charAt(i10);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt != '\"') {
                    sb2.append(cCharAt);
                } else {
                    sb2.append("%22");
                }
            }
            sb2.append('\"');
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: mv.c0$c */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lmv/c0$c;", BuildConfig.FLAVOR, "Lmv/y;", "headers", "Lmv/g0;", "body", "<init>", "(Lmv/y;Lmv/g0;)V", "a", "Lmv/y;", "b", "()Lmv/y;", "Lmv/g0;", "()Lmv/g0;", "c", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final C8422y headers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC8399g0 body;

        /* JADX INFO: renamed from: mv.c0$c$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lmv/c0$c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/y;", "headers", "Lmv/g0;", "body", "Lmv/c0$c;", "a", "(Lmv/y;Lmv/g0;)Lmv/c0$c;", BuildConfig.FLAVOR, "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lmv/c0$c;", "filename", "c", "(Ljava/lang/String;Ljava/lang/String;Lmv/g0;)Lmv/c0$c;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final c m34240a(@Nullable C8422y headers, @NotNull AbstractC8399g0 body) {
                Intrinsics.checkNotNullParameter(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((headers != null ? headers.m34572a("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.m34572a("Content-Length") : null) == null) {
                    return new c(headers, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @NotNull
            /* JADX INFO: renamed from: b */
            public final c m34241b(@NotNull String name, @NotNull String value) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                return m34242c(name, null, AbstractC8399g0.Companion.m34410j(AbstractC8399g0.INSTANCE, value, null, 1, null));
            }

            @NotNull
            /* JADX INFO: renamed from: c */
            public final c m34242c(@NotNull String name, @Nullable String filename, @NotNull AbstractC8399g0 body) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                Companion companion = C8391c0.INSTANCE;
                companion.m34237a(sb2, name);
                if (filename != null) {
                    sb2.append("; filename=");
                    companion.m34237a(sb2, filename);
                }
                return m34240a(new C8422y.a().m34583e("Content-Disposition", sb2.toString()).m34584f(), body);
            }

            public Companion() {
            }
        }

        public /* synthetic */ c(C8422y c8422y, AbstractC8399g0 abstractC8399g0, DefaultConstructorMarker defaultConstructorMarker) {
            this(c8422y, abstractC8399g0);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC8399g0 getBody() {
            return this.body;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C8422y getHeaders() {
            return this.headers;
        }

        public c(C8422y c8422y, AbstractC8399g0 abstractC8399g0) {
            this.headers = c8422y;
            this.body = abstractC8399g0;
        }
    }

    static {
        C8389b0.Companion companion = C8389b0.INSTANCE;
        f31787i = companion.m34189a("multipart/mixed");
        f31788j = companion.m34189a("multipart/alternative");
        f31789k = companion.m34189a("multipart/digest");
        f31790l = companion.m34189a("multipart/parallel");
        f31791m = companion.m34189a("multipart/form-data");
        f31792n = new byte[]{58, 32};
        f31793o = new byte[]{13, 10};
        f31794p = new byte[]{45, 45};
    }

    public C8391c0(@NotNull C4728h boundaryByteString, @NotNull C8389b0 type, @NotNull List<c> parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = C8389b0.INSTANCE.m34189a(type + "; boundary=" + m34229i());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    private final long m34224l(InterfaceC4724f sink, boolean countBytes) throws EOFException {
        C4722e c4722e;
        if (countBytes) {
            sink = new C4722e();
            c4722e = sink;
        } else {
            c4722e = 0;
        }
        int size = this.parts.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.parts.get(i10);
            C8422y headers = cVar.getHeaders();
            AbstractC8399g0 body = cVar.getBody();
            Intrinsics.checkNotNull(sink);
            sink.write(f31794p);
            sink.mo22425z1(this.boundaryByteString);
            sink.write(f31793o);
            if (headers != null) {
                int size2 = headers.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    sink.mo22363D0(headers.m34574c(i11)).write(f31792n).mo22363D0(headers.m34577g(i11)).write(f31793o);
                }
            }
            C8389b0 contentType = body.getContentType();
            if (contentType != null) {
                sink.mo22363D0("Content-Type: ").mo22363D0(contentType.getMediaType()).write(f31793o);
            }
            long jMo34225a = body.mo34225a();
            if (jMo34225a == -1 && countBytes) {
                Intrinsics.checkNotNull(c4722e);
                c4722e.m22384a();
                return -1L;
            }
            byte[] bArr = f31793o;
            sink.write(bArr);
            if (countBytes) {
                j10 += jMo34225a;
            } else {
                body.mo34228h(sink);
            }
            sink.write(bArr);
        }
        Intrinsics.checkNotNull(sink);
        byte[] bArr2 = f31794p;
        sink.write(bArr2);
        sink.mo22425z1(this.boundaryByteString);
        sink.write(bArr2);
        sink.write(f31793o);
        if (!countBytes) {
            return j10;
        }
        Intrinsics.checkNotNull(c4722e);
        long size3 = j10 + c4722e.getSize();
        c4722e.m22384a();
        return size3;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: a */
    public long mo34225a() throws EOFException {
        long j10 = this.contentLength;
        if (j10 != -1) {
            return j10;
        }
        long jM34224l = m34224l(null, true);
        this.contentLength = jM34224l;
        return jM34224l;
    }

    @Override // mv.AbstractC8399g0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public C8389b0 getContentType() {
        return this.contentType;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: g */
    public boolean mo34227g() {
        List<c> list = this.parts;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).getBody().mo34227g()) {
                return true;
            }
        }
        return false;
    }

    @Override // mv.AbstractC8399g0
    /* JADX INFO: renamed from: h */
    public void mo34228h(@NotNull InterfaceC4724f sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        m34224l(sink, false);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final String m34229i() {
        return this.boundaryByteString.m22456P();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final List<c> m34230j() {
        return this.parts;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final C8389b0 getType() {
        return this.type;
    }
}

package mv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p317nv.C9044b;
import p317nv.C9056n;
import p317nv.C9059q;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.i0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00112\u00020\u0001:\u0002\u000b\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, m29992d2 = {"Lmv/i0;", "Ljava/io/Closeable;", "<init>", "()V", "Lmv/b0;", "f", "()Lmv/b0;", BuildConfig.FLAVOR, "e", "()J", "Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;", "Lew/g;", "l3", "()Lew/g;", BuildConfig.FLAVOR, "b", "()[B", "Ljava/io/Reader;", "c", "()Ljava/io/Reader;", BuildConfig.FLAVOR, "h", "()Ljava/lang/String;", BuildConfig.FLAVOR, "close", "Ljava/nio/charset/Charset;", "d", "()Ljava/nio/charset/Charset;", "Ljava/io/Reader;", "reader", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC8403i0 implements Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final AbstractC8403i0 f31980c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Reader reader;

    /* JADX INFO: renamed from: mv.i0$a */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lmv/i0$a;", "Ljava/io/Reader;", "Lew/g;", Payload.SOURCE, "Ljava/nio/charset/Charset;", "charset", "<init>", "(Lew/g;Ljava/nio/charset/Charset;)V", BuildConfig.FLAVOR, "cbuf", BuildConfig.FLAVOR, "off", "len", "read", "([CII)I", BuildConfig.FLAVOR, "close", "()V", "a", "Lew/g;", "b", "Ljava/nio/charset/Charset;", BuildConfig.FLAVOR, "c", "Z", "closed", "d", "Ljava/io/Reader;", "delegate", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends Reader {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4726g source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Charset charset;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean closed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public Reader delegate;

        public a(@NotNull InterfaceC4726g source, @NotNull Charset charset) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.source = source;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
            } else {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(@NotNull char[] cbuf, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(cbuf, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.mo22421x3(), C9059q.m37032n(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, off, len);
        }
    }

    /* JADX INFO: renamed from: mv.i0$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u0007*\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lmv/i0$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lmv/b0;", "contentType", "Lmv/i0;", "c", "(Ljava/lang/String;Lmv/b0;)Lmv/i0;", BuildConfig.FLAVOR, "e", "([BLmv/b0;)Lmv/i0;", "Lew/h;", "b", "(Lew/h;Lmv/b0;)Lmv/i0;", "Lew/g;", BuildConfig.FLAVOR, "contentLength", "a", "(Lew/g;Lmv/b0;J)Lmv/i0;", "content", "d", "(Lmv/b0;JLew/g;)Lmv/i0;", "EMPTY", "Lmv/i0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: mv.i0$b$a */
        @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"mv/i0$b$a", "Lmv/i0;", "Lmv/b0;", "f", "()Lmv/b0;", BuildConfig.FLAVOR, "e", "()J", "Lew/g;", "l3", "()Lew/g;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends AbstractC8403i0 {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C8389b0 f31986d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ long f31987e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC4726g f31988f;

            public a(C8389b0 c8389b0, long j10, InterfaceC4726g interfaceC4726g) {
                this.f31986d = c8389b0;
                this.f31987e = j10;
                this.f31988f = interfaceC4726g;
            }

            @Override // mv.AbstractC8403i0
            /* JADX INFO: renamed from: e, reason: from getter */
            public long getF31987e() {
                return this.f31987e;
            }

            @Override // mv.AbstractC8403i0
            /* JADX INFO: renamed from: f, reason: from getter */
            public C8389b0 getF31986d() {
                return this.f31986d;
            }

            @Override // mv.AbstractC8403i0
            /* JADX INFO: renamed from: l3, reason: from getter */
            public InterfaceC4726g getF31988f() {
                return this.f31988f;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ AbstractC8403i0 m34485f(Companion companion, C4728h c4728h, C8389b0 c8389b0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c8389b0 = null;
            }
            return companion.m34487b(c4728h, c8389b0);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC8403i0 m34486a(@NotNull InterfaceC4726g interfaceC4726g, @Nullable C8389b0 c8389b0, long j10) {
            Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
            return new a(c8389b0, j10, interfaceC4726g);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC8403i0 m34487b(@NotNull C4728h c4728h, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(c4728h, "<this>");
            return m34486a(new C4722e().mo22425z1(c4728h), c8389b0, c4728h.m22450I());
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final AbstractC8403i0 m34488c(@NotNull String str, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Pair<Charset, C8389b0> pairM36936b = C9044b.m36936b(c8389b0);
            Charset charsetM29998a = pairM36936b.m29998a();
            C8389b0 c8389b0M29999b = pairM36936b.m29999b();
            C4722e c4722eM22364E0 = new C4722e().m22364E0(str, charsetM29998a);
            return m34486a(c4722eM22364E0, c8389b0M29999b, c4722eM22364E0.getSize());
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final AbstractC8403i0 m34489d(@Nullable C8389b0 contentType, long contentLength, @NotNull InterfaceC4726g content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m34486a(content, contentType, contentLength);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final AbstractC8403i0 m34490e(@NotNull byte[] bArr, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            return m34486a(new C4722e().write(bArr), c8389b0, bArr.length);
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f31980c = Companion.m34485f(companion, C4728h.f19031e, null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final AbstractC8403i0 m34479g(@Nullable C8389b0 c8389b0, long j10, @NotNull InterfaceC4726g interfaceC4726g) {
        return INSTANCE.m34489d(c8389b0, j10, interfaceC4726g);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InputStream m34480a() {
        return getF31988f().mo22421x3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @NotNull
    /* JADX INFO: renamed from: b */
    public final byte[] m34481b() throws IllegalAccessException, IOException, InvocationTargetException {
        long f31987e = getF31987e();
        if (f31987e > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + f31987e);
        }
        InterfaceC4726g f31988f = getF31988f();
        byte[] th2 = null;
        try {
            byte[] bArrMo22386a2 = f31988f.mo22386a2();
            if (f31988f != null) {
                try {
                    f31988f.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = bArrMo22386a2;
        } catch (Throwable th4) {
            th = th4;
            if (f31988f != null) {
                try {
                    f31988f.close();
                } catch (Throwable th5) {
                    C13927a.m52660a(th, th5);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        int length = th2.length;
        if (f31987e == -1 || f31987e == length) {
            return th2;
        }
        throw new IOException("Content-Length (" + f31987e + ") and stream length (" + length + ") disagree");
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Reader m34482c() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(getF31988f(), m34483d());
        this.reader = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C9056n.m36998f(getF31988f());
    }

    /* JADX INFO: renamed from: d */
    public final Charset m34483d() {
        return C9044b.m36935a(getF31986d());
    }

    /* JADX INFO: renamed from: e */
    public abstract long getF31987e();

    @Nullable
    /* JADX INFO: renamed from: f */
    public abstract C8389b0 getF31986d();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m34484h() throws IllegalAccessException, InvocationTargetException {
        InterfaceC4726g f31988f = getF31988f();
        String th2 = null;
        try {
            String strMo22362C2 = f31988f.mo22362C2(C9059q.m37032n(f31988f, m34483d()));
            if (f31988f != null) {
                try {
                    f31988f.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = strMo22362C2;
        } catch (Throwable th4) {
            th = th4;
            if (f31988f != null) {
                try {
                    f31988f.close();
                } catch (Throwable th5) {
                    C13927a.m52660a(th, th5);
                }
            }
        }
        if (th == 0) {
            return th2;
        }
        throw th;
    }

    @NotNull
    /* JADX INFO: renamed from: l3 */
    public abstract InterfaceC4726g getF31988f();
}

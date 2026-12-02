package mv;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.nio.charset.Charset;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4728h;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4737l0;
import p317nv.C9044b;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.g0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lmv/g0;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/b0;", "b", "()Lmv/b0;", BuildConfig.FLAVOR, "a", "()J", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/f;)V", BuildConfig.FLAVOR, "f", "()Z", "g", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC8399g0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final AbstractC8399g0 f31927b;

    /* JADX INFO: renamed from: mv.g0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lmv/g0$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lmv/b0;", "contentType", "Lmv/g0;", "c", "(Ljava/lang/String;Lmv/b0;)Lmv/g0;", "Lew/h;", "a", "(Lew/h;Lmv/b0;)Lmv/g0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "offset", "byteCount", "h", "([BLmv/b0;II)Lmv/g0;", "Ljava/io/File;", "b", "(Ljava/io/File;Lmv/b0;)Lmv/g0;", "content", "e", "(Lmv/b0;Ljava/lang/String;)Lmv/g0;", "d", "(Lmv/b0;Lew/h;)Lmv/g0;", "g", "(Lmv/b0;[BII)Lmv/g0;", "EMPTY", "Lmv/g0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: mv.g0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"mv/g0$a$a", "Lmv/g0;", "Lmv/b0;", "b", "()Lmv/b0;", BuildConfig.FLAVOR, "a", "()J", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/f;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14169a extends AbstractC8399g0 {

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C8389b0 f31928c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ File f31929d;

            public C14169a(C8389b0 c8389b0, File file) {
                this.f31928c = c8389b0;
                this.f31929d = file;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: a */
            public long mo34225a() {
                return this.f31929d.length();
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: b, reason: from getter */
            public C8389b0 getContentType() {
                return this.f31928c;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: h */
            public void mo34228h(InterfaceC4724f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                InterfaceC4737l0 interfaceC4737l0M22562i = C4751v.m22562i(this.f31929d);
                try {
                    sink.mo22398h3(interfaceC4737l0M22562i);
                    C7713c.m31849a(interfaceC4737l0M22562i, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(interfaceC4737l0M22562i, th2);
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: mv.g0$a$b */
        @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"mv/g0$a$b", "Lmv/g0;", "Lmv/b0;", "b", "()Lmv/b0;", BuildConfig.FLAVOR, "a", "()J", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/f;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends AbstractC8399g0 {

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C8389b0 f31930c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C4728h f31931d;

            public b(C8389b0 c8389b0, C4728h c4728h) {
                this.f31930c = c8389b0;
                this.f31931d = c4728h;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: a */
            public long mo34225a() {
                return this.f31931d.m22450I();
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: b, reason: from getter */
            public C8389b0 getContentType() {
                return this.f31930c;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: h */
            public void mo34228h(InterfaceC4724f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.mo22425z1(this.f31931d);
            }
        }

        /* JADX INFO: renamed from: mv.g0$a$c */
        @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"mv/g0$a$c", "Lmv/g0;", "Lmv/b0;", "b", "()Lmv/b0;", BuildConfig.FLAVOR, "a", "()J", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/f;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c extends AbstractC8399g0 {

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C8389b0 f31932c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f31933d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ byte[] f31934e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ int f31935f;

            public c(C8389b0 c8389b0, int i10, byte[] bArr, int i11) {
                this.f31932c = c8389b0;
                this.f31933d = i10;
                this.f31934e = bArr;
                this.f31935f = i11;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: a */
            public long mo34225a() {
                return this.f31933d;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: b, reason: from getter */
            public C8389b0 getContentType() {
                return this.f31932c;
            }

            @Override // mv.AbstractC8399g0
            /* JADX INFO: renamed from: h */
            public void mo34228h(InterfaceC4724f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.write(this.f31934e, this.f31935f, this.f31933d);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ AbstractC8399g0 m34409i(Companion companion, C4728h c4728h, C8389b0 c8389b0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c8389b0 = null;
            }
            return companion.m34413a(c4728h, c8389b0);
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ AbstractC8399g0 m34410j(Companion companion, String str, C8389b0 c8389b0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c8389b0 = null;
            }
            return companion.m34415c(str, c8389b0);
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ AbstractC8399g0 m34411k(Companion companion, C8389b0 c8389b0, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return companion.m34419g(c8389b0, bArr, i10, i11);
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ AbstractC8399g0 m34412l(Companion companion, byte[] bArr, C8389b0 c8389b0, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                c8389b0 = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return companion.m34420h(bArr, c8389b0, i10, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC8399g0 m34413a(@NotNull C4728h c4728h, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(c4728h, "<this>");
            return new b(c8389b0, c4728h);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC8399g0 m34414b(@NotNull File file, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            return new C14169a(c8389b0, file);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final AbstractC8399g0 m34415c(@NotNull String str, @Nullable C8389b0 c8389b0) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Pair<Charset, C8389b0> pairM36936b = C9044b.m36936b(c8389b0);
            Charset charsetM29998a = pairM36936b.m29998a();
            C8389b0 c8389b0M29999b = pairM36936b.m29999b();
            byte[] bytes = str.getBytes(charsetM29998a);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return m34420h(bytes, c8389b0M29999b, 0, bytes.length);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final AbstractC8399g0 m34416d(@Nullable C8389b0 contentType, @NotNull C4728h content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m34413a(content, contentType);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final AbstractC8399g0 m34417e(@Nullable C8389b0 contentType, @NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m34415c(content, contentType);
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final AbstractC8399g0 m34418f(@Nullable C8389b0 c8389b0, @NotNull byte[] content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m34411k(this, c8389b0, content, 0, 0, 12, null);
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final AbstractC8399g0 m34419g(@Nullable C8389b0 contentType, @NotNull byte[] content, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m34420h(content, contentType, offset, byteCount);
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final AbstractC8399g0 m34420h(@NotNull byte[] bArr, @Nullable C8389b0 c8389b0, int i10, int i11) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            C9056n.m36997e(bArr.length, i10, i11);
            return new c(c8389b0, i11, bArr, i10);
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f31927b = Companion.m34409i(companion, C4728h.f19031e, null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC8399g0 m34405c(@Nullable C8389b0 c8389b0, @NotNull C4728h c4728h) {
        return INSTANCE.m34416d(c8389b0, c4728h);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final AbstractC8399g0 m34406d(@Nullable C8389b0 c8389b0, @NotNull String str) {
        return INSTANCE.m34417e(c8389b0, str);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final AbstractC8399g0 m34407e(@Nullable C8389b0 c8389b0, @NotNull byte[] bArr) {
        return INSTANCE.m34418f(c8389b0, bArr);
    }

    /* JADX INFO: renamed from: a */
    public long mo34225a() {
        return -1L;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract C8389b0 getContentType();

    /* JADX INFO: renamed from: f */
    public boolean m34408f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo34227g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo34228h(@NotNull InterfaceC4724f sink);
}

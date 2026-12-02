package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5452b;
import p142fw.C5453c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: ew.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0016\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0017\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0010J#\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0018H\u0087\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0018H\u0010¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0010¢\u0006\u0004\b'\u0010&J'\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0010¢\u0006\u0004\b-\u0010.J/\u00102\u001a\u0002012\u0006\u0010*\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u00103J/\u00104\u001a\u0002012\u0006\u0010*\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u0002012\u0006\u00106\u001a\u00020\u0000¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u0002012\u0006\u00109\u001a\u00020\u0000¢\u0006\u0004\b:\u00108J!\u0010<\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00002\b\b\u0002\u0010;\u001a\u00020\u0018H\u0007¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u0018H\u0017¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00002\b\b\u0002\u0010;\u001a\u00020\u0018H\u0007¢\u0006\u0004\b@\u0010=J!\u0010A\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u0018H\u0017¢\u0006\u0004\bA\u0010?J\u001a\u0010C\u001a\u0002012\b\u0010/\u001a\u0004\u0018\u00010BH\u0096\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0018H\u0016¢\u0006\u0004\bE\u0010$J\u0018\u0010F\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bJ\u0010&R\"\u0010E\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010K\u001a\u0004\bL\u0010$\"\u0004\bM\u0010NR$\u0010T\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\t\"\u0004\bR\u0010SR\u0011\u0010U\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\bK\u0010$¨\u0006V"}, m29992d2 = {"Lew/h;", "Ljava/io/Serializable;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", "<init>", "([B)V", BuildConfig.FLAVOR, "P", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "K", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "a", "B", "()Lew/h;", "G", "H", "algorithm", "d", "(Ljava/lang/String;)Lew/h;", "r", "N", BuildConfig.FLAVOR, "beginIndex", "endIndex", "L", "(II)Lew/h;", "pos", BuildConfig.FLAVOR, "x", "(I)B", "index", "k", "p", "()I", "O", "()[B", "w", "Lew/e;", "buffer", "offset", "byteCount", BuildConfig.FLAVOR, "Q", "(Lew/e;II)V", "other", "otherOffset", BuildConfig.FLAVOR, "C", "(ILew/h;II)Z", "D", "(I[BII)Z", "prefix", "J", "(Lew/h;)Z", "suffix", "h", "fromIndex", "s", "(Lew/h;I)I", "u", "([BI)I", "y", "z", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "b", "(Lew/h;)I", "toString", "[B", "m", "I", "o", "E", "(I)V", "c", "Ljava/lang/String;", "q", "F", "(Ljava/lang/String;)V", "utf8", "size", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C4728h implements Serializable, Comparable<C4728h> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C4728h f19031e = new C4728h(new byte[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public transient int hashCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public transient String utf8;

    /* JADX INFO: renamed from: ew.h$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J\u0013\u0010\u0017\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Lew/h$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", "Lew/h;", "e", "([B)Lew/h;", BuildConfig.FLAVOR, "offset", "byteCount", "f", "([BII)Lew/h;", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)Lew/h;", "Ljava/nio/charset/Charset;", "charset", "c", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lew/h;", "a", "b", BuildConfig.FLAVOR, "serialVersionUID", "J", "EMPTY", "Lew/h;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ C4728h m22474g(Companion companion, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = C4716b.m22298c();
            }
            return companion.m22480f(bArr, i10, i11);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final C4728h m22475a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArrM22291a = C4714a.m22291a(str);
            if (bArrM22291a != null) {
                return new C4728h(bArrM22291a);
            }
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4728h m22476b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((C5453c.m24865b(str.charAt(i11)) << 4) + C5453c.m24865b(str.charAt(i11 + 1)));
            }
            return new C4728h(bArr);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C4728h m22477c(@NotNull String str, @NotNull Charset charset) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new C4728h(bytes);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C4728h m22478d(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            C4728h c4728h = new C4728h(C4745p0.m22543a(str));
            c4728h.m22447F(str);
            return c4728h;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C4728h m22479e(@NotNull byte... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return new C4728h(bArrCopyOf);
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C4728h m22480f(@NotNull byte[] bArr, int i10, int i11) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int iM22300e = C4716b.m22300e(bArr, i11);
            C4716b.m22297b(bArr.length, i10, iM22300e);
            return new C4728h(C7212l.m30141m(bArr, i10, iM22300e + i10));
        }

        public Companion() {
        }
    }

    public C4728h(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ int m22438A(C4728h c4728h, C4728h c4728h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = C4716b.m22298c();
        }
        return c4728h.m22472y(c4728h2, i10);
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ C4728h m22439M(C4728h c4728h, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = C4716b.m22298c();
        }
        return c4728h.mo22453L(i10, i11);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C4728h m22440c(@NotNull String str) {
        return INSTANCE.m22476b(str);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C4728h m22441e(@NotNull String str) {
        return INSTANCE.m22478d(str);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ int m22442v(C4728h c4728h, C4728h c4728h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c4728h.m22468s(c4728h2, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: B */
    public final C4728h m22443B() {
        return mo22460d("MD5");
    }

    /* JADX INFO: renamed from: C */
    public boolean mo22444C(int offset, @NotNull C4728h other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.mo22445D(otherOffset, getData(), offset, byteCount);
    }

    /* JADX INFO: renamed from: D */
    public boolean mo22445D(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && C4716b.m22296a(getData(), offset, other, otherOffset, byteCount);
    }

    /* JADX INFO: renamed from: E */
    public final void m22446E(int i10) {
        this.hashCode = i10;
    }

    /* JADX INFO: renamed from: F */
    public final void m22447F(@Nullable String str) {
        this.utf8 = str;
    }

    @NotNull
    /* JADX INFO: renamed from: G */
    public final C4728h m22448G() {
        return mo22460d("SHA-1");
    }

    @NotNull
    /* JADX INFO: renamed from: H */
    public final C4728h m22449H() {
        return mo22460d("SHA-256");
    }

    /* JADX INFO: renamed from: I */
    public final int m22450I() {
        return mo22465p();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m22451J(@NotNull C4728h prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return mo22444C(0, prefix, 0, prefix.m22450I());
    }

    @NotNull
    /* JADX INFO: renamed from: K */
    public String mo22452K(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(this.data, charset);
    }

    @NotNull
    /* JADX INFO: renamed from: L */
    public C4728h mo22453L(int beginIndex, int endIndex) {
        int iM22299d = C4716b.m22299d(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iM22299d <= getData().length) {
            if (iM22299d - beginIndex >= 0) {
                return (beginIndex == 0 && iM22299d == getData().length) ? this : new C4728h(C7212l.m30141m(getData(), beginIndex, iM22299d));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    @NotNull
    /* JADX INFO: renamed from: N */
    public C4728h mo22454N() {
        for (int i10 = 0; i10 < getData().length; i10++) {
            byte b = getData()[i10];
            if (b >= 65 && b <= 90) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b10 = bArrCopyOf[i11];
                    if (b10 >= 65 && b10 <= 90) {
                        bArrCopyOf[i11] = (byte) (b10 + 32);
                    }
                }
                return new C4728h(bArrCopyOf);
            }
        }
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: O */
    public byte[] mo22455O() {
        byte[] data = getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @NotNull
    /* JADX INFO: renamed from: P */
    public String m22456P() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strM22545c = C4745p0.m22545c(mo22470w());
        m22447F(strM22545c);
        return strM22545c;
    }

    /* JADX INFO: renamed from: Q */
    public void mo22457Q(@NotNull C4722e buffer, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        C5452b.m24862c(this, buffer, offset, byteCount);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo22458a() {
        return C4714a.m22293c(getData(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C4728h other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM22450I = m22450I();
        int iM22450I2 = other.m22450I();
        int iMin = Math.min(iM22450I, iM22450I2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iM22462k = m22462k(i10) & 255;
            int iM22462k2 = other.m22462k(i10) & 255;
            if (iM22462k != iM22462k2) {
                return iM22462k < iM22462k2 ? -1 : 1;
            }
        }
        if (iM22450I == iM22450I2) {
            return 0;
        }
        return iM22450I < iM22450I2 ? -1 : 1;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public C4728h mo22460d(@NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, m22450I());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new C4728h(bArrDigest);
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof C4728h) {
            C4728h c4728h = (C4728h) other;
            if (c4728h.m22450I() == getData().length && c4728h.mo22445D(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22461h(@NotNull C4728h suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return mo22444C(m22450I() - suffix.m22450I(), suffix, 0, suffix.m22450I());
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        m22446E(iHashCode);
        return iHashCode;
    }

    /* JADX INFO: renamed from: k */
    public final byte m22462k(int index) {
        return mo22471x(index);
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    /* JADX INFO: renamed from: p */
    public int mo22465p() {
        return getData().length;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public String mo22467r() {
        char[] cArr = new char[getData().length * 2];
        int i10 = 0;
        for (byte b : getData()) {
            int i11 = i10 + 1;
            cArr[i10] = C5452b.m24863d()[(b >> 4) & 15];
            i10 += 2;
            cArr[i11] = C5452b.m24863d()[b & 15];
        }
        return C7318x.m30638v(cArr);
    }

    /* JADX INFO: renamed from: s */
    public final int m22468s(@NotNull C4728h other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return mo22469u(other.mo22470w(), fromIndex);
    }

    @NotNull
    public String toString() {
        if (getData().length == 0) {
            return "[size=0]";
        }
        int iM24861b = C5452b.m24861b(getData(), 64);
        if (iM24861b != -1) {
            String strM22456P = m22456P();
            String strSubstring = strM22456P.substring(0, iM24861b);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strM30631N = C7318x.m30631N(C7318x.m30631N(C7318x.m30631N(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iM24861b >= strM22456P.length()) {
                return "[text=" + strM30631N + ']';
            }
            return "[size=" + getData().length + " text=" + strM30631N + "…]";
        }
        if (getData().length <= 64) {
            return "[hex=" + mo22467r() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(getData().length);
        sb2.append(" hex=");
        int iM22299d = C4716b.m22299d(this, 64);
        if (iM22299d <= getData().length) {
            if (iM22299d < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb2.append((iM22299d == getData().length ? this : new C4728h(C7212l.m30141m(getData(), 0, iM22299d))).mo22467r());
            sb2.append("…]");
            return sb2.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    /* JADX INFO: renamed from: u */
    public int mo22469u(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        int length = getData().length - other.length;
        int iMax = Math.max(fromIndex, 0);
        if (iMax > length) {
            return -1;
        }
        while (!C4716b.m22296a(getData(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public byte[] mo22470w() {
        return getData();
    }

    /* JADX INFO: renamed from: x */
    public byte mo22471x(int pos) {
        return getData()[pos];
    }

    /* JADX INFO: renamed from: y */
    public final int m22472y(@NotNull C4728h other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return mo22473z(other.mo22470w(), fromIndex);
    }

    /* JADX INFO: renamed from: z */
    public int mo22473z(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int iMin = Math.min(C4716b.m22299d(this, fromIndex), getData().length - other.length); -1 < iMin; iMin--) {
            if (C4716b.m22296a(getData(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }
}

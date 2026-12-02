package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5455e;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.b0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\n\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#R\u0013\u0010&\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010+\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u00100\u001a\u0004\u0018\u00010-8G¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0011\u00102\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b1\u0010#R\u0011\u00104\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b3\u0010 R\u0013\u00106\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b5\u0010%¨\u00067"}, m29992d2 = {"Lew/b0;", BuildConfig.FLAVOR, "Lew/h;", "bytes", "<init>", "(Lew/h;)V", BuildConfig.FLAVOR, "child", "p", "(Ljava/lang/String;)Lew/b0;", BuildConfig.FLAVOR, "normalize", "o", "(Lew/b0;Z)Lew/b0;", "other", "m", "(Lew/b0;)Lew/b0;", "Ljava/io/File;", "toFile", "()Ljava/io/File;", "Ljava/nio/file/Path;", "r", "()Ljava/nio/file/Path;", BuildConfig.FLAVOR, "a", "(Lew/b0;)I", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lew/h;", "b", "()Lew/h;", "c", "()Lew/b0;", "root", BuildConfig.FLAVOR, "d", "()Ljava/util/List;", "segmentsBytes", "isAbsolute", "()Z", BuildConfig.FLAVOR, "s", "()Ljava/lang/Character;", "volumeLetter", "h", "nameBytes", "e", "name", "k", "parent", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4717b0 implements Comparable<C4717b0> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final String f18984c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4728h bytes;

    /* JADX INFO: renamed from: ew.b0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lew/b0$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "normalize", "Lew/b0;", "b", "(Ljava/lang/String;Z)Lew/b0;", "Ljava/io/File;", "a", "(Ljava/io/File;Z)Lew/b0;", "Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Z)Lew/b0;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ C4717b0 m22319d(Companion companion, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.m22322a(file, z10);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ C4717b0 m22320e(Companion companion, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.m22323b(str, z10);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ C4717b0 m22321f(Companion companion, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.m22324c(path, z10);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C4717b0 m22322a(@NotNull File file, boolean z10) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return m22323b(string, z10);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4717b0 m22323b(@NotNull String str, boolean z10) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return C5455e.m24879k(str, z10);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C4717b0 m22324c(@NotNull Path path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return m22323b(path.toString(), z10);
        }

        public Companion() {
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f18984c = separator;
    }

    public C4717b0(@NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.bytes = bytes;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ C4717b0 m22306q(C4717b0 c4717b0, C4717b0 c4717b1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c4717b0.m22315o(c4717b1, z10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C4717b0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getBytes().compareTo(other.getBytes());
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C4728h getBytes() {
        return this.bytes;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C4717b0 m22309c() {
        int iM24883o = C5455e.m24883o(this);
        if (iM24883o == -1) {
            return null;
        }
        return new C4717b0(getBytes().mo22453L(0, iM24883o));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<C4728h> m22310d() {
        ArrayList arrayList = new ArrayList();
        int iM24883o = C5455e.m24883o(this);
        if (iM24883o == -1) {
            iM24883o = 0;
        } else if (iM24883o < getBytes().m22450I() && getBytes().m22462k(iM24883o) == 92) {
            iM24883o++;
        }
        int iM22450I = getBytes().m22450I();
        int i10 = iM24883o;
        while (iM24883o < iM22450I) {
            if (getBytes().m22462k(iM24883o) == 47 || getBytes().m22462k(iM24883o) == 92) {
                arrayList.add(getBytes().mo22453L(i10, iM24883o));
                i10 = iM24883o + 1;
            }
            iM24883o++;
        }
        if (i10 < getBytes().m22450I()) {
            arrayList.add(getBytes().mo22453L(i10, getBytes().m22450I()));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m22311e() {
        return m22312h().m22456P();
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof C4717b0) && Intrinsics.m30301c(((C4717b0) other).getBytes(), getBytes());
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C4728h m22312h() {
        int iM24880l = C5455e.m24880l(this);
        if (iM24880l != -1) {
            return C4728h.m22439M(getBytes(), iM24880l + 1, 0, 2, null);
        }
        return (m22318s() == null || getBytes().m22450I() != 2) ? getBytes() : C4728h.f19031e;
    }

    public int hashCode() {
        return getBytes().hashCode();
    }

    public final boolean isAbsolute() {
        return C5455e.m24883o(this) != -1;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final C4717b0 m22313k() {
        if (Intrinsics.m30301c(getBytes(), C5455e.f21367d) || Intrinsics.m30301c(getBytes(), C5455e.f21364a) || Intrinsics.m30301c(getBytes(), C5455e.f21365b) || C5455e.m24882n(this)) {
            return null;
        }
        int iM24880l = C5455e.m24880l(this);
        if (iM24880l == 2 && m22318s() != null) {
            if (getBytes().m22450I() == 3) {
                return null;
            }
            return new C4717b0(C4728h.m22439M(getBytes(), 0, 3, 1, null));
        }
        if (iM24880l == 1 && getBytes().m22451J(C5455e.f21365b)) {
            return null;
        }
        if (iM24880l != -1 || m22318s() == null) {
            if (iM24880l == -1) {
                return new C4717b0(C5455e.f21367d);
            }
            return iM24880l == 0 ? new C4717b0(C4728h.m22439M(getBytes(), 0, 1, 1, null)) : new C4717b0(C4728h.m22439M(getBytes(), 0, iM24880l, 1, null));
        }
        if (getBytes().m22450I() == 2) {
            return null;
        }
        return new C4717b0(C4728h.m22439M(getBytes(), 0, 2, 1, null));
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final C4717b0 m22314m(@NotNull C4717b0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.m30301c(m22309c(), other.m22309c())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<C4728h> listM22310d = m22310d();
        List<C4728h> listM22310d2 = other.m22310d();
        int iMin = Math.min(listM22310d.size(), listM22310d2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.m30301c(listM22310d.get(i10), listM22310d2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && getBytes().m22450I() == other.getBytes().m22450I()) {
            return Companion.m22320e(INSTANCE, ".", false, 1, null);
        }
        if (listM22310d2.subList(i10, listM22310d2.size()).indexOf(C5455e.f21368e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.m30301c(other.getBytes(), C5455e.f21367d)) {
            return this;
        }
        C4722e c4722e = new C4722e();
        C4728h c4728hM24881m = C5455e.m24881m(other);
        if (c4728hM24881m == null && (c4728hM24881m = C5455e.m24881m(this)) == null) {
            c4728hM24881m = C5455e.m24887s(f18984c);
        }
        int size = listM22310d2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c4722e.mo22425z1(C5455e.f21368e);
            c4722e.mo22425z1(c4728hM24881m);
        }
        int size2 = listM22310d.size();
        while (i10 < size2) {
            c4722e.mo22425z1(listM22310d.get(i10));
            c4722e.mo22425z1(c4728hM24881m);
            i10++;
        }
        return C5455e.m24885q(c4722e, false);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final C4717b0 m22315o(@NotNull C4717b0 child, boolean normalize) {
        Intrinsics.checkNotNullParameter(child, "child");
        return C5455e.m24878j(this, child, normalize);
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final C4717b0 m22316p(@NotNull String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return C5455e.m24878j(this, C5455e.m24885q(new C4722e().mo22363D0(child), false), false);
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final Path m22317r() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final Character m22318s() {
        if (C4728h.m22442v(getBytes(), C5455e.f21364a, 0, 2, null) != -1 || getBytes().m22450I() < 2 || getBytes().m22462k(1) != 58) {
            return null;
        }
        char cM22462k = (char) getBytes().m22462k(0);
        if (('a' > cM22462k || cM22462k >= '{') && ('A' > cM22462k || cM22462k >= '[')) {
            return null;
        }
        return Character.valueOf(cM22462k);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @NotNull
    public String toString() {
        return getBytes().m22456P();
    }
}

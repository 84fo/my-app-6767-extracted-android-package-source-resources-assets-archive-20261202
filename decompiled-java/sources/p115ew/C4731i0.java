package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5457g;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.i0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0016H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0010¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0010¢\u0006\u0004\b(\u0010)J/\u0010-\u001a\u00020,2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.J/\u0010/\u001a\u00020,2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u0016H\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u0016H\u0016¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0003H\u0010¢\u0006\u0004\b5\u0010\"J\u001a\u00107\u001a\u00020,2\b\u0010*\u001a\u0004\u0018\u000106H\u0096\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u0010 J\u000f\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\u0001H\u0002¢\u0006\u0004\b;\u0010\u0012R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006D"}, m29992d2 = {"Lew/i0;", "Lew/h;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "segments", BuildConfig.FLAVOR, "directory", "<init>", "([[B[I)V", "Ljava/nio/charset/Charset;", "charset", BuildConfig.FLAVOR, "K", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "a", "()Ljava/lang/String;", "r", "N", "()Lew/h;", "algorithm", "d", "(Ljava/lang/String;)Lew/h;", BuildConfig.FLAVOR, "beginIndex", "endIndex", "L", "(II)Lew/h;", "pos", BuildConfig.FLAVOR, "x", "(I)B", "p", "()I", "O", "()[B", "Lew/e;", "buffer", "offset", "byteCount", BuildConfig.FLAVOR, "Q", "(Lew/e;II)V", "other", "otherOffset", BuildConfig.FLAVOR, "C", "(ILew/h;II)Z", "D", "(I[BII)Z", "fromIndex", "u", "([BI)I", "z", "w", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "T", "f", "[[B", "S", "()[[B", "g", "[I", "R", "()[I", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4731i0 extends C4728h {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final transient byte[][] segments;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4731i0(@NotNull byte[][] segments, @NotNull int[] directory) {
        super(C4728h.f19031e.getData());
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: C */
    public boolean mo22444C(int offset, @NotNull C4728h other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (offset < 0 || offset > m22450I() - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iM24892b = C5457g.m24892b(this, offset);
        while (offset < i10) {
            int i11 = iM24892b == 0 ? 0 : getDirectory()[iM24892b - 1];
            int i12 = getDirectory()[iM24892b] - i11;
            int i13 = getDirectory()[getSegments().length + iM24892b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!other.mo22445D(otherOffset, getSegments()[iM24892b], i13 + (offset - i11), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM24892b++;
        }
        return true;
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: D */
    public boolean mo22445D(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (offset < 0 || offset > m22450I() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iM24892b = C5457g.m24892b(this, offset);
        while (offset < i10) {
            int i11 = iM24892b == 0 ? 0 : getDirectory()[iM24892b - 1];
            int i12 = getDirectory()[iM24892b] - i11;
            int i13 = getDirectory()[getSegments().length + iM24892b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!C4716b.m22296a(getSegments()[iM24892b], i13 + (offset - i11), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM24892b++;
        }
        return true;
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: K */
    public String mo22452K(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m22496T().mo22452K(charset);
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: L */
    public C4728h mo22453L(int beginIndex, int endIndex) {
        int iM22299d = C4716b.m22299d(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (iM22299d > m22450I()) {
            throw new IllegalArgumentException(("endIndex=" + iM22299d + " > length(" + m22450I() + ')').toString());
        }
        int i10 = iM22299d - beginIndex;
        if (i10 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iM22299d + " < beginIndex=" + beginIndex).toString());
        }
        if (beginIndex == 0 && iM22299d == m22450I()) {
            return this;
        }
        if (beginIndex == iM22299d) {
            return C4728h.f19031e;
        }
        int iM24892b = C5457g.m24892b(this, beginIndex);
        int iM24892b2 = C5457g.m24892b(this, iM22299d - 1);
        byte[][] bArr = (byte[][]) C7212l.m30142n(getSegments(), iM24892b, iM24892b2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iM24892b <= iM24892b2) {
            int i11 = iM24892b;
            int i12 = 0;
            while (true) {
                iArr[i12] = Math.min(getDirectory()[i11] - beginIndex, i10);
                int i13 = i12 + 1;
                iArr[i12 + bArr.length] = getDirectory()[getSegments().length + i11];
                if (i11 == iM24892b2) {
                    break;
                }
                i11++;
                i12 = i13;
            }
        }
        int i14 = iM24892b != 0 ? getDirectory()[iM24892b - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (beginIndex - i14);
        return new C4731i0(bArr, iArr);
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: N */
    public C4728h mo22454N() {
        return m22496T().mo22454N();
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: O */
    public byte[] mo22455O() {
        byte[] bArr = new byte[m22450I()];
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            int i15 = i14 - i11;
            C7212l.m30134f(getSegments()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: Q */
    public void mo22457Q(@NotNull C4722e buffer, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i10 = offset + byteCount;
        int iM24892b = C5457g.m24892b(this, offset);
        while (offset < i10) {
            int i11 = iM24892b == 0 ? 0 : getDirectory()[iM24892b - 1];
            int i12 = getDirectory()[iM24892b] - i11;
            int i13 = getDirectory()[getSegments().length + iM24892b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            int i14 = i13 + (offset - i11);
            C4727g0 c4727g0 = new C4727g0(getSegments()[iM24892b], i14, i14 + iMin, true, false);
            C4727g0 c4727g1 = buffer.head;
            if (c4727g1 == null) {
                c4727g0.prev = c4727g0;
                c4727g0.next = c4727g0;
                buffer.head = c4727g0;
            } else {
                Intrinsics.checkNotNull(c4727g1);
                C4727g0 c4727g2 = c4727g1.prev;
                Intrinsics.checkNotNull(c4727g2);
                c4727g2.m22434c(c4727g0);
            }
            offset += iMin;
            iM24892b++;
        }
        buffer.m22390c0(buffer.getSize() + ((long) byteCount));
    }

    @NotNull
    /* JADX INFO: renamed from: R, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    @NotNull
    /* JADX INFO: renamed from: S, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    /* JADX INFO: renamed from: T */
    public final C4728h m22496T() {
        return new C4728h(mo22455O());
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo22458a() {
        return m22496T().mo22458a();
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: d */
    public C4728h mo22460d(@NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = getDirectory()[length + i10];
            int i13 = getDirectory()[i10];
            messageDigest.update(getSegments()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new C4728h(bArrDigest);
    }

    @Override // p115ew.C4728h
    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof C4728h) {
            C4728h c4728h = (C4728h) other;
            if (c4728h.m22450I() == m22450I() && mo22444C(0, c4728h, 0, m22450I())) {
                return true;
            }
        }
        return false;
    }

    @Override // p115ew.C4728h
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            byte[] bArr = getSegments()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        m22446E(i11);
        return i11;
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: p */
    public int mo22465p() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: r */
    public String mo22467r() {
        return m22496T().mo22467r();
    }

    @Override // p115ew.C4728h
    @NotNull
    public String toString() {
        return m22496T().toString();
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: u */
    public int mo22469u(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m22496T().mo22469u(other, fromIndex);
    }

    @Override // p115ew.C4728h
    @NotNull
    /* JADX INFO: renamed from: w */
    public byte[] mo22470w() {
        return mo22455O();
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: x */
    public byte mo22471x(int pos) {
        C4716b.m22297b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iM24892b = C5457g.m24892b(this, pos);
        return getSegments()[iM24892b][(pos - (iM24892b == 0 ? 0 : getDirectory()[iM24892b - 1])) + getDirectory()[getSegments().length + iM24892b]];
    }

    @Override // p115ew.C4728h
    /* JADX INFO: renamed from: z */
    public int mo22473z(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m22496T().mo22473z(other, fromIndex);
    }
}

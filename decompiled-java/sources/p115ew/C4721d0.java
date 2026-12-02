package p115ew;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.d0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lew/d0;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/c;", "b", "()Lew/c;", "node", BuildConfig.FLAVOR, "a", "(Lew/c;)V", "e", BuildConfig.FLAVOR, "vacantIndex", "d", "(ILew/c;)V", "c", "I", "size", BuildConfig.FLAVOR, "[Lew/c;", "array", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4721d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C4718c[] array = new C4718c[8];

    /* JADX INFO: renamed from: a */
    public final void m22353a(@NotNull C4718c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = this.size + 1;
        this.size = i10;
        C4718c[] c4718cArr = this.array;
        if (i10 == c4718cArr.length) {
            C4718c[] c4718cArr2 = new C4718c[i10 * 2];
            C7212l.m30140l(c4718cArr, c4718cArr2, 0, 0, 0, 14, null);
            this.array = c4718cArr2;
        }
        m22356d(i10, node);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C4718c m22354b() {
        return this.array[1];
    }

    /* JADX INFO: renamed from: c */
    public final void m22355c(int vacantIndex, C4718c node) {
        C4718c c4718c;
        while (true) {
            int i10 = vacantIndex << 1;
            int i11 = i10 + 1;
            int i12 = this.size;
            if (i11 > i12) {
                if (i10 > i12) {
                    break;
                }
                c4718c = this.array[i10];
                Intrinsics.checkNotNull(c4718c);
            } else {
                c4718c = this.array[i10];
                Intrinsics.checkNotNull(c4718c);
                C4718c c4718c2 = this.array[i11];
                Intrinsics.checkNotNull(c4718c2);
                if (Intrinsics.m30305g(0L, c4718c2.getTimeoutAt() - c4718c.getTimeoutAt()) >= 0) {
                    c4718c = c4718c2;
                }
            }
            if (Intrinsics.m30305g(0L, c4718c.getTimeoutAt() - node.getTimeoutAt()) <= 0) {
                break;
            }
            int i13 = c4718c.index;
            c4718c.index = vacantIndex;
            this.array[vacantIndex] = c4718c;
            vacantIndex = i13;
        }
        this.array[vacantIndex] = node;
        node.index = vacantIndex;
    }

    /* JADX INFO: renamed from: d */
    public final void m22356d(int vacantIndex, C4718c node) {
        while (true) {
            int i10 = vacantIndex >> 1;
            if (i10 == 0) {
                break;
            }
            C4718c c4718c = this.array[i10];
            Intrinsics.checkNotNull(c4718c);
            if (Intrinsics.m30305g(0L, node.getTimeoutAt() - c4718c.getTimeoutAt()) <= 0) {
                break;
            }
            c4718c.index = vacantIndex;
            this.array[vacantIndex] = c4718c;
            vacantIndex = i10;
        }
        this.array[vacantIndex] = node;
        node.index = vacantIndex;
    }

    /* JADX INFO: renamed from: e */
    public final void m22357e(@NotNull C4718c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = node.index;
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = this.size;
        C4718c c4718c = this.array[i11];
        Intrinsics.checkNotNull(c4718c);
        node.index = -1;
        this.array[i11] = null;
        this.size = i11 - 1;
        if (node == c4718c) {
            return;
        }
        int iM30305g = Intrinsics.m30305g(0L, c4718c.getTimeoutAt() - node.getTimeoutAt());
        if (iM30305g == 0) {
            this.array[i10] = c4718c;
            c4718c.index = i10;
        } else if (iM30305g < 0) {
            m22355c(i10, c4718c);
        } else {
            m22356d(i10, c4718c);
        }
    }
}

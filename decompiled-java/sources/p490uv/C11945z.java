package p490uv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uv.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0011\u0010\u001f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000f¨\u0006 "}, m29992d2 = {"Luv/z;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "id", "value", "h", "(II)Luv/z;", BuildConfig.FLAVOR, "f", "(I)Z", "a", "(I)I", "i", "()I", "d", "defaultValue", "e", "other", BuildConfig.FLAVOR, "g", "(Luv/z;)V", "I", "set", BuildConfig.FLAVOR, "b", "[I", "values", "headerTableSize", "c", "initialWindowSize", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11945z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int set;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final int[] values = new int[10];

    /* JADX INFO: renamed from: a */
    public final int m46338a(int id2) {
        return this.values[id2];
    }

    /* JADX INFO: renamed from: b */
    public final int m46339b() {
        if ((this.set & 2) != 0) {
            return this.values[1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m46340c() {
        if ((this.set & 16) != 0) {
            return this.values[4];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: d */
    public final int m46341d() {
        if ((this.set & 8) != 0) {
            return this.values[3];
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public final int m46342e(int defaultValue) {
        return (this.set & 32) != 0 ? this.values[5] : defaultValue;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m46343f(int id2) {
        return ((1 << id2) & this.set) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m46344g(@NotNull C11945z other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (other.m46343f(i10)) {
                m46345h(i10, other.m46338a(i10));
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C11945z m46345h(int id2, int value) {
        if (id2 >= 0) {
            int[] iArr = this.values;
            if (id2 < iArr.length) {
                this.set = (1 << id2) | this.set;
                iArr[id2] = value;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final int m46346i() {
        return Integer.bitCount(this.set);
    }
}

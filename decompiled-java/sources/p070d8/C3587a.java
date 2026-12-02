package p070d8;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import p044c8.AbstractC1503i;

/* JADX INFO: renamed from: d8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3587a extends AbstractC3592f {

    /* JADX INFO: renamed from: a */
    public final Iterable<AbstractC1503i> f15564a;

    /* JADX INFO: renamed from: b */
    public final byte[] f15565b;

    /* JADX INFO: renamed from: d8.a$b */
    public static final class b extends AbstractC3592f.a {

        /* JADX INFO: renamed from: a */
        public Iterable<AbstractC1503i> f15566a;

        /* JADX INFO: renamed from: b */
        public byte[] f15567b;

        @Override // p070d8.AbstractC3592f.a
        /* JADX INFO: renamed from: a */
        public AbstractC3592f mo19075a() {
            Iterable<AbstractC1503i> iterable = this.f15566a;
            String str = BuildConfig.FLAVOR;
            if (iterable == null) {
                str = BuildConfig.FLAVOR + " events";
            }
            if (str.isEmpty()) {
                return new C3587a(this.f15566a, this.f15567b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p070d8.AbstractC3592f.a
        /* JADX INFO: renamed from: b */
        public AbstractC3592f.a mo19076b(Iterable<AbstractC1503i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f15566a = iterable;
            return this;
        }

        @Override // p070d8.AbstractC3592f.a
        /* JADX INFO: renamed from: c */
        public AbstractC3592f.a mo19077c(byte[] bArr) {
            this.f15567b = bArr;
            return this;
        }
    }

    @Override // p070d8.AbstractC3592f
    /* JADX INFO: renamed from: b */
    public Iterable<AbstractC1503i> mo19073b() {
        return this.f15564a;
    }

    @Override // p070d8.AbstractC3592f
    /* JADX INFO: renamed from: c */
    public byte[] mo19074c() {
        return this.f15565b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3592f) {
            AbstractC3592f abstractC3592f = (AbstractC3592f) obj;
            if (this.f15564a.equals(abstractC3592f.mo19073b())) {
                if (Arrays.equals(this.f15565b, abstractC3592f instanceof C3587a ? ((C3587a) abstractC3592f).f15565b : abstractC3592f.mo19074c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f15564a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f15565b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f15564a + ", extras=" + Arrays.toString(this.f15565b) + "}";
    }

    public C3587a(Iterable<AbstractC1503i> iterable, byte[] bArr) {
        this.f15564a = iterable;
        this.f15565b = bArr;
    }
}

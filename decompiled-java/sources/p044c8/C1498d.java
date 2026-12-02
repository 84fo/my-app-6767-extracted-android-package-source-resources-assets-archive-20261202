package p044c8;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import p615z7.EnumC13747e;

/* JADX INFO: renamed from: c8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1498d extends AbstractC1509o {

    /* JADX INFO: renamed from: a */
    public final String f6362a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6363b;

    /* JADX INFO: renamed from: c */
    public final EnumC13747e f6364c;

    /* JADX INFO: renamed from: c8.d$b */
    public static final class b extends AbstractC1509o.a {

        /* JADX INFO: renamed from: a */
        public String f6365a;

        /* JADX INFO: renamed from: b */
        public byte[] f6366b;

        /* JADX INFO: renamed from: c */
        public EnumC13747e f6367c;

        @Override // p044c8.AbstractC1509o.a
        /* JADX INFO: renamed from: a */
        public AbstractC1509o mo8189a() {
            String str = this.f6365a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " backendName";
            }
            if (this.f6367c == null) {
                str2 = str2 + " priority";
            }
            if (str2.isEmpty()) {
                return new C1498d(this.f6365a, this.f6366b, this.f6367c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p044c8.AbstractC1509o.a
        /* JADX INFO: renamed from: b */
        public AbstractC1509o.a mo8190b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f6365a = str;
            return this;
        }

        @Override // p044c8.AbstractC1509o.a
        /* JADX INFO: renamed from: c */
        public AbstractC1509o.a mo8191c(byte[] bArr) {
            this.f6366b = bArr;
            return this;
        }

        @Override // p044c8.AbstractC1509o.a
        /* JADX INFO: renamed from: d */
        public AbstractC1509o.a mo8192d(EnumC13747e enumC13747e) {
            if (enumC13747e == null) {
                throw new NullPointerException("Null priority");
            }
            this.f6367c = enumC13747e;
            return this;
        }
    }

    @Override // p044c8.AbstractC1509o
    /* JADX INFO: renamed from: b */
    public String mo8186b() {
        return this.f6362a;
    }

    @Override // p044c8.AbstractC1509o
    /* JADX INFO: renamed from: c */
    public byte[] mo8187c() {
        return this.f6363b;
    }

    @Override // p044c8.AbstractC1509o
    /* JADX INFO: renamed from: d */
    public EnumC13747e mo8188d() {
        return this.f6364c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1509o) {
            AbstractC1509o abstractC1509o = (AbstractC1509o) obj;
            if (this.f6362a.equals(abstractC1509o.mo8186b())) {
                if (Arrays.equals(this.f6363b, abstractC1509o instanceof C1498d ? ((C1498d) abstractC1509o).f6363b : abstractC1509o.mo8187c()) && this.f6364c.equals(abstractC1509o.mo8188d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6362a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6363b)) * 1000003) ^ this.f6364c.hashCode();
    }

    public C1498d(String str, byte[] bArr, EnumC13747e enumC13747e) {
        this.f6362a = str;
        this.f6363b = bArr;
        this.f6364c = enumC13747e;
    }
}

package p260l1;

import com.github.luben.zstd.BuildConfig;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: l1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7408h extends AbstractC7405e {

    /* JADX INFO: renamed from: a */
    public final String f28501a;

    /* JADX INFO: renamed from: b */
    public final int f28502b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8442a2.a f28503c;

    /* JADX INFO: renamed from: l1.h$b */
    public static final class b extends AbstractC7405e.a {

        /* JADX INFO: renamed from: a */
        public String f28504a;

        /* JADX INFO: renamed from: b */
        public Integer f28505b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8442a2.a f28506c;

        @Override // p260l1.AbstractC7405e.a
        /* JADX INFO: renamed from: b */
        public AbstractC7405e mo30951b() {
            String str = this.f28504a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.f28505b == null) {
                str2 = str2 + " profile";
            }
            if (str2.isEmpty()) {
                return new C7408h(this.f28504a, this.f28505b.intValue(), this.f28506c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p260l1.AbstractC7405e.a
        /* JADX INFO: renamed from: c */
        public AbstractC7405e.a mo30952c(InterfaceC8442a2.a aVar) {
            this.f28506c = aVar;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC7405e.a m30958d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f28504a = str;
            return this;
        }

        @Override // p260l1.AbstractC7412l.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC7405e.a mo30957a(int i10) {
            this.f28505b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p260l1.AbstractC7412l
    /* JADX INFO: renamed from: a */
    public String mo30955a() {
        return this.f28501a;
    }

    @Override // p260l1.AbstractC7412l
    /* JADX INFO: renamed from: b */
    public int mo30956b() {
        return this.f28502b;
    }

    @Override // p260l1.AbstractC7405e
    /* JADX INFO: renamed from: d */
    public InterfaceC8442a2.a mo30950d() {
        return this.f28503c;
    }

    public boolean equals(Object obj) {
        InterfaceC8442a2.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7405e) {
            AbstractC7405e abstractC7405e = (AbstractC7405e) obj;
            if (this.f28501a.equals(abstractC7405e.mo30955a()) && this.f28502b == abstractC7405e.mo30956b() && ((aVar = this.f28503c) != null ? aVar.equals(abstractC7405e.mo30950d()) : abstractC7405e.mo30950d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f28501a.hashCode() ^ 1000003) * 1000003) ^ this.f28502b) * 1000003;
        InterfaceC8442a2.a aVar = this.f28503c;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "AudioMimeInfo{mimeType=" + this.f28501a + ", profile=" + this.f28502b + ", compatibleAudioProfile=" + this.f28503c + "}";
    }

    public C7408h(String str, int i10, InterfaceC8442a2.a aVar) {
        this.f28501a = str;
        this.f28502b = i10;
        this.f28503c = aVar;
    }
}

package p260l1;

import com.github.luben.zstd.BuildConfig;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: l1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7409i extends AbstractC7416p {

    /* JADX INFO: renamed from: a */
    public final String f28507a;

    /* JADX INFO: renamed from: b */
    public final int f28508b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8442a2.c f28509c;

    /* JADX INFO: renamed from: l1.i$b */
    public static final class b extends AbstractC7416p.a {

        /* JADX INFO: renamed from: a */
        public String f28510a;

        /* JADX INFO: renamed from: b */
        public Integer f28511b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8442a2.c f28512c;

        @Override // p260l1.AbstractC7416p.a
        /* JADX INFO: renamed from: b */
        public AbstractC7416p mo30961b() {
            String str = this.f28510a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.f28511b == null) {
                str2 = str2 + " profile";
            }
            if (str2.isEmpty()) {
                return new C7409i(this.f28510a, this.f28511b.intValue(), this.f28512c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p260l1.AbstractC7416p.a
        /* JADX INFO: renamed from: c */
        public AbstractC7416p.a mo30962c(InterfaceC8442a2.c cVar) {
            this.f28512c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC7416p.a m30963d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f28510a = str;
            return this;
        }

        @Override // p260l1.AbstractC7412l.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC7416p.a mo30957a(int i10) {
            this.f28511b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p260l1.AbstractC7412l
    /* JADX INFO: renamed from: a */
    public String mo30955a() {
        return this.f28507a;
    }

    @Override // p260l1.AbstractC7412l
    /* JADX INFO: renamed from: b */
    public int mo30956b() {
        return this.f28508b;
    }

    @Override // p260l1.AbstractC7416p
    /* JADX INFO: renamed from: d */
    public InterfaceC8442a2.c mo30960d() {
        return this.f28509c;
    }

    public boolean equals(Object obj) {
        InterfaceC8442a2.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7416p) {
            AbstractC7416p abstractC7416p = (AbstractC7416p) obj;
            if (this.f28507a.equals(abstractC7416p.mo30955a()) && this.f28508b == abstractC7416p.mo30956b() && ((cVar = this.f28509c) != null ? cVar.equals(abstractC7416p.mo30960d()) : abstractC7416p.mo30960d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f28507a.hashCode() ^ 1000003) * 1000003) ^ this.f28508b) * 1000003;
        InterfaceC8442a2.c cVar = this.f28509c;
        return iHashCode ^ (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.f28507a + ", profile=" + this.f28508b + ", compatibleVideoProfile=" + this.f28509c + "}";
    }

    public C7409i(String str, int i10, InterfaceC8442a2.c cVar) {
        this.f28507a = str;
        this.f28508b = i10;
        this.f28509c = cVar;
    }
}

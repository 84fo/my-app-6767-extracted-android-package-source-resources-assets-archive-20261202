package p282m0;

import android.util.Size;
import java.util.List;
import p144g0.InterfaceC5535m1;
import p547x0.C12756u;

/* JADX INFO: renamed from: m0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7731b extends C7786x.c {

    /* JADX INFO: renamed from: f */
    public final Size f29383f;

    /* JADX INFO: renamed from: g */
    public final int f29384g;

    /* JADX INFO: renamed from: h */
    public final List<Integer> f29385h;

    /* JADX INFO: renamed from: i */
    public final boolean f29386i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC5535m1 f29387j;

    /* JADX INFO: renamed from: k */
    public final AbstractC7759k0 f29388k;

    /* JADX INFO: renamed from: l */
    public final C12756u<C7783v0> f29389l;

    /* JADX INFO: renamed from: m */
    public final C12756u<InterfaceC7733b1.a> f29390m;

    public C7731b(Size size, int i10, List<Integer> list, boolean z10, InterfaceC5535m1 interfaceC5535m1, AbstractC7759k0 abstractC7759k0, C12756u<C7783v0> c12756u, C12756u<InterfaceC7733b1.a> c12756u2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f29383f = size;
        this.f29384g = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f29385h = list;
        this.f29386i = z10;
        this.f29387j = interfaceC5535m1;
        this.f29388k = abstractC7759k0;
        if (c12756u == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f29389l = c12756u;
        if (c12756u2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f29390m = c12756u2;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: b */
    public C12756u<InterfaceC7733b1.a> mo31907b() {
        return this.f29390m;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: c */
    public InterfaceC5535m1 mo31908c() {
        return this.f29387j;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: d */
    public int mo31909d() {
        return this.f29384g;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: e */
    public List<Integer> mo31910e() {
        return this.f29385h;
    }

    public boolean equals(Object obj) {
        InterfaceC5535m1 interfaceC5535m1;
        AbstractC7759k0 abstractC7759k0;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7786x.c) {
            C7786x.c cVar = (C7786x.c) obj;
            if (this.f29383f.equals(cVar.mo31913k()) && this.f29384g == cVar.mo31909d() && this.f29385h.equals(cVar.mo31910e()) && this.f29386i == cVar.mo31914m() && ((interfaceC5535m1 = this.f29387j) != null ? interfaceC5535m1.equals(cVar.mo31908c()) : cVar.mo31908c() == null) && ((abstractC7759k0 = this.f29388k) != null ? abstractC7759k0.equals(cVar.mo31911f()) : cVar.mo31911f() == null) && this.f29389l.equals(cVar.mo31912h()) && this.f29390m.equals(cVar.mo31907b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: f */
    public AbstractC7759k0 mo31911f() {
        return this.f29388k;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: h */
    public C12756u<C7783v0> mo31912h() {
        return this.f29389l;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f29383f.hashCode() ^ 1000003) * 1000003) ^ this.f29384g) * 1000003) ^ this.f29385h.hashCode()) * 1000003) ^ (this.f29386i ? 1231 : 1237)) * 1000003;
        InterfaceC5535m1 interfaceC5535m1 = this.f29387j;
        int iHashCode2 = (iHashCode ^ (interfaceC5535m1 == null ? 0 : interfaceC5535m1.hashCode())) * 1000003;
        AbstractC7759k0 abstractC7759k0 = this.f29388k;
        return ((((iHashCode2 ^ (abstractC7759k0 != null ? abstractC7759k0.hashCode() : 0)) * 1000003) ^ this.f29389l.hashCode()) * 1000003) ^ this.f29390m.hashCode();
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: k */
    public Size mo31913k() {
        return this.f29383f;
    }

    @Override // p282m0.C7786x.c
    /* JADX INFO: renamed from: m */
    public boolean mo31914m() {
        return this.f29386i;
    }

    public String toString() {
        return "In{size=" + this.f29383f + ", inputFormat=" + this.f29384g + ", outputFormats=" + this.f29385h + ", virtualCamera=" + this.f29386i + ", imageReaderProxyProvider=" + this.f29387j + ", postviewSettings=" + this.f29388k + ", requestEdge=" + this.f29389l + ", errorEdge=" + this.f29390m + "}";
    }
}

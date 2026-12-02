package p607z;

import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: z.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13467e extends C13489g5.b {

    /* JADX INFO: renamed from: a */
    public final List<Size> f49073a;

    /* JADX INFO: renamed from: b */
    public final List<Size> f49074b;

    /* JADX INFO: renamed from: c */
    public final int f49075c;

    /* JADX INFO: renamed from: d */
    public final int f49076d;

    /* JADX INFO: renamed from: e */
    public final int f49077e;

    public C13467e(List<Size> list, List<Size> list2, int i10, int i11, int i12) {
        this.f49073a = list;
        this.f49074b = list2;
        this.f49075c = i10;
        this.f49076d = i11;
        this.f49077e = i12;
    }

    @Override // p607z.C13489g5.b
    /* JADX INFO: renamed from: a */
    public List<Size> mo51220a() {
        return this.f49073a;
    }

    @Override // p607z.C13489g5.b
    /* JADX INFO: renamed from: b */
    public List<Size> mo51221b() {
        return this.f49074b;
    }

    @Override // p607z.C13489g5.b
    /* JADX INFO: renamed from: c */
    public int mo51222c() {
        return this.f49077e;
    }

    @Override // p607z.C13489g5.b
    /* JADX INFO: renamed from: d */
    public int mo51223d() {
        return this.f49075c;
    }

    @Override // p607z.C13489g5.b
    /* JADX INFO: renamed from: e */
    public int mo51224e() {
        return this.f49076d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13489g5.b) {
            C13489g5.b bVar = (C13489g5.b) obj;
            List<Size> list = this.f49073a;
            if (list != null ? list.equals(bVar.mo51220a()) : bVar.mo51220a() == null) {
                List<Size> list2 = this.f49074b;
                if (list2 != null ? list2.equals(bVar.mo51221b()) : bVar.mo51221b() == null) {
                    if (this.f49075c == bVar.mo51223d() && this.f49076d == bVar.mo51224e() && this.f49077e == bVar.mo51222c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List<Size> list = this.f49073a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List<Size> list2 = this.f49074b;
        return ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.f49075c) * 1000003) ^ this.f49076d) * 1000003) ^ this.f49077e;
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.f49073a + ", bestSizesForStreamUseCase=" + this.f49074b + ", maxFpsForBestSizes=" + this.f49075c + ", maxFpsForStreamUseCase=" + this.f49076d + ", maxFpsForAllSizes=" + this.f49077e + "}";
    }
}

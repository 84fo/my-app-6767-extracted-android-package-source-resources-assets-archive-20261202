package p607z;

import android.util.Size;
import java.util.List;
import p297n0.AbstractC8548t3;
import p297n0.C8523o3;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;

/* JADX INFO: renamed from: z.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13459d extends C13591u0.k {

    /* JADX INFO: renamed from: a */
    public final String f49057a;

    /* JADX INFO: renamed from: b */
    public final Class<?> f49058b;

    /* JADX INFO: renamed from: c */
    public final C8523o3 f49059c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8492i4<?> f49060d;

    /* JADX INFO: renamed from: e */
    public final Size f49061e;

    /* JADX INFO: renamed from: f */
    public final AbstractC8548t3 f49062f;

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC8498j4.b> f49063g;

    public C13459d(String str, Class<?> cls, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, Size size, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f49057a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f49058b = cls;
        if (c8523o3 == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f49059c = c8523o3;
        if (interfaceC8492i4 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f49060d = interfaceC8492i4;
        this.f49061e = size;
        this.f49062f = abstractC8548t3;
        this.f49063g = list;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: c */
    public List<InterfaceC8498j4.b> mo51210c() {
        return this.f49063g;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: d */
    public C8523o3 mo51211d() {
        return this.f49059c;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: e */
    public AbstractC8548t3 mo51212e() {
        return this.f49062f;
    }

    public boolean equals(Object obj) {
        Size size;
        AbstractC8548t3 abstractC8548t3;
        List<InterfaceC8498j4.b> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13591u0.k) {
            C13591u0.k kVar = (C13591u0.k) obj;
            if (this.f49057a.equals(kVar.mo51215h()) && this.f49058b.equals(kVar.mo51216i()) && this.f49059c.equals(kVar.mo51211d()) && this.f49060d.equals(kVar.mo51214g()) && ((size = this.f49061e) != null ? size.equals(kVar.mo51213f()) : kVar.mo51213f() == null) && ((abstractC8548t3 = this.f49062f) != null ? abstractC8548t3.equals(kVar.mo51212e()) : kVar.mo51212e() == null) && ((list = this.f49063g) != null ? list.equals(kVar.mo51210c()) : kVar.mo51210c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: f */
    public Size mo51213f() {
        return this.f49061e;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: g */
    public InterfaceC8492i4<?> mo51214g() {
        return this.f49060d;
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: h */
    public String mo51215h() {
        return this.f49057a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f49057a.hashCode() ^ 1000003) * 1000003) ^ this.f49058b.hashCode()) * 1000003) ^ this.f49059c.hashCode()) * 1000003) ^ this.f49060d.hashCode()) * 1000003;
        Size size = this.f49061e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        AbstractC8548t3 abstractC8548t3 = this.f49062f;
        int iHashCode3 = (iHashCode2 ^ (abstractC8548t3 == null ? 0 : abstractC8548t3.hashCode())) * 1000003;
        List<InterfaceC8498j4.b> list = this.f49063g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // p607z.C13591u0.k
    /* JADX INFO: renamed from: i */
    public Class<?> mo51216i() {
        return this.f49058b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f49057a + ", useCaseType=" + this.f49058b + ", sessionConfig=" + this.f49059c + ", useCaseConfig=" + this.f49060d + ", surfaceResolution=" + this.f49061e + ", streamSpec=" + this.f49062f + ", captureTypes=" + this.f49063g + "}";
    }
}

package p160h1;

import java.util.List;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: h1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6074a extends AbstractC6082i {

    /* JADX INFO: renamed from: a */
    public final int f23351a;

    /* JADX INFO: renamed from: b */
    public final int f23352b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC8442a2.a> f23353c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC8442a2.c> f23354d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8442a2.a f23355e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8442a2.c f23356f;

    public C6074a(int i10, int i11, List<InterfaceC8442a2.a> list, List<InterfaceC8442a2.c> list2, InterfaceC8442a2.a aVar, InterfaceC8442a2.c cVar) {
        this.f23351a = i10;
        this.f23352b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f23353c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f23354d = list2;
        this.f23355e = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f23356f = cVar;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: a */
    public int mo26569a() {
        return this.f23351a;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: b */
    public List<InterfaceC8442a2.c> mo26570b() {
        return this.f23354d;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: e */
    public int mo26571e() {
        return this.f23352b;
    }

    public boolean equals(Object obj) {
        InterfaceC8442a2.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6082i) {
            AbstractC6082i abstractC6082i = (AbstractC6082i) obj;
            if (this.f23351a == abstractC6082i.mo26569a() && this.f23352b == abstractC6082i.mo26571e() && this.f23353c.equals(abstractC6082i.mo26572f()) && this.f23354d.equals(abstractC6082i.mo26570b()) && ((aVar = this.f23355e) != null ? aVar.equals(abstractC6082i.mo26573j()) : abstractC6082i.mo26573j() == null) && this.f23356f.equals(abstractC6082i.mo26574k())) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: f */
    public List<InterfaceC8442a2.a> mo26572f() {
        return this.f23353c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f23351a ^ 1000003) * 1000003) ^ this.f23352b) * 1000003) ^ this.f23353c.hashCode()) * 1000003) ^ this.f23354d.hashCode()) * 1000003;
        InterfaceC8442a2.a aVar = this.f23355e;
        return ((iHashCode ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003) ^ this.f23356f.hashCode();
    }

    @Override // p160h1.AbstractC6082i
    /* JADX INFO: renamed from: j */
    public InterfaceC8442a2.a mo26573j() {
        return this.f23355e;
    }

    @Override // p160h1.AbstractC6082i
    /* JADX INFO: renamed from: k */
    public InterfaceC8442a2.c mo26574k() {
        return this.f23356f;
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f23351a + ", recommendedFileFormat=" + this.f23352b + ", audioProfiles=" + this.f23353c + ", videoProfiles=" + this.f23354d + ", defaultAudioProfile=" + this.f23355e + ", defaultVideoProfile=" + this.f23356f + "}";
    }
}

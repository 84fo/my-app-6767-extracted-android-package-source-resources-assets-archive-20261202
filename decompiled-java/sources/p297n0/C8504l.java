package p297n0;

import java.util.List;

/* JADX INFO: renamed from: n0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8504l extends InterfaceC8442a2.b {

    /* JADX INFO: renamed from: a */
    public final int f32498a;

    /* JADX INFO: renamed from: b */
    public final int f32499b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC8442a2.a> f32500c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC8442a2.c> f32501d;

    public C8504l(int i10, int i11, List<InterfaceC8442a2.a> list, List<InterfaceC8442a2.c> list2) {
        this.f32498a = i10;
        this.f32499b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f32500c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f32501d = list2;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: a */
    public int mo26569a() {
        return this.f32498a;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: b */
    public List<InterfaceC8442a2.c> mo26570b() {
        return this.f32501d;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: e */
    public int mo26571e() {
        return this.f32499b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC8442a2.b) {
            InterfaceC8442a2.b bVar = (InterfaceC8442a2.b) obj;
            if (this.f32498a == bVar.mo26569a() && this.f32499b == bVar.mo26571e() && this.f32500c.equals(bVar.mo26572f()) && this.f32501d.equals(bVar.mo26570b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.InterfaceC8442a2
    /* JADX INFO: renamed from: f */
    public List<InterfaceC8442a2.a> mo26572f() {
        return this.f32500c;
    }

    public int hashCode() {
        return ((((((this.f32498a ^ 1000003) * 1000003) ^ this.f32499b) * 1000003) ^ this.f32500c.hashCode()) * 1000003) ^ this.f32501d.hashCode();
    }

    public String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f32498a + ", recommendedFileFormat=" + this.f32499b + ", audioProfiles=" + this.f32500c + ", videoProfiles=" + this.f32501d + "}";
    }
}

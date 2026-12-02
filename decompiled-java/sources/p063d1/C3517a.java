package p063d1;

import p144g0.C5557s;

/* JADX INFO: renamed from: d1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3517a extends C3524h.a {

    /* JADX INFO: renamed from: a */
    public final int f15170a;

    /* JADX INFO: renamed from: b */
    public final C5557s f15171b;

    public C3517a(int i10, C5557s c5557s) {
        this.f15170a = i10;
        if (c5557s == null) {
            throw new NullPointerException("Null cameraIdentifier");
        }
        this.f15171b = c5557s;
    }

    @Override // p063d1.C3524h.a
    /* JADX INFO: renamed from: b */
    public C5557s mo18606b() {
        return this.f15171b;
    }

    @Override // p063d1.C3524h.a
    /* JADX INFO: renamed from: c */
    public int mo18607c() {
        return this.f15170a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3524h.a) {
            C3524h.a aVar = (C3524h.a) obj;
            if (this.f15170a == aVar.mo18607c() && this.f15171b.equals(aVar.mo18606b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f15170a ^ 1000003) * 1000003) ^ this.f15171b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwnerHash=" + this.f15170a + ", cameraIdentifier=" + this.f15171b + "}";
    }
}

package p118f1;

/* JADX INFO: renamed from: f1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4797i extends C4848z.a {

    /* JADX INFO: renamed from: a */
    public final C4842x f19202a;

    /* JADX INFO: renamed from: b */
    public final int f19203b;

    public C4797i(C4842x c4842x, int i10) {
        if (c4842x == null) {
            throw new NullPointerException("Null quality");
        }
        this.f19202a = c4842x;
        this.f19203b = i10;
    }

    @Override // p118f1.C4848z.a
    /* JADX INFO: renamed from: a */
    public int mo22720a() {
        return this.f19203b;
    }

    @Override // p118f1.C4848z.a
    /* JADX INFO: renamed from: b */
    public C4842x mo22721b() {
        return this.f19202a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4848z.a) {
            C4848z.a aVar = (C4848z.a) obj;
            if (this.f19202a.equals(aVar.mo22721b()) && this.f19203b == aVar.mo22720a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19202a.hashCode() ^ 1000003) * 1000003) ^ this.f19203b;
    }

    public String toString() {
        return "QualityRatio{quality=" + this.f19202a + ", aspectRatio=" + this.f19203b + "}";
    }
}

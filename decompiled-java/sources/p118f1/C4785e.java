package p118f1;

/* JADX INFO: renamed from: f1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4785e extends C4818p.b {

    /* JADX INFO: renamed from: b */
    public final C4842x f19165b;

    /* JADX INFO: renamed from: c */
    public final int f19166c;

    public C4785e(C4842x c4842x, int i10) {
        if (c4842x == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.f19165b = c4842x;
        this.f19166c = i10;
    }

    @Override // p118f1.C4818p.b
    /* JADX INFO: renamed from: c */
    public C4842x mo22681c() {
        return this.f19165b;
    }

    @Override // p118f1.C4818p.b
    /* JADX INFO: renamed from: d */
    public int mo22682d() {
        return this.f19166c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4818p.b) {
            C4818p.b bVar = (C4818p.b) obj;
            if (this.f19165b.equals(bVar.mo22681c()) && this.f19166c == bVar.mo22682d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19165b.hashCode() ^ 1000003) * 1000003) ^ this.f19166c;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.f19165b + ", fallbackRule=" + this.f19166c + "}";
    }
}

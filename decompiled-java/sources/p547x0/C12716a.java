package p547x0;

import p579y1.C13018c;

/* JADX INFO: renamed from: x0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12716a extends C12754t.b {

    /* JADX INFO: renamed from: a */
    public final int f46271a;

    /* JADX INFO: renamed from: b */
    public final int f46272b;

    /* JADX INFO: renamed from: c */
    public final C13018c.a<Void> f46273c;

    public C12716a(int i10, int i11, C13018c.a<Void> aVar) {
        this.f46271a = i10;
        this.f46272b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f46273c = aVar;
    }

    @Override // p547x0.C12754t.b
    /* JADX INFO: renamed from: a */
    public C13018c.a<Void> mo48436a() {
        return this.f46273c;
    }

    @Override // p547x0.C12754t.b
    /* JADX INFO: renamed from: b */
    public int mo48437b() {
        return this.f46271a;
    }

    @Override // p547x0.C12754t.b
    /* JADX INFO: renamed from: c */
    public int mo48438c() {
        return this.f46272b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12754t.b) {
            C12754t.b bVar = (C12754t.b) obj;
            if (this.f46271a == bVar.mo48437b() && this.f46272b == bVar.mo48438c() && this.f46273c.equals(bVar.mo48436a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f46271a ^ 1000003) * 1000003) ^ this.f46272b) * 1000003) ^ this.f46273c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f46271a + ", rotationDegrees=" + this.f46272b + ", completer=" + this.f46273c + "}";
    }
}

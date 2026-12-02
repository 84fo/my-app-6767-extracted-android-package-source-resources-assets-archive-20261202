package p118f1;

import p144g0.C5572v2;

/* JADX INFO: renamed from: f1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C4809m extends AbstractC4793g1 {

    /* JADX INFO: renamed from: d */
    public final int f19229d;

    /* JADX INFO: renamed from: e */
    public final AbstractC4793g1.a f19230e;

    /* JADX INFO: renamed from: f */
    public final C5572v2.h f19231f;

    public C4809m(int i10, AbstractC4793g1.a aVar, C5572v2.h hVar) {
        this.f19229d = i10;
        if (aVar == null) {
            throw new NullPointerException("Null streamState");
        }
        this.f19230e = aVar;
        this.f19231f = hVar;
    }

    @Override // p118f1.AbstractC4793g1
    /* JADX INFO: renamed from: a */
    public int mo22714a() {
        return this.f19229d;
    }

    @Override // p118f1.AbstractC4793g1
    /* JADX INFO: renamed from: b */
    public C5572v2.h mo22715b() {
        return this.f19231f;
    }

    @Override // p118f1.AbstractC4793g1
    /* JADX INFO: renamed from: c */
    public AbstractC4793g1.a mo22716c() {
        return this.f19230e;
    }

    public boolean equals(Object obj) {
        C5572v2.h hVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4793g1) {
            AbstractC4793g1 abstractC4793g1 = (AbstractC4793g1) obj;
            if (this.f19229d == abstractC4793g1.mo22714a() && this.f19230e.equals(abstractC4793g1.mo22716c()) && ((hVar = this.f19231f) != null ? hVar.equals(abstractC4793g1.mo22715b()) : abstractC4793g1.mo22715b() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f19229d ^ 1000003) * 1000003) ^ this.f19230e.hashCode()) * 1000003;
        C5572v2.h hVar = this.f19231f;
        return iHashCode ^ (hVar == null ? 0 : hVar.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.f19229d + ", streamState=" + this.f19230e + ", inProgressTransformationInfo=" + this.f19231f + "}";
    }
}

package p591yf;

import java.util.List;

/* JADX INFO: renamed from: yf.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13244a extends AbstractC13260q {

    /* JADX INFO: renamed from: a */
    public final String f48518a;

    /* JADX INFO: renamed from: b */
    public final List<String> f48519b;

    public C13244a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f48518a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f48519b = list;
    }

    @Override // p591yf.AbstractC13260q
    /* JADX INFO: renamed from: b */
    public List<String> mo50658b() {
        return this.f48519b;
    }

    @Override // p591yf.AbstractC13260q
    /* JADX INFO: renamed from: c */
    public String mo50659c() {
        return this.f48518a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13260q) {
            AbstractC13260q abstractC13260q = (AbstractC13260q) obj;
            if (this.f48518a.equals(abstractC13260q.mo50659c()) && this.f48519b.equals(abstractC13260q.mo50658b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f48518a.hashCode() ^ 1000003) * 1000003) ^ this.f48519b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f48518a + ", usedDates=" + this.f48519b + "}";
    }
}

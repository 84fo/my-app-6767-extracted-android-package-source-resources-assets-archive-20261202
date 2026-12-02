package p220jg;

/* JADX INFO: renamed from: jg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6875a extends AbstractC6880f {

    /* JADX INFO: renamed from: a */
    public final String f27113a;

    /* JADX INFO: renamed from: b */
    public final String f27114b;

    public C6875a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f27113a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f27114b = str2;
    }

    @Override // p220jg.AbstractC6880f
    /* JADX INFO: renamed from: b */
    public String mo28921b() {
        return this.f27113a;
    }

    @Override // p220jg.AbstractC6880f
    /* JADX INFO: renamed from: c */
    public String mo28922c() {
        return this.f27114b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6880f) {
            AbstractC6880f abstractC6880f = (AbstractC6880f) obj;
            if (this.f27113a.equals(abstractC6880f.mo28921b()) && this.f27114b.equals(abstractC6880f.mo28922c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f27113a.hashCode() ^ 1000003) * 1000003) ^ this.f27114b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f27113a + ", version=" + this.f27114b + "}";
    }
}

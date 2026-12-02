package p297n0;

/* JADX INFO: renamed from: n0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8493j<T> extends InterfaceC8516n1.a<T> {

    /* JADX INFO: renamed from: a */
    public final String f32474a;

    /* JADX INFO: renamed from: b */
    public final Class<T> f32475b;

    /* JADX INFO: renamed from: c */
    public final Object f32476c;

    public C8493j(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f32474a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f32475b = cls;
        this.f32476c = obj;
    }

    @Override // p297n0.InterfaceC8516n1.a
    /* JADX INFO: renamed from: c */
    public String mo34930c() {
        return this.f32474a;
    }

    @Override // p297n0.InterfaceC8516n1.a
    /* JADX INFO: renamed from: d */
    public Object mo34931d() {
        return this.f32476c;
    }

    @Override // p297n0.InterfaceC8516n1.a
    /* JADX INFO: renamed from: e */
    public Class<T> mo34932e() {
        return this.f32475b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC8516n1.a) {
            InterfaceC8516n1.a aVar = (InterfaceC8516n1.a) obj;
            if (this.f32474a.equals(aVar.mo34930c()) && this.f32475b.equals(aVar.mo34932e()) && ((obj2 = this.f32476c) != null ? obj2.equals(aVar.mo34931d()) : aVar.mo34931d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f32474a.hashCode() ^ 1000003) * 1000003) ^ this.f32475b.hashCode()) * 1000003;
        Object obj = this.f32476c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f32474a + ", valueClass=" + this.f32475b + ", token=" + this.f32476c + "}";
    }
}

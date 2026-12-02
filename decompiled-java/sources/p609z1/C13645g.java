package p609z1;

/* JADX INFO: renamed from: z1.g */
/* JADX INFO: loaded from: classes.dex */
public class C13645g<T> implements InterfaceC13644f<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f49828a;

    /* JADX INFO: renamed from: b */
    public int f49829b;

    public C13645g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f49828a = new Object[i10];
    }

    @Override // p609z1.InterfaceC13644f
    /* JADX INFO: renamed from: a */
    public boolean mo51984a(T t8) {
        int i10 = this.f49829b;
        Object[] objArr = this.f49828a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = t8;
        this.f49829b = i10 + 1;
        return true;
    }

    @Override // p609z1.InterfaceC13644f
    /* JADX INFO: renamed from: b */
    public T mo51985b() {
        int i10 = this.f49829b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f49828a;
        T t8 = (T) objArr[i11];
        objArr[i11] = null;
        this.f49829b = i10 - 1;
        return t8;
    }

    @Override // p609z1.InterfaceC13644f
    /* JADX INFO: renamed from: c */
    public void mo51986c(T[] tArr, int i10) {
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            T t8 = tArr[i11];
            int i12 = this.f49829b;
            Object[] objArr = this.f49828a;
            if (i12 < objArr.length) {
                objArr[i12] = t8;
                this.f49829b = i12 + 1;
            }
        }
    }
}

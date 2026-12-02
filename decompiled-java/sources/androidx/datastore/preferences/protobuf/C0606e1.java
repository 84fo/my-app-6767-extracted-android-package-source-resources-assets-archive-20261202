package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0606e1 implements InterfaceC0638p0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0644r0 f2537a;

    /* JADX INFO: renamed from: b */
    public final String f2538b;

    /* JADX INFO: renamed from: c */
    public final Object[] f2539c;

    /* JADX INFO: renamed from: d */
    public final int f2540d;

    public C0606e1(InterfaceC0644r0 interfaceC0644r0, String str, Object[] objArr) {
        this.f2537a = interfaceC0644r0;
        this.f2538b = str;
        this.f2539c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f2540d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f2540d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0638p0
    /* JADX INFO: renamed from: a */
    public boolean mo2626a() {
        return (this.f2540d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0638p0
    /* JADX INFO: renamed from: b */
    public InterfaceC0644r0 mo2627b() {
        return this.f2537a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0638p0
    /* JADX INFO: renamed from: c */
    public EnumC0597b1 mo2628c() {
        int i10 = this.f2540d;
        if ((i10 & 1) != 0) {
            return EnumC0597b1.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC0597b1.EDITIONS : EnumC0597b1.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    public Object[] m2629d() {
        return this.f2539c;
    }

    /* JADX INFO: renamed from: e */
    public String m2630e() {
        return this.f2538b;
    }
}

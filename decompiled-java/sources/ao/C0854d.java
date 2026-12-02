package ao;

import p178ho.AbstractC6258f;
import p178ho.InterfaceC6256d;

/* JADX INFO: renamed from: ao.d */
/* JADX INFO: loaded from: classes3.dex */
public class C0854d extends AbstractC6258f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6256d[] f3932a;

    /* JADX INFO: renamed from: b */
    public int f3933b = -1;

    /* JADX INFO: renamed from: c */
    public int f3934c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f3935d = false;

    /* JADX INFO: renamed from: e */
    public int f3936e = 0;

    public C0854d(InterfaceC6256d... interfaceC6256dArr) {
        this.f3932a = interfaceC6256dArr;
    }

    @Override // p178ho.AbstractC6258f
    /* JADX INFO: renamed from: a */
    public AbstractC6258f mo5169a(int i10) {
        this.f3934c = i10;
        return this;
    }

    @Override // p178ho.AbstractC6258f
    /* JADX INFO: renamed from: b */
    public AbstractC6258f mo5170b(int i10) {
        this.f3933b = i10;
        return this;
    }

    @Override // p178ho.AbstractC6258f
    /* JADX INFO: renamed from: e */
    public AbstractC6258f mo5171e(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("Lines must be >= 1");
        }
        this.f3936e = i10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6256d[] m5172f() {
        return this.f3932a;
    }

    /* JADX INFO: renamed from: g */
    public int m5173g() {
        return this.f3934c;
    }

    /* JADX INFO: renamed from: h */
    public int m5174h() {
        return this.f3933b;
    }

    /* JADX INFO: renamed from: i */
    public int m5175i() {
        return this.f3936e;
    }

    /* JADX INFO: renamed from: j */
    public boolean m5176j() {
        return this.f3935d;
    }
}

package p282m0;

import p144g0.C5515h1;

/* JADX INFO: renamed from: m0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7752i extends InterfaceC7733b1.a {

    /* JADX INFO: renamed from: a */
    public final int f29430a;

    /* JADX INFO: renamed from: b */
    public final C5515h1 f29431b;

    public C7752i(int i10, C5515h1 c5515h1) {
        this.f29430a = i10;
        if (c5515h1 == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f29431b = c5515h1;
    }

    @Override // p282m0.InterfaceC7733b1.a
    /* JADX INFO: renamed from: a */
    public C5515h1 mo31927a() {
        return this.f29431b;
    }

    @Override // p282m0.InterfaceC7733b1.a
    /* JADX INFO: renamed from: b */
    public int mo31928b() {
        return this.f29430a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC7733b1.a) {
            InterfaceC7733b1.a aVar = (InterfaceC7733b1.a) obj;
            if (this.f29430a == aVar.mo31928b() && this.f29431b.equals(aVar.mo31927a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29430a ^ 1000003) * 1000003) ^ this.f29431b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f29430a + ", imageCaptureException=" + this.f29431b + "}";
    }
}

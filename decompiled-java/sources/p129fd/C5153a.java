package p129fd;

import android.graphics.Typeface;

/* JADX INFO: renamed from: fd.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5153a extends AbstractC5158f {

    /* JADX INFO: renamed from: a */
    public final Typeface f20450a;

    /* JADX INFO: renamed from: b */
    public final a f20451b;

    /* JADX INFO: renamed from: c */
    public boolean f20452c;

    /* JADX INFO: renamed from: fd.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6533a(Typeface typeface);
    }

    public C5153a(a aVar, Typeface typeface) {
        this.f20450a = typeface;
        this.f20451b = aVar;
    }

    @Override // p129fd.AbstractC5158f
    /* JADX INFO: renamed from: a */
    public void mo6573a(int i10) {
        m24048d(this.f20450a);
    }

    @Override // p129fd.AbstractC5158f
    /* JADX INFO: renamed from: b */
    public void mo6574b(Typeface typeface, boolean z10) {
        m24048d(typeface);
    }

    /* JADX INFO: renamed from: c */
    public void m24047c() {
        this.f20452c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m24048d(Typeface typeface) {
        if (this.f20452c) {
            return;
        }
        this.f20451b.mo6533a(typeface);
    }
}

package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t */
/* JADX INFO: loaded from: classes.dex */
public class C0805t {

    /* JADX INFO: renamed from: a */
    public final b f3676a;

    /* JADX INFO: renamed from: b */
    public a f3677b = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3678a = 0;

        /* JADX INFO: renamed from: b */
        public int f3679b;

        /* JADX INFO: renamed from: c */
        public int f3680c;

        /* JADX INFO: renamed from: d */
        public int f3681d;

        /* JADX INFO: renamed from: e */
        public int f3682e;

        /* JADX INFO: renamed from: a */
        public void m4807a(int i10) {
            this.f3678a = i10 | this.f3678a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m4808b() {
            int i10 = this.f3678a;
            if ((i10 & 7) != 0 && (i10 & m4809c(this.f3681d, this.f3679b)) == 0) {
                return false;
            }
            int i11 = this.f3678a;
            if ((i11 & 112) != 0 && (i11 & (m4809c(this.f3681d, this.f3680c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f3678a;
            if ((i12 & 1792) != 0 && (i12 & (m4809c(this.f3682e, this.f3679b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f3678a;
            return (i13 & 28672) == 0 || (i13 & (m4809c(this.f3682e, this.f3680c) << 12)) != 0;
        }

        /* JADX INFO: renamed from: c */
        public int m4809c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        /* JADX INFO: renamed from: d */
        public void m4810d() {
            this.f3678a = 0;
        }

        /* JADX INFO: renamed from: e */
        public void m4811e(int i10, int i11, int i12, int i13) {
            this.f3679b = i10;
            this.f3680c = i11;
            this.f3681d = i12;
            this.f3682e = i13;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        View mo4385a(int i10);

        /* JADX INFO: renamed from: b */
        int mo4386b(View view);

        /* JADX INFO: renamed from: c */
        int mo4387c();

        /* JADX INFO: renamed from: d */
        int mo4388d();

        /* JADX INFO: renamed from: e */
        int mo4389e(View view);
    }

    public C0805t(b bVar) {
        this.f3676a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public View m4805a(int i10, int i11, int i12, int i13) {
        int iMo4387c = this.f3676a.mo4387c();
        int iMo4388d = this.f3676a.mo4388d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewMo4385a = this.f3676a.mo4385a(i10);
            this.f3677b.m4811e(iMo4387c, iMo4388d, this.f3676a.mo4386b(viewMo4385a), this.f3676a.mo4389e(viewMo4385a));
            if (i12 != 0) {
                this.f3677b.m4810d();
                this.f3677b.m4807a(i12);
                if (this.f3677b.m4808b()) {
                    return viewMo4385a;
                }
            }
            if (i13 != 0) {
                this.f3677b.m4810d();
                this.f3677b.m4807a(i13);
                if (this.f3677b.m4808b()) {
                    view = viewMo4385a;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4806b(View view, int i10) {
        this.f3677b.m4811e(this.f3676a.mo4387c(), this.f3676a.mo4388d(), this.f3676a.mo4386b(view), this.f3676a.mo4389e(view));
        if (i10 == 0) {
            return false;
        }
        this.f3677b.m4810d();
        this.f3677b.m4807a(i10);
        return this.f3677b.m4808b();
    }
}

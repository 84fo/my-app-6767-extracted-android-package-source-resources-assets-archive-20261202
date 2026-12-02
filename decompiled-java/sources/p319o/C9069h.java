package p319o;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.C0361a1;
import androidx.core.view.C0420y0;
import androidx.core.view.InterfaceC0422z0;
import java.util.ArrayList;

/* JADX INFO: renamed from: o.h */
/* JADX INFO: loaded from: classes.dex */
public class C9069h {

    /* JADX INFO: renamed from: c */
    public Interpolator f34542c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0422z0 f34543d;

    /* JADX INFO: renamed from: e */
    public boolean f34544e;

    /* JADX INFO: renamed from: b */
    public long f34541b = -1;

    /* JADX INFO: renamed from: f */
    public final C0361a1 f34545f = new a();

    /* JADX INFO: renamed from: a */
    public final ArrayList<C0420y0> f34540a = new ArrayList<>();

    /* JADX INFO: renamed from: o.h$a */
    public class a extends C0361a1 {

        /* JADX INFO: renamed from: a */
        public boolean f34546a = false;

        /* JADX INFO: renamed from: b */
        public int f34547b = 0;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            int i10 = this.f34547b + 1;
            this.f34547b = i10;
            if (i10 == C9069h.this.f34540a.size()) {
                InterfaceC0422z0 interfaceC0422z0 = C9069h.this.f34543d;
                if (interfaceC0422z0 != null) {
                    interfaceC0422z0.mo1274b(null);
                }
                m37082d();
            }
        }

        @Override // androidx.core.view.C0361a1, androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: c */
        public void mo1275c(View view) {
            if (this.f34546a) {
                return;
            }
            this.f34546a = true;
            InterfaceC0422z0 interfaceC0422z0 = C9069h.this.f34543d;
            if (interfaceC0422z0 != null) {
                interfaceC0422z0.mo1275c(null);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m37082d() {
            this.f34547b = 0;
            this.f34546a = false;
            C9069h.this.m37075b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37074a() {
        if (this.f34544e) {
            ArrayList<C0420y0> arrayList = this.f34540a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C0420y0 c0420y0 = arrayList.get(i10);
                i10++;
                c0420y0.m2469c();
            }
            this.f34544e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37075b() {
        this.f34544e = false;
    }

    /* JADX INFO: renamed from: c */
    public C9069h m37076c(C0420y0 c0420y0) {
        if (!this.f34544e) {
            this.f34540a.add(c0420y0);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C9069h m37077d(C0420y0 c0420y0, C0420y0 c0420y1) {
        this.f34540a.add(c0420y0);
        c0420y1.m2475i(c0420y0.m2470d());
        this.f34540a.add(c0420y1);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C9069h m37078e(long j10) {
        if (!this.f34544e) {
            this.f34541b = j10;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C9069h m37079f(Interpolator interpolator) {
        if (!this.f34544e) {
            this.f34542c = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C9069h m37080g(InterfaceC0422z0 interfaceC0422z0) {
        if (!this.f34544e) {
            this.f34543d = interfaceC0422z0;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m37081h() {
        if (this.f34544e) {
            return;
        }
        ArrayList<C0420y0> arrayList = this.f34540a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C0420y0 c0420y0 = arrayList.get(i10);
            i10++;
            C0420y0 c0420y1 = c0420y0;
            long j10 = this.f34541b;
            if (j10 >= 0) {
                c0420y1.m2471e(j10);
            }
            Interpolator interpolator = this.f34542c;
            if (interpolator != null) {
                c0420y1.m2472f(interpolator);
            }
            if (this.f34543d != null) {
                c0420y1.m2473g(this.f34545f);
            }
            c0420y1.m2477k();
        }
        this.f34544e = true;
    }
}

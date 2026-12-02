package p311nk;

import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import cm.EnumC1675a;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: nk.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8770c {

    /* JADX INFO: renamed from: k */
    public static final EnumC1675a f33469k = EnumC1675a.LIGHT;

    /* JADX INFO: renamed from: a */
    public long f33470a;

    /* JADX INFO: renamed from: b */
    public int f33471b;

    /* JADX INFO: renamed from: c */
    public String f33472c;

    /* JADX INFO: renamed from: d */
    public String f33473d;

    /* JADX INFO: renamed from: e */
    public String f33474e;

    /* JADX INFO: renamed from: f */
    public boolean f33475f;

    /* JADX INFO: renamed from: g */
    public int f33476g;

    /* JADX INFO: renamed from: h */
    public int f33477h;

    /* JADX INFO: renamed from: i */
    public boolean f33478i;

    /* JADX INFO: renamed from: j */
    public C0685d0<EnumC1675a> f33479j;

    /* JADX INFO: renamed from: nk.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C8770c f33480a = new C8770c();
    }

    /* JADX INFO: renamed from: c */
    public static C8770c m36077c() {
        return a.f33480a;
    }

    /* JADX INFO: renamed from: a */
    public void m36078a() {
        this.f33471b = 0;
        this.f33476g = 0;
        this.f33474e = BuildConfig.FLAVOR;
        this.f33472c = null;
        this.f33475f = true;
        m36098v(-1L);
        m36097u(f33469k);
    }

    /* JADX INFO: renamed from: b */
    public String m36079b() {
        String str = this.f33474e;
        return (str == null || str.equals("null")) ? BuildConfig.FLAVOR : this.f33474e;
    }

    /* JADX INFO: renamed from: d */
    public int m36080d() {
        return this.f33477h;
    }

    /* JADX INFO: renamed from: e */
    public int m36081e() {
        return this.f33471b;
    }

    /* JADX INFO: renamed from: f */
    public int m36082f() {
        return this.f33476g;
    }

    /* JADX INFO: renamed from: g */
    public EnumC1675a m36083g() {
        EnumC1675a enumC1675aMo3592f = this.f33479j.mo3592f();
        return enumC1675aMo3592f != null ? enumC1675aMo3592f : f33469k;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC0676a0<EnumC1675a> m36084h() {
        return this.f33479j;
    }

    /* JADX INFO: renamed from: i */
    public String m36085i() {
        return m36083g().toString();
    }

    /* JADX INFO: renamed from: j */
    public long m36086j() {
        return this.f33470a;
    }

    /* JADX INFO: renamed from: k */
    public String m36087k() {
        String str = this.f33473d;
        return (str == null || str.equals("null")) ? BuildConfig.FLAVOR : this.f33473d;
    }

    /* JADX INFO: renamed from: l */
    public boolean m36088l() {
        return this.f33478i;
    }

    /* JADX INFO: renamed from: m */
    public void m36089m() {
        if (this.f33479j.mo3592f() == null) {
            m36097u(f33469k);
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m36090n() {
        return this.f33475f;
    }

    /* JADX INFO: renamed from: o */
    public void m36091o(String str) {
        this.f33474e = str;
    }

    /* JADX INFO: renamed from: p */
    public void m36092p(boolean z10) {
        this.f33478i = z10;
    }

    /* JADX INFO: renamed from: q */
    public void m36093q(boolean z10) {
        this.f33475f = z10;
    }

    /* JADX INFO: renamed from: r */
    public void m36094r(int i10) {
        this.f33477h = i10;
    }

    /* JADX INFO: renamed from: s */
    public void m36095s(int i10) {
        this.f33471b = i10;
    }

    /* JADX INFO: renamed from: t */
    public void m36096t(int i10) {
        this.f33476g = i10;
    }

    /* JADX INFO: renamed from: u */
    public void m36097u(EnumC1675a enumC1675a) {
        this.f33479j.mo3601o(enumC1675a);
    }

    /* JADX INFO: renamed from: v */
    public void m36098v(long j10) {
        this.f33470a = j10;
        C8772e.f33481a.m36103c(j10);
    }

    /* JADX INFO: renamed from: w */
    public void m36099w(String str) {
        this.f33473d = str;
    }

    public C8770c() {
        this.f33470a = -1L;
        this.f33475f = true;
        this.f33479j = new C0685d0<>();
    }
}

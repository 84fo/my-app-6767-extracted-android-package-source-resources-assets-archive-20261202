package vi;

import android.content.Context;
import cl.C1672g;
import dj.C3862h;
import mv.AbstractC8403i0;
import p311nk.C8770c;
import p340ok.C9721q;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11139f;
import p596yk.InterfaceC13284a;

/* JADX INFO: renamed from: vi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C12109b implements InterfaceC13284a {

    /* JADX INFO: renamed from: a */
    public static String f44207a;

    /* JADX INFO: renamed from: vi.b$a */
    public class a implements InterfaceC11139f<AbstractC8403i0> {
        public a() {
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, Throwable th2) {
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, C11157x<AbstractC8403i0> c11157x) {
            C9721q.m38942b("rbx.jni", "sendSessionReport() success:" + c11157x.m43927g());
        }
    }

    public C12109b(Context context) {
        f44207a = context.getFilesDir().getAbsolutePath();
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: a */
    public String mo46693a() {
        return f44207a;
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: b */
    public void mo46694b(String str, String str2) {
        long j10;
        try {
            j10 = Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            C9721q.m38951k("rbx.jni", "sendSessionReport() could not parse placeId");
            j10 = -1;
        }
        C1672g.m9085d().mo9074a().postSessionReport(j10, str).mo21261L(new a());
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: c */
    public String mo46695c() {
        return Long.toString(C3862h.m19727e().m19735g());
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: d */
    public String mo46696d() {
        return C8770c.m36077c().m36087k();
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: e */
    public String mo46697e() {
        return "2.748.1527";
    }

    @Override // p596yk.InterfaceC13284a
    /* JADX INFO: renamed from: f */
    public void mo46698f(String str, String str2, String str3, long j10) {
        try {
            Long.parseLong(str3);
        } catch (NumberFormatException unused) {
        }
    }
}

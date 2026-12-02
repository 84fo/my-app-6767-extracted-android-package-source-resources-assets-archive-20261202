package p341ol;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p340ok.C9721q;
import p445sw.C11157x;

/* JADX INFO: renamed from: ol.b */
/* JADX INFO: loaded from: classes2.dex */
public class C9736b<T> {

    /* JADX INFO: renamed from: a */
    public final int f36551a;

    /* JADX INFO: renamed from: b */
    public final T f36552b;

    /* JADX INFO: renamed from: c */
    public final C9735a f36553c;

    public C9736b() {
        this.f36551a = 0;
        this.f36552b = null;
        this.f36553c = null;
    }

    /* JADX INFO: renamed from: a */
    public int m39033a() {
        C9735a c9735a = this.f36553c;
        if (c9735a != null) {
            return c9735a.f36546a;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m39034b() {
        int i10 = this.f36551a;
        return i10 >= 200 && i10 < 300;
    }

    public C9736b(C11157x<T> c11157x) throws IllegalAccessException, InvocationTargetException {
        String strM34484h;
        this.f36551a = c11157x.m43924b();
        if (c11157x.m43927g()) {
            this.f36552b = c11157x.m43923a();
            this.f36553c = null;
            return;
        }
        if (c11157x.m43925e() != null) {
            try {
                strM34484h = c11157x.m43925e().m34484h();
                try {
                    C9721q.m38942b("ApiResponse", "Error message: " + strM34484h);
                } catch (IOException unused) {
                    C9721q.m38945e("ApiResponse", "error while parsing response");
                }
            } catch (IOException unused2) {
                strM34484h = null;
            }
        } else {
            strM34484h = null;
        }
        this.f36553c = new C9735a((strM34484h == null || strM34484h.trim().length() == 0) ? c11157x.m43928h() : strM34484h);
        this.f36552b = null;
    }
}

package p445sw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.google.mlkit.common.MlKitException;
import java.util.Objects;
import mv.AbstractC8403i0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import mv.EnumC8395e0;

/* JADX INFO: renamed from: sw.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C11157x<T> {

    /* JADX INFO: renamed from: a */
    public final C8401h0 f41393a;

    /* JADX INFO: renamed from: b */
    public final T f41394b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8403i0 f41395c;

    public C11157x(C8401h0 c8401h0, T t8, AbstractC8403i0 abstractC8403i0) {
        this.f41393a = c8401h0;
        this.f41394b = t8;
        this.f41395c = abstractC8403i0;
    }

    /* JADX INFO: renamed from: c */
    public static <T> C11157x<T> m43919c(int i10, AbstractC8403i0 abstractC8403i0) {
        Objects.requireNonNull(abstractC8403i0, "body == null");
        if (i10 >= 400) {
            return m43920d(abstractC8403i0, new C8401h0.a().m34457b(new C11150q.c(abstractC8403i0.getF31986d(), abstractC8403i0.getF31987e())).m34461f(i10).m34467l("Response.error()").m34470o(EnumC8395e0.HTTP_1_1).m34472q(new C8397f0.a().m34402t("http://localhost/").m34384b()).m34458c());
        }
        throw new IllegalArgumentException("code < 400: " + i10);
    }

    /* JADX INFO: renamed from: d */
    public static <T> C11157x<T> m43920d(AbstractC8403i0 abstractC8403i0, C8401h0 c8401h0) {
        Objects.requireNonNull(abstractC8403i0, "body == null");
        Objects.requireNonNull(c8401h0, "rawResponse == null");
        if (c8401h0.getIsSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new C11157x<>(c8401h0, null, abstractC8403i0);
    }

    /* JADX INFO: renamed from: i */
    public static <T> C11157x<T> m43921i(T t8) {
        return m43922j(t8, new C8401h0.a().m34461f(MlKitException.CODE_SCANNER_UNAVAILABLE).m34467l(Payload.RESPONSE_OK).m34470o(EnumC8395e0.HTTP_1_1).m34472q(new C8397f0.a().m34402t("http://localhost/").m34384b()).m34458c());
    }

    /* JADX INFO: renamed from: j */
    public static <T> C11157x<T> m43922j(T t8, C8401h0 c8401h0) {
        Objects.requireNonNull(c8401h0, "rawResponse == null");
        if (c8401h0.getIsSuccessful()) {
            return new C11157x<>(c8401h0, t8, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* JADX INFO: renamed from: a */
    public T m43923a() {
        return this.f41394b;
    }

    /* JADX INFO: renamed from: b */
    public int m43924b() {
        return this.f41393a.getCode();
    }

    /* JADX INFO: renamed from: e */
    public AbstractC8403i0 m43925e() {
        return this.f41395c;
    }

    /* JADX INFO: renamed from: f */
    public C8422y m43926f() {
        return this.f41393a.getHeaders();
    }

    /* JADX INFO: renamed from: g */
    public boolean m43927g() {
        return this.f41393a.getIsSuccessful();
    }

    /* JADX INFO: renamed from: h */
    public String m43928h() {
        return this.f41393a.getMessage();
    }

    public String toString() {
        return this.f41393a.toString();
    }
}

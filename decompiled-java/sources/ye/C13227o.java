package ye;

import cf.C1602f0;
import cf.C1606h0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import java.security.GeneralSecurityException;
import re.C10695j;
import re.InterfaceC10698m;
import re.InterfaceC10710y;

/* JADX INFO: renamed from: ye.o */
/* JADX INFO: loaded from: classes2.dex */
public class C13227o<P> implements InterfaceC10698m<P> {

    /* JADX INFO: renamed from: a */
    public final String f48470a;

    /* JADX INFO: renamed from: b */
    public final Class<P> f48471b;

    /* JADX INFO: renamed from: c */
    public final C1602f0.c f48472c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2766a1<? extends InterfaceC2819s0> f48473d;

    /* JADX INFO: renamed from: ye.o$a */
    public static class a<P> extends C13227o<P> implements InterfaceC10710y<P> {
        public a(String str, Class<P> cls, InterfaceC2766a1<? extends InterfaceC2819s0> interfaceC2766a1) {
            super(str, cls, C1602f0.c.ASYMMETRIC_PRIVATE, interfaceC2766a1);
        }
    }

    public C13227o(String str, Class<P> cls, C1602f0.c cVar, InterfaceC2766a1<? extends InterfaceC2819s0> interfaceC2766a1) {
        this.f48473d = interfaceC2766a1;
        this.f48470a = str;
        this.f48471b = cls;
        this.f48472c = cVar;
    }

    /* JADX INFO: renamed from: e */
    public static <P> InterfaceC10698m<P> m50592e(String str, Class<P> cls, C1602f0.c cVar, InterfaceC2766a1<? extends InterfaceC2819s0> interfaceC2766a1) {
        return new C13227o(str, cls, cVar, interfaceC2766a1);
    }

    /* JADX INFO: renamed from: f */
    public static <P> InterfaceC10710y<P> m50593f(String str, Class<P> cls, InterfaceC2766a1<? extends InterfaceC2819s0> interfaceC2766a1) {
        return new a(str, cls, interfaceC2766a1);
    }

    @Override // re.InterfaceC10698m
    /* JADX INFO: renamed from: a */
    public final Class<P> mo42127a() {
        return this.f48471b;
    }

    @Override // re.InterfaceC10698m
    /* JADX INFO: renamed from: b */
    public final C1602f0 mo42128b(AbstractC2785h abstractC2785h) {
        C13222l0 c13222l0 = (C13222l0) C13206d0.m50412c().m50423n(C13240w.m50646f().m50649c(C13206d0.m50412c().m50417h(C13224m0.m50580b(C1606h0.m8544h0().m8554F(this.f48470a).m8555G(abstractC2785h).m8553D(EnumC1622p0.RAW).build())), null), C13222l0.class, C10695j.m42114a());
        return C1602f0.m8507h0().m8515F(c13222l0.m50574f()).m8516G(c13222l0.m50575g()).m8514D(c13222l0.m50572d()).build();
    }

    @Override // re.InterfaceC10698m
    /* JADX INFO: renamed from: c */
    public final String mo42129c() {
        return this.f48470a;
    }

    @Override // re.InterfaceC10698m
    /* JADX INFO: renamed from: d */
    public P mo42130d(AbstractC2785h abstractC2785h) throws GeneralSecurityException {
        return (P) C13200a0.m50400c().m50402b(C13206d0.m50412c().m50415f(C13222l0.m50569b(this.f48470a, abstractC2785h, this.f48472c, EnumC1622p0.RAW, null), C10695j.m42114a()), this.f48471b);
    }
}

package p079dl;

import cl.C1672g;
import java.util.concurrent.TimeUnit;
import mv.C8393d0;
import mv.InterfaceC8412o;
import p088dw.C3953a;
import p134fl.C5241a;
import p134fl.C5242b;
import p340ok.C9721q;

/* JADX INFO: renamed from: dl.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3866c implements InterfaceC3869f {

    /* JADX INFO: renamed from: a */
    public InterfaceC8412o f16227a;

    /* JADX INFO: renamed from: b */
    public int f16228b;

    /* JADX INFO: renamed from: c */
    public int f16229c;

    /* JADX INFO: renamed from: d */
    public String f16230d;

    /* JADX INFO: renamed from: dl.c$a */
    public class a implements C3953a.c {
        public a() {
        }

        @Override // p088dw.C3953a.c
        /* JADX INFO: renamed from: a */
        public void mo19753a(String str) {
            C9721q.m38942b("rbx.http", str);
        }
    }

    public C3866c() {
        this(null);
    }

    @Override // p079dl.InterfaceC3869f
    /* JADX INFO: renamed from: a */
    public C8393d0 mo19752a() {
        C3953a c3953a = new C3953a(new a());
        c3953a.m20130e(C3953a.b.BODY);
        C8393d0.a aVar = new C8393d0.a();
        aVar.m34335a(c3953a);
        String str = this.f16230d;
        if (str != null) {
            aVar.m34336b(new C5241a(str));
        }
        aVar.m34336b(new C5242b());
        long j10 = this.f16228b;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m34340f(j10, timeUnit);
        aVar.m34331T(this.f16229c, timeUnit);
        InterfaceC8412o interfaceC8412oM19806e = this.f16227a;
        if (interfaceC8412oM19806e == null) {
            interfaceC8412oM19806e = C3873j.m19806e();
        }
        aVar.m34342h(interfaceC8412oM19806e);
        aVar.m34346l(false);
        return aVar.m34337c();
    }

    public C3866c(InterfaceC8412o interfaceC8412o) {
        this(interfaceC8412o, 30, 30, C1672g.m9086e());
    }

    public C3866c(InterfaceC8412o interfaceC8412o, int i10, int i11, String str) {
        this.f16227a = interfaceC8412o;
        this.f16228b = i10;
        this.f16229c = i11;
        this.f16230d = str;
    }
}

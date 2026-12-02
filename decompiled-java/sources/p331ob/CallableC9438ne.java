package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ne */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9438ne implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9570ve f35730b;

    public CallableC9438ne(C9570ve c9570ve, C9338hf c9338hf) {
        this.f35729a = c9338hf;
        Objects.requireNonNull(c9570ve);
        this.f35730b = c9570ve;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C9338hf c9338hf = this.f35729a;
        String str = (String) C9177s.m37507l(c9338hf.f35475f);
        C9570ve c9570ve = this.f35730b;
        C9564v8 c9564v8M38354g = c9570ve.m38354g(str);
        EnumC9548u8 enumC9548u8 = EnumC9548u8.ANALYTICS_STORAGE;
        if (c9564v8M38354g.m38232o(enumC9548u8) && C9564v8.m38220f(c9338hf.f35493x, 100).m38232o(enumC9548u8)) {
            return c9570ve.m38371o0(c9338hf).m37918p0();
        }
        c9570ve.mo38001a().m37629w().m38561a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}

package p331ob;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ob.le */
/* JADX INFO: loaded from: classes.dex */
public final class C9404le implements InterfaceC9261d6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35653a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9618ye f35654b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9570ve f35655c;

    public C9404le(C9570ve c9570ve, String str, C9618ye c9618ye) {
        this.f35653a = str;
        this.f35654b = c9618ye;
        Objects.requireNonNull(c9570ve);
        this.f35655c = c9570ve;
    }

    @Override // p331ob.InterfaceC9261d6
    /* JADX INFO: renamed from: a */
    public final void mo37700a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.f35655c.m38384v(this.f35653a, i10, th2, bArr, this.f35654b);
    }
}

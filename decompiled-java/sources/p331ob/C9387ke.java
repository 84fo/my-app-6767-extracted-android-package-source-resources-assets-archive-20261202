package p331ob;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ob.ke */
/* JADX INFO: loaded from: classes.dex */
public final class C9387ke implements InterfaceC9261d6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f35595b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9570ve f35596c;

    public C9387ke(C9570ve c9570ve, String str, List list) {
        this.f35594a = str;
        this.f35595b = list;
        Objects.requireNonNull(c9570ve);
        this.f35596c = c9570ve;
    }

    @Override // p331ob.InterfaceC9261d6
    /* JADX INFO: renamed from: a */
    public final void mo37700a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.f35596c.m38309A(true, i10, th2, bArr, this.f35594a, this.f35595b);
    }
}

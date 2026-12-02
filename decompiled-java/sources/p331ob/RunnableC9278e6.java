package p331ob;

import java.util.Map;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.e6 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9278e6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9261d6 f35281a;

    /* JADX INFO: renamed from: b */
    public final int f35282b;

    /* JADX INFO: renamed from: c */
    public final Throwable f35283c;

    /* JADX INFO: renamed from: d */
    public final byte[] f35284d;

    /* JADX INFO: renamed from: e */
    public final String f35285e;

    /* JADX INFO: renamed from: f */
    public final Map f35286f;

    public /* synthetic */ RunnableC9278e6(String str, InterfaceC9261d6 interfaceC9261d6, int i10, Throwable th2, byte[] bArr, Map map, byte[] bArr2) {
        C9177s.m37507l(interfaceC9261d6);
        this.f35281a = interfaceC9261d6;
        this.f35282b = i10;
        this.f35283c = th2;
        this.f35284d = bArr;
        this.f35285e = str;
        this.f35286f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35281a.mo37700a(this.f35285e, this.f35282b, this.f35283c, this.f35284d, this.f35286f);
    }
}

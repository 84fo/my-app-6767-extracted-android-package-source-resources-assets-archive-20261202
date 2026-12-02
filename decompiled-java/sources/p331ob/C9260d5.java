package p331ob;

/* JADX INFO: renamed from: ob.d5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9260d5 {

    /* JADX INFO: renamed from: g */
    public static final Object f35116g = new Object();

    /* JADX INFO: renamed from: a */
    public final String f35117a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9458p0 f35118b;

    /* JADX INFO: renamed from: c */
    public final Object f35119c;

    /* JADX INFO: renamed from: d */
    public final Object f35120d = new Object();

    /* JADX INFO: renamed from: e */
    public volatile Object f35121e = null;

    /* JADX INFO: renamed from: f */
    public volatile Object f35122f = null;

    public /* synthetic */ C9260d5(String str, Object obj, Object obj2, InterfaceC9458p0 interfaceC9458p0, byte[] bArr) {
        this.f35117a = str;
        this.f35119c = obj;
        this.f35118b = interfaceC9458p0;
    }

    /* JADX INFO: renamed from: a */
    public final String m37698a() {
        return this.f35117a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m37699b(Object obj) {
        synchronized (this.f35120d) {
        }
        if (obj != null) {
            return obj;
        }
        if (C9592x4.f36133a == null) {
            return this.f35119c;
        }
        synchronized (f35116g) {
            try {
                if (C9288f.m37717a()) {
                    return this.f35122f == null ? this.f35119c : this.f35122f;
                }
                try {
                    for (C9260d5 c9260d5 : C9277e5.f35217a) {
                        if (C9288f.m37717a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC9458p0 interfaceC9458p0 = c9260d5.f35118b;
                            if (interfaceC9458p0 != null) {
                                objZza = interfaceC9458p0.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f35116g) {
                            c9260d5.f35122f = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC9458p0 interfaceC9458p1 = this.f35118b;
                if (interfaceC9458p1 != null) {
                    try {
                        return interfaceC9458p1.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f35119c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

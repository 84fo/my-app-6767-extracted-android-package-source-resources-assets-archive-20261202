package p559xe;

import android.content.Context;
import android.preference.PreferenceManager;
import android.util.Log;
import cf.C1606h0;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import p131ff.C5204p;
import re.C10679b;
import re.C10692h0;
import re.C10695j;
import re.C10700o;
import re.C10701p;
import re.C10702q;
import re.C10707v;
import re.InterfaceC10677a;
import re.InterfaceC10704s;

/* JADX INFO: renamed from: xe.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12834a {

    /* JADX INFO: renamed from: d */
    public static final Object f47067d = new Object();

    /* JADX INFO: renamed from: e */
    public static final String f47068e = "a";

    /* JADX INFO: renamed from: a */
    public final InterfaceC10704s f47069a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10677a f47070b;

    /* JADX INFO: renamed from: c */
    public C10702q f47071c;

    /* JADX INFO: renamed from: xe.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Context f47072a = null;

        /* JADX INFO: renamed from: b */
        public String f47073b = null;

        /* JADX INFO: renamed from: c */
        public String f47074c = null;

        /* JADX INFO: renamed from: d */
        public String f47075d = null;

        /* JADX INFO: renamed from: e */
        public InterfaceC10677a f47076e = null;

        /* JADX INFO: renamed from: f */
        public boolean f47077f = true;

        /* JADX INFO: renamed from: g */
        public C10700o f47078g = null;

        /* JADX INFO: renamed from: h */
        public C1606h0 f47079h = null;

        /* JADX INFO: renamed from: i */
        public C10702q f47080i;

        /* JADX INFO: renamed from: h */
        public static byte[] m49138h(Context context, String str, String str2) throws CharConversionException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return C5204p.m24195a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        /* JADX INFO: renamed from: f */
        public synchronized C12834a m49139f() {
            C12834a c12834a;
            try {
                if (this.f47073b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                C1606h0 c1606h0 = this.f47079h;
                if (c1606h0 != null && this.f47078g == null) {
                    this.f47078g = C10700o.m42131a(C10692h0.m42107a(c1606h0.m13732n()));
                }
                synchronized (C12834a.f47067d) {
                    try {
                        byte[] bArrM49138h = m49138h(this.f47072a, this.f47073b, this.f47074c);
                        if (bArrM49138h == null) {
                            if (this.f47075d != null) {
                                this.f47076e = m49143k();
                            }
                            this.f47080i = m49140g();
                        } else if (this.f47075d == null || !C12834a.m49130f()) {
                            this.f47080i = m49141i(bArrM49138h);
                        } else {
                            this.f47080i = m49142j(bArrM49138h);
                        }
                        c12834a = new C12834a(this);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
            return c12834a;
        }

        /* JADX INFO: renamed from: g */
        public final C10702q m49140g() throws GeneralSecurityException {
            C10700o c10700o = this.f47078g;
            if (c10700o == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            C10701p c10701pM42147k = C10701p.m42147k(c10700o);
            C12834a.m49131g(c10701pM42147k, new C12838e(this.f47072a, this.f47073b, this.f47074c), this.f47076e);
            return C10702q.m42187b(c10701pM42147k);
        }

        /* JADX INFO: renamed from: i */
        public final C10702q m49141i(byte[] bArr) {
            return C10702q.m42187b(C10707v.m42193b(C10679b.m42088b(bArr), C10695j.m42114a()));
        }

        /* JADX INFO: renamed from: j */
        public final C10702q m49142j(byte[] bArr) {
            try {
                this.f47076e = new C12837d().mo42190b(this.f47075d);
                try {
                    return C10702q.m42187b(C10707v.m42192a(C10679b.m42088b(bArr), this.f47076e, new byte[0]));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return m49141i(bArr);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    C10702q c10702qM49141i = m49141i(bArr);
                    Log.w(C12834a.f47068e, "cannot use Android Keystore, it'll be disabled", e11);
                    return c10702qM49141i;
                } catch (IOException unused2) {
                    throw e11;
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public final InterfaceC10677a m49143k() throws KeyStoreException {
            if (!C12834a.m49130f()) {
                Log.w(C12834a.f47068e, "Android Keystore requires at least Android M");
                return null;
            }
            C12837d c12837d = new C12837d();
            try {
                boolean zM49155d = C12837d.m49155d(this.f47075d);
                try {
                    return c12837d.mo42190b(this.f47075d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (!zM49155d) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f47075d), e10);
                    }
                    Log.w(C12834a.f47068e, "cannot use Android Keystore, it'll be disabled", e10);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                Log.w(C12834a.f47068e, "cannot use Android Keystore, it'll be disabled", e11);
                return null;
            }
        }

        /* JADX INFO: renamed from: l */
        public b m49144l(C10700o c10700o) {
            this.f47078g = c10700o;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m49145m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f47077f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f47075d = str;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m49146n(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f47072a = context;
            this.f47073b = str;
            this.f47074c = str2;
            return this;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m49130f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static void m49131g(C10701p c10701p, InterfaceC10704s interfaceC10704s, InterfaceC10677a interfaceC10677a) throws GeneralSecurityException {
        try {
            if (interfaceC10677a != null) {
                C10707v.m42194c(c10701p, interfaceC10704s, interfaceC10677a, new byte[0]);
            } else {
                C10707v.m42195d(c10701p, interfaceC10704s, C10695j.m42114a());
            }
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized C10701p m49132e() {
        return this.f47071c.m42188a();
    }

    public C12834a(b bVar) {
        this.f47069a = new C12838e(bVar.f47072a, bVar.f47073b, bVar.f47074c);
        this.f47070b = bVar.f47076e;
        this.f47071c = bVar.f47080i;
    }
}

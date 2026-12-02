package com.roblox.client.startup;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import mv.AbstractC8403i0;
import mv.C8390c;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.EnumC8395e0;
import mv.InterfaceC8394e;
import mv.InterfaceC8406k;
import ni.C8726a;
import ni.C8727b;
import org.json.JSONException;
import org.json.JSONObject;
import p200ik.C6532d0;
import p200ik.C6609x;
import p200ik.EnumC6586q2;
import p294mi.C8067b;
import p294mi.C8079n;
import p331ob.C9634ze;
import p340ok.C9721q;
import p354p1.C9880t;
import pe.C9995e0;

/* JADX INFO: renamed from: com.roblox.client.startup.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3055b {

    /* JADX INFO: renamed from: b */
    public static C8390c f12323b;

    /* JADX INFO: renamed from: c */
    public static X509TrustManager f12324c;

    /* JADX INFO: renamed from: d */
    public static SSLSocketFactory f12325d;

    /* JADX INFO: renamed from: e */
    public static boolean f12326e;

    /* JADX INFO: renamed from: j */
    public static C8393d0 f12331j;

    /* JADX INFO: renamed from: a */
    public static final C6532d0 f12322a = new C6532d0();

    /* JADX INFO: renamed from: f */
    public static final Object f12327f = new Object();

    /* JADX INFO: renamed from: g */
    public static final Object f12328g = new Object();

    /* JADX INFO: renamed from: h */
    public static final Object f12329h = new Object();

    /* JADX INFO: renamed from: i */
    public static boolean f12330i = false;

    /* JADX INFO: renamed from: k */
    public static final AtomicReference<String> f12332k = new AtomicReference<>(null);

    /* JADX INFO: renamed from: l */
    public static final C9995e0<Boolean> f12333l = C9995e0.m40010H();

    /* JADX INFO: renamed from: m */
    public static final a f12334m = new a();

    /* JADX INFO: renamed from: com.roblox.client.startup.b$a */
    public static class a extends C6532d0 {

        /* JADX INFO: renamed from: c */
        public static final Set<String> f12335c = C9634ze.m38567a(new Object[]{"dnsStart", "dnsEnd", "connectStart", "secureConnectStart", "secureConnectEnd", "connectEnd"});

        @Override // mv.AbstractC8416s
        public void connectFailed(@NonNull InterfaceC8394e interfaceC8394e, @NonNull InetSocketAddress inetSocketAddress, @NonNull Proxy proxy, EnumC8395e0 enumC8395e0, @NonNull IOException iOException) {
            C3055b.f12333l.mo39975D(Boolean.FALSE);
        }

        @Override // p200ik.C6532d0, mv.AbstractC8416s
        public void connectionAcquired(@NonNull InterfaceC8394e interfaceC8394e, @NonNull InterfaceC8406k interfaceC8406k) {
            if (interfaceC8406k.getProtocol() == EnumC8395e0.HTTP_2) {
                C3055b.f12333l.mo39975D(Boolean.TRUE);
            }
        }

        @Override // p200ik.C6532d0, mv.AbstractC8416s
        public void connectionReleased(@NonNull InterfaceC8394e interfaceC8394e, @NonNull InterfaceC8406k interfaceC8406k) {
            C3055b.f12333l.mo39975D(Boolean.TRUE);
        }

        @Override // p200ik.C6532d0
        /* JADX INFO: renamed from: k */
        public void mo16125k(Pair<String, Long> pair) {
            if (f12335c.contains(pair.first)) {
                super.mo16125k(pair);
            }
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m16112b(Context context) {
        X509TrustManager x509TrustManager;
        C8390c c8390cM16117g = m16117g(context);
        m16120j();
        C8393d0.a aVarM34275A = m16118h().m34275A();
        C6532d0 c6532d0 = f12322a;
        C8393d0.a aVarM34338d = aVarM34275A.m34345k(c6532d0).m34338d(c8390cM16117g);
        m16116f(aVarM34338d);
        SSLSocketFactory sSLSocketFactory = f12325d;
        if (sSLSocketFactory != null && (x509TrustManager = f12324c) != null) {
            aVarM34338d.m34333V(sSLSocketFactory, x509TrustManager);
        }
        C8393d0 c8393d0M34337c = aVarM34338d.m34337c();
        m16124n();
        b bVarM16121k = m16121k(c8393d0M34337c);
        c6532d0.m27880j();
        m16115e();
        return bVarM16121k;
    }

    /* JADX INFO: renamed from: c */
    public static String m16113c(C8401h0 c8401h0) {
        AbstractC8403i0 body;
        return (c8401h0 == null || (body = c8401h0.getBody()) == null) ? BuildConfig.FLAVOR : body.m34484h();
    }

    /* JADX INFO: renamed from: d */
    public static C8397f0 m16114d(String str) {
        C8397f0.a aVarM34402t = new C8397f0.a().m34402t(str);
        aVarM34402t.m34383a("Pragma", "akamai-x-cache-on");
        return aVarM34402t.m34384b();
    }

    /* JADX INFO: renamed from: e */
    public static void m16115e() {
        synchronized (f12329h) {
            f12325d = null;
            f12324c = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m16116f(C8393d0.a aVar) {
        f12330i = false;
        if (C6609x.m28003m().m28011H(EnumC6586q2.ZSTD)) {
            aVar.m34335a(new C8727b());
            aVar.m34335a(new C8726a());
            f12330i = true;
        }
        aVar.m34344j(C8079n.m32895d());
    }

    /* JADX INFO: renamed from: g */
    public static C8390c m16117g(Context context) {
        C8390c c8390c;
        synchronized (f12327f) {
            try {
                if (f12323b == null) {
                    f12323b = new C8390c(context.getCacheDir(), 2097152L);
                }
                c8390c = f12323b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8390c;
    }

    /* JADX INFO: renamed from: h */
    public static C8393d0 m16118h() {
        X509TrustManager x509TrustManager;
        synchronized (f12328g) {
            try {
                if (f12331j == null) {
                    a aVar = f12334m;
                    aVar.m27879i();
                    C8393d0.a aVarM34345k = new C8393d0.a().m34345k(aVar);
                    aVarM34345k.m34344j(C8079n.m32895d());
                    SSLSocketFactory sSLSocketFactory = f12325d;
                    if (sSLSocketFactory != null && (x509TrustManager = f12324c) != null) {
                        aVarM34345k.m34333V(sSLSocketFactory, x509TrustManager);
                    }
                    f12331j = aVarM34345k.m34337c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f12331j;
    }

    /* JADX INFO: renamed from: i */
    public static String m16119i() {
        AtomicReference<String> atomicReference = f12332k;
        C9880t.m39450a(atomicReference, null, C1250b1.m6780d(false));
        return atomicReference.get();
    }

    /* JADX INFO: renamed from: j */
    public static void m16120j() {
        synchronized (f12329h) {
            try {
                try {
                    if (!f12326e && (f12325d == null || f12324c == null)) {
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        trustManagerFactory.init((KeyStore) null);
                        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                        for (TrustManager trustManager : trustManagers) {
                            if (trustManagers[0] instanceof X509TrustManager) {
                                f12324c = (X509TrustManager) trustManager;
                                break;
                            }
                        }
                        if (f12324c == null) {
                            throw new IllegalStateException("Could not find X509TrustManager in TrustManagerFactory");
                        }
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, new TrustManager[]{f12324c}, null);
                        f12325d = sSLContext.getSocketFactory();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IllegalStateException e10) {
                e = e10;
                C9721q.m38946f("ClientSettingsRequest", "Error initializing the SSL Socket Factory: " + e.getLocalizedMessage(), e);
                f12326e = true;
                f12325d = null;
                f12324c = null;
            } catch (KeyManagementException e11) {
                e = e11;
                C9721q.m38946f("ClientSettingsRequest", "Error initializing the SSL Socket Factory: " + e.getLocalizedMessage(), e);
                f12326e = true;
                f12325d = null;
                f12324c = null;
            } catch (KeyStoreException e12) {
                e = e12;
                C9721q.m38946f("ClientSettingsRequest", "Error initializing the SSL Socket Factory: " + e.getLocalizedMessage(), e);
                f12326e = true;
                f12325d = null;
                f12324c = null;
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                C9721q.m38946f("ClientSettingsRequest", "Error initializing the SSL Socket Factory: " + e.getLocalizedMessage(), e);
                f12326e = true;
                f12325d = null;
                f12324c = null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static b m16121k(C8393d0 c8393d0) {
        b bVar;
        try {
            try {
                C8401h0 c8401h0M16123m = m16123m(c8393d0.mo34289a(m16114d(C1250b1.m6780d(f12330i))).mo34365j());
                try {
                    if (!f12330i || (c8401h0M16123m != null && c8401h0M16123m.getIsSuccessful())) {
                        bVar = new b(m16113c(c8401h0M16123m), c8401h0M16123m.m34447m("X-Signature-Ed25519", BuildConfig.FLAVOR));
                        c8401h0M16123m.close();
                        C8067b.m32865b().m32867c();
                        return bVar;
                    }
                    f12322a.m27879i();
                    C8401h0 c8401h0M16123m2 = m16123m(c8393d0.mo34289a(m16114d(C1250b1.m6780d(false))).mo34365j());
                    try {
                        b bVar2 = new b(m16113c(c8401h0M16123m2), c8401h0M16123m2.m34447m("X-Signature-Ed25519", BuildConfig.FLAVOR));
                        c8401h0M16123m2.close();
                        if (c8401h0M16123m != null) {
                            c8401h0M16123m.close();
                        }
                        C8067b.m32865b().m32867c();
                        return bVar2;
                    } catch (Throwable th2) {
                        if (c8401h0M16123m2 != null) {
                            try {
                                c8401h0M16123m2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (c8401h0M16123m != null) {
                        try {
                            c8401h0M16123m.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                C8067b.m32865b().m32867c();
                throw th6;
            }
        } catch (IOException unused) {
            bVar = new b(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m16122l() {
        C9721q.m38948h("ClientSettingsRequest", "Pre-warm connection failed");
        f12333l.mo39975D(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: m */
    public static C8401h0 m16123m(C8401h0 c8401h0) {
        if (c8401h0 == null) {
            return null;
        }
        if (c8401h0.getCacheResponse() != null && c8401h0.getNetworkResponse() != null && c8401h0.getNetworkResponse().getCode() == 304) {
            f12322a.m27871a();
        } else if (c8401h0.getCacheResponse() != null && c8401h0.getNetworkResponse() == null) {
            f12322a.m27872b();
        } else if (c8401h0.getNetworkResponse() != null && c8401h0.getIsSuccessful()) {
            f12322a.m27873c();
        }
        String strM34446k = c8401h0.m34446k("Content-Encoding");
        if ("dcz".equals(strM34446k)) {
            f12322a.m27881l();
        } else if ("zst".equals(strM34446k)) {
            f12322a.m27882m();
        }
        if (c8401h0.getNetworkResponse() != null) {
            String strM34446k2 = c8401h0.getNetworkResponse().m34446k("X-Cache");
            if (!TextUtils.isEmpty(strM34446k2)) {
                String lowerCase = strM34446k2.toLowerCase();
                if (lowerCase.startsWith("tcp_hit") || lowerCase.startsWith("tcp_ims_hit") || lowerCase.startsWith("tcm_mem_hit") || lowerCase.startsWith("hit from cloudfront")) {
                    f12322a.m27875e();
                } else if (lowerCase.startsWith("tcp_refresh_hit") || lowerCase.startsWith("refreshhit from cloudfront")) {
                    f12322a.m27877g();
                } else if (lowerCase.startsWith("tcp_miss") || lowerCase.startsWith("tcp_refresh_miss") || lowerCase.startsWith("miss from cloudfront")) {
                    f12322a.m27876f();
                }
                if (lowerCase.contains("cloudfront")) {
                    f12322a.m27878h();
                    return c8401h0;
                }
                if (lowerCase.startsWith("tcp")) {
                    f12322a.m27874d();
                }
            }
        }
        return c8401h0;
    }

    /* JADX INFO: renamed from: n */
    public static void m16124n() {
        try {
            try {
                String str = f12332k.get();
                if (str != null && str.startsWith(C1250b1.m6777c())) {
                    C6532d0 c6532d0 = f12322a;
                    c6532d0.m27883n();
                    if (f12333l.get(2147483647L, TimeUnit.MILLISECONDS).booleanValue()) {
                        LoggingProtocol.m16518k("tlsPreWarmSuccess");
                        f12334m.m27880j();
                    }
                    c6532d0.m27884o();
                    return;
                }
                C9721q.m38948h("ClientSettingsRequest", "Not waiting for connection, as flag URL has changed: " + C1250b1.m6777c());
            } catch (Throwable th2) {
                f12322a.m27884o();
                throw th2;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C9721q.m38951k("ClientSettingsRequest", "Timed out waiting to establish connection: " + e10);
        }
        f12322a.m27884o();
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f12336a;

        /* JADX INFO: renamed from: b */
        public JSONObject f12337b;

        /* JADX INFO: renamed from: c */
        public final String f12338c;

        /* JADX INFO: renamed from: d */
        public final long f12339d;

        public b(String str, String str2, long j10) {
            this.f12336a = str;
            this.f12338c = str2;
            this.f12339d = j10;
        }

        /* JADX INFO: renamed from: a */
        public static JSONObject m16126a(String str) {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                C9721q.m38951k("ClientSettingsRequest", "can't parse flag json.");
                jSONObject = null;
            }
            if (jSONObject == null || !jSONObject.has("applicationSettings")) {
                return null;
            }
            return jSONObject.optJSONObject("applicationSettings");
        }

        /* JADX INFO: renamed from: b */
        public long m16127b() {
            return this.f12339d;
        }

        /* JADX INFO: renamed from: c */
        public JSONObject m16128c() {
            if (this.f12337b == null) {
                this.f12337b = m16126a(m16129d());
            }
            return this.f12337b;
        }

        /* JADX INFO: renamed from: d */
        public String m16129d() {
            return this.f12336a;
        }

        /* JADX INFO: renamed from: e */
        public String m16130e() {
            return this.f12338c;
        }

        public b(String str, String str2) {
            this(str, str2, 0L);
        }
    }
}

package p009a8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p028b8.AbstractC1126a;
import p028b8.AbstractC1135j;
import p028b8.AbstractC1136k;
import p028b8.AbstractC1137l;
import p028b8.AbstractC1138m;
import p028b8.AbstractC1139n;
import p028b8.AbstractC1140o;
import p028b8.EnumC1141p;
import p044c8.AbstractC1503i;
import p044c8.C1502h;
import p070d8.AbstractC3592f;
import p070d8.AbstractC3593g;
import p070d8.InterfaceC3599m;
import p152g8.C5768a;
import p167h8.C6140b;
import p167h8.InterfaceC6139a;
import p167h8.InterfaceC6141c;
import p290m8.InterfaceC7899a;
import p615z7.C13745c;
import tf.C11369c;
import tf.InterfaceC11367a;

/* JADX INFO: renamed from: a8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0111d implements InterfaceC3599m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11367a f385a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f386b;

    /* JADX INFO: renamed from: c */
    public final Context f387c;

    /* JADX INFO: renamed from: d */
    public final URL f388d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7899a f389e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7899a f390f;

    /* JADX INFO: renamed from: g */
    public final int f391g;

    /* JADX INFO: renamed from: a8.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final URL f392a;

        /* JADX INFO: renamed from: b */
        public final AbstractC1135j f393b;

        /* JADX INFO: renamed from: c */
        public final String f394c;

        public a(URL url, AbstractC1135j abstractC1135j, String str) {
            this.f392a = url;
            this.f393b = abstractC1135j;
            this.f394c = str;
        }

        /* JADX INFO: renamed from: a */
        public a m333a(URL url) {
            return new a(url, this.f393b, this.f394c);
        }
    }

    /* JADX INFO: renamed from: a8.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f395a;

        /* JADX INFO: renamed from: b */
        public final URL f396b;

        /* JADX INFO: renamed from: c */
        public final long f397c;

        public b(int i10, URL url, long j10) {
            this.f395a = i10;
            this.f396b = url;
            this.f397c = j10;
        }
    }

    public C0111d(Context context, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, int i10) {
        this.f385a = AbstractC1135j.m6405b();
        this.f387c = context;
        this.f386b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f388d = m328m(C0108a.f376c);
        this.f389e = interfaceC7899a2;
        this.f390f = interfaceC7899a;
        this.f391g = i10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ a m321d(a aVar, b bVar) {
        URL url = bVar.f396b;
        if (url == null) {
            return null;
        }
        C5768a.m25949a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.m333a(bVar.f396b);
    }

    /* JADX INFO: renamed from: f */
    public static int m322f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return AbstractC1140o.b.UNKNOWN_MOBILE_SUBTYPE.m6417b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return AbstractC1140o.b.COMBINED.m6417b();
        }
        if (AbstractC1140o.b.m6416a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static int m323g(NetworkInfo networkInfo) {
        return networkInfo == null ? AbstractC1140o.c.NONE.m6419b() : networkInfo.getType();
    }

    /* JADX INFO: renamed from: h */
    public static int m324h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            C5768a.m25951c("CctTransportBackend", "Unable to find version code for package", e10);
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    public static TelephonyManager m325j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: k */
    public static long m326k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: renamed from: l */
    public static InputStream m327l(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: m */
    public static URL m328m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Invalid url: " + str, e10);
        }
    }

    @Override // p070d8.InterfaceC3599m
    /* JADX INFO: renamed from: a */
    public AbstractC3593g mo329a(AbstractC3592f abstractC3592f) {
        AbstractC1135j abstractC1135jM332i = m332i(abstractC3592f);
        URL urlM328m = this.f388d;
        String strM317d = null;
        if (abstractC3592f.mo19074c() != null) {
            try {
                C0108a c0108aM314c = C0108a.m314c(abstractC3592f.mo19074c());
                strM317d = c0108aM314c.m317d() != null ? c0108aM314c.m317d() : null;
                if (c0108aM314c.m318e() != null) {
                    urlM328m = m328m(c0108aM314c.m318e());
                }
            } catch (IllegalArgumentException unused) {
                return AbstractC3593g.m19086a();
            }
        }
        try {
            b bVar = (b) C6140b.m26709a(5, new a(urlM328m, abstractC1135jM332i, strM317d), new InterfaceC6139a() { // from class: a8.b
                @Override // p167h8.InterfaceC6139a
                public final Object apply(Object obj) {
                    return this.f384a.m331e((C0111d.a) obj);
                }
            }, new InterfaceC6141c() { // from class: a8.c
                @Override // p167h8.InterfaceC6141c
                /* JADX INFO: renamed from: a */
                public final Object mo319a(Object obj, Object obj2) {
                    return C0111d.m321d((C0111d.a) obj, (C0111d.b) obj2);
                }
            });
            int i10 = bVar.f395a;
            if (i10 == 200) {
                return AbstractC3593g.m19088e(bVar.f397c);
            }
            if (i10 < 500 && i10 != 404) {
                return i10 == 400 ? AbstractC3593g.m19087d() : AbstractC3593g.m19086a();
            }
            return AbstractC3593g.m19089f();
        } catch (IOException e10) {
            C5768a.m25951c("CctTransportBackend", "Could not make request to the backend", e10);
            return AbstractC3593g.m19089f();
        }
    }

    @Override // p070d8.InterfaceC3599m
    /* JADX INFO: renamed from: b */
    public AbstractC1503i mo330b(AbstractC1503i abstractC1503i) {
        NetworkInfo activeNetworkInfo = this.f386b.getActiveNetworkInfo();
        return abstractC1503i.m8206l().m8207a("sdk-version", Build.VERSION.SDK_INT).m8209c("model", Build.MODEL).m8209c("hardware", Build.HARDWARE).m8209c("device", Build.DEVICE).m8209c("product", Build.PRODUCT).m8209c("os-uild", Build.ID).m8209c("manufacturer", Build.MANUFACTURER).m8209c("fingerprint", Build.FINGERPRINT).m8208b("tz-offset", m326k()).m8207a("net-type", m323g(activeNetworkInfo)).m8207a("mobile-subtype", m322f(activeNetworkInfo)).m8209c("country", Locale.getDefault().getCountry()).m8209c("locale", Locale.getDefault().getLanguage()).m8209c("mcc_mnc", m325j(this.f387c).getSimOperator()).m8209c("application_build", Integer.toString(m324h(this.f387c))).mo8167d();
    }

    /* JADX INFO: renamed from: e */
    public final b m331e(a aVar) throws IOException {
        C5768a.m25953e("CctTransportBackend", "Making request to: %s", aVar.f392a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f392a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f391g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.9"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f394c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f385a.mo44443a(aVar.f393b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    C5768a.m25953e("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    C5768a.m25949a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    C5768a.m25949a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM327l = m327l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, AbstractC1139n.m6414b(new BufferedReader(new InputStreamReader(inputStreamM327l))).mo6398c());
                            if (inputStreamM327l != null) {
                                inputStreamM327l.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th2) {
                            if (inputStreamM327l != null) {
                                try {
                                    inputStreamM327l.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                }
                throw th8;
            }
        } catch (ConnectException e10) {
            e = e10;
            C5768a.m25951c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e11) {
            e = e11;
            C5768a.m25951c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e12) {
            e = e12;
            C5768a.m25951c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (C11369c e13) {
            e = e13;
            C5768a.m25951c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC1135j m332i(AbstractC3592f abstractC3592f) {
        AbstractC1137l.a aVarM6409j;
        HashMap map = new HashMap();
        for (AbstractC1503i abstractC1503i : abstractC3592f.mo19073b()) {
            String strMo8165j = abstractC1503i.mo8165j();
            if (map.containsKey(strMo8165j)) {
                ((List) map.get(strMo8165j)).add(abstractC1503i);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC1503i);
                map.put(strMo8165j, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC1503i abstractC1503i2 = (AbstractC1503i) ((List) entry.getValue()).get(0);
            AbstractC1138m.a aVarMo6391b = AbstractC1138m.m6410a().mo6395f(EnumC1141p.DEFAULT).mo6396g(this.f390f.mo32403a()).mo6397h(this.f389e.mo32403a()).mo6391b(AbstractC1136k.m6406a().mo6367c(AbstractC1136k.b.ANDROID_FIREBASE).mo6366b(AbstractC1126a.m6330a().mo6355m(Integer.valueOf(abstractC1503i2.m8203g("sdk-version"))).mo6352j(abstractC1503i2.m8202b("model")).mo6348f(abstractC1503i2.m8202b("hardware")).mo6346d(abstractC1503i2.m8202b("device")).mo6354l(abstractC1503i2.m8202b("product")).mo6353k(abstractC1503i2.m8202b("os-uild")).mo6350h(abstractC1503i2.m8202b("manufacturer")).mo6347e(abstractC1503i2.m8202b("fingerprint")).mo6345c(abstractC1503i2.m8202b("country")).mo6349g(abstractC1503i2.m8202b("locale")).mo6351i(abstractC1503i2.m8202b("mcc_mnc")).mo6344b(abstractC1503i2.m8202b("application_build")).mo6343a()).mo6365a());
            try {
                aVarMo6391b.m6411i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarMo6391b.m6412j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC1503i abstractC1503i3 : (List) entry.getValue()) {
                C1502h c1502hMo8163e = abstractC1503i3.mo8163e();
                C13745c c13745cM8200b = c1502hMo8163e.m8200b();
                if (c13745cM8200b.equals(C13745c.m52282b("proto"))) {
                    aVarM6409j = AbstractC1137l.m6409j(c1502hMo8163e.m8199a());
                } else if (c13745cM8200b.equals(C13745c.m52282b("json"))) {
                    aVarM6409j = AbstractC1137l.m6408i(new String(c1502hMo8163e.m8199a(), Charset.forName("UTF-8")));
                } else {
                    C5768a.m25954f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c13745cM8200b);
                }
                aVarM6409j.mo6377c(abstractC1503i3.mo8164f()).mo6378d(abstractC1503i3.mo8166k()).mo6382h(abstractC1503i3.m8204h("tz-offset")).mo6379e(AbstractC1140o.m6415a().mo6403c(AbstractC1140o.c.m6418a(abstractC1503i3.m8203g("net-type"))).mo6402b(AbstractC1140o.b.m6416a(abstractC1503i3.m8203g("mobile-subtype"))).mo6401a());
                if (abstractC1503i3.mo8162d() != null) {
                    aVarM6409j.mo6376b(abstractC1503i3.mo8162d());
                }
                arrayList3.add(aVarM6409j.mo6375a());
            }
            aVarMo6391b.mo6392c(arrayList3);
            arrayList2.add(aVarMo6391b.mo6390a());
        }
        return AbstractC1135j.m6404a(arrayList2);
    }

    public C0111d(Context context, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2) {
        this(context, interfaceC7899a, interfaceC7899a2, 130000);
    }
}

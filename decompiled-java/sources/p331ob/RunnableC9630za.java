package p331ob;

import com.google.android.gms.internal.measurement.C2053m1;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.za */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9630za implements Runnable {

    /* JADX INFO: renamed from: a */
    public final URL f36225a;

    /* JADX INFO: renamed from: b */
    public final byte[] f36226b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9598xa f36227c;

    /* JADX INFO: renamed from: d */
    public final String f36228d;

    /* JADX INFO: renamed from: e */
    public final Map f36229e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9215ab f36230f;

    public RunnableC9630za(C9215ab c9215ab, String str, URL url, byte[] bArr, Map map, InterfaceC9598xa interfaceC9598xa) {
        Objects.requireNonNull(c9215ab);
        this.f36230f = c9215ab;
        C9177s.m37501f(str);
        C9177s.m37507l(url);
        C9177s.m37507l(interfaceC9598xa);
        this.f36225a = url;
        this.f36226b = bArr;
        this.f36227c = interfaceC9598xa;
        this.f36228d = str;
        this.f36229e = map;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m38565a(int i10, Exception exc, byte[] bArr, Map map) {
        this.f36227c.mo37975a(this.f36228d, i10, exc, bArr, map);
    }

    /* JADX INFO: renamed from: b */
    public final void m38566b(final int i10, final Exception exc, final byte[] bArr, final Map map) {
        this.f36230f.f35744a.mo38002b().m37951t(new Runnable() { // from class: ob.ya
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36181a.m38565a(i10, exc, bArr, map);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ob.za] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        ?? r10;
        OutputStream outputStream3;
        ?? r11;
        OutputStream outputStream4;
        InputStream inputStream;
        C9215ab c9215ab = this.f36230f;
        c9215ab.mo37945g();
        int i10 = 0;
        try {
            URL url = this.f36225a;
            int i11 = C2053m1.f8574a;
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            C9397l7 c9397l7 = c9215ab.f35744a;
            c9397l7.m38018w();
            httpURLConnection.setConnectTimeout(60000);
            c9397l7.m38018w();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            ?? r12 = 1;
            httpURLConnection.setDoInput(true);
            try {
                try {
                    Map map = this.f36229e;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    byte[] bArr = this.f36226b;
                    if (bArr != null) {
                        try {
                            c9397l7.mo38003c();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            C9625z5 c9625z5M37629w = this.f36230f.f35744a.mo38001a().m37629w();
                            int length = byteArray.length;
                            c9625z5M37629w.m38562b("Uploading data. size", Integer.valueOf(length));
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            httpURLConnection.connect();
                            OutputStream outputStream5 = httpURLConnection.getOutputStream();
                            try {
                                outputStream5.write(byteArray);
                                outputStream5.close();
                                r12 = outputStream5;
                            } catch (IOException e10) {
                                e = e10;
                                r11 = 0;
                                outputStream4 = outputStream5;
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.close();
                                    } catch (IOException e11) {
                                        this.f36230f.f35744a.mo38001a().m37621o().m38563c("Error closing HTTP compressed POST connection output stream. appId", C9227b6.m37616x(this.f36228d), e11);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m38566b(i10, e, null, r11);
                            } catch (Throwable th2) {
                                th = th2;
                                r10 = 0;
                                outputStream3 = outputStream5;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.close();
                                    } catch (IOException e12) {
                                        this.f36230f.f35744a.mo38001a().m37621o().m38563c("Error closing HTTP compressed POST connection output stream. appId", C9227b6.m37616x(this.f36228d), e12);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m38566b(i10, null, null, r10);
                                throw th;
                            }
                        } catch (IOException e13) {
                            this.f36230f.f35744a.mo38001a().m37621o().m38562b("Failed to gzip post request content", e13);
                            throw e13;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr2 = new byte[Barcode.FORMAT_UPC_E];
                                    while (true) {
                                        int i12 = inputStream.read(bArr2);
                                        if (i12 <= 0) {
                                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            m38566b(responseCode, null, byteArray2, headerFields);
                                            return;
                                        }
                                        byteArrayOutputStream2.write(bArr2, 0, i12);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                            }
                        } catch (IOException e14) {
                            i10 = responseCode;
                            e = e14;
                            outputStream2 = null;
                            r11 = outputStream2;
                            outputStream4 = outputStream2;
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m38566b(i10, e, null, r11);
                        } catch (Throwable th5) {
                            i10 = responseCode;
                            th = th5;
                            outputStream = null;
                            r10 = outputStream;
                            outputStream3 = outputStream;
                            if (outputStream3 != null) {
                                outputStream3.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m38566b(i10, null, null, r10);
                            throw th;
                        }
                    } catch (IOException e15) {
                        i10 = responseCode;
                        e = e15;
                        r11 = r12;
                        outputStream4 = null;
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m38566b(i10, e, null, r11);
                    } catch (Throwable th6) {
                        i10 = responseCode;
                        th = th6;
                        r10 = r12;
                        outputStream3 = null;
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m38566b(i10, null, null, r10);
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e17) {
            e = e17;
            httpURLConnection = null;
            outputStream2 = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}

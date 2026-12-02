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
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.f6 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9295f6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final URL f35315a;

    /* JADX INFO: renamed from: b */
    public final byte[] f35316b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9261d6 f35317c;

    /* JADX INFO: renamed from: d */
    public final String f35318d;

    /* JADX INFO: renamed from: e */
    public final Map f35319e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9312g6 f35320f;

    public RunnableC9295f6(C9312g6 c9312g6, String str, URL url, byte[] bArr, Map map, InterfaceC9261d6 interfaceC9261d6) {
        Objects.requireNonNull(c9312g6);
        this.f35320f = c9312g6;
        C9177s.m37501f(str);
        C9177s.m37507l(url);
        C9177s.m37507l(interfaceC9261d6);
        this.f35315a = url;
        this.f35316b = bArr;
        this.f35317c = interfaceC9261d6;
        this.f35318d = str;
        this.f35319e = map;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0180  */
    /* JADX WARN: Code duplicated, block: B:88:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00fe: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:51:0x00fc */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0101: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:52:0x0100 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Map map;
        IOException iOException;
        int responseCode;
        Map map2;
        Throwable th2;
        Map map3;
        Map map4;
        InputStream inputStream;
        C9312g6 c9312g6 = this.f35320f;
        c9312g6.mo37945g();
        int i10 = 0;
        OutputStream outputStream = null;
        try {
            URL url = this.f35315a;
            int i11 = C2053m1.f8574a;
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            C9397l7 c9397l7 = c9312g6.f35744a;
            c9397l7.m38018w();
            httpURLConnection.setConnectTimeout(60000);
            c9397l7.m38018w();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map5 = this.f35319e;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                byte[] bArr = this.f35316b;
                if (bArr != null) {
                    byte[] bArrM37603V = c9312g6.f36236b.m38327K0().m37603V(bArr);
                    C9625z5 c9625z5M37629w = c9397l7.mo38001a().m37629w();
                    int length = bArrM37603V.length;
                    c9625z5M37629w.m38562b("Uploading data. size", Integer.valueOf(length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrM37603V);
                        outputStream2.close();
                    } catch (IOException e10) {
                        iOException = e10;
                        responseCode = 0;
                        map2 = null;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e11) {
                                this.f35320f.f35744a.mo38001a().m37621o().m38563c("Error closing HTTP compressed POST connection output stream. appId", C9227b6.m37616x(this.f35318d), e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, responseCode, iOException, null, map2, null));
                    } catch (Throwable th3) {
                        th = th3;
                        map = null;
                        outputStream = outputStream2;
                        th2 = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e12) {
                                this.f35320f.f35744a.mo38001a().m37621o().m38563c("Error closing HTTP compressed POST connection output stream. appId", C9227b6.m37616x(this.f35318d), e12);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, i10, null, null, map, null));
                        throw th2;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr2 = new byte[Barcode.FORMAT_UPC_E];
                                while (true) {
                                    int i12 = inputStream.read(bArr2);
                                    if (i12 <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, responseCode, null, byteArray, headerFields, null));
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i12);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        map2 = null;
                        iOException = e;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, responseCode, iOException, null, map2, null));
                    } catch (Throwable th6) {
                        th2 = th6;
                        map = null;
                        i10 = responseCode;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, i10, null, null, map, null));
                        throw th2;
                    }
                } catch (IOException e14) {
                    e = e14;
                    map2 = map4;
                    iOException = e;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, responseCode, iOException, null, map2, null));
                } catch (Throwable th7) {
                    th2 = th7;
                    i10 = responseCode;
                    map = map3;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f35320f.f35744a.mo38002b().m37951t(new RunnableC9278e6(this.f35318d, this.f35317c, i10, null, null, map, null));
                    throw th2;
                }
            } catch (IOException e15) {
                iOException = e15;
                responseCode = 0;
                map2 = null;
            } catch (Throwable th8) {
                th = th8;
                map = null;
            }
        } catch (IOException e16) {
            iOException = e16;
            responseCode = 0;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
            map = null;
        }
    }
}

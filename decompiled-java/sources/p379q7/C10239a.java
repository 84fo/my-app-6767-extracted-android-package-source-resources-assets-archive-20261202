package p379q7;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p454t7.C11196e;

/* JADX INFO: renamed from: q7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C10239a implements InterfaceC10242d {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final HttpURLConnection f38758a;

    public C10239a(@NonNull HttpURLConnection httpURLConnection) {
        this.f38758a = httpURLConnection;
    }

    @Override // p379q7.InterfaceC10242d
    /* JADX INFO: renamed from: B0 */
    public String mo41054B0() {
        return this.f38758a.getContentType();
    }

    @Override // p379q7.InterfaceC10242d
    @NonNull
    /* JADX INFO: renamed from: J0 */
    public InputStream mo41055J0() {
        return this.f38758a.getInputStream();
    }

    /* JADX INFO: renamed from: a */
    public final String m41056a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f38758a.disconnect();
    }

    @Override // p379q7.InterfaceC10242d
    public boolean isSuccessful() {
        try {
            return this.f38758a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p379q7.InterfaceC10242d
    /* JADX INFO: renamed from: x2 */
    public String mo41057x2() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f38758a.getURL() + ". Failed with " + this.f38758a.getResponseCode() + "\n" + m41056a(this.f38758a);
        } catch (IOException e10) {
            C11196e.m44057d("get error failed ", e10);
            return e10.getMessage();
        }
    }
}

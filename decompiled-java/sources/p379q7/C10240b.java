package p379q7;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: q7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C10240b implements InterfaceC10244f {
    @Override // p379q7.InterfaceC10244f
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC10242d mo41058a(@NonNull String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C10239a(httpURLConnection);
    }
}

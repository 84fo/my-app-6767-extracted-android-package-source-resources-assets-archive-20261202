package p028b8;

import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: renamed from: b8.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1139n {
    /* JADX INFO: renamed from: a */
    public static AbstractC1139n m6413a(long j10) {
        return new C1133h(j10);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static AbstractC1139n m6414b(@NonNull Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        AbstractC1139n abstractC1139nM6413a = m6413a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return abstractC1139nM6413a;
                    }
                    AbstractC1139n abstractC1139nM6413a2 = m6413a(jsonReader.nextLong());
                    jsonReader.close();
                    return abstractC1139nM6413a2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th2) {
            jsonReader.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract long mo6398c();
}

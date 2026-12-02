package p329o9;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import p501v9.C12006l;

/* JADX INFO: renamed from: o9.o */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C9165o {

    /* JADX INFO: renamed from: b */
    public static final C9153k f34903b = new C9153k("LibraryVersion", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: c */
    public static final C9165o f34904c = new C9165o();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f34905a = new ConcurrentHashMap();

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9165o m37472a() {
        return f34904c;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: b */
    public String m37473b(@NonNull String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        C9177s.m37502g(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f34905a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        String property = null;
        inputStream = null;
        try {
            try {
                resourceAsStream = C9165o.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        C9153k c9153k = f34903b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                        sb2.append(str);
                        sb2.append(" version is ");
                        sb2.append(property);
                        c9153k.m37463g("LibraryVersion", sb2.toString());
                    } else {
                        C9153k c9153k2 = f34903b;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                        sb3.append("Failed to get app version for libraryName: ");
                        sb3.append(str);
                        c9153k2.m37464h("LibraryVersion", sb3.toString());
                    }
                } catch (IOException e10) {
                    e = e10;
                    str2 = property;
                    inputStream = resourceAsStream;
                    C9153k c9153k3 = f34903b;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 43);
                    sb4.append("Failed to get app version for libraryName: ");
                    sb4.append(str);
                    c9153k3.m37461e("LibraryVersion", sb4.toString(), e);
                    resourceAsStream = inputStream;
                    property = str2;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = resourceAsStream;
                    if (inputStream != null) {
                        C12006l.m46553a(inputStream);
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                str2 = null;
            }
            if (resourceAsStream != null) {
                C12006l.m46553a(resourceAsStream);
            }
            if (property == null) {
                f34903b.m37458b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                property = "UNKNOWN";
            }
            this.f34905a.put(str, property);
            return property;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}

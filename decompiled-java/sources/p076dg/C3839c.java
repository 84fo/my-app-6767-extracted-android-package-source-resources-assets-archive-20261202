package p076dg;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p173hf.C6187e;

/* JADX INFO: renamed from: dg.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3839c {

    /* JADX INFO: renamed from: a */
    public File f16099a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C6187e f16100b;

    /* JADX INFO: renamed from: dg.c$a */
    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public C3839c(@NonNull C6187e c6187e) {
        this.f16100b = c6187e;
    }

    /* JADX INFO: renamed from: a */
    public final File m19578a() {
        if (this.f16099a == null) {
            synchronized (this) {
                try {
                    if (this.f16099a == null) {
                        this.f16099a = new File(this.f16100b.m26823j().getFilesDir(), "PersistedInstallation." + this.f16100b.m26826o() + ".json");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f16099a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public AbstractC3840d m19579b(@NonNull AbstractC3840d abstractC3840d) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", abstractC3840d.mo19555d());
            jSONObject.put("Status", abstractC3840d.mo19558g().ordinal());
            jSONObject.put("AuthToken", abstractC3840d.mo19553b());
            jSONObject.put("RefreshToken", abstractC3840d.mo19557f());
            jSONObject.put("TokenCreationEpochInSecs", abstractC3840d.mo19559h());
            jSONObject.put("ExpiresInSecs", abstractC3840d.mo19554c());
            jSONObject.put("FisError", abstractC3840d.mo19556e());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f16100b.m26823j().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(m19578a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return abstractC3840d;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m19580c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m19578a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, 16384);
                    if (i10 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public AbstractC3840d m19581d() {
        JSONObject jSONObjectM19580c = m19580c();
        String strOptString = jSONObjectM19580c.optString("Fid", null);
        int iOptInt = jSONObjectM19580c.optInt("Status", a.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM19580c.optString("AuthToken", null);
        String strOptString3 = jSONObjectM19580c.optString("RefreshToken", null);
        long jOptLong = jSONObjectM19580c.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM19580c.optLong("ExpiresInSecs", 0L);
        return AbstractC3840d.m19583a().mo19564d(strOptString).mo19567g(a.values()[iOptInt]).mo19562b(strOptString2).mo19566f(strOptString3).mo19568h(jOptLong).mo19563c(jOptLong2).mo19565e(jSONObjectM19580c.optString("FisError", null)).mo19561a();
    }
}

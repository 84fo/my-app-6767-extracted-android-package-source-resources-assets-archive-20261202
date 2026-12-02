package com.google.firebase.messaging;

import ag.InterfaceC0177b;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import bg.AbstractC1240m;
import bg.InterfaceC1235h;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p093e3.ExecutorC4037n;
import p173hf.C6187e;
import p214j9.C6776a;
import p214j9.C6780c;
import p220jg.InterfaceC6883i;
import p457tb.C11296m;
import p457tb.InterfaceC11276c;
import p591yf.InterfaceC13253j;

/* JADX INFO: renamed from: com.google.firebase.messaging.b0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2847b0 {

    /* JADX INFO: renamed from: a */
    public final C6187e f11304a;

    /* JADX INFO: renamed from: b */
    public final C2862g0 f11305b;

    /* JADX INFO: renamed from: c */
    public final C6780c f11306c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0177b<InterfaceC6883i> f11307d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0177b<InterfaceC13253j> f11308e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1235h f11309f;

    public C2847b0(C6187e c6187e, C2862g0 c2862g0, InterfaceC0177b<InterfaceC6883i> interfaceC0177b, InterfaceC0177b<InterfaceC13253j> interfaceC0177b2, InterfaceC1235h interfaceC1235h) {
        this(c6187e, c2862g0, new C6780c(c6187e.m26823j()), interfaceC0177b, interfaceC0177b2, interfaceC1235h);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m14827a(C2847b0 c2847b0, Task task) {
        c2847b0.getClass();
        return c2847b0.m14834g((Bundle) task.mo12267k(IOException.class));
    }

    /* JADX INFO: renamed from: b */
    public static String m14828b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m14829h(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: renamed from: c */
    public final Task<String> m14830c(Task<Bundle> task) {
        return task.mo12264h(new ExecutorC4037n(), new InterfaceC11276c() { // from class: com.google.firebase.messaging.a0
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task2) {
                return C2847b0.m14827a(this.f11292a, task2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final String m14831d() {
        try {
            return m14828b(MessageDigest.getInstance("SHA-1").digest(this.f11304a.m26824m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    /* JADX INFO: renamed from: e */
    public Task<C6776a> m14832e() {
        return this.f11306c.m28731a();
    }

    /* JADX INFO: renamed from: f */
    public Task<String> m14833f() {
        return m14830c(m14837k(C2862g0.m14921c(this.f11304a), "*", new Bundle()));
    }

    /* JADX INFO: renamed from: g */
    public final String m14834g(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* JADX INFO: renamed from: i */
    public final void m14835i(String str, String str2, Bundle bundle) {
        InterfaceC13253j.a aVarMo50666b;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f11304a.m26825n().m26840c());
        bundle.putString("gmsv", Integer.toString(this.f11305b.m14924d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f11305b.m14922a());
        bundle.putString("app_ver_name", this.f11305b.m14923b());
        bundle.putString("firebase-app-name-hash", m14831d());
        try {
            String strMo6665b = ((AbstractC1240m) C11296m.m44267a(this.f11309f.mo6682a(false))).mo6665b();
            if (TextUtils.isEmpty(strMo6665b)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strMo6665b);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) C11296m.m44267a(this.f11309f.getId()));
        bundle.putString("cliv", "fcm-25.0.1");
        InterfaceC13253j interfaceC13253j = this.f11308e.get();
        InterfaceC6883i interfaceC6883i = this.f11307d.get();
        if (interfaceC13253j == null || interfaceC6883i == null || (aVarMo50666b = interfaceC13253j.mo50666b("fire-iid")) == InterfaceC13253j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarMo50666b.m50670b()));
        bundle.putString("Firebase-Client", interfaceC6883i.mo28926a());
    }

    /* JADX INFO: renamed from: j */
    public Task<Void> m14836j(boolean z10) {
        return this.f11306c.m28734d(z10);
    }

    /* JADX INFO: renamed from: k */
    public final Task<Bundle> m14837k(String str, String str2, Bundle bundle) {
        try {
            m14835i(str, str2, bundle);
            return this.f11306c.m28733c(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return C11296m.m44271e(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public Task<?> m14838l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return m14830c(m14837k(str, "/topics/" + str2, bundle));
    }

    /* JADX INFO: renamed from: m */
    public Task<?> m14839m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return m14830c(m14837k(str, "/topics/" + str2, bundle));
    }

    public C2847b0(C6187e c6187e, C2862g0 c2862g0, C6780c c6780c, InterfaceC0177b<InterfaceC6883i> interfaceC0177b, InterfaceC0177b<InterfaceC13253j> interfaceC0177b2, InterfaceC1235h interfaceC1235h) {
        this.f11304a = c6187e;
        this.f11305b = c2862g0;
        this.f11306c = c6780c;
        this.f11307d = interfaceC0177b;
        this.f11308e = interfaceC0177b2;
        this.f11309f = interfaceC1235h;
    }
}

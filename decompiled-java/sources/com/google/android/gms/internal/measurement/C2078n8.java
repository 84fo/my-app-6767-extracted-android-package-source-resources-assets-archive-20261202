package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2078n8 implements InterfaceC2003j8 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f8749a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public HashMap f8750b = null;

    /* JADX INFO: renamed from: c */
    public final HashMap f8751c = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: d */
    public final HashMap f8752d = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: e */
    public final HashMap f8753e = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: f */
    public final HashMap f8754f = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: g */
    public Object f8755g = null;

    /* JADX INFO: renamed from: h */
    public boolean f8756h = false;

    /* JADX INFO: renamed from: i */
    public final String[] f8757i = new String[0];

    @Override // com.google.android.gms.internal.measurement.InterfaceC2003j8
    /* JADX INFO: renamed from: a */
    public final String mo10722a(ContentResolver contentResolver, String str, String str2) {
        String string;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str3 = null;
                if (this.f8750b == null) {
                    this.f8749a.set(false);
                    this.f8750b = new HashMap(16, 1.0f);
                    this.f8755g = new Object();
                    contentResolver.registerContentObserver(C1985i8.f8499a, true, new C2041l8(this, null));
                } else if (this.f8749a.getAndSet(false)) {
                    this.f8750b.clear();
                    this.f8751c.clear();
                    this.f8752d.clear();
                    this.f8753e.clear();
                    this.f8754f.clear();
                    this.f8755g = new Object();
                    this.f8756h = false;
                }
                Object obj = this.f8755g;
                if (this.f8750b.containsKey(str)) {
                    String str4 = (String) this.f8750b.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                try {
                    Uri uri = C1985i8.f8499a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new C2060m8("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new C2060m8("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f8755g) {
                                            this.f8750b.put(str, string);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } catch (Throwable th3) {
                                if (cursorQuery == null) {
                                    throw th3;
                                }
                                try {
                                    cursorQuery.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (RemoteException e10) {
                            throw new C2060m8("ContentProvider query failed", e10);
                        }
                    } catch (Throwable th5) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th5;
                    }
                } catch (C2060m8 unused) {
                    return null;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicBoolean m11011b() {
        return this.f8749a;
    }
}

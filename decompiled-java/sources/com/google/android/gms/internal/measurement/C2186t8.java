package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import je.C6866n;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2186t8 implements InterfaceC2258x8 {

    /* JADX INFO: renamed from: i */
    public static final ConcurrentMap f8905i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j */
    public static final String[] f8906j = {"key", "value"};

    /* JADX INFO: renamed from: a */
    public final ContentResolver f8907a;

    /* JADX INFO: renamed from: b */
    public final Uri f8908b;

    /* JADX INFO: renamed from: c */
    public final Runnable f8909c;

    /* JADX INFO: renamed from: g */
    public volatile Map f8913g;

    /* JADX INFO: renamed from: d */
    public ContentObserver f8910d = null;

    /* JADX INFO: renamed from: e */
    public volatile boolean f8911e = true;

    /* JADX INFO: renamed from: f */
    public final Object f8912f = new Object();

    /* JADX INFO: renamed from: h */
    public final List f8914h = new ArrayList();

    public C2186t8(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C6866n.m28866l(contentResolver);
        C6866n.m28866l(uri);
        this.f8907a = contentResolver;
        this.f8908b = uri;
        this.f8909c = runnable;
    }

    /* JADX INFO: renamed from: c */
    public static C2186t8 m11209c(final ContentResolver contentResolver, final Uri uri, final Runnable runnable) {
        C2186t8 c2186t8 = (C2186t8) f8905i.computeIfAbsent(uri, new Function() { // from class: com.google.android.gms.internal.measurement.s8
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return C2186t8.m11211g(contentResolver, uri, runnable, (Uri) obj);
            }
        });
        try {
            if (!c2186t8.f8911e) {
                return c2186t8;
            }
            synchronized (c2186t8) {
                try {
                    if (c2186t8.f8911e) {
                        C2132q8 c2132q8 = new C2132q8(c2186t8, null);
                        c2186t8.f8907a.registerContentObserver(c2186t8.f8908b, false, c2132q8);
                        c2186t8.f8910d = c2132q8;
                        c2186t8.f8911e = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c2186t8;
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m11210f() {
        Iterator it = f8905i.values().iterator();
        while (it.hasNext()) {
            C2186t8 c2186t8 = (C2186t8) it.next();
            synchronized (c2186t8) {
                try {
                    if (c2186t8.f8911e) {
                        c2186t8.f8911e = false;
                    } else {
                        ContentObserver contentObserver = c2186t8.f8910d;
                        if (contentObserver != null) {
                            c2186t8.f8907a.unregisterContentObserver(contentObserver);
                            c2186t8.f8910d = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            it.remove();
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ C2186t8 m11211g(ContentResolver contentResolver, Uri uri, Runnable runnable, Uri uri2) {
        return new C2186t8(contentResolver, uri, runnable);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2258x8
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo10000b(String str) {
        return (String) m11212d().get(str);
    }

    /* JADX INFO: renamed from: d */
    public final Map m11212d() {
        Map map;
        Map map2 = this.f8913g;
        if (map2 == null) {
            synchronized (this.f8912f) {
                map2 = this.f8913g;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) InterfaceC2258x8.m11429a(new InterfaceC2240w8() { // from class: com.google.android.gms.internal.measurement.r8
                                @Override // com.google.android.gms.internal.measurement.InterfaceC2240w8
                                public final /* synthetic */ Object zza() {
                                    return this.f8857a.m11214h();
                                }
                            });
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException e10) {
                        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e10);
                        map = Collections.EMPTY_MAP;
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    this.f8913g = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: e */
    public final void m11213e() {
        synchronized (this.f8912f) {
            this.f8913g = null;
            this.f8909c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f8914h.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2204u8) it.next()).zza();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map m11214h() {
        ContentResolver contentResolver = this.f8907a;
        Uri uri = this.f8908b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, f8906j, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        Map map = Collections.EMPTY_MAP;
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map c12396a = count <= 256 ? new C12396a(count) : new HashMap(count, 1.0f);
                    while (cursorQuery.moveToNext()) {
                        c12396a.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (cursorQuery.isAfterLast()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return c12396a;
                    }
                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    Map map3 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return map3;
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (RemoteException e10) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e10);
                Map map4 = Collections.EMPTY_MAP;
                contentProviderClientAcquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th4) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th4;
        }
    }
}

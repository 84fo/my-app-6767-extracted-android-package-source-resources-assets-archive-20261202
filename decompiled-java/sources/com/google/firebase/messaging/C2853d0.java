package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: com.google.firebase.messaging.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2853d0 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final URL f11328a;

    /* JADX INFO: renamed from: b */
    public volatile Future<?> f11329b;

    /* JADX INFO: renamed from: c */
    public Task<Bitmap> f11330c;

    public C2853d0(URL url) {
        this.f11328a = url;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14869a(C2853d0 c2853d0, C11292k c11292k) {
        c2853d0.getClass();
        try {
            c11292k.m44264c(c2853d0.m14871b());
        } catch (Exception e10) {
            c11292k.m44263b(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C2853d0 m14870d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new C2853d0(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m14871b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f11328a);
        }
        byte[] bArrM14872c = m14872c();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM14872c, 0, bArrM14872c.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f11328a);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f11328a);
        }
        return bitmapDecodeByteArray;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m14872c() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f11328a.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrM14825d = C2846b.m14825d(C2846b.m14823b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrM14825d.length + " bytes from " + this.f11328a);
            }
            if (bArrM14825d.length <= 1048576) {
                return bArrM14825d;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11329b.cancel(true);
    }

    /* JADX INFO: renamed from: e */
    public Task<Bitmap> m14873e() {
        return (Task) C9177s.m37507l(this.f11330c);
    }

    /* JADX INFO: renamed from: f */
    public void m14874f(ExecutorService executorService) {
        final C11292k c11292k = new C11292k();
        this.f11329b = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.c0
            @Override // java.lang.Runnable
            public final void run() {
                C2853d0.m14869a(this.f11324a, c11292k);
            }
        });
        this.f11330c = c11292k.m44262a();
    }
}

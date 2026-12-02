package p266l7;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;
import p151g7.C5737k0;
import p151g7.InterfaceC5720c;
import p454t7.C11196e;
import p454t7.C11204m;

/* JADX INFO: renamed from: l7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7477b {

    /* JADX INFO: renamed from: d */
    public static final Object f28676d = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f28677a;

    /* JADX INFO: renamed from: b */
    public final String f28678b;

    /* JADX INFO: renamed from: c */
    public final Map<String, C5737k0> f28679c;

    public C7477b(Drawable.Callback callback, String str, InterfaceC5720c interfaceC5720c, Map<String, C5737k0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f28678b = str;
        } else {
            this.f28678b = str + '/';
        }
        this.f28679c = map;
        m31181d(interfaceC5720c);
        if (callback instanceof View) {
            this.f28677a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f28677a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m31178a(String str) {
        C5737k0 c5737k0 = this.f28679c.get(str);
        if (c5737k0 == null) {
            return null;
        }
        Bitmap bitmapM25881b = c5737k0.m25881b();
        if (bitmapM25881b != null) {
            return bitmapM25881b;
        }
        Context context = this.f28677a;
        if (context == null) {
            return null;
        }
        String strM25882c = c5737k0.m25882c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM25882c.startsWith("data:") && strM25882c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM25882c.substring(strM25882c.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m31180c(str, C11204m.m44127m(bitmapDecodeByteArray, c5737k0.m25885f(), c5737k0.m25883d()));
                    }
                    C11196e.m44056c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e10) {
                    C11196e.m44057d("Unable to decode image `" + str + "`.", e10);
                    return null;
                }
            } catch (IllegalArgumentException e11) {
                C11196e.m44057d("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f28678b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f28678b + strM25882c), null, options);
                if (bitmapDecodeStream != null) {
                    return m31180c(str, C11204m.m44127m(bitmapDecodeStream, c5737k0.m25885f(), c5737k0.m25883d()));
                }
                C11196e.m44056c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e12) {
                C11196e.m44057d("Unable to decode image `" + str + "`.", e12);
                return null;
            }
        } catch (IOException e13) {
            C11196e.m44057d("Unable to open asset.", e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m31179b(Context context) {
        if (context == null) {
            return this.f28677a == null;
        }
        if (this.f28677a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f28677a;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m31180c(String str, Bitmap bitmap) {
        synchronized (f28676d) {
            this.f28679c.get(str).m25886g(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public void m31181d(InterfaceC5720c interfaceC5720c) {
    }
}

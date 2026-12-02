package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.appsflyer.sdk_base.referrer.Payload;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import p549x2.C12773b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f2007k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f2008a;

    /* JADX INFO: renamed from: b */
    public Object f2009b;

    /* JADX INFO: renamed from: c */
    public byte[] f2010c;

    /* JADX INFO: renamed from: d */
    public Parcelable f2011d;

    /* JADX INFO: renamed from: e */
    public int f2012e;

    /* JADX INFO: renamed from: f */
    public int f2013f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f2014g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f2015h;

    /* JADX INFO: renamed from: i */
    public String f2016i;

    /* JADX INFO: renamed from: j */
    public String f2017j;

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$a */
    public static class C0341a {
        /* JADX INFO: renamed from: a */
        public static int m1946a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0343c.m1952a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        /* JADX INFO: renamed from: b */
        public static String m1947b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0343c.m1953b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public static int m1948c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0343c.m1954c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        /* JADX INFO: renamed from: d */
        public static Uri m1949d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0343c.m1955d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public static Icon m1950e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f2008a) {
                case -1:
                    return (Icon) iconCompat.f2009b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2009b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m1937h(), iconCompat.f2012e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f2009b, iconCompat.f2012e, iconCompat.f2013f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f2009b);
                    break;
                case 5:
                    iconCreateWithBitmap = C0342b.m1951a((Bitmap) iconCompat.f2009b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = C0344d.m1956a(iconCompat.m1939j());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m1939j());
                        }
                        InputStream inputStreamM1940k = iconCompat.m1940k(context);
                        if (inputStreamM1940k == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m1939j());
                        }
                        iconCreateWithBitmap = C0342b.m1951a(BitmapFactory.decodeStream(inputStreamM1940k));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f2014g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f2015h;
            if (mode != IconCompat.f2007k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$b */
    public static class C0342b {
        /* JADX INFO: renamed from: a */
        public static Icon m1951a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$c */
    public static class C0343c {
        /* JADX INFO: renamed from: a */
        public static int m1952a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* JADX INFO: renamed from: b */
        public static String m1953b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* JADX INFO: renamed from: c */
        public static int m1954c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* JADX INFO: renamed from: d */
        public static Uri m1955d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$d */
    public static class C0344d {
        /* JADX INFO: renamed from: a */
        public static Icon m1956a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f2008a = -1;
        this.f2010c = null;
        this.f2011d = null;
        this.f2012e = 0;
        this.f2013f = 0;
        this.f2014g = null;
        this.f2015h = f2007k;
        this.f2016i = null;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m1929a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m1930b(Bitmap bitmap) {
        C12773b.m48574c(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f2009b = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: c */
    public static IconCompat m1931c(Bitmap bitmap) {
        C12773b.m48574c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f2009b = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: d */
    public static IconCompat m1932d(Context context, int i10) {
        C12773b.m48574c(context);
        return m1933e(context.getResources(), context.getPackageName(), i10);
    }

    /* JADX INFO: renamed from: e */
    public static IconCompat m1933e(Resources resources, String str, int i10) {
        C12773b.m48574c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2012e = i10;
        if (resources != null) {
            try {
                iconCompat.f2009b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f2009b = str;
        }
        iconCompat.f2017j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: q */
    public static String m1934q(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: f */
    public Bitmap m1935f() {
        int i10 = this.f2008a;
        if (i10 == -1) {
            Object obj = this.f2009b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f2009b;
        }
        if (i10 == 5) {
            return m1929a((Bitmap) this.f2009b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* JADX INFO: renamed from: g */
    public int m1936g() {
        int i10 = this.f2008a;
        if (i10 == -1) {
            return C0341a.m1946a(this.f2009b);
        }
        if (i10 == 2) {
            return this.f2012e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: h */
    public String m1937h() {
        int i10 = this.f2008a;
        if (i10 == -1) {
            return C0341a.m1947b(this.f2009b);
        }
        if (i10 == 2) {
            String str = this.f2017j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f2009b).split(":", -1)[0] : this.f2017j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: i */
    public int m1938i() {
        int i10 = this.f2008a;
        return i10 == -1 ? C0341a.m1948c(this.f2009b) : i10;
    }

    /* JADX INFO: renamed from: j */
    public Uri m1939j() {
        int i10 = this.f2008a;
        if (i10 == -1) {
            return C0341a.m1949d(this.f2009b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f2009b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: k */
    public InputStream m1940k(Context context) {
        Uri uriM1939j = m1939j();
        String scheme = uriM1939j.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM1939j);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM1939j, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f2009b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM1939j, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m1941l() {
        this.f2015h = PorterDuff.Mode.valueOf(this.f2016i);
        switch (this.f2008a) {
            case -1:
                Parcelable parcelable = this.f2011d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f2009b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2011d;
                if (parcelable2 != null) {
                    this.f2009b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2010c;
                this.f2009b = bArr;
                this.f2008a = 3;
                this.f2012e = 0;
                this.f2013f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2010c, Charset.forName("UTF-16"));
                this.f2009b = str;
                if (this.f2008a == 2 && this.f2017j == null) {
                    this.f2017j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2009b = this.f2010c;
                return;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m1942m(boolean z10) {
        this.f2016i = this.f2015h.name();
        switch (this.f2008a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f2011d = (Parcelable) this.f2009b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f2011d = (Parcelable) this.f2009b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f2009b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f2010c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f2010c = ((String) this.f2009b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2010c = (byte[]) this.f2009b;
                return;
            case 4:
            case 6:
                this.f2010c = this.f2009b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* JADX INFO: renamed from: n */
    public Bundle m1943n() {
        Bundle bundle = new Bundle();
        switch (this.f2008a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f2009b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f2009b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f2009b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f2009b);
                break;
        }
        bundle.putInt(Payload.TYPE, this.f2008a);
        bundle.putInt("int1", this.f2012e);
        bundle.putInt("int2", this.f2013f);
        bundle.putString("string1", this.f2017j);
        ColorStateList colorStateList = this.f2014g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f2015h;
        if (mode != f2007k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public Icon m1944o() {
        return m1945p(null);
    }

    /* JADX INFO: renamed from: p */
    public Icon m1945p(Context context) {
        return C0341a.m1950e(this, context);
    }

    public String toString() {
        if (this.f2008a == -1) {
            return String.valueOf(this.f2009b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(m1934q(this.f2008a));
        switch (this.f2008a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f2009b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f2009b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f2017j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m1936g())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f2012e);
                if (this.f2013f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f2013f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f2009b);
                break;
        }
        if (this.f2014g != null) {
            sb2.append(" tint=");
            sb2.append(this.f2014g);
        }
        if (this.f2015h != f2007k) {
            sb2.append(" mode=");
            sb2.append(this.f2015h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f2010c = null;
        this.f2011d = null;
        this.f2012e = 0;
        this.f2013f = 0;
        this.f2014g = null;
        this.f2015h = f2007k;
        this.f2016i = null;
        this.f2008a = i10;
    }
}
